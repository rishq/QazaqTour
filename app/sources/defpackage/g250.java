package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g250 extends y350 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // defpackage.y350
    public final void b(Object obj, long j, Object obj2) {
        List list;
        List list2;
        List listM;
        List list3 = (List) xo50.g(j, obj2);
        int size = list3.size();
        List list4 = (List) xo50.g(j, obj);
        if (list4.isEmpty()) {
            if (list4 instanceof k150) {
                listM = new v050(size);
            } else {
                listM = ((list4 instanceof lc50) && (list4 instanceof ay40)) ? ((ay40) list4).m(size) : new ArrayList(size);
            }
            xo50.i(obj, j, listM);
            list2 = listM;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                xo50.i(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof jn50) {
                jn50 jn50Var = (jn50) list4;
                v050 v050Var = new v050(jn50Var.size() + size);
                v050Var.addAll(v050Var.c.size(), jn50Var);
                xo50.i(obj, j, v050Var);
                list = v050Var;
            } else {
                boolean z = list4 instanceof lc50;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof ay40;
                    list2 = list4;
                    if (z2) {
                        ay40 ay40Var = (ay40) list4;
                        list2 = list4;
                        if (!((l240) ay40Var).b) {
                            ay40 ay40VarM = ay40Var.m(list4.size() + size);
                            xo50.i(obj, j, ay40VarM);
                            list2 = ay40VarM;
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
        xo50.i(obj, j, list3);
    }
}
