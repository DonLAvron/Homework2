import javax.sound.midi.Soundbank;
import java.sql.SQLOutput;
import java.util.SortedMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

System.out.println("Задача 1");
byte a = 3;
System.out.println("Значение переменной a с типом byte  = " + a);
short b = 280;
System.out.println("Значение переменной b с типом short = " + b);
int c = 7140;
System.out.println("Значение переменной c с типов int = " + c);
long d = 108940L;
System.out.println("Значение переменной d с типом long = " + d);
float e = 58.64f;
System.out.println("Значение переменной e с типом float = " + e);
double f = 4.8769582718;
System.out.println("Значение переменной f с типом double = " + f + "\n");

System.out.println("Задача 2");
double a1 = 27.12;
System.out.println("Значение переменной a1 с типом double = " + a1);
long b1 = 987678965549L;
System.out.println("Значение переменной b1 с типом long = " + b1);
float c1 = 2.786f;
System.out.println("Значение переменной c1 с типом float = " + c1);
int d1 = 569;
System.out.println("Значение переменной d1 с типом int = " + d1);
short e1 = -159;
System.out.println("Значение переменной e1 с типом short = " + e1);
int d1d = 27897;
System.out.println("Значение переменной d1d с типом int = " + d1d);
byte f1 = 67;
        System.out.println("Значение переменной f1 с типом byte = " +
                f1 + "\n");

System.out.println("Задача 3");
int studentsLudmila = 23;
int studentsAnna = 27;
int studentsEkaterina = 30;
int totalSheets = 480;

int sheetsPerStudent = totalSheets / (studentsLudmila + studentsAnna + studentsEkaterina);
System.out.println("На каждого ученика рассчитано " +
        sheetsPerStudent + " листов бумаги" + "\n");

System.out.println("Задача 4");
int bottlesPer2Minutes = 16;
int baseProductBottle = bottlesPer2Minutes / 2;
System.out.println("Базовая производительность машины " +
        baseProductBottle + " бутылок");
int minutesImHour = 60;
int minutesInDay = minutesImHour * 24;
int minutesIn3Days = minutesInDay * 3;
int minutesInMonth = minutesInDay * 30;

int bottlesPer20Minutes = baseProductBottle * 20;
System.out.println("За 20 минут машина произвела " +
        bottlesPer20Minutes + " штук бутылок");
int bottlesPerDay = baseProductBottle * minutesInDay;
System.out.println("За сутки машина произвела " +
                bottlesPerDay + " штук бутылок");
int bottlesPer3Days = baseProductBottle * minutesIn3Days;
System.out.println("За 3 дня машина произвела " +
                bottlesPer3Days + " штук бутылок");
int bottlesPerMonth = baseProductBottle * minutesInMonth;
System.out.println("За 1 месяц машина произвела " +
        bottlesPerMonth + " штук бутылок" + "\n");

System.out.println("Задача 5");
int totalCans = 120;
int cansPerClassWhite = 2;
int cansPerClassBrown = 4;
int totalCLasses = totalCans / (cansPerClassWhite + cansPerClassBrown);

int totalCansWhite = totalCLasses * cansPerClassWhite;
int totalCansBrown = totalCLasses * cansPerClassBrown;
System.out.println("В школе, где " +
        totalCLasses + " классов, нужно " +
        totalCansWhite + " банок белой краски и " +
        totalCansBrown + " банок коричневой краски " + "\n");

System.out.println("Задача 6");
int bananas = 5;
int oneBananaWeight = 80;
int bananasWeight = bananas * oneBananaWeight;
int milk = 200;
int milkUnit = 100;
int milkUnitPerWeight = 105;
int milkWeight = milk / milkUnit * milkUnitPerWeight;
int iceCreamsBricks = 2;
int brickWeight = 100;
int iceCreamWeight = iceCreamsBricks * brickWeight;
int eggs = 4;
int oneEggWeight = 70;
int eggsWeight = eggs * oneEggWeight;

int totalWeight = bananasWeight + milkWeight +
        iceCreamWeight + eggsWeight;
System.out.println("Вес спортзавтрака " + totalWeight + " граммов");

double weightInKilograms = totalWeight / 1000.0;
System.out.println("Вес спортзавтрака " +
        weightInKilograms + " килограмм" + "\n");

System.out.println("Задача 7");
int weightLossMin = 250;
int weightLossMax = 500;
int targetWeightLoss = 7000; // 7кг = 7000 грамм

int daysMin = targetWeightLoss / weightLossMin;
System.out.println("Для похудения на 7 кг, теряя 250 грамм в день, потребуется " +
                daysMin + " дней");
int daysMax = targetWeightLoss / weightLossMax;
System.out.println("Для похудения на 7 кг, теряя 500 грамм в день, потребуется " +
        daysMax + " дней");
int daysAverage = (daysMin + daysMax) / 2;
System.out.println("В среднем, для похудения на 7 кг потребуется " +
                daysAverage + " день " + "\n");

System.out.println("Задача 8");
double salaryMasha = 67760;
double salaryDenis = 83690;
double salaryKristina = 76230;

double percent = 10;

double monthPercentMasha = (salaryMasha * percent) / 100;
double monthPercentDenis = (salaryDenis * percent) / 100;
double monthPercentKristina = (salaryKristina * percent) / 100;

double newSalaryMasha = salaryMasha + monthPercentMasha;
double newSalaryDenis = salaryDenis + monthPercentDenis;
double newSalaryKristina = salaryKristina + monthPercentKristina;

double annualIncomeDiffMasha = newSalaryMasha * 12 - salaryMasha * 12;
double annualIncomeDiffDenis = newSalaryDenis * 12 - salaryDenis * 12;
double annualIncomeDiffKristina = newSalaryKristina * 12 - salaryKristina * 12;
System.out.println("Маша теперь получает " +
        newSalaryMasha + " рублей. Годовой доход вырос на " +
        annualIncomeDiffMasha + " рублей");
System.out.println("Денис теперь получает " +
                newSalaryDenis + " рублей. Годовой доход вырос на " +
                annualIncomeDiffDenis + " рублей");
System.out.println("Кристина теперь получает " +
                newSalaryKristina + " рублей. Годовой доход вырос на " +
                annualIncomeDiffKristina + " рублей");

    }
}