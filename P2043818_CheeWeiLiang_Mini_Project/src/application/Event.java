package application;

import java.sql.Date;

public class Event {
	private int id;
	private String name;
	private String type;
	private String venue;
	private Date date;
	private String timestart;
	private String timeend;
	private float price;
	private int agemin;
	private int agemax;
	private int slot;
	private String organizer;
	private int slottaken;
	
	Event(int id,String name,String type,String venue,Date date,String timestart,String timeend,float price,int agemin,int agemax,int slot,String organizer,int slottaken){
		this.id=id;
		this.name = name;
		this.type=type;
		this.venue = venue;
		this.date=date;
		this.timestart=timestart;
		this.timeend=timeend;
		this.price=price;
		this.agemin=agemin;
		this.agemax=agemax;
		this.slot=slot;
		this.organizer=organizer;
		this.slottaken=slottaken;
		
	}
	//For registered event
	Event(int id,String name,String type,String venue,Date date,String timestart,String timeend,float price,int slot,String organizer,int slottaken){
		this.id=id;
		this.name = name;
		this.type=type;
		this.venue = venue;
		this.date=date;
		this.timestart=timestart;
		this.timeend=timeend;
		this.price=price;
		this.slot=slot;
		this.organizer=organizer;
		this.slottaken=slottaken;
	}
	
	Event(int id,String name){
		this.id=id;
		this.name=name;
	}

	public Event(int id, String name,String venue, Date date, String timestart, String timeend, float price) {
		this.id=id;
		this.name = name;
		this.venue = venue;
		this.date=date;
		this.timestart=timestart;
		this.timeend=timeend;
		this.price=price;
		}
	
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setType(String type) {
		this.type = type;
	}
	public void setVenue(String venue) {
		this.venue = venue;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public void setTimestart(String timestart) {
		this.timestart = timestart;
	}
	public void setTimeend(String timeend) {
		this.timeend = timeend;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public void setAgemin(int agemin) {
		this.agemin = agemin;
	}
	public void setAgemax(int agemax) {
		this.agemax = agemax;
	}
	public void setSlot(int slot) {
		this.slot = slot;
	}
	public void setOrganizer(String organizer) {
		this.organizer = organizer;
	}
	public void setSlottaken(int slottaken) {
		this.slottaken = slottaken;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getType() {
		return type;
	}

	public String getVenue() {
		return venue;
	}

	public Date getDate() {
		return date;
	}

	public String getTimestart() {
		return timestart;
	}

	public String getTimeend() {
		return timeend;
	}

	public float getPrice() {
		return price;
	}

	public int getAgemin() {
		return agemin;
	}

	public int getAgemax() {
		return agemax;
	}

	public int getSlot() {
		return slot;
	}

	public String getOrganizer() {
		return organizer;
	}

	public int getSlottaken() {
		return slottaken;
	}
	
}
