package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y8d implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ged c;

    public /* synthetic */ y8d(ged gedVar, byte b) {
        this.b = b;
        this.c = gedVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        w8d w8dVar;
        mem memVar;
        epm epmVar;
        byte b = this.b;
        ged gedVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof w8d) {
                    w8dVar = (w8d) continuation;
                    int i = w8dVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        w8dVar.i = i - Level.ALL_INT;
                    } else {
                        w8dVar = new w8d(this, continuation);
                    }
                } else {
                    w8dVar = new w8d(this, continuation);
                }
                Object obj = w8dVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = w8dVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    p2c p2cVar = new p2c(addVar, (byte) 22);
                    w8dVar.i = 1;
                    if (gedVar.collect(p2cVar, w8dVar) == vo6Var) {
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
                if (continuation instanceof mem) {
                    memVar = (mem) continuation;
                    int i3 = memVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        memVar.i = i3 - Level.ALL_INT;
                    } else {
                        memVar = new mem(this, continuation);
                    }
                } else {
                    memVar = new mem(this, continuation);
                }
                Object obj2 = memVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = memVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    jcm jcmVar = new jcm(addVar, (byte) 8);
                    memVar.i = 1;
                    if (gedVar.collect(jcmVar, memVar) == vo6Var2) {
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
                if (continuation instanceof epm) {
                    epmVar = (epm) continuation;
                    int i5 = epmVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        epmVar.i = i5 - Level.ALL_INT;
                    } else {
                        epmVar = new epm(this, continuation);
                    }
                } else {
                    epmVar = new epm(this, continuation);
                }
                Object obj3 = epmVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = epmVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    znm znmVar = new znm(addVar, (byte) 2);
                    epmVar.i = 1;
                    if (gedVar.collect(znmVar, epmVar) == vo6Var3) {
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
