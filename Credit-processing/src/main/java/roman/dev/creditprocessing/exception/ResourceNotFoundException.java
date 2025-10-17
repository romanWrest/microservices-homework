package roman.dev.creditprocessing.exception;

public class ResourceNotFoundException extends RuntimeException {
    private final String resourceName;

    public ResourceNotFoundException(String resourceName, String message) {
        super(message);
        this.resourceName = resourceName;
    }

    public ResourceNotFoundException(String message) {
        super(message);
        this.resourceName = "Ресурс";
    }

    public String getResourceName() {
        return resourceName;
    }
}
