    package com.example.backend1.model;

    import javax.persistence.*;

    @Entity
    @Table(name = "home_stay")
    public class HomeStay {
        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Long id;

        private String name;

        @ManyToOne
        @JoinColumn(name = "city_id") // Khóa ngoại tới City
        private City city;

        private int bedroom;
        private double price;
        private int bathroom;

        private String description;

        public HomeStay() {
        }

        public HomeStay(Long id, String name, City city, int bedroom, double price, int bathroom, String description) {
            this.id = id;
            this.name = name;
            this.city = city;
            this.bedroom = bedroom;
            this.price = price;
            this.bathroom = bathroom;
            this.description = description;
        }

        // Getter & Setter
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public City getCity() {
            return city;
        }

        public void setCity(City city) {
            this.city = city;
        }

        public int getBedroom() {
            return bedroom;
        }

        public void setBedroom(int bedroom) {
            this.bedroom = bedroom;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getBathroom() {
            return bathroom;
        }

        public void setBathroom(int bathroom) {
            this.bathroom = bathroom;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }
