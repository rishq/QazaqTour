package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class i310 extends s5 {
    public final kuk b;

    public i310(kuk kukVar) {
        this.b = kukVar;
    }

    @Override // defpackage.s5, defpackage.kuk
    public final Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return pgj.P(super.b(cklVar, y3nVar), hbw.q);
    }

    @Override // defpackage.s5, defpackage.kuk
    public final Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return pgj.P(super.d(cklVar, y3nVar), hbw.r);
    }

    @Override // defpackage.s5, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        Collection collectionE = super.e(g69Var, function1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionE) {
            if (((eh8) obj) instanceof cw3) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.s0(pgj.P(arrayList, hbw.s), arrayList2);
    }

    @Override // defpackage.s5
    public final kuk i() {
        return this.b;
    }
}
