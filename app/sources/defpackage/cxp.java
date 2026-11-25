package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum cxp {
    ACCESS_TYPE_UNKNOWN(0),
    ACCESS_TYPE_READ(1),
    ACCESS_TYPE_WRITE(2);

    public static final int ACCESS_TYPE_READ_VALUE = 1;
    public static final int ACCESS_TYPE_UNKNOWN_VALUE = 0;
    public static final int ACCESS_TYPE_WRITE_VALUE = 2;
    public static final ga6 c = new ga6();
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    cxp(int i) {
        this.b = i;
    }

    public static cxp forNumber(int i) {
        if (i == 0) {
            return ACCESS_TYPE_UNKNOWN;
        }
        if (i == 1) {
            return ACCESS_TYPE_READ;
        }
        if (i != 2) {
            return null;
        }
        return ACCESS_TYPE_WRITE;
    }

    public static uvg internalGetValueMap() {
        return c;
    }

    public static wvg internalGetVerifier() {
        return bxp.a;
    }

    public final int getNumber() {
        return this.b;
    }

    @Deprecated
    public static cxp valueOf(int i) {
        return forNumber(i);
    }
}
