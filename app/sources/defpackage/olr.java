package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum olr implements rvg {
    RETURNS_CONSTANT(0),
    CALLS(1),
    RETURNS_NOT_NULL(2),
    RETURNS_RESULT_OF(3);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    olr(int i) {
        this.b = i;
    }

    public static olr valueOf(int i) {
        if (i == 0) {
            return RETURNS_CONSTANT;
        }
        if (i == 1) {
            return CALLS;
        }
        if (i == 2) {
            return RETURNS_NOT_NULL;
        }
        if (i != 3) {
            return null;
        }
        return RETURNS_RESULT_OF;
    }

    @Override // defpackage.rvg
    public final int getNumber() {
        return this.b;
    }
}
