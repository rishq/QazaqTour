package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yw10 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yw10(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x0139  */
    /* JADX WARN: Code duplicated, block: B:89:0x017c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        ww10 ww10Var;
        dx10 dx10Var;
        fx10 fx10Var;
        hx10 hx10Var;
        uz10 uz10Var;
        a020 a020Var;
        t820 t820Var;
        q730 q730Var;
        byte b = this.b;
        byte b2 = 8;
        Object obj = this.c;
        Object obj2 = this.d;
        Continuation continuation2 = null;
        switch (b) {
            case 0:
                if (continuation instanceof ww10) {
                    ww10Var = (ww10) continuation;
                    int i = ww10Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        ww10Var.i = i - Level.ALL_INT;
                    } else {
                        ww10Var = new ww10(this, continuation);
                    }
                } else {
                    ww10Var = new ww10(this, continuation);
                }
                Object obj3 = ww10Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = ww10Var.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    ew10 ew10Var = new ew10(addVar, (jx10) obj, (byte) 7);
                    ww10Var.i = 1;
                    if (m4w.m((m4w) obj2, ew10Var, ww10Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof dx10) {
                    dx10Var = (dx10) continuation;
                    int i3 = dx10Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        dx10Var.i = i3 - Level.ALL_INT;
                    } else {
                        dx10Var = new dx10(this, continuation);
                    }
                } else {
                    dx10Var = new dx10(this, continuation);
                }
                Object obj4 = dx10Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = dx10Var.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    ew10 ew10Var2 = new ew10(addVar, (jx10) obj, (byte) 8);
                    dx10Var.i = 1;
                    if (((e6x) obj2).collect(ew10Var2, dx10Var) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof fx10) {
                    fx10Var = (fx10) continuation;
                    int i5 = fx10Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        fx10Var.i = i5 - Level.ALL_INT;
                    } else {
                        fx10Var = new fx10(this, continuation);
                    }
                } else {
                    fx10Var = new fx10(this, continuation);
                }
                Object obj5 = fx10Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = fx10Var.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    ew10 ew10Var3 = new ew10(addVar, (jx10) obj, (byte) 9);
                    fx10Var.i = 1;
                    if (((dbe) obj2).collect(ew10Var3, fx10Var) == vo6Var3) {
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
            case 3:
                if (continuation instanceof hx10) {
                    hx10Var = (hx10) continuation;
                    int i7 = hx10Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        hx10Var.i = i7 - Level.ALL_INT;
                    } else {
                        hx10Var = new hx10(this, continuation);
                    }
                } else {
                    hx10Var = new hx10(this, continuation);
                }
                Object obj6 = hx10Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = hx10Var.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    ew10 ew10Var4 = new ew10(addVar, (jx10) obj, (byte) 10);
                    hx10Var.i = 1;
                    if (((nfd) obj2).collect(ew10Var4, hx10Var) == vo6Var4) {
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
            case 4:
                if (continuation instanceof uz10) {
                    uz10Var = (uz10) continuation;
                    int i9 = uz10Var.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        uz10Var.i = i9 - Level.ALL_INT;
                    } else {
                        uz10Var = new uz10(this, continuation);
                    }
                } else {
                    uz10Var = new uz10(this, continuation);
                }
                Object obj7 = uz10Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = uz10Var.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    m500 m500Var = new m500(addVar, (b020) obj, (byte) 24);
                    uz10Var.i = 1;
                    if (((g1s) obj2).b.collect(m500Var, uz10Var) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof a020) {
                    a020Var = (a020) continuation;
                    int i11 = a020Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        a020Var.i = i11 - Level.ALL_INT;
                    } else {
                        a020Var = new a020(this, continuation);
                    }
                } else {
                    a020Var = new a020(this, continuation);
                }
                Object obj8 = a020Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = a020Var.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    ycd[] ycdVarArr = (ycd[]) obj2;
                    ud6 ud6Var = new ud6(ycdVarArr, (byte) 9);
                    jnz jnzVar = new jnz(continuation2, (List) obj, b2);
                    a020Var.i = 1;
                    if (ln1.H(addVar, jnzVar, a020Var, ud6Var, ycdVarArr) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof t820) {
                    t820Var = (t820) continuation;
                    int i13 = t820Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        t820Var.i = i13 - Level.ALL_INT;
                    } else {
                        t820Var = new t820(this, continuation);
                    }
                } else {
                    t820Var = new t820(this, continuation);
                }
                Object obj9 = t820Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = t820Var.i;
                if (i14 == 0) {
                    hzg.W(obj9);
                    ddz ddzVar = new ddz((Object) addVar, obj, (byte) 15);
                    t820Var.i = 1;
                    if (((e1s) obj2).b.collect(ddzVar, t820Var) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            default:
                if (continuation instanceof q730) {
                    q730Var = (q730) continuation;
                    int i15 = q730Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        q730Var.i = i15 - Level.ALL_INT;
                    } else {
                        q730Var = new q730(this, continuation);
                    }
                } else {
                    q730Var = new q730(this, continuation);
                }
                Object obj10 = q730Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = q730Var.i;
                if (i16 == 0) {
                    hzg.W(obj10);
                    ddz ddzVar2 = new ddz((Object) addVar, obj, (byte) 17);
                    q730Var.i = 1;
                    if (((e1s) obj2).b.collect(ddzVar2, q730Var) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
        }
    }
}
