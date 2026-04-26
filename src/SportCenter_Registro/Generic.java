package SportCenter_Registro;

public class Generic<T, S> {
    private T dato1;
    private S dato2;

    public Generic(T dato1, S dato2) {
        this.dato1 = dato1;
        this.dato2 = dato2;
    }

    public T getDato1() {
        return dato1;
    }

    public void setDato1(T dato1) {
        this.dato1 = dato1;
    }

    public S getDato2() {
        return dato2;
    }

    public void setDato2(S dato2) {
        this.dato2 = dato2;
    }

    @Override
    public String toString() {
        return dato1 + " - " + dato2;
    }
}