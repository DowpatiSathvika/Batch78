package com.ExceptionHandling;

import java.util.Scanner;

class InvalidPatientIdException extends Exception{
	InvalidPatientIdException(String message){
		super(message);
	}
}

class InvalidReasonException extends Exception {
	InvalidReasonException(String message){
	super(message);
}
}
	
class InvalidAmountException extends Exception{
	InvalidAmountException(String message){
		super(message);
	}
}

public class PatientPortal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter the patient id:");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter the reason:");
			String reason = sc.nextLine();
			System.out.println("Enter the Amount:");
			double amount = sc.nextInt();
			
			if(id==0 || id<=0) {
				throw new InvalidPatientIdException("Patient id is not valid");
			}
			if(reason == null) {
				throw new InvalidReasonException("Reason is not valid");
			}
			if(amount<=0) {
				throw new InvalidAmountException("Entered Amount is not valid");
			}
		
		}catch(InvalidPatientIdException e) {
			System.out.println(e.getMessage());
		}catch(InvalidReasonException e) {
			System.out.println(e.getMessage());
		}catch(InvalidAmountException e) {
			System.out.println(e.getMessage());
		}
	}
}
