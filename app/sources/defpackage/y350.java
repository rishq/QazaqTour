package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y350 {
    public static final g250 a = new g250();
    public static final s250 b = new s250();

    public void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) xo50.g(j, obj);
        if (list instanceof k150) {
            objUnmodifiableList = ((k150) list).c();
        } else {
            if (g250.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof lc50) && (list instanceof ay40)) {
                l240 l240Var = (l240) ((ay40) list);
                boolean z = l240Var.b;
                if (z && z) {
                    l240Var.b = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        xo50.i(obj, j, objUnmodifiableList);
    }

    public abstract void b(Object obj, long j, Object obj2);
}
