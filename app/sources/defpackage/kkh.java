package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kkh implements ckh {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList(0);
    public final ArrayList d;

    public kkh() {
        q2l.a.getClass();
        List listA = p2l.a();
        ArrayList arrayList = new ArrayList(jz4.q(10, listA));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((mch) ((q2l) it.next())).getClass();
            arrayList.add(new sch());
        }
        this.d = arrayList;
    }

    @Override // defpackage.ckh
    public final ArrayList a() {
        return this.b;
    }

    @Override // defpackage.ckh
    public final ArrayList b() {
        return this.c;
    }

    @Override // defpackage.ckh
    public final ArrayList c() {
        return this.a;
    }
}
