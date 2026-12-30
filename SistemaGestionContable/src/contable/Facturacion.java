/*   */ package contable;
/*   */ public class Facturacion {
/*   */   public static double calcular(double subtotal, double descuento) {
/*   */     double base = subtotal - descuento;
/*   */     return base + base * 0.15D;
/*   */   }
/*   */ }


/* Location:              C:\Users\1EHP1895\Downloads\archivo2026122915556\Evaluación parcial\SistemaGestionContable.jar!\contable\Facturacion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */