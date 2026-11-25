package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class wf1 {
    public static final vf1 a = new vf1("");

    public static final List a(vf1 vf1Var, int i, int i2, ij ijVar) {
        List list;
        if (i == i2 || (list = vf1Var.b) == null) {
            return null;
        }
        int i3 = 0;
        if (i == 0 && i2 >= vf1Var.c.length()) {
            if (ijVar == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i3 < size) {
                Object obj = list.get(i3);
                if (((Boolean) ijVar.invoke(((uf1) obj).a)).booleanValue()) {
                    arrayList.add(obj);
                }
                i3++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        while (i3 < size2) {
            uf1 uf1Var = (uf1) list.get(i3);
            if (ijVar != null ? ((Boolean) ijVar.invoke(uf1Var.a)).booleanValue() : true) {
                int i4 = uf1Var.b;
                int i5 = uf1Var.c;
                if (b(i, i2, i4, i5)) {
                    arrayList2.add(new uf1(ixr.d(uf1Var.b, i, i2) - i, ixr.d(i5, i, i2) - i, (rf1) uf1Var.a, uf1Var.d));
                }
            }
            i3++;
        }
        return arrayList2;
    }

    public static final boolean b(int i, int i2, int i3, int i4) {
        return ((i < i4) & (i3 < i2)) | (((i == i2) | (i3 == i4)) & (i == i3));
    }
}
