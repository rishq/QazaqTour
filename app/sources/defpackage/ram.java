package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ram implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t6m c;

    public /* synthetic */ ram(t6m t6mVar, byte b) {
        this.b = b;
        this.c = t6mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        t6m t6mVar = this.c;
        switch (b) {
            case 0:
                ((qn10) obj).getClass();
                ((s6m) t6mVar).c();
                return Unit.a;
            default:
                h1m h1mVar = (h1m) obj;
                h1mVar.getClass();
                int i = gbm.a[h1mVar.ordinal()];
                if (i == 1) {
                    ((s6m) t6mVar).e.B6(txl.b);
                } else if (i == 2) {
                    ((s6m) t6mVar).e.B6(new gzl(cm0.NavigatorScreen));
                } else if (i == 3) {
                    ((s6m) t6mVar).f();
                } else if (i == 4) {
                    ((s6m) t6mVar).e.B6(pyl.b);
                } else {
                    if (i != 5) {
                        k530.a();
                        return null;
                    }
                    ((s6m) t6mVar).e.B6(oyl.b);
                }
                return Unit.a;
        }
    }
}
