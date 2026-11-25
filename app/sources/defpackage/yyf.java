package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yyf implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1s c;

    public /* synthetic */ yyf(g1s g1sVar, byte b) {
        this.b = b;
        this.c = g1sVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        wyf wyfVar;
        lwj lwjVar;
        exj exjVar;
        byte b = this.b;
        g1s g1sVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof wyf) {
                    wyfVar = (wyf) continuation;
                    int i = wyfVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        wyfVar.i = i - Level.ALL_INT;
                    } else {
                        wyfVar = new wyf(this, continuation);
                    }
                } else {
                    wyfVar = new wyf(this, continuation);
                }
                Object obj = wyfVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = wyfVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    bpd bpdVar = new bpd(addVar, (byte) 27);
                    wyfVar.i = 1;
                    if (g1sVar.b.collect(bpdVar, wyfVar) == vo6Var) {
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
            case 1:
                if (continuation instanceof lwj) {
                    lwjVar = (lwj) continuation;
                    int i3 = lwjVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        lwjVar.i = i3 - Level.ALL_INT;
                    } else {
                        lwjVar = new lwj(this, continuation);
                    }
                } else {
                    lwjVar = new lwj(this, continuation);
                }
                Object obj2 = lwjVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = lwjVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    g96 g96Var = new g96(addVar, (byte) 11);
                    lwjVar.i = 1;
                    if (g1sVar.b.collect(g96Var, lwjVar) == vo6Var2) {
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
            default:
                if (continuation instanceof exj) {
                    exjVar = (exj) continuation;
                    int i5 = exjVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        exjVar.i = i5 - Level.ALL_INT;
                    } else {
                        exjVar = new exj(this, continuation);
                    }
                } else {
                    exjVar = new exj(this, continuation);
                }
                Object obj3 = exjVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = exjVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    g96 g96Var2 = new g96(addVar, HttpConstants.CR);
                    exjVar.i = 1;
                    if (g1sVar.b.collect(g96Var2, exjVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
