/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.innovadoressa_t1;

import java.util.ArrayList;

/**
 *
 * @author jhudi
 */
public class Trabajador_Controlador {
    
    ArrayList<Trabajadores_SA> tsa = new ArrayList();
    public void AgregarTrabajador(Trabajadores_SA Regist_T){
        tsa.add(Regist_T);
    }
    public void Listar_T(){
        for(int i=0 ; i<tsa.size(); i++){
            tsa.get(i).VerDatosSA();
        }
    }
    
    
}
