package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class sgi {
    public static final ngi a = new ngi();
    public static final pgi b = new pgi();

    public void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) gd10.j(obj, j);
        if (list instanceof b2i) {
            objUnmodifiableList = ((b2i) list).j();
        } else {
            if (ngi.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof g5r) && (list instanceof awg)) {
                h5 h5Var = (h5) ((awg) list);
                boolean z = h5Var.b;
                if (z && z) {
                    h5Var.b = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        gd10.q(obj, j, objUnmodifiableList);
    }

    public void b(Object obj, long j, Object obj2) {
        List list = (List) gd10.j(obj2, j);
        List listD = ngi.d(obj, j, list.size());
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        gd10.q(obj, j, list);
    }

    public List c(long j, Object obj) {
        return ngi.d(obj, j, 10);
    }
}
