//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Task 1
        System.out.println ();
        System.out.println ("-- Task 1 --");

        int i = 501999;
        byte b = -10;
        short s = 255;
        long l = 1000L;
        float f = 77.4f;
        double d = 7.54298659341;

        System.out.println ("Значение переменной i с типом int равно " + i);
        System.out.println ("Значение переменной b с типом byte равно " + b);
        System.out.println ("Значение переменной s с типом short равно " + s);
        System.out.println ("Значение переменной l с типом long равно " + l);
        System.out.println ("Значение переменной f с типом float равно " + f);
        System.out.println ("Значение переменной d с типом double равно " + d);

        // Task 2
        System.out.println ();
        System.out.println ("-- Task 2 --");

        float f2 = 27.12f;
        long l2 = 987678965549L;
        short s2 = 2786;
        short s3 = 569;
        short s4 = -159;
        int i2 = 27897;
        byte b2 = 67;

        System.out.println ("float " + f2);
        System.out.println ("long " + l2);
        System.out.println ("short " + s2);
        System.out.println ("short " + s3);
        System.out.println ("short " + s4);
        System.out.println ("int " + i2);
        System.out.println ("byte " + b2);

        // Task 3
        System.out.println ();
        System.out.println ("-- Task 3 --");

        byte teacherLP = 23;
        byte teacherAC = 27;
        byte teacherEA = 30;
        short paperAll = 480;
        int paperPersonal = paperAll / (teacherLP + teacherAC + teacherEA);
        System.out.println ("На каждого ученика рассчитано " + paperPersonal + " листов бумаги");

        // Task 4
        System.out.println ();
        System.out.println ("-- Task 4 --");

        byte bottle =  16;
        byte efficiencyPerMinute = (byte) (bottle / 2);
        int efficiency20 = efficiencyPerMinute * 20;
        int efficiencyDay = efficiencyPerMinute * 24 * 60;
        int efficiency3Days = efficiencyPerMinute * 3 * 24 * 60;
        int efficiencyMonth = efficiencyPerMinute * 30 * 24 * 60;

        System.out.println ("За 20 минут машина произвела " + efficiency20 + " штук бутылок");
        System.out.println ("За сутки машина произвела " + efficiencyDay + " штук бутылок");
        System.out.println ("За 3 дня машина произвела " + efficiency3Days + " штук бутылок");
        System.out.println ("За месяц машина произвела " + efficiencyMonth + " штук бутылок");

        // Task 5
        System.out.println ();
        System.out.println ("-- Task 5 --");

        byte cansAll = 120;
        byte whitePerClass = 2;
        byte brownPerClass = 4;
        int classesAmount = cansAll/(whitePerClass + brownPerClass);
        int cansWhite = classesAmount * whitePerClass;
        int cansBrown = classesAmount * brownPerClass;

        System.out.println ("В школе, где " + classesAmount + " классов, нужно " + cansWhite + " банок белой краски и " + cansBrown + " банок коричневой краски");

        // Task 6
        System.out.println ();
        System.out.println ("-- Task 6 --");

        int weightBanana = 5 * 80;
        int weightMilk = ( 200 / 100 ) * 105;
        int weightIceCream = 2 * 100;
        int weightEggs = 4 * 70;

        int weightG = weightBanana + weightMilk + weightIceCream + weightEggs;
        float weightKG = (float) weightG/1000;

        System.out.println("Общий вес завтрака " + weightG + " г, или " + weightKG + " кг.");

        // Task 7
        System.out.println ();
        System.out.println ("-- Task 7 --");

        byte goal = 7 ;
        int min = 250 ;
        int max = 500;
        int days250 = (goal * 1000)/min;
        int days500 = (goal * 1000)/max;
        int averageDays= (days250 + days500)/2;

        System.out.println ("Если спортсмен будет терять каждый день по 250 грамм, то уйдет " + days250 + " дней,");
        System.out.println ("по 500 грамм - " + days500 + " дней");
        System.out.println ("в среднем - " + averageDays + " дней");

        // Task 8
        System.out.println ();
        System.out.println ("-- Task 8 --");

        int salaryM = 67760;
        int salaryD = 83690;
        int salaryK = 76230;

        float salaryMNew = (float) (salaryM + salaryM*10/100);
        float salaryDNew = (float) (salaryD + salaryD*10/100);
        float salaryKNew =(float) ( salaryK + salaryK*10/100);

        float difSalaryYearM = (salaryMNew*12)-(salaryM*12);
        float difSalaryYearD = (salaryDNew*12)-(salaryD*12);
        float difSalaryYearK = (salaryKNew*12)-(salaryK*12);

        System.out.println ("Маша теперь получает " + salaryMNew + " рублей. Годовой доход вырос на " + difSalaryYearM + " рублей");
        System.out.println ("Денис теперь получает " + salaryDNew + " рублей. Годовой доход вырос на " + difSalaryYearD + " рублей");
        System.out.println ("Кристина теперь получает " + salaryKNew + " рублей. Годовой доход вырос на " + difSalaryYearK + " рублей");

    }
}