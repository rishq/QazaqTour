package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class odd implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ acr c;

    public /* synthetic */ odd(acr acrVar, byte b) {
        this.b = b;
        this.c = acrVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ndd nddVar;
        rdd rddVar;
        byte b = this.b;
        acr acrVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof ndd) {
                    nddVar = (ndd) continuation;
                    int i = nddVar.j;
                    if ((i & Level.ALL_INT) != 0) {
                        nddVar.j = i - Level.ALL_INT;
                    } else {
                        nddVar = new ndd(this, continuation);
                    }
                } else {
                    nddVar = new ndd(this, continuation);
                }
                Object obj2 = nddVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = nddVar.j;
                if (i2 == 0) {
                    hzg.W(obj2);
                    if (obj == null) {
                        obj = o41.c;
                    }
                    nddVar.j = 1;
                    if (acrVar.send(obj, nddVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            default:
                if (continuation instanceof rdd) {
                    rddVar = (rdd) continuation;
                    int i3 = rddVar.j;
                    if ((i3 & Level.ALL_INT) != 0) {
                        rddVar.j = i3 - Level.ALL_INT;
                    } else {
                        rddVar = new rdd(this, continuation);
                    }
                } else {
                    rddVar = new rdd(this, continuation);
                }
                Object obj3 = rddVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = rddVar.j;
                if (i4 == 0) {
                    hzg.W(obj3);
                    if (obj == null) {
                        obj = o41.c;
                    }
                    rddVar.j = 1;
                    if (acrVar.send(obj, rddVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
