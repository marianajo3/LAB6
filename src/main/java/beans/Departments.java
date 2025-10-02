package beans;

public class Departments {
    private Integer department_id;
    private String Department_name;
    private Integer Manager_id;
    private Integer Location_id;

    public Integer getDepartment_id() {
        return department_id;
    }
    public void setDepartment_id(Integer department_id) {
        this.department_id = department_id;
    }
    public String getDepartment_name() {
        return Department_name;
    }
    public void setDepartment_name(String Department_name) {
        this.Department_name = Department_name;
    }
    public Integer getManager_id() {
        return Manager_id;
    }
    public void setManager_id(Integer Manager_id) {
        this.Manager_id = Manager_id;
    }
    public Integer getLocation_id() {
        return Location_id;
    }
    public void setLocation_id(Integer Location_id) {
        this.Location_id = Location_id;
    }

}
