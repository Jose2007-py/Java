package Semana_3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
public class HashSets {
    public static void registrarAsistencia(String nombre, HashSet<String> inscritos, HashSet<String> asistentes, HashMap<String, Integer> map) {
        if (inscritos.contains(nombre)) {
            if (!asistentes.add(nombre)) {
                System.out.println("Ya se registro la asistencia de " + nombre);
            }else {
                map.put(nombre,map.get(nombre)+1);
                System.out.println("Registrada la asistencia de " + nombre);

                System.out.println(nombre+ " lleva un total de "+map.get(nombre)+" asistencias durante el periodo escolar");
            }
        }else{
            System.out.println(nombre+" no esta inscrito/a en el curso");
        }
    }
    public static int asistieron(HashSet<String> asistentes){
        return asistentes.size();
    }
    public static int faltas(HashSet<String> inscritos, HashSet<String> asistentes) {
        return inscritos.size()-asistentes.size();
    }
    public static void mostrarAusentes(HashSet<String> inscritos, HashSet<String> asistentes) {
        System.out.println("Faltaron: ");
        inscritos.stream().filter(inscrito -> !asistentes.contains(inscrito))
             .forEach(System.out::println);

        }
        public static void asistencias(HashMap<String, Integer> map) {
            map.entrySet()
                .stream()
                    .forEach(entry->System.out.println(entry.getKey()+" Asistencias: "+entry.getValue()));
//
        }
        public static void ceroAsistencias(HashMap<String, Integer> map) {
            System.out.println("Tienen cero asistencias: ");
            map.entrySet().stream()
                .filter(entry -> entry.getValue()==0)
                    .forEach(entry -> System.out.println(entry.getKey()));


            }

        public static double porcentajes(String nombre,int clases, HashMap<String, Integer> map) {
            double porcentaje = 0;

            if (clases<=0) {
                System.out.println("Las clases no pueden ser negativas o ser cero");
            } else if(map.containsKey(nombre)) {
                porcentaje = (map.get(nombre) / (double) clases) * 100;
                System.out.println(nombre + " porcentaje de asistencias es " + porcentaje+"%");
                }else  {
                System.out.println("El estudiante no esta inscrito en el curso");
                }
            return porcentaje;

            }





    static void main() {
        HashSet<String> inscritos= new HashSet<>();
        inscritos.add("Carlos");
        inscritos.add("Laura");
        inscritos.add("Andres");
        inscritos.add("Sofia");
        inscritos.add("Daniel");
        inscritos.add("Valentina");
        inscritos.add("Mateo");
        inscritos.add("Camila");
        inscritos.add("Samuel");
        inscritos.add("Isabella");
        HashSet<String> asistentes= new HashSet<>();
        HashMap<String, Integer> asistenciasAcumuladas = new HashMap<>();

        asistenciasAcumuladas.put("Carlos", 0);
        asistenciasAcumuladas.put("Laura", 0);
        asistenciasAcumuladas.put("Andres", 0);
        asistenciasAcumuladas.put("Sofia", 0);
        asistenciasAcumuladas.put("Daniel", 0);
        asistenciasAcumuladas.put("Valentina", 0);
        asistenciasAcumuladas.put("Mateo", 0);
        asistenciasAcumuladas.put("Camila", 0);
        asistenciasAcumuladas.put("Samuel", 0);
        asistenciasAcumuladas.put("Isabella", 0);

        registrarAsistencia("Carlos", inscritos, asistentes,asistenciasAcumuladas);
        registrarAsistencia("Laura", inscritos, asistentes,asistenciasAcumuladas);
        registrarAsistencia("Pedro", inscritos, asistentes,asistenciasAcumuladas);

        System.out.println("Asistieron a clase "+asistieron(asistentes)+" alumnos");
        System.out.println("Faltaron a clase "+faltas(inscritos, asistentes)+" alumnos");
        mostrarAusentes(inscritos, asistentes);
        asistencias(asistenciasAcumuladas);
        ceroAsistencias(asistenciasAcumuladas);
        porcentajes("Carlos", 2, asistenciasAcumuladas);
        porcentajes("Samuel", 2, asistenciasAcumuladas);
        porcentajes("Pedro", 1, asistenciasAcumuladas);





    }
}
