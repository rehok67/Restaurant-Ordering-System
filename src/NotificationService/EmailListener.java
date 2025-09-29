package NotificationService;

public class EmailListener implements Listener {
    private final String email;
    
    public EmailListener(String email) {
        this.email = email;
    }
    
    @Override
    public void update(EventTypes eventTypes){
        // Handle email notification updates
    }
    
}
