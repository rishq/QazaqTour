package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o260 extends i060 {
    public final Iterator e;
    public final /* synthetic */ Set f;
    public final /* synthetic */ Set g;

    public o260(Set set, Set set2) {
        this.f = set;
        this.g = set2;
        this.e = set.iterator();
    }

    @Override // defpackage.i060
    public final Object b() {
        Object next;
        do {
            Iterator it = this.e;
            if (!it.hasNext()) {
                this.d = (byte) 3;
                return null;
            }
            next = it.next();
        } while (!this.g.contains(next));
        return next;
    }
}
