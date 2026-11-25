package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jn implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ List c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ jn(q3c q3cVar, List list, boolean z, boolean z2, nsb nsbVar, lxm lxmVar) {
        this.f = q3cVar;
        this.c = list;
        this.d = z;
        this.e = z2;
        this.g = nsbVar;
        this.h = lxmVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        vrb vrbVar;
        byte b = this.b;
        Object obj2 = this.h;
        Object obj3 = this.g;
        List list = this.c;
        Object obj4 = this.f;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj4;
                Function1 function1 = (Function1) obj3;
                Function1 function2 = (Function1) obj2;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                byte b2 = 2;
                if (this.d) {
                    m0i.e(m0iVar, "add_video", null, new gh5(true, 1072454421, new kn(function0, (byte) 0)), 2);
                }
                m0iVar.f(list.size(), new z5(new z9((byte) 10), list, b2), new sk(list, (byte) 1), new gh5(true, 802480018, new ln(list, function1, this.e, function2)));
                return Unit.a;
            default:
                nsb nsbVar = (nsb) obj3;
                lxm lxmVar = (lxm) obj2;
                r3c r3cVar = (r3c) obj;
                r3cVar.getClass();
                ug5 ug5Var = ((q3c) obj4).l;
                list.getClass();
                nsbVar.getClass();
                ug5Var.getClass();
                lxmVar.getClass();
                List list2 = list;
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    vrb vrbVar2 = ((yob) it.next()).n;
                    if (vrbVar2 != null) {
                        arrayList.add(vrbVar2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    l6i l6iVarJ = oie.J((yob) it2.next());
                    if (l6iVarJ != null) {
                        arrayList2.add(l6iVarJ);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : list2) {
                    yob yobVar = (yob) obj5;
                    dpb dpbVar = yobVar.b;
                    if (dpbVar == dpb.TRAIL || (dpbVar == dpb.PARK && (vrbVar = yobVar.n) != null && vrbVar.j.contains(rrb.List))) {
                        arrayList3.add(obj5);
                    }
                }
                return r3c.m(r3cVar, arrayList3, arrayList2, arrayList, nsbVar, false, null, null, this.d, this.e, y9a.b, null, null, null, false, false, lxmVar, false, false, false, null, null, null, null, 33487984);
        }
    }

    public /* synthetic */ jn(boolean z, List list, Function0 function0, Function1 function1, boolean z2, Function1 function2) {
        this.d = z;
        this.c = list;
        this.f = function0;
        this.g = function1;
        this.e = z2;
        this.h = function2;
    }
}
