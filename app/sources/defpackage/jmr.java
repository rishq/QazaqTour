package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum jmr implements rvg {
    UNSPECIFIED(0),
    MUST_USE(1),
    EXPLICITLY_IGNORABLE(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    jmr(int i) {
        this.b = i;
    }

    public static jmr valueOf(int i) {
        if (i == 0) {
            return UNSPECIFIED;
        }
        if (i == 1) {
            return MUST_USE;
        }
        if (i != 2) {
            return null;
        }
        return EXPLICITLY_IGNORABLE;
    }

    @Override // defpackage.rvg
    public final int getNumber() {
        return this.b;
    }
}
