import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @org.junit.jupiter.api.Test
    void zamienZdziesientnegoNAinnySytsem_JezeliSystemDwojkowy() {
        Assertions.assertEquals("1011",Kalkulator.zamienZdziesientnegoNAinnySytsem(11,2));
    }
    @org.junit.jupiter.api.Test
    void zamienZdziesientnegoNAinnySytsem_JezeliSystemszestankaowi() {
        Assertions.assertEquals("1011",Kalkulator.zamienZdziesientnegoNAinnySytsem(165,16));
    }

    @org.junit.jupiter.api.Test
    void zamienSystemdziesienyzinnegosystemudziesienty() {
        Assertions.assertEquals("1011",Kalkulator.zamienZdziesientnegoNAinnySytsem(25,10));

    }
    @org.junit.jupiter.api.Test
    void zamienZdziesientnegoNAinnySytsem_Jezelidwojkowy() {
        Assertions.assertEquals("1011",Kalkulator.zamienSystemdziesienyzinnegosystemu("1011",16));
    }
    @org.junit.jupiter.api.Test
    void zamienZdziesientnegoNAinnySytsem_JezeliSystemSzestnkaowy() {
        Assertions.assertEquals("1011",Kalkulator.zamienSystemdziesienyzinnegosystemu("A5",16));
    }
    @org.junit.jupiter.api.Test
    void zamienZdziesientnegoNAinnySytsem_JezeliSystemdziesietnu() {
        Assertions.assertEquals("1011",Kalkulator.zamienSystemdziesienyzinnegosystemu("25",16));
    }

}