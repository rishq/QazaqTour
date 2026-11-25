package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ite implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ ote d;

    public /* synthetic */ ite(ycd ycdVar, ote oteVar, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = oteVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        fte fteVar;
        jte jteVar;
        byte b = this.b;
        ote oteVar = this.d;
        ycd ycdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof fte) {
                    fteVar = (fte) continuation;
                    int i = fteVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        fteVar.i = i - Level.ALL_INT;
                    } else {
                        fteVar = new fte(this, continuation);
                    }
                } else {
                    fteVar = new fte(this, continuation);
                }
                Object obj = fteVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = fteVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    hte hteVar = new hte(addVar, oteVar, (byte) 0);
                    fteVar.i = 1;
                    if (ycdVar.collect(hteVar, fteVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                if (continuation instanceof jte) {
                    jteVar = (jte) continuation;
                    int i3 = jteVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        jteVar.i = i3 - Level.ALL_INT;
                    } else {
                        jteVar = new jte(this, continuation);
                    }
                } else {
                    jteVar = new jte(this, continuation);
                }
                Object obj2 = jteVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = jteVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    hte hteVar2 = new hte(addVar, oteVar, b2);
                    jteVar.i = 1;
                    if (ycdVar.collect(hteVar2, jteVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
        }
    }
}
