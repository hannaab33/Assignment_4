package assignment4;

public class ManagementCompany {

    public static final int MAX_PROPERTIES = 5;

    private String name;
    private String taxID;
    private Property[] properties;
    private int propertyCount;

    public ManagementCompany(String name, String taxID) {
        this.name = name;
        this.taxID = taxID;
        properties = new Property[MAX_PROPERTIES];
        propertyCount = 0;
    }

    // Copy constructor (deep copy)
    public ManagementCompany(ManagementCompany other) {
        if (other != null) {
            this.name = other.name;
            this.taxID = other.taxID;
            this.propertyCount = other.propertyCount;

            properties = new Property[MAX_PROPERTIES];
            for (int i = 0; i < propertyCount; i++) {
                properties[i] = new Property(other.properties[i]);
            }
        }
    }

    public int addProperty(Property p) {
        if (p == null || propertyCount >= MAX_PROPERTIES) {
            return -1;
        }

        properties[propertyCount] = new Property(p); // deep copy
        propertyCount++;
        return propertyCount - 1;
    }

    public double totalRent() {
        double total = 0;
        for (int i = 0; i < propertyCount; i++) {
            total += properties[i].getRentAmount();
        }
        return total;
    }

    public int getPropertyCount() {
        return propertyCount;
    }

    public Property getProperty(int index) {
        if (index >= 0 && index < propertyCount) {
            return properties[index];
        }
        return null;
    }

    public String getName() {
        return name;
    }

    public String getTaxId() {
        return taxID;
    }

    @Override
    public String toString() {
        String result = "";
        result += "Management Company: " + name + " (Tax ID: " + taxID + ")\n";
        result += "Properties:\n";

        for (int i = 0; i < propertyCount; i++) {
            Property p = properties[i];
            result += i + ": " + p.getPropertyName() + ", "
                    + p.getCity() + ", Rent: $"
                    + String.format("%.2f", p.getRentAmount())
                    + ", Owner: " + p.getOwner() + "\n";
        }

        return result;
    }
}