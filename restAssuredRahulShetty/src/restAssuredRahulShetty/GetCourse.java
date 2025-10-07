package restAssuredRahulShetty;

public class GetCourse {

//	to create getter and setter methods select all variables and use shortcut Alt+Shift+S
	
	private String 	url;
	private String 	services;
	private String 	expertise;
	private InnerJson1 	courses;
	private String 	instructor;
	private String 	linkedin;
	
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getServices() {
		return services;
	}
	public void setServices(String services) {
		this.services = services;
	}
	public String getExpertise() {
		return expertise;
	}
	public void setExpertise(String expertise) {
		this.expertise = expertise;
	}
	public InnerJson1 getCourses() {
		return courses;
	}
	public void setCourses(InnerJson1 courses) {
		this.courses = courses;
	}
	public String getInstructor() {
		return instructor;
	}
	public void setInstructor(String instructor) {
		this.instructor = instructor;
	}
	public String getLinkedin() {
		return linkedin;
	}
	public void setLinkedin(String linkedin) {
		this.linkedin = linkedin;
	}

	
}
