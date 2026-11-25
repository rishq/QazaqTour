package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u160 extends i060 {
    public final /* synthetic */ Iterator e;
    public final /* synthetic */ pz50 f;

    public u160(Iterator it, pz50 pz50Var) {
        this.e = it;
        this.f = pz50Var;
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
        } while (!this.f.a(next));
        return next;
    }
}
