package ostara2.api.kiosk.model;

import jakarta.persistence.*;

@Entity
public class EventType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EVENT_TYPE_ID")
    private Long id;

    @Column(name = "NAME")
    private String name;

    public EventType() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
