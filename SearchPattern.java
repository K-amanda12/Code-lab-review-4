package lab4;

import java.io.File;
import java.io.FileNotFoundException; 
import java.util.Scanner;

public class SearchPattern {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String search = scan.next();
		String pattern = scan.next();
		String file = scan.next();
		
		File searchFile = new File(file);
		
		try (Scanner patternReader = new Scanner(searchFile)){
			while (patternReader.hasNextLine()) {
				String row = patternReader.nextLine();
				if(row.contains(pattern)) {
					System.out.println(row);	
				}
			}
		} catch (FileNotFoundException  e) {
			e.printStackTrace();
		}
	}
} 
