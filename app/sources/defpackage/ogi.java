package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ogi extends rgi {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // defpackage.rgi
    public final void b(Object obj, long j, Object obj2) {
        List list;
        List list2;
        List listO;
        List list3 = (List) fd10.j(obj2, j);
        int size = list3.size();
        List list4 = (List) fd10.j(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof a2i) {
                listO = new z1i(size);
            } else {
                listO = ((list4 instanceof f5r) && (list4 instanceof zvg)) ? ((zvg) list4).o(size) : new ArrayList(size);
            }
            fd10.p(obj, j, listO);
            list2 = listO;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                fd10.p(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof rc10) {
                rc10 rc10Var = (rc10) list4;
                z1i z1iVar = new z1i(rc10Var.b.size() + size);
                z1iVar.addAll(rc10Var);
                fd10.p(obj, j, z1iVar);
                list = z1iVar;
            } else {
                boolean z = list4 instanceof f5r;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof zvg;
                    list2 = list4;
                    if (z2) {
                        zvg zvgVar = (zvg) list4;
                        list2 = list4;
                        if (!((g5) zvgVar).b) {
                            zvg zvgVarO = zvgVar.o(list4.size() + size);
                            fd10.p(obj, j, zvgVarO);
                            list2 = zvgVarO;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        fd10.p(obj, j, list3);
    }
}
