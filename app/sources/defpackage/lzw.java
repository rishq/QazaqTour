package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum lzw {
    UNSPECIFIED(0),
    LIGHT(1),
    DARK(2);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    lzw(int i) {
        this.b = i;
    }

    public final int getValue() {
        return this.b;
    }
}
