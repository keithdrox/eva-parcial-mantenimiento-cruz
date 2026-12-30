/*   */ package contable;
/*   */ public class Facturacion {
/*   */   public static double calcular(double subtotal, double descuento) {
            // Corrección: el IVA se calculaba sobre el subtotal y debe ser sobre la base imponible.
            double base = subtotal - descuento;
/* 4 */     return base + base * 0.15;
/*   */   }
/*   */ }


/* Location:              C:\Users\justy\OneDrive\Escritorio\Evaluación parcial\SistemaGestionContable.jar!\contable\Facturacion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */