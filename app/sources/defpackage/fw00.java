package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fw00 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ LinkedHashMap d;

    public /* synthetic */ fw00(Function1 function1, LinkedHashMap linkedHashMap, byte b) {
        this.b = b;
        this.c = function1;
        this.d = linkedHashMap;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        LinkedHashMap linkedHashMap = this.d;
        Function1 function1 = this.c;
        List list = (List) obj;
        switch (b) {
            case 0:
                list.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    yw00 yw00Var = (yw00) linkedHashMap.get((jl4) it.next());
                    if (yw00Var != null) {
                        arrayList.add(yw00Var);
                    }
                }
                function1.invoke(isg.c0(arrayList));
                break;
            default:
                list.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    zw00 zw00Var = (zw00) linkedHashMap.get((jl4) it2.next());
                    if (zw00Var != null) {
                        arrayList2.add(zw00Var);
                    }
                }
                function1.invoke(isg.c0(arrayList2));
                break;
        }
        return Unit.a;
    }
}
