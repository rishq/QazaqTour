package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum htv implements svg {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);

    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    public static final pk5 c = new pk5(28);
    public final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    htv(int i) {
        this.b = i;
    }

    public static htv forNumber(int i) {
        if (i == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static tvg internalGetValueMap() {
        return c;
    }

    public static vvg internalGetVerifier() {
        return zp1.e;
    }

    @Override // defpackage.svg
    public final int getNumber() {
        return this.b ? 1 : 0;
    }

    @Deprecated
    public static htv valueOf(int i) {
        return forNumber(i);
    }
}
