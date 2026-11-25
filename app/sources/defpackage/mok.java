package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface mok {
    default int a(azg azgVar, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new xn8((znk) list.get(i2), bzg.Max, fzg.Width, b));
        }
        return b(new qzg(azgVar, azgVar.getLayoutDirection()), arrayList, e96.b(0, 0, 0, i, 7)).getWidth();
    }

    nok b(ook ookVar, List list, long j);

    default int c(azg azgVar, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new xn8((znk) list.get(i2), bzg.Min, fzg.Width, b));
        }
        return b(new qzg(azgVar, azgVar.getLayoutDirection()), arrayList, e96.b(0, 0, 0, i, 7)).getWidth();
    }

    default int d(azg azgVar, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new xn8((znk) list.get(i2), bzg.Max, fzg.Height, b));
        }
        return b(new qzg(azgVar, azgVar.getLayoutDirection()), arrayList, e96.b(0, i, 0, 0, 13)).d();
    }

    default int e(azg azgVar, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new xn8((znk) list.get(i2), bzg.Min, fzg.Height, b));
        }
        return b(new qzg(azgVar, azgVar.getLayoutDirection()), arrayList, e96.b(0, i, 0, 0, 13)).d();
    }
}
