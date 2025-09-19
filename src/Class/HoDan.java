package Class;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi{

    private int soNguoi125;
    private String soNha125;
    private ArrayList<Nguoi> thanhVien125;

    public HoDan() {
    }
    public HoDan(String hoTen125, Date ngaySinh125, String Nghe125, int soNguoi125, String soNha125, ArrayList<Nguoi> thanhVien125) {
        super();
        this.soNguoi125 = soNguoi125;
        this.soNha125 = soNha125;
        this.thanhVien125 = thanhVien125;
    }
    public int getSoNguoi125() {
        return soNguoi125;
    }
    public void setSoNguoi125(int soNguoi125) {
        this.soNguoi125 = soNguoi125;
    }
    public String getSoNha125() {
        return soNha125;
    }
    public void setSoNha125(String soNha125) {
        this.soNha125 = soNha125;
    }
    public ArrayList<Nguoi> getThanhVien125() {
        return thanhVien125;
    }
    public void setThanhVien125(ArrayList<Nguoi> thanhVien125) {
        this.thanhVien125 = thanhVien125;
    }
    
    @Override
    public void nhap(Scanner sc) {
        System.out.print("Nhap so nha: ");
        soNha125 = sc.nextLine();
        System.out.print("Nhap so nguoi trong ho dan: ");
        soNguoi125 = sc.nextInt();
        sc.nextLine();
        thanhVien125 = new ArrayList<Nguoi>();
        for (int i = 0; i < soNguoi125; i++) {
            System.out.printf("Nhap thong tin nguoi thu %d:\n", i + 1);
            Nguoi nguoi = new Nguoi();
            nguoi.nhap(sc);
            thanhVien125.add(nguoi);
        }
    }
    @Override
    public void hienThi() {
        System.out.printf("So nha: %s\n", soNha125);
        System.out.printf("So nguoi trong ho dan: %d\n", soNguoi125);
        System.out.println("Danh sach thanh vien:");
        for (int i = 0; i < thanhVien125.size(); i++) {
            System.out.printf("Thong tin nguoi thu %d:\n", i + 1);
            thanhVien125.get(i).hienThi();
        }
    }

}
