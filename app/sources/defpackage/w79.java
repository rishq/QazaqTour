package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w79 extends luk {
    public static final /* synthetic */ dgh[] f = {new lkr(w79.class, "classNames", "getClassNames$org_jetbrains_kotlin_deserialization()Ljava/util/Set;", 0), new lkr(w79.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0)};
    public final iu b;
    public final v79 c;
    public final bcj d;
    public final acj e;

    public w79(iu iuVar, List list, List list2, List list3, Function0 function0) {
        iuVar.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.b = iuVar;
        b79 b79Var = (b79) iuVar.a;
        b79Var.c.getClass();
        this.c = new v79(this, list, list2, list3);
        fcj fcjVar = b79Var.a;
        kk6 kk6Var = new kk6(function0, (byte) 1);
        fcjVar.getClass();
        this.d = new bcj(fcjVar, kk6Var);
        fcj fcjVar2 = b79Var.a;
        e6 e6Var = new e6(this, (byte) 20);
        fcjVar2.getClass();
        this.e = new acj(fcjVar2, e6Var);
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set a() {
        return (Set) bb20.V(this.c.g, v79.j[0]);
    }

    @Override // defpackage.luk, defpackage.kuk
    public Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        v79 v79Var = this.c;
        v79Var.getClass();
        return !((Set) bb20.V(v79Var.g, v79.j[0])).contains(cklVar) ? y9a.b : (Collection) v79Var.d.invoke(cklVar);
    }

    @Override // defpackage.luk, defpackage.kuk
    public do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        if (!q(cklVar)) {
            v79 v79Var = this.c;
            if (!v79Var.c.keySet().contains(cklVar)) {
                return null;
            }
            v79Var.getClass();
            return (b89) v79Var.f.invoke(cklVar);
        }
        b79 b79Var = (b79) this.b.a;
        jn4 jn4VarL = l(cklVar);
        jn4VarL.getClass();
        hn4 hn4Var = b79Var.t;
        Set set = hn4.c;
        return hn4Var.a(jn4VarL, null);
    }

    @Override // defpackage.luk, defpackage.kuk
    public Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        v79 v79Var = this.c;
        v79Var.getClass();
        return !((Set) bb20.V(v79Var.h, v79.j[1])).contains(cklVar) ? y9a.b : (Collection) v79Var.e.invoke(cklVar);
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set f() {
        dgh dghVar = f[1];
        acj acjVar = this.e;
        acjVar.getClass();
        dghVar.getClass();
        return (Set) acjVar.invoke();
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set g() {
        return (Set) bb20.V(this.c.h, v79.j[1]);
    }

    public final Collection i(g69 g69Var, Function1 function1, y3n y3nVar) {
        g69Var.getClass();
        y3nVar.getClass();
        ArrayList arrayList = new ArrayList(0);
        nv5 nv5Var = g69.c;
        if (g69Var.a(nv5.w())) {
            h(arrayList, function1);
        }
        v79 v79Var = this.c;
        v79Var.getClass();
        bcj bcjVar = v79Var.g;
        bcj bcjVar2 = v79Var.h;
        gp6 gp6Var = gp6.f;
        if (g69Var.a(nv5.y())) {
            Set<ckl> set = (Set) bb20.V(bcjVar2, v79.j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (ckl cklVar : set) {
                if (((Boolean) function1.invoke(cklVar)).booleanValue()) {
                    cklVar.getClass();
                    arrayList2.addAll(!((Set) bb20.V(bcjVar2, v79.j[1])).contains(cklVar) ? y9a.b : (Collection) v79Var.e.invoke(cklVar));
                }
            }
            nz4.u(gp6Var, arrayList2);
            arrayList.addAll(arrayList2);
        }
        nv5 nv5Var2 = g69.c;
        if (g69Var.a(nv5.s())) {
            Set<ckl> set2 = (Set) bb20.V(bcjVar, v79.j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (ckl cklVar2 : set2) {
                if (((Boolean) function1.invoke(cklVar2)).booleanValue()) {
                    cklVar2.getClass();
                    arrayList3.addAll(!((Set) bb20.V(bcjVar, v79.j[0])).contains(cklVar2) ? y9a.b : (Collection) v79Var.d.invoke(cklVar2));
                }
            }
            nz4.u(gp6Var, arrayList3);
            arrayList.addAll(arrayList3);
        }
        nv5 nv5Var3 = g69.c;
        if (g69Var.a(nv5.o())) {
            for (ckl cklVar3 : m()) {
                if (((Boolean) function1.invoke(cklVar3)).booleanValue()) {
                    b79 b79Var = (b79) this.b.a;
                    jn4 jn4VarL = l(cklVar3);
                    jn4VarL.getClass();
                    hn4 hn4Var = b79Var.t;
                    Set set3 = hn4.c;
                    x9l x9lVarA = hn4Var.a(jn4VarL, null);
                    if (x9lVarA != null) {
                        arrayList.add(x9lVarA);
                    }
                }
            }
        }
        nv5 nv5Var4 = g69.c;
        if (g69Var.a(nv5.x())) {
            for (ckl cklVar4 : v79Var.c.keySet()) {
                if (((Boolean) function1.invoke(cklVar4)).booleanValue()) {
                    v79Var.getClass();
                    cklVar4.getClass();
                    b89 b89Var = (b89) v79Var.f.invoke(cklVar4);
                    if (b89Var != null) {
                        arrayList.add(b89Var);
                    }
                }
            }
        }
        return a930.w(arrayList);
    }

    public jn4 l(ckl cklVar) {
        cklVar.getClass();
        int i = ju.a;
        throw new IllegalStateException("should not be called");
    }

    public final Set m() {
        return (Set) bb20.V(this.d, f[0]);
    }

    public Set n() {
        return jaa.b;
    }

    public Set o() {
        return jaa.b;
    }

    public Set p() {
        return jaa.b;
    }

    public boolean q(ckl cklVar) {
        cklVar.getClass();
        return m().contains(cklVar);
    }

    public boolean r(a89 a89Var) {
        return true;
    }

    public void h(ArrayList arrayList, Function1 function1) {
    }

    public void j(ckl cklVar, ArrayList arrayList) {
    }

    public void k(ckl cklVar, ArrayList arrayList) {
    }
}
