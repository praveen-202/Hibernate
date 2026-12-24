# Hibernate: Composite Primary Key using JPA


#Quick Notes:-------------------
## Hibernate/JPA – Three Important Annotations

### 1. `@Embeddable`
Used to mark a Java class whose fields can be embedded into another entity class. It does not create a separate table; its fields become columns in the entity's table.

### 2. `@EmbeddedId`
Used to define a composite primary key in an entity. It embeds an `@Embeddable` class containing multiple fields that together uniquely identify a database record.

### 3. `@Embedded`
Used to embed the fields of an `@Embeddable` class into an entity. The embedded object's fields become columns in the same database table.

### Quick Revision

| Annotation     | Purpose                              |
|----------------|--------------------------------------|
| `@Embeddable`| Defines a reusable embeddable class. |
| `@EmbeddedId`| Defines a composite primary key.     |
| `@Embedded`  | Embeds an object inside an entity.   |


#Well Explained notes:---------------------

## 1. Introduction

In Hibernate, sometimes a single column is not sufficient to uniquely identify a record in a database table.

In such situations, we use a **Composite Primary Key**.

A composite primary key is a primary key consisting of two or more columns that together uniquely identify a record in a database table.

### Example: Student Table

Suppose we have a student table with the following information:

| ROLLNO | SECTION | SNAME | MARKS |
|--------|---------|-------|-------|
| 101    | A       | Mohan | 498   |
| 101    | B       | Sohan | 398   |
| 101    | C       | Rohan | 450   |
| 101    | D       | Naman | 477   |

Here:
- `ROLLNO` alone cannot uniquely identify a student because multiple students can have the same roll number in different sections.
- `SECTION` alone cannot uniquely identify a student.
- But the combination of `ROLLNO` and `SECTION` uniquely identifies a student.

Therefore, we use both columns as a composite primary key.

```sql
PRIMARY KEY (ROLLNO, SECTION)
```

---

## 2. JPA Annotations Used

In this implementation, we use three important JPA annotations:

1. `@Embeddable`
2. `@EmbeddedId`
3. `@Embedded`

### 2.1 @Embeddable

**Definition:**

`@Embeddable` is a JPA annotation used to mark a Java class whose properties can be embedded into another entity class.

It is commonly used to create a reusable class containing multiple properties that can be mapped to columns in another entity's database table.

**In our example:**

We created a Java class named `StudentCompsiteKey` containing:

- rollNumber
- section

Both properties together represent the composite primary key.

```java
@Embeddable
public class StudentCompsiteKey implements Serializable {

    @Column(name = "ROLLNO")
    private Integer rollNumber;

    @Column(name = "SECTION")
    private String section;

}
```

**Important points:**

- `@Embeddable` does not represent an independent database entity.
- Its properties are mapped to columns in the table of the entity where it is embedded.
- It is used with `@Embedded` or `@EmbeddedId`.
- A composite key class should implement `Serializable`.
- It must provide a public or protected no-argument constructor.
- It must implement `equals()` and `hashCode()`.

### 2.2 @EmbeddedId

**Definition:**

`@EmbeddedId` is a JPA annotation used to declare an embeddable Java object as the composite primary key of an entity.

**In our example:**

We used it inside `StudentEntity`.

```java
@EmbeddedId
private StudentCompsiteKey compsiteKey;
```

Here:
- `StudentCompsiteKey` contains two properties.
- `@EmbeddedId` tells Hibernate that these properties together represent the primary key.
- Hibernate maps both properties to the `TBL_STUDENTS` table.

**Important points:**

- It is specifically used for composite primary key mapping.
- The embedded object represents the complete primary key.
- We do not need separate `@Id` annotations on the individual properties inside the embeddable class.

### 2.3 @Embedded

**Definition:**

`@Embedded` is a JPA annotation used to embed an object of an `@Embeddable` class into an entity.

The properties of that object are mapped directly to columns in the entity's database table.

Unlike `@EmbeddedId`, it does not represent a primary key.

**In our example:**

We created an `Address` class containing:

- pinCode
- city
- state

```java
@Embeddable
public class Address {

    private Integer pinCode;
    private String city;
    private String state;

}
```

Then we embedded it inside `StudentEntity`.

```java
@Embedded
public Address address;
```

**Important points:**

- `@Embedded` is used for reusable object mapping.
- It does not create a separate database table.
- The properties of the embedded object become columns in the entity's table.
- It helps avoid writing multiple related properties directly inside the entity class.

---

## 3. Difference Between the Three Annotations

| Annotation | Purpose |
|---|---|
| `@Embeddable` | Marks a Java class as embeddable. |
| `@Embedded` | Embeds an object as regular columns in an entity. |
| `@EmbeddedId` | Embeds an object as a composite primary key. |

**Remember:**

- `@Embeddable` defines the reusable Java class.
- `@Embedded` uses that class as a normal embedded object.
- `@EmbeddedId` uses that class as a composite primary key.

---

## 4. Project Implementation

### Project Directory Structure

```text
src/main/java/com/pk
│
├── client
│   └── Tester.java
│
├── dao
│   ├── StudentDAO.java
│   │
│   └── impl
│       └── StudentDAOImpl.java
│
└── entity
    ├── Address.java
    ├── StudentCompsiteKey.java
    └── StudentEntity.java

src/main/resources
└── META-INF
    └── persistence.xml
```

### 4.1 StudentCompsiteKey.java

This class represents the composite primary key.

```java
package com.pk.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class StudentCompsiteKey implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "ROLLNO")
    private Integer rollNumber;

    @Column(name = "SECTION")
    private String section;

    public StudentCompsiteKey() {
    }

    public Integer getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(Integer rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof StudentCompsiteKey)) return false;

        StudentCompsiteKey other = (StudentCompsiteKey) obj;

        return Objects.equals(rollNumber, other.rollNumber)
                && Objects.equals(section, other.section);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rollNumber, section);
    }
}
```

**Explanation:**

- `@Embeddable` marks this class as an embeddable class.
- `Serializable` supports serialization of the composite key.
- `@Column` specifies the corresponding database column names.
- `equals()` and `hashCode()` provide value-based equality for composite key objects.

### 4.2 Address.java

This class represents the student's address.

```java
package com.pk.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {

    private Integer pinCode;
    private String city;
    private String state;

    public Address() {
    }

    public Address(Integer pinCode, String city, String state) {
        this.pinCode = pinCode;
        this.city = city;
        this.state = state;
    }

    // Getters and Setters
}
```

**Explanation:**

- `@Embeddable` makes Address reusable inside an entity.
- Its properties are mapped directly to the entity's table.
- It does not create a separate Address table.

### 4.3 StudentEntity.java

This is the main entity class.

```java
package com.pk.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "TBL_STUDENTS")
public class StudentEntity {

    @EmbeddedId
    private StudentCompsiteKey compsiteKey;

    @Column(name = "SNAME")
    private String studentName;

    private Double marks;

    @Embedded
    private Address address;

    // Getters and Setters
}
```

**Explanation:**

- `@Entity` makes the class a JPA entity.
- `@Table` specifies the database table name.
- `@EmbeddedId` maps the composite primary key.
- `@Embedded` maps the Address object's properties into the same table.
- `@Column` specifies the database column name.

### 4.4 StudentDAO.java

DAO stands for Data Access Object.

It defines the database operations that our application supports.

```java
package com.pk.dao;

import com.pk.entity.StudentCompsiteKey;
import com.pk.entity.StudentEntity;

public interface StudentDAO {

    void saveStudent(StudentEntity studentEntity);

    StudentEntity fetchStudent(StudentCompsiteKey compsiteKey);
}
```

### 4.5 StudentDAOImpl.java

This class provides the implementation of the DAO methods using JPA's EntityManager.

**Save Student:**

```java
@Override
public void saveStudent(StudentEntity studentEntity) {

    EntityManager entityManager = factory.createEntityManager();

    EntityTransaction transaction =
            entityManager.getTransaction();

    transaction.begin();

    try {

        entityManager.persist(studentEntity);

        transaction.commit();

        System.out.println(
            "StudentEntity is persisted into Database..");

    } catch (Exception e) {

        if (transaction.isActive()) {
            transaction.rollback();
        }

        System.out.println(
            "Issue in persisting StudentEntity :" + e);

    } finally {

        entityManager.close();
    }
}
```

**Explanation:**

- `createEntityManager()` creates an EntityManager.
- `getTransaction()` obtains the transaction.
- `begin()` starts the transaction.
- `persist()` inserts the student entity.
- `commit()` commits the database operation.
- `rollback()` cancels the transaction if an error occurs.
- `close()` closes the EntityManager.

**Fetch Student:**

```java
@Override
public StudentEntity fetchStudent(
        StudentCompsiteKey compsiteKey) {

    EntityManager entityManager =
            factory.createEntityManager();

    StudentEntity entity = entityManager.find(
            StudentEntity.class,
            compsiteKey
    );

    entityManager.close();

    return entity;
}
```

**Important explanation:**

In a normal primary key implementation, we pass a single ID:

```java
entityManager.find(ProductEntity.class, productId);
```

But here we pass an object containing both primary key values:

```java
entityManager.find(StudentEntity.class, compsiteKey);
```

This is because Hibernate needs the complete composite primary key to identify the student.

### 4.6 Tester.java

This class is used to test our implementation.

**Insert Student:**

```java
StudentCompsiteKey compsiteKey =
        new StudentCompsiteKey();

compsiteKey.setRollNumber(101);
compsiteKey.setSection("A");

Address address = new Address();

address.setCity("Ramgarh");
address.setPinCode(829110);
address.setState("Jharkhand");

StudentEntity entity = new StudentEntity();

entity.setCompsiteKey(compsiteKey);
entity.setStudentName("Mohan");
entity.setAddress(address);
entity.setMarks(498.0);

dao.saveStudent(entity);
```

**Explanation:**

1. Create a composite key object.
2. Set the roll number and section.
3. Create an Address object and set its properties.
4. Create a StudentEntity object.
5. Set the composite key, name, marks and address.
6. Call `saveStudent()` to insert the record.

**Fetch Student:**

```java
StudentCompsiteKey compsiteKey =
        new StudentCompsiteKey();

compsiteKey.setRollNumber(101);
compsiteKey.setSection("A");

StudentEntity student = dao.fetchStudent(compsiteKey);

if (student != null) {

    System.out.println(
        "Student Name: " + student.getStudentName());

    System.out.println(
        "Student Marks: " + student.getMarks());

    System.out.println(
        "Student Section: "
        + student.getCompsiteKey().getSection());

    System.out.println(
        "Student Address: " + student.getAddress());

} else {

    System.out.println("Student not found!");
}
```

**Explanation:**

1. Create a composite key object.
2. Set the roll number and section.
3. Pass the composite key object to `fetchStudent()`.
4. Hibernate retrieves the matching record.
5. Access the student details using getters.

---

## 5. Database Table Structure

Hibernate creates a table named `TBL_STUDENTS`.

The resulting structure is similar to:

```sql
CREATE TABLE TBL_STUDENTS (

    ROLLNO INT NOT NULL,
    SECTION VARCHAR(255) NOT NULL,

    SNAME VARCHAR(255),
    MARKS DOUBLE,

    PINCODE INT,
    CITY VARCHAR(255),
    STATE VARCHAR(255),

    PRIMARY KEY (ROLLNO, SECTION)
);
```

**Important observations:**

1. `ROLLNO` and `SECTION` together form the composite primary key.
2. `SNAME` and `MARKS` belong to StudentEntity.
3. `PINCODE`, `CITY` and `STATE` come from the embedded Address class.
4. Address does not create a separate database table.
5. All properties are stored in the same `TBL_STUDENTS` table.

---

## 6. Persistence.xml Configuration

The persistence.xml file contains the JPA persistence-unit configuration.

```xml
<persistence-unit name="my-persistence-unit"
                  transaction-type="RESOURCE_LOCAL">

    <provider>
        org.hibernate.jpa.HibernatePersistenceProvider
    </provider>

    <class>com.pk.entity.StudentEntity</class>

    <properties>

        <property name="jakarta.persistence.jdbc.driver"
                  value="com.mysql.cj.jdbc.Driver"/>

        <property name="jakarta.persistence.jdbc.url"
                  value="jdbc:mysql://localhost:3306/hibernate_projects?createDatabaseIfNotExist=true"/>

        <property name="jakarta.persistence.jdbc.user"
                  value="projectsdb"/>

        <property name="jakarta.persistence.jdbc.password"
                  value="projectsdb@123"/>

        <property name="hibernate.dialect"
                  value="org.hibernate.dialect.MySQLDialect"/>

        <property name="hibernate.hbm2ddl.auto"
                  value="update"/>

        <property name="hibernate.show_sql"
                  value="true"/>

        <property name="hibernate.format_sql"
                  value="true"/>

    </properties>

</persistence-unit>
```

**Important:** We register only `StudentEntity` because `StudentCompsiteKey` and `Address` are embeddable classes, not independent entities.

---

## 7. Understanding the Complete Mapping

The complete relationship between our Java classes is:

```text
StudentEntity
    |
    |-- @EmbeddedId
    |       |
    |       └── StudentCompsiteKey
    |               |
    |               |-- rollNumber
    |               └-- section
    |
    |-- studentName
    |
    |-- marks
    |
    |-- @Embedded
            |
            └── Address
                    |
                    |-- pinCode
                    |-- city
                    └-- state
```

**Remember:**

- StudentEntity is the actual entity.
- StudentCompsiteKey represents its composite primary key.
- Address is a reusable embedded object.
- Both embeddable classes contribute columns to the same database table.

---

## 8. Important Interview Questions

**Q1. What is a composite primary key?**

A composite primary key is a primary key consisting of multiple columns that together uniquely identify a record.

**Q2. What is the purpose of @Embeddable?**

It marks a Java class as embeddable so its properties can be mapped into another entity.

**Q3. What is the purpose of @EmbeddedId?**

It is used to declare an embeddable object as the composite primary key of an entity.

**Q4. What is the difference between @Embedded and @EmbeddedId?**

`@Embedded` maps an object as regular columns, whereas `@EmbeddedId` maps an object as the entity's composite primary key.

**Q5. Does @Embeddable create a separate database table?**

No. Its properties are mapped to the table of the entity in which it is embedded.

**Q6. Why do we implement Serializable in a composite key class?**

It supports serialization of the composite key and is part of the standard JPA composite-key class requirements.

**Q7. Why are equals() and hashCode() required?**

They ensure that composite key objects are compared using their actual key values rather than object references.

**Q8. Can we use the same roll number in different sections?**

Yes. Because the combination of roll number and section is the primary key.

**Q9. Can two students have the same roll number and section?**

No. That combination would violate the composite primary key constraint.

**Q10. Do we need to register an @Embeddable class in persistence.xml?**

No. Register the entity class. JPA discovers its embedded classes through the entity mapping.

---

## 9. Quick Revision Notes

| Concept | Remember |
|---|---|
| Composite Primary Key | Two or more columns together identify a record. |
| @Embeddable | Defines a reusable embeddable Java class. |
| @Embedded | Embeds an object as regular entity columns. |
| @EmbeddedId | Declares an embedded object as a composite primary key. |
| Serializable | Supports serialization of composite key objects. |
| equals() | Compares composite key values. |
| hashCode() | Provides consistent hashing based on key values. |
| EntityManager.find() | Retrieves an entity using its complete primary key. |
| EntityManager.persist() | Inserts a new entity. |

---

## 10. Practical Points to Remember

1. A composite key class should have a public or protected no-argument constructor.
2. Implement equals() and hashCode() in the composite key class.
3. The composite key fields should not be modified after the entity becomes persistent.
4. Use @EmbeddedId for composite primary key mapping.
5. Use @Embedded for reusable non-key objects.
6. Embeddable properties are stored in the owning entity's table unless explicitly mapped otherwise.
7. Use the complete composite key object when retrieving an entity with EntityManager.find().

---

## Conclusion

In this practical implementation, we learned how to map a Java class with a composite primary key using Hibernate and JPA.

We used:

- `StudentCompsiteKey` with `@Embeddable` to define the composite key.
- `StudentEntity` with `@EmbeddedId` to map the composite primary key.
- `Address` with `@Embeddable` and `@Embedded` to map reusable address properties.

We successfully understood how multiple Java classes can be mapped into a single database table using JPA annotations.

**Next Topic:** Composite Primary Key using `@IdClass`.
