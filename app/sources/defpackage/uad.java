package defpackage;

import com.alltrails.shared.flexmap.android.models.FlexMapPadding$Dp;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uad extends bl20 implements m8d, lad {
    public static final long s;
    public static final /* synthetic */ int t = 0;
    public final /* synthetic */ v9d c;
    public final /* synthetic */ r9d d;
    public final /* synthetic */ w9d e;
    public final /* synthetic */ w9d f;
    public final /* synthetic */ jad g;
    public final /* synthetic */ bad h;
    public final /* synthetic */ gw7 i;
    public final /* synthetic */ lbd j;
    public final spu k;
    public final yif l;
    public final anc m;
    public final jhk n;
    public final g7 o;
    public final cik p;
    public final Set q;
    public final LinkedHashMap r;

    static {
        vu9 vu9Var = wu9.c;
        s = bb20.G0(30, cv9.SECONDS);
    }

    public uad(spu spuVar, aa aaVar, yif yifVar, anc ancVar, jhk jhkVar, g7 g7Var, cik cikVar, ofy ofyVar, of8 of8Var, ez6 ez6Var, w9d w9dVar, bad badVar, r9d r9dVar, w9d w9dVar2, w9d w9dVar3, jad jadVar, w9d w9dVar4, lbd lbdVar, gw7 gw7Var) {
        vie vieVarU;
        e6x e6xVar = badVar.e;
        spuVar.getClass();
        yifVar.getClass();
        jhkVar.getClass();
        ofyVar.getClass();
        this.c = new v9d();
        this.d = r9dVar;
        this.e = w9dVar2;
        this.f = w9dVar;
        this.g = jadVar;
        this.h = badVar;
        this.i = gw7Var;
        this.j = lbdVar;
        this.k = spuVar;
        this.l = yifVar;
        this.m = ancVar;
        this.n = jhkVar;
        this.o = g7Var;
        this.p = cikVar;
        boolean z = false;
        z = false;
        byte b = 1;
        byte b2 = 2;
        this.q = w52.a0(new m8d[]{r9dVar, w9dVar2, w9dVar3, w9dVar, jadVar, badVar, w9dVar4});
        this.r = new LinkedHashMap();
        zt9 zt9Var = spuVar.b;
        FlexMapPadding$Dp flexMapPadding$Dp = (FlexMapPadding$Dp) zt9Var.h("FlexMap.padding");
        if (flexMapPadding$Dp != null) {
            J4(new f8d(flexMapPadding$Dp));
        }
        Double d = (Double) zt9Var.h("FlexMap.zoom_level");
        if (d != null) {
            J4(new g8d(d.doubleValue()));
        }
        rc4 rc4Var = (rc4) zt9Var.h("FlexMap.center_point");
        rc4 rc4Var2 = rc4Var == null ? qc4.b : rc4Var;
        Continuation continuation = null;
        if (rc4Var2 instanceof pc4) {
            vieVarU = wgj.U(((pc4) rc4Var2).b);
        } else {
            if (!(rc4Var2 instanceof qc4)) {
                k530.a();
                throw null;
            }
            vieVarU = ancVar.u();
        }
        if (vieVarU != null) {
            J4(new b8d(vieVarU));
        }
        uq50.O(new ced(j740.v(of8Var.a()), new oad(this, continuation, z ? (byte) 1 : (byte) 0), b2), a930.G(this));
        uq50.O(new ced(j740.v(ez6Var.a()), new oad(this, continuation, b), b2), a930.G(this));
        mr4 mr4VarG = a930.G(this);
        G6(mr4VarG, r9dVar.c, new iqc(b2));
        G6(mr4VarG, w9dVar2.c, new iqc((byte) 3));
        G6(mr4VarG, w9dVar3.c, new iqc((byte) 4));
        G6(mr4VarG, w9dVar.c, new iqc((byte) 5));
        G6(mr4VarG, jadVar.c, new iqc((byte) 6));
        G6(mr4VarG, e6xVar, new iqc((byte) 7));
        G6(mr4VarG, w9dVar4.c, new iqc((byte) 8));
        i43 i43Var = ((l4k) e6xVar.getValue()).a;
        if (i43Var != null && (i43Var == i43.IgnPlan || i43Var == i43.IgnScan25 || i43Var == i43.OsGreatBritain)) {
            z = true;
        }
        J4(new j8d(z));
    }

    @Override // defpackage.bl20
    public final void A6() {
        B6();
    }

    public final void B6() {
        mr4 mr4VarG = a930.G(this);
        gw7 gw7Var = this.i;
        gw7Var.getClass();
        gw7.e(gw7Var, mr4VarG, null);
    }

    public final void C6(kl0 kl0Var) {
        kl0Var.getClass();
        lbd lbdVar = this.j;
        lbdVar.getClass();
        lbdVar.a.b(new p0k(null, null, kl0Var, 11));
        ln1.f0(a930.G(this), null, null, new qad(this, null, (byte) 0), 3);
    }

    public final void D6(l8i l8iVar, String str) {
        l8iVar.getClass();
        jhk jhkVar = this.n;
        jhkVar.getClass();
        Continuation continuation = null;
        ln1.f0(vbh.B(l8iVar.getLifecycle()), null, null, new ed1(l8iVar, jhkVar, str, continuation, (byte) 9), 3);
        uq50.O(new ced(new gvb(jhkVar.f, (byte) 18), new qad(this, continuation, (byte) 1), (byte) 2), vbh.B(l8iVar.getLifecycle()));
    }

    public final void E6(boolean z, boolean z2) {
        ln1.f0(a930.G(this), null, null, new tad(this, z, z2, (Continuation) null), 3);
    }

    public final void F6(String str, boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = this.r;
        if (!z) {
            if (z2) {
                linkedHashMap.remove(str);
            }
        } else {
            Integer num = (Integer) linkedHashMap.get(str);
            int iIntValue = num != null ? 1 + num.intValue() : 1;
            linkedHashMap.put(str, Integer.valueOf(iIntValue));
            ln1.f0(a930.G(this), null, null, new x72((Object) this, (Object) str, iIntValue, (Continuation) null, (byte) 6), 3);
        }
    }

    public final m7h G6(mr4 mr4Var, c6x c6xVar, Function2 function2) {
        c6xVar.getClass();
        v9d v9dVar = this.c;
        v9dVar.getClass();
        return uq50.O(new qm(c6xVar, v9dVar, function2, (byte) 4), mr4Var);
    }

    @Override // defpackage.m8d
    public final void J4(l7d l7dVar) {
        l7dVar.getClass();
        boolean z = l7dVar instanceof www;
        Set set = this.q;
        if (!z) {
            boolean z2 = l7dVar instanceof k8d;
            jad jadVar = this.g;
            if (z2) {
                k8d k8dVar = (k8d) l7dVar;
                String str = k8dVar.a;
                F6(str, k8dVar.b, ((p7k) jadVar.c.getValue()).c.contains(str));
            } else if (l7dVar instanceof j8d) {
                F6("baseLayer.ign", ((j8d) l7dVar).a, ((p7k) jadVar.c.getValue()).c.contains("baseLayer.ign"));
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((m8d) it.next()).J4(l7dVar);
            }
            return;
        }
        www wwwVar = (www) l7dVar;
        if (wwwVar instanceof z7d) {
            C6(((z7d) l7dVar).a);
        } else if (wwwVar instanceof y7d) {
            if (((y7d) l7dVar).a == x7d.Compass) {
                hd5 hd5Var = new hd5();
                lbd lbdVar = this.j;
                lbdVar.getClass();
                lbdVar.a.b(hd5Var);
            }
        } else if (wwwVar.equals(q7d.a)) {
            J4(new y7d(x7d.Compass));
        } else {
            byte b = 6;
            byte b2 = 3;
            byte b3 = 0;
            z = false;
            boolean z3 = false;
            byte b4 = 1;
            Continuation continuation = null;
            if (wwwVar.equals(s7d.a)) {
                boolean z4 = ((gtj) this.f.c.getValue()).e;
                cik cikVar = this.p;
                if (!z4) {
                    mr4 mr4VarG = a930.G(this);
                    nad nadVar = new nad(this, b);
                    cikVar.getClass();
                    ln1.f0(mr4VarG, null, null, new v3k(cikVar, nadVar, continuation, b), 3);
                }
                mr4 mr4VarG2 = a930.G(this);
                byte b5 = 7;
                nad nadVar2 = new nad(this, b5);
                cikVar.getClass();
                byte b6 = 8;
                ln1.f0(mr4VarG2, null, null, new v3k(cikVar, nadVar2, continuation, b6), 3);
                mr4 mr4VarG3 = a930.G(this);
                nad nadVar3 = new nad(this, b6);
                byte b7 = 4;
                ln1.f0(mr4VarG3, null, null, new v3k(cikVar, nadVar3, continuation, b7), 3);
                ln1.f0(a930.G(this), null, null, new v3k((Object) cikVar, (Object) new nad(this, b3), continuation, (byte) 11), 3);
                ln1.f0(a930.G(this), null, null, new v3k((Object) cikVar, (Object) new nad(this, b4), continuation, (byte) 9), 3);
                ln1.f0(a930.G(this), null, null, new v3k((Object) cikVar, (Object) new nad(this, (byte) 2), continuation, (byte) 10), 3);
                byte b8 = 5;
                ln1.f0(a930.G(this), null, null, new v3k(cikVar, new nad(this, b2), continuation, b8), 3);
                ln1.f0(a930.G(this), null, null, new v3k((Object) cikVar, (Object) new nad(this, b7), continuation, (byte) 12), 3);
                ln1.f0(a930.G(this), null, null, new v3k(cikVar, new nad(this, b8), continuation, b5), 3);
            } else if (wwwVar instanceof t7d) {
                ln1.f0(a930.G(this), null, null, new z1c(this, continuation, b), 3);
            } else if (wwwVar instanceof p7d) {
                ln1.f0(a930.G(this), null, null, new ck30(this, ((p7d) l7dVar).a, continuation, b4), 3);
            } else if (wwwVar.equals(v7d.a)) {
                E6(true, false);
            } else if (wwwVar instanceof c8d) {
                c8d c8dVar = (c8d) l7dVar;
                C6(c8dVar.b);
                String str2 = c8dVar.a;
                i43.Companion.getClass();
                i43 i43VarA = g43.a(str2);
                if (i43VarA != null && (i43VarA == i43.IgnPlan || i43VarA == i43.IgnScan25 || i43VarA == i43.OsGreatBritain)) {
                    z3 = true;
                }
                J4(new j8d(z3));
            } else if (wwwVar instanceof a7d) {
                qt8 qt8Var = ((a7d) l7dVar).a.e;
                boolean z5 = (qt8Var != null ? qt8Var.a : 0.0d) > 0.0d;
                qt8 qt8Var2 = ((irj) this.d.c.getValue()).e;
                if (z5 != ((qt8Var2 != null ? qt8Var2.a : 0.0d) > 0.0d ? (byte) 1 : (byte) 0)) {
                    E6(z5, true);
                }
            } else if (wwwVar instanceof j7d) {
                E6(true, true);
            } else {
                if (!wwwVar.equals(o7d.a)) {
                    k530.a();
                    return;
                }
                E6(false, false);
            }
        }
        if (l7dVar instanceof y6d) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            ((m8d) it2.next()).J4(l7dVar);
        }
    }

    @Override // defpackage.lad
    public final c6x p4() {
        return this.g.c;
    }

    @Override // defpackage.lad
    public final ycd x() {
        return this.g.g;
    }
}
