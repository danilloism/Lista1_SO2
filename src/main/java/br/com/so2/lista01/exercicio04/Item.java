package br.com.so2.lista01.exercicio04;

// Um objeto simples para representar os dados
public class Item {
    private final int id;
    private String data;

    public Item(int id, String data) {
        this.id = id;
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Item{" + "id=" + id + ", data='" + data + '\'' + '}';
    }
}