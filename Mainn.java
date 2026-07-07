import java.util.*;
public class Mainn{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Total number of Floors : ");
		int flo = sc.nextInt();
		building build = new building(flo);
		build.show();
		elevatorSystem sys = new elevatorSystem();
		System.out.println("Enter the number of request : ");
		int quest = sc.nextInt();
		for(int i=1; i<=quest; i++){
			System.out.println("Request number : "+i);
			System.out.println("Enter the floor you need to visit : ");
			int ploor = sc.nextInt();
			System.out.println("Enter the direction (UP/DOWN): ");
			String direction = sc.next();
			sys.addreq(new request(ploor,direction));
		}
		System.out.println("---Processing the request----");
		sys.process();
		sc.close();
	}
}