package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class l1d implements zg1 {
    public final zg1 b;
    public final x79 c;

    public l1d(zg1 zg1Var, x79 x79Var) {
        this.b = zg1Var;
        this.c = x79Var;
    }

    @Override // defpackage.zg1
    public final hg1 B0(evd evdVar) {
        evdVar.getClass();
        if (((Boolean) this.c.invoke(evdVar)).booleanValue()) {
            return this.b.B0(evdVar);
        }
        return null;
    }

    @Override // defpackage.zg1
    public final boolean isEmpty() {
        zg1 zg1Var = this.b;
        if ((zg1Var instanceof Collection) && ((Collection) zg1Var).isEmpty()) {
            return false;
        }
        Iterator it = zg1Var.iterator();
        while (it.hasNext()) {
            evd evdVarE = ((hg1) it.next()).e();
            if (evdVarE != null && ((Boolean) this.c.invoke(evdVarE)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.b) {
            evd evdVarE = ((hg1) obj).e();
            if (evdVarE != null && ((Boolean) this.c.invoke(evdVarE)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    @Override // defpackage.zg1
    public final boolean u0(evd evdVar) {
        evdVar.getClass();
        if (((Boolean) this.c.invoke(evdVar)).booleanValue()) {
            return this.b.u0(evdVar);
        }
        return false;
    }
}
