package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y79 extends w79 {
    public final nro g;
    public final bmr h;
    public final String i;
    public final evd j;

    public y79(nro nroVar, bmr bmrVar, dkl dklVar, mb3 mb3Var, tch tchVar, b79 b79Var, String str, Function0 function0) {
        bmrVar.getClass();
        dklVar.getClass();
        mb3Var.getClass();
        b79Var.getClass();
        vmr vmrVar = bmrVar.h;
        vmrVar.getClass();
        p410 p410Var = new p410(vmrVar);
        of20 of20Var = of20.b;
        cnr cnrVar = bmrVar.i;
        cnrVar.getClass();
        iu iuVar = new iu(b79Var, dklVar, nroVar, p410Var, bty.a(cnrVar), mb3Var, tchVar, null, y9a.b);
        List list = bmrVar.e;
        list.getClass();
        List list2 = bmrVar.f;
        list2.getClass();
        List list3 = bmrVar.g;
        list3.getClass();
        super(iuVar, list, list2, list3, function0);
        this.g = nroVar;
        this.h = bmrVar;
        this.i = str;
        this.j = ((oro) nroVar).g;
    }

    @Override // defpackage.w79, defpackage.luk, defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        doy.b(((b79) this.b.a).i, y3nVar, this.g, cklVar);
        return super.c(cklVar, y3nVar);
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        Collection collectionI = i(g69Var, function1, y3n.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterable = ((b79) this.b.a).k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((en4) it.next()).b(this.j));
        }
        return CollectionsKt.s0(collectionI, arrayList);
    }

    @Override // defpackage.w79
    public final jn4 l(ckl cklVar) {
        cklVar.getClass();
        return new jn4(this.j, cklVar);
    }

    @Override // defpackage.w79
    public final Set n() {
        return jaa.b;
    }

    @Override // defpackage.w79
    public final Set o() {
        return jaa.b;
    }

    @Override // defpackage.w79
    public final Set p() {
        return jaa.b;
    }

    @Override // defpackage.w79
    public final boolean q(ckl cklVar) {
        cklVar.getClass();
        if (m().contains(cklVar)) {
            return true;
        }
        Iterable iterable = ((b79) this.b.a).k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((en4) it.next()).c(this.j, cklVar)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.i;
    }

    @Override // defpackage.w79
    public final void h(ArrayList arrayList, Function1 function1) {
    }
}
