public class Monedas {

  private String nombreMoneda;
  private double tasaDeCambio;

  public Monedas (String nombre, double tasa) {
      this.nombreMoneda = nombre;
      this.tasaDeCambio = tasa;
  }

    public String getNombreMoneda() {
        return nombreMoneda;
    }


    public double getTasDeCambio() {
        return tasaDeCambio;
    }
    //Calcular monto universal
    public double calcularConversion(double monto) {
        return monto * this.tasaDeCambio;
    }
}
