package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class on7 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dk9 c;

    public /* synthetic */ on7(dk9 dk9Var, byte b) {
        this.b = b;
        this.c = dk9Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009a  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        mn7 mn7Var;
        o800 o800Var;
        zw10 zw10Var;
        byte b = this.b;
        dk9 dk9Var = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof mn7) {
                    mn7Var = (mn7) continuation;
                    int i = mn7Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        mn7Var.i = i - Level.ALL_INT;
                    } else {
                        mn7Var = new mn7(this, continuation);
                    }
                } else {
                    mn7Var = new mn7(this, continuation);
                }
                Object obj = mn7Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = mn7Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    jt6 jt6Var = new jt6(addVar, (byte) 14);
                    mn7Var.i = 1;
                    if (dk9Var.collect(jt6Var, mn7Var) == vo6Var) {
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
                if (continuation instanceof o800) {
                    o800Var = (o800) continuation;
                    int i3 = o800Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        o800Var.i = i3 - Level.ALL_INT;
                    } else {
                        o800Var = new o800(this, continuation);
                    }
                } else {
                    o800Var = new o800(this, continuation);
                }
                Object obj2 = o800Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = o800Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    m500 m500Var = new m500(addVar, b2);
                    o800Var.i = 1;
                    if (dk9Var.collect(m500Var, o800Var) == vo6Var2) {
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
                if (continuation instanceof zw10) {
                    zw10Var = (zw10) continuation;
                    int i5 = zw10Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        zw10Var.i = i5 - Level.ALL_INT;
                    } else {
                        zw10Var = new zw10(this, continuation);
                    }
                } else {
                    zw10Var = new zw10(this, continuation);
                }
                Object obj3 = zw10Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = zw10Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    m500 m500Var2 = new m500(addVar, (byte) 22);
                    zw10Var.i = 1;
                    if (dk9Var.collect(m500Var2, zw10Var) == vo6Var3) {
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
