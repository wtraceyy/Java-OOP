package soil;

public class Loops {

	public static void main(String[] args) {
		
// Do loops
int i = 0;
do{
	System.out.println(i);
	i++;
}
while(i<5);
	
	

// For loops
for (int a=0;a<5; a++) {
	System.out.println(a);
}
	
	
// Break and continue
for (int a=0; a<10; a++) {
	if(a==4) {
		break;	
	}
	System.out.println(i);
}	


for (int b=0; b<10; b++) {
	if(b==4) {
		continue;	
	}
	System.out.println(i);
}	


}
}
