package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gkz implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qkz c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ycd e;

    public /* synthetic */ gkz(ycd ycdVar, qkz qkzVar, int i, byte b) {
        this.b = b;
        this.e = ycdVar;
        this.c = qkzVar;
        this.d = i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        dkz dkzVar;
        hkz hkzVar;
        byte b = this.b;
        int i = this.d;
        qkz qkzVar = this.c;
        ycd ycdVar = this.e;
        switch (b) {
            case 0:
                if (continuation instanceof dkz) {
                    dkzVar = (dkz) continuation;
                    int i2 = dkzVar.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        dkzVar.i = i2 - Level.ALL_INT;
                    } else {
                        dkzVar = new dkz(this, continuation);
                    }
                } else {
                    dkzVar = new dkz(this, continuation);
                }
                Object obj = dkzVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i3 = dkzVar.i;
                if (i3 == 0) {
                    hzg.W(obj);
                    fkz fkzVar = new fkz(addVar, qkzVar, i, (byte) 0);
                    dkzVar.i = 1;
                    if (ycdVar.collect(fkzVar, dkzVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i3 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                if (continuation instanceof hkz) {
                    hkzVar = (hkz) continuation;
                    int i4 = hkzVar.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        hkzVar.i = i4 - Level.ALL_INT;
                    } else {
                        hkzVar = new hkz(this, continuation);
                    }
                } else {
                    hkzVar = new hkz(this, continuation);
                }
                Object obj2 = hkzVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i5 = hkzVar.i;
                if (i5 == 0) {
                    hzg.W(obj2);
                    fkz fkzVar2 = new fkz(addVar, qkzVar, i, (byte) 1);
                    hkzVar.i = 1;
                    if (((w8b) ycdVar).collect(fkzVar2, hkzVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
        }
    }
}
