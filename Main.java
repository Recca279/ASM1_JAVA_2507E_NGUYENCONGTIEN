package main.asm1;

public class Main {
    public static void main(String[] args) {

        PhanSo p1 = new PhanSo();
        PhanSo p2 = new PhanSo();

        System.out.println("Nhap phan so thu nhat:");
        p1.Nhap();

        System.out.println("Nhap phan so thu hai:");
        p2.Nhap();

        System.out.print("Phan so 1: ");
        p1.In();

        System.out.print("Phan so 2: ");
        p2.In();

        System.out.print("Tong: ");
        p1.Cong(p2).In();

        System.out.print("Hieu: ");
        p1.Tru(p2).In();

        System.out.print("Tich: ");
        p1.Nhan(p2).In();

        System.out.print("Thuong: ");
        PhanSo thuong = p1.Chia(p2);
        if (thuong != null) {
            thuong.In();
        } else {
            System.out.println("Khong the chia");
        }

        System.out.print("Nghich dao phan so 1: ");
        PhanSo nd = p1.NghichDao();
        if (nd != null) {
            nd.In();
        } else {
            System.out.println("Khong the nghich dao");
        }
    }
}
