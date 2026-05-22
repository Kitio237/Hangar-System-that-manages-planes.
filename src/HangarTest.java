
public class HangarTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 
		        
		        Hangar<Plane> myHangar = new Hangar<>(7);

		        
		        Plane removed = myHangar.removePlane();
		        if (removed == null) {
		            System.out.println("Hangar is empty. No planes to remove.");
		        }

		      
		        Plane cessna = new Plane("Cessna 172", "Light Aircraft");
		        Plane boeing737 = new Plane("Boeing 737", "Commercial Jet");

		      
		        myHangar.addPlane(cessna);
		        System.out.println(cessna + " added to the hangar.");
		        
		        myHangar.addPlane(boeing737);
		        System.out.println(boeing737 + " added to the hangar.");

		      
		        System.out.println(myHangar.getHangarStatus());

		        Plane removed1 = myHangar.removePlane();
		        System.out.println(removed1 + " removed from the hangar.");
		        System.out.println(myHangar.getHangarStatus());

		        Plane removed2 = myHangar.removePlane();
		        System.out.println(removed2 + " removed from the hangar.");

		        Plane airbus = new Plane("Airbus A320", "Commercial Jet");
		        Plane boeing747 = new Plane("Boeing 747", "Commercial Jet");
		        Plane embraer = new Plane("Embraer 190", "Regional Jet");
		        Plane bombardier = new Plane("Bombardier CRJ200", "Regional Jet");
		        Plane cessnaCaravan = new Plane("Cessna 208 Caravan", "Light Aircraft");
		        Plane piper = new Plane("Piper Navajo", "Light Aircraft");

		        myHangar.addPlane(airbus);
		        System.out.println(airbus + " added to the hangar.");
		        
		        myHangar.addPlane(boeing747);
		        System.out.println(boeing747 + " added to the hangar.");
		        
		        myHangar.addPlane(embraer);
		        System.out.println(embraer + " added to the hangar.");
		        
		        myHangar.addPlane(bombardier);
		        System.out.println(bombardier + " added to the hangar.");
		        
		        myHangar.addPlane(cessnaCaravan);
		        System.out.println(cessnaCaravan + " added to the hangar.");

		        myHangar.addPlane(piper); 
		    }
		


	

}
