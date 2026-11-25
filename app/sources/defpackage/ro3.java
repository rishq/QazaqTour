package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ro3 implements en4 {
    public final fcj a;
    public final z9l b;

    public ro3(fcj fcjVar, aal aalVar) {
        aalVar.getClass();
        this.a = fcjVar;
        this.b = aalVar;
    }

    @Override // defpackage.en4
    public final x9l a(jn4 jn4Var) {
        jn4Var.getClass();
        if (!jn4Var.c && !jn4Var.g()) {
            String str = jn4Var.b.a.a;
            if (StringsKt.L(str, "Function", false)) {
                evd evdVar = jn4Var.a;
                c5e c5eVar = c5e.b;
                b5e b5eVarA = c0f.D().a(evdVar, str);
                if (b5eVarA != null) {
                    a5e a5eVarB = b5eVarA.b();
                    int iA = b5eVarA.a();
                    List list = (List) bb20.V(this.b.I(evdVar).g, l1i.j[0]);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof yo3) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    if (CollectionsKt.firstOrNull(arrayList2) == null) {
                        return new l4e(this.a, (yo3) CollectionsKt.U(arrayList), a5eVarB, iA);
                    }
                    rbc.f();
                }
            }
        }
        return null;
    }

    @Override // defpackage.en4
    public final Collection b(evd evdVar) {
        evdVar.getClass();
        return jaa.b;
    }

    @Override // defpackage.en4
    public final boolean c(evd evdVar, ckl cklVar) {
        evdVar.getClass();
        cklVar.getClass();
        String strB = cklVar.b();
        strB.getClass();
        if (c.t(strB, "Function", false) || c.t(strB, "KFunction", false) || c.t(strB, "SuspendFunction", false) || c.t(strB, "KSuspendFunction", false)) {
            c5e c5eVar = c5e.b;
            if (c0f.D().a(evdVar, strB) != null) {
                return true;
            }
        }
        return false;
    }
}
