public class Property {

    private int propertyId;
    private String propertyType;
    private String city;
    private int propertySize;
    private int bathrooms;
    private int bedrooms;
    private String availableDate;
    private boolean swimmingPool;
    private boolean garage;
    private boolean petAllowed;

    public Property(int propertyId, String propertyType, String city, int propertySize, int bathrooms, int bedrooms, String availableDate, boolean swimmingPool, boolean garage, boolean petAllowed) {
        this.propertyId = propertyId;
        this.propertyType = propertyType;
        this.city = city;
        this.propertySize = propertySize;
        this.bathrooms = bathrooms;
        this.bedrooms = bedrooms;
        this.availableDate = availableDate;
        this.swimmingPool = swimmingPool;
        this.garage = garage;
        this.petAllowed = petAllowed;
    }

    public int getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(int propertyId) {
        this.propertyId = propertyId;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getPropertySize() {
        return propertySize;
    }

    public void setPropertySize(int propertySize) {
        this.propertySize = propertySize;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(int bathrooms) {
        this.bathrooms = bathrooms;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public String getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(String availableDate) {
        this.availableDate = availableDate;
    }

    public boolean isSwimmingPool() {
        return swimmingPool;
    }

    public void setSwimmingPool(boolean swimmingPool) {
        this.swimmingPool = swimmingPool;
    }

    public boolean isGarage() {
        return garage;
    }

    public void setGarage(boolean garage) {
        this.garage = garage;
    }

    public boolean isPetAllowed() {
        return petAllowed;
    }

    public void setPetAllowed(boolean petAllowed) {
        this.petAllowed = petAllowed;
    }
}
