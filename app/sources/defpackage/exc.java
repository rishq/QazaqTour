package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum exc {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    public final byte b;

    /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
    exc(long j) {
        this.b = (int) j;
    }

    public long getValue() {
        return this.b;
    }
}
