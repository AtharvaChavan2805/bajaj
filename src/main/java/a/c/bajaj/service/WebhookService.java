package a.c.bajaj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class WebhookService {

    @Autowired
    private RestTemplate restTemplate;

    public void executeFlow() {

        System.out.println("🚀 Calling generateWebhook API...");

        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> body = new HashMap<>();
        body.put("name", "Atharva Chavan");
        body.put("regNo", "ADT23SOCB0254");
        body.put("email", "atharvachavan2805@gmail.com");

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, request, Map.class);

        System.out.println("✅ Response: " + response.getBody());

        if (response.getBody() == null) {
            System.out.println("❌ No response received!");
            return;
        }

        String webhookUrl = (String) response.getBody().get("webhook");
        String token = (String) response.getBody().get("accessToken");

        System.out.println("🔗 Webhook URL: " + webhookUrl);
        System.out.println("🔐 Token: " + token);

        sendFinalQuery(webhookUrl, token);
    }

    public void sendFinalQuery(String webhookUrl, String token) {

        System.out.println("📤 Sending SQL query...");

        String finalQuery =
                "SELECT e1.emp_id, e1.first_name, e1.last_name, d.department_name, " +
                        "COUNT(e2.emp_id) AS younger_employees_count " +
                        "FROM employee e1 " +
                        "JOIN department d ON e1.department = d.department_id " +
                        "LEFT JOIN employee e2 ON e1.department = e2.department AND e2.dob > e1.dob " +
                        "GROUP BY e1.emp_id, e1.first_name, e1.last_name, d.department_name " +
                        "ORDER BY e1.emp_id DESC;";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> body = new HashMap<>();
        body.put("finalQuery", finalQuery);

        HttpEntity<Map<String, String>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(webhookUrl, request, String.class);

        System.out.println("✅ Submission Response: " + response.getBody());
    }
}