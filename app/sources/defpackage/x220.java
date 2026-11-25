package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x220 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ p320 d;

    public /* synthetic */ x220(ycd ycdVar, p320 p320Var, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = p320Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        v220 v220Var;
        y220 y220Var;
        f320 f320Var;
        byte b = this.b;
        p320 p320Var = this.d;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof v220) {
                    v220Var = (v220) continuation;
                    int i = v220Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        v220Var.i = i - Level.ALL_INT;
                    } else {
                        v220Var = new v220(this, continuation);
                    }
                } else {
                    v220Var = new v220(this, continuation);
                }
                Object obj = v220Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = v220Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    ddz ddzVar = new ddz((Object) addVar, (Object) p320Var, (byte) 14);
                    v220Var.i = 1;
                    if (ycdVar.collect(ddzVar, v220Var) == vo6Var) {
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
                if (continuation instanceof y220) {
                    y220Var = (y220) continuation;
                    int i3 = y220Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        y220Var.i = i3 - Level.ALL_INT;
                    } else {
                        y220Var = new y220(this, continuation);
                    }
                } else {
                    y220Var = new y220(this, continuation);
                }
                Object obj2 = y220Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = y220Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    m500 m500Var = new m500(addVar, p320Var, (byte) 27);
                    y220Var.i = 1;
                    if (ycdVar.collect(m500Var, y220Var) == vo6Var2) {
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
                if (continuation instanceof f320) {
                    f320Var = (f320) continuation;
                    int i5 = f320Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        f320Var.i = i5 - Level.ALL_INT;
                    } else {
                        f320Var = new f320(this, continuation);
                    }
                } else {
                    f320Var = new f320(this, continuation);
                }
                Object obj3 = f320Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = f320Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    m500 m500Var2 = new m500(addVar, p320Var, (byte) 28);
                    f320Var.i = 1;
                    if (ycdVar.collect(m500Var2, f320Var) == vo6Var3) {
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
