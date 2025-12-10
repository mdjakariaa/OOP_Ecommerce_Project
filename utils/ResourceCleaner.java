package utils;

public class ResourceCleaner {
    private String name;
    public ResourceCleaner(String name) { this.name = name; }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Garbage collected → " + name);
    }
}