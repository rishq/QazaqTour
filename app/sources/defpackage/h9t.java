package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h9t {
    public final ioe a;
    public final r2r b;
    public final r2r c;

    public h9t(ioe ioeVar) {
        ioeVar.getClass();
        this.a = ioeVar;
        o2r o2rVar = y2r.Companion;
        this.b = o2r.b(o2rVar, "com.qazaqtour.peak.int", "rei-member-discount-37");
        this.c = o2r.b(o2rVar, ioeVar.a(false), "rei-member-discount-30");
    }

    public final wrs a(rkx rkxVar) {
        rkxVar.getClass();
        smx smxVar = rkxVar.h;
        nnx nnxVar = rkxVar.b;
        int i = g9t.a[smxVar.ordinal()];
        if (i != 1) {
            r2r r2rVar = this.b;
            r2r r2rVar2 = this.c;
            if (i == 2) {
                if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                    r2rVar = r2rVar2;
                } else if (!Intrinsics.f(nnxVar, lnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                return new srs(r2rVar);
            }
            if (i != 3) {
                k530.a();
                return null;
            }
            if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                r2rVar = r2rVar2;
            } else if (!Intrinsics.f(nnxVar, lnx.INSTANCE)) {
                k530.a();
                return null;
            }
            return new vrs(r2rVar);
        }
        String str = rkxVar.e;
        if (str == null) {
            k530.l("Current Android sub missing productId");
            return null;
        }
        o2r o2rVar = y2r.Companion;
        String str2 = rkxVar.g;
        onx.Companion.getClass();
        String str3 = "rei-member-discount-30";
        if (inx.f(nnxVar) && Intrinsics.f(str2, "rei-member-discount-30")) {
            str3 = "rei-member-discount-30-b";
        } else {
            lnx lnxVar = lnx.INSTANCE;
            if (nnxVar.equals(lnxVar) && Intrinsics.f(str2, "rei-member-discount-37")) {
                str3 = "rei-member-discount-37-b";
            } else if (!nnxVar.equals(mnx.INSTANCE)) {
                if (!nnxVar.equals(lnxVar)) {
                    k530.a();
                    return null;
                }
                str3 = "rei-member-discount-37";
            }
        }
        return new ors(o2r.b(o2rVar, str, str3));
    }

    public final wrs b(rkx rkxVar) {
        rkxVar.getClass();
        nnx nnxVar = rkxVar.b;
        if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
            return null;
        }
        if (!Intrinsics.f(nnxVar, mnx.INSTANCE)) {
            k530.a();
            return null;
        }
        int i = g9t.a[rkxVar.h.ordinal()];
        r2r r2rVar = this.b;
        if (i == 1) {
            return new ors(r2rVar);
        }
        if (i == 2) {
            return new srs(r2rVar);
        }
        if (i == 3) {
            return new vrs(r2rVar);
        }
        k530.a();
        return null;
    }
}
