package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lp5 implements Function1 {
    public final /* synthetic */ byte b;
    public final Function1 c;

    public /* synthetic */ lp5(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        switch (this.b) {
            case 0:
                this.c.invoke(new ulo(((nvp) obj).a));
                return Unit.a;
            case 1:
                y60 y60Var = (y60) obj;
                y60Var.getClass();
                this.c.invoke(Long.valueOf(y60Var.b));
                return Unit.a;
            case 2:
                this.c.invoke(Long.valueOf(((Number) obj).longValue()));
                return Unit.a;
            case 3:
                bqw bqwVar = (bqw) obj;
                synchronized (cqw.c) {
                    j = cqw.e;
                    cqw.e = 1 + j;
                }
                return new f1s(j, bqwVar, this.c);
            case 4:
                Function1 function1 = this.c;
                vmh vmhVar = (vmh) obj;
                vmhVar.getClass();
                return function1.invoke(vmhVar).toString();
            case 5:
                this.c.invoke(new ulo(((nvp) obj).a));
                return Unit.a;
            case 6:
                this.c.invoke(new glo(((nvp) obj).a));
                return Unit.a;
            case 7:
                this.c.invoke(new glo(((nvp) obj).a));
                return Unit.a;
            default:
                this.c.invoke(new glo(((nvp) obj).a));
                return Unit.a;
        }
    }
}
