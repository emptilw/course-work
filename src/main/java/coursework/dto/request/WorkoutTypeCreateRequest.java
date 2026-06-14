package coursework.dto.request;

public class WorkoutTypeCreateRequest {

    private String name;
    private String description;

    public WorkoutTypeCreateRequest() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
