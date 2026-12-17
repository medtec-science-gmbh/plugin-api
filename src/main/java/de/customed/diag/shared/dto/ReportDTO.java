package de.customed.diag.shared.dto;

import de.customed.diag.shared.enums.EvaluationType;
import de.customed.diag.shared.enums.ReportType;

import java.util.Date;
import java.util.UUID;

/**
 * @author David Weisgerber
 */
public class ReportDTO {
    private String text;

    private long evaluation;

    private long patient;

    private ReportType type;

    private Date reportDate;

    private String user;

    private Long userId;

    private EvaluationType evaluationType;

    private UUID guid;
	
    public ReportDTO(String text, Long evaluation, Long patient, ReportType type, Date reportDate, String user, Long userId, EvaluationType evaluationType, UUID guid) {

        this.text = text;

        if (evaluation != null) {
            this.evaluation = evaluation;
        }

        if (patient != null) {
            this.patient = patient;
        }

        this.type = type;
        this.reportDate = reportDate;
        this.user = user;
        this.userId = userId;

	this.evaluationType = evaluationType;
	
	this.guid = guid;
    }

    public ReportDTO() {
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public long getEvaluation() {
        return evaluation;
    }

    public void setEvaluation(long evaluation) {
        this.evaluation = evaluation;
    }

    public long getPatient() {
        return patient;
    }

    public void setPatient(long patient) {
        this.patient = patient;
    }

    public ReportType getType() {
        return type;
    }

    public void setType(ReportType type) {
        this.type = type;
    }

    public Date getReportDate() {
        return reportDate;
    }

    public void setReportDate(Date reportDate) {
        this.reportDate = reportDate;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

	public EvaluationType getEvaluationType() {
		return evaluationType;
	}

	public void setEvaluationType(EvaluationType evaluationType) {
		this.evaluationType = evaluationType;
	}

	public UUID getGuid() {
		return guid;
	}

	public void setGuid(UUID guid) {
		this.guid = guid;
	}

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
