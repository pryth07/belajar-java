package Modul20;
import java.util.Scanner;
public class SearchingLab { //Awal dari kelas SearchingLab
    //Deklarasi array dataKu untuk menyimpan data yang belum diurutkan
    static int[] dataKu = {42, 15, 78, 23, 56, 91, 34, 67, 10, 85};
    //Membuat salinan dataKu yang akan diurutkan sebelum pencarian
    static int[] dataUrut = dataKu.clone();
    //Menyimpan jumlah perbandingan, target pencarian, dan indeks hasil setiap metode
    static int jumPerLS, jumPerBS, jumPerIS, target,
    indexLS, indexBS, indexIS;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Meminta input target yang ingin dicari
        System.out.print("Masukkan target: ");
        target = sc.nextInt(); //Menyimpan angka yang ingin dicari dari input user
        sc.close(); //Menutup Scanner sc agar tidak terus menggunakan memori
        //Mencari target pada data yang belum diurutkan menggunakan linear search
        indexLS = linearSearch(dataKu, target);
        //Mengurutkan salinan data, lalu mencari target dengan binary dan interpolation search
        dataUrut(dataUrut);
        indexBS = binarySearch(dataUrut, target);
        indexIS = interpolationSearch(dataUrut, target);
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
    static void dataUrut(int[] data){
        //Mengurutkan data menggunakan insertion sort
        for (int i = 1; i < data.length; i++) {
            int key = data[i]; //Menyimpan elemen yang akan ditempatkan
            int j = i - 1; //Menentukan indeks elemen sebelumnya
            while (j >= 0) {
                if (data[j] <= key) break; //Menghentikan pergeseran jika posisi elemen sudah tepat
                data[j + 1] = data[j]; //Menggeser elemen yang lebih besar satu posisi ke kanan
                j--; //Memeriksa elemen sebelumnya
            }
            data[j + 1] = key; //Menempatkan elemen pada posisi yang sesuai
        }
    }
} //Akhir dari kelas SearchingLab
