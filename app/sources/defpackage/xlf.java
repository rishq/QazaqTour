package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum xlf {
    NONE(0),
    SDK(1),
    GLOBAL(2),
    COMBINED(3);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    xlf(int i) {
        this.b = i;
    }

    public int getCode() {
        return this.b;
    }
}
