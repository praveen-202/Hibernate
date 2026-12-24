# @IdClass Annotation in Hibernate

## 1. What is @IdClass?

`@IdClass` is a JPA annotation used to implement a **Composite Primary Key** using multiple fields directly inside an entity class.

It specifies a separate Java class that represents the combined primary key.

Unlike `@EmbeddedId`, primary-key fields are declared individually in the entity using multiple `@Id` annotations.

## 2. Implementation

**Example:** `StudentDetailsEntity`

We will use `rollNumber` and `section` together as a composite primary key.

### Step 1: Create StudentDetailsKey.java

This class represents the composite primary key.

```java
public class StudentDetailsKey implements Serializable {

    private Integer rollNumber;
    private String section;

    public StudentDetailsKey() {
    }

    // Getters and Setters

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof StudentDetailsKey)) return false;

        StudentDetailsKey other = (StudentDetailsKey) obj;

        return Objects.equals(rollNumber, other.rollNumber)
                && Objects.equals(section, other.section);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rollNumber, section);
    }
}
```

### Step 2: Create StudentDetailsEntity.java

Use `@IdClass` to specify the composite primary key class.

```java
@Entity
@Table(name = "TBL_STUDENT_DETAILS")
@IdClass(StudentDetailsKey.class)
public class StudentDetailsEntity {

    @Id
    @Column(name = "ROLLNO")
    private Integer rollNumber;

    @Id
    @Column(name = "SECTION")
    private String section;

    private String course;
    private Double fees;

    // Getters and Setters
}
```

**Important:** Multiple `@Id` annotations are used directly on the entity fields because we are implementing `@IdClass`.

### Step 3: Register Entity in persistence.xml

```xml
<class>com.pk.entity.StudentDetailsEntity</class>
```

Hibernate will create the table automatically when using:

```xml
<property name="hibernate.hbm2ddl.auto" value="update"/>
```

## 3. How Does the Mapping Work?

| Entity Field | Annotation | Purpose |
|---|---|---|
| rollNumber | @Id | Primary key |
| section | @Id | Primary key |
| course | None | Normal column |
| fees | None | Normal column |

Both `rollNumber` and `section` together uniquely identify a student record.

**Expected SQL Primary Key:**

```sql
PRIMARY KEY (ROLLNO, SECTION)
```

## 4. Saving Data Using @IdClass

For inserting a record, we only need to create the entity object.

```java
StudentDetailsEntity entity = new StudentDetailsEntity();

entity.setRollNumber(1001);
entity.setSection("A");
entity.setCourse("Java Backend");
entity.setFees(10000.0);

dao.saveStudentDetails(entity);
```

**Note:** We do not need to create a `StudentDetailsKey` object while inserting. Hibernate identifies the composite key from the entity's `@Id` fields.

## 5. Retrieving Data Using Composite Primary Key

For retrieving a record using its composite key:

```java
StudentDetailsKey key = new StudentDetailsKey();

key.setRollNumber(1001);
key.setSection("A");

StudentDetailsEntity student =
    session.get(StudentDetailsEntity.class, key);
```

Here, both primary-key values are required to identify the record.

## 6. Rules of @IdClass

1. The entity must use `@IdClass(KeyClassName.class)`.
2. The entity must declare multiple primary-key fields using `@Id`.
3. The key class must contain exactly the same primary-key property names as the entity.
4. Corresponding Java data types must match.
5. The key class must implement `Serializable`.
6. The key class must override `equals()` and `hashCode()`.
7. The key class must have a public no-argument constructor.

## 7. Difference Between @EmbeddedId and @IdClass

| @EmbeddedId | @IdClass |
|---|---|
| Uses `@Embeddable` class. | Uses a separate key class. |
| Uses one composite-key object field. | Uses multiple `@Id` fields in the entity. |
| Access key through embedded object. | Access key through individual entity fields. |
| Composite key is encapsulated in the entity. | Composite key fields are directly declared in the entity. |

## Quick Revision

- `@IdClass` implements a composite primary key.
- Multiple `@Id` annotations define the primary-key fields.
- The separate key class represents those fields together.
- Only primary-key fields belong in the key class.
- The key class requires `Serializable`, `equals()` and `hashCode()`.
- Use the key class when retrieving an entity by its composite primary key.

**Remember:** Both `@EmbeddedId` and `@IdClass` achieve the same goal: implementing a composite primary key in JPA/Hibernate.