package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rhx extends luk {
    public final z9l b;
    public final evd c;

    public rhx(z9l z9lVar, evd evdVar) {
        z9lVar.getClass();
        evdVar.getClass();
        this.b = z9lVar;
        this.c = evdVar;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        nv5 nv5Var = g69.c;
        if (!g69Var.a(nv5.v())) {
            return y9a.b;
        }
        evd evdVar = this.c;
        if (evdVar.a.c() && g69Var.b().contains(d69.a)) {
            return y9a.b;
        }
        z9l z9lVar = this.b;
        Collection collectionJ = z9lVar.j(evdVar, function1);
        ArrayList arrayList = new ArrayList(collectionJ.size());
        Iterator it = collectionJ.iterator();
        while (it.hasNext()) {
            ckl cklVarG = ((evd) it.next()).a.g();
            if (((Boolean) function1.invoke(cklVarG)).booleanValue()) {
                l1i l1iVar = null;
                if (!cklVarG.c) {
                    l1i l1iVarI = z9lVar.I(evdVar.a(cklVarG));
                    if (!((Boolean) bb20.V(l1iVarI.h, l1i.j[1])).booleanValue()) {
                        l1iVar = l1iVarI;
                    }
                }
                if (l1iVar != null) {
                    arrayList.add(l1iVar);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set f() {
        return jaa.b;
    }

    public final String toString() {
        return "subpackages of " + this.c + " from " + this.b;
    }
}
