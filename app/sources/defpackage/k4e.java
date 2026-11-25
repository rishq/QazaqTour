package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k4e extends m1 {
    public final /* synthetic */ l4e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4e(l4e l4eVar) {
        super(l4eVar.f);
        this.d = l4eVar;
    }

    @Override // defpackage.y210
    public final do4 C() {
        return this.d;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return true;
    }

    @Override // defpackage.h6
    public final Collection a() {
        List listJ;
        l4e l4eVar = this.d;
        int i = l4eVar.i;
        a5e a5eVar = l4eVar.h;
        w4e w4eVar = w4e.d;
        if (Intrinsics.f(a5eVar, w4eVar)) {
            listJ = a.c(l4e.m);
        } else if (Intrinsics.f(a5eVar, x4e.d)) {
            listJ = iz4.j(l4e.n, new jn4(k2x.k, w4eVar.a(i)));
        } else {
            z4e z4eVar = z4e.d;
            if (Intrinsics.f(a5eVar, z4eVar)) {
                listJ = a.c(l4e.m);
            } else {
                if (!Intrinsics.f(a5eVar, y4e.d)) {
                    int i2 = ju.a;
                    k530.f("should not be called");
                    return null;
                }
                listJ = iz4.j(l4e.n, new jn4(k2x.f, z4eVar.a(i)));
            }
        }
        z9l z9lVarH = ((oro) l4eVar.g).h();
        List<jn4> list = listJ;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (jn4 jn4Var : list) {
            x9l x9lVarT = vbh.t(z9lVarH, jn4Var);
            if (x9lVarT == null) {
                ea20.h("Built-in class ", jn4Var, " not found");
                return null;
            }
            List listG0 = CollectionsKt.G0(x9lVarT.f().getParameters().size(), l4eVar.l);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, listG0));
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                arrayList2.add(new d410(((t310) it.next()).H()));
            }
            t210.c.getClass();
            arrayList.add(isg.Y(t210.d, x9lVarT, arrayList2));
        }
        return CollectionsKt.M0(arrayList);
    }

    @Override // defpackage.h6
    public final hct e() {
        return hct.r;
    }

    @Override // defpackage.y210
    public final List getParameters() {
        return this.d.l;
    }

    @Override // defpackage.m1
    /* JADX INFO: renamed from: j */
    public final x9l C() {
        return this.d;
    }

    public final String toString() {
        return this.d.toString();
    }
}
