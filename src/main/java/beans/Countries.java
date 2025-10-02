package beans;

import java.math.BigDecimal;

public class Countries {
    private Integer Country_id;
    private String Country_name;
    private BigDecimal Region_id;

    public Integer getCountry_id() {
        return Country_id;
    }
    public void setCountry_id(Integer Country_id) {
        this.Country_id = Country_id;
    }
    public String getCountry_name() {
        return Country_name;
    }
    public void setCountry_name(String Country_name) {
        this.Country_name = Country_name;
    }
    public BigDecimal getRegion_id() {
        return Region_id;
    }
    public void setRegion_id(BigDecimal Region_id) {
        this.Region_id = Region_id;
    }

}
