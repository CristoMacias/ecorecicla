package com.api.api.service;

import com.api.api.dto.CentroDto;
import com.api.api.dto.ReporteMensualResponse;
import com.api.api.dto.ReporteResiduoDto;
import com.api.api.entity.Centro;
import com.api.api.entity.Entrega;
import com.api.api.entity.EntregaItem;
import com.api.api.exception.ApiException;
import com.api.api.repository.CentroRepository;
import com.api.api.repository.EntregaRepository;
import com.api.api.repository.ResiduoRepository;
import com.api.api.util.BigDecimalUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** * ReporteService es responsable de generar el reporte mensual de entregas por centro.
 * El reporte incluye el total de entregas, puntos totales acumulados y un desglose por residuo.
 * Utiliza las entidades Centro, Entrega y EntregaItem para calcular los datos necesarios.
 * El método principal es procesarReporteMensual, que recibe el ID del centro y el mes para generar el reporte.
 */
@Service
public class ReporteService {
    // Agrega por mes y centro: totales y acumulados por residuo

    private CentroRepository centroRepository;
    private EntregaRepository entregaRepository;

    /**
     * Constructor para inyección de dependencias.
     * @param centroRepository Repositorio para acceder a los datos de los centros.
     * @param entregaRepository Repositorio para acceder a los datos de las entregas.
     */
    public ReporteService(CentroRepository centroRepository, EntregaRepository entregaRepository, ResiduoRepository residuoRepository) {
        this.centroRepository = centroRepository;
        this.entregaRepository = entregaRepository;
    }

    /**
     * Método principal para procesar el reporte mensual.
     * @param centro El ID del centro para el cual se generará el reporte.
     * @param mes El mes en formato "YYYY-MM" para el cual se generará el reporte.
     * @return Un objeto ReporteMensualResponse con los datos del reporte.
     */
    @Transactional(readOnly = true) // Utilizamos esto porque solo vamos a leer datos, no a modificarlos para que no se abra una transacción de escritura innecesaria.
    public ReporteMensualResponse procesarReporteMensual(String centro, String mes) {

        Centro centroEntity = obtenerCentro(centro);

        YearMonth ym = validarMes(mes);

        LocalDateTime inicio = ym.atDay(1).atStartOfDay();
        LocalDateTime fin = ym.atEndOfMonth().atTime(23, 59, 59);

        List<Entrega> entregas = entregaRepository.findEntregasReporteMensual(centro, inicio, fin);
        int totalEntregas = entregas.size();

        BigDecimal puntosTotales = calcularPuntosTotales(entregas);

        List<ReporteResiduoDto> porResiduo = calcularPorResiduo(entregas);

        return construirResponse(centroEntity, mes, totalEntregas, puntosTotales, porResiduo);
    }

    /**
     * Valida que el formato del mes sea correcto (YYYY-MM) y lo convierte a un objeto YearMonth.
     * @param mes El mes en formato "YYYY-MM".
     * @return Un objeto YearMonth representando el mes.
     * @throws ApiException Si el formato del mes es inválido, se lanza una excepción con código 400.
     */
    public YearMonth validarMes(String mes) {
        try {
            return YearMonth.parse(mes);
        } catch (DateTimeParseException e) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "MES_INVALIDO");
        }
    }

    /**
     * Obtiene el centro a partir del ID proporcionado. Si el centro no existe, lanza una excepción con código 404.
     * @param idCentro
     * @return
     */
    private Centro obtenerCentro(String idCentro) {
        return centroRepository.findById(idCentro).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "CENTRO_NO_ENCONTRADO"));
    }

    /**
     * Calcula el total de puntos acumulados en una lista de entregas.
     * @param entregas La lista de entregas para las cuales se calcularán los puntos totales.
     * @return El total de puntos acumulados, escalado a 2 decimales.
     */
    private BigDecimal calcularPuntosTotales(List<Entrega> entregas) {
        BigDecimal puntosTotales = BigDecimal.ZERO;
        for (Entrega entrega : entregas) {
            puntosTotales = puntosTotales.add(entrega.getPuntosTotal());
        }
        return BigDecimalUtil.scale2(puntosTotales);
    }

    /**
     * Calcula el acumulado por residuo a partir de una lista de entregas.
     * Para cada entrega, se recorren sus items y se acumulan las cantidades y puntos por residuo.
     * Se utiliza un LinkedHashMap para mantener el orden de inserción de los residuos.
     * @param entregas La lista de entregas para las cuales se calculará el acumulado por residuo.
     * @return Una lista de ReporteResiduoDto con el acumulado por residuo.
     */
    private List<ReporteResiduoDto> calcularPorResiduo(List<Entrega> entregas) {

        Map<String, ReporteResiduoDto> acumulado = new LinkedHashMap<>();

        for(Entrega entrega : entregas) {
            for(EntregaItem item : entrega.getItems()) {
                String idResiduo = item.getResiduo().getIdResiduo();
                ReporteResiduoDto dto = acumulado.get(idResiduo);
                if(dto == null){
                    dto = new ReporteResiduoDto(
                            item.getResiduo().getIdResiduo(),
                            item.getResiduo().getNombre(),
                            item.getResiduo().getUnidad(),
                            BigDecimal.ZERO,
                            BigDecimal.ZERO
                    );
                    acumulado.put(idResiduo, dto);
                }
                dto.setCantidadTotal(BigDecimalUtil.scale2((dto.getCantidadTotal().add(item.getCantidad()))));
                dto.setPuntosTotal(BigDecimalUtil.scale2(dto.getPuntosTotal().add(item.getPuntosItem())));
            }
        }
        return new ArrayList<>(acumulado.values());
    }

    /**
     * Construye el objeto ReporteMensualResponse a partir de los datos calculados.
     * @param centro El centro para el cual se generó el reporte.
     * @param mes El mes para el cual se generó el reporte.
     * @param totalEntregas El total de entregas realizadas en el mes.
     * @param puntosTotales El total de puntos acumulados en el mes.
     * @param porResiduo La lista de acumulados por residuo.
     * @return Un objeto ReporteMensualResponse con los datos del reporte.
     */
    private ReporteMensualResponse construirResponse(Centro centro, String mes, int totalEntregas, BigDecimal puntosTotales, List<ReporteResiduoDto> porResiduo) {

        ReporteMensualResponse response = new ReporteMensualResponse();

        response.setCentro(new CentroDto(centro.getIdCentro(), centro.getNombre()));
        response.setMes(mes);
        response.setTotalEntregas(totalEntregas);
        response.setPuntosTotales(puntosTotales);
        response.setPorResiduo(porResiduo);

        return response;
    }
}
