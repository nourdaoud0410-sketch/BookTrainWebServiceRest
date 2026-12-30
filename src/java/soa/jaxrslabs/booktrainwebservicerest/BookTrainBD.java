/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soa.jaxrslabs.booktrainwebservicerest;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author LOQ
 */
public class BookTrainBD {
    private static List<Train> trains = new ArrayList<Train>();
    static {
    trains.add(new Train("TR123", "Poitiers", "Paris", 1250));
    trains.add(new Train("TR127", "Poitiers", "Paris", 1420));
    trains.add(new Train("TR129", "Poitiers", "Paris", 1710));
    }
    private static List<BookTrain> bookTrains = new ArrayList<BookTrain>();

    public static List<BookTrain> getBookTrains() {
        return bookTrains;
    }
    public static List<Train> getTrains() {
    return trains;
    }
    
}
