package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class es5 extends c2 {
    public final ArrayList a;
    public final sr5 b;
    public final boolean c;

    public es5(ArrayList arrayList, sr5 sr5Var, boolean z) {
        this.a = new ArrayList(arrayList);
        this.b = sr5Var;
        this.c = z;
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

    public final String c() {
        for (c2 c2Var : this.a) {
            if (c2Var instanceof is5) {
                return (String) q0z.b(((is5) c2Var).a).d();
            }
        }
        return null;
    }
}
