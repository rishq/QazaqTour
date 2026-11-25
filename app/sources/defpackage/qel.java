package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qel implements zej {
    public final ArrayList b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    public qel(ArrayList arrayList) {
        this.b = arrayList;
    }

    public static qel a(ArrayList arrayList) {
        return new qel(new ArrayList(arrayList));
    }

    @Override // defpackage.zej
    public final void e1(ri6 ri6Var, j1v j1vVar) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((zej) it.next()).e1(ri6Var, j1vVar);
        }
    }

    @Override // defpackage.zej
    public final se5 forceFlush() {
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((zej) it.next()).forceFlush());
        }
        return se5.c(arrayList2);
    }

    @Override // defpackage.zej
    public final se5 shutdown() {
        if (this.c.getAndSet(true)) {
            return se5.e;
        }
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((zej) it.next()).shutdown());
        }
        return se5.c(arrayList2);
    }
}
