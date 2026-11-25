package defpackage;

import com.google.protobuf.d;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xup extends d implements s1l {
    private static final xup DEFAULT_INSTANCE;
    private static volatile epp PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_VERBOSITY_FIELD_NUMBER = 2;
    private static final yvg sessionVerbosity_converter_ = new c56(21);
    private int bitField0_;
    private String sessionId_ = "";
    private xvg sessionVerbosity_ = aug.e;

    static {
        xup xupVar = new xup();
        DEFAULT_INSTANCE = xupVar;
        d.s(xup.class, xupVar);
    }

    public static wup z() {
        return (wup) DEFAULT_INSTANCE.j();
    }

    public final void A(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (vup.a[wheVar.ordinal()]) {
            case 1:
                return new xup();
            case 2:
                return new wup(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002ࠞ", new Object[]{"bitField0_", "sessionId_", "sessionVerbosity_", htv.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (xup.class) {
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

    public final void w(htv htvVar) {
        htvVar.getClass();
        awg awgVar = this.sessionVerbosity_;
        if (!((h5) awgVar).b) {
            int size = awgVar.size();
            int i = size == 0 ? 10 : size * 2;
            aug augVar = (aug) awgVar;
            if (i < augVar.d) {
                qfu.e();
                return;
            } else {
                aug augVar2 = new aug(Arrays.copyOf(augVar.c, i), augVar.d, true);
                this.sessionVerbosity_ = augVar2;
                awgVar = augVar2;
            }
        }
        ((aug) awgVar).f(htvVar.getNumber());
    }

    public final htv x() {
        htv htvVarForNumber = htv.forNumber(((aug) this.sessionVerbosity_).l(0));
        return htvVarForNumber == null ? htv.SESSION_VERBOSITY_NONE : htvVarForNumber;
    }

    public final int y() {
        return this.sessionVerbosity_.size();
    }
}
