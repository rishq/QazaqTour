package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum nlr implements rvg {
    CONCLUSION_CONDITION(0),
    RETURNS_CONDITION(1),
    HOLDSIN_CONDITION(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    nlr(int i) {
        this.b = i;
    }

    public static nlr valueOf(int i) {
        if (i == 0) {
            return CONCLUSION_CONDITION;
        }
        if (i == 1) {
            return RETURNS_CONDITION;
        }
        if (i != 2) {
            return null;
        }
        return HOLDSIN_CONDITION;
    }

    @Override // defpackage.rvg
    public final int getNumber() {
        return this.b;
    }
}
