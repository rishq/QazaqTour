package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class git implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ myr d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ nyr f;

    public /* synthetic */ git(Function0 function0, myr myrVar, Function1 function1, nyr nyrVar) {
        this.c = function0;
        this.d = myrVar;
        this.e = function1;
        this.f = nyrVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        nyr nyrVar = this.f;
        Function1 function1 = this.e;
        myr myrVar = this.d;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                function0.invoke();
                Integer num2 = nyrVar.b;
                if (num2 != null && iIntValue == num2.intValue()) {
                    num = null;
                }
                myrVar.c.I4(new yyq(myrVar, num, (byte) 6));
                function1.invoke(new jkt(num));
                break;
            default:
                List list = (List) obj;
                list.getClass();
                function0.invoke();
                myrVar.C6(list);
                ArrayList arrayListR = jz4.r(nyrVar.c.values());
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : arrayListR) {
                    ggz ggzVar = (ggz) obj2;
                    List list2 = list;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((jl4) it.next()).a);
                    }
                    if (arrayList2.contains(ggzVar.getName())) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((ggz) it2.next()).getUid());
                }
                function1.invoke(new kkt(arrayList3));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ git(Function0 function0, nyr nyrVar, myr myrVar, Function1 function1) {
        this.c = function0;
        this.f = nyrVar;
        this.d = myrVar;
        this.e = function1;
    }
}
