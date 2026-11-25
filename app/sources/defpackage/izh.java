package defpackage;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class izh {
    public final eju a;
    public final dmf b;
    public final nhl c;

    public izh(eju ejuVar, dmf dmfVar) {
        this.a = ejuVar;
        this.b = dmfVar;
        long[] jArr = juu.a;
        this.c = new nhl();
    }

    public final Function2 a(int i, Object obj, Object obj2) {
        nhl nhlVar = this.c;
        hzh hzhVar = (hzh) nhlVar.g(obj);
        byte b = 1;
        if (hzhVar != null && hzhVar.c == i && Intrinsics.f(hzhVar.b, obj2)) {
            gh5 gh5Var = hzhVar.d;
            if (gh5Var != null) {
                return gh5Var;
            }
            gh5 gh5Var2 = new gh5(true, 818252804, new jd9(hzhVar.e, hzhVar, b));
            hzhVar.d = gh5Var2;
            return gh5Var2;
        }
        hzh hzhVar2 = new hzh(this, i, obj, obj2);
        nhlVar.l(obj, hzhVar2);
        gh5 gh5Var3 = hzhVar2.d;
        if (gh5Var3 != null) {
            return gh5Var3;
        }
        gh5 gh5Var4 = new gh5(true, 818252804, new jd9(this, hzhVar2, b));
        hzhVar2.d = gh5Var4;
        return gh5Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        hzh hzhVar = (hzh) this.c.g(obj);
        if (hzhVar != null) {
            return hzhVar.b;
        }
        jzh jzhVar = (jzh) this.b.invoke();
        int iD = jzhVar.d(obj);
        if (iD != -1) {
            return jzhVar.c(iD);
        }
        return null;
    }
}
