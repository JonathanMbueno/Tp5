package Techstore;

public class Main {
	public static void main(String[] args) {
		SystmeExploitation s1 = SystmeExploitation.Windows;
		SystmeExploitation s2 = SystmeExploitation.Ubuntu;
		System.out.println(s1);
		System.out.println(s2);
		
	for (SystmeExploitation s : SystmeExploitation.values()) {
		System.out.println(s);
		}

}
}