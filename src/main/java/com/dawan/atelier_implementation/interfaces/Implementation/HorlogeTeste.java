package com.dawan.atelier_implementation.interfaces.Implementation;

import com.dawan.atelier_implementation.interfaces.Horloge;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class HorlogeTeste implements Horloge {

    @Override
    public LocalDateTime getTimeNow() {
        // la date et l'heure actuelles
        return LocalDateTime.now();
    }

    @Override
    public LocalDate quelJourDemain() {
        // la date de demain
        return LocalDate.now().plusDays(1);
    }
}