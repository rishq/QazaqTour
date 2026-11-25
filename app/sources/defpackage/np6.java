package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class np6 extends d implements s1l {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final np6 DEFAULT_INSTANCE;
    private static volatile epp PARSER = null;
    public static final int SYSTEM_TIME_US_FIELD_NUMBER = 3;
    public static final int USER_TIME_US_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private long systemTimeUs_;
    private long userTimeUs_;

    static {
        np6 np6Var = new np6();
        DEFAULT_INSTANCE = np6Var;
        d.s(np6.class, np6Var);
    }

    public static mp6 w() {
        return (mp6) DEFAULT_INSTANCE.j();
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (lp6.a[wheVar.ordinal()]) {
            case 1:
                return new np6();
            case 2:
                return new mp6(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"bitField0_", "clientTimeUs_", "userTimeUs_", "systemTimeUs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (np6.class) {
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

    public final void x(long j) {
        this.bitField0_ |= 1;
        this.clientTimeUs_ = j;
    }

    public final void y(long j) {
        this.bitField0_ |= 4;
        this.systemTimeUs_ = j;
    }

    public final void z(long j) {
        this.bitField0_ |= 2;
        this.userTimeUs_ = j;
    }
}
