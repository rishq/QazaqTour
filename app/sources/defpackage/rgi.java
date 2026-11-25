package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rgi {
    public static final ogi a = new ogi();
    public static final qgi b = new qgi();

    public void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) fd10.j(obj, j);
        if (list instanceof a2i) {
            objUnmodifiableList = ((a2i) list).j();
        } else {
            if (ogi.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof f5r) && (list instanceof zvg)) {
                g5 g5Var = (g5) ((zvg) list);
                if (g5Var.b) {
                    g5Var.b = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        fd10.p(obj, j, objUnmodifiableList);
    }

    public abstract void b(Object obj, long j, Object obj2);
}
