package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pro implements qro {
    public final ArrayList a;

    public pro(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.qro
    public final boolean a(evd evdVar) {
        evdVar.getClass();
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.f(((oro) ((nro) it.next())).g, evdVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.qro
    public final List b(evd evdVar) {
        evdVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            if (Intrinsics.f(((oro) ((nro) obj)).g, evdVar)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.qro
    public final void c(evd evdVar, ArrayList arrayList) {
        evdVar.getClass();
        for (Object obj : this.a) {
            if (Intrinsics.f(((oro) ((nro) obj)).g, evdVar)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // defpackage.qro
    public final Collection j(evd evdVar, Function1 function1) {
        evdVar.getClass();
        return zlv.r(new p1d(zlv.o(new rz4(this.a, (byte) 0), mxn.k), true, new yk5(evdVar, (byte) 1)));
    }
}
