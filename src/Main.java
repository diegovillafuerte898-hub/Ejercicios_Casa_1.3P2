void main() {
    System.out.println("\n=== PRUEBAS SW-A3: VERSIONES ===");
    VersionSoftware[] vArray = new VersionSoftware[5];
    vArray[0] = new VersionSoftware("1.0.0", "2026-01-10", true, 45);
    vArray[1] = new VersionSoftware("1.1.0", "2026-03-15", true, 30);
    vArray[2] = new VersionSoftware("1.2.0-alpha", "2026-05-20", false, 60);
    vArray[3] = new VersionSoftware("1.2.1", "2026-04-05", false, 12);
    vArray[4] = new VersionSoftware("1.2.5-beta", "2026-07-22", true, 33);

    AnalizadorVersiones anaVersiones = new AnalizadorVersiones(vArray);
    System.out.println("Versiones estables: " + anaVersiones.contarEstables());
    System.out.println("Total de cambios en versiones: " + anaVersiones.sumarCambios());
    VersionSoftware masCambios = anaVersiones.obtenerVersionMasCambios();
    if (masCambios != null) {
        System.out.println("Versión con más cambios: " + masCambios.mostrarInformacion());
    }
}
