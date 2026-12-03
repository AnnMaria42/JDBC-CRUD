package com.jdbc.main;

import java.util.List;
import java.util.Scanner;

import com.jdbc.crud.entity.Teacher;
import com.jdbc.dao.TeachersDAO;
import com.jdc.crud.util.DBConnection;

public class Main {
	
	static TeachersDAO dao = new TeachersDAO ();

	public static void main(String[] args) {
		
		DBConnection.testConnection();
		//dao.createTeachersTable();
		//dao.createProductTable();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PRODUCT CRUD =====");
            System.out.println("1. Create");
            System.out.println("2. Read By ID");
            System.out.println("3. Read All");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Search");
            System.out.println("7. Count");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice =sc.nextInt();
            sc.nextLine();

            switch (choice) {
            case 1:
                create(sc);
                break;
            case 2:
                read(sc);
                break;
            case 3:
                readAll();
                break;
            case 4:
                update(sc);
                break;
//            case 5:
//                delete(sc);
//                break;
//            case 6:
//                search(sc);
//                break;
//
//            case 7:
//                System.out.println("Total Products: " + dao.getProductCount());
//                break;

            case 8:
                System.out.println("Thank You...");
                sc.close();
                return;

            default:
                System.out.println("Invalid Choice");
            }
        }
    }

    // CREATE
    static void create(Scanner sc) {

    	System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());
    	
        System.out.print("Name: ");
        String name = sc.nextLine();
        
        System.out.print("Phone number: ");
        long phone = Long.parseLong(sc.nextLine());

        System.out.print("Salary: ");
        double salary = Double.parseDouble(sc.nextLine());

        Teacher t = new Teacher(id, name, phone, salary);

        dao.createTeacher(t);
    }
    
    //READ
    static void read(Scanner sc) {
    	
    	System.out.println("Enter ID : ");
    	int id = Integer.parseInt(sc.nextLine());
    	
    	Teacher t = dao.readTeacher(id);
    	
    	if(t != null) {
    		System.out.println(t.toString());
    	}else {
    		System.out.println("Teacher not found");
    	}
    }
    
    //READ ALL
    static void readAll() {
    	List<Teacher> list = dao.readAll();
    	
    	for(Teacher t : list) {
    		System.out.println(t);
    	}
    	
    }
    
    
    //UPDATE
    static void update(Scanner sc) {
    	System.out.println("Enter ID : ");
    	int id = Integer.parseInt(sc.nextLine());
    	Teacher t = dao.readTeacher(id);
    	if(t==null) {
    		System.out.println("Product not found");
    		return;
    	}
    	System.out.println("New name : ");
    	t.setTeacher_Name(sc.nextLine());
    	
    	System.out.println("New phone : ");
    	t.setTeacher_Phone(Long.parseLong(sc.nextLine()));
    	
    	System.out.println("New salary : ");
    	t.setTeacher_salary(Double.parseDouble(sc.nextLine()));
    	
    	dao. updateTeacher(t);
    }
    
    //DELETE
    static void delete(Scanner sc) {
    	System.out.println("Enter ID :");
    	//int id = Integer.parseInt(sc.nextLine());
    	
    }
}
