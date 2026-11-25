package bo.p000app;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends j3 {
    public c(List<b2> list) {
        super(list);
    }

    @Override // bo.p000app.b2
    public boolean a(s2 s2Var) {
        Iterator<b2> it = this.b.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!it.next().a(s2Var)) {
                return false;
            }
            z = true;
        }
        return z;
    }
}
