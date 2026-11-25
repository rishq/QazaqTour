package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum ulr implements rvg {
    TRUE(0),
    FALSE(1),
    NULL(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    ulr(int i) {
        this.b = i;
    }

    public static ulr valueOf(int i) {
        if (i == 0) {
            return TRUE;
        }
        if (i == 1) {
            return FALSE;
        }
        if (i != 2) {
            return null;
        }
        return NULL;
    }

    @Override // defpackage.rvg
    public final int getNumber() {
        return this.b;
    }
}
