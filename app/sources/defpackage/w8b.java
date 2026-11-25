package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w8b implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;

    public /* synthetic */ w8b(ycd ycdVar, byte b) {
        this.b = b;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x0103  */
    /* JADX WARN: Code duplicated, block: B:77:0x0115  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        u8b u8bVar;
        led ledVar;
        Object obj;
        AbortFlowException e;
        qti qtiVar;
        awj awjVar;
        byte b = this.b;
        byte b2 = 3;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof u8b) {
                    u8bVar = (u8b) continuation;
                    int i = u8bVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        u8bVar.i = i - Level.ALL_INT;
                    } else {
                        u8bVar = new u8b(this, continuation);
                    }
                } else {
                    u8bVar = new u8b(this, continuation);
                }
                Object obj2 = u8bVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = u8bVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    g96 g96Var = new g96(addVar, (byte) 2);
                    u8bVar.i = 1;
                    if (ycdVar.collect(g96Var, u8bVar) == vo6Var) {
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
            case 1:
                if (continuation instanceof led) {
                    ledVar = (led) continuation;
                    int i3 = ledVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        ledVar.i = i3 - Level.ALL_INT;
                    } else {
                        ledVar = new led(this, continuation);
                    }
                } else {
                    ledVar = new led(this, continuation);
                }
                Object obj3 = ledVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = ledVar.i;
                if (i4 != 0) {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = ledVar.k;
                    try {
                        hzg.W(obj3);
                    } catch (AbortFlowException e2) {
                        e = e2;
                        if (e.b != obj) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    hzg.W(obj3);
                    Object obj4 = new Object();
                    try {
                        dd1 dd1Var = new dd1(new cls(), addVar, obj4, b2);
                        ledVar.k = obj4;
                        ledVar.i = 1;
                        if (ycdVar.collect(dd1Var, ledVar) == vo6Var2) {
                            return vo6Var2;
                        }
                    } catch (AbortFlowException e3) {
                        obj = obj4;
                        e = e3;
                        if (e.b != obj) {
                            throw e;
                        }
                    }
                }
                return Unit.a;
            case 2:
                Object objCollect = ycdVar.collect(new g96(addVar, b2), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 3:
                Object objCollect2 = ycdVar.collect(new g96(addVar, (byte) 4), continuation);
                return objCollect2 == vo6.COROUTINE_SUSPENDED ? objCollect2 : Unit.a;
            case 4:
                if (continuation instanceof qti) {
                    qtiVar = (qti) continuation;
                    int i5 = qtiVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        qtiVar.i = i5 - Level.ALL_INT;
                    } else {
                        qtiVar = new qti(this, continuation);
                    }
                } else {
                    qtiVar = new qti(this, continuation);
                }
                Object obj5 = qtiVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = qtiVar.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    g96 g96Var2 = new g96(addVar, (byte) 6);
                    qtiVar.i = 1;
                    if (ycdVar.collect(g96Var2, qtiVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            default:
                if (continuation instanceof awj) {
                    awjVar = (awj) continuation;
                    int i7 = awjVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        awjVar.i = i7 - Level.ALL_INT;
                    } else {
                        awjVar = new awj(this, continuation);
                    }
                } else {
                    awjVar = new awj(this, continuation);
                }
                Object obj6 = awjVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = awjVar.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    g96 g96Var3 = new g96(addVar, (byte) 9);
                    awjVar.i = 1;
                    if (ycdVar.collect(g96Var3, awjVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
        }
    }
}
