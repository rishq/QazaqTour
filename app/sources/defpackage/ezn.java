package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ezn implements ycd {
    public final /* synthetic */ ycd b;
    public final /* synthetic */ boolean c;

    public ezn(ycd ycdVar, boolean z) {
        this.b = ycdVar;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        bzn bznVar;
        if (continuation instanceof bzn) {
            bznVar = (bzn) continuation;
            int i = bznVar.i;
            if ((i & Level.ALL_INT) != 0) {
                bznVar.i = i - Level.ALL_INT;
            } else {
                bznVar = new bzn(this, continuation);
            }
        } else {
            bznVar = new bzn(this, continuation);
        }
        Object obj = bznVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bznVar.i;
        if (i2 == 0) {
            hzg.W(obj);
            dzn dznVar = new dzn(addVar, this.c);
            bznVar.i = 1;
            if (this.b.collect(dznVar, bznVar) == vo6Var) {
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
    }
}
