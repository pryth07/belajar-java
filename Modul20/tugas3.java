package Modul20;
import java.util.Scanner;
public class tugas3 { //Awal dari kelas tugas3
    //Dataset A berisi 10 angka dengan jarak yang merata
    static int[] datasetA = {10,20,30,40,50,60,70,80,90,100};
    //Dataset B berisi angka yang jaraknya tidak merata
    static int[] datasetB = {1, 2, 3, 4, 5, 6, 7, 8, 9, 1000};
    //Membuat dataset C yang berisi 1.000 bilangan prima
    static int[] datasetC = bilanganPrima(1000);
    //Menyimpan jumlah perbandingan, target pencarian, dan indeks hasil setiap metode
    static int jumPerLS, jumPerBS, jumPerIS,
    target, indexLS, indexBS, indexIS;
    //Menyimpan pilihan dataset yang dimasukkan user
    static String input;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Menampilkan pilihan dataset yang tersedia
        System.out.println("Dataset A - merata: [10,20,30,40,50,60,70,80,90,100]");
        System.out.println("Dataset B - tidak merata: [1,2,3,4,5,6,7,8,9,1000]");
        System.out.println("Dataset C - 1.000 bilangan prima");
        System.out.print("Masukkan dataset (A/B/C): ");
        input = sc.next().toLowerCase(); //Menyimpan pilihan dataset dalam huruf kecil
        switch (input){ //Memilih dataset berdasarkan input user
            case "a":{
                //Meminta target, lalu mencari target pada dataset A dengan tiga metode
                System.out.print("Masukkan target: ");
                target = sc.nextInt();
                indexLS = linearSearch(datasetA, target);
                indexBS = binarySearch(datasetA, target);
                indexIS = interpolationSearch(datasetA, target);
                break;
            }
            case "b":{
                //Meminta target, lalu mencari target pada dataset B dengan tiga metode
                System.out.print("Masukkan target: ");
                target = sc.nextInt();
                indexLS = linearSearch(datasetB, target);
                indexBS = binarySearch(datasetB, target);
                indexIS = interpolationSearch(datasetB, target);
                break;
            }
            case "c":{
                //Meminta target, lalu mencari target pada dataset C dengan tiga metode
                System.out.print("Masukkan target: ");
                target = sc.nextInt();
                indexLS = linearSearch(datasetC, target);
                indexBS = binarySearch(datasetC, target);
                indexIS = interpolationSearch(datasetC, target);
                break;
            }
            default: System.out.println("Pilihan invalid"); break; //Menampilkan pesan jika pilihan tidak tersedia
        }
        sc.close(); //Menutup Scanner sc agar tidak terus menggunakan memori
        printArray(); //Menampilkan indeks hasil dan jumlah perbandingan setiap metode
    }
    static void printArray(){
        //Menampilkan indeks hasil pencarian dan jumlah perbandingan linear search
        System.out.println("Linear:");
        System.out.println("\tIndex hasil pencarian: "+indexLS);
        System.out.println("\tJumlah perbandingan: "+jumPerLS);
        //Menampilkan indeks hasil pencarian dan jumlah perbandingan binary search
        System.out.println("Binary:");
        System.out.println("\tIndex hasil pencarian: "+indexBS);
        System.out.println("\tJumlah perbandingan: "+jumPerBS);
        //Menampilkan indeks hasil pencarian dan jumlah perbandingan interpolation search
        System.out.println("Interpolation:");
        System.out.println("\tIndex hasil pencarian: "+indexIS);
        System.out.println("\tJumlah perbandingan: "+jumPerIS);
    }
    static int linearSearch(int[] data, int target) {
        //Memeriksa setiap elemen data secara berurutan
        for (int i = 0; i < data.length; i++) {
            jumPerLS++; //Menambah jumlah perbandingan setiap elemen diperiksa
            if (data[i] == target) return i; //Mengembalikan indeks jika target ditemukan
        }
        return -1; //Mengembalikan -1 jika target tidak ditemukan
    }
    static int binarySearch(int[] data, int target) {
        //Menentukan batas awal dan akhir pencarian pada data yang sudah diurutkan
        int left = 0, right = data.length - 1;
        //Mengulangi pencarian selama rentang indeks masih valid
        while (left <= right) {
            int mid = left + (right - left) / 2; //Menentukan indeks tengah rentang pencarian
            jumPerBS++; //Menambah jumlah perbandingan saat memeriksa elemen tengah
            if (data[mid] == target) return mid; //Mengembalikan indeks jika target ditemukan
            if (data[mid] < target) left = mid + 1; //Mencari di bagian kanan jika nilai tengah lebih kecil
            else right = mid - 1; //Mencari di bagian kiri jika nilai tengah lebih besar
        }
        return -1; //Mengembalikan -1 jika target tidak ditemukan
    }
    static int interpolationSearch(int[] data, int target) {
        //Menentukan batas awal dan akhir pencarian pada data yang sudah diurutkan
        int low = 0, high = data.length - 1;
        //Melanjutkan pencarian selama target berada dalam rentang nilai data
        while (low <= high && target >= data[low] && target <= data[high]) { 
            jumPerIS++; //Menambah jumlah perbandingan untuk kondisi rentang pencarian
            if (data[low] == data[high]) {
                jumPerIS++; //Menambah jumlah perbandingan saat memeriksa nilai batas
                if (data[low] == target) {
                    return low; //Mengembalikan indeks jika nilai pada batas sama dengan target
                } else {
                    return -1; //Mengembalikan -1 jika nilai batas tidak sama dengan target
                }
            }
            //Memperkirakan posisi target berdasarkan rentang indeks dan nilai data
            int pos = low + (int)(((long)(target-data[low]) * (high-low)) / (data[high]-data[low]));
            jumPerIS++; //Menambah jumlah perbandingan saat memeriksa posisi perkiraan
            if (data[pos] == target) return pos; //Mengembalikan indeks jika target ditemukan
            jumPerIS++; //Menambah jumlah perbandingan saat membandingkan nilai dengan target
            if (data[pos] < target) low = pos + 1; //Mempersempit pencarian ke bagian kanan
            else high = pos - 1; //Mempersempit pencarian ke bagian kiri
        }
        return -1; //Mengembalikan -1 jika target tidak ditemukan
    }
    static int[] bilanganPrima(int jumlah) {
        int[] bilPrima = new int[jumlah]; //Menyiapkan array untuk menyimpan bilangan prima
        int temu = 0; //Menyimpan jumlah bilangan prima yang sudah ditemukan
        //Menguji bilangan mulai dari 2 sampai jumlah bilangan prima terpenuhi
        for (int bilangan = 2; temu < jumlah; bilangan++) {
            boolean prima = true; //Menganggap bilangan prima sampai ditemukan pembagi
            //Memeriksa pembagi sampai akar bilangan
            for (int pembagi = 2; pembagi <= bilangan / pembagi; pembagi++) {
                if (bilangan % pembagi == 0) {
                    prima = false; //Menandai bilangan bukan prima jika habis dibagi
                    break; //Menghentikan pemeriksaan pembagi untuk bilangan ini
                }
            }
            if (prima) bilPrima[temu++] = bilangan; //Menyimpan bilangan jika prima
        }
        return bilPrima; //Mengembalikan array berisi bilangan prima
    }
} //Akhir dari kelas tugas3
