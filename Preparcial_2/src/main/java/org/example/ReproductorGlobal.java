package org.example;

public class ReproductorGlobal {
    private static ReproductorGlobal instance;
    private ReproductorGlobal(){

    }
    public static ReproductorGlobal getInstancia(){
        if(instance==null){
            instance= new ReproductorGlobal();
        }
        return instance;
    }


    public void reproducir(String titulo){
        System.out.println("repoduciendo:"+titulo);
    }

}
