package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum zlr implements rvg {
    FINAL(0),
    OPEN(1),
    ABSTRACT(2),
    SEALED(3);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    zlr(int i) {
        this.b = i;
    }

    public static zlr valueOf(int i) {
        if (i == 0) {
            return FINAL;
        }
        if (i == 1) {
            return OPEN;
        }
        if (i == 2) {
            return ABSTRACT;
        }
        if (i != 3) {
            return null;
        }
        return SEALED;
    }

    @Override // defpackage.rvg
    public final int getNumber() {
        return this.b;
    }
}
