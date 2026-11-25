package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tzo implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ tzo(uhl uhlVar, ArrayList arrayList) {
        this.d = uhlVar;
        this.c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.d;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                idq idqVar = (idq) obj;
                xf1 xf1Var = new xf1(arrayList, (byte) 3);
                idqVar.b = true;
                xf1Var.invoke(idqVar);
                idqVar.b = false;
                uhlVar.getValue();
                break;
            default:
                List list = (List) obj;
                list.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (list.contains(((Pair) obj2).c)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add((q5t) ((Pair) it.next()).b);
                }
                uhlVar.setValue(arrayList3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ tzo(ArrayList arrayList, uhl uhlVar) {
        this.c = arrayList;
        this.d = uhlVar;
    }
}
