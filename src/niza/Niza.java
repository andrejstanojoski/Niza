package niza;
import java.util.Scanner;
public class Niza {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Najgolem clen vo nizata");
		System.out.println("Vcitaj broj na clenovi vo nizata");
		int n=input.nextInt();
		int niza[]=new int[n];
		System.out.println("Vcitaj clenovi vo nizata");
		for(int i=0;i<niza.length;i++) {
			System.out.print(i+"-->");
			niza[i]=input.nextInt(); //vcitaj niza[i] i-ti clen vo nizata
		}
		int tmax=niza[0];
		System.out.print("niza: ");
		for(int i=0;i<niza.length;i++) {
			System.out.print(niza[i]+ " ");
		}
			// Postapka za trazenje maksimum vo tmax
			for (int i=1; i<niza.length; i++) {
				if (tmax < niza[i])
				tmax = niza[i];
				}
				System.out.println("\nNajgolem clen vo nizata e: " + tmax);
				}
				}

	


