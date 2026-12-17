package de.customed.diag.shared.enums;

/**
 * @author David Weisgerber
 */
public enum ReportType {
	//! Report was created by a computer
    AUTOMATIC,
	//! Report was created by an assistant -> the evaluation is prepared but not confirmed
    ASSISTANT,
	//! Report was created by a physician -> the evaluation is confirmed
    PHYSICIAN,
	UNKNOWN,
	//! Report came from an external product and is also set to confirmed
	EXTERNAL
}
