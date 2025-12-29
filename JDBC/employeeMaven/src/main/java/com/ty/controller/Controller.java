package com.ty.controller;

import java.util.Scanner;

import com.ty.entity.Employee;
import com.ty.dao.*;

public class Controller {

	public static void main(String[] args) {
		Employee e = new Employee();
		EmpDao dd = new EmpDao();
		Scanner sc = new Scanner(System.in);
		System.out.println("-----enter the The operation------");
		System.out.println("enter 1 for insertion");
		System.out.println("enter 2 for updation");
		System.out.println("enter 3 for deletion");
		System.out.println("enter 4 for selection");
		System.out.println("enter the choose");
		int choose = sc.nextInt();
		
		
		switch(choose) {
		case 1:
			System.out.println("enter the eid");
			e.setEid(sc.nextInt());
		
			System.out.println("enter the ename");
			e.setEname(sc.next());
			System.out.println("enter the Salary");
			e.setSalary(sc.nextInt());
			boolean res = dd.insertData(e);
			if(res) {
				System.out.println("insertion Successfull");
			}
			else {
				System.out.println("insertion failed");
			}
			break;
		
		case 2:
			 
		}
	}

}
