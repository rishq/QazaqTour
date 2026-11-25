package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class rhe extends mhe implements r1l {
    public ovc c = ovc.c;
    public boolean d;

    public static ovc f(rhe rheVar) {
        rheVar.c.f();
        rheVar.d = false;
        return rheVar.c;
    }

    public final void g(she sheVar) {
        lkw lkwVar;
        if (!this.d) {
            this.c = this.c.clone();
            this.d = true;
        }
        ovc ovcVar = this.c;
        ovc ovcVar2 = sheVar.b;
        ovcVar.getClass();
        int i = 0;
        while (true) {
            int size = ovcVar2.a.c.size();
            lkwVar = ovcVar2.a;
            if (i >= size) {
                break;
            }
            ovcVar.g((Map.Entry) lkwVar.c.get(i));
            i++;
        }
        Iterator it = lkwVar.c().iterator();
        while (it.hasNext()) {
            ovcVar.g((Map.Entry) it.next());
        }
    }
}
