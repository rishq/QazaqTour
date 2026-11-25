package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jnu implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1s c;

    public /* synthetic */ jnu(g1s g1sVar, byte b) {
        this.b = b;
        this.c = g1sVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:137:0x0221  */
    /* JADX WARN: Code duplicated, block: B:153:0x0262  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:201:0x031f  */
    /* JADX WARN: Code duplicated, block: B:217:0x035e  */
    /* JADX WARN: Code duplicated, block: B:233:0x039f  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:265:0x0421  */
    /* JADX WARN: Code duplicated, block: B:281:0x0460  */
    /* JADX WARN: Code duplicated, block: B:297:0x049f  */
    /* JADX WARN: Code duplicated, block: B:313:0x04de  */
    /* JADX WARN: Code duplicated, block: B:329:0x051d  */
    /* JADX WARN: Code duplicated, block: B:345:0x055e  */
    /* JADX WARN: Code duplicated, block: B:361:0x059f  */
    /* JADX WARN: Code duplicated, block: B:377:0x05de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x0123  */
    /* JADX WARN: Code duplicated, block: B:89:0x0162  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        gnu gnuVar;
        bpu bpuVar;
        rmw rmwVar;
        b7x b7xVar;
        k8z k8zVar;
        f9z f9zVar;
        fnz fnzVar;
        hnz hnzVar;
        t400 t400Var;
        v400 v400Var;
        x400 x400Var;
        e500 e500Var;
        w800 w800Var;
        wk00 wk00Var;
        bs20 bs20Var;
        zr20 zr20Var;
        es20 es20Var;
        gs20 gs20Var;
        is20 is20Var;
        ks20 ks20Var;
        ms20 ms20Var;
        os20 os20Var;
        qs20 qs20Var;
        ss20 ss20Var;
        byte b = this.b;
        byte b2 = 27;
        byte b3 = 0;
        byte b4 = 4;
        byte b5 = 8;
        byte b6 = 7;
        g1s g1sVar = this.c;
        byte b7 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof gnu) {
                    gnuVar = (gnu) continuation;
                    int i = gnuVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        gnuVar.i = i - Level.ALL_INT;
                    } else {
                        gnuVar = new gnu(this, continuation);
                    }
                } else {
                    gnuVar = new gnu(this, continuation);
                }
                Object obj = gnuVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = gnuVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    inu inuVar = new inu(addVar, b3);
                    gnuVar.i = 1;
                    if (g1sVar.b.collect(inuVar, gnuVar) == vo6Var) {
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
                if (continuation instanceof bpu) {
                    bpuVar = (bpu) continuation;
                    int i3 = bpuVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        bpuVar.i = i3 - Level.ALL_INT;
                    } else {
                        bpuVar = new bpu(this, continuation);
                    }
                } else {
                    bpuVar = new bpu(this, continuation);
                }
                Object obj2 = bpuVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = bpuVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    inu inuVar2 = new inu(addVar, b7);
                    bpuVar.i = 1;
                    if (g1sVar.b.collect(inuVar2, bpuVar) == vo6Var2) {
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
                if (continuation instanceof rmw) {
                    rmwVar = (rmw) continuation;
                    int i5 = rmwVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        rmwVar.i = i5 - Level.ALL_INT;
                    } else {
                        rmwVar = new rmw(this, continuation);
                    }
                } else {
                    rmwVar = new rmw(this, continuation);
                }
                Object obj3 = rmwVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = rmwVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    inu inuVar3 = new inu(addVar, (byte) 17);
                    rmwVar.i = 1;
                    if (g1sVar.b.collect(inuVar3, rmwVar) == vo6Var3) {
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
                if (continuation instanceof b7x) {
                    b7xVar = (b7x) continuation;
                    int i7 = b7xVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        b7xVar.i = i7 - Level.ALL_INT;
                    } else {
                        b7xVar = new b7x(this, continuation);
                    }
                } else {
                    b7xVar = new b7x(this, continuation);
                }
                Object obj4 = b7xVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = b7xVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    inu inuVar4 = new inu(addVar, (byte) 19);
                    b7xVar.i = 1;
                    if (g1sVar.b.collect(inuVar4, b7xVar) == vo6Var4) {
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
            case 4:
                if (continuation instanceof k8z) {
                    k8zVar = (k8z) continuation;
                    int i9 = k8zVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        k8zVar.i = i9 - Level.ALL_INT;
                    } else {
                        k8zVar = new k8z(this, continuation);
                    }
                } else {
                    k8zVar = new k8z(this, continuation);
                }
                Object obj5 = k8zVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = k8zVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    inu inuVar5 = new inu(addVar, b2);
                    k8zVar.i = 1;
                    if (g1sVar.b.collect(inuVar5, k8zVar) == vo6Var5) {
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
            case 5:
                if (continuation instanceof f9z) {
                    f9zVar = (f9z) continuation;
                    int i11 = f9zVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        f9zVar.i = i11 - Level.ALL_INT;
                    } else {
                        f9zVar = new f9z(this, continuation);
                    }
                } else {
                    f9zVar = new f9z(this, continuation);
                }
                Object obj6 = f9zVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = f9zVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    a9z a9zVar = new a9z(addVar, b7);
                    f9zVar.i = 1;
                    if (g1sVar.b.collect(a9zVar, f9zVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof fnz) {
                    fnzVar = (fnz) continuation;
                    int i13 = fnzVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        fnzVar.i = i13 - Level.ALL_INT;
                    } else {
                        fnzVar = new fnz(this, continuation);
                    }
                } else {
                    fnzVar = new fnz(this, continuation);
                }
                Object obj7 = fnzVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = fnzVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    a9z a9zVar2 = new a9z(addVar, b6);
                    fnzVar.i = 1;
                    if (g1sVar.b.collect(a9zVar2, fnzVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof hnz) {
                    hnzVar = (hnz) continuation;
                    int i15 = hnzVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        hnzVar.i = i15 - Level.ALL_INT;
                    } else {
                        hnzVar = new hnz(this, continuation);
                    }
                } else {
                    hnzVar = new hnz(this, continuation);
                }
                Object obj8 = hnzVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = hnzVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    a9z a9zVar3 = new a9z(addVar, b5);
                    hnzVar.i = 1;
                    if (g1sVar.b.collect(a9zVar3, hnzVar) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof t400) {
                    t400Var = (t400) continuation;
                    int i17 = t400Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        t400Var.i = i17 - Level.ALL_INT;
                    } else {
                        t400Var = new t400(this, continuation);
                    }
                } else {
                    t400Var = new t400(this, continuation);
                }
                Object obj9 = t400Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = t400Var.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    a9z a9zVar4 = new a9z(addVar, (byte) 22);
                    t400Var.i = 1;
                    if (g1sVar.b.collect(a9zVar4, t400Var) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof v400) {
                    v400Var = (v400) continuation;
                    int i19 = v400Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        v400Var.i = i19 - Level.ALL_INT;
                    } else {
                        v400Var = new v400(this, continuation);
                    }
                } else {
                    v400Var = new v400(this, continuation);
                }
                Object obj10 = v400Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = v400Var.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    a9z a9zVar5 = new a9z(addVar, (byte) 23);
                    v400Var.i = 1;
                    if (g1sVar.b.collect(a9zVar5, v400Var) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof x400) {
                    x400Var = (x400) continuation;
                    int i21 = x400Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        x400Var.i = i21 - Level.ALL_INT;
                    } else {
                        x400Var = new x400(this, continuation);
                    }
                } else {
                    x400Var = new x400(this, continuation);
                }
                Object obj11 = x400Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = x400Var.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    a9z a9zVar6 = new a9z(addVar, (byte) 24);
                    x400Var.i = 1;
                    if (g1sVar.b.collect(a9zVar6, x400Var) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof e500) {
                    e500Var = (e500) continuation;
                    int i23 = e500Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        e500Var.i = i23 - Level.ALL_INT;
                    } else {
                        e500Var = new e500(this, continuation);
                    }
                } else {
                    e500Var = new e500(this, continuation);
                }
                Object obj12 = e500Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = e500Var.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    a9z a9zVar7 = new a9z(addVar, b2);
                    e500Var.i = 1;
                    if (g1sVar.b.collect(a9zVar7, e500Var) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof w800) {
                    w800Var = (w800) continuation;
                    int i25 = w800Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        w800Var.i = i25 - Level.ALL_INT;
                    } else {
                        w800Var = new w800(this, continuation);
                    }
                } else {
                    w800Var = new w800(this, continuation);
                }
                Object obj13 = w800Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = w800Var.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    m500 m500Var = new m500(addVar, b4);
                    w800Var.i = 1;
                    if (g1sVar.b.collect(m500Var, w800Var) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (i26 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof wk00) {
                    wk00Var = (wk00) continuation;
                    int i27 = wk00Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        wk00Var.i = i27 - Level.ALL_INT;
                    } else {
                        wk00Var = new wk00(this, continuation);
                    }
                } else {
                    wk00Var = new wk00(this, continuation);
                }
                Object obj14 = wk00Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = wk00Var.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    m500 m500Var2 = new m500(addVar, b6);
                    wk00Var.i = 1;
                    if (g1sVar.b.collect(m500Var2, wk00Var) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof bs20) {
                    bs20Var = (bs20) continuation;
                    int i29 = bs20Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        bs20Var.i = i29 - Level.ALL_INT;
                    } else {
                        bs20Var = new bs20(this, continuation);
                    }
                } else {
                    bs20Var = new bs20(this, continuation);
                }
                Object obj15 = bs20Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = bs20Var.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    ds20 ds20Var = new ds20(addVar, b3);
                    bs20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var, bs20Var) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof zr20) {
                    zr20Var = (zr20) continuation;
                    int i31 = zr20Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        zr20Var.i = i31 - Level.ALL_INT;
                    } else {
                        zr20Var = new zr20(this, continuation);
                    }
                } else {
                    zr20Var = new zr20(this, continuation);
                }
                Object obj16 = zr20Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = zr20Var.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    m500 m500Var3 = new m500(addVar, (byte) 29);
                    zr20Var.i = 1;
                    if (g1sVar.b.collect(m500Var3, zr20Var) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i32 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof es20) {
                    es20Var = (es20) continuation;
                    int i33 = es20Var.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        es20Var.i = i33 - Level.ALL_INT;
                    } else {
                        es20Var = new es20(this, continuation);
                    }
                } else {
                    es20Var = new es20(this, continuation);
                }
                Object obj17 = es20Var.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = es20Var.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    ds20 ds20Var2 = new ds20(addVar, b7);
                    es20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var2, es20Var) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i34 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof gs20) {
                    gs20Var = (gs20) continuation;
                    int i35 = gs20Var.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        gs20Var.i = i35 - Level.ALL_INT;
                    } else {
                        gs20Var = new gs20(this, continuation);
                    }
                } else {
                    gs20Var = new gs20(this, continuation);
                }
                Object obj18 = gs20Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = gs20Var.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    ds20 ds20Var3 = new ds20(addVar, (byte) 2);
                    gs20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var3, gs20Var) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof is20) {
                    is20Var = (is20) continuation;
                    int i37 = is20Var.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        is20Var.i = i37 - Level.ALL_INT;
                    } else {
                        is20Var = new is20(this, continuation);
                    }
                } else {
                    is20Var = new is20(this, continuation);
                }
                Object obj19 = is20Var.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = is20Var.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    ds20 ds20Var4 = new ds20(addVar, (byte) 3);
                    is20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var4, is20Var) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof ks20) {
                    ks20Var = (ks20) continuation;
                    int i39 = ks20Var.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        ks20Var.i = i39 - Level.ALL_INT;
                    } else {
                        ks20Var = new ks20(this, continuation);
                    }
                } else {
                    ks20Var = new ks20(this, continuation);
                }
                Object obj20 = ks20Var.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = ks20Var.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    ds20 ds20Var5 = new ds20(addVar, b4);
                    ks20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var5, ks20Var) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof ms20) {
                    ms20Var = (ms20) continuation;
                    int i41 = ms20Var.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        ms20Var.i = i41 - Level.ALL_INT;
                    } else {
                        ms20Var = new ms20(this, continuation);
                    }
                } else {
                    ms20Var = new ms20(this, continuation);
                }
                Object obj21 = ms20Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = ms20Var.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    ds20 ds20Var6 = new ds20(addVar, (byte) 5);
                    ms20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var6, ms20Var) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (i42 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof os20) {
                    os20Var = (os20) continuation;
                    int i43 = os20Var.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        os20Var.i = i43 - Level.ALL_INT;
                    } else {
                        os20Var = new os20(this, continuation);
                    }
                } else {
                    os20Var = new os20(this, continuation);
                }
                Object obj22 = os20Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = os20Var.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    ds20 ds20Var7 = new ds20(addVar, (byte) 6);
                    os20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var7, os20Var) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i44 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof qs20) {
                    qs20Var = (qs20) continuation;
                    int i45 = qs20Var.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        qs20Var.i = i45 - Level.ALL_INT;
                    } else {
                        qs20Var = new qs20(this, continuation);
                    }
                } else {
                    qs20Var = new qs20(this, continuation);
                }
                Object obj23 = qs20Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = qs20Var.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    ds20 ds20Var8 = new ds20(addVar, b6);
                    qs20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var8, qs20Var) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i46 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            default:
                if (continuation instanceof ss20) {
                    ss20Var = (ss20) continuation;
                    int i47 = ss20Var.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        ss20Var.i = i47 - Level.ALL_INT;
                    } else {
                        ss20Var = new ss20(this, continuation);
                    }
                } else {
                    ss20Var = new ss20(this, continuation);
                }
                Object obj24 = ss20Var.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = ss20Var.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    ds20 ds20Var9 = new ds20(addVar, b5);
                    ss20Var.i = 1;
                    if (g1sVar.b.collect(ds20Var9, ss20Var) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
        }
    }
}
