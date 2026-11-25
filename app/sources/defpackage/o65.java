package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o65 implements ycd {
    public final /* synthetic */ nfd b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ r65 d;

    public o65(nfd nfdVar, boolean z, r65 r65Var) {
        this.b = nfdVar;
        this.c = z;
        this.d = r65Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        l65 l65Var;
        if (continuation instanceof l65) {
            l65Var = (l65) continuation;
            int i = l65Var.i;
            if ((i & Level.ALL_INT) != 0) {
                l65Var.i = i - Level.ALL_INT;
            } else {
                l65Var = new l65(this, continuation);
            }
        } else {
            l65Var = new l65(this, continuation);
        }
        Object obj = l65Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l65Var.i;
        if (i2 == 0) {
            hzg.W(obj);
            n65 n65Var = new n65(addVar, this.c, this.d);
            l65Var.i = 1;
            if (this.b.collect(n65Var, l65Var) == vo6Var) {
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
