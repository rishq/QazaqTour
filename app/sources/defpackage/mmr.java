package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum mmr implements rvg {
    IN(0),
    OUT(1),
    INV(2),
    STAR(3);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    mmr(int i) {
        this.b = i;
    }

    public static mmr valueOf(int i) {
        if (i == 0) {
            return IN;
        }
        if (i == 1) {
            return OUT;
        }
        if (i == 2) {
            return INV;
        }
        if (i != 3) {
            return null;
        }
        return STAR;
    }

    @Override // defpackage.rvg
    public final int getNumber() {
        return this.b;
    }
}
