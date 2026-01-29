package ostara2.api.kiosk.model;

import jakarta.persistence.*;

@Entity
@Table(name = "dept")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DEPT_ID")
    private Integer id;

    @Column(name = "NAME")
    private String name;

    public Department() {}

    public Integer getId() { return id; }
    public String getName() { return name; }
}
