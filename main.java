import java.util.*;
public class main {
	static Scanner sc = new Scanner(System.in);
	static int id=0;
	static int ticketPrice = 5000;
	static List<Flight> flights = new ArrayList<>();
	public static void main(String[] args) {
		initializeFlights();
		ticketBooking tb = new ticketBooking(); 
		while(true) {
			System.out.println("\nFlight Booking System");
			System.out.println("1.book ticket");
			System.out.println("2.cancelticket");
			System.out.println("3.flights and passenger details");
			System.out.println("4. Exit");
			System.out.println("Enter your choice: ");
			int choice = sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:
				id++;
				System.out.println("Enter your name: ");
				String name = sc.nextLine();
				System.out.println("Enter your desired flight: ");
				String desiredFlight = sc.nextLine();
				System.out.println("Enter your desired Seat: ");
			    int desiredSeat = sc.nextInt();
			    tb.bookTicket(id,name,desiredFlight,desiredSeat,flights,ticketPrice);
			    ticketPrice+=200;
			    break;
			case 2:
				System.out.println("Enter ticket Id");
				int ticketId = sc.nextInt();
				sc.nextLine();
				tb.cancelTicket(ticketId, flights);
				ticketPrice-=200;
				break;
			case 3:
				System.out.println("Passenger details");
				tb.printDetails(flights);
				break;
			case 4:
				System.exit(0);
				break;
			}
		}

	}
	public static void initializeFlights() {
		flights.add(new Flight("indigo"));
		flights.add(new Flight("airindia"));
		flights.add(new Flight("kingfisher"));
	}

}
