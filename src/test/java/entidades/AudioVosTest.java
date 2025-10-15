package entidades;

import org.example.audio.AudioVos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AudioVosTest {


    @Test
    public void testConvertirtexto(){
        AudioVos audio = new AudioVos();
        Exception exception = assertThrows(IllegalArgumentException.class, ()->{audio.convertirTexto(null);});
        assertEquals("el audio no puede ser nulo",exception.getMessage());
    }
}
