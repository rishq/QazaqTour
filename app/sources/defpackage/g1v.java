package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class g1v {
    public final ArrayList a;

    public g1v(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final void a(long j, pb2 pb2Var, ri6 ri6Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((g1v) it.next()).a(j, pb2Var, ri6Var);
        }
    }
}
