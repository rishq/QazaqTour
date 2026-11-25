package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ic20 extends fuk {
    public final byte c;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public ic20(int i) {
        StringBuilder sbO = fbu.o(i, "must have at least ", " value parameter");
        sbO.append(i > 1 ? "s" : "");
        super(sbO.toString(), (byte) 1);
        this.c = i;
    }

    @Override // defpackage.ej4
    public final boolean b(n6h n6hVar) {
        return n6hVar.x().size() >= this.c;
    }
}
