package defpackage;

import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jn3 {
    public final ene a;
    public final c9w b;
    public final v2y c;

    public jn3(ene eneVar, c9w c9wVar, g0r g0rVar) {
        eneVar.getClass();
        c9wVar.getClass();
        g0rVar.getClass();
        this.a = eneVar;
        this.b = c9wVar;
        this.c = myh.b(new in3(g0rVar, (byte) 0));
    }

    public static rol a(jn3 jn3Var, ol2 ol2Var, Boolean bool, int i) {
        ezf ezfVar;
        boolean z;
        if ((i & 2) != 0) {
            bool = null;
        }
        jn3Var.getClass();
        ol2Var.getClass();
        boolean zA = ((aq8) jn3Var.c.getValue()).a();
        lxm lxmVarA = jn3Var.a.a();
        lxmVarA.getClass();
        boolean z2 = lxmVarA instanceof kxm;
        if (Intrinsics.f(bool, Boolean.TRUE)) {
            ezfVar = ezf.PostAutoLogin;
        } else if (Intrinsics.f(bool, Boolean.FALSE)) {
            ezfVar = ezf.Default;
        } else {
            if (bool != null) {
                k530.a();
                return null;
            }
            ezfVar = ezf.PostAuth;
        }
        boolean z3 = false;
        if (z2 || ezfVar == ezf.Default) {
            z = false;
        } else {
            c9w c9wVar = jn3Var.b;
            c9wVar.getClass();
            f3r f3rVarC = c9wVar.a.c();
            if (f3rVarC instanceof b3r) {
                if (ol2Var.equals(bl2.INSTANCE) || ol2Var.equals(ml2.INSTANCE)) {
                    z = true;
                }
            } else if (!(f3rVarC instanceof e3r) && !(f3rVarC instanceof d3r) && !(f3rVarC instanceof c3r)) {
                k530.a();
                return null;
            }
            z = false;
        }
        if (z2 && !zA) {
            z3 = true;
        }
        ezfVar.getClass();
        srl srlVar = new srl(z ? v4x.Default : null, ezfVar, z3 ? new rib("satellite", null, null, null, null, null, null) : kib.INSTANCE, true);
        vei veiVarB = a.b();
        veiVarB.add(srlVar);
        return new rol(a.a(veiVarB));
    }
}
