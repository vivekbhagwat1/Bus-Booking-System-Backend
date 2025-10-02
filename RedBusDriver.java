package arrays;

public class RedBusDriver {

	public static void main(String[] args) {
		
		
		RedBus r1 = new RedBus() ;
		
		r1.addBus("VRL","MH 12 CJ3454","Pune","Bengaluru","AC","Seater",
				"06:00PM","9:00AM",
				980,new String[] {"Warje","Swargate","Katraj","Wakad"},
				new String[] {"Jalhalli Cross","Silk Board","BTM Layout",
						"Majestic"},2500.0);
		r1.addBus("Inter City","MH 23 HJ5675","Pune","Mumbai","Non-AC","Seater",
				"06:45AM","09:45AM",180,new String[] {"Warje","Swargate","Katraj","Wakad"},
				new String[] {"Bandra","CST","Andheri","Vashi","Malad","Borivali"},450.0) ;
		
		r1.addBus("Purple","MH 35 GY4654","Pune","Nagpur","Non-AC","Seater", 
				"07:00PM","08:00AM",800,new String[] {"Warje","Swargate","Katraj","Wakad"},
				new String[] {"Chatrapati Square","Dharmpet","Wadi","Ajni","Chich Bhavan"},1200.0) ;
		
		
		r1.addBus("Dolphin","MH 12 UY54645","Pune","Goa","AC","Sleeper","09:00PM","08:00AM",
				430,new String[] {"Warje","Swargate","Katraj","Wakad"},
				new String[] {"Panaji","Vasco Da Gama","Arambol","Vagator","Candolim"},1200.0);
		
		r1.addBus("Purple","MH 12 CJ5454","Pune","Bengaluru","Non-AC","Seater",
				"04:00PM","7:00AM",
				980,new String[] {"Warje","Swargate","Katraj","Wakad"},
				new String[] {"Jalhalli Cross","Silk Board","BTM Layout",
						"Majestic"},1800.0);
		
		r1.addBus("Dolphin","MH 23 HJ5435","Pune","Mumbai","AC","Seater",
				"04:00AM","7:30AM",180,new String[] {"Warje","Swargate","Katraj","Wakad"},
				new String[] {"Bandra","CST","Andheri","Vashi","Malad","Borivali"},550.0) ;
		
		r1.addBus("VRL","MH 12 OJ54645","Pune","Goa","Non-AC","Sleeper","09:50PM","10:00AM",
				430,new String[] {"Warje","Swargate","Katraj","Wakad"},
				new String[] {"Panaji","Vasco Da Gama","Arambol","Vagator","Candolim"},1000.0);
		
		
		r1.signUp("Mahesh","mahesh@gmail.com",1234,8978564534l);
//		
		r1.login("mahesh@gmail.com",1234,8978564534l);
//		
		r1.searchBuses("Pune","Bengaluru","-");
//		
		r1.bookSeat(1,"Rahuli",22,'M',8978564534l,"Wakad","Jalhalli Cross","rahul@gmail.com",
				'C',2,1);
		
//		
		r1.searchBuses("Pune","Goa","-");
		
		r1.bookSeat(2,"Rahuli",22,'F',8978564534l,"Katraj","Panaji","rahul@gmail.com",'C',1,1);
		
		r1.showTrips(8978564534l);
		
		
		RedBus r2 = new RedBus() ;
//		
		r2.searchBuses("Pune","Bengaluru","06:00PM");
//		
		r2.signUp("Rani","rani@gmail.com",1234,787556544l);
		r2.login("rani@gmail.com",1234,787556544l);
		r2.bookSeat(1,"Rani",23,'F',787556544l,"Katraj","Majestic","rani@gmail.com",'C',3,1);
		
		r2.showTrips(787556544l);
	}
}
