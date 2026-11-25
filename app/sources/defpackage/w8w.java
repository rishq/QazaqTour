package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w8w implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ z8w d;

    public /* synthetic */ w8w(e1s e1sVar, z8w z8wVar, byte b) {
        this.b = b;
        this.c = e1sVar;
        this.d = z8wVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        t8w t8wVar;
        x8w x8wVar;
        byte b = this.b;
        z8w z8wVar = this.d;
        ycd ycdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof t8w) {
                    t8wVar = (t8w) continuation;
                    int i = t8wVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        t8wVar.i = i - Level.ALL_INT;
                    } else {
                        t8wVar = new t8w(this, continuation);
                    }
                } else {
                    t8wVar = new t8w(this, continuation);
                }
                Object obj = t8wVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = t8wVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    v8w v8wVar = new v8w(addVar, z8wVar, (byte) 0);
                    t8wVar.i = 1;
                    if (ycdVar.collect(v8wVar, t8wVar) == vo6Var) {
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
                if (continuation instanceof x8w) {
                    x8wVar = (x8w) continuation;
                    int i3 = x8wVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        x8wVar.i = i3 - Level.ALL_INT;
                    } else {
                        x8wVar = new x8w(this, continuation);
                    }
                } else {
                    x8wVar = new x8w(this, continuation);
                }
                Object obj2 = x8wVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = x8wVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    v8w v8wVar2 = new v8w(addVar, z8wVar, b2);
                    x8wVar.i = 1;
                    if (ycdVar.collect(v8wVar2, x8wVar) == vo6Var2) {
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
