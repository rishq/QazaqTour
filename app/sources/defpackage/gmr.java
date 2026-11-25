package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum gmr implements rvg {
    CLASS(0),
    PACKAGE(1),
    LOCAL(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    gmr(int i) {
        this.b = i;
    }

    public static gmr valueOf(int i) {
        if (i == 0) {
            return CLASS;
        }
        if (i == 1) {
            return PACKAGE;
        }
        if (i != 2) {
            return null;
        }
        return LOCAL;
    }

    @Override // defpackage.rvg
    public final int getNumber() {
        return this.b;
    }
}
