package org.example;

public class Location {
    private String country;
    private String city;
    private String address;
    private Double latitude;
    private Double longitude;

    private Location(Builder builder) {

    }

    public static class Builder {
        private String country;
        private String city;
        private String address;
        private Double latitude;
        private Double longitude;

        public Builder(String country) {
            this.country = country;
        }

        public Builder setCity(String city) {
            this.city = city;
            return this;
        }
        public Builder setAddress(String address) {
            this.address = address;
            return this;
        }
        public Builder setLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }
        public Builder setLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }

        public Location build() throws LocationException {
            if (country == null || country.equals("")) {
                throw new LocationException("Location Exception: Country is missing.");
            }
            return new Location(this);
        }
    }
}
