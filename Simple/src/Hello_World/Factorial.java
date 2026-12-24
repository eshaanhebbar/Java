package Hello_World;

public class Factorial {
public long calcFactorial (long i) {
	long s = 1;
	while(i>1) {
		s*=i;
		i--; }
	return s;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Factorial f = new Factorial();
		System.out.println(f.calcFactorial(25));
	}

}
