import org.junit.jupiter.api.*;

public class JUnitCycleTest {
    @BeforeEach
    public void setUp() {
        System.out.println("준비");
    }
    @AfterEach
    public void tearDown() {
        System.out.println("설거지");
    }
    @Test
    public void test1(){
        System.out.println("test1");
    }
    @Test
    public void test2(){
        System.out.println("test2");
    }
    @Test
    public void test3(){
        System.out.println("test3");
    }
    @BeforeAll
    public static void prepareTotal() {
        System.out.println("모든 테스트 수행 전 준비작업");
    }
    @AfterAll
    public static void closeTotal() {
        System.out.println("모든 테스트 수행 후 마지막 설거지 작업");
    }
}
