package h3;

public class H3_main {

	 public static boolean compareArraysVal(int[] a, int[] b) {

		 if (a.length != b.length) {
		 return false;
		 }

		 
		 for (int i = 0; i < a.length; i++) {
		 int wert = a[i];

		 int countA = 0;
		 int countB = 0;

		 //  wie oft der Wert in a vorkommt
		 for (int j = 0; j < a.length; j++) {
		 if (a[j] == wert) {
		 countA++;
		 }
		 }

		 //  wie oft der Wert in b vorkommt
		 for (int j = 0; j < b.length; j++) {
		 if (b[j] == wert) {
		 countB++;
		 }
		 }

		 // Wenn die Anzahl nicht gleich ist führt zu falsch
		 if (countA != countB) {
		 return false;
		 }
		 }

		 return true;
		 }


		 public static void main(String[] args) {

		  }
		} 

