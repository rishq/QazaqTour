package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k79 extends w79 {
    public static final /* synthetic */ int h = 0;
    public final bcj g;

    public k79(n79 n79Var) {
        iu iuVar = n79Var.m;
        flr flrVar = n79Var.f;
        List list = flrVar.r;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (m6d.A.d(((xlr) obj).e).booleanValue()) {
                arrayList.add(obj);
            }
        }
        List list2 = flrVar.s;
        list2.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (m6d.L.d(((emr) obj2).e).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        super(iuVar, arrayList, arrayList2, y9a.b, bw2.j);
        fcj fcjVar = ((b79) iuVar.a).a;
        e6 e6Var = new e6(this, (byte) 18);
        fcjVar.getClass();
        this.g = new bcj(fcjVar, e6Var);
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return (Collection) this.g.invoke();
    }
}
