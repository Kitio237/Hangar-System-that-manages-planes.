
public interface HangarInterface <T>{

	
	void addPlane(T plane); // Adds a plane to the hangar
	 T removePlane(); // Removes and returns the most recently added plane from the hangar
	
	T getCurrentPlane(); // Retrieves the most recently added plane without removing it
	
	 boolean isEmpty(); // Checks if the hangar is empty
	 boolean isFull(); // Checks if the hangar is full
	void clearHangar(); // Clears all planes from the hangar
	String getHangarStatus(); // Provides the current status of the hangar
}
