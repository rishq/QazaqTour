package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ug1 extends a1 {
    public static List m(z66 z66Var) {
        if (!(z66Var instanceof p52)) {
            return z66Var instanceof fsa ? a.c(((fsa) z66Var).c().c()) : y9a.b;
        }
        Iterable iterable = (Iterable) ((p52) z66Var).b();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, m((z66) it.next()));
        }
        return arrayList;
    }
}
