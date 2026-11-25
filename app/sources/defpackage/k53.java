package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k53 implements ycd {
    public final /* synthetic */ gv6 b;
    public final /* synthetic */ m53 c;
    public final /* synthetic */ els d;
    public final /* synthetic */ els e;
    public final /* synthetic */ els f;
    public final /* synthetic */ float[] g;
    public final /* synthetic */ g53 h;
    public final /* synthetic */ float[] i;

    public k53(gv6 gv6Var, m53 m53Var, els elsVar, els elsVar2, els elsVar3, float[] fArr, g53 g53Var, float[] fArr2) {
        this.b = gv6Var;
        this.c = m53Var;
        this.d = elsVar;
        this.e = elsVar2;
        this.f = elsVar3;
        this.g = fArr;
        this.h = g53Var;
        this.i = fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        h53 h53Var;
        if (continuation instanceof h53) {
            h53Var = (h53) continuation;
            int i = h53Var.i;
            if ((i & Level.ALL_INT) != 0) {
                h53Var.i = i - Level.ALL_INT;
            } else {
                h53Var = new h53(this, continuation);
            }
        } else {
            h53Var = new h53(this, continuation);
        }
        Object obj = h53Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h53Var.i;
        if (i2 == 0) {
            hzg.W(obj);
            j53 j53Var = new j53(addVar, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
            h53Var.i = 1;
            if (this.b.collect(j53Var, h53Var) == vo6Var) {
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
