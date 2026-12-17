package de.customed.plugins.api;

import de.customed.diag.shared.dto.EvaluationDTO;
import de.customed.diag.shared.dto.PatientVisitDTO;
import de.customed.diag.shared.dto.ReportDTO;
import de.customed.diag.shared.dto.WorklistOrderDTO;

import java.util.List;

/** Read-only server data available during a server export. */
public interface ServerExportContext {

    long getEvaluationId();

    String getWorkstationName();

    /** ID of the user who requested the export, or null for system exports. */
    Long getUserId();

    EvaluationDTO getEvaluation();

    PatientVisitDTO getPatient();

    /** The evaluation's order, or null if it has none. */
    WorklistOrderDTO getOrder();

    /** Reads the attribute of this evaluation by key, or returns null if it does not exist. */
    String getEvaluationAttribute(String key);

    /** Reads up to 1000 reports for this evaluation in ascending report ID order. */
    List<ReportDTO> getReportHistory();
}
