public class ClockTest {
public static void main(String[]args) {
Clock casio = new Clock(14,11,11);
int minute=casio.getMinute();
int hour=casio.getHour();
int seconds=casio.getSecond();

casio.displayTime(hour,minute,seconds);

casio.setHour(15);
casio.setMinute(23);
casio.setSecond(32);

 minute=casio.getMinute();
hour=casio.getHour();
seconds=casio.getSecond();

casio.displayTime(hour,minute,seconds);









}




}
