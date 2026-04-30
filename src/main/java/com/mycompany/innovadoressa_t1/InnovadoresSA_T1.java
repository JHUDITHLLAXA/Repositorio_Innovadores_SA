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
         System.out.println("Ingrese su regimen:");
         System.out.println("1.categoria regimen 728");
         System.out.println("2.Consultor bajo locación ");
         String re = sc.nextLine();
         int opcion=0;
         
         try{
             opcion=Integer.parseInt(re);
                     
         }catch (NumberFormatException e){
             System.out.println("Debe ingresar un numero : 1. o 2.");
             
         }
         
         switch (opcion ){
            case 1: 
            System.out.println("Categoria Regimen 728");
            System.out.println(" Trabajador en planilla con beneficios laborales");
            break;
            case 2: 
            System.out.println("Categoria : Consultor bajo locacion de servicios ");
            System.out.println("trabajador sin beneficios, independiente por contrato de servicios");
            break;
            
            default: 
                System.out.println("Opcion no reconocida");
              
        }
         
        
         
         System.out.println("Ingrese tipo de fondo de pensiones");
         System.out.println("1.AFP Integra(12.1%)");
            System.out.println("2.AFP Prima(12.5%)");
            System.out.println("3.AFP Habitat (12.7%)");
            System.out.println("4.ONP tasa (13%)");
         String fp = sc.nextLine();
         tra.setFondo_pensiones(fp);
         
         int op=0;
         
         try{
             opcion=Integer.parseInt(fp);
                     
         }catch (NumberFormatException e){
             System.out.println("Debe ingresar un numero : 1.  2  3. o 4.");
             
         }
         switch (op ){
            case 1: 
            System.out.println("Usted da una pension de AFP Integra del 12.1%");
            break;
            case 2: 
            System.out.println("Usted da una pension de Afp prima de 12.5% ");
            break;
            case 3:
                System.out.println("Usted da una pension de AFP habitat de 12.7%");
            break;
            case 4: 
                System.out.println("usted da una pension de ONP con 13%");
                break;
            default: 
                System.out.println("Opcion no reconocida");
         
         }
            
          tc.AgregarTrabajador(tra);
         System.out.println("Desea agregar otro trabajador? ");
         respuesta=sc.nextLine();
        }
        System.out.println("Listanto trabajadores");
        tc.Listar_T();
        
    }
}
