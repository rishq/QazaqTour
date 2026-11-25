package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o1y implements u1y {
    public final LinkedHashMap a = new LinkedHashMap();

    public final synchronized void a(i1y i1yVar) {
        try {
            i1yVar.getClass();
            n1y n1yVar = (n1y) this.a.get(i1yVar);
            this.a.put(i1yVar, new n1y(z1y.RUNNING, n1yVar != null ? n1yVar.b : null, n1yVar != null ? n1yVar.c : 0, n1yVar != null ? n1yVar.d : 0));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized t1y b(i1y i1yVar) {
        z1y z1yVar;
        int i;
        try {
            i1yVar.getClass();
            n1y n1yVar = (n1y) this.a.get(i1yVar);
            z1yVar = z1y.FAILED;
            i = (n1yVar != null ? n1yVar.d : 0) + 1;
            this.a.put(i1yVar, new n1y(z1yVar, null, 0, i));
        } catch (Throwable th) {
            throw th;
        }
        return new t1y(i1yVar, z1yVar, 0, i);
    }

    public final synchronized void c(i1y i1yVar) {
        i1yVar.getClass();
        this.a.put(i1yVar, new n1y(z1y.COMPLETE, null, 0, 0));
    }
}
