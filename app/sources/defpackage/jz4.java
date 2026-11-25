package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class jz4 extends iz4 {
    public static int q(int i, Iterable iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    public static ArrayList r(Iterable iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, (Iterable) it.next());
        }
        return arrayList;
    }

    public static Pair s(ArrayList arrayList) {
        int iQ = q(10, arrayList);
        ArrayList arrayList2 = new ArrayList(iQ);
        ArrayList arrayList3 = new ArrayList(iQ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList2.add(pair.b);
            arrayList3.add(pair.c);
        }
        return new Pair(arrayList2, arrayList3);
    }
}
