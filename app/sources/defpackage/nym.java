package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum nym implements svg {
    NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
    GENERIC_CLIENT_ERROR(1);

    public static final int GENERIC_CLIENT_ERROR_VALUE = 1;
    public static final int NETWORK_CLIENT_ERROR_REASON_UNKNOWN_VALUE = 0;
    public static final c56 c = new c56(18);
    public final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    nym(int i) {
        this.b = i;
    }

    public static nym forNumber(int i) {
        if (i == 0) {
            return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
        }
        if (i != 1) {
            return null;
        }
        return GENERIC_CLIENT_ERROR;
    }

    public static tvg internalGetValueMap() {
        return c;
    }

    public static vvg internalGetVerifier() {
        return zp1.d;
    }

    @Override // defpackage.svg
    public final int getNumber() {
        return this.b ? 1 : 0;
    }

    @Deprecated
    public static nym valueOf(int i) {
        return forNumber(i);
    }
}
