public class Passenger {
	int id;
	String name;
	String desiredFlight;
	String allocatedFlight;
	int desiredSeat;
	int allocatedSeat;
	int ticketPrice;
	Passenger(int id,String name,String desiredFlight,String allocatedFlight,int desiredSeat,int allocatedSeat,int ticketPrice){
		this.id = id;
		this.name = name;
		this.desiredFlight = desiredFlight;
		this.allocatedFlight = allocatedFlight;
		this.desiredSeat = desiredSeat;
		this.allocatedSeat = allocatedSeat;
		this.ticketPrice = ticketPrice;
	}
    @Override
	public String toString() {
		return "id: "+id + " name: " + name + " allocatedFlight: "+ allocatedFlight + " allocatedSeat: "+ allocatedSeat+ " ticketPrice: "+ ticketPrice;
	}
	
}
