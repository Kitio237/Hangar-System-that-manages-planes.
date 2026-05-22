import java.util.ArrayList;
import java.util.List;

public class Hangar<T>  implements  HangarInterface <T> {
	
	List<T>planes=new ArrayList<>();

	private int capacity;
	// Initializes the hangar with a specified capacity
	public Hangar(int capacity) {
		this.capacity = capacity; 
	}
	
	// Adds a plane to the hangar if it's not full
	public void addPlane(T plane) {
		
		
		if (this.capacity > planes.size()) {
			planes.add(plane);
			System.out.println("The plane has been add successfully");
		}
		else {
			System.out.println("No more space to add planes!!");
		}
	
	}
	// Removes and returns the most recently added plane if the hangar is not empty
	public T removePlane() {
		if (!planes.isEmpty()) {
			return planes.remove(planes.size()-1);
		}
		else {
			return null;
		}
		
		 
	 }
	
	// Retrieves the most recently added plane without removing it if the hangar is not empty
	 public T getCurrentPlane() {
		 
		 if (!planes.isEmpty()) {
				return planes.get(planes.size()-1) ;
			}
			else {
				return null;
			}
		 
	 }
	
	 // Checks if the hangar is empty
	 public boolean isEmpty() {
		 if (!planes.isEmpty()) {
				return true;
			}
			else {
				return false;
			}
		 
		 
	 }
	
	// Checks if the hangar is full
	 public boolean isFull() {
		 if (this.capacity<planes.size()) {
			 return true;
		 }
		 else {
			 return false;
		 }
		 
	 }
	
	 // Clears all planes from the hangar
	 public void clearHangar() {
		 
		 planes.clear();
		 System.out.println("The hangar has been clear");
		 
	 }
	
	 // Provides the current status of the hangar
	 public String getHangarStatus() {
		 
		 return   "The hangar status: " + planes.size() + " | " + this.capacity + " planes.";
		 
	 }

}
