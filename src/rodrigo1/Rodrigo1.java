/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rodrigo1;

/**
 *
 * @author Administrator
 */
public class Rodrigo1 {

    public static void main(String[] args) {
        int[] a = {4, 7, 2, 9, 5, 1, 8, 3, 6, 10};
        int[] b = new int[10];

        for (int i = 0; i < a.length; i++) {
            b[i] = a[i] * i;
        }

        System.out.println("Vetor A:");
        for (int i = 0; i < a.length; i++) {
            System.out.println("A[" + i + "] = " + a[i]);
        }

        System.out.println("Vetor B:");
        for (int i = 0; i < b.length; i++) {
            System.out.println("B[" + i + "] = " + b[i]);
        }
    }
}
