package application;

public class EventRegistered {
	private int id;
	private String eventname;
	private String username;
	private int eventid;
	private int userid;
	private String useremail;
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}
	
	


	public String getEventname() {
		return eventname;
	}


	public void setEventname(String eventname) {
		this.eventname = eventname;
	}


	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}


	public int getEventid() {
		return eventid;
	}


	public void setEventid(int eventid) {
		this.eventid = eventid;
	}


	public int getUserid() {
		return userid;
	}


	public void setUserid(int userid) {
		this.userid = userid;
	}



	
	
	EventRegistered(int id,int eventid,String eventname,int userid,String username){
		this.id=id;
		this.eventid=eventid;
		this.eventname=eventname;
		this.userid=userid;
		this.username=username;
	}
	
	EventRegistered(int id,String username,String useremail){
		this.id=id;
		this.username=username;
		this.setUseremail(useremail);
	}


	 EventRegistered(int id, int eventid, String eventname) {
		this.id=id;
		this.eventid=eventid;
		this.eventname=eventname;
	}


	public String getUseremail() {
		return useremail;
	}


	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}
	

	
	
}
