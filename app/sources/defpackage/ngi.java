package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ngi extends sgi {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(Object obj, long j, int i) {
        List listO;
        List list = (List) gd10.j(obj, j);
        if (list.isEmpty()) {
            if (list instanceof b2i) {
                listO = new x1i(i);
            } else {
                listO = ((list instanceof g5r) && (list instanceof awg)) ? ((awg) list).o(i) : new ArrayList(i);
            }
            gd10.q(obj, j, listO);
            return listO;
        }
        if (c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            gd10.q(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof pc10) {
            pc10 pc10Var = (pc10) list;
            x1i x1iVar = new x1i(pc10Var.size() + i);
            x1iVar.addAll(pc10Var);
            gd10.q(obj, j, x1iVar);
            return x1iVar;
        }
        if ((list instanceof g5r) && (list instanceof awg)) {
            awg awgVar = (awg) list;
            if (!((h5) awgVar).b) {
                awg awgVarO = awgVar.o(list.size() + i);
                gd10.q(obj, j, awgVarO);
                return awgVarO;
            }
        }
        return list;
    }
}
