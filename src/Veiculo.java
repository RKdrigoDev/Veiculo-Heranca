public  abstract class  Veiculo {
    private String placa;
    private String marca;

    public Veiculo(String placa, String marca) {
        this.placa = placa;
        this.marca = marca;
    }
    public String toString(){
        return placa + " "+marca;
    }
}
