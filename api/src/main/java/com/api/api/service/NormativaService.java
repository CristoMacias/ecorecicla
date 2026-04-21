package com.api.api.service;

import com.api.api.dto.NormativaImportResponse;
import com.api.api.entity.Centro;
import com.api.api.entity.Residuo;
import com.api.api.entity.UnidadResiduo;
import com.api.api.exception.ApiException;
import com.api.api.repository.CentroRepository;
import com.api.api.repository.ResiduoRepository;
import com.api.api.util.BigDecimalUtil;
import com.api.api.xml.CentroXml;
import com.api.api.xml.NormativaXml;
import com.api.api.xml.ResiduoXml;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio para procesar la normativa importada desde un XML.
 * Se encarga de validar el contenido del XML, convertirlo a entidades y guardarlo en la base de datos.
 * Valida que los campos requeridos estén presentes y sean correctos, y maneja errores mediante ApiException.
 */
@Service
public class NormativaService {
    // Parse JAXB del XML; valida, upsert por ID, guarda centros y residuos

    CentroRepository  centroRepository;
    ResiduoRepository residuoRepository;

    /**
     * Constructor para inyección de dependencias.
     * @param centroRepository Repositorio para acceder a los datos de los centros.
     * @param residuoRepository Repositorio para acceder a los datos de los residuos.
     */
    public NormativaService(CentroRepository centroRepository, ResiduoRepository residuoRepository) {
        this.centroRepository = centroRepository;
        this.residuoRepository = residuoRepository;
    }

    /**
     * Método principal para validar la normativa importada desde el XML.
     * Valida que el XML tenga la estructura correcta y que los campos requeridos estén presentes y sean válidos.
     * Convierte los objetos XML a entidades y las guarda en la base de datos.
     * @param normativa El objeto NormativaXml que representa el contenido del XML importado.
     * @return Un objeto NormativaImportResponse con el resultado de la importación.
     * @throws ApiException Si el XML es inválido o si hay errores en los datos.
     */
    public NormativaImportResponse validarNormativa(NormativaXml normativa){

        if (normativa == null || normativa.getCentros() == null || normativa.getResiduos() == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }

        NormativaImportResponse normativaResponse = new NormativaImportResponse();
        List<CentroXml> centros = normativa.getCentros().getCentros();
        List<ResiduoXml> residuos = normativa.getResiduos().getResiduos();

        if (centros == null || residuos == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }

        for(CentroXml centro : centros){
                    validarCamposCentro(centro);
                    Centro centroConvertido = convertirCentro(centro);
                    centroRepository.save(centroConvertido);
                    normativaResponse.sumarCentros();
        }
        for(ResiduoXml residuo : residuos){
                    validarCamposResiduo(residuo);
                    Residuo residuoConvertido = convertirResiduo(residuo);
                    residuoRepository.save(residuoConvertido);
                    normativaResponse.sumarResiduos();
        }
        return normativaResponse;
    }

    /**
     * Convierte un objeto CentroXml a un objeto Centro.
     * @param centroXml El objeto CentroXml que se desea convertir.
     * @return Un objeto Centro con los datos del CentroXml.
     */
    public Centro convertirCentro(CentroXml centroXml){
        Centro centro = new Centro(
                centroXml.getId(),
                centroXml.getNombre(),
                centroXml.getActivo()
                );
        return centro;
    }

    /**
     * Convierte un objeto ResiduoXml a un objeto Residuo.
     * @param residuoXml El objeto ResiduoXml que se desea convertir.
     * @return Un objeto Residuo con los datos del ResiduoXml.
     */
    public Residuo convertirResiduo(ResiduoXml residuoXml){
        Residuo residuo = new Residuo(
                residuoXml.getId(),
                residuoXml.getNombre(),
                UnidadResiduo.valueOf(residuoXml.getUnidad().trim().toLowerCase()),
                BigDecimalUtil.scale2(residuoXml.getPuntosPorUnidad()),
                residuoXml.getActivo()
        );
        return residuo;
    }

    /**
     * Valida los campos de un objeto CentroXml. Si algún campo requerido es nulo, vacío o inválido, lanza una ApiException con código 400.
     * @param centroXml El objeto CentroXml que se desea validar.
     * @throws ApiException Si el CentroXml es inválido.
     */
    public void validarCamposCentro(CentroXml centroXml){
        if (centroXml == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }
        if (centroXml.getId() == null || centroXml.getId().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }
        if (centroXml.getNombre() == null || centroXml.getNombre().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }
    }

    /**
     * Valida los campos de un objeto ResiduoXml. Si algún campo requerido es nulo, vacío o inválido, lanza una ApiException con código 400.
     * Valida que la unidad sea "kg" o "ud", y que los puntos por unidad sean mayores a cero.
     * @param residuoXml El objeto ResiduoXml que se desea validar.
     * @throws ApiException Si el ResiduoXml es inválido.
     */
    public void validarCamposResiduo(ResiduoXml residuoXml) {
        if (residuoXml.getId() == null || residuoXml.getId().isEmpty()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }
        if (residuoXml.getNombre() == null || residuoXml.getNombre().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }
        if (residuoXml.getUnidad() == null || residuoXml.getUnidad().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }
        if (!residuoXml.getUnidad().equalsIgnoreCase("kg") && !residuoXml.getUnidad().equalsIgnoreCase("ud")) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }
        if (residuoXml.getPuntosPorUnidad() == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "NORMATIVA_XML_INVALIDA");
        }

        if(BigDecimalUtil.compararMinimo(residuoXml.getPuntosPorUnidad())){
            throw new ApiException(HttpStatus.BAD_REQUEST, "PUNTOS_INVALIDOS");
        }
    }
}
