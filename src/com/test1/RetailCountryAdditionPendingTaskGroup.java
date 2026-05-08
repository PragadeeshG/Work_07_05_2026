package com.test1;

public class RetailCountryAdditionPendingTaskGroup {
	private String taskGroupNumber;
	private String url;
	private String taskGroupType;
	private String state;
	private String reason;
	private String countryCode;
	private String namOfCountry;
	private Integer additionSatus;
	private String alternateApproval;
	private String assignedTo;
	private String createdBy;

	public RetailCountryAdditionPendingTaskGroup() {

	}

	public RetailCountryAdditionPendingTaskGroup(String taskGroupNumber, String url, String taskGroupType, String state,
			String reason, String countryCode, String namOfCountry, Integer additionSatus, String alternateApproval,
			String assignedTo, String createdBy) {
		super();
		this.taskGroupNumber = taskGroupNumber;
		this.url = url;
		this.taskGroupType = taskGroupType;
		this.state = state;
		this.reason = reason;
		this.countryCode = countryCode;
		this.namOfCountry = namOfCountry;
		this.additionSatus = additionSatus;
		this.alternateApproval = alternateApproval;
		this.assignedTo = assignedTo;
		this.createdBy = createdBy;
	}

	public String getTaskGroupNumber() {
		return taskGroupNumber;
	}

	public void setTaskGroupNumber(String taskGroupNumber) {
		this.taskGroupNumber = taskGroupNumber;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getTaskGroupType() {
		return taskGroupType;
	}

	public void setTaskGroupType(String taskGroupType) {
		this.taskGroupType = taskGroupType;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getNamOfCountry() {
		return namOfCountry;
	}

	public void setNamOfCountry(String namOfCountry) {
		this.namOfCountry = namOfCountry;
	}

	public Integer getAdditionSatus() {
		return additionSatus;
	}

	public void setAdditionSatus(Integer additionSatus) {
		this.additionSatus = additionSatus;
	}

	public String getAlternateApproval() {
		return alternateApproval;
	}

	public void setAlternateApproval(String alternateApproval) {
		this.alternateApproval = alternateApproval;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

}
