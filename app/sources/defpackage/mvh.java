package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mvh extends yuh {
    public final /* synthetic */ pvh b;
    public final /* synthetic */ Function2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mvh(pvh pvhVar, Function2 function2, String str) {
        super(str);
        this.b = pvhVar;
        this.c = function2;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        pvh pvhVar = this.b;
        jvh jvhVar = pvhVar.i;
        jvhVar.b = ookVar.getLayoutDirection();
        jvhVar.c = ookVar.b();
        jvhVar.d = ookVar.u0();
        boolean zH = ookVar.H();
        Function2 function2 = this.c;
        if (zH || pvhVar.b.i == null) {
            pvhVar.e = 0;
            nok nokVar = (nok) function2.invoke(jvhVar, new b96(j));
            return new lvh(nokVar, pvhVar, pvhVar.e, nokVar);
        }
        pvhVar.f = 0;
        nok nokVar2 = (nok) function2.invoke(pvhVar.j, new b96(j));
        return new kvh(nokVar2, pvhVar, pvhVar.f, nokVar2);
    }
}
