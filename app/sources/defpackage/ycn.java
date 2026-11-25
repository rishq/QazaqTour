package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ycn implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;

    public /* synthetic */ ycn(ycd ycdVar, byte b) {
        this.b = b;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x019f  */
    /* JADX WARN: Code duplicated, block: B:121:0x01de  */
    /* JADX WARN: Code duplicated, block: B:137:0x021d  */
    /* JADX WARN: Code duplicated, block: B:153:0x025a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0297  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:201:0x0311  */
    /* JADX WARN: Code duplicated, block: B:217:0x034e  */
    /* JADX WARN: Code duplicated, block: B:233:0x038b  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:265:0x0405  */
    /* JADX WARN: Code duplicated, block: B:281:0x0444  */
    /* JADX WARN: Code duplicated, block: B:297:0x0481  */
    /* JADX WARN: Code duplicated, block: B:313:0x04be  */
    /* JADX WARN: Code duplicated, block: B:329:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:345:0x053c  */
    /* JADX WARN: Code duplicated, block: B:361:0x057a  */
    /* JADX WARN: Code duplicated, block: B:377:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:393:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:409:0x0632  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:425:0x0671  */
    /* JADX WARN: Code duplicated, block: B:441:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:457:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:473:0x072a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:73:0x0123  */
    /* JADX WARN: Code duplicated, block: B:89:0x0162  */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        wcn wcnVar;
        cnn cnnVar;
        oyn oynVar;
        ryn rynVar;
        f0o f0oVar;
        uko ukoVar;
        koo kooVar;
        cpo cpoVar;
        gpo gpoVar;
        vcp vcpVar;
        r1q r1qVar;
        t1q t1qVar;
        w1q w1qVar;
        czr czrVar;
        z7s z7sVar;
        b8s b8sVar;
        d8s d8sVar;
        f8s f8sVar;
        t8s t8sVar;
        jes jesVar;
        nes nesVar;
        zes zesVar;
        bfs bfsVar;
        tfs tfsVar;
        vfs vfsVar;
        egs egsVar;
        vgs vgsVar;
        ygs ygsVar;
        mft mftVar;
        qhu qhuVar;
        byte b = this.b;
        byte b2 = 16;
        byte b3 = 17;
        byte b4 = 23;
        byte b5 = 22;
        byte b6 = 24;
        byte b7 = 25;
        byte b8 = 28;
        ycd ycdVar = this.c;
        byte b9 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof wcn) {
                    wcnVar = (wcn) continuation;
                    int i = wcnVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        wcnVar.i = i - Level.ALL_INT;
                    } else {
                        wcnVar = new wcn(this, continuation);
                    }
                } else {
                    wcnVar = new wcn(this, continuation);
                }
                Object obj = wcnVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = wcnVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    znm znmVar = new znm(addVar, (byte) 7);
                    wcnVar.i = 1;
                    if (ycdVar.collect(znmVar, wcnVar) == vo6Var) {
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
                if (continuation instanceof cnn) {
                    cnnVar = (cnn) continuation;
                    int i3 = cnnVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        cnnVar.i = i3 - Level.ALL_INT;
                    } else {
                        cnnVar = new cnn(this, continuation);
                    }
                } else {
                    cnnVar = new cnn(this, continuation);
                }
                Object obj2 = cnnVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = cnnVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    znm znmVar2 = new znm(addVar, (byte) 12);
                    cnnVar.i = 1;
                    if (ycdVar.collect(znmVar2, cnnVar) == vo6Var2) {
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
                if (continuation instanceof oyn) {
                    oynVar = (oyn) continuation;
                    int i5 = oynVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        oynVar.i = i5 - Level.ALL_INT;
                    } else {
                        oynVar = new oyn(this, continuation);
                    }
                } else {
                    oynVar = new oyn(this, continuation);
                }
                Object obj3 = oynVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = oynVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    znm znmVar3 = new znm(addVar, b2);
                    oynVar.i = 1;
                    if (ycdVar.collect(znmVar3, oynVar) == vo6Var3) {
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
                if (continuation instanceof ryn) {
                    rynVar = (ryn) continuation;
                    int i7 = rynVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        rynVar.i = i7 - Level.ALL_INT;
                    } else {
                        rynVar = new ryn(this, continuation);
                    }
                } else {
                    rynVar = new ryn(this, continuation);
                }
                Object obj4 = rynVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = rynVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    znm znmVar4 = new znm(addVar, b3);
                    rynVar.i = 1;
                    if (ycdVar.collect(znmVar4, rynVar) == vo6Var4) {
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
                if (continuation instanceof f0o) {
                    f0oVar = (f0o) continuation;
                    int i9 = f0oVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        f0oVar.i = i9 - Level.ALL_INT;
                    } else {
                        f0oVar = new f0o(this, continuation);
                    }
                } else {
                    f0oVar = new f0o(this, continuation);
                }
                Object obj5 = f0oVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = f0oVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    znm znmVar5 = new znm(addVar, (byte) 21);
                    f0oVar.i = 1;
                    if (ycdVar.collect(znmVar5, f0oVar) == vo6Var5) {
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
                if (continuation instanceof uko) {
                    ukoVar = (uko) continuation;
                    int i11 = ukoVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        ukoVar.i = i11 - Level.ALL_INT;
                    } else {
                        ukoVar = new uko(this, continuation);
                    }
                } else {
                    ukoVar = new uko(this, continuation);
                }
                Object obj6 = ukoVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = ukoVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    znm znmVar6 = new znm(addVar, b4);
                    ukoVar.i = 1;
                    if (ycdVar.collect(znmVar6, ukoVar) == vo6Var6) {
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
                if (continuation instanceof koo) {
                    kooVar = (koo) continuation;
                    int i13 = kooVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        kooVar.i = i13 - Level.ALL_INT;
                    } else {
                        kooVar = new koo(this, continuation);
                    }
                } else {
                    kooVar = new koo(this, continuation);
                }
                Object obj7 = kooVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = kooVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    znm znmVar7 = new znm(addVar, b8);
                    kooVar.i = 1;
                    if (ycdVar.collect(znmVar7, kooVar) == vo6Var7) {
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
                if (continuation instanceof cpo) {
                    cpoVar = (cpo) continuation;
                    int i15 = cpoVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        cpoVar.i = i15 - Level.ALL_INT;
                    } else {
                        cpoVar = new cpo(this, continuation);
                    }
                } else {
                    cpoVar = new cpo(this, continuation);
                }
                Object obj8 = cpoVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = cpoVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    qoo qooVar = new qoo(addVar, (byte) 3);
                    cpoVar.i = 1;
                    if (ycdVar.collect(qooVar, cpoVar) == vo6Var8) {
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
                if (continuation instanceof gpo) {
                    gpoVar = (gpo) continuation;
                    int i17 = gpoVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        gpoVar.i = i17 - Level.ALL_INT;
                    } else {
                        gpoVar = new gpo(this, continuation);
                    }
                } else {
                    gpoVar = new gpo(this, continuation);
                }
                Object obj9 = gpoVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = gpoVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    qoo qooVar2 = new qoo(addVar, (byte) 4);
                    gpoVar.i = 1;
                    if (ycdVar.collect(qooVar2, gpoVar) == vo6Var9) {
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
                if (continuation instanceof vcp) {
                    vcpVar = (vcp) continuation;
                    int i19 = vcpVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        vcpVar.i = i19 - Level.ALL_INT;
                    } else {
                        vcpVar = new vcp(this, continuation);
                    }
                } else {
                    vcpVar = new vcp(this, continuation);
                }
                Object obj10 = vcpVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = vcpVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    qoo qooVar3 = new qoo(addVar, (byte) 8);
                    vcpVar.i = 1;
                    if (ycdVar.collect(qooVar3, vcpVar) == vo6Var10) {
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
                if (continuation instanceof r1q) {
                    r1qVar = (r1q) continuation;
                    int i21 = r1qVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        r1qVar.i = i21 - Level.ALL_INT;
                    } else {
                        r1qVar = new r1q(this, continuation);
                    }
                } else {
                    r1qVar = new r1q(this, continuation);
                }
                Object obj11 = r1qVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = r1qVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    qoo qooVar4 = new qoo(addVar, (byte) 15);
                    r1qVar.i = 1;
                    if (ycdVar.collect(qooVar4, r1qVar) == vo6Var11) {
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
                if (continuation instanceof t1q) {
                    t1qVar = (t1q) continuation;
                    int i23 = t1qVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        t1qVar.i = i23 - Level.ALL_INT;
                    } else {
                        t1qVar = new t1q(this, continuation);
                    }
                } else {
                    t1qVar = new t1q(this, continuation);
                }
                Object obj12 = t1qVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = t1qVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    qoo qooVar5 = new qoo(addVar, b2);
                    t1qVar.i = 1;
                    if (ycdVar.collect(qooVar5, t1qVar) == vo6Var12) {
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
                if (continuation instanceof w1q) {
                    w1qVar = (w1q) continuation;
                    int i25 = w1qVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        w1qVar.i = i25 - Level.ALL_INT;
                    } else {
                        w1qVar = new w1q(this, continuation);
                    }
                } else {
                    w1qVar = new w1q(this, continuation);
                }
                Object obj13 = w1qVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = w1qVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    qoo qooVar6 = new qoo(addVar, b3);
                    w1qVar.i = 1;
                    if (ycdVar.collect(qooVar6, w1qVar) == vo6Var13) {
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
                if (continuation instanceof czr) {
                    czrVar = (czr) continuation;
                    int i27 = czrVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        czrVar.i = i27 - Level.ALL_INT;
                    } else {
                        czrVar = new czr(this, continuation);
                    }
                } else {
                    czrVar = new czr(this, continuation);
                }
                Object obj14 = czrVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = czrVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    qoo qooVar7 = new qoo(addVar, (byte) 19);
                    czrVar.i = 1;
                    if (ycdVar.collect(qooVar7, czrVar) == vo6Var14) {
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
                if (continuation instanceof z7s) {
                    z7sVar = (z7s) continuation;
                    int i29 = z7sVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        z7sVar.i = i29 - Level.ALL_INT;
                    } else {
                        z7sVar = new z7s(this, continuation);
                    }
                } else {
                    z7sVar = new z7s(this, continuation);
                }
                Object obj15 = z7sVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = z7sVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    qoo qooVar8 = new qoo(addVar, b5);
                    z7sVar.i = 1;
                    if (ycdVar.collect(qooVar8, z7sVar) == vo6Var15) {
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
                if (continuation instanceof b8s) {
                    b8sVar = (b8s) continuation;
                    int i31 = b8sVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        b8sVar.i = i31 - Level.ALL_INT;
                    } else {
                        b8sVar = new b8s(this, continuation);
                    }
                } else {
                    b8sVar = new b8s(this, continuation);
                }
                Object obj16 = b8sVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = b8sVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    qoo qooVar9 = new qoo(addVar, b4);
                    b8sVar.i = 1;
                    if (ycdVar.collect(qooVar9, b8sVar) == vo6Var16) {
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
                if (continuation instanceof d8s) {
                    d8sVar = (d8s) continuation;
                    int i33 = d8sVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        d8sVar.i = i33 - Level.ALL_INT;
                    } else {
                        d8sVar = new d8s(this, continuation);
                    }
                } else {
                    d8sVar = new d8s(this, continuation);
                }
                Object obj17 = d8sVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = d8sVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    qoo qooVar10 = new qoo(addVar, b6);
                    d8sVar.i = 1;
                    if (ycdVar.collect(qooVar10, d8sVar) == vo6Var17) {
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
                if (continuation instanceof f8s) {
                    f8sVar = (f8s) continuation;
                    int i35 = f8sVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        f8sVar.i = i35 - Level.ALL_INT;
                    } else {
                        f8sVar = new f8s(this, continuation);
                    }
                } else {
                    f8sVar = new f8s(this, continuation);
                }
                Object obj18 = f8sVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = f8sVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    qoo qooVar11 = new qoo(addVar, b7);
                    f8sVar.i = 1;
                    if (ycdVar.collect(qooVar11, f8sVar) == vo6Var18) {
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
                if (continuation instanceof t8s) {
                    t8sVar = (t8s) continuation;
                    int i37 = t8sVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        t8sVar.i = i37 - Level.ALL_INT;
                    } else {
                        t8sVar = new t8s(this, continuation);
                    }
                } else {
                    t8sVar = new t8s(this, continuation);
                }
                Object obj19 = t8sVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = t8sVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    qoo qooVar12 = new qoo(addVar, b8);
                    t8sVar.i = 1;
                    if (ycdVar.collect(qooVar12, t8sVar) == vo6Var19) {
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
                if (continuation instanceof jes) {
                    jesVar = (jes) continuation;
                    int i39 = jesVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        jesVar.i = i39 - Level.ALL_INT;
                    } else {
                        jesVar = new jes(this, continuation);
                    }
                } else {
                    jesVar = new jes(this, continuation);
                }
                Object obj20 = jesVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = jesVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    s9s s9sVar = new s9s(addVar, b5);
                    jesVar.i = 1;
                    if (ycdVar.collect(s9sVar, jesVar) == vo6Var20) {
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
                if (continuation instanceof nes) {
                    nesVar = (nes) continuation;
                    int i41 = nesVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        nesVar.i = i41 - Level.ALL_INT;
                    } else {
                        nesVar = new nes(this, continuation);
                    }
                } else {
                    nesVar = new nes(this, continuation);
                }
                Object obj21 = nesVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = nesVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    s9s s9sVar2 = new s9s(addVar, b6);
                    nesVar.i = 1;
                    if (ycdVar.collect(s9sVar2, nesVar) == vo6Var21) {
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
                if (continuation instanceof zes) {
                    zesVar = (zes) continuation;
                    int i43 = zesVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        zesVar.i = i43 - Level.ALL_INT;
                    } else {
                        zesVar = new zes(this, continuation);
                    }
                } else {
                    zesVar = new zes(this, continuation);
                }
                Object obj22 = zesVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = zesVar.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    s9s s9sVar3 = new s9s(addVar, b7);
                    zesVar.i = 1;
                    if (ycdVar.collect(s9sVar3, zesVar) == vo6Var22) {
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
                if (continuation instanceof bfs) {
                    bfsVar = (bfs) continuation;
                    int i45 = bfsVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        bfsVar.i = i45 - Level.ALL_INT;
                    } else {
                        bfsVar = new bfs(this, continuation);
                    }
                } else {
                    bfsVar = new bfs(this, continuation);
                }
                Object obj23 = bfsVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = bfsVar.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    s9s s9sVar4 = new s9s(addVar, (byte) 26);
                    bfsVar.i = 1;
                    if (ycdVar.collect(s9sVar4, bfsVar) == vo6Var23) {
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
                if (continuation instanceof tfs) {
                    tfsVar = (tfs) continuation;
                    int i47 = tfsVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        tfsVar.i = i47 - Level.ALL_INT;
                    } else {
                        tfsVar = new tfs(this, continuation);
                    }
                } else {
                    tfsVar = new tfs(this, continuation);
                }
                Object obj24 = tfsVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = tfsVar.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    s9s s9sVar5 = new s9s(addVar, (byte) 27);
                    tfsVar.i = 1;
                    if (ycdVar.collect(s9sVar5, tfsVar) == vo6Var24) {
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
                if (continuation instanceof vfs) {
                    vfsVar = (vfs) continuation;
                    int i49 = vfsVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        vfsVar.i = i49 - Level.ALL_INT;
                    } else {
                        vfsVar = new vfs(this, continuation);
                    }
                } else {
                    vfsVar = new vfs(this, continuation);
                }
                Object obj25 = vfsVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = vfsVar.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    s9s s9sVar6 = new s9s(addVar, b8);
                    vfsVar.i = 1;
                    if (ycdVar.collect(s9sVar6, vfsVar) == vo6Var25) {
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
                if (continuation instanceof egs) {
                    egsVar = (egs) continuation;
                    int i51 = egsVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        egsVar.i = i51 - Level.ALL_INT;
                    } else {
                        egsVar = new egs(this, continuation);
                    }
                } else {
                    egsVar = new egs(this, continuation);
                }
                Object obj26 = egsVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = egsVar.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    s9s s9sVar7 = new s9s(addVar, (byte) 29);
                    egsVar.i = 1;
                    if (ycdVar.collect(s9sVar7, egsVar) == vo6Var26) {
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
                if (continuation instanceof vgs) {
                    vgsVar = (vgs) continuation;
                    int i53 = vgsVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        vgsVar.i = i53 - Level.ALL_INT;
                    } else {
                        vgsVar = new vgs(this, continuation);
                    }
                } else {
                    vgsVar = new vgs(this, continuation);
                }
                Object obj27 = vgsVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = vgsVar.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    xgs xgsVar = new xgs(addVar, (byte) 0);
                    vgsVar.i = 1;
                    if (ycdVar.collect(xgsVar, vgsVar) == vo6Var27) {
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
                if (continuation instanceof ygs) {
                    ygsVar = (ygs) continuation;
                    int i55 = ygsVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        ygsVar.i = i55 - Level.ALL_INT;
                    } else {
                        ygsVar = new ygs(this, continuation);
                    }
                } else {
                    ygsVar = new ygs(this, continuation);
                }
                Object obj28 = ygsVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = ygsVar.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    xgs xgsVar2 = new xgs(addVar, b9);
                    ygsVar.i = 1;
                    if (ycdVar.collect(xgsVar2, ygsVar) == vo6Var28) {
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
                if (continuation instanceof mft) {
                    mftVar = (mft) continuation;
                    int i57 = mftVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        mftVar.i = i57 - Level.ALL_INT;
                    } else {
                        mftVar = new mft(this, continuation);
                    }
                } else {
                    mftVar = new mft(this, continuation);
                }
                Object obj29 = mftVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = mftVar.i;
                if (i58 == 0) {
                    hzg.W(obj29);
                    xgs xgsVar3 = new xgs(addVar, (byte) 14);
                    mftVar.i = 1;
                    if (ycdVar.collect(xgsVar3, mftVar) == vo6Var29) {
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
                if (continuation instanceof qhu) {
                    qhuVar = (qhu) continuation;
                    int i59 = qhuVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        qhuVar.i = i59 - Level.ALL_INT;
                    } else {
                        qhuVar = new qhu(this, continuation);
                    }
                } else {
                    qhuVar = new qhu(this, continuation);
                }
                Object obj30 = qhuVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = qhuVar.i;
                if (i60 == 0) {
                    hzg.W(obj30);
                    xgs xgsVar4 = new xgs(addVar, b8);
                    qhuVar.i = 1;
                    if (ycdVar.collect(xgsVar4, qhuVar) == vo6Var30) {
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
