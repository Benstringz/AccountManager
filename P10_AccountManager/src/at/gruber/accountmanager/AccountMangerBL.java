package at.gruber.accountmanager;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AccountMangerBL {

    //Instanz variablen
    private Scanner scanner = new Scanner(System.in);
    private List<Account> accounts = new ArrayList<>();

    public void mainMenue(){


        while(true){
            System.out.println("1: Registrieren 2: Login 3: Alle Accounts");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    listAccounts();
                    break;


            }
        }
    }
    private void register(){
        System.out.println("Username eingeben: ");
        String username = scanner.nextLine();

        System.out.println("Password eingeben: ");
        String password = scanner.nextLine();

        System.out.println("Gehalt eingeben: ");
        float salary = scanner.nextFloat();
        scanner.nextLine();

        boolean admin = false;



        // erzeuge mit den 4 Eingaben ein Objekt der Klasse Account
        Account account = new Account(username, password, salary, admin);

        //füge das objekt in der Liste ein
        accounts.add(account);

        System.out.printf("Account gespeichert. Gesamt: %d%n", accounts.size());


    }

    private void login(){

    }

    private void listAccounts(){
        System.out.println("Alle gespeicherten Accounts des Accountmanagers: ");

        //Laufvariable i --> index des aktuellen Listenelements
        for(int i = 0; i < accounts.size(); i++){
            //hole das Element aus der Liste
            Account a = accounts.get(i);
            System.out.printf("%10s%n",  a.getUsername());
        }
    }



}
