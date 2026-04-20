package a.c.bajaj.runner;

import a.c.bajaj.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    @Autowired
    private WebhookService service;

    @Override
    public void run(String... args) {
        System.out.println(" App started - calling API...");
        service.executeFlow();
    }
}