package org.example;

public class Contador {

    public Contador(int parametroUm, int parametroDos) {
        this.parametroUm = parametroUm;
        this.parametroDois = parametroDos;
    }

    public Contador() {}

    private int parametroUm;
    private int parametroDois;

    public int getParametroUm() {
        return parametroUm;
    }

    public void setParametroUm(int parametroUm) {
        this.parametroUm = parametroUm;
    }

    public int getParametroDois() {
        return parametroDois;
    }

    public void setParametroDois(int parametroDois) {
        this.parametroDois = parametroDois;
    }

    public int contar() throws ParametrosInvalidosException{
        if (parametroUm > parametroDois) {
            throw new ParametrosInvalidosException("O parêmtro dois deve ser maior que o parametro um");
        }

        return this.parametroDois - this.parametroUm;
    }
}
