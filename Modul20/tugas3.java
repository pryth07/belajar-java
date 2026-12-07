package Modul20;
import java.util.Scanner;
public class tugas3 {
    static int[] datasetA = {10,20,30,40,50,60,70,80,90,100};
    static int[] datasetB = {1, 2, 3, 4, 5, 6, 7, 8, 9, 1000};
    static int[] datasetC = bilanganPrima(1000);
    static int jumPerLS, jumPerBS, jumPerIS,
    target, indexLS, indexBS, indexIS;
    static String input;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dataset A - merata: [10,20,30,40,50,60,70,80,90,100]");
        System.out.println("Dataset B - tidak merata: [1,2,3,4,5,6,7,8,9,1000]");
        System.out.println("Dataset C - 1.000 bilangan prima");
        System.out.print("Masukkan dataset (A/B/C): ");
        input = sc.next().toLowerCase();
        switch (input){
            case "a":{
                System.out.print("Masukkan target: ");
                target = sc.nextInt();
                indexLS = linearSearch(datasetA, target);
                indexBS = binarySearch(datasetA, target);
                indexIS = interpolationSearch(datasetA, target);
                break;
            }
            case "b":{
                System.out.print("Masukkan target: ");
                target = sc.nextInt();
                indexLS = linearSearch(datasetB, target);
                indexBS = binarySearch(datasetB, target);
                indexIS = interpolationSearch(datasetB, target);
                break;
            }
            case "c":{
                System.out.print("Masukkan target: ");
                target = sc.nextInt();
                indexLS = linearSearch(datasetC, target);
                indexBS = binarySearch(datasetC, target);
                indexIS = interpolationSearch(datasetC, target);
                break;
            }
            default: System.out.println("Pilihan invalid"); break;
        }
        sc.close();
        printArray();
    }
    static void printArray(){
        System.out.println("Linear:");
        System.out.println("\tIndex hasil pencarian: "+indexLS);
        System.out.println("\tJumlah perbandingan: "+jumPerLS);
        System.out.println("Binary:");
        System.out.println("\tIndex hasil pencarian: "+indexBS);
        System.out.println("\tJumlah perbandingan: "+jumPerBS);
        System.out.println("Interpolation:");
        System.out.println("\tIndex hasil pencarian: "+indexIS);
        System.out.println("\tJumlah perbandingan: "+jumPerIS);
    }
    static int linearSearch(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            jumPerLS++;
            if (data[i] == target) return i;
        }
        return -1;
    }
    static int binarySearch(int[] data, int target) {
        int left = 0, right = data.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            jumPerBS++;
            if (data[mid] == target) return mid;
            if (data[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
    static int interpolationSearch(int[] data, int target) {
        int low = 0, high = data.length - 1;
        while (low <= high && target >= data[low] && target <= data[high]) { 
            jumPerIS++;
            if (data[low] == data[high]) {
                jumPerIS++;
                if (data[low] == target) {
                    return low;
                } else {
                    return -1;
                }
            }
            int pos = low + (int)(((long)(target-data[low]) * (high-low)) / (data[high]-data[low]));
            jumPerIS++;
            if (data[pos] == target) return pos;
            jumPerIS++;
            if (data[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }
    static int[] bilanganPrima(int jumlah) {
        int[] bilPrima = new int[jumlah];
        int temu = 0;
        for (int bilangan = 2; temu < jumlah; bilangan++) {
            boolean prima = true;
            for (int pembagi = 2; pembagi <= bilangan / pembagi; pembagi++) {
                if (bilangan % pembagi == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima) bilPrima[temu++] = bilangan;
        }
        return bilPrima;
    }
}
