package com.canteenhub.backend.dto;

public class MenuItemRequest {
    private String name;
    private String category;
    private Double price;
    private String description;
    private String image;
    private Boolean veg;
    private Boolean bestseller;
    private Double rating;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Boolean getVeg() { return veg; }
    public void setVeg(Boolean veg) { this.veg = veg; }

    public Boolean getBestseller() { return bestseller; }
    public void setBestseller(Boolean bestseller) { this.bestseller = bestseller; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
}
