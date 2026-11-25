package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l6j implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ b7j d;

    public /* synthetic */ l6j(ycd ycdVar, b7j b7jVar, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = b7jVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        i6j i6jVar;
        q6j q6jVar;
        byte b = this.b;
        b7j b7jVar = this.d;
        ycd ycdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof i6j) {
                    i6jVar = (i6j) continuation;
                    int i = i6jVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        i6jVar.i = i - Level.ALL_INT;
                    } else {
                        i6jVar = new i6j(this, continuation);
                    }
                } else {
                    i6jVar = new i6j(this, continuation);
                }
                Object obj = i6jVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = i6jVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    k6j k6jVar = new k6j(addVar, b7jVar, (byte) 0);
                    i6jVar.i = 1;
                    if (ycdVar.collect(k6jVar, i6jVar) == vo6Var) {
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
                if (continuation instanceof q6j) {
                    q6jVar = (q6j) continuation;
                    int i3 = q6jVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        q6jVar.i = i3 - Level.ALL_INT;
                    } else {
                        q6jVar = new q6j(this, continuation);
                    }
                } else {
                    q6jVar = new q6j(this, continuation);
                }
                Object obj2 = q6jVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = q6jVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    k6j k6jVar2 = new k6j(addVar, b7jVar, b2);
                    q6jVar.i = 1;
                    if (ycdVar.collect(k6jVar2, q6jVar) == vo6Var2) {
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
