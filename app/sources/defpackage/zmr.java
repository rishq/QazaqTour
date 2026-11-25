package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum zmr implements rvg {
    WARNING(0),
    ERROR(1),
    HIDDEN(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    zmr(int i) {
        this.b = i;
    }

    public static zmr valueOf(int i) {
        if (i == 0) {
            return WARNING;
        }
        if (i == 1) {
            return ERROR;
        }
        if (i != 2) {
            return null;
        }
        return HIDDEN;
    }

    @Override // defpackage.rvg
    public final int getNumber() {
        return this.b;
    }
}
