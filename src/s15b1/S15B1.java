/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s15b1;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class S15B1 {

    /**
     * @param args the command line arguments
     */
    public static void addMovie(Scanner sc, MovieManager<Movie> manager){
         System.out.println("Moi ban nhap id");
         String id = sc.nextLine();
         System.out.println("Moi ban nhap tieu de");
         String title = sc.nextLine();
         System.out.println("Moi ban nhap dao dien");
         String director = sc.nextLine();
         System.out.println("Moi ban nhap ngay ra mat (yyyy-MM-dd)");
         LocalDate releaseDate = LocalDate.parse(sc.nextLine());
         System.out.println("Moi ban nhap rating");
         double rate = Double.parseDouble(sc.nextLine());
         Movie m =  new Movie(id, title, director, releaseDate, rate);
         manager.addMovie(m);
        }
    
    public static void removeMovie(Scanner sc, MovieManager<Movie> manager){
        System.out.println("Nhap id");
        String id = sc.nextLine();
        for (Movie m : manager.getList()) {
            if(m.getId().equalsIgnoreCase(id)){
                manager.remove(m); System.out.println("Xoa thanh cong"); return;
            }
        }
        System.out.println("Khong tim thay");
    }
    
    public static void edit(Scanner sc, MovieManager<Movie> manager){
          System.out.println("Nhap id");
        String id = sc.nextLine();
        for (Movie m : manager.getList()) {
            if(m.getId().equalsIgnoreCase(id)){
                System.out.println("Nhap tieu de moi");
                m.setTitle(sc.nextLine());
                System.out.println("Nhap dao dien moi");
                m.setDirector(sc.nextLine());
                System.out.println("Nhap ngay ra mat (yyyy-MM-dd)");
                try {
                    m.setReleaseDate(LocalDate.parse(sc.nextLine()));
                } catch (Exception e) {
                    System.out.println("vui long nhap dung dinh dang ngay thang");
                }
                System.out.println("Nhap rating moi");
                m.setRate(Double.parseDouble(sc.nextLine()));
                
            }
        }
        
        
    }
    public static void display(MovieManager<Movie> manager){
        for (Movie m : manager.getList()) {
            System.out.println(m.toString());
        }
    }
    
    public static void search(MovieManager<Movie> manager, Scanner sc){
        System.out.println("Nhap ten can tim");
        String title = sc.nextLine();
        for (Movie m : manager.getList()) {
            if(m.getTitle().equalsIgnoreCase(title)){
                System.out.println("da tim thay");
                System.out.println(m.toString());
            }
        }
    }
    
    public static void filter(MovieManager<Movie> manager, Scanner sc){
        System.out.println("Nhap rating can loc");
        double rate = Integer.parseInt(sc.nextLine());
        for (Movie m : manager.getList()) {
            if(m.getRate() >= rate){
                System.out.println(m.toString());
            }
        }
    }

    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        MovieManager<Movie> manager = new MovieManager<>();
        while (true) {            
            System.out.println("Chon chuc nang:\n" +
"\n" +
"1. Them phim\n" +
"\n" +
"2. Xoa phim\n" +
"\n" +
"3. Sua phim\n" +
"\n" +
"4. Hien thi phim\n" +
"\n" +
"5. Tim kiem phim theo ten\n" +
"\n" +
"6. Loc phim theo rating\n" +
"\n" +
"7. Thoat");
            
           int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1: addMovie(sc, manager);break;
                case 2: removeMovie(sc, manager); break;
                case 3: edit(sc, manager); break;
                case 4: display(manager);break;
                case 5: search(manager, sc);break;
                case 6: filter(manager, sc);break;
                case 7: System.out.println("Bye!!!!"); return;
                default:
                    System.out.println("Vui long nhap dung lua chon");
            }
                
                    
            
        }
        
        
    }
    
}
