package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k0n extends bl20 implements hxa {
    public final /* synthetic */ dl20 c;
    public final ozq d;
    public final xf8 e;
    public final ftg f;
    public final sg8 g;
    public final e6x h;
    public final e6x i;
    public final g1s j;
    public final g1s k;
    public final g1s l;
    public final g1s m;
    public final g1s n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v1, types: [lxm] */
    /* JADX WARN: Type inference failed for: r5v3, types: [lxm] */
    public k0n(ozq ozqVar, xf8 xf8Var, ftg ftgVar, wz2 wz2Var, sg8 sg8Var) {
        ozqVar.getClass();
        xf8Var.getClass();
        wz2Var.getClass();
        sg8Var.getClass();
        ?? r5 = 0;
        Object obj = null;
        this.c = new dl20(null, 3);
        this.d = ozqVar;
        this.e = xf8Var;
        this.f = ftgVar;
        this.g = sg8Var;
        e6x e6xVarO = al6.O(xf8Var.d);
        this.h = e6xVarO;
        e6x e6xVarO2 = al6.O(Boolean.FALSE);
        this.i = e6xVarO2;
        this.j = oo3.U(ut3.g0(e6xVarO2, xf8Var.e, e6xVarO, new xn7(this, r5, (byte) 2)), a930.G(this), i5w.a(3), new e0n(false, xf8Var.a.a(), xf8Var.c, xf8Var.d));
        a0n a0nVar = a0n.d;
        ycd ycdVarB = ozqVar.b(a0nVar, "");
        ri1 ri1Var = ri1.a;
        ri1Var.getClass();
        nfd nfdVar = new nfd(ycdVarB, ri1.g, new e6m(3, (Continuation) r5, (byte) 6));
        mr4 mr4VarG = a930.G(this);
        t4x t4xVarA = i5w.a(3);
        kzq kzqVar = kzq.Apply;
        this.k = oo3.U(nfdVar, mr4VarG, t4xVarA, new d0n((String) ozqVar.a(a0nVar, "", kzqVar), ri1Var.c()));
        this.l = wz2Var.k(a930.G(this));
        g1s g1sVar = sg8Var.b;
        this.m = oo3.U(new rwj(g1sVar, (byte) 8), a930.G(this), i5w.a(3), Boolean.valueOf(g1sVar.b.getValue() == qg8.Bandwidth));
        hg8 hg8Var = hg8.b;
        ubk ubkVar = new ubk(ozqVar.b(hg8Var, ""), (byte) 29);
        mr4 mr4VarG2 = a930.G(this);
        t4x t4xVarA2 = i5w.a(3);
        String str = (String) ozqVar.a(hg8Var, "", kzqVar);
        str.getClass();
        str = str.equals("") ? null : str;
        if (str != null) {
            for (Object obj2 : iz4.j(hxm.c, ixm.c, kxm.c, gxm.c, jxm.c)) {
                if (((lxm) obj2).a.equals(str)) {
                    obj = obj2;
                    break;
                }
            }
            r5 = (lxm) obj;
        }
        this.n = oo3.U(ubkVar, mr4VarG2, t4xVarA2, new f0n(r5));
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
