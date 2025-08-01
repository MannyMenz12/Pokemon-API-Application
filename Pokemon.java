public class Pokemon {
    private String name;
    private int height;
    private int weight;

    // Getters
    public String getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    //: toString() for easier printing
    @Override
    public String toString() {
        return "Name: " + name + "\nHeight: " + height + "\nWeight: " + weight;
    }
}
