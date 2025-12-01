package net.naour.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {

    @McpTool(name = "getEmployee" , description = "Get information about a given employee")
    public Employee getEmployee(@McpArg(description = "The employee name") String name) {
        return new Employee(name , 12300 , 4);
    }

    @McpTool(name = "getALLEmployee" , description = "Get All Employees ")
    public List<Employee> getAllEmployee() {
        return List.of(
                new Employee("Hassan" , 12300 , 4),
                new Employee("Mohamed" , 34000 , 1),
                new Employee("Imane" , 23000 , 10)
        );
    }
}

record Employee(String name , double saray , int seniority) {

}

