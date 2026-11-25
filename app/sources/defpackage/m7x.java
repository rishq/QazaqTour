package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m7x implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vpn c;

    public /* synthetic */ m7x(vpn vpnVar, byte b) {
        this.b = b;
        this.c = vpnVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        k7x k7xVar;
        qey qeyVar;
        gmz gmzVar;
        mnz mnzVar;
        bvz bvzVar;
        byte b = this.b;
        vpn vpnVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof k7x) {
                    k7xVar = (k7x) continuation;
                    int i = k7xVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        k7xVar.i = i - Level.ALL_INT;
                    } else {
                        k7xVar = new k7x(this, continuation);
                    }
                } else {
                    k7xVar = new k7x(this, continuation);
                }
                Object obj = k7xVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = k7xVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    inu inuVar = new inu(addVar, (byte) 20);
                    k7xVar.i = 1;
                    if (vpnVar.collect(inuVar, k7xVar) == vo6Var) {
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
                if (continuation instanceof qey) {
                    qeyVar = (qey) continuation;
                    int i3 = qeyVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        qeyVar.i = i3 - Level.ALL_INT;
                    } else {
                        qeyVar = new qey(this, continuation);
                    }
                } else {
                    qeyVar = new qey(this, continuation);
                }
                Object obj2 = qeyVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = qeyVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    inu inuVar2 = new inu(addVar, (byte) 25);
                    qeyVar.i = 1;
                    if (vpnVar.collect(inuVar2, qeyVar) == vo6Var2) {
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
            case 2:
                if (continuation instanceof gmz) {
                    gmzVar = (gmz) continuation;
                    int i5 = gmzVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        gmzVar.i = i5 - Level.ALL_INT;
                    } else {
                        gmzVar = new gmz(this, continuation);
                    }
                } else {
                    gmzVar = new gmz(this, continuation);
                }
                Object obj3 = gmzVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = gmzVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    a9z a9zVar = new a9z(addVar, (byte) 6);
                    gmzVar.i = 1;
                    if (vpnVar.collect(a9zVar, gmzVar) == vo6Var3) {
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
            case 3:
                if (continuation instanceof mnz) {
                    mnzVar = (mnz) continuation;
                    int i7 = mnzVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        mnzVar.i = i7 - Level.ALL_INT;
                    } else {
                        mnzVar = new mnz(this, continuation);
                    }
                } else {
                    mnzVar = new mnz(this, continuation);
                }
                Object obj4 = mnzVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = mnzVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    a9z a9zVar2 = new a9z(addVar, (byte) 10);
                    mnzVar.i = 1;
                    if (vpnVar.collect(a9zVar2, mnzVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            default:
                if (continuation instanceof bvz) {
                    bvzVar = (bvz) continuation;
                    int i9 = bvzVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        bvzVar.i = i9 - Level.ALL_INT;
                    } else {
                        bvzVar = new bvz(this, continuation);
                    }
                } else {
                    bvzVar = new bvz(this, continuation);
                }
                Object obj5 = bvzVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = bvzVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    a9z a9zVar3 = new a9z(addVar, (byte) 14);
                    bvzVar.i = 1;
                    if (vpnVar.collect(a9zVar3, bvzVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
        }
    }
}
