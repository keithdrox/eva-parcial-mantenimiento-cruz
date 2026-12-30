/*   */ package contable;
/*   */ public class Descuentos {
/*   */   public static double calcular(double precio, double porcentaje) {
            // Corrección: el descuento se sumaba al precio y debe restarse.
/* 4 */     return precio - precio * porcentaje / 100.0;
/*   */   }
/*   */ }


/* Location:              C:\Users\justy\OneDrive\Escritorio\Evaluación parcial\SistemaGestionContable.jar!\contable\Descuentos.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */