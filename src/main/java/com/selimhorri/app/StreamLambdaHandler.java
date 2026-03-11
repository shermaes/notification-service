package com.selimhorri.app;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import java.util.Map;
import java.util.List;
import com.selimhorri.app.messaging.NotificationEventListener;
import com.fasterxml.jackson.databind.ObjectMapper;

public class StreamLambdaHandler implements RequestHandler<Map<String, Object>, Void> {
    private static ApplicationContext appCtx;

    private static ApplicationContext getAppContext() {
        if (appCtx == null) {
            appCtx = SpringApplication.run(NotificationServiceApplication.class, new String[0]);
        }
        return appCtx;
    }

    @Override
    public Void handleRequest(Map<String, Object> event, Context context) {
        ApplicationContext ctx = getAppContext();
        NotificationEventListener listener = ctx.getBean(NotificationEventListener.class);
        ObjectMapper objectMapper = ctx.getBean(ObjectMapper.class);
        
        List<Map<String, Object>> records = (List<Map<String, Object>>) event.get("Records");
        if (records != null) {
            for (Map<String, Object> record : records) {
                String body = (String) record.get("body");
                String eventSourceArn = (String) record.get("eventSourceARN");
                
                try {
                    String payload = body;
                    Map<String, Object> envelope = objectMapper.readValue(body, Map.class);
                    if ("Notification".equals(envelope.get("Type")) && envelope.containsKey("Message")) {
                        payload = (String) envelope.get("Message");
                    }
                    
                    System.out.println("Processing Notification Event from " + eventSourceArn + ": " + payload);
                    
                    if (eventSourceArn != null) {
                        if (eventSourceArn.contains("payment")) {
                            listener.onPaymentEvent(payload);
                        } else if (eventSourceArn.contains("shipping")) {
                            listener.onShippingEvent(payload);
                        } else {
                            listener.onPaymentEvent(payload);
                        }
                    } else {
                        listener.onPaymentEvent(payload);
                    }
                } catch (Exception e) {
                    System.err.println("Error processing record: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
}
