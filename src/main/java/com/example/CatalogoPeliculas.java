package com.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;

public class CatalogoPeliculas {
    private final String rutaArchivo;

    public CatalogoPeliculas(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    // Métodos para leer/guardar el documento, son reutilizables en los metodos para las opciones de menú.

    private Document cargarDocumento() throws JDOMException, IOException {
        File file = new File(rutaArchivo);
        SAXBuilder saxBuilder = new SAXBuilder();
        return saxBuilder.build(file);
    }

    private void guardarDocumento(Document document) throws IOException {
        XMLOutputter xmlOutputter = new XMLOutputter(Format.getPrettyFormat());
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            xmlOutputter.output(document, writer);
        }
    }
    
    // Métodos para las opciones del menú.

    public List<Pelicula> obtenerTodas() {
        List<Pelicula> lista = new ArrayList<>();
        try {
            Document doc = cargarDocumento();
            Element raiz = doc.getRootElement();

            for (Element elem : raiz.getChildren("pelicula")) {
                String id = elem.getChildText("id").trim();
                String titulo = elem.getChildText("titulo").trim();
                String director = elem.getChildText("director").trim();
                String anio = elem.getChildText("anio").trim();
                String genero = elem.getChildText("genero").trim();

                lista.add(new Pelicula(id, titulo, director, anio, genero));
            }
        } catch (JDOMException | IOException e) {
            System.err.println("Error de lectura en el XML: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Formato numerico no valido en el XML: " + e.getMessage());
        }
        return lista;
    }

    public Pelicula buscarPorId(int id) {
        try {
            Document doc = cargarDocumento();
            Element raiz = doc.getRootElement();

            for (Element elem : raiz.getChildren("pelicula")) {
                int idActual = Integer.parseInt(elem.getChildText("id").trim());
                if (idActual == id) {
                    return new Pelicula(
                            elem.getChildText("id").trim(),
                            elem.getChildText("titulo").trim(),
                            elem.getChildText("director").trim(),
                            elem.getChildText("anio").trim(),
                            elem.getChildText("genero").trim()
                    );
                }
            }
        } catch (IOException | NumberFormatException | JDOMException e) {
            System.err.println("Error al buscar: " + e.getMessage());
        }
        return null;
    }

    public boolean agregarPelicula(String titulo, String director, int anio, String genero) {
        try {
            Document doc = cargarDocumento();
            Element raiz = doc.getRootElement();

            int maxId = 0;
            for (Element elem : raiz.getChildren("pelicula")) {
                int idActual = Integer.parseInt(elem.getChildText("id").trim());
                if (idActual > maxId) {
                    maxId = idActual;
                }
            }
            int nuevoId = maxId + 1;

            Element nuevaPel = new Element("pelicula");
            nuevaPel.addContent(new Element("id").setText(String.valueOf(nuevoId)));
            nuevaPel.addContent(new Element("titulo").setText(titulo));
            nuevaPel.addContent(new Element("director").setText(director));
            nuevaPel.addContent(new Element("anio").setText(String.valueOf(anio)));
            nuevaPel.addContent(new Element("genero").setText(genero));

            raiz.addContent(nuevaPel);
            guardarDocumento(doc);
            System.out.println("Registrada con ID: " + nuevoId);
            return true;

        } catch (JDOMException | IOException e) {
            System.err.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }

    public boolean modificarPelicula(int id, String nuevoTitulo, String nuevoDirector, int nuevoAnio, String nuevoGenero) {
        try {
            Document doc = cargarDocumento();
            Element raiz = doc.getRootElement();

            for (Element elem : raiz.getChildren("pelicula")) {
                if (Integer.parseInt(elem.getChildText("id").trim()) == id) {
                    elem.getChild("titulo").setText(nuevoTitulo);
                    elem.getChild("director").setText(nuevoDirector);
                    elem.getChild("anio").setText(String.valueOf(nuevoAnio));
                    elem.getChild("genero").setText(nuevoGenero);

                    guardarDocumento(doc);
                    return true;
                }
            }
        } catch (JDOMException | IOException e) {
            System.err.println("Error al modificar: " + e.getMessage());
        }
        return false;
    }

    public boolean eliminarPelicula(int id) {
        try {
            Document doc = cargarDocumento();
            Element raiz = doc.getRootElement();

            Iterator<Element> iterator = raiz.getChildren("pelicula").iterator();
            while (iterator.hasNext()) {
                Element elem = iterator.next();
                if (Integer.parseInt(elem.getChildText("id").trim()) == id) {
                    iterator.remove();
                    guardarDocumento(doc);
                    return true;
                }
            }
        } catch (JDOMException | IOException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
        return false;
    }
}   