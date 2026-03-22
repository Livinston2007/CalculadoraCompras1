/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoracompras1;
import java.util.Scanner;

public class CalculadoraCompras1 {

    
    public static double calcularSubtotal(double precio, int cantidad) {
        return precio * cantidad; 
    }

    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        
        double totalCompra = 0; 
        String respuesta = "si"; 

        System.out.println(" CALCULADORA DE COMPRAS ");

     
        while (respuesta.equalsIgnoreCase("si")) {
            
            System.out.print("Ingrese el precio del producto: ");
            double p = Sc.nextDouble();
            
            System.out.print("¿Cuántas unidades lleva?: ");
            int c = Sc.nextInt();

           
            double subtotal = calcularSubtotal(p, c);
            
            
            totalCompra += subtotal;
            System.out.println("Subtotal actual: $" + subtotal);

            
            System.out.print("¿Desea agregar otro producto? (si/no): ");
            respuesta = Sc.next();
        }

       
       
        System.out.println("EL TOTAL FINAL A PAGAR ES: $" + totalCompra);
        
        System.out.println("¡Gracias por su compra!");

        Sc.close();
    }
}

