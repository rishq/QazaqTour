package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ma9 extends d implements s1l {
    public static final int ACTIVITYPRIVACYDEFAULT_FIELD_NUMBER = 4;
    private static final ma9 DEFAULT_INSTANCE;
    public static final int ISCONNECTED_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile epp PARSER = null;
    public static final int PERMISSIONS_FIELD_NUMBER = 3;
    private boolean isConnected_;
    private String name_ = "";
    private awg permissions_ = unr.e;
    private String activityPrivacyDefault_ = "";

    static {
        ma9 ma9Var = new ma9();
        DEFAULT_INSTANCE = ma9Var;
        d.s(ma9.class, ma9Var);
    }

    public static la9 B() {
        return (la9) DEFAULT_INSTANCE.j();
    }

    public final awg A() {
        return this.permissions_;
    }

    public final void C(String str) {
        this.activityPrivacyDefault_ = str;
    }

    public final void D(boolean z) {
        this.isConnected_ = z;
    }

    public final void E(String str) {
        str.getClass();
        this.name_ = str;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (ka9.a[wheVar.ordinal()]) {
            case 1:
                return new ma9();
            case 2:
                return new la9(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\u0007\u0003Ț\u0004Ȉ", new Object[]{"name_", "isConnected_", "permissions_", "activityPrivacyDefault_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (ma9.class) {
                    try {
                        pheVar = PARSER;
                        if (pheVar == null) {
                            pheVar = new phe(DEFAULT_INSTANCE);
                            PARSER = pheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return pheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final void w(Iterable iterable) {
        awg awgVarQ = this.permissions_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.permissions_ = awgVarQ;
        }
        lhe.h(awgVarQ, iterable);
    }

    public final String x() {
        return this.activityPrivacyDefault_;
    }

    public final boolean y() {
        return this.isConnected_;
    }

    public final String z() {
        return this.name_;
    }
}
