package com.monitor.iot;

public abstract class DispositivoIoT {
	protected String id;
    protected boolean status;

    public DispositivoIoT(String id) {
       this.id = id;
       this.status = true;
    }

    public abstract void lerDados();

    public void conectar() {
       this.status = true;
       System.out.println("Dispositivo " + id + " conectado.");
    }
	
}
