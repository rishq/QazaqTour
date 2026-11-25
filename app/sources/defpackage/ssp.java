package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ssp implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ etp d;
    public final /* synthetic */ String e;

    public /* synthetic */ ssp(ycd ycdVar, etp etpVar, String str, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = etpVar;
        this.e = str;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        qsp qspVar;
        atp atpVar;
        byte b = this.b;
        String str = this.e;
        etp etpVar = this.d;
        ycd ycdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof qsp) {
                    qspVar = (qsp) continuation;
                    int i = qspVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        qspVar.i = i - Level.ALL_INT;
                    } else {
                        qspVar = new qsp(this, continuation);
                    }
                } else {
                    qspVar = new qsp(this, continuation);
                }
                Object obj = qspVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = qspVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    jf8 jf8Var = new jf8(addVar, etpVar, str, b2);
                    qspVar.i = 1;
                    if (ycdVar.collect(jf8Var, qspVar) == vo6Var) {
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
                if (continuation instanceof atp) {
                    atpVar = (atp) continuation;
                    int i3 = atpVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        atpVar.i = i3 - Level.ALL_INT;
                    } else {
                        atpVar = new atp(this, continuation);
                    }
                } else {
                    atpVar = new atp(this, continuation);
                }
                Object obj2 = atpVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = atpVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    jf8 jf8Var2 = new jf8(addVar, etpVar, str, (byte) 3);
                    atpVar.i = 1;
                    if (ycdVar.collect(jf8Var2, atpVar) == vo6Var2) {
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
