package model;

public class Address {
    private int addressId;
    private String streetName;
    private String postalCode;
    private String district;
    private String country;

    public Address() {}

    public Address(int addressId, String streetName, String postalCode, String district, String country) {
        this.addressId = addressId;
        this.streetName = streetName;
        this.postalCode = postalCode;
        this.district = district;
        this.country = country;
    }

    // Getters and Setters
    public int getAddressId() { return addressId; }
    public void setAddressId(int addressId) { this.addressId = addressId; }

    public String getStreetName() { return streetName; }
    public void setStreetName(String streetName) { this.streetName = streetName; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
