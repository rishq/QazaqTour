package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum aq1 implements svg {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);

    public static final int APPLICATION_PROCESS_STATE_UNKNOWN_VALUE = 0;
    public static final int BACKGROUND_VALUE = 2;
    public static final int FOREGROUND_BACKGROUND_VALUE = 3;
    public static final int FOREGROUND_VALUE = 1;
    public static final hct c = new hct(24);
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    aq1(int i) {
        this.b = i;
    }

    public static aq1 forNumber(int i) {
        if (i == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i == 1) {
            return FOREGROUND;
        }
        if (i == 2) {
            return BACKGROUND;
        }
        if (i != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
    }

    public static tvg internalGetValueMap() {
        return c;
    }

    public static vvg internalGetVerifier() {
        return zp1.b;
    }

    @Override // defpackage.svg
    public final int getNumber() {
        return this.b;
    }

    @Deprecated
    public static aq1 valueOf(int i) {
        return forNumber(i);
    }
}
