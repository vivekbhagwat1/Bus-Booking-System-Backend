package arrays;

import java.util.Arrays;

public class RedBus {

	private AccountDB  ref1;
	private BusDB  ref2;
	
	boolean login ;
	
	{
		ref2 =  new BusDB() ;
		
		ref1 = new AccountDB() ;
		
		System.out.println("Bus and Account DB Loaded!");
	}
	
	public RedBus() {
		// TODO Auto-generated constructor stub
	}
	
	
	public void login(String email, int pin, long phno)
	{
		if (ref2.count>0) {
			
			if (ref1.findAccount(new Account(null, email, pin, phno))>-1) {
				
				login = true ;
				
				System.out.println("Login success!");
			}
			else
			{
				System.out.println("Please sign up!");
			}
			
		}
		else
		{
			System.out.println("No buses added yet!");
		}
	
	}
	
	public void signUp(String name, String email, int pin, long phno)
	{
		if (!login) {
			
			Account ac = new Account(name, email, pin, phno) ;
			
			if (ref1.findAccount(ac)==-1) {
				
				ref1.addAccount(name, email, pin, phno) ;
				
			} else {
				
				System.out.println("Account already present!");
				System.out.println("Please login!");
			}
		}
		else
		{
			System.out.println("already logged in!");
		}
	}
	
	public void removeAccount(String name, String email, int pin, long phno)
	{
		if (login) {
			
			ref1.removeAccount(name, email, pin, phno) ;
		}
		else
		{
			System.out.println("Please login!");
		}
	}
	
	
	public boolean addBus(String name, String no, String start, String end, String type, 
			String seatType, String startTime,
			String endTime, int dist, String[] boarding, String[] drop,double price)
	{
		return ref2.addBus(name, no, start, end, type, seatType, startTime, endTime, dist, boarding, drop, price) ;
		
		
	}
	
	public void searchBuses(String start, String end,String timing)
	{
		ref2.searchBuses(start, end, timing);
	}
	
	
	
	public void bookSeat(int no,String name, int age, char gen, long phno, 
			String boarding,String dest, String email,char row, int seatNo,
			int noOfSeats)
	{
		if (login) {
			
			Bus ref = ref2.selectBus(no) ;
			
			System.out.println(ref);
			int accountIndex = ref1.findAccountByPhno(phno) ;
			if (ref!=null && accountIndex>-1) {
				
				ref.bookSeat(name, age, gen, phno, boarding, dest, email, row, seatNo, noOfSeats);
				
				ref1.db[accountIndex].addTrip(boarding, dest,ref.startTime,ref.no,ref.name,ref.seatPrice) ;
				
				ref1.db[accountIndex].tripCount++ ;
				
				System.out.println("Seat booked!");
				
				ref.showSeats();
				
				
			}
			else
			{
				System.out.println("Bus cannot be booked!");
			}
		}
		else
		{
			System.out.println("Please login!");
		}
	}
	
	
	public void showTrips(long phno)
	{
		if (login) {
			
			int index = ref1.findAccountByPhno(phno) ;
			if (index >-1) {
				
				for (int i = 0; i <ref1.db[index].tripCount; i++) {
					
					System.out.println(ref1.db[index].trips[i]);
				}
			}
			else
			{
				System.out.println("No trips found!");
			}
		}
		else
		{
			System.out.println("Please login!");
		}
	}
	
	
}
