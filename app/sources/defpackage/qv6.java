package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qv6 implements ycd {
    public final /* synthetic */ t23 b;
    public final /* synthetic */ els c;
    public final /* synthetic */ els d;
    public final /* synthetic */ x930 e;
    public final /* synthetic */ els f;
    public final /* synthetic */ zks g;

    public qv6(t23 t23Var, els elsVar, els elsVar2, x930 x930Var, els elsVar3, zks zksVar) {
        this.b = t23Var;
        this.c = elsVar;
        this.d = elsVar2;
        this.e = x930Var;
        this.f = elsVar3;
        this.g = zksVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        nv6 nv6Var;
        if (continuation instanceof nv6) {
            nv6Var = (nv6) continuation;
            int i = nv6Var.i;
            if ((i & Level.ALL_INT) != 0) {
                nv6Var.i = i - Level.ALL_INT;
            } else {
                nv6Var = new nv6(this, continuation);
            }
        } else {
            nv6Var = new nv6(this, continuation);
        }
        Object obj = nv6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nv6Var.i;
        if (i2 == 0) {
            hzg.W(obj);
            pv6 pv6Var = new pv6(addVar, this.c, this.d, this.e, this.f, this.g);
            nv6Var.i = 1;
            if (this.b.collect(pv6Var, nv6Var) == vo6Var) {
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
