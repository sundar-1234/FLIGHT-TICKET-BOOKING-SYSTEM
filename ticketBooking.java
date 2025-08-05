import java.util.*;
public class ticketBooking {
	public void bookTicket(int id,String name,String desiredFlight,int desiredSeat,List<Flight> flights,int ticketPrice) {
		if(ticketAvailable(desiredFlight,desiredSeat,flights)) {
			int allocatedSeat = allocateSeat(desiredFlight,desiredSeat,flights);
			Passenger p = new Passenger(id,name,desiredFlight,desiredFlight,desiredSeat,allocatedSeat,ticketPrice);
			for(Flight f:flights) {
				if(f.name.equals(desiredFlight)) {
					f.passengers.add(p);
				}
			}
			System.out.println("Ticket successfully booked "+p);
		}
		else {
			System.out.println("No seats Available");
		}
	}
	public void cancelTicket(int ticketId,List<Flight> flights) {
		Passenger passenger=null;
		for(Flight f:flights) {
			for(Iterator<Passenger>it=f.passengers.iterator();it.hasNext();) {
				Passenger p = it.next();
				if(p.id==ticketId) {
					passenger = p;
					it.remove();
					break;
				}
			}
		}
		if(passenger==null) {
			System.out.println("Invalid ticketId");
		}
		else {
			for(Flight f:flights) {
				if(passenger.allocatedFlight.equals(f.name)) {
					f.seats[passenger.allocatedSeat] = false;
				}
			}
			System.out.println("Ticket Cancelled "+ passenger);
			System.out.println("Amount refunded: "+ passenger.ticketPrice);
		}
	}
	public void printDetails(List<Flight> flights) {
		for(Flight f:flights) {
			for(Passenger p:f.passengers) {
				System.out.println(p);
			}
		}
	}
	public boolean ticketAvailable(String desiredFlight,int desiredSeat,List<Flight> flights) {
		for(Flight f:flights) {
			if(f.name.equals(desiredFlight)) {
				for(int i=0;i<50;i++) {
					if(f.seats[i]==false) {
						return true;
					}
				}
			}
		}
		return false;
	}
	public int allocateSeat(String desiredFlight,int desiredSeat,List<Flight> flights) {
		for(Flight f:flights) {
			if(f.name.equals(desiredFlight)) {
				if(f.seats[desiredSeat]==false) {
					f.seats[desiredSeat] = true;
					return desiredSeat;
				}
				for(int i=0;i<50;i++) {
					if(f.seats[i]==false) {
						f.seats[i] =true;
						return i;
					}
				}
			}
		}
		return 0;
	}
}
