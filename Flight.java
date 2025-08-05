import java.util.*;
public class Flight {
	String name;
	boolean[] seats = new boolean[50];
	List<Passenger> passengers = new ArrayList<>();
	Flight(String name){
		this.name = name;
	}
}
