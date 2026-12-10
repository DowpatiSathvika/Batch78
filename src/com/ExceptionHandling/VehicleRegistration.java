package com.ExceptionHandling;

import java.util.Scanner;

class InvalidLicenseNumberException extends Exception{
	InvalidLicenseNumberException(String msg){
	super(msg);
}
}

class InvalidAgeForRegistratonException extends Exception{
	InvalidAgeForRegistratonException(String msg){
		super(msg);
	}
}

class DrivingTestNotQualifiedException extends Exception{
	DrivingTestNotQualifiedException(String msg){
		super(msg);
	}
}

class InsufficientAmountException extends Exception{
	InsufficientAmountException(String msg){
		super(msg);
	}
}

public class VehicleRegistration {
	

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		try {
			System.out.println("Enter the license number:");
			String LicenseNumber = sc.next();
			if(LicenseNumber.length()<8 ) {
				throw new InvalidLicenseNumberException("Your License Number is not valid");
			}
			
		}catch(InvalidLicenseNumberException e) {
			System.out.println(e.getMessage());
		}
		try {
			System.out.println("Enter the age:");
			int age = sc.nextInt();
			if(age<18) {
				throw new InvalidAgeForRegistratonException("Your age is not sufficient");
			}
		}catch(InvalidAgeForRegistratonException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println("Are you qualified or not?");
			boolean Qualification = sc.nextBoolean();
			if(Qualification==false) {
				throw new DrivingTestNotQualifiedException("You are not qualified");
			}
		}catch(DrivingTestNotQualifiedException e) {
			System.out.println(e.getMessage());
			
		}
		try {
			System.out.println("Enter the Amount:");
			double amount =sc.nextDouble();
			if(amount<1500) {
				throw new InsufficientAmountException("Your amount is not sufficient");
				
			}}catch(InsufficientAmountException e) {
				System.out.println(e.getMessage());
			}
		
		
	

}}
