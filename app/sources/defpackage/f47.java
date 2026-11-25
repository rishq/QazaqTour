package defpackage;

import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$Production;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f47 extends bl20 implements hxa {
    public final /* synthetic */ dl20 c;
    public final s9 d;
    public final q5l e;
    public final thc f;
    public final hm2 g;
    public final pv5 h;
    public final pl40 i;
    public final fa j;
    public final hm2 k;
    public final xs4 l;
    public final aa m;
    public final bte n;
    public final to6 o;
    public final g1s p;
    public final g1s q;
    public final e6x r;
    public final g1s s;

    public f47(s9 s9Var, v9 v9Var, hoe hoeVar, j6b j6bVar, q5l q5lVar, thc thcVar, hm2 hm2Var, pv5 pv5Var, pl40 pl40Var, fa faVar, hm2 hm2Var2, xs4 xs4Var, aa aaVar, bte bteVar, to6 to6Var) {
        s9Var.getClass();
        hoeVar.getClass();
        j6bVar.getClass();
        thcVar.getClass();
        faVar.getClass();
        bteVar.getClass();
        to6Var.getClass();
        Continuation continuation = null;
        this.c = new dl20(null, 3);
        this.d = s9Var;
        this.e = q5lVar;
        this.f = thcVar;
        this.g = hm2Var;
        this.h = pv5Var;
        this.i = pl40Var;
        this.j = faVar;
        this.k = hm2Var2;
        this.l = xs4Var;
        this.m = aaVar;
        this.n = bteVar;
        this.o = to6Var;
        a9 a9Var = new a9(v9Var.a(), this, (byte) 20);
        mr4 mr4VarG = a930.G(this);
        t4x t4xVar = new t4x(0L, Long.MAX_VALUE);
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        this.p = oo3.U(a9Var, mr4VarG, t4xVar, new n37(ws10Var.i().a, hvo.N(ws10Var)));
        ppa ppaVar = ppa.h;
        this.q = oo3.U(new nfd(new k0(j6bVar.g(ppaVar), (byte) 24), ued.c(hoeVar.a.g(ppaVar), new v8(continuation, (Object) hoeVar, (byte) 26)), new mm(3, continuation, (byte) 1)), a930.G(this), new t4x(0L, Long.MAX_VALUE), new m37(false, B6()));
        e6x e6xVarO = al6.O(null);
        this.r = e6xVarO;
        this.s = oo3.s(e6xVarO);
    }

    public final ArrayList B6() {
        ws10 ws10Var = this.d.a.k;
        ws10Var.getClass();
        List<String> listC = ws10Var.c();
        ArrayList arrayList = new ArrayList();
        for (String str : listC) {
            bge.Companion.getClass();
            bge bgeVarA = see.a(str);
            if (bgeVarA != null) {
                arrayList.add(bgeVarA);
            }
        }
        return arrayList;
    }

    public final void C6(y37 y37Var) {
        Continuation continuation = null;
        if (y37Var instanceof w37) {
            ln1.f0(a930.G(this), null, null, new ka4(((w37) y37Var).a, (Object) this, continuation, (byte) 2), 3);
            return;
        }
        if (y37Var instanceof t37) {
            t37 t37Var = (t37) y37Var;
            ln1.f0(a930.G(this), null, null, new a47(t37Var.a, (Object) this, (Object) t37Var.b, continuation, (byte) 0), 3);
            return;
        }
        boolean z = y37Var instanceof v37;
        to6 to6Var = this.o;
        if (z) {
            v37 v37Var = (v37) y37Var;
            ln1.f0(to6Var, null, null, new t36((Object) this, (Object) v37Var.a, (Object) v37Var.b, continuation, (byte) 3), 3);
            return;
        }
        if (y37Var instanceof q37) {
            Properties properties = ((q37) y37Var).a;
            vei veiVarB = a.b();
            String property = properties.getProperty("TEST_PLUS_USER_EMAIL");
            String property2 = properties.getProperty("TEST_PLUS_USER_PASSWORD");
            if (property != null && property2 != null) {
                veiVarB.add(new tz00(mnx.INSTANCE, property, property2));
            }
            String property3 = properties.getProperty("TEST_FREE_USER_EMAIL");
            String property4 = properties.getProperty("TEST_FREE_USER_PASSWORD");
            if (property3 != null && property4 != null) {
                veiVarB.add(new tz00(jnx.INSTANCE, property3, property4));
            }
            String property5 = properties.getProperty("TEST_PEAK_USER_EMAIL");
            String property6 = properties.getProperty("TEST_PEAK_USER_PASSWORD");
            if (property5 != null && property6 != null) {
                veiVarB.add(new tz00(lnx.INSTANCE, property5, property6));
            }
            vei veiVarA = a.a(veiVarB);
            if (veiVarA.isEmpty()) {
                return;
            }
            o37 o37Var = new o37(veiVarA);
            e6x e6xVar = this.r;
            e6xVar.getClass();
            e6xVar.m(null, o37Var);
            return;
        }
        boolean z2 = y37Var instanceof u37;
        byte b = 29;
        dl20 dl20Var = this.c;
        if (z2) {
            onx onxVar = ((u37) y37Var).a;
            if (!Intrinsics.f(((n37) this.p.b.getValue()).a, onxVar)) {
                ln1.f0(a930.G(this), null, null, new l26((Object) this, (Object) onxVar, continuation, (byte) 20), 3);
                return;
            }
            dl20Var.getClass();
            z37 z37Var = new z37("User is already ".concat(sao.N(onxVar)));
            qxa qxaVar = dl20Var.c;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(z37Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, z37Var, continuation, b), 3);
            return;
        }
        byte b2 = 18;
        if (!y37Var.equals(r37.a)) {
            if (y37Var.equals(s37.a)) {
                ln1.f0(to6Var, null, null, new or(this, continuation, b2), 3);
                return;
            }
            if (!y37Var.equals(x37.a)) {
                k530.a();
                return;
            }
            m930 m930Var = this.k.j;
            ct10 ct10VarI = m930Var.i();
            if (ct10VarI != null) {
                bt10 bt10VarX0 = ct10.x0(ct10VarI);
                bt10VarX0.k();
                ((ct10) bt10VarX0.c).z0("void");
                m930Var.n((ct10) bt10VarX0.i());
                return;
            }
            return;
        }
        if (Intrinsics.f(ri1.a.c(), NetworkEnvironment$Production.INSTANCE)) {
            dl20Var.getClass();
            z37 z37Var2 = new z37("Cannot delete account on production.");
            qxa qxaVar2 = dl20Var.c;
            if (qxaVar2 != null) {
                ((p8b) qxaVar2).b(z37Var2);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, z37Var2, continuation, b), 3);
            return;
        }
        if (this.m.a()) {
            p37 p37Var = new p37(this, (byte) 0);
            xs4 xs4Var = this.l;
            xs4Var.getClass();
            ln1.f0((to6) xs4Var.c, null, null, new ym7(xs4Var, p37Var, continuation, b2), 3);
            return;
        }
        dl20Var.getClass();
        z37 z37Var3 = new z37("Not logged in cannot delete account.");
        qxa qxaVar3 = dl20Var.c;
        if (qxaVar3 != null) {
            ((p8b) qxaVar3).b(z37Var3);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, z37Var3, continuation, b), 3);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
