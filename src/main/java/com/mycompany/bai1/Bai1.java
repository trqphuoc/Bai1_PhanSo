package com.mycompany.bai1;

class PhanSo {
    private int tuSo;
    private int mauSo;

    // Constructor không tham số
    public PhanSo() {
        this.tuSo = 0;
        this.mauSo = 1;
    }

    // Constructor có tham số
    public PhanSo(int tuSo, int mauSo) {
        if (mauSo == 0) {
            throw new IllegalArgumentException("Mẫu số không được bằng 0!");
        }
        this.tuSo = tuSo;
        this.mauSo = mauSo;
        rutGon(); // Tự động rút gọn khi khởi tạo
    }

    // Hàm tìm ước số chung lớn nhất (UCLN)
    private int UCLN(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    // Hàm kiểm tra phân số có tối giản hay không
    public boolean laToiGian() {
        return UCLN(tuSo, mauSo) == 1;
    }

    // Hàm rút gọn phân số
    public void rutGon() {
        int gcd = UCLN(tuSo, mauSo);
        tuSo /= gcd;
        mauSo /= gcd;
        // Đảm bảo mẫu số luôn dương
        if (mauSo < 0) {
            tuSo *= -1;
            mauSo *= -1;
        }
    }

    // Phương thức cộng hai phân số
    public PhanSo cong(PhanSo ps) {
        int tu = this.tuSo * ps.mauSo + ps.tuSo * this.mauSo;
        int mau = this.mauSo * ps.mauSo;
        return new PhanSo(tu, mau);
    }

    // Phương thức trừ hai phân số
    public PhanSo tru(PhanSo ps) {
        int tu = this.tuSo * ps.mauSo - ps.tuSo * this.mauSo;
        int mau = this.mauSo * ps.mauSo;
        return new PhanSo(tu, mau);
    }

    // Phương thức nhân hai phân số
    public PhanSo nhan(PhanSo ps) {
        int tu = this.tuSo * ps.tuSo;
        int mau = this.mauSo * ps.mauSo;
        return new PhanSo(tu, mau);
    }

    // Phương thức chia hai phân số
    public PhanSo chia(PhanSo ps) {
        if (ps.tuSo == 0) {
            throw new ArithmeticException("Không thể chia cho 0!");
        }
        int tu = this.tuSo * ps.mauSo;
        int mau = this.mauSo * ps.tuSo;
        return new PhanSo(tu, mau);
    }

    // Ghi đè phương thức toString() để in phân số
    @Override
    public String toString() {
        return tuSo + "/" + mauSo;
    }
}

public class Bai1 {
    public static void main(String[] args) {
        // Khai báo 3 đối số phân số với tên biến theo yêu cầu (kết thúc bằng 331)
        PhanSo sp1_331 = new PhanSo(2, 3);
        PhanSo sp2_331 = new PhanSo(3, 4);
        PhanSo spTong_331;

        // Thực hiện và in kết quả các phép toán
        spTong_331 = sp1_331.cong(sp2_331);
        System.out.println(sp1_331 + " + " + sp2_331 + " = " + spTong_331);

        spTong_331 = sp1_331.tru(sp2_331);
        System.out.println(sp1_331 + " - " + sp2_331 + " = " + spTong_331);

        spTong_331 = sp1_331.nhan(sp2_331);
        System.out.println(sp1_331 + " * " + sp2_331 + " = " + spTong_331);

        spTong_331 = sp1_331.chia(sp2_331);
        System.out.println(sp1_331 + " / " + sp2_331 + " = " + spTong_331);

        System.out.println(sp1_331 + " có tối giản không? " + sp1_331.laToiGian());
        System.out.println(sp2_331 + " có tối giản không? " + sp2_331.laToiGian());

        // Ví dụ về một phân số không tối giản để kiểm tra hàm rutGon() và laToiGian()
        PhanSo sp3_331 = new PhanSo(6, 9);
        System.out.println("Phân số " + sp3_331 + " có tối giản không? " + sp3_331.laToiGian());
        sp3_331.rutGon();
        System.out.println("Sau khi rút gọn, phân số trở thành: " + sp3_331);
        System.out.println("Phân số " + sp3_331 + " có tối giản không? " + sp3_331.laToiGian());
    }
}