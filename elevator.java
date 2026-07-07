public class elevator{
	int curr;
	String sts;
		public elevator(){
			curr = 0;
			sts = "IDLE";
		}
		public void move(int floor){
			if(floor > curr){
				sts = "UP";
			}
			else if(floor < curr){
				sts = "DOWN";
			}
			else{
				System.out.println("Elevator at floor "+floor);
				return;
			}
			System.out.println("Elevator is moving "+sts);
			while(curr != floor){
				if(sts.equals("UP")){
					curr++;
				}
				else{
					curr--;
				}
				System.out.println("Elevator is at " + curr);
			}
			sts = "IDLE";
			System.out.println("Current floor : "+curr);
		}
}
