package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gvb implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1s c;

    public /* synthetic */ gvb(g1s g1sVar, byte b) {
        this.b = b;
        this.c = g1sVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:137:0x0229  */
    /* JADX WARN: Code duplicated, block: B:153:0x0268  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:201:0x0326  */
    /* JADX WARN: Code duplicated, block: B:217:0x0367  */
    /* JADX WARN: Code duplicated, block: B:233:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:265:0x042a  */
    /* JADX WARN: Code duplicated, block: B:281:0x046b  */
    /* JADX WARN: Code duplicated, block: B:297:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:313:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:329:0x0528  */
    /* JADX WARN: Code duplicated, block: B:345:0x0567  */
    /* JADX WARN: Code duplicated, block: B:361:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:377:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:393:0x0628  */
    /* JADX WARN: Code duplicated, block: B:409:0x0667  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:425:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:441:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:457:0x0725  */
    /* JADX WARN: Code duplicated, block: B:473:0x0766  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:89:0x016a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        evb evbVar;
        q1c q1cVar;
        w1c w1cVar;
        j2c j2cVar;
        n2c n2cVar;
        q2c q2cVar;
        s2c s2cVar;
        u2c u2cVar;
        l2c l2cVar;
        y2c y2cVar;
        a3c a3cVar;
        c3c c3cVar;
        e3c e3cVar;
        g3c g3cVar;
        i3c i3cVar;
        k3c k3cVar;
        m3c m3cVar;
        s8d s8dVar;
        rad radVar;
        b2e b2eVar;
        d2e d2eVar;
        f2e f2eVar;
        h2e h2eVar;
        j2e j2eVar;
        okf okfVar;
        mmf mmfVar;
        hof hofVar;
        jof jofVar;
        sxf sxfVar;
        zyf zyfVar;
        byte b = this.b;
        byte b2 = 27;
        byte b3 = 5;
        byte b4 = 6;
        byte b5 = 7;
        byte b6 = 8;
        byte b7 = 28;
        g1s g1sVar = this.c;
        byte b8 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof evb) {
                    evbVar = (evb) continuation;
                    int i = evbVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        evbVar.i = i - Level.ALL_INT;
                    } else {
                        evbVar = new evb(this, continuation);
                    }
                } else {
                    evbVar = new evb(this, continuation);
                }
                Object obj = evbVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = evbVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    ncb ncbVar = new ncb(addVar, (byte) 23);
                    evbVar.i = 1;
                    if (g1sVar.b.collect(ncbVar, evbVar) == vo6Var) {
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
                if (continuation instanceof q1c) {
                    q1cVar = (q1c) continuation;
                    int i3 = q1cVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        q1cVar.i = i3 - Level.ALL_INT;
                    } else {
                        q1cVar = new q1c(this, continuation);
                    }
                } else {
                    q1cVar = new q1c(this, continuation);
                }
                Object obj2 = q1cVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = q1cVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    ncb ncbVar2 = new ncb(addVar, (byte) 26);
                    q1cVar.i = 1;
                    if (g1sVar.b.collect(ncbVar2, q1cVar) == vo6Var2) {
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
                if (continuation instanceof w1c) {
                    w1cVar = (w1c) continuation;
                    int i5 = w1cVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        w1cVar.i = i5 - Level.ALL_INT;
                    } else {
                        w1cVar = new w1c(this, continuation);
                    }
                } else {
                    w1cVar = new w1c(this, continuation);
                }
                Object obj3 = w1cVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = w1cVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    ncb ncbVar3 = new ncb(addVar, b2);
                    w1cVar.i = 1;
                    if (g1sVar.b.collect(ncbVar3, w1cVar) == vo6Var3) {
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
                if (continuation instanceof j2c) {
                    j2cVar = (j2c) continuation;
                    int i7 = j2cVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        j2cVar.i = i7 - Level.ALL_INT;
                    } else {
                        j2cVar = new j2c(this, continuation);
                    }
                } else {
                    j2cVar = new j2c(this, continuation);
                }
                Object obj4 = j2cVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = j2cVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    ncb ncbVar4 = new ncb(addVar, b7);
                    j2cVar.i = 1;
                    if (g1sVar.b.collect(ncbVar4, j2cVar) == vo6Var4) {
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
                if (continuation instanceof n2c) {
                    n2cVar = (n2c) continuation;
                    int i9 = n2cVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        n2cVar.i = i9 - Level.ALL_INT;
                    } else {
                        n2cVar = new n2c(this, continuation);
                    }
                } else {
                    n2cVar = new n2c(this, continuation);
                }
                Object obj5 = n2cVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = n2cVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    p2c p2cVar = new p2c(addVar, (byte) 0);
                    n2cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar, n2cVar) == vo6Var5) {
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
                if (continuation instanceof q2c) {
                    q2cVar = (q2c) continuation;
                    int i11 = q2cVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        q2cVar.i = i11 - Level.ALL_INT;
                    } else {
                        q2cVar = new q2c(this, continuation);
                    }
                } else {
                    q2cVar = new q2c(this, continuation);
                }
                Object obj6 = q2cVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = q2cVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    p2c p2cVar2 = new p2c(addVar, b8);
                    q2cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar2, q2cVar) == vo6Var6) {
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
                if (continuation instanceof s2c) {
                    s2cVar = (s2c) continuation;
                    int i13 = s2cVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        s2cVar.i = i13 - Level.ALL_INT;
                    } else {
                        s2cVar = new s2c(this, continuation);
                    }
                } else {
                    s2cVar = new s2c(this, continuation);
                }
                Object obj7 = s2cVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = s2cVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    p2c p2cVar3 = new p2c(addVar, (byte) 2);
                    s2cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar3, s2cVar) == vo6Var7) {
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
                if (continuation instanceof u2c) {
                    u2cVar = (u2c) continuation;
                    int i15 = u2cVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        u2cVar.i = i15 - Level.ALL_INT;
                    } else {
                        u2cVar = new u2c(this, continuation);
                    }
                } else {
                    u2cVar = new u2c(this, continuation);
                }
                Object obj8 = u2cVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = u2cVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    p2c p2cVar4 = new p2c(addVar, (byte) 3);
                    u2cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar4, u2cVar) == vo6Var8) {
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
                if (continuation instanceof l2c) {
                    l2cVar = (l2c) continuation;
                    int i17 = l2cVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        l2cVar.i = i17 - Level.ALL_INT;
                    } else {
                        l2cVar = new l2c(this, continuation);
                    }
                } else {
                    l2cVar = new l2c(this, continuation);
                }
                Object obj9 = l2cVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = l2cVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    ncb ncbVar5 = new ncb(addVar, (byte) 29);
                    l2cVar.i = 1;
                    if (g1sVar.b.collect(ncbVar5, l2cVar) == vo6Var9) {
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
                if (continuation instanceof y2c) {
                    y2cVar = (y2c) continuation;
                    int i19 = y2cVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        y2cVar.i = i19 - Level.ALL_INT;
                    } else {
                        y2cVar = new y2c(this, continuation);
                    }
                } else {
                    y2cVar = new y2c(this, continuation);
                }
                Object obj10 = y2cVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = y2cVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    p2c p2cVar5 = new p2c(addVar, b3);
                    y2cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar5, y2cVar) == vo6Var10) {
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
                if (continuation instanceof a3c) {
                    a3cVar = (a3c) continuation;
                    int i21 = a3cVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        a3cVar.i = i21 - Level.ALL_INT;
                    } else {
                        a3cVar = new a3c(this, continuation);
                    }
                } else {
                    a3cVar = new a3c(this, continuation);
                }
                Object obj11 = a3cVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = a3cVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    p2c p2cVar6 = new p2c(addVar, b4);
                    a3cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar6, a3cVar) == vo6Var11) {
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
                if (continuation instanceof c3c) {
                    c3cVar = (c3c) continuation;
                    int i23 = c3cVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        c3cVar.i = i23 - Level.ALL_INT;
                    } else {
                        c3cVar = new c3c(this, continuation);
                    }
                } else {
                    c3cVar = new c3c(this, continuation);
                }
                Object obj12 = c3cVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = c3cVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    p2c p2cVar7 = new p2c(addVar, b5);
                    c3cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar7, c3cVar) == vo6Var12) {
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
                if (continuation instanceof e3c) {
                    e3cVar = (e3c) continuation;
                    int i25 = e3cVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        e3cVar.i = i25 - Level.ALL_INT;
                    } else {
                        e3cVar = new e3c(this, continuation);
                    }
                } else {
                    e3cVar = new e3c(this, continuation);
                }
                Object obj13 = e3cVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = e3cVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    p2c p2cVar8 = new p2c(addVar, b6);
                    e3cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar8, e3cVar) == vo6Var13) {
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
                if (continuation instanceof g3c) {
                    g3cVar = (g3c) continuation;
                    int i27 = g3cVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        g3cVar.i = i27 - Level.ALL_INT;
                    } else {
                        g3cVar = new g3c(this, continuation);
                    }
                } else {
                    g3cVar = new g3c(this, continuation);
                }
                Object obj14 = g3cVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = g3cVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    p2c p2cVar9 = new p2c(addVar, (byte) 9);
                    g3cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar9, g3cVar) == vo6Var14) {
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
                if (continuation instanceof i3c) {
                    i3cVar = (i3c) continuation;
                    int i29 = i3cVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        i3cVar.i = i29 - Level.ALL_INT;
                    } else {
                        i3cVar = new i3c(this, continuation);
                    }
                } else {
                    i3cVar = new i3c(this, continuation);
                }
                Object obj15 = i3cVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = i3cVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    p2c p2cVar10 = new p2c(addVar, (byte) 10);
                    i3cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar10, i3cVar) == vo6Var15) {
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
                if (continuation instanceof k3c) {
                    k3cVar = (k3c) continuation;
                    int i31 = k3cVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        k3cVar.i = i31 - Level.ALL_INT;
                    } else {
                        k3cVar = new k3c(this, continuation);
                    }
                } else {
                    k3cVar = new k3c(this, continuation);
                }
                Object obj16 = k3cVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = k3cVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    p2c p2cVar11 = new p2c(addVar, (byte) 11);
                    k3cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar11, k3cVar) == vo6Var16) {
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
                if (continuation instanceof m3c) {
                    m3cVar = (m3c) continuation;
                    int i33 = m3cVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        m3cVar.i = i33 - Level.ALL_INT;
                    } else {
                        m3cVar = new m3c(this, continuation);
                    }
                } else {
                    m3cVar = new m3c(this, continuation);
                }
                Object obj17 = m3cVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = m3cVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    p2c p2cVar12 = new p2c(addVar, (byte) 12);
                    m3cVar.i = 1;
                    if (g1sVar.b.collect(p2cVar12, m3cVar) == vo6Var17) {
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
                if (continuation instanceof s8d) {
                    s8dVar = (s8d) continuation;
                    int i35 = s8dVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        s8dVar.i = i35 - Level.ALL_INT;
                    } else {
                        s8dVar = new s8d(this, continuation);
                    }
                } else {
                    s8dVar = new s8d(this, continuation);
                }
                Object obj18 = s8dVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = s8dVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    p2c p2cVar13 = new p2c(addVar, (byte) 20);
                    s8dVar.i = 1;
                    if (g1sVar.b.collect(p2cVar13, s8dVar) == vo6Var18) {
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
                if (continuation instanceof rad) {
                    radVar = (rad) continuation;
                    int i37 = radVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        radVar.i = i37 - Level.ALL_INT;
                    } else {
                        radVar = new rad(this, continuation);
                    }
                } else {
                    radVar = new rad(this, continuation);
                }
                Object obj19 = radVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = radVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    p2c p2cVar14 = new p2c(addVar, b2);
                    radVar.i = 1;
                    if (g1sVar.b.collect(p2cVar14, radVar) == vo6Var19) {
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
                if (continuation instanceof b2e) {
                    b2eVar = (b2e) continuation;
                    int i39 = b2eVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        b2eVar.i = i39 - Level.ALL_INT;
                    } else {
                        b2eVar = new b2e(this, continuation);
                    }
                } else {
                    b2eVar = new b2e(this, continuation);
                }
                Object obj20 = b2eVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = b2eVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    bpd bpdVar = new bpd(addVar, (byte) 4);
                    b2eVar.i = 1;
                    if (g1sVar.b.collect(bpdVar, b2eVar) == vo6Var20) {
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
                if (continuation instanceof d2e) {
                    d2eVar = (d2e) continuation;
                    int i41 = d2eVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        d2eVar.i = i41 - Level.ALL_INT;
                    } else {
                        d2eVar = new d2e(this, continuation);
                    }
                } else {
                    d2eVar = new d2e(this, continuation);
                }
                Object obj21 = d2eVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = d2eVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    bpd bpdVar2 = new bpd(addVar, b3);
                    d2eVar.i = 1;
                    if (g1sVar.b.collect(bpdVar2, d2eVar) == vo6Var21) {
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
                if (continuation instanceof f2e) {
                    f2eVar = (f2e) continuation;
                    int i43 = f2eVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        f2eVar.i = i43 - Level.ALL_INT;
                    } else {
                        f2eVar = new f2e(this, continuation);
                    }
                } else {
                    f2eVar = new f2e(this, continuation);
                }
                Object obj22 = f2eVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = f2eVar.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    bpd bpdVar3 = new bpd(addVar, b4);
                    f2eVar.i = 1;
                    if (g1sVar.b.collect(bpdVar3, f2eVar) == vo6Var22) {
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
                if (continuation instanceof h2e) {
                    h2eVar = (h2e) continuation;
                    int i45 = h2eVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        h2eVar.i = i45 - Level.ALL_INT;
                    } else {
                        h2eVar = new h2e(this, continuation);
                    }
                } else {
                    h2eVar = new h2e(this, continuation);
                }
                Object obj23 = h2eVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = h2eVar.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    bpd bpdVar4 = new bpd(addVar, b5);
                    h2eVar.i = 1;
                    if (g1sVar.b.collect(bpdVar4, h2eVar) == vo6Var23) {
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
            case 23:
                if (continuation instanceof j2e) {
                    j2eVar = (j2e) continuation;
                    int i47 = j2eVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        j2eVar.i = i47 - Level.ALL_INT;
                    } else {
                        j2eVar = new j2e(this, continuation);
                    }
                } else {
                    j2eVar = new j2e(this, continuation);
                }
                Object obj24 = j2eVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = j2eVar.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    bpd bpdVar5 = new bpd(addVar, b6);
                    j2eVar.i = 1;
                    if (g1sVar.b.collect(bpdVar5, j2eVar) == vo6Var24) {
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
            case 24:
                if (continuation instanceof okf) {
                    okfVar = (okf) continuation;
                    int i49 = okfVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        okfVar.i = i49 - Level.ALL_INT;
                    } else {
                        okfVar = new okf(this, continuation);
                    }
                } else {
                    okfVar = new okf(this, continuation);
                }
                Object obj25 = okfVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = okfVar.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    bpd bpdVar6 = new bpd(addVar, (byte) 18);
                    okfVar.i = 1;
                    if (g1sVar.b.collect(bpdVar6, okfVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i50 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof mmf) {
                    mmfVar = (mmf) continuation;
                    int i51 = mmfVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        mmfVar.i = i51 - Level.ALL_INT;
                    } else {
                        mmfVar = new mmf(this, continuation);
                    }
                } else {
                    mmfVar = new mmf(this, continuation);
                }
                Object obj26 = mmfVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = mmfVar.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    bpd bpdVar7 = new bpd(addVar, (byte) 19);
                    mmfVar.i = 1;
                    if (g1sVar.b.collect(bpdVar7, mmfVar) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i52 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof hof) {
                    hofVar = (hof) continuation;
                    int i53 = hofVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        hofVar.i = i53 - Level.ALL_INT;
                    } else {
                        hofVar = new hof(this, continuation);
                    }
                } else {
                    hofVar = new hof(this, continuation);
                }
                Object obj27 = hofVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = hofVar.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    bpd bpdVar8 = new bpd(addVar, (byte) 21);
                    hofVar.i = 1;
                    if (g1sVar.b.collect(bpdVar8, hofVar) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof jof) {
                    jofVar = (jof) continuation;
                    int i55 = jofVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        jofVar.i = i55 - Level.ALL_INT;
                    } else {
                        jofVar = new jof(this, continuation);
                    }
                } else {
                    jofVar = new jof(this, continuation);
                }
                Object obj28 = jofVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = jofVar.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    bpd bpdVar9 = new bpd(addVar, (byte) 22);
                    jofVar.i = 1;
                    if (g1sVar.b.collect(bpdVar9, jofVar) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof sxf) {
                    sxfVar = (sxf) continuation;
                    int i57 = sxfVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        sxfVar.i = i57 - Level.ALL_INT;
                    } else {
                        sxfVar = new sxf(this, continuation);
                    }
                } else {
                    sxfVar = new sxf(this, continuation);
                }
                Object obj29 = sxfVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = sxfVar.i;
                if (i58 == 0) {
                    hzg.W(obj29);
                    bpd bpdVar10 = new bpd(addVar, (byte) 25);
                    sxfVar.i = 1;
                    if (g1sVar.b.collect(bpdVar10, sxfVar) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            default:
                if (continuation instanceof zyf) {
                    zyfVar = (zyf) continuation;
                    int i59 = zyfVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        zyfVar.i = i59 - Level.ALL_INT;
                    } else {
                        zyfVar = new zyf(this, continuation);
                    }
                } else {
                    zyfVar = new zyf(this, continuation);
                }
                Object obj30 = zyfVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = zyfVar.i;
                if (i60 == 0) {
                    hzg.W(obj30);
                    bpd bpdVar11 = new bpd(addVar, b7);
                    zyfVar.i = 1;
                    if (g1sVar.b.collect(bpdVar11, zyfVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i60 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
        }
    }
}
