package main.asm1;

import java.util.Scanner;

public class PhanSo {

    int Ts;
    int Ms;

    public PhanSo() {
        Ts = 0;
        Ms = 1;
    }

    public PhanSo(int Ts, int Ms) {
        this.Ts = Ts;
        this.Ms = (Ms == 0) ? 1 : Ms;
        RutGon();
    }

    public void Nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap tu so: ");
        Ts = sc.nextInt();

        do {
            System.out.print("Nhap mau so (khac 0): ");
            Ms = sc.nextInt();
        } while (Ms == 0);

        RutGon();
    }

    public void In() {
        System.out.println(Ts + "/" + Ms);
    }

    public int UCLN(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public void RutGon() {
        if (Ts == 0) {
            Ms = 1;
            return;
        }
        int u = UCLN(Ts, Ms);
        Ts /= u;
        Ms /= u;
    }

    public PhanSo Cong(PhanSo p) {
        return new PhanSo(this.Ts * p.Ms + p.Ts * this.Ms, this.Ms * p.Ms);
    }

    public PhanSo Tru(PhanSo p) {
        return new PhanSo(this.Ts * p.Ms - p.Ts * this.Ms, this.Ms * p.Ms);
    }

    public PhanSo Nhan(PhanSo p) {
        return new PhanSo(this.Ts * p.Ts, this.Ms * p.Ms);
    }

    public PhanSo Chia(PhanSo p) {
        if (p.Ts == 0) return null;
        return new PhanSo(this.Ts * p.Ms, this.Ms * p.Ts);
    }

    public PhanSo NghichDao() {
        if (this.Ts == 0) {
            return null; // không thể nghịch đảo
        }
        return new PhanSo(this.Ms, this.Ts);
    }

}
