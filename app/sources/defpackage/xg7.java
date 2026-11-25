package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xg7 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ s6w d;

    public /* synthetic */ xg7(add addVar, s6w s6wVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = s6wVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        wg7 wg7Var;
        g6w g6wVar;
        byte b = this.b;
        s6w s6wVar = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof wg7) {
                    wg7Var = (wg7) continuation;
                    int i = wg7Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        wg7Var.i = i - Level.ALL_INT;
                    } else {
                        wg7Var = new wg7(this, continuation);
                    }
                } else {
                    wg7Var = new wg7(this, continuation);
                }
                Object obj2 = wg7Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = wg7Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    float fE = s6wVar.e() - ((Number) obj).floatValue();
                    if (fE < 0.0f) {
                        fE = 0.0f;
                    }
                    Float f = new Float(fE);
                    wg7Var.i = 1;
                    if (addVar.emit(f, wg7Var) == vo6Var) {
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
                if (continuation instanceof g6w) {
                    g6wVar = (g6w) continuation;
                    int i3 = g6wVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        g6wVar.i = i3 - Level.ALL_INT;
                    } else {
                        g6wVar = new g6w(this, continuation);
                    }
                } else {
                    g6wVar = new g6w(this, continuation);
                }
                Object obj3 = g6wVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = g6wVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    ((Number) obj).floatValue();
                    f7w f7wVar = s6wVar.g().b;
                    g6wVar.i = 1;
                    if (addVar.emit(f7wVar, g6wVar) == vo6Var2) {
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
