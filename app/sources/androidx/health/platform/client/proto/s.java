package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.g5;
import defpackage.gzr;
import defpackage.khe;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.tnr;
import defpackage.ubt;
import defpackage.vbt;
import defpackage.vhe;
import defpackage.zvg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends l {
    public static final int DATA_POINT_UID_FIELD_NUMBER = 1;
    private static final s DEFAULT_INSTANCE;
    private static volatile dpp PARSER;
    private zvg dataPointUid_ = tnr.e;

    static {
        s sVar = new s();
        DEFAULT_INSTANCE = sVar;
        l.n(s.class, sVar);
    }

    public static vbt r() {
        return (vbt) DEFAULT_INSTANCE.c();
    }

    public static s s(byte[] bArr) {
        return (s) l.m(DEFAULT_INSTANCE, bArr);
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (ubt.a[vheVar.ordinal()]) {
            case 1:
                return new s();
            case 2:
                return new vbt(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"dataPointUid_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (s.class) {
                    try {
                        oheVar = PARSER;
                        if (oheVar == null) {
                            oheVar = new ohe();
                            PARSER = oheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return oheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final void p(Iterable iterable) {
        zvg zvgVarK = this.dataPointUid_;
        if (!((g5) zvgVarK).b) {
            zvgVarK = l.k(zvgVarK);
            this.dataPointUid_ = zvgVarK;
        }
        khe.a(iterable, zvgVarK);
    }

    public final zvg q() {
        return this.dataPointUid_;
    }
}
