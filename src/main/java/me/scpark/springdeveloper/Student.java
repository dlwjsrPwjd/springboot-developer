package me.scpark.springdeveloper;

// 예시: Student 클래스 구조
public class Student {
    private String firstName;
    private String lastName;

    // 생성자
    public Student(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getter가 없으면 JSON 변환 시 null이나 빈 값이 나올 수 있습니다.
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}