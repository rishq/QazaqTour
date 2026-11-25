package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d500 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vpn c;

    public /* synthetic */ d500(vpn vpnVar, byte b) {
        this.b = b;
        this.c = vpnVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        b500 b500Var;
        i500 i500Var;
        byte b = this.b;
        vpn vpnVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof b500) {
                    b500Var = (b500) continuation;
                    int i = b500Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        b500Var.i = i - Level.ALL_INT;
                    } else {
                        b500Var = new b500(this, continuation);
                    }
                } else {
                    b500Var = new b500(this, continuation);
                }
                Object obj = b500Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = b500Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    a9z a9zVar = new a9z(addVar, (byte) 26);
                    b500Var.i = 1;
                    if (vpnVar.collect(a9zVar, b500Var) == vo6Var) {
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
                if (continuation instanceof i500) {
                    i500Var = (i500) continuation;
                    int i3 = i500Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        i500Var.i = i3 - Level.ALL_INT;
                    } else {
                        i500Var = new i500(this, continuation);
                    }
                } else {
                    i500Var = new i500(this, continuation);
                }
                Object obj2 = i500Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = i500Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    a9z a9zVar2 = new a9z(addVar, (byte) 29);
                    i500Var.i = 1;
                    if (vpnVar.collect(a9zVar2, i500Var) == vo6Var2) {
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
