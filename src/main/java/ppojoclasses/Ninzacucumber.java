package ppojoclasses;

public class Ninzacucumber {
	
	public class ninzacucumber {
		    private String createdBy;
		    private String projectName;
		    private String status;
		    private int teamSize;

		    // No-argument constructor (required for Jackson/RestAssured)
		    public ninzacucumber() {}

		    // Parameterized constructor
		    public ninzacucumber(String createdBy, String projectName, String status, int teamSize) {
		        this.createdBy = createdBy;
		        this.projectName = projectName;
		        this.status = status;
		        this.teamSize = teamSize;
		    }

		    // Getters and Setters
		    public String getCreatedBy() { return createdBy; }
		    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

		    public String getProjectName() { return projectName; }
		    public void setProjectName(String projectName) { this.projectName = projectName; }

		    public String getStatus() { return status; }
		    public void setStatus(String status) { this.status = status; }

		    public int getTeamSize() { return teamSize; }
		    public void setTeamSize(int teamSize) { this.teamSize = teamSize; }
		}


}
