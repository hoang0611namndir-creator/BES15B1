/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package s15b1;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class MovieManager<T> {
    List<T> list = new ArrayList<>();

    public MovieManager() {
    }
    
    
    
    
    public void addMovie(T m){
        list.add(m);
    }
    
    public void remove(T m){
        list.remove(m);
    }
    public ArrayList<T> getList() {
        return (ArrayList<T>) list;
    }
    
    
    
}
