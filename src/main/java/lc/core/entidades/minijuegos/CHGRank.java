package lc.core.entidades.minijuegos;

public enum CHGRank {
    //patas
    NUEVO(0),
    APRENDIZ(1),
    HÉROE(2),
    FEROZ(3),
    PODEROSO(4),
    MORTAL(5),
    TERRORÍFICO(6),
    CONQUISTADOR(7),
    RENOMBRADO(8),
    ILUSTRE(9),
    EMINENTE(10),
    REY(11),
    EMPERADOR(12),
    LEGENDARIO(13),
    MÍTICO(14);

    private final int priority;
    CHGRank(int priority){
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}