package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;

/**
 * Lazily creates and caches all API client instances.
 *
 * <p>A single factory is held by {@link org.tushar.prm.frontend.core.ApplicationContext}
 * and accessed from screens via {@code context.getApiFactory()}.
 *
 * <p>Each client is instantiated once and reused. New clients are added here
 * as new screens are implemented. See {@code SKILL.md} for the convention.
 */
public class ApiClientFactory {

    private final UserSession userSession;

    private AuthClient authClient;
    private UserClient userClient;
    private EmployeeClient employeeClient;
    private SkillClient skillClient;
    private ProjectClient projectClient;
    private MilestoneClient milestoneClient;
    private RoleClient roleClient;
    private SystemConfigClient systemConfigClient;
    private TimesheetClient timesheetClient;
    private ManagerClient managerClient;
    private AllocationClient allocationClient;
    private AiClient aiClient;

    public ApiClientFactory(UserSession userSession) {
        this.userSession = userSession;
    }

    /** Returns the {@link AuthClient} (login). */
    public AuthClient getAuthClient() {
        if (authClient == null) {
            authClient = new AuthClient(userSession);
        }
        return authClient;
    }

    /** Returns the {@link UserClient} (password change, user activation). */
    public UserClient getUserClient() {
        if (userClient == null) {
            userClient = new UserClient(userSession);
        }
        return userClient;
    }

    /** Returns the {@link EmployeeClient} (employee management). */
    public EmployeeClient getEmployeeClient() {
        if (employeeClient == null) {
            employeeClient = new EmployeeClient(userSession);
        }
        return employeeClient;
    }

    /** Returns the {@link SkillClient} (global skills catalogue). */
    public SkillClient getSkillClient() {
        if (skillClient == null) {
            skillClient = new SkillClient(userSession);
        }
        return skillClient;
    }

    /** Returns the {@link ProjectClient} (project management). */
    public ProjectClient getProjectClient() {
        if (projectClient == null) {
            projectClient = new ProjectClient(userSession);
        }
        return projectClient;
    }

    /** Returns the {@link MilestoneClient} (milestone management). */
    public MilestoneClient getMilestoneClient() {
        if (milestoneClient == null) {
            milestoneClient = new MilestoneClient(userSession);
        }
        return milestoneClient;
    }

    /** Returns the {@link RoleClient} (role management). */
    public RoleClient getRoleClient() {
        if (roleClient == null) {
            roleClient = new RoleClient(userSession);
        }
        return roleClient;
    }

    /** Returns the {@link SystemConfigClient} (system config management). */
    public SystemConfigClient getSystemConfigClient() {
        if (systemConfigClient == null) {
            systemConfigClient = new SystemConfigClient(userSession);
        }
        return systemConfigClient;
    }

    /** Returns the {@link TimesheetClient} (timesheet detail lookup). */
    public TimesheetClient getTimesheetClient() {
        if (timesheetClient == null) {
            timesheetClient = new TimesheetClient(userSession);
        }
        return timesheetClient;
    }

    /** Returns the {@link ManagerClient} (manager-scoped resources). */
    public ManagerClient getManagerClient() {
        if (managerClient == null) {
            managerClient = new ManagerClient(userSession);
        }
        return managerClient;
    }

    /** Returns the {@link AllocationClient} (create/end allocations). */
    public AllocationClient getAllocationClient() {
        if (allocationClient == null) {
            allocationClient = new AllocationClient(userSession);
        }
        return allocationClient;
    }

    /** Returns the {@link AiClient} (AI features). */
    public AiClient getAiClient() {
        if (aiClient == null) {
            aiClient = new AiClient(userSession);
        }
        return aiClient;
    }
}

