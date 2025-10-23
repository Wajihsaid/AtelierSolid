package OCPExercice;

public class SpaceSlotResourceAllocator extends ResourceAllocator {
    @Override
    protected int findFreeResourceSlot() {
        return 0;
    }

    @Override
    protected void markResourceBusy(int resourceId) {
    }

    @Override
    protected void markResourceFree(int resourceId) {
    }
}
