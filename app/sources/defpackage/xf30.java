package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xf30 extends unh implements Function1 {
    public final /* synthetic */ tg30 h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;
    public final /* synthetic */ Function1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf30(tg30 tg30Var, long j, long j2, Function1 function1) {
        super(1);
        this.h = tg30Var;
        this.i = j;
        this.j = j2;
        this.k = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        tg30 tg30Var = this.h;
        dl30 dl30Var = tg30Var.u;
        ArrayList arrayList = tg30Var.v;
        dl30.f(dl30Var, "fileManager.copyFiles completed with result: " + str, null, 62);
        long j = this.j;
        long j2 = this.i;
        Function1 function1 = this.k;
        if (str == null) {
            dl30 dl30Var2 = tg30Var.u;
            StringBuilder sbP = fbu.p(j2, "startTime: ", ", stopTime: ");
            sbP.append(j);
            dl30.i(dl30Var2, "File copy failed - result is null", null, sbP.toString(), null, 58);
            function1.invoke(new uh30(new IllegalStateException("File copy failed")));
        } else {
            rg30.f.h(ni30.RECORDING_COMPLETE);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                long j3 = ((vh30) obj2).a;
                if (j2 <= j3 && j3 <= j) {
                    arrayList2.add(obj2);
                }
            }
            dl30.f(dl30Var, d6e.l("Filtered events: ", arrayList2.size(), arrayList.size(), " out of "), null, 62);
            try {
                tg30Var.r(str, arrayList2, new ht3(function1, (byte) 5));
            } catch (Exception e) {
                int size = arrayList2.size();
                String message = e.getMessage();
                StringBuilder sbS = u.s(size, "Directory: ", str, ", Events: ", ", Error: ");
                sbS.append(message);
                dl30.g(dl30Var, "Error in encoding process", null, sbS.toString(), 26);
                function1.invoke(new uh30(e));
            }
        }
        return Unit.a;
    }
}
