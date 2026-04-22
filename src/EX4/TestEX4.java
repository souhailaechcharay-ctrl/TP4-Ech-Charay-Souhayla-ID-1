package EX4;

public class TestEX4 {
    public static void main(String[] args) {
        Animal chien1 = new Chien();
        Chien chien2 = new Chien();
        Animal chat1 = new Chat();
        Chat chat2 = new Chat();
        //polymorphisme :
        chien1.crier();
        chat1.crier();
        
        chien1.manger();
        chat1.dormir();
        
        chien2.crier();
        chien2.garder();
        
        chat2.crier();
        chat2.ronronner();
    }
}