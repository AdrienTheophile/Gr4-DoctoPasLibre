package doctopaslibre.test;

import doctopaslibre.model.Disponibilite;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

public class TestDisponibilite {

    public static void main(String[] args) {
        Disponibilite d = new Disponibilite(DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(12, 0));

        System.out.println("Lundi 11h-14h : " + d.correspond(Set.of(DayOfWeek.MONDAY), LocalTime.of(11, 0), LocalTime.of(14, 0)));    // true
        System.out.println("Lundi 13h-17h : " + d.correspond(Set.of(DayOfWeek.MONDAY), LocalTime.of(13, 0), LocalTime.of(17, 0)));    // false
        System.out.println("Mardi 9h-12h  : " + d.correspond(Set.of(DayOfWeek.TUESDAY), LocalTime.of(9, 0), LocalTime.of(12, 0)));    // false
        System.out.println("Aucun jour coché, 10h-11h : " + d.correspond(Set.of(), LocalTime.of(10, 0), LocalTime.of(11, 0)));       // true
        System.out.println("Juste à 12h-13h : " + d.correspond(Set.of(DayOfWeek.MONDAY), LocalTime.of(12, 0), LocalTime.of(13, 0)));  // false
    }
}