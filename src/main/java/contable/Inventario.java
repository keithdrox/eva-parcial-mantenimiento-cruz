/*   */ package contable;
/*   */ public class Inventario {
/*   */   public static double calcular(double stock, double vendidos) {
            // Corrección: las unidades vendidas se sumaban al stock y deben restarse.
/* 4 */     return stock - vendidos;
/*   */   }
/*   */ }


/* Location:              C:\Users\justy\OneDrive\Escritorio\Evaluación parcial\SistemaGestionContable.jar!\contable\Inventario.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */