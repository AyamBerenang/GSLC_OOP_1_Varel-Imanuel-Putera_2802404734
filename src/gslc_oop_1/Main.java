package gslc_oop_1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	static ArrayList<Plant> plants = new ArrayList<Plant>(); // array list yang berisi objek kelas Plant
	static Scanner scan = new Scanner(System.in);
		
	public static void main(String[] args) {
		int choice = 0; // menyimpan pilihan function menu yang diinginkan user
		
		do {
			// output pilihan dalam Menu  
			System.out.println("\n=== Binus Plant Collections ===");
			System.out.println("1. View Plant");
			System.out.println("2. Insert Plants");
			System.out.println("3. Delete Plant");
			System.out.println("4. Water Plants");
			System.out.println("5. Exit");
			System.out.print("Choose: ");
			
			try {
				choice = scan.nextInt();
				scan.nextLine(); // untuk membuang enter yang ada di buffer
			} catch (Exception e) {
				System.out.println("Invalid input!");
				scan.nextLine(); // untuk clear buffer
				continue;
			}
			
			if(choice == 1) viewPlants(); // untuk melihat semua plant yang ada dalam list 
			else if(choice == 2) insertPlant(); // untuk menambah plant baru ke list
			else if(choice == 3) deletePlant(); // untuk menghapus plant indeks tertentu dari list
			else if(choice == 4) waterPlants(); // untuk "menyiram" plant dan mengurangi waktu growth dari plant
			
		} while(choice != 5);
		
		System.out.println("Program exited. Have a nice day :)"); // untuk keluar dari program
	}
	
	private static void insertPlant() {
		String type, scientificName, name;
		int growth;
		
		do {
			System.out.print("Type [Tree/Flower/Houseplant]: ");
			type = scan.nextLine();
		} while(!type.equals("Tree") && !type.equals("Flower") && !type.equals("Houseplant")); // validasi tipe
		
		do {
			System.out.print("Scientific Name [5-30 chars]: ");
			scientificName = scan.nextLine();
		} while(scientificName.length() < 5 || scientificName.length() > 30); // validasi nama ilmiah
		
		do {
			System.out.print("Name (end with " + type + "): "); 
			name = scan.nextLine();
		} while(!name.endsWith(type)); // validasi nama (diakhiri type)
		
		do {
		    try {
		        System.out.print("Growth Time [1-10 days]: ");
		        growth = scan.nextInt();
		        scan.nextLine(); // clear buffer		        
		    } catch (Exception e) {
		        System.out.println("Invalid input! Please enter a number between 1 and 10.");
		        scan.nextLine(); // buang input yang salah agar tidak loop tanpa henti
		        growth = 0; // set ke nilai tidak valid agar do-while mengulang
		    }
		} while (growth < 1 || growth > 10);
		
		Plant plant = new Plant();
		plant.type = type;
		plant.scientificName = scientificName;
		plant.name = name;
		plant.growth = growth;
		
		plants.add(plant); // menambah plant ke dalam list 
		System.out.println("Plant is successfully inserted!");
	}
	
	private static void viewPlants() {
		if(plants.isEmpty()) {
			System.out.println("No Plants!"); // jika list kosong
			return;
		}
		
		String viewType;
		do {
			System.out.print("View [All/Tree/Flower/Houseplant]: ");
			viewType = scan.nextLine();
		} while(!viewType.equalsIgnoreCase("All") && !viewType.equalsIgnoreCase("Flower") && !viewType.equalsIgnoreCase("Tree") && !viewType.equalsIgnoreCase("Houseplant"));
		
		
		boolean found = false; // untuk cek apakah plant yang ingin dicari ketemu atau tidak
		int i = 1;
		
		for (Plant plant : plants) {
			if(viewType.equalsIgnoreCase("All") || plant.type.equalsIgnoreCase(viewType)) {
				System.out.print(i + ". " + plant.type + " - " + plant.name + " - " + plant.scientificName + " - ");
				if(plant.growth <= 0) { // jika waktu growth nya sudah tidak ada (sudah mature)
					System.out.println("mature");
				}
				else {
					System.out.println("mature in " + plant.growth + " day(s)");
				}
				found = true;
				i++;
			}
		}
		
		if(!found) System.out.println("No plants found!"); // jika tidak ketemu, output pesan
	}
	
	private static void deletePlant() {
		if(plants.isEmpty()) {
			System.out.println("No plants!"); // jika list kosong
			return;
		}
		
		int i = 1;
		
		for (Plant plant : plants) { // menampilkan daftar plant yang ada di list plants
			System.out.print(i + ". " + plant.type + " - " + plant.name + " - " + plant.scientificName + " - ");
			if(plant.growth <= 0) { // jika waktu growth nya sudah tidak ada (sudah mature)
				System.out.println("mature");
			}
			else {
				System.out.println("mature in " + plant.growth + " day(s)");
			}
			i++;
	
		}
		
		int idx = -1; // untuk menyimpan index plant yang ingin dihapus
		do {
			try {
				System.out.print("Choose plant to delete (1-" + plants.size() + "): ");
				idx = scan.nextInt();
				scan.nextLine();
			} catch (Exception e) {
				System.out.println("Invalid input!"); // bila input invalid (error)
				scan.nextLine();
			}
		} while(idx < 1 || idx > plants.size());
		plants.remove(idx-1); // hapus plant dari list
		System.out.println("Plant is removed successfully!");
	}

	private static void waterPlants() {
		if(plants.isEmpty()) {
			System.out.println("No Plants!"); // jika list kosong
			return;
		}
		int i = 1;
		for (Plant plant : plants) {
			plant.growth--;
			System.out.print(i + ". " + plant.type + " - " + plant.name + " - " + plant.scientificName + " - ");
			if(plant.growth <= 0) { // jika waktu growth nya sudah tidak ada (sudah mature)
				System.out.println("mature");
			}
			else {
				System.out.println("mature in " + plant.growth + " day(s)");
			}
			i++;
		}
		
		System.out.println("Finish watering!");
	}
}
