public class MainHewan {

    public static void main(String[] args) {

        hewan hewan1 = new Bunglon();
        hewan hewan2 = new Kelelawar();
        hewan hewan3 = new BelutListrik();

        System.out.println("=== KEMAMPUAN KHUSUS HEWAN ===");

        hewan1.kemampuanKhusus();
        hewan2.kemampuanKhusus();
        hewan3.kemampuanKhusus();  
    }
}
