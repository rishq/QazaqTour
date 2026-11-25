package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jp20 {
    public static le8 a(List list, int i, le8 le8Var) {
        list.getClass();
        if (list.isEmpty()) {
            return le8Var instanceof ke8 ? ke8.a((ke8) le8Var, null, i, 1) : he8.a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new je8(chj.J(((ql00) it.next()).a), null, false));
        }
        return new ke8(ixr.d(i, 0, arrayList.size() - 1), isg.c0(arrayList));
    }
}
