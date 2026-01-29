package ostara2.api.kiosk.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "event")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EVENT_ID")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "PERSON_ID", nullable = false)
    private Person person;

    @ManyToOne
    @JoinColumn(name = "TOKEN_ID", nullable = false)
    private Token token;

    @ManyToOne(optional = false)
    @JoinColumn(name = "CLIENT_ID", nullable = false)
    private Client client;

    @ManyToOne(optional = false)
    @JoinColumn(name = "EVENT_TYPE", nullable = false)
    private EventType eventType;

    @Column(name = "TIMESTAMP", nullable = false)
    private Instant timestamp;
}
