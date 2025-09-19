package Class;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {

    private String hoTen125;
    private Date ngaySinh125;
    private String Nghe125;

    public Nguoi() {
    }
    public Nguoi(String hoTen125, Date ngaySinh125, String Nghe125) {
        this.hoTen125 = hoTen125;
        this.ngaySinh125 = ngaySinh125;
        this.Nghe125 = Nghe125;
    }

    public String getHoTen125() {
        return hoTen125;
    }
    public void setHoTen125(String hoTen125) {
        this.hoTen125 = hoTen125;
    }
    public Date getNgaySinh125() {
        return ngaySinh125;
    }
    public void setNgaySinh125(Date ngaySinh125) {
        this.ngaySinh125 = ngaySinh125;
    }
    public String getNghe125() {
        return Nghe125;
    }
    public void setNghe125(String Nghe125) {
        this.Nghe125 = Nghe125;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        hoTen125 = sc.nextLine();
        while (true) {
            try {
                System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
                String dateStr = sc.nextLine();
                ngaySinh125 = new SimpleDateFormat("dd/MM/yyyy").parse(dateStr);
                break;
            } catch (Exception e) {
                System.out.println("Ngay sinh khong hop le. Vui long nhap lai.");
            }
        }
        System.out.print("Nhap nghe nghiep: ");
        Nghe125 = sc.nextLine();
    }
    public void hienThi() {
        System.out.printf("Ho ten: %s", hoTen125 + "     ");
        System.out.printf("Ngay sinh: %s", new SimpleDateFormat("dd/MM/yyyy").format(ngaySinh125) + "     ");
        System.out.printf("Nghe nghiep: %s\n", Nghe125);
    }
    public int tinhTuoi() {
        Date now = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy");
        int currentYear = Integer.parseInt(sdf.format(now));
        int birthYear = Integer.parseInt(sdf.format(ngaySinh125));
        return currentYear - birthYear;
    }


}
