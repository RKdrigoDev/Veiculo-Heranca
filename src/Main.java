import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> lista=new ArrayList<>();
        lista.add(new Carro("Audi","xxxx",4));
        lista.add(new Moto("Yamaha","yyyy",1200));
        lista.add(new Carro("BMW","zzzz",4));
        lista.add(new Moto("Honda","wwww",1200));
    }

}
