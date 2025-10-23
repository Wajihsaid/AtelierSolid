package OCPExercice;

public class ResourceAllocatorClient {
    public static void main(String[] args) {
        ResourceAllocator timeAllocator = new TimeSlotResourceAllocator();
        int timeId = timeAllocator.allocate();

        ResourceAllocator spaceAllocator = new SpaceSlotResourceAllocator();
        int spaceId = spaceAllocator.allocate();
    }
}
