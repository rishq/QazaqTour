package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface ycl {
    default int a(azg azgVar, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new xn8((znk) list2.get(i3), bzg.Max, fzg.Width, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new qzg(azgVar, azgVar.getLayoutDirection()), arrayList2, e96.b(0, 0, 0, i, 7)).getWidth();
    }

    nok b(ook ookVar, List list, long j);

    default int c(azg azgVar, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new xn8((znk) list2.get(i3), bzg.Min, fzg.Width, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new qzg(azgVar, azgVar.getLayoutDirection()), arrayList2, e96.b(0, 0, 0, i, 7)).getWidth();
    }

    default int d(azg azgVar, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new xn8((znk) list2.get(i3), bzg.Max, fzg.Height, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new qzg(azgVar, azgVar.getLayoutDirection()), arrayList2, e96.b(0, i, 0, 0, 13)).d();
    }

    default int e(azg azgVar, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new xn8((znk) list2.get(i3), bzg.Min, fzg.Height, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new qzg(azgVar, azgVar.getLayoutDirection()), arrayList2, e96.b(0, i, 0, 0, 13)).d();
    }
}
