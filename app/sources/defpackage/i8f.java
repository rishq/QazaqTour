package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i8f implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k8f c;

    public /* synthetic */ i8f(k8f k8fVar, byte b) {
        this.b = b;
        this.c = k8fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        wt0 wt0Var;
        byte b = this.b;
        k8f k8fVar = this.c;
        switch (b) {
            case 0:
                oup oupVar = (oup) obj;
                oupVar.getClass();
                Function2 function2 = (Function2) k8fVar.g.h;
                ybx ybxVar = oupVar.a;
                ybxVar.getClass();
                int i = zbx.a[ybxVar.ordinal()];
                if (i == 1) {
                    wt0Var = wt0.Past;
                } else if (i == 2) {
                    wt0Var = wt0.Current;
                } else {
                    if (i != 3) {
                        k530.a();
                        return null;
                    }
                    wt0Var = wt0.Future;
                }
                function2.invoke(wt0Var, Boolean.valueOf(oupVar.c));
                return Unit.a;
            case 1:
                ((Function1) k8fVar.g.d).invoke((q30) obj);
                return Unit.a;
            default:
                ((Function1) k8fVar.g.e).invoke((q30) obj);
                return Unit.a;
        }
    }
}
