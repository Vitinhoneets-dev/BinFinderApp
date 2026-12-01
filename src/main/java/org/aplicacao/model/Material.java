package org.aplicacao.model;

public class Material {
    private String idItem;
    private String quantidade;
    private String item;
    private String descricao;
    private String enderecoItem;
    private String idUser;

    public Material(String quantidade, String item, String descricao, String enderecoItem, String idUser) {
        this.quantidade = quantidade;
        this.item = item;
        this.descricao = descricao;
        this.enderecoItem = enderecoItem;
        this.idUser = idUser;
    }

    public String getIdItem() { return idItem; }
    public void setIdItem(String idItem) { this.idItem = idItem; }

    public String getQuantidade() { return quantidade; }
    public void setQuantidade(String quantidade) { this.quantidade = quantidade; }

    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getEnderecoItem() { return enderecoItem; }
    public void setEnderecoItem(String enderecoItem) { this.enderecoItem = enderecoItem; }

    public String getIdUser() { return idUser; }
    public void setIdUser(String idUser) { this.idUser = idUser; }

    @Override
    public String toString() {
        return "Item: " + getItem()
                + " | Quantidade: " + getQuantidade()
                + " | Descrição: " + getDescricao()
                + " | Endereço: " + getEnderecoItem();
    }
}

