package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class KhuPho {

    private ArrayList<HoDan> danhSachHoDan125;
    
    public KhuPho() {
    }
    public KhuPho(ArrayList<HoDan> danhSachHoDan125) {
        this.danhSachHoDan125 = danhSachHoDan125;
    }
    public ArrayList<HoDan> getDanhSachHoDan125() {
        return danhSachHoDan125;
    }
    public void setDanhSachHoDan125(ArrayList<HoDan> danhSachHoDan125) {
        this.danhSachHoDan125 = danhSachHoDan125;
    }

    public void nhap(Scanner sc) {
        int n;
        System.out.print("Nhap so ho dan trong khu pho: ");
        n = sc.nextInt();
        sc.nextLine();
        danhSachHoDan125 = new ArrayList<HoDan>();
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhap thong tin ho dan thu %d:\n", i + 1);
            HoDan hoDan = new HoDan();
            hoDan.nhap(sc);
            danhSachHoDan125.add(hoDan);
        }
    }
    public void hienThi() {
        System.out.println("Danh sach ho dan trong khu pho:");
        for (int i = 0; i < danhSachHoDan125.size(); i++) {
            System.out.println("===================================================");
            System.out.printf("Thong tin ho dan thu %d:\n", i + 1);
            danhSachHoDan125.get(i).hienThi();
            System.out.println("===================================================");
        }
    }

    public void hienThiHoTren80Tuoi() {
        for(HoDan hodan : danhSachHoDan125) {
            for(Nguoi nguoi : hodan.getThanhVien125()) {
                if(nguoi.tinhTuoi() > 80) {
                    System.out.println("===================================================");
                    hodan.hienThi();
                    System.out.println("===================================================");
                }
            }
        }
    }
}
