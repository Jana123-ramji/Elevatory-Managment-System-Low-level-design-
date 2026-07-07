import java.util.*;
public class elevatorSystem {
    elevator ele;
    Queue<request> quro;
    public elevatorSystem() {
        ele = new elevator();
        quro = new LinkedList<>();
    }
    public void addreq(request requ) {
        quro.offer(requ);
        System.out.println("Request Added -> Floor "
                + requ.floor + " Direction "
                + requ.direction);
    }
    public void process() {
        while (!quro.isEmpty()) {
            request requ = quro.poll();
            ele.move(requ.floor);
        }
    }
}