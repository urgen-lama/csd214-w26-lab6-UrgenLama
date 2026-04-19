package csd214.app.entities;

import jakarta.persistence.Entity;

@Entity
public class GuitarEntity extends ProductEntity {
    private String type;
    private int stringCount;

    public GuitarEntity() {}

    public GuitarEntity(String name, double price, String type, int stringCount) {
        super(name, price);
        this.type = type;
        this.stringCount = stringCount;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getStringCount() { return stringCount; }
    public void setStringCount(int stringCount) { this.stringCount = stringCount; }

    @Override
    public String toString() {
        return super.toString() + " | Type: " + type + " | Strings: " + stringCount;
    }
}