package com.acme.abastecimiento.dto;

public class PedidoResponse {

    private String codigoEnvio;
    private String estado;

    public PedidoResponse() {
    }

    public PedidoResponse(String codigoEnvio, String estado) {
        this.codigoEnvio = codigoEnvio;
        this.estado = estado;
    }

    public String getCodigoEnvio() {
        return codigoEnvio;
    }

    public void setCodigoEnvio(String codigoEnvio) {
        this.codigoEnvio = codigoEnvio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
