package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y9s implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ c6x c;
    public final /* synthetic */ Context d;

    public /* synthetic */ y9s(c6x c6xVar, Context context, byte b) {
        this.b = b;
        this.c = c6xVar;
        this.d = context;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        v9s v9sVar;
        z9s z9sVar;
        byte b = this.b;
        Context context = this.d;
        c6x c6xVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof v9s) {
                    v9sVar = (v9s) continuation;
                    int i = v9sVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        v9sVar.i = i - Level.ALL_INT;
                    } else {
                        v9sVar = new v9s(this, continuation);
                    }
                } else {
                    v9sVar = new v9s(this, continuation);
                }
                Object obj = v9sVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = v9sVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    x9s x9sVar = new x9s(addVar, context, (byte) 0);
                    v9sVar.i = 1;
                    if (c6xVar.collect(x9sVar, v9sVar) == vo6Var) {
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
                if (continuation instanceof z9s) {
                    z9sVar = (z9s) continuation;
                    int i3 = z9sVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        z9sVar.i = i3 - Level.ALL_INT;
                    } else {
                        z9sVar = new z9s(this, continuation);
                    }
                } else {
                    z9sVar = new z9s(this, continuation);
                }
                Object obj2 = z9sVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = z9sVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    x9s x9sVar2 = new x9s(addVar, context, b2);
                    z9sVar.i = 1;
                    if (c6xVar.collect(x9sVar2, z9sVar) == vo6Var2) {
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
