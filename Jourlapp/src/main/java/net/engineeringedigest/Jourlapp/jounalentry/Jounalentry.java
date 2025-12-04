package net.engineeringedigest.Jourlapp.jounalentry;



public class Jounalentry {
    private long id;

    public String getTittle() {
        return tittle;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

    private  String tittle;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    private  String content;
}
