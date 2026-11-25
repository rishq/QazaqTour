package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pl4 {
    public final LinkedHashMap a;

    public pl4() {
        this.a = new LinkedHashMap();
    }

    public void a(ol4 ol4Var) {
        long[] jArr = ol4Var.e;
        if (jArr.length > 0) {
            Long lValueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.a;
            if (linkedHashMap.containsKey(lValueOf)) {
                return;
            }
            linkedHashMap.put(Long.valueOf(ol4Var.e[0]), ol4Var);
        }
    }

    public ol4 b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ol4 ol4Var : this.a.values()) {
            arrayList.add(ol4Var.b);
            arrayList2.add(ol4Var.c);
            arrayList3.add(ol4Var.d);
            arrayList4.add(ol4Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += (long) iArr2.length;
        }
        int i = (int) length;
        ln1.s(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i));
        int[] iArr3 = new int[i];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return new ol4(iArr3, lwi.P((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), lwi.P((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), lwi.P((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public void c(String str, wl60 wl60Var) {
        av50.a(wl60Var, "provider");
        this.a.put(str, wl60Var);
    }

    public void d(String str, wl60 wl60Var) {
        c(str, wl60Var);
    }

    public ul60 e() {
        return new ul60(this.a);
    }

    public pl4(int i) {
        this.a = zu50.b(i);
    }
}
