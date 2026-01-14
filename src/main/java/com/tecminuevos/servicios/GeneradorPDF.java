package com.tecminuevos.servicios;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.tecminuevos.modelo.*;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GeneradorPDF {
    
    private static final BaseColor ROJO_MAZDA = new BaseColor(204, 0, 0);
    private static final BaseColor GRIS_OSCURO = new BaseColor(51, 51, 51);
    private static final BaseColor GRIS_CLARO = new BaseColor(245, 245, 245);
    private static final BaseColor AZUL_INFO = new BaseColor(33, 150, 243);
    
    public static void generarTicket(Ticket ticket, String nombreArchivo) {
        try {
            Document documento = new Document(PageSize.LETTER, 40, 40, 50, 50);
            PdfWriter.getInstance(documento, new FileOutputStream(nombreArchivo));
            
            documento.open();
            
            // ============= ENCABEZADO PREMIUM =============
            agregarEncabezado(documento);
            
            // ============= INFORMACIÓN DEL TICKET =============
            agregarInfoTicket(documento, ticket);
            
            // ============= DETALLE DE VEHÍCULOS =============
            for (int i = 0; i < ticket.getVehiculos().size(); i++) {
                Vehiculo v = ticket.getVehiculos().get(i);
                agregarDetalleVehiculo(documento, v, i + 1);
                documento.add(new Paragraph(" "));
            }
            
            // ============= RESUMEN FINANCIERO =============
            agregarResumenFinanciero(documento, ticket);
            
            // ============= INFORMACIÓN ADICIONAL =============
            agregarInfoAdicional(documento);
            
            // ============= PIE DE PÁGINA =============
            agregarPiePagina(documento);
            
            documento.close();
            System.out.println("✓ PDF generado correctamente: " + nombreArchivo);
            
        } catch (Exception e) {
            System.err.println("✗ Error al generar PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void agregarEncabezado(Document doc) throws DocumentException {
        // Fondo rojo del header
        PdfPTable headerBg = new PdfPTable(1);
        headerBg.setWidthPercentage(100);
        PdfPCell bgCell = new PdfPCell();
        bgCell.setBackgroundColor(ROJO_MAZDA);
        bgCell.setBorder(Rectangle.NO_BORDER);
        bgCell.setPadding(20);
        
        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 28, BaseColor.WHITE);
        Paragraph titulo = new Paragraph("TECMINUEVOS", fuenteTitulo);
        titulo.setAlignment(Element.ALIGN_CENTER);
        
        Font fuenteSubtitulo = FontFactory.getFont(FontFactory.HELVETICA, 11, BaseColor.WHITE);
        Paragraph subtitulo = new Paragraph("Tu mejor elección en vehículos nuevos y seminuevos", fuenteSubtitulo);
        subtitulo.setAlignment(Element.ALIGN_CENTER);
        subtitulo.setSpacingBefore(5);
        
        bgCell.addElement(titulo);
        bgCell.addElement(subtitulo);
        headerBg.addCell(bgCell);
        
        doc.add(headerBg);
        doc.add(new Paragraph(" "));
    }
    
    private static void agregarInfoTicket(Document doc, Ticket ticket) throws DocumentException {
        PdfPTable tabla = new PdfPTable(2);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{1, 1});
        
        Font fuenteLabel = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, GRIS_OSCURO);
        Font fuenteValor = FontFactory.getFont(FontFactory.HELVETICA, 10, GRIS_OSCURO);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        // Ticket No
        PdfPCell cellTicket = new PdfPCell();
        cellTicket.setBorder(Rectangle.BOTTOM);
        cellTicket.setBorderColor(BaseColor.LIGHT_GRAY);
        cellTicket.setPadding(8);
        cellTicket.addElement(new Phrase("TICKET No:", fuenteLabel));
        cellTicket.addElement(new Phrase(ticket.getId(), fuenteValor));
        tabla.addCell(cellTicket);
        
        // Fecha
        PdfPCell cellFecha = new PdfPCell();
        cellFecha.setBorder(Rectangle.BOTTOM);
        cellFecha.setBorderColor(BaseColor.LIGHT_GRAY);
        cellFecha.setPadding(8);
        cellFecha.addElement(new Phrase("FECHA:", fuenteLabel));
        cellFecha.addElement(new Phrase(ticket.getFecha().format(formatter), fuenteValor));
        tabla.addCell(cellFecha);
        
        // Cliente
        PdfPCell cellCliente = new PdfPCell();
        cellCliente.setBorder(Rectangle.BOTTOM);
        cellCliente.setBorderColor(BaseColor.LIGHT_GRAY);
        cellCliente.setPadding(8);
        cellCliente.addElement(new Phrase("CLIENTE:", fuenteLabel));
        cellCliente.addElement(new Phrase(ticket.getCliente(), fuenteValor));
        tabla.addCell(cellCliente);
        
        // Vendedor
        PdfPCell cellVendedor = new PdfPCell();
        cellVendedor.setBorder(Rectangle.BOTTOM);
        cellVendedor.setBorderColor(BaseColor.LIGHT_GRAY);
        cellVendedor.setPadding(8);
        cellVendedor.addElement(new Phrase("VENDEDOR:", fuenteLabel));
        cellVendedor.addElement(new Phrase("TecmiNuevos Sales", fuenteValor));
        tabla.addCell(cellVendedor);
        
        doc.add(tabla);
        doc.add(new Paragraph(" "));
        doc.add(new Paragraph(" "));
    }
    
    private static void agregarDetalleVehiculo(Document doc, Vehiculo v, int numero) throws DocumentException {
        // Título del vehículo
        Font fuenteTituloVehiculo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, ROJO_MAZDA);
        Paragraph tituloVeh = new Paragraph(String.format("━━━ VEHÍCULO #%d ━━━", numero), fuenteTituloVehiculo);
        doc.add(tituloVeh);
        doc.add(new Paragraph(" ", FontFactory.getFont(FontFactory.HELVETICA, 5)));
        
        // Card del vehículo
        PdfPTable cardVehiculo = new PdfPTable(1);
        cardVehiculo.setWidthPercentage(100);
        PdfPCell card = new PdfPCell();
        card.setBackgroundColor(GRIS_CLARO);
        card.setPadding(15);
        card.setBorder(Rectangle.BOX);
        card.setBorderColor(BaseColor.LIGHT_GRAY);
        card.setBorderWidth(1.5f);
        
        Font fuenteNombreVeh = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, GRIS_OSCURO);
        Font fuenteEspec = FontFactory.getFont(FontFactory.HELVETICA, 10, GRIS_OSCURO);
        Font fuentePrecio = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, ROJO_MAZDA);
        
        // Nombre del vehículo
        Paragraph nombreVeh = new Paragraph(v.getMarca() + " " + v.getModelo() + " " + v.getAño(), fuenteNombreVeh);
        nombreVeh.setSpacingAfter(10);
        card.addElement(nombreVeh);
        
        // Especificaciones
        PdfPTable especTable = new PdfPTable(2);
        especTable.setWidthPercentage(100);
        especTable.setWidths(new float[]{1, 1});
        
        agregarEspecificacion(especTable, "Tipo:", v.getTipo(), fuenteEspec);
        agregarEspecificacion(especTable, "Color:", v.getColor(), fuenteEspec);
        agregarEspecificacion(especTable, "Motor:", v.getMotor(), fuenteEspec);
        agregarEspecificacion(especTable, "Transmisión:", v.getTransmision(), fuenteEspec);
        agregarEspecificacion(especTable, "Combustible:", v.getCombustible(), fuenteEspec);
        agregarEspecificacion(especTable, "Pasajeros:", String.valueOf(v.getPasajeros()), fuenteEspec);
        
        // Info específica según tipo de vehículo
        if (v instanceof VehiculoSeminuevo) {
            VehiculoSeminuevo seminuevo = (VehiculoSeminuevo) v;
            agregarEspecificacion(especTable, "Kilometraje:", String.format("%,d km", seminuevo.getKilometraje()), fuenteEspec);
            agregarEspecificacion(especTable, "Condición:", "Seminuevo", fuenteEspec);
        } else if (v instanceof VehiculoNuevo) {
            agregarEspecificacion(especTable, "Garantía:", "Garantía de fábrica", fuenteEspec);
            agregarEspecificacion(especTable, "Condición:", "0 km - Nuevo", fuenteEspec);
        }
        
        card.addElement(especTable);
        
        // EXTRAS (solo para vehículos nuevos)
        if (v instanceof VehiculoNuevo) {
            VehiculoNuevo nuevo = (VehiculoNuevo) v;
            List<Extra> extras = nuevo.getExtras();
            
            if (extras != null && !extras.isEmpty()) {
                Paragraph tituloExtras = new Paragraph("\nEXTRAS INCLUIDOS:", 
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, ROJO_MAZDA));
                tituloExtras.setSpacingBefore(10);
                card.addElement(tituloExtras);
                
                for (Extra extra : extras) {
                    Font fuenteExtra = FontFactory.getFont(FontFactory.HELVETICA, 9, GRIS_OSCURO);
                    Paragraph pExtra = new Paragraph(
                        String.format("  ✓ %s - $%.2f MXN", extra.getNombre(), extra.getPrecio()),
                        fuenteExtra
                    );
                    pExtra.setSpacingBefore(3);
                    card.addElement(pExtra);
                }
            }
        }
        
        // Precio
        Paragraph precio = new Paragraph(
            String.format("\nPRECIO FINAL: $%.2f MXN", v.calcularPrecioFinal()),
            fuentePrecio
        );
        precio.setSpacingBefore(10);
        card.addElement(precio);
        
        cardVehiculo.addCell(card);
        doc.add(cardVehiculo);
    }
    
    private static void agregarEspecificacion(PdfPTable tabla, String label, String valor, Font fuente) {
        Font fuenteBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, GRIS_OSCURO);
        
        PdfPCell cellLabel = new PdfPCell(new Phrase(label, fuenteBold));
        cellLabel.setBorder(Rectangle.NO_BORDER);
        cellLabel.setPadding(4);
        
        PdfPCell cellValor = new PdfPCell(new Phrase(valor, fuente));
        cellValor.setBorder(Rectangle.NO_BORDER);
        cellValor.setPadding(4);
        
        tabla.addCell(cellLabel);
        tabla.addCell(cellValor);
    }
    
    private static void agregarResumenFinanciero(Document doc, Ticket ticket) throws DocumentException {
        doc.add(new Paragraph(" "));
        
        Font fuenteTituloResumen = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, ROJO_MAZDA);
        Paragraph tituloResumen = new Paragraph("━━━ RESUMEN FINANCIERO ━━━", fuenteTituloResumen);
        doc.add(tituloResumen);
        doc.add(new Paragraph(" ", FontFactory.getFont(FontFactory.HELVETICA, 5)));
        
        PdfPTable tabla = new PdfPTable(2);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{3, 1});
        
        Font fuenteConcepto = FontFactory.getFont(FontFactory.HELVETICA, 12, GRIS_OSCURO);
        Font fuenteMonto = FontFactory.getFont(FontFactory.HELVETICA, 12, GRIS_OSCURO);
        Font fuenteTotal = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.WHITE);
        
        // Subtotal
        agregarFilaResumen(tabla, "Subtotal:", String.format("$%.2f", ticket.getSubtotal()), 
                          fuenteConcepto, fuenteMonto, BaseColor.WHITE);
        
        // IVA
        agregarFilaResumen(tabla, "IVA (16%):", String.format("$%.2f", ticket.getIva()), 
                          fuenteConcepto, fuenteMonto, BaseColor.WHITE);
        
        // Total (con fondo rojo)
        agregarFilaResumen(tabla, "TOTAL A PAGAR:", String.format("$%.2f MXN", ticket.getTotal()), 
                          fuenteTotal, fuenteTotal, ROJO_MAZDA);
        
        doc.add(tabla);
    }
    
    private static void agregarFilaResumen(PdfPTable tabla, String concepto, String monto, 
                                           Font fuenteConcepto, Font fuenteMonto, BaseColor bgColor) {
        PdfPCell cellConcepto = new PdfPCell(new Phrase(concepto, fuenteConcepto));
        cellConcepto.setBackgroundColor(bgColor);
        cellConcepto.setBorder(Rectangle.BOX);
        cellConcepto.setBorderColor(BaseColor.LIGHT_GRAY);
        cellConcepto.setPadding(10);
        
        PdfPCell cellMonto = new PdfPCell(new Phrase(monto, fuenteMonto));
        cellMonto.setBackgroundColor(bgColor);
        cellMonto.setBorder(Rectangle.BOX);
        cellMonto.setBorderColor(BaseColor.LIGHT_GRAY);
        cellMonto.setPadding(10);
        cellMonto.setHorizontalAlignment(Element.ALIGN_RIGHT);
        
        tabla.addCell(cellConcepto);
        tabla.addCell(cellMonto);
    }
    
    private static void agregarInfoAdicional(Document doc) throws DocumentException {
        doc.add(new Paragraph(" "));
        
        PdfPTable infoBox = new PdfPTable(1);
        infoBox.setWidthPercentage(100);
        PdfPCell cell = new PdfPCell();
        cell.setBackgroundColor(new BaseColor(230, 245, 255));
        cell.setBorder(Rectangle.BOX);
        cell.setBorderColor(AZUL_INFO);
        cell.setBorderWidth(2);
        cell.setPadding(15);
        
        Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, AZUL_INFO);
        Font fuenteTexto = FontFactory.getFont(FontFactory.HELVETICA, 9, GRIS_OSCURO);
        
        Paragraph titulo = new Paragraph("ℹ️ INFORMACIÓN IMPORTANTE", fuenteTitulo);
        titulo.setSpacingAfter(8);
        cell.addElement(titulo);
        
        cell.addElement(new Phrase("• Garantía de fábrica aplicable según el fabricante\n", fuenteTexto));
        cell.addElement(new Phrase("• Todos los precios incluyen IVA\n", fuenteTexto));
        cell.addElement(new Phrase("• Formas de pago: Efectivo, transferencia, crédito automotriz\n", fuenteTexto));
        cell.addElement(new Phrase("• Servicio de entrega a domicilio disponible\n", fuenteTexto));
        cell.addElement(new Phrase("• Consulte condiciones y restricciones en TecmiNuevos", fuenteTexto));
        
        infoBox.addCell(cell);
        doc.add(infoBox);
    }
    
    private static void agregarPiePagina(Document doc) throws DocumentException {
        doc.add(new Paragraph(" "));
        
        Font fuentePie = FontFactory.getFont(FontFactory.HELVETICA, 9, BaseColor.GRAY);
        Font fuentePieBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, GRIS_OSCURO);
        
        Paragraph linea = new Paragraph("═══════════════════════════════════════════════════════", fuentePie);
        linea.setAlignment(Element.ALIGN_CENTER);
        doc.add(linea);
        
        Paragraph contacto = new Paragraph("TECMINUEVOS", fuentePieBold);
        contacto.setAlignment(Element.ALIGN_CENTER);
        contacto.setSpacingBefore(5);
        doc.add(contacto);
        
        Paragraph info = new Paragraph("📍 Av. Principal #123, Ciudad | ☎️ Tel: (55) 1234-5678 | 📧 ventas@tecminuevos.com", fuentePie);
        info.setAlignment(Element.ALIGN_CENTER);
        doc.add(info);
        
        Paragraph web = new Paragraph("🌐 www.tecminuevos.com | Síguenos en redes sociales @TecmiNuevos", fuentePie);
        web.setAlignment(Element.ALIGN_CENTER);
        doc.add(web);
        
        Paragraph gracias = new Paragraph("\n¡Gracias por su compra! Esperamos verle pronto.", fuentePieBold);
        gracias.setAlignment(Element.ALIGN_CENTER);
        doc.add(gracias);
    }
}
