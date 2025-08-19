
public class DiscountManager {
    
    
    private static final DiscountManager instance = new DiscountManager();
    
    
    private double descuentoGeneral;
    private double descuentoVIP;
    private double descuentoTemporada;
    
    
    private DiscountManager() {
        
        this.descuentoGeneral = 0.10;    // 10% descuento general
        this.descuentoVIP = 0.20;        // 20% descuento VIP
        this.descuentoTemporada = 0.15;  // 15% descuento de temporada
        
        System.out.println("DiscountManager inicializado con descuentos por defecto");
    }
    
    
    public static DiscountManager getInstance() {
        return instance;
    }
    
    
    public double aplicarDescuentoGeneral(double precio) {
        double precioConDescuento = precio * (1 - descuentoGeneral);
        System.out.println("Descuento general aplicado: " + (descuentoGeneral * 100) + "%");
        System.out.println("Precio original: $" + precio + " -> Precio final: $" + precioConDescuento);
        return precioConDescuento;
    }
    
    
    public double aplicarDescuentoVIP(double precio) {
        double precioConDescuento = precio * (1 - descuentoVIP);
        System.out.println("Descuento VIP aplicado: " + (descuentoVIP * 100) + "%");
        System.out.println("Precio original: $" + precio + " -> Precio final: $" + precioConDescuento);
        return precioConDescuento;
    }
    
    
    public double aplicarDescuentoTemporada(double precio) {
        double precioConDescuento = precio * (1 - descuentoTemporada);
        System.out.println("Descuento de temporada aplicado: " + (descuentoTemporada * 100) + "%");
        System.out.println("Precio original: $" + precio + " -> Precio final: $" + precioConDescuento);
        return precioConDescuento;
    }
    
    
    public void setDescuentoGeneral(double nuevoDescuento) {
        if (nuevoDescuento >= 0.0 && nuevoDescuento <= 1.0) {
            this.descuentoGeneral = nuevoDescuento;
            System.out.println("Descuento general actualizado a: " + (nuevoDescuento * 100) + "%");
        } else {
            System.out.println("Error: El descuento debe estar entre 0% y 100%");
        }
    }
    
    
    public void setDescuentoVIP(double nuevoDescuento) {
        if (nuevoDescuento >= 0.0 && nuevoDescuento <= 1.0) {
            this.descuentoVIP = nuevoDescuento;
            System.out.println("Descuento VIP actualizado a: " + (nuevoDescuento * 100) + "%");
        } else {
            System.out.println("Error: El descuento debe estar entre 0% y 100%");
        }
    }
    
    
    public void setDescuentoTemporada(double nuevoDescuento) {
        if (nuevoDescuento >= 0.0 && nuevoDescuento <= 1.0) {
            this.descuentoTemporada = nuevoDescuento;
            System.out.println("Descuento de temporada actualizado a: " + (nuevoDescuento * 100) + "%");
        } else {
            System.out.println("Error: El descuento debe estar entre 0% y 100%");
        }
    }
    
   
    public void mostrarDescuentos() {
        System.out.println("\n=== DESCUENTOS CONFIGURADOS ===");
        System.out.println("Descuento General: " + (descuentoGeneral * 100) + "%");
        System.out.println("Descuento VIP: " + (descuentoVIP * 100) + "%");
        System.out.println("Descuento de Temporada: " + (descuentoTemporada * 100) + "%");
        System.out.println("===============================\n");
    }
    
    //-- Get--
    public double getDescuentoGeneral() {
        return descuentoGeneral;
    }
    
    public double getDescuentoVIP() {
        return descuentoVIP;
    }
    
    public double getDescuentoTemporada() {
        return descuentoTemporada;
    }
}