package com.pratica.novo;

public class ErroResposta {
    private String campo;
    private String mensagem;

    public ErroResposta(String campo, String mensagem) {
        this.campo = campo;
        this.mensagem = mensagem;
    }


    public String getCampo() { return campo; }
    public String getMensagem() { return mensagem; }
}
