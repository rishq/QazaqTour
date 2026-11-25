package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum avq {
    STAR(1),
    POLYGON(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    avq(int i) {
        this.b = i;
    }

    public static avq forValue(int i) {
        for (avq avqVar : values()) {
            if (avqVar.b == i) {
                return avqVar;
            }
        }
        return null;
    }
}
