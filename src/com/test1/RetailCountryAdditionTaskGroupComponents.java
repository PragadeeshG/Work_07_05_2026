package com.test1;

public class RetailCountryAdditionTaskGroupComponents {
	private String taskGroupNumber;
	private String systemInfo;
	private boolean componentAchieved;
	private Integer componentGrp;
	private String applicationGrpId;
	private String affectedDownstreams;
	private Integer impactedEnvironment;
	private Integer testPhase;
	private String testActivity;
	private Integer issueDescription;
	private String plannedStartDate;
	private String plannedEndDate;
	private String dueDate;

	public RetailCountryAdditionTaskGroupComponents() {

	}

	public RetailCountryAdditionTaskGroupComponents(String taskGroupNumber, String systemInfo,
			boolean componentAchieved, Integer componentGrp, String applicationGrpId, String affectedDownstreams,
			Integer impactedEnvironment, Integer testPhase, String testActivity, Integer issueDescription,
			String plannedStartDate, String plannedEndDate, String dueDate) {
		super();
		this.taskGroupNumber = taskGroupNumber;
		this.systemInfo = systemInfo;
		this.componentAchieved = componentAchieved;
		this.componentGrp = componentGrp;
		this.applicationGrpId = applicationGrpId;
		this.affectedDownstreams = affectedDownstreams;
		this.impactedEnvironment = impactedEnvironment;
		this.testPhase = testPhase;
		this.testActivity = testActivity;
		this.issueDescription = issueDescription;
		this.plannedStartDate = plannedStartDate;
		this.plannedEndDate = plannedEndDate;
		this.dueDate = dueDate;
	}

	public String getTaskGroupNumber() {
		return taskGroupNumber;
	}

	public void setTaskGroupNumber(String taskGroupNumber) {
		this.taskGroupNumber = taskGroupNumber;
	}

	public String getSystemInfo() {
		return systemInfo;
	}

	public void setSystemInfo(String systemInfo) {
		this.systemInfo = systemInfo;
	}

	public boolean isComponentAchieved() {
		return componentAchieved;
	}

	public void setComponentAchieved(boolean componentAchieved) {
		this.componentAchieved = componentAchieved;
	}

	public Integer getComponentGrp() {
		return componentGrp;
	}

	public void setComponentGrp(Integer componentGrp) {
		this.componentGrp = componentGrp;
	}

	public String getApplicationGrpId() {
		return applicationGrpId;
	}

	public void setApplicationGrpId(String applicationGrpId) {
		this.applicationGrpId = applicationGrpId;
	}

	public String getAffectedDownstreams() {
		return affectedDownstreams;
	}

	public void setAffectedDownstreams(String affectedDownstreams) {
		this.affectedDownstreams = affectedDownstreams;
	}

	public Integer getImpactedEnvironment() {
		return impactedEnvironment;
	}

	public void setImpactedEnvironment(Integer impactedEnvironment) {
		this.impactedEnvironment = impactedEnvironment;
	}

	public Integer getTestPhase() {
		return testPhase;
	}

	public void setTestPhase(Integer testPhase) {
		this.testPhase = testPhase;
	}

	public String getTestActivity() {
		return testActivity;
	}

	public void setTestActivity(String testActivity) {
		this.testActivity = testActivity;
	}

	public Integer getIssueDescription() {
		return issueDescription;
	}

	public void setIssueDescription(Integer issueDescription) {
		this.issueDescription = issueDescription;
	}

	public String getPlannedStartDate() {
		return plannedStartDate;
	}

	public void setPlannedStartDate(String plannedStartDate) {
		this.plannedStartDate = plannedStartDate;
	}

	public String getPlannedEndDate() {
		return plannedEndDate;
	}

	public void setPlannedEndDate(String plannedEndDate) {
		this.plannedEndDate = plannedEndDate;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

}
