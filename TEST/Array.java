/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.array;

/**
 *
 * @author RC_Student_lab
 */
public class Array {

  
    public static void main(String[] args) {
        String[] cities = {"JHB", "DBN", "CTN", "PE"};
        String[] months = {"Jan", "Feb", "Mar"};
        String[] kilometers = {"128Km , 135Km ,139Km","155Km,129Km, 175Km","129Km , 130Km , 185km","195Km ,155km, 221km"
            
        };

        System.out.println("***********************************************");
        System.out.println("SPEEDING FINES REPORT:");
        System.out.println("***********************************************");

         
        System.out.printf("%-8s", "City");
        for (String month : months) {
            System.out.printf("%-10s", month);
        }
        System.out.println();

        
        for (int i = 0; i < cities.length; i++) {
            System.out.printf("%-8s", cities[i]);

          
            String[] kms = kilometers[i].split(",");
            for (String km : kms) {
                System.out.printf("%-10s", km.trim());
            }
            System.out.println();
        }
    }
}


    

