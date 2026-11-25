package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum xq00 implements svg {
    SOURCE_UNKNOWN(0),
    FL_LEGACY_V1(1);

    public static final int FL_LEGACY_V1_VALUE = 1;
    public static final int SOURCE_UNKNOWN_VALUE = 0;
    public static final xpu c = new xpu((byte) 6);
    public final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    xq00(int i) {
        this.b = i;
    }

    public static xq00 forNumber(int i) {
        if (i == 0) {
            return SOURCE_UNKNOWN;
        }
        if (i != 1) {
            return null;
        }
        return FL_LEGACY_V1;
    }

    public static tvg internalGetValueMap() {
        return c;
    }

    public static vvg internalGetVerifier() {
        return wq00.a;
    }

    @Override // defpackage.svg
    public final int getNumber() {
        return this.b ? 1 : 0;
    }

    @Deprecated
    public static xq00 valueOf(int i) {
        return forNumber(i);
    }
}
