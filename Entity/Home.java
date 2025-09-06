package Entity;

public class Home {
    private String homeId;
    private String address;
    private String homeType;
	private int sqftArea;
	private int bedrooms;
	private int bathrooms;
	private double rent;
	private int serviceCharge;
	private String contactNumber;
    private int availableUnits;

    private static int homeCounter = 0;
    
    public Home() {}

    public Home(String homeId, String address, String homeType, int sqftArea, int bedrooms, int bathrooms, double rent, int serviceCharge, String contactNumber, int availableUnits) {
        this.homeId = homeId;
        this.address = address;
        this.homeType = homeType;
		this.sqftArea = sqftArea;
		this.bedrooms = bedrooms;
		this.bathrooms = bathrooms;
        this.rent = rent;
		this.serviceCharge = serviceCharge;
		this.contactNumber = contactNumber;
        this.availableUnits = availableUnits;
        homeCounter++;
    }

    public void setHomeId(String homeId) {
        this.homeId = homeId;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setHomeType(String homeType) {
        this.homeType = homeType;
    }
	
	public void setSqftArea(int sqftArea) {
		this.sqftArea = sqftArea;
	}
	
	public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }
	
	public void setBathrooms(int bathrooms) {
		this.bathrooms = bathrooms;
	}
	
	public void setRent(double rent) {
		this.rent = rent;
	}
	
	public void setServiceCharge(int serviceCharge) {
		this.serviceCharge = serviceCharge;
	}
	
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	

    public void setAvailableUnits(int availableUnits) {
        this.availableUnits = availableUnits;
    }

    public String getHomeId() {
        return homeId;
    }

    public String getAddress() {
        return address;
    }

    public String getHomeType() {
        return homeType;
    }
	
	public int getSqftArea() {
		return sqftArea;
	}
	
	public int getBedrooms() {
		return bedrooms;
	}
	
	public int getBathrooms () {
		return bathrooms;
	}

    public double getRent() {
        return rent;
    }
	
	public int getServiceCharge() {
		return serviceCharge;
	}
	
	public String getContactNumber() {
		return contactNumber;
	}

    public int getAvailableUnits() {
        return availableUnits;
    }

    public void showHomeInfo() {
        System.out.println("Home Id : " + homeId);
        System.out.println("Address : " + address);
        System.out.println("Home Type : " + homeType);
		System.out.println("Total Area : " + sqftArea);
		System.out.println("Bedrooms : " + bedrooms);
		System.out.println("Bathrooms : " + bathrooms);
        System.out.println("Rent : " + rent);
		System.out.println("Service Charge: " + serviceCharge);
		System.out.println("Contact Number: " + contactNumber);
		System.out.println("Available Units : " + availableUnits);
    }

    public String getHomeAsString() {
        String data = "Home Id : " + homeId + "\n" +
                "Address : " + address + "\n" +
                "Home Type : " + homeType + "\n" +
				"Total Area : " + sqftArea + "\n" +
				"Bedrooms : " + bedrooms + "\n" +
				"Bathrooms : " + bathrooms + "\n" +
                "Rent : $" + rent + "\n" +
				"Service Charge: " + serviceCharge + "\n" +
				"Contact Number: " + contactNumber + "\n" +
                "Available Units : " + availableUnits + "\n";
        return data;
    }

    public void addAvailableUnits(int units) {
        availableUnits += units;
    }

    public static void totalNumberOfUniqueHomes() {
        System.out.println("Total Number Of Unique Homes : " + homeCounter);
    }
}