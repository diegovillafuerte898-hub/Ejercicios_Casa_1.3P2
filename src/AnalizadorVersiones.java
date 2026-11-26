public class AnalizadorVersiones {
    private VersionSoftware[] versiones;

    public AnalizadorVersiones(VersionSoftware[] versiones) {
        this.versiones = versiones;
    }

    public int contarEstables() {
        int c = 0;
        for (VersionSoftware v : versiones) {
            if (v != null && v.isEstable()) c++;
        }
        return c;
    }

    public VersionSoftware buscarVersion(String numero) {
        for (VersionSoftware v : versiones) {
            if (v != null && v.getNumero().equals(numero)) return v;
        }
        return null;
    }

    public int sumarCambios() {
        int total = 0;
        for (VersionSoftware v : versiones) {
            if (v != null) total += v.getCantidadCambios();
        }
        return total;
    }

    public VersionSoftware obtenerVersionMasCambios() {
        VersionSoftware max = null;
        for (VersionSoftware v : versiones) {
            if (v != null && (max == null || v.getCantidadCambios() > max.getCantidadCambios())) {
                max = v;
            }
        }
        return max;
    }
}
