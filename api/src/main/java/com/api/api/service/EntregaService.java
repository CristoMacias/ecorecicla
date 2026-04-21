package com.api.api.service;

import com.api.api.dto.*;
import com.api.api.entity.*;
import com.api.api.exception.ApiException;
import com.api.api.repository.CentroRepository;
import com.api.api.repository.EntregaRepository;
import com.api.api.repository.ResiduoRepository;
import com.api.api.util.BigDecimalUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * EntregaService es responsable de procesar las entregas de residuos, incluyendo la validación de los datos, el cálculo de puntos y la persistencia en la base de datos.
 * El método principal es procesarEntrega, que recibe un lote de entregas, realiza las validaciones necesarias y devuelve un resumen del proceso.
 * También incluye métodos para validar los canales de entrega, comprobar la normativa, verificar duplicados, validar los centros y los items de las entregas.
 * Además, proporciona un método para consultar una entrega por su ID, devolviendo los detalles de la entrega y sus items asociados.
 */
@Service
public class EntregaService {
    // Import batch, valida normativa, duplicados, centro activo, items, calcula puntos.
    // GET por id: mapea Entrega -> EntregaResponse

    private ResiduoRepository residuoRepository;
    private CentroRepository centroRepository;
    private EntregaRepository entregaRepository;

    /**
     * Constructor para inyección de dependencias.
     * @param residuoRepository Repositorio para acceder a los datos de los residuos.
     * @param centroRepository Repositorio para acceder a los datos de los centros.
     * @param entregaRepository Repositorio para acceder a los datos de las entregas.
     */
    public EntregaService(ResiduoRepository residuoRepository, CentroRepository centroRepository,  EntregaRepository entregaRepository) {
        this.residuoRepository = residuoRepository;
        this.centroRepository = centroRepository;
        this.entregaRepository = entregaRepository;
    }

    /**
     * Método principal para procesar un lote de entregas.
     * Realiza las validaciones necesarias, calcula los puntos totales de cada entrega y guarda las entregas en la base de datos.
     * @param entregasBatchRequest El objeto que contiene la lista de entregas a procesar.
     * @return Un objeto EntregasImportResponse con el resumen del proceso, incluyendo el total de puntos importados y el número de entregas rechazadas.
     * @throws ApiException Si hay errores en los datos o si la normativa no está cargada.
     */
    @Transactional
    public EntregasImportResponse procesarEntrega(EntregasBatchRequest entregasBatchRequest){
        validaciones(entregasBatchRequest);
        EntregasImportResponse entregaImportResponse = new EntregasImportResponse();
        entregaImportResponse.setPuntosTotalesImportados(BigDecimal.ZERO);
        entregaImportResponse.setRechazadas(0);

        for(EntregaRequest entregaRequest : entregasBatchRequest.getEntregas()){

            Entrega entrega = new Entrega();

            Centro centro = centroRepository.findById(entregaRequest.getIdCentro())
                    .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "CENTRO_INEXISTENTE"));

            entrega.setIdEntrega(entregaRequest.getIdEntrega());
            entrega.setFechaHora(entregaRequest.getFechaHora());
            entrega.setIdUsuario(entregaRequest.getIdUsuario());
            entrega.setCentro(centro);
            entrega.setCanal(validarCanal(entregaRequest.getCanal()));

            BigDecimal puntosTotalesEntrega = BigDecimal.ZERO;

            for(EntregaItemRequest itemRequest : entregaRequest.getItems()){
                Residuo residuo = residuoRepository.findById(itemRequest.getIdResiduo()).orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "ITEM_INVALIDO"));

                BigDecimal puntosItem = BigDecimalUtil.scale2(residuo.getPuntosPorUnidad().multiply(itemRequest.getCantidad()));
                puntosTotalesEntrega = puntosTotalesEntrega.add(puntosItem);

                EntregaItem entregaItem = new EntregaItem(
                        residuo,
                        itemRequest.getCantidad(),
                        puntosItem
                );

                entrega.addItem(entregaItem);
            }

            puntosTotalesEntrega = BigDecimalUtil.scale2(puntosTotalesEntrega);
            entrega.setPuntosTotal(puntosTotalesEntrega);

            entregaRepository.save(entrega);

            entregaImportResponse.sumarEntrega();
            entregaImportResponse.setPuntosTotalesImportados(entregaImportResponse.getPuntosTotalesImportados().add(puntosTotalesEntrega));
        }

        return entregaImportResponse;

    }

    // VALIDACIONES

    /**
     * Valida el canal de entrega proporcionado. Si el canal es nulo, está en blanco o no coincide con los valores definidos en la enumeración CanalEntrega, se lanza una excepción con código 400.
     * @param canal El canal de entrega a validar.
     * @return El valor de CanalEntrega correspondiente al canal proporcionado, si es válido.
     * @throws ApiException Si el canal es inválido, se lanza una excepción con código 400.
     */
    public CanalEntrega validarCanal(String canal){
        if(canal == null || canal.isBlank()){
            throw new ApiException(HttpStatus.BAD_REQUEST, "REQUEST_INVALIDA");
        }
        try {
            return CanalEntrega.valueOf(canal.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "REQUEST_INVALIDA");
        }
    }

    /**
     * Realiza las validaciones necesarias para procesar un lote de entregas. Verifica que el request no sea nulo, que la normativa esté cargada, que no haya entregas duplicadas, que los centros existan y estén activos, y que los items sean válidos.
     * Si alguna de las validaciones falla, se lanza una ApiException con el código HTTP y mensaje correspondiente.
     * @param entregasBatchRequest El objeto que contiene la lista de entregas a validar.
     * @throws ApiException Si alguna de las validaciones falla, se lanza una excepción con el código HTTP y mensaje correspondiente.
     */
    public void validaciones(EntregasBatchRequest entregasBatchRequest){

        if(entregasBatchRequest == null || entregasBatchRequest.getEntregas() == null){
            throw new ApiException(HttpStatus.BAD_REQUEST, "REQUEST_INVALIDA");
        }

        if(!comprobarNormativa()){
            throw new ApiException(HttpStatus.CONFLICT, "NORMATIVA_NO_CARGADA");
        }

        if(comprobarIds(entregasBatchRequest)){
            throw new ApiException(HttpStatus.CONFLICT, "ENTREGA_DUPLICADA");
        }

        comprobarIdCentro(entregasBatchRequest);

        if(!validarItems(entregasBatchRequest)){
            throw new ApiException(HttpStatus.BAD_REQUEST, "ITEM_INVALIDO");
        }
    }

    /**
     * Comprueba si la normativa está cargada en la base de datos. Verifica que haya al menos un centro y un residuo registrados.
     * @return true si la normativa está cargada (hay al menos un centro y un residuo), false en caso contrario.
     */
    public boolean comprobarNormativa(){
        return centroRepository.count() > 0 && residuoRepository.count() > 0;
    }

    /**
     * Comprueba si alguna de las entregas en el lote tiene un ID que ya existe en la base de datos. Si se encuentra una entrega con un ID duplicado, se devuelve true.
     * @param entregasBatchRequest El objeto que contiene la lista de entregas a verificar.
     * @return true si se encuentra una entrega con un ID duplicado, false si no hay IDs duplicados.
     */
    public boolean comprobarIds(EntregasBatchRequest entregasBatchRequest){

        for(EntregaRequest entregaRequest : entregasBatchRequest.getEntregas()){
            if(entregaRepository.existsById(entregaRequest.getIdEntrega())){
                return true;
            }
        }
        return false;
    }

    /**
     * Comprueba que el ID del centro de cada entrega en el lote exista en la base de datos y que el centro esté activo. Si se encuentra un centro inexistente o inactivo, se lanza una ApiException con el código HTTP y mensaje correspondiente.
     * @param entregasBatchRequest El objeto que contiene la lista de entregas a verificar.
     * @throws ApiException Si se encuentra un centro inexistente o inactivo, se lanza una excepción con el código HTTP y mensaje correspondiente.
     */
    public void comprobarIdCentro(EntregasBatchRequest entregasBatchRequest){

        for(EntregaRequest entregaRequest : entregasBatchRequest.getEntregas()){
            Centro centro = centroRepository.findById(entregaRequest.getIdCentro())
                    .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "CENTRO_INEXISTENTE"));

            if(!centro.getActivo()){
                throw new ApiException(HttpStatus.BAD_REQUEST, "CENTRO_INACTIVO");
            }
        }
    }

    /**
     * Valida los items de cada entrega en el lote. Verifica que cada entrega tenga al menos un item, que cada item tenga un ID de residuo válido, que el residuo esté activo y que la cantidad sea mayor a cero. Si alguna de las validaciones falla, se lanza una ApiException con el código HTTP y mensaje correspondiente.
     * @param entregasBatchRequest El objeto que contiene la lista de entregas a validar.
     * @return true si todos los items son válidos, false si alguna entrega no tiene items.
     * @throws ApiException Si alguna de las validaciones falla, se lanza una excepción con el código HTTP y mensaje correspondiente.
     */
    public boolean validarItems(EntregasBatchRequest entregasBatchRequest){

        List<EntregaRequest> entregas = entregasBatchRequest.getEntregas();

        if(entregas.isEmpty()){
            return false;
        }
            for(EntregaRequest entregaRequest : entregas){
                List<EntregaItemRequest> items = entregaRequest.getItems();

                if(items == null || items.isEmpty()){
                    return false;
                }

                for(EntregaItemRequest entregaItemRequest : items){
                    validarItem(entregaItemRequest);
                }
            }
            return true;
    }

    /**
     * Valida un item de entrega. Verifica que el item no sea nulo, que tenga un ID de residuo válido, que el residuo esté activo y que la cantidad sea mayor a cero. Si alguna de las validaciones falla, se lanza una ApiException con el código HTTP y mensaje correspondiente.
     * @param item El objeto EntregaItemRequest que representa el item a validar.
     * @throws ApiException Si alguna de las validaciones falla, se lanza una excepción con el código HTTP y mensaje correspondiente.
     */
    public void validarItem(EntregaItemRequest item){

        if(item == null || item.getIdResiduo() == null || item.getIdResiduo().isBlank()){
            throw new ApiException(HttpStatus.BAD_REQUEST, "ITEM_INVALIDO");
        }

        Residuo residuo = residuoRepository.findById(item.getIdResiduo())
                .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "ITEM_INVALIDO"));

        if(!residuo.isActivo() || item.getCantidad() == null || BigDecimalUtil.compararMinimo(item.getCantidad())){
            throw new ApiException(HttpStatus.BAD_REQUEST, "ITEM_INVALIDO");
        }
    }

    /**
     * Consulta una entrega por su ID. Busca la entrega en la base de datos y, si se encuentra, mapea sus datos a un objeto EntregaResponse que incluye los detalles de la entrega y sus items asociados. Si no se encuentra la entrega, se lanza una ApiException con código 404.
     * @param id El ID de la entrega a consultar.
     * @return Un objeto EntregaResponse con los detalles de la entrega y sus items asociados.
     * @throws ApiException Si no se encuentra la entrega, se lanza una excepción con código 404.
     */
    public EntregaResponse consultarEntrega(String id){

        Entrega entrega = entregaRepository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "ENTREGA_NO_ENCONTRADA"));

        List<EntregaItemResponse> items = new ArrayList<>();

        for(EntregaItem entregaItem : entrega.getItems()){
            EntregaItemResponse itemResponse = new EntregaItemResponse(
                    entregaItem.getResiduo().getIdResiduo(),
                    entregaItem.getCantidad(),
                    entregaItem.getPuntosItem()
            );

            items.add(itemResponse);
        }

        EntregaResponse entregaResponse = new EntregaResponse(
                entrega.getIdEntrega(),
                entrega.getFechaHora(),
                entrega.getIdUsuario(),
                entrega.getCentro().getIdCentro(),
                entrega.getCanal(),
                entrega.getPuntosTotal(),
                items
            );

        return entregaResponse;

    }


}
