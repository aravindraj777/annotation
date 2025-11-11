import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {
        OrderService orderService = new OrderService();
        for (Method method : orderService.getClass().getDeclaredMethods()){

            if (method.isAnnotationPresent(LogExecutionTime.class)){
                long start = System.currentTimeMillis();
                method.invoke(orderService);
                long end = System.currentTimeMillis();
                System.out.println(method.getName() + "executed in" + (end - start) + "ms");
            }
            else {
                method.invoke(orderService);
            }
        }
        }

}