package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dtx {
    public final ArrayList a;

    public dtx(itx... itxVarArr) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Collections.addAll(arrayList, itxVarArr);
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(arrayList, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public final void a(itx itxVar) {
        this.a.add(itxVar);
    }

    public final List c(List list) {
        kcx kcxVar;
        kcx kcxVar2;
        kcx kcxVar3;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        int size = list.size();
        ArrayList arrayList = this.a;
        if (size != arrayList.size()) {
            return null;
        }
        int size2 = arrayList.size();
        ArrayList<int[]> arrayList2 = new ArrayList();
        b(arrayList2, size2, new int[size2], 0);
        itx[] itxVarArr = new itx[list.size()];
        for (int[] iArr : arrayList2) {
            boolean z = true;
            for (int i = 0; i < arrayList.size(); i++) {
                if (iArr[i] < list.size()) {
                    itx itxVar = (itx) arrayList.get(i);
                    itx itxVar2 = (itx) list.get(iArr[i]);
                    itxVar.getClass();
                    itxVar2.getClass();
                    z &= itxVar2.b.getId() <= itxVar.b.getId() && itxVar2.a == itxVar.a && ((kcxVar = itxVar.c) == (kcxVar2 = kcx.DEFAULT) || (kcxVar3 = itxVar2.c) == kcxVar2 || kcxVar3 == kcxVar);
                    if (!z) {
                        break;
                    }
                    itxVarArr[iArr[i]] = (itx) arrayList.get(i);
                }
            }
            if (z) {
                return Arrays.asList(itxVarArr);
            }
        }
        return null;
    }

    public dtx() {
        this.a = new ArrayList();
    }
}
