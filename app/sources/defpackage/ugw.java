package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ugw implements d66 {
    public final /* synthetic */ wgw a;

    public ugw(wgw wgwVar) {
        this.a = wgwVar;
    }

    @Override // defpackage.d66
    public final void a(boolean z) {
        ArrayList arrayList;
        ta20.w();
        synchronized (this.a) {
            arrayList = new ArrayList((HashSet) this.a.e);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d66) it.next()).a(z);
        }
    }
}
