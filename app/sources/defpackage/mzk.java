package defpackage;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mzk {
    public final Runnable a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    public mzk(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(g0l g0lVar) {
        this.b.remove(g0lVar);
        lzk lzkVar = (lzk) this.c.remove(g0lVar);
        if (lzkVar != null) {
            lzkVar.a.c(lzkVar.b);
            lzkVar.b = null;
        }
        this.a.run();
    }
}
