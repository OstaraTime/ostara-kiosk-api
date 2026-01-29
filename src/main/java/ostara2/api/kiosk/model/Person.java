package ostara2.api.kiosk.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "person")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PERSON_ID")
    private Integer id;

    @Column(name = "NAME")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DEPT_ID")
    private Department dept;

    public Person() {}

    public Integer getId() { return id; }
    public String getName() { return name; }
    public Department getDept() { return dept; }

    @OneToMany(mappedBy = "person")
    private List<Token> tokens;


}




/*
package ostara2.api.kiosk.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Person {

    @Id
    private String token;
    private String name;

    public Person() {}

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
*/






/*
package ostara2.api.kiosk.model;

import jakarta.persistence.*;

@Entity
@Table(name = "person")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PERSON_ID")
    private Integer personId;

    @Column(name = "NAME")
    private String name;

    @ManyToOne
    @JoinColumn(name = "DEPT_ID", nullable = false)
    private Dept dept;

    // Getters and Setters
    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Dept getDept() { return dept; }
    public void setDept(Dept dept) { this.dept = dept; }
}
*/
