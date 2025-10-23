package OCPExercice;

public abstract class ResourceAllocator {
    protected static final int INVALID_RESOURCE_ID = -1;

    public int allocate() {
        int resourceId = findFreeResourceSlot();
        markResourceBusy(resourceId);
        return resourceId;
    }

    public void free(int resourceId) {
        markResourceFree(resourceId);
    }

    protected abstract int findFreeResourceSlot();
    protected abstract void markResourceBusy(int resourceId);
    protected abstract void markResourceFree(int resourceId);
}
