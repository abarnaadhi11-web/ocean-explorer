// PROJECT: OCEAN EXPLORER
// Marine Life Monitoring System
// Java Basics and OOP Fundamentals

// Base Class
class MarineAnimal {
    private String name;
    private String habitat;
    private String status;

    // Constructor
    MarineAnimal(String name, String habitat, String status) {
        this.name = name;
        this.habitat = habitat;
        this.status = status;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Display Method
    public void displayInfo() {
        System.out.println("Animal Name: " + name);
        System.out.println("Habitat: " + habitat);
        System.out.println("Status: " + status);
    }
}

// Inheritance - Fish Class
class Fish extends MarineAnimal {
    Fish(String name, String habitat, String status) {
        super(name, habitat, status);
    }

    @Override
    public void displayInfo() {
        System.out.println("Category: Marine Fish");
        super.displayInfo();
    }
}

// Inheritance - Mammal Class
class MarineMammal extends MarineAnimal {
    MarineMammal(String name, String habitat, String status) {
        super(name, habitat, status);
    }

    @Override
    public void displayInfo() {
        System.out.println("Category: Marine Mammal");
        super.displayInfo();
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("\tOCEAN EXPLORER");
        System.out.println(" MARINE LIFE MONITORING SYSTEM");
        System.out.println("================================");

        // Array of Objects
        MarineAnimal[] animals = new MarineAnimal[4];

        animals[0] = new Fish("Clownfish", "Coral Reef", "Safe");
        animals[1] = new MarineMammal("Blue Whale", "Open Ocean", "Protected");
        animals[2] = new Fish("Seahorse", "Sea Grass", "Protected");
        animals[3] = new MarineMammal("Dolphin", "Coastal Water", "Safe");

        // Loop and Conditions
        for (int i = 0; i < animals.length; i++) {
            System.out.println("\n--- Animal " + (i + 1) + " ---");

            // Polymorphism
            animals[i].displayInfo();

            // Condition
            if (animals[i].getStatus().equals("Protected")) {
                System.out.println("Action: Conservation Required");
            } else {
                System.out.println("Action: Monitor Regularly");
            }
        }

        System.out.println("\n================================");
        System.out.println("\tEND OF OCEAN EXPLORER");
        System.out.println("================================");
    }
}
