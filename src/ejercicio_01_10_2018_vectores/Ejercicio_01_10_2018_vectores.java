/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejercicio_01_10_2018_vectores;

import javax.swing.JOptionPane;

/**
 *
 * @author cristian
 */
public class Ejercicio_01_10_2018_vectores {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        int[] num = new int[1];
        num[0] = 2;

        int[] num2 = new int[10];
        num2[0] = 1;
        num2[1] = 2;
        num2[2] = 3;
        num2[3] = 4;
        num2[4] = 5;
        num2[5] = 6;
        num2[6] = 7;
        num2[7] = 8;
        num2[8] = 9;
        num2[9] = 10;

        int[] Resultado = new int[10];
        Resultado[0] = num[0] * num2[0];
        Resultado[1] = num[0] * num2[1];
        Resultado[2] = num[0] * num2[2];
        Resultado[3] = num[0] * num2[3];
        Resultado[4] = num[0] * num2[4];
        Resultado[5] = num[0] * num2[5];
        Resultado[6] = num[0] * num2[6];
        Resultado[7] = num[0] * num2[7];
        Resultado[8] = num[0] * num2[8];
        Resultado[9] = num[0] * num2[9];
        JOptionPane.showMessageDialog(null, "Tabla del 2" + "\n" + Resultado[0] + "\n" + Resultado[1] + "\n" + Resultado[2] + "\n" + Resultado[3] + "\n" + Resultado[4]
                + "\n" + Resultado[5] + "\n" + Resultado[6] + "\n" + Resultado[7] + "\n" + Resultado[8] + "\n" + Resultado[9]);

        int[] num3 = new int[1];
        num3[0] = 3;

        int[] num4 = new int[10];
        num4[0] = 1;
        num4[1] = 2;
        num4[2] = 3;
        num4[3] = 4;
        num4[4] = 5;
        num4[5] = 6;
        num4[6] = 7;
        num4[7] = 8;
        num4[8] = 9;
        num4[9] = 10;

        int[] Resultado2 = new int[10];
        Resultado2[0] = num3[0] * num4[0];
        Resultado2[1] = num3[0] * num4[1];
        Resultado2[2] = num3[0] * num4[2];
        Resultado2[3] = num3[0] * num4[3];
        Resultado2[4] = num3[0] * num4[4];
        Resultado2[5] = num3[0] * num4[5];
        Resultado2[6] = num3[0] * num4[6];
        Resultado2[7] = num3[0] * num4[7];
        Resultado2[8] = num3[0] * num4[8];
        Resultado2[9] = num3[0] * num4[9];
        JOptionPane.showMessageDialog(null, "Tabla del 3" + "\n" + Resultado2[0] + "\n" + Resultado2[1] + "\n" + Resultado2[2] + "\n" + Resultado2[3] + "\n" + Resultado2[4]
                + "\n" + Resultado2[5] + "\n" + Resultado2[6] + "\n" + Resultado2[7] + "\n" + Resultado2[8] + "\n" + Resultado2[9]);

    }
}
