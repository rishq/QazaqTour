package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum y1l implements inr {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    y1l(int i) {
        this.b = i;
    }

    @Override // defpackage.inr
    public int getNumber() {
        return this.b;
    }
}
