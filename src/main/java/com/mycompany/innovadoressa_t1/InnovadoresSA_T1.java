/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.innovadoressa_t1;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author jhudi
 */
public class InnovadoresSA_T1 {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String respuesta = "h";
        Trabajador_Controlador tc=new Trabajador_Controlador();
        Trabajadores_SA tb=new Trabajadores_SA();
        
        while(respuesta.equals("h"))
        {
          
         System.out.println("ingrese su nombre completo");
         String nc=sc.nextLine();
         System.out.println("Ingrese su tipo de documento DNI/Residencia Temporal");
         String td=sc.nextLine();
         
         Trabajadores_SA tra =new Trabajadores_SA();
         tra.setNombre_completo(nc);
         tra.setTipo_documento(td);
         
         String nd=null;
         while(tra.getNumero_doc()==null){
         System.out.println("Ingrese su numero de documento ");
          nd=sc.nextLine();
          tra.setNumero_doc(nd);
         }
         System.out.println("Ingrese su regimen: ");
         String re = sc.nextLine();
         System.out.println("Ingrese tipo de fondo de pensiones");
         String fp = sc.nextLine();
          tc.AgregarTrabajador(tra);
         System.out.println("Desea agregar otro trabajador? ");
         respuesta=sc.nextLine();
        }
        System.out.println("Listanto trabajadores");
        tc.Listar_T();
        
    }
}
