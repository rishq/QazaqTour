package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ds5 extends c2 {
    public final ArrayList a;

    public ds5(ArrayList arrayList) {
        this.a = new ArrayList(arrayList);
    }

    @Override // defpackage.c2
    public final Collection b() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((c2) it.next()).b());
        }
        return arrayList;
    }

    public final lxy c() {
        lxy lxyVar;
        for (c2 c2Var : this.a) {
            if ((c2Var instanceof js5) && ((lxyVar = ((js5) c2Var).a) == q0z.j || lxyVar == q0z.e || lxyVar == q0z.d)) {
                return lxyVar;
            }
        }
        return null;
    }
}
