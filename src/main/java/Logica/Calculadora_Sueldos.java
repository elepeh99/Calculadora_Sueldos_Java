/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Logica;

/**
 *
 * @author miguel
 */
public class Calculadora_Sueldos {

    public static final double MOVILIZACION = 20000;
    public static final double COLACION = 30000;
    public static final double TASA_FONASA = 0.07;
    
    public static double[] calcularLiquidacion(
            double sueldoBase, 
            boolean tieneBono, 
            boolean tieneMovilizacion, 
            boolean tieneColacion, 
            double tasaAFP, 
            double tasaSalud) {

       
        double bono = tieneBono ? (sueldoBase * 0.10) : 0.0;                //bono siesque corresponde (10%)
        
        double sueldoImponible = sueldoBase + bono;                         //sueldo base + bono

        double asignaciones = 0.0;
        if (tieneMovilizacion) asignaciones += MOVILIZACION;
        if (tieneColacion) asignaciones += COLACION;

        double totalHaberes = sueldoImponible + asignaciones;

        double descuentoAFP = sueldoImponible * tasaAFP;
        double descuentoSalud = sueldoImponible * tasaSalud;
        
        double totalDescuentos = descuentoAFP + descuentoSalud;

        double sueldoLiquido = totalHaberes - totalDescuentos;

        return new double[] { totalHaberes, totalDescuentos, sueldoLiquido };
    }
    
    public static double obtenerTasaAFP(String nombreAFP) {
        switch (nombreAFP) {
            case "Habitat": return 0.127;   // 12.7%
            case "Provida": return 0.129;   // 12.9%
            case "Capital": return 0.125;   // 12.5%
            case "Modelo":  return 0.122;   // 12.2%
            case "Cuprum":  return 0.130;   // 13.0%
            default: return 0.12; 
        }
    }
}
