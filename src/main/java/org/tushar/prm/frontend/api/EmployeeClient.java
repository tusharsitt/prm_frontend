package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.employee.AddEmployeeSkillRequest;
import org.tushar.prm.frontend.dto.employee.AssignManagerRequest;
import org.tushar.prm.frontend.dto.employee.EmployeeResponse;
import org.tushar.prm.frontend.dto.employee.EmployeeSkillResponse;
import org.tushar.prm.frontend.dto.employee.UpdateEmployeeRequest;

import java.util.List;

/**
 * HTTP client for the {@code /v1/api/employees} resource.
 *
 * <p>All methods automatically attach the current JWT token via the
 * inherited {@link BaseApiClient} helpers.
 */
public class EmployeeClient extends BaseApiClient {

    public EmployeeClient(UserSession userSession) {
        super(userSession);
    }

    /**
     * Fetches all employees in the system.
     *
     * @return list of all employees
     * @throws ApiException on HTTP or network error
     */
    public List<EmployeeResponse> getAllEmployees() throws ApiException {
        return getList("/employees", EmployeeResponse.class);
    }

    /**
     * Updates an employee's department.
     *
     * @param employeeId the employee's user ID
     * @param request    update payload (department only)
     * @return the updated employee record
     * @throws ApiException on HTTP or network error
     */
    public EmployeeResponse updateEmployee(int employeeId, UpdateEmployeeRequest request) throws ApiException {
        return put("/employees/" + employeeId, request, EmployeeResponse.class);
    }

    /**
     * Retrieves all skills currently assigned to an employee.
     *
     * @param employeeId the employee's user ID
     * @return list of the employee's skills with proficiency
     * @throws ApiException on HTTP or network error
     */
    public List<EmployeeSkillResponse> getEmployeeSkills(int employeeId) throws ApiException {
        return getList("/employees/" + employeeId + "/skills", EmployeeSkillResponse.class);
    }

    /**
     * Adds a skill to an employee.
     *
     * @param employeeId the employee's user ID
     * @param request    skill name, category, and proficiency level
     * @return the newly created skill assignment
     * @throws ApiException on HTTP or network error
     */
    public EmployeeSkillResponse addEmployeeSkill(int employeeId, AddEmployeeSkillRequest request) throws ApiException {
        return post("/employees/" + employeeId + "/skills", request, EmployeeSkillResponse.class);
    }

    /**
     * Links an employee to a manager.
     *
     * @param employeeId the employee's user ID
     * @param request    contains the manager's user ID
     * @return the updated employee record
     * @throws ApiException on HTTP or network error
     */
    public EmployeeResponse assignManager(int employeeId, AssignManagerRequest request) throws ApiException {
        return put("/employees/" + employeeId + "/manager", request, EmployeeResponse.class);
    }

    public EmployeeResponse getEmployeeById(int id) throws ApiException {
        return get("/employees/" + id, EmployeeResponse.class);
    }

    public java.util.List<org.tushar.prm.frontend.dto.timesheet.AllocationResponse> getMyAllocations() throws ApiException {
        return getList("/employees/me/allocations", org.tushar.prm.frontend.dto.timesheet.AllocationResponse.class);
    }

    public org.tushar.prm.frontend.dto.timesheet.TimesheetResponse submitTimesheet(
            org.tushar.prm.frontend.dto.timesheet.SubmitTimesheetRequest request) throws ApiException {
        return post("/employees/me/timesheets", request, org.tushar.prm.frontend.dto.timesheet.TimesheetResponse.class);
    }

    public java.util.List<org.tushar.prm.frontend.dto.timesheet.TimesheetResponse> getMyTimesheets() throws ApiException {
        return getList("/employees/me/timesheets", org.tushar.prm.frontend.dto.timesheet.TimesheetResponse.class);
    }
}
