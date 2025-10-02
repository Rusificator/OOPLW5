//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Scanner scLine=new Scanner(System.in);
        System.out.println("Введите данные авто: ");
        System.out.println("Введите марку: ");
        String marka=scLine.nextLine();
        System.out.println("Введите номер: ");
        String number=scLine.nextLine();
        System.out.println("Введите вин: ");
        String vin=scLine.nextLine();
        System.out.println("Введите год выпуска: ");
        int year=sc.nextInt();
        System.out.println("Введите объём двигателя: ");
        double vol=sc.nextInt();
        System.out.println("Введите цену");
        int price=sc.nextInt();
        System.out.println("Введите пробег: ");
        int km=sc.nextInt();

        Avto a=new Avto(marka,number,vin,year,vol,price,km);

        System.out.println("Данные авто: ");
        System.out.println(a.toString());
        System.out.println("Введите ФИО водителя: ");
        String f=scLine.nextLine();
        System.out.println("Введите стоимость за км");
        int pricekm=sc.nextInt();
        System.out.println("Данные авто");
        System.out.println(a.toString());

        Taxi t=new Taxi(marka,number,vin,year,vol,price,km,f,pricekm);
        System.out.println("Введите дальность расстояния в км: ");
        double km1=sc.nextInt();
        System.out.println("Стоимость поездки"+t.stoim(km1));
        System.out.println("Данные такси");
        System.out.println(t.toString());

    }
}