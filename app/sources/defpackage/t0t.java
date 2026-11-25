package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t0t implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1s c;
    public final /* synthetic */ dl d;

    public /* synthetic */ t0t(g1s g1sVar, dl dlVar, byte b) {
        this.b = b;
        this.c = g1sVar;
        this.d = dlVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        q0t q0tVar;
        w0t w0tVar;
        byte b = this.b;
        dl dlVar = this.d;
        g1s g1sVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof q0t) {
                    q0tVar = (q0t) continuation;
                    int i = q0tVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        q0tVar.i = i - Level.ALL_INT;
                    } else {
                        q0tVar = new q0t(this, continuation);
                    }
                } else {
                    q0tVar = new q0t(this, continuation);
                }
                Object obj = q0tVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = q0tVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    s0t s0tVar = new s0t(addVar, dlVar, (byte) 0);
                    q0tVar.i = 1;
                    if (g1sVar.b.collect(s0tVar, q0tVar) == vo6Var) {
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
                if (continuation instanceof w0t) {
                    w0tVar = (w0t) continuation;
                    int i3 = w0tVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        w0tVar.i = i3 - Level.ALL_INT;
                    } else {
                        w0tVar = new w0t(this, continuation);
                    }
                } else {
                    w0tVar = new w0t(this, continuation);
                }
                Object obj2 = w0tVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = w0tVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    s0t s0tVar2 = new s0t(addVar, dlVar, (byte) 1);
                    w0tVar.i = 1;
                    if (g1sVar.b.collect(s0tVar2, w0tVar) == vo6Var2) {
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
