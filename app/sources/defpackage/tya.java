package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public enum tya implements zen {
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);

    public final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    tya(int i) {
        this.b = i;
    }

    @Override // defpackage.zen
    public int getNumber() {
        return this.b ? 1 : 0;
    }
}
