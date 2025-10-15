package org.example.audio;

public class AudioVos {

    public String convertirTexto(String audio){
        if(audio == null){
            throw new IllegalArgumentException("el audio no puede ser nulo");
        }

        return "Audio procesado a texto: "+ audio;
    }
}
