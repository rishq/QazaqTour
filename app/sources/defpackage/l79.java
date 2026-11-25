package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l79 extends m1 {
    public final bcj d;
    public final /* synthetic */ n79 e;

    /* JADX WARN: Illegal instructions before constructor call */
    public l79(n79 n79Var) {
        this.e = n79Var;
        iu iuVar = n79Var.m;
        super(((b79) iuVar.a).a);
        fcj fcjVar = ((b79) iuVar.a).a;
        f79 f79Var = new f79(n79Var, (byte) 5);
        fcjVar.getClass();
        this.d = new bcj(fcjVar, f79Var);
    }

    @Override // defpackage.y210
    public final do4 C() {
        return this.e;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return true;
    }

    @Override // defpackage.h6
    public final Collection a() {
        String strB;
        evd evdVarA;
        n79 n79Var = this.e;
        flr flrVar = n79Var.f;
        iu iuVar = n79Var.m;
        List listK0 = c8j.k0(flrVar, (p410) iuVar.d);
        ArrayList arrayList = new ArrayList(jz4.q(10, listK0));
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            arrayList.add(((d310) iuVar.h).g((pmr) it.next()));
        }
        ArrayList arrayListS0 = CollectionsKt.s0(arrayList, ((b79) iuVar.a).n.F(n79Var));
        ArrayList<u6n> arrayList2 = new ArrayList();
        Iterator it2 = arrayListS0.iterator();
        while (it2.hasNext()) {
            do4 do4VarC = ((vmh) it2.next()).c0().C();
            u6n u6nVar = do4VarC instanceof u6n ? (u6n) do4VarC : null;
            if (u6nVar != null) {
                arrayList2.add(u6nVar);
            }
        }
        if (!arrayList2.isEmpty()) {
            zta ztaVar = ((b79) iuVar.a).h;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
            for (u6n u6nVar2 : arrayList2) {
                jn4 jn4VarF = y69.f(u6nVar2);
                if (jn4VarF == null || (evdVarA = jn4VarF.a()) == null || (strB = evdVarA.a.a) == null) {
                    strB = u6nVar2.getName().b();
                    strB.getClass();
                }
                arrayList3.add(strB);
            }
            ztaVar.q(n79Var, arrayList3);
        }
        return CollectionsKt.M0(arrayListS0);
    }

    @Override // defpackage.h6
    public final hct e() {
        return hct.r;
    }

    @Override // defpackage.y210
    public final List getParameters() {
        return (List) this.d.invoke();
    }

    @Override // defpackage.m1
    /* JADX INFO: renamed from: j */
    public final x9l C() {
        return this.e;
    }

    public final String toString() {
        String str = this.e.getName().b;
        str.getClass();
        return str;
    }
}
