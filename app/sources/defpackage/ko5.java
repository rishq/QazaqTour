package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ko5 implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Set c;
    public final /* synthetic */ mo5 d;

    public /* synthetic */ ko5(mo5 mo5Var, Set set) {
        this.d = mo5Var;
        this.c = set;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        mo5 mo5Var = this.d;
        Set set = this.c;
        switch (b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                ArrayList<rho> arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (set.contains(((rho) obj2).a())) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (rho rhoVar : arrayList) {
                    arrayList2.add(f9j.I(rhoVar, mo5Var.d.k(), rhoVar.a()));
                }
                mo5Var.e.l((yho) CollectionsKt.z0(arrayList2));
                return Unit.a;
            default:
                ((Throwable) obj).getClass();
                Iterator it = set.iterator();
                boolean z = false;
                Object obj3 = null;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (ipo.E1.contains((qlo) next)) {
                            if (!z) {
                                z = true;
                                obj3 = next;
                            }
                        }
                    } else if (!z) {
                    }
                    obj3 = null;
                }
                qlo qloVar = (qlo) obj3;
                if (qloVar == null) {
                    return null;
                }
                mo5Var.e.m(null, new uho(qloVar));
                return Unit.a;
        }
    }

    public /* synthetic */ ko5(Set set, mo5 mo5Var) {
        this.c = set;
        this.d = mo5Var;
    }
}
