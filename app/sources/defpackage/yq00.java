package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yq00 extends d implements s1l {
    private static final yq00 DEFAULT_INSTANCE;
    public static final int DISPATCH_DESTINATION_FIELD_NUMBER = 1;
    private static volatile epp PARSER;
    private int bitField0_;
    private int dispatchDestination_;

    static {
        yq00 yq00Var = new yq00();
        DEFAULT_INSTANCE = yq00Var;
        d.s(yq00.class, yq00Var);
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (uq00.a[wheVar.ordinal()]) {
            case 1:
                return new yq00();
            case 2:
                return new vq00();
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"bitField0_", "dispatchDestination_", xq00.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (yq00.class) {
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
}
