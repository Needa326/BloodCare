package in.bloodsync.pojo;

public class BloodDonorPojo {
	private int donorId;
	private String name;
	private String bloodType;
	private String city;
	private String contact;
	private int bloodUnit;

	// Constructor
	public BloodDonorPojo(int donorId, String name, String bloodType, String city, String contact, int bloodUnit) {
		this.donorId = donorId;
		this.name = name;
		this.bloodType = bloodType;
		this.city = city;
		this.contact = contact;
		this.bloodUnit = bloodUnit;
	}

	public BloodDonorPojo() {

	}

	// Getters and Setters
	public int getDonorId() {
		return donorId;
	}

	public void setDonorId(int donorId) {
		this.donorId = donorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBloodType() {
		return bloodType;
	}

	public void setBloodType(String bloodType) {
		this.bloodType = bloodType;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public int getBloodUnit() {
		return bloodUnit;
	}

	public void setBloodUnit(int bloodUnit) {
		this.bloodUnit = bloodUnit;
	}

	@Override
	public String toString() {
		return "Donor [ID=" + donorId + ", Name=" + name + ", Blood Type=" + bloodType + ", City=" + city + ", Contact="
				+ contact + ", Blood Unit=" + bloodUnit + "]";
	}
}