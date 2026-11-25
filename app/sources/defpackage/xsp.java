package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xsp implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ etp d;

    public /* synthetic */ xsp(ycd ycdVar, etp etpVar, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = etpVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        vsp vspVar;
        ysp yspVar;
        byte b = this.b;
        etp etpVar = this.d;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof vsp) {
                    vspVar = (vsp) continuation;
                    int i = vspVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        vspVar.i = i - Level.ALL_INT;
                    } else {
                        vspVar = new vsp(this, continuation);
                    }
                } else {
                    vspVar = new vsp(this, continuation);
                }
                Object obj = vspVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = vspVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    qoo qooVar = new qoo(addVar, etpVar, (byte) 12);
                    vspVar.i = 1;
                    if (ycdVar.collect(qooVar, vspVar) == vo6Var) {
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
                if (continuation instanceof ysp) {
                    yspVar = (ysp) continuation;
                    int i3 = yspVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        yspVar.i = i3 - Level.ALL_INT;
                    } else {
                        yspVar = new ysp(this, continuation);
                    }
                } else {
                    yspVar = new ysp(this, continuation);
                }
                Object obj2 = yspVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = yspVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    qoo qooVar2 = new qoo(addVar, etpVar, HttpConstants.CR);
                    yspVar.i = 1;
                    if (ycdVar.collect(qooVar2, yspVar) == vo6Var2) {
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
