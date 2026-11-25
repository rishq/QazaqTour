package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.g5;
import defpackage.gzr;
import defpackage.h88;
import defpackage.khe;
import defpackage.l88;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.tnr;
import defpackage.vhe;
import defpackage.zvg;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends l {
    private static final d DEFAULT_INSTANCE;
    private static volatile dpp PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private zvg values_ = tnr.e;

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        l.n(d.class, dVar);
    }

    public static d q() {
        return DEFAULT_INSTANCE;
    }

    public static l88 r() {
        return (l88) DEFAULT_INSTANCE.c();
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (h88.a[vheVar.ordinal()]) {
            case 1:
                return new d();
            case 2:
                return new l88(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", i.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (d.class) {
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

    public final void p(ArrayList arrayList) {
        zvg zvgVarK = this.values_;
        if (!((g5) zvgVarK).b) {
            zvgVarK = l.k(zvgVarK);
            this.values_ = zvgVarK;
        }
        khe.a(arrayList, zvgVarK);
    }
}
