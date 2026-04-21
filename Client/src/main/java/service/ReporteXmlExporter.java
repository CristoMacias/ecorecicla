package service;

import model.ReporteMensualResponse;
import model.ReporteResiduoDto;
import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;
import util.FileUtil;

/**
 * Servicio para exportar un ReporteMensualResponse a un archivo XML.
 * Utiliza JDOM2 para construir el XML y FileUtil para escribir el archivo.
 */
public class ReporteXmlExporter {
    // Construye XML con JDOM2 a partir del ReporteMensualResponse.
    //  # writeXml(): persiste archivo en data/salida.

    /**
     * Escribe un ReporteMensualResponse en un archivo XML con el formato especificado.
     *
     * @param reporte       el reporte mensual a exportar
     * @param nombreArchivo el nombre del archivo XML de salida
     * @throws Exception si ocurre un error durante la generación o escritura del XML
     */
    public static void writeXml(ReporteMensualResponse reporte, String nombreArchivo) throws Exception {

        Element raiz = new Element("reporteMensual");
        raiz.setAttribute("mes", reporte.getMes());

        Element centro = new Element("centro");
        centro.setAttribute("id", reporte.getCentro().getIdCentro());
        centro.setText(reporte.getCentro().getNombre());
        raiz.addContent(centro);

        Element totalEntregas = new Element("totalEntregas");
        totalEntregas.setText(String.valueOf(reporte.getTotalEntregas()));
        raiz.addContent(totalEntregas);

        Element puntosTotales = new Element("puntosTotales");
        puntosTotales.setText(reporte.getPuntosTotales().toString());
        raiz.addContent(puntosTotales);

        Element residuos = new Element("residuos");

        if (reporte.getPorResiduo() != null) {
            for (ReporteResiduoDto r : reporte.getPorResiduo()) {
                Element residuo = new Element("residuo");
                residuo.setAttribute("id", r.getIdResiduo());
                residuo.setAttribute("unidad", r.getUnidad());

                Element nombre = new Element("nombre");
                nombre.setText(r.getNombre());
                residuo.addContent(nombre);

                Element cantidadTotal = new Element("cantidadTotal");
                cantidadTotal.setText(r.getCantidadTotal().toString());
                residuo.addContent(cantidadTotal);

                Element puntosTotal = new Element("puntosTotal");
                puntosTotal.setText(r.getPuntosTotal().toString());
                residuo.addContent(puntosTotal);

                residuos.addContent(residuo);
            }
        }

        raiz.addContent(residuos);

        Document document = new Document(raiz);

        XMLOutputter outputter = new XMLOutputter(Format.getPrettyFormat());
        String xml = outputter.outputString(document);

        FileUtil.escribirTexto(nombreArchivo, xml);
    }
}
