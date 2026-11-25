package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.g5;
import defpackage.gzr;
import defpackage.khe;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.s7t;
import defpackage.tnr;
import defpackage.u7t;
import defpackage.vhe;
import defpackage.zvg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends l {
    public static final int DATA_POINT_FIELD_NUMBER = 1;
    private static final r DEFAULT_INSTANCE;
    private static volatile dpp PARSER;
    private zvg dataPoint_ = tnr.e;

    static {
        r rVar = new r();
        DEFAULT_INSTANCE = rVar;
        l.n(r.class, rVar);
    }

    public static u7t r() {
        return (u7t) DEFAULT_INSTANCE.c();
    }

    public static r s(byte[] bArr) {
        return (r) l.m(DEFAULT_INSTANCE, bArr);
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (s7t.a[vheVar.ordinal()]) {
            case 1:
                return new r();
            case 2:
                return new u7t(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"dataPoint_", e.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (r.class) {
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
        zvg zvgVarK = this.dataPoint_;
        if (!((g5) zvgVarK).b) {
            zvgVarK = l.k(zvgVarK);
            this.dataPoint_ = zvgVarK;
        }
        khe.a(iterable, zvgVarK);
    }

    public final zvg q() {
        return this.dataPoint_;
    }
}
