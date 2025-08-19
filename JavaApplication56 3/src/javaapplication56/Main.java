
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("SISTEMA DE PEDIDOS ONLINE");
        System.out.println("TIENDA DE ROPA - GESTIÓN DE DESCUENTOS");
        System.out.println("=================================\n");
        
        
        System.out.println("1. DEMOSTRACIÓN DEL PATRÓN SINGLETON");
        System.out.println("------------------------------------");
        
       
        DiscountManager manager1 = DiscountManager.getInstance();
        DiscountManager manager2 = DiscountManager.getInstance();
        DiscountManager manager3 = DiscountManager.getInstance();
        
        
        System.out.println("¿manager1 == manager2? " + (manager1 == manager2));
        System.out.println("¿manager2 == manager3? " + (manager2 == manager3));
        System.out.println("¿manager1 == manager3? " + (manager1 == manager3));
        System.out.println("Hash de manager1: " + manager1.hashCode());
        System.out.println("Hash de manager2: " + manager2.hashCode());
        System.out.println("Hash de manager3: " + manager3.hashCode());
        
        System.out.println("\n✓ CONFIRMADO: Solo existe una instancia de DiscountManager\n");
        
        
        DiscountManager discountManager = DiscountManager.getInstance();
        
        
        discountManager.mostrarDescuentos();
        
        
        System.out.println("2. SIMULACIÓN DE PEDIDOS");
        System.out.println("------------------------");
        
        System.out.println("\n--- CLIENTE REGULAR ---");
        double precioProducto1 = 50000; 
        double precioFinal1 = discountManager.aplicarDescuentoGeneral(precioProducto1);
        
        System.out.println("\n--- CLIENTE VIP ---");
        double precioProducto2 = 120000; 
        double precioFinal2 = discountManager.aplicarDescuentoVIP(precioProducto2);
        
        System.out.println("\n--- OFERTA DE TEMPORADA ---");
        double precioProducto3 = 80000; 
        double precioFinal3 = discountManager.aplicarDescuentoTemporada(precioProducto3);
        
        
        System.out.println("\n3. MODIFICACIÓN DE DESCUENTOS");
        System.out.println("-----------------------------");
        
        discountManager.setDescuentoVIP(0.25); 
        discountManager.setDescuentoTemporada(0.30); 
        
        discountManager.mostrarDescuentos();
        
        
        System.out.println("--- APLICANDO NUEVOS DESCUENTOS ---");
        
        
        System.out.println("\nCliente VIP con descuento actualizado:");
        double precioFinal4 = discountManager.aplicarDescuentoVIP(100000);
        
        
        System.out.println("\nOferta especial de temporada:");
        double precioFinal5 = discountManager.aplicarDescuentoTemporada(75000);
        
        
        System.out.println("\n4. RESUMEN DE PEDIDOS PROCESADOS");
        System.out.println("--------------------------------");
        System.out.println("Total de ahorros generados:");
        
        double ahorroTotal = (precioProducto1 - precioFinal1) + 
                           (precioProducto2 - precioFinal2) + 
                           (precioProducto3 - precioFinal3) + 
                           (100000 - precioFinal4) + 
                           (75000 - precioFinal5);
        
        System.out.println("Ahorro total para los clientes: $" + String.format("%.2f", ahorroTotal));
        
        System.out.println("\n=================================");
        System.out.println("EL SISTEMA ESTÁ FUNCIONANDO CORRECTAMENTE");
        System.out.println("PATRÓN SINGLETON IMPLEMENTADO Y CORRIENDO ");
        System.out.println("=================================");
    }
}