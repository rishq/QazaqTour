package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lsn implements Function1 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ to6 c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ e1i e;

    public /* synthetic */ lsn(to6 to6Var, Function1 function1, e1i e1iVar) {
        this.c = to6Var;
        this.d = function1;
        this.e = e1iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        e1i e1iVar = this.e;
        Function1 function1 = this.d;
        to6 to6Var = this.c;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                l.getClass();
                function1.invoke(l);
                ln1.f0(to6Var, null, null, new psn(e1iVar, null, (byte) 0), 3);
                break;
            default:
                p8l p8lVar = (p8l) obj;
                p8lVar.getClass();
                if (p8lVar instanceof l8l) {
                    ln1.f0(to6Var, null, null, new mf10(e1iVar, continuation, (byte) 1), 3);
                }
                function1.invoke(p8lVar);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ lsn(Function1 function1, to6 to6Var, e1i e1iVar) {
        this.d = function1;
        this.c = to6Var;
        this.e = e1iVar;
    }
}
