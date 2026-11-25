package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum x6t {
    DEFAULT(0),
    ENABLED(1),
    DISABLED(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    x6t(int i) {
        this.b = i;
    }

    public int getValue() {
        return this.b;
    }
}
