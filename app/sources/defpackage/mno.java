package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mno implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ List c;
    public final /* synthetic */ ipo d;

    public /* synthetic */ mno(ipo ipoVar, List list) {
        this.d = ipoVar;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ipo ipoVar = this.d;
        List list = this.c;
        switch (b) {
            case 0:
                ArrayList<rho> arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    if (list.contains(((rho) obj2).a())) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (rho rhoVar : arrayList) {
                    arrayList2.add(f9j.I(rhoVar, ipoVar.e.k(), rhoVar.a()));
                }
                List list2 = ipo.E1;
                ipoVar.B6(arrayList2);
                break;
            default:
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list) {
                    if (ipo.E1.contains((qlo) obj3)) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    tfg tfgVarG = isg.G(new uho((qlo) it.next()));
                    List list3 = ipo.E1;
                    ipoVar.B6(tfgVarG);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mno(List list, ipo ipoVar) {
        this.c = list;
        this.d = ipoVar;
    }
}
