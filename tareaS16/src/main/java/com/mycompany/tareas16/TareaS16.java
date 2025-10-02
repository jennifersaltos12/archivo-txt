/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareas16;

import java.io.BufferedWriter;
import java.io.FileWriter;

/**
 *
 * @author USER
 */
public class TareaS16 {

    public static void main(String[] args) {
        
        String archivo = "apuntes.txt";
        
        //escritura
        try (BufferedWriter bw=new BufferedWriter (new FileWriter( archivo ))){
          bw.write("Hola");
          bw.newLine();
          bw.write("esta es una prueba en mi archivo");
           bw.newLine();
           bw.write("mi nombre es Jennifer Saltos");
          }catch (Exception e)  {    
        System.out.println("tienes un error");
    }
  }
}
