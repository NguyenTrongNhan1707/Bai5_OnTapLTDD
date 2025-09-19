package Test;

import java.util.Scanner;

import Class.KhuPho;

public class TestClass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KhuPho khuPho = new KhuPho();
        khuPho.nhap(sc);
        System.out.println("Cac ho dan co nguoi lon hon 80 tuoi la: ");
        khuPho.hienThiHoTren80Tuoi();
    }


}
