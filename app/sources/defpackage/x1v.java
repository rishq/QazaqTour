package defpackage;

import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x1v {
    public static final w1v b = new w1v(0, dpb.PLACE, 12);
    public static final caz c;
    public final ofy a;

    static {
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {fb20.r};
        dazVar.getClass();
        c = new caz("SearchAnalyticsLogger", nfyVarArr);
    }

    public x1v(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    public static void d(x1v x1vVar, String str) {
        es0 es0Var = es0.ExploreListView;
        x1vVar.getClass();
        es0Var.getClass();
        ofy ofyVar = x1vVar.a;
        caz cazVar = c;
        ofyVar.f(cazVar);
        try {
            new laz(ofyVar, cazVar).a(new tz0(new z5v(str != null ? a.c(str) : null, es0Var)));
            ofyVar.c(cazVar);
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }

    public final void a(es0 es0Var) throws Exception {
        es0Var.getClass();
        c("", es0Var, ks0.Nearby, null, b, null, null);
    }

    public final void b(String str, es0 es0Var, ks0 ks0Var, int i, yob yobVar, String str2, List list, String str3) throws Exception {
        y60 y60Var;
        es0Var.getClass();
        ks0Var.getClass();
        ysb ysbVar = yobVar.d;
        c(str, es0Var, ks0Var, str2, new w1v(i, yobVar.b, (ysbVar == null || (y60Var = ysbVar.c) == null) ? null : Long.valueOf(y60Var.b), yobVar.e), list, str3);
    }

    public final void c(String str, es0 es0Var, ks0 ks0Var, String str2, w1v w1vVar, List list, String str3) throws Exception {
        up0 up0Var;
        es0Var.getClass();
        ks0Var.getClass();
        w1vVar.getClass();
        ofy ofyVar = this.a;
        caz cazVar = c;
        ofyVar.f(cazVar);
        try {
            laz lazVar = new laz(ofyVar, cazVar);
            long j = w1vVar.a;
            dpb dpbVar = w1vVar.b;
            up0 up0Var2 = null;
            cs0 cs0VarK0 = dpbVar != null ? lwi.k0(dpbVar) : null;
            long length = str != null ? str.length() : 0L;
            qy0 qy0Var = qy0.Unknown;
            veb vebVar = w1vVar.d;
            if (vebVar != null) {
                cpb cpbVar = vebVar.h;
                int i = cpbVar == null ? -1 : c4v.b[cpbVar.ordinal()];
                if (i != 1) {
                    up0Var = i != 2 ? up0.Unknown : up0.Water;
                } else {
                    up0Var = up0.Peak;
                }
                up0Var2 = up0Var;
            }
            lazVar.a(new tz0(new v4v(list, Long.valueOf(j), str2, cs0VarK0, es0Var, up0Var2, Long.valueOf(length), str3, qy0Var, ks0Var, 4800)));
            ofyVar.c(cazVar);
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }
}
