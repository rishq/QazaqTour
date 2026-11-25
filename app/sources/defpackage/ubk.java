package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ubk implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;

    public /* synthetic */ ubk(ycd ycdVar, byte b) {
        this.b = b;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:137:0x0232  */
    /* JADX WARN: Code duplicated, block: B:153:0x0271  */
    /* JADX WARN: Code duplicated, block: B:169:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:201:0x032e  */
    /* JADX WARN: Code duplicated, block: B:217:0x036f  */
    /* JADX WARN: Code duplicated, block: B:233:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:265:0x0430  */
    /* JADX WARN: Code duplicated, block: B:281:0x046f  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:313:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:329:0x052e  */
    /* JADX WARN: Code duplicated, block: B:345:0x056d  */
    /* JADX WARN: Code duplicated, block: B:361:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:377:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:393:0x062c  */
    /* JADX WARN: Code duplicated, block: B:409:0x066b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:425:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:441:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        hwk hwkVar;
        pwk pwkVar;
        znl znlVar;
        lql lqlVar;
        x4m x4mVar;
        l5m l5mVar;
        x5m x5mVar;
        c6m c6mVar;
        n6m n6mVar;
        a8m a8mVar;
        i8m i8mVar;
        k8m k8mVar;
        m8m m8mVar;
        o8m o8mVar;
        s9m s9mVar;
        zbm zbmVar;
        vdm vdmVar;
        qem qemVar;
        yem yemVar;
        afm afmVar;
        cfm cfmVar;
        gjm gjmVar;
        bkm bkmVar;
        jkm jkmVar;
        hmm hmmVar;
        orm ormVar;
        bsm bsmVar;
        i0n i0nVar;
        byte b = this.b;
        byte b2 = 18;
        byte b3 = 5;
        byte b4 = 10;
        byte b5 = 14;
        byte b6 = 15;
        byte b7 = 16;
        byte b8 = 22;
        byte b9 = 3;
        byte b10 = 6;
        byte b11 = 1;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                Object objCollect = ycdVar.collect(new m1j(addVar, (byte) 17), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 1:
                Object objCollect2 = ycdVar.collect(new m1j(addVar, b2), continuation);
                return objCollect2 == vo6.COROUTINE_SUSPENDED ? objCollect2 : Unit.a;
            case 2:
                if (continuation instanceof hwk) {
                    hwkVar = (hwk) continuation;
                    int i = hwkVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        hwkVar.i = i - Level.ALL_INT;
                    } else {
                        hwkVar = new hwk(this, continuation);
                    }
                } else {
                    hwkVar = new hwk(this, continuation);
                }
                Object obj = hwkVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = hwkVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    m1j m1jVar = new m1j(addVar, b8);
                    hwkVar.i = 1;
                    if (ycdVar.collect(m1jVar, hwkVar) == vo6Var) {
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
            case 3:
                if (continuation instanceof pwk) {
                    pwkVar = (pwk) continuation;
                    int i3 = pwkVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        pwkVar.i = i3 - Level.ALL_INT;
                    } else {
                        pwkVar = new pwk(this, continuation);
                    }
                } else {
                    pwkVar = new pwk(this, continuation);
                }
                Object obj2 = pwkVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = pwkVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    m1j m1jVar2 = new m1j(addVar, (byte) 23);
                    pwkVar.i = 1;
                    if (ycdVar.collect(m1jVar2, pwkVar) == vo6Var2) {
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
            case 4:
                if (continuation instanceof znl) {
                    znlVar = (znl) continuation;
                    int i5 = znlVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        znlVar.i = i5 - Level.ALL_INT;
                    } else {
                        znlVar = new znl(this, continuation);
                    }
                } else {
                    znlVar = new znl(this, continuation);
                }
                Object obj3 = znlVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = znlVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    mnl mnlVar = new mnl(addVar, b11);
                    znlVar.i = 1;
                    if (ycdVar.collect(mnlVar, znlVar) == vo6Var3) {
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
            case 5:
                if (continuation instanceof lql) {
                    lqlVar = (lql) continuation;
                    int i7 = lqlVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        lqlVar.i = i7 - Level.ALL_INT;
                    } else {
                        lqlVar = new lql(this, continuation);
                    }
                } else {
                    lqlVar = new lql(this, continuation);
                }
                Object obj4 = lqlVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = lqlVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    mnl mnlVar2 = new mnl(addVar, b9);
                    lqlVar.i = 1;
                    if (ycdVar.collect(mnlVar2, lqlVar) == vo6Var4) {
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
            case 6:
                if (continuation instanceof x4m) {
                    x4mVar = (x4m) continuation;
                    int i9 = x4mVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        x4mVar.i = i9 - Level.ALL_INT;
                    } else {
                        x4mVar = new x4m(this, continuation);
                    }
                } else {
                    x4mVar = new x4m(this, continuation);
                }
                Object obj5 = x4mVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = x4mVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    mnl mnlVar3 = new mnl(addVar, b3);
                    x4mVar.i = 1;
                    if (ycdVar.collect(mnlVar3, x4mVar) == vo6Var5) {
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
            case 7:
                if (continuation instanceof l5m) {
                    l5mVar = (l5m) continuation;
                    int i11 = l5mVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        l5mVar.i = i11 - Level.ALL_INT;
                    } else {
                        l5mVar = new l5m(this, continuation);
                    }
                } else {
                    l5mVar = new l5m(this, continuation);
                }
                Object obj6 = l5mVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = l5mVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    mnl mnlVar4 = new mnl(addVar, b10);
                    l5mVar.i = 1;
                    if (ycdVar.collect(mnlVar4, l5mVar) == vo6Var6) {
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
            case 8:
                if (continuation instanceof x5m) {
                    x5mVar = (x5m) continuation;
                    int i13 = x5mVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        x5mVar.i = i13 - Level.ALL_INT;
                    } else {
                        x5mVar = new x5m(this, continuation);
                    }
                } else {
                    x5mVar = new x5m(this, continuation);
                }
                Object obj7 = x5mVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = x5mVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    mnl mnlVar5 = new mnl(addVar, (byte) 8);
                    x5mVar.i = 1;
                    if (ycdVar.collect(mnlVar5, x5mVar) == vo6Var7) {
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
            case 9:
                if (continuation instanceof c6m) {
                    c6mVar = (c6m) continuation;
                    int i15 = c6mVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        c6mVar.i = i15 - Level.ALL_INT;
                    } else {
                        c6mVar = new c6m(this, continuation);
                    }
                } else {
                    c6mVar = new c6m(this, continuation);
                }
                Object obj8 = c6mVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = c6mVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    mnl mnlVar6 = new mnl(addVar, b4);
                    c6mVar.i = 1;
                    if (ycdVar.collect(mnlVar6, c6mVar) == vo6Var8) {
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
            case 10:
                if (continuation instanceof n6m) {
                    n6mVar = (n6m) continuation;
                    int i17 = n6mVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        n6mVar.i = i17 - Level.ALL_INT;
                    } else {
                        n6mVar = new n6m(this, continuation);
                    }
                } else {
                    n6mVar = new n6m(this, continuation);
                }
                Object obj9 = n6mVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = n6mVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    mnl mnlVar7 = new mnl(addVar, (byte) 12);
                    n6mVar.i = 1;
                    if (ycdVar.collect(mnlVar7, n6mVar) == vo6Var9) {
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
            case 11:
                if (continuation instanceof a8m) {
                    a8mVar = (a8m) continuation;
                    int i19 = a8mVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        a8mVar.i = i19 - Level.ALL_INT;
                    } else {
                        a8mVar = new a8m(this, continuation);
                    }
                } else {
                    a8mVar = new a8m(this, continuation);
                }
                Object obj10 = a8mVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = a8mVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    mnl mnlVar8 = new mnl(addVar, b5);
                    a8mVar.i = 1;
                    if (ycdVar.collect(mnlVar8, a8mVar) == vo6Var10) {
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
            case 12:
                if (continuation instanceof i8m) {
                    i8mVar = (i8m) continuation;
                    int i21 = i8mVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        i8mVar.i = i21 - Level.ALL_INT;
                    } else {
                        i8mVar = new i8m(this, continuation);
                    }
                } else {
                    i8mVar = new i8m(this, continuation);
                }
                Object obj11 = i8mVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = i8mVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    mnl mnlVar9 = new mnl(addVar, b6);
                    i8mVar.i = 1;
                    if (ycdVar.collect(mnlVar9, i8mVar) == vo6Var11) {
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
            case 13:
                if (continuation instanceof k8m) {
                    k8mVar = (k8m) continuation;
                    int i23 = k8mVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        k8mVar.i = i23 - Level.ALL_INT;
                    } else {
                        k8mVar = new k8m(this, continuation);
                    }
                } else {
                    k8mVar = new k8m(this, continuation);
                }
                Object obj12 = k8mVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = k8mVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    mnl mnlVar10 = new mnl(addVar, b7);
                    k8mVar.i = 1;
                    if (ycdVar.collect(mnlVar10, k8mVar) == vo6Var12) {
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
            case 14:
                if (continuation instanceof m8m) {
                    m8mVar = (m8m) continuation;
                    int i25 = m8mVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        m8mVar.i = i25 - Level.ALL_INT;
                    } else {
                        m8mVar = new m8m(this, continuation);
                    }
                } else {
                    m8mVar = new m8m(this, continuation);
                }
                Object obj13 = m8mVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = m8mVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    mnl mnlVar11 = new mnl(addVar, (byte) 17);
                    m8mVar.i = 1;
                    if (ycdVar.collect(mnlVar11, m8mVar) == vo6Var13) {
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
            case 15:
                if (continuation instanceof o8m) {
                    o8mVar = (o8m) continuation;
                    int i27 = o8mVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        o8mVar.i = i27 - Level.ALL_INT;
                    } else {
                        o8mVar = new o8m(this, continuation);
                    }
                } else {
                    o8mVar = new o8m(this, continuation);
                }
                Object obj14 = o8mVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = o8mVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    mnl mnlVar12 = new mnl(addVar, b2);
                    o8mVar.i = 1;
                    if (ycdVar.collect(mnlVar12, o8mVar) == vo6Var14) {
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
            case 16:
                if (continuation instanceof s9m) {
                    s9mVar = (s9m) continuation;
                    int i29 = s9mVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        s9mVar.i = i29 - Level.ALL_INT;
                    } else {
                        s9mVar = new s9m(this, continuation);
                    }
                } else {
                    s9mVar = new s9m(this, continuation);
                }
                Object obj15 = s9mVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = s9mVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    mnl mnlVar13 = new mnl(addVar, (byte) 21);
                    s9mVar.i = 1;
                    if (ycdVar.collect(mnlVar13, s9mVar) == vo6Var15) {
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
            case 17:
                if (continuation instanceof zbm) {
                    zbmVar = (zbm) continuation;
                    int i31 = zbmVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        zbmVar.i = i31 - Level.ALL_INT;
                    } else {
                        zbmVar = new zbm(this, continuation);
                    }
                } else {
                    zbmVar = new zbm(this, continuation);
                }
                Object obj16 = zbmVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = zbmVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    mnl mnlVar14 = new mnl(addVar, (byte) 26);
                    zbmVar.i = 1;
                    if (ycdVar.collect(mnlVar14, zbmVar) == vo6Var16) {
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
            case 18:
                if (continuation instanceof vdm) {
                    vdmVar = (vdm) continuation;
                    int i33 = vdmVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        vdmVar.i = i33 - Level.ALL_INT;
                    } else {
                        vdmVar = new vdm(this, continuation);
                    }
                } else {
                    vdmVar = new vdm(this, continuation);
                }
                Object obj17 = vdmVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = vdmVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    jcm jcmVar = new jcm(addVar, b3);
                    vdmVar.i = 1;
                    if (ycdVar.collect(jcmVar, vdmVar) == vo6Var17) {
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
            case 19:
                if (continuation instanceof qem) {
                    qemVar = (qem) continuation;
                    int i35 = qemVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        qemVar.i = i35 - Level.ALL_INT;
                    } else {
                        qemVar = new qem(this, continuation);
                    }
                } else {
                    qemVar = new qem(this, continuation);
                }
                Object obj18 = qemVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = qemVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    jcm jcmVar2 = new jcm(addVar, b4);
                    qemVar.i = 1;
                    if (ycdVar.collect(jcmVar2, qemVar) == vo6Var18) {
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
            case 20:
                if (continuation instanceof yem) {
                    yemVar = (yem) continuation;
                    int i37 = yemVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        yemVar.i = i37 - Level.ALL_INT;
                    } else {
                        yemVar = new yem(this, continuation);
                    }
                } else {
                    yemVar = new yem(this, continuation);
                }
                Object obj19 = yemVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = yemVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    jcm jcmVar3 = new jcm(addVar, b5);
                    yemVar.i = 1;
                    if (ycdVar.collect(jcmVar3, yemVar) == vo6Var19) {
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
            case 21:
                if (continuation instanceof afm) {
                    afmVar = (afm) continuation;
                    int i39 = afmVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        afmVar.i = i39 - Level.ALL_INT;
                    } else {
                        afmVar = new afm(this, continuation);
                    }
                } else {
                    afmVar = new afm(this, continuation);
                }
                Object obj20 = afmVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = afmVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    jcm jcmVar4 = new jcm(addVar, b6);
                    afmVar.i = 1;
                    if (ycdVar.collect(jcmVar4, afmVar) == vo6Var20) {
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
            case 22:
                if (continuation instanceof cfm) {
                    cfmVar = (cfm) continuation;
                    int i41 = cfmVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        cfmVar.i = i41 - Level.ALL_INT;
                    } else {
                        cfmVar = new cfm(this, continuation);
                    }
                } else {
                    cfmVar = new cfm(this, continuation);
                }
                Object obj21 = cfmVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = cfmVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    jcm jcmVar5 = new jcm(addVar, b7);
                    cfmVar.i = 1;
                    if (ycdVar.collect(jcmVar5, cfmVar) == vo6Var21) {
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
            case 23:
                if (continuation instanceof gjm) {
                    gjmVar = (gjm) continuation;
                    int i43 = gjmVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        gjmVar.i = i43 - Level.ALL_INT;
                    } else {
                        gjmVar = new gjm(this, continuation);
                    }
                } else {
                    gjmVar = new gjm(this, continuation);
                }
                Object obj22 = gjmVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = gjmVar.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    jcm jcmVar6 = new jcm(addVar, (byte) 19);
                    gjmVar.i = 1;
                    if (ycdVar.collect(jcmVar6, gjmVar) == vo6Var22) {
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
            case 24:
                if (continuation instanceof bkm) {
                    bkmVar = (bkm) continuation;
                    int i45 = bkmVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        bkmVar.i = i45 - Level.ALL_INT;
                    } else {
                        bkmVar = new bkm(this, continuation);
                    }
                } else {
                    bkmVar = new bkm(this, continuation);
                }
                Object obj23 = bkmVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = bkmVar.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    jcm jcmVar7 = new jcm(addVar, (byte) 20);
                    bkmVar.i = 1;
                    if (ycdVar.collect(jcmVar7, bkmVar) == vo6Var23) {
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
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof jkm) {
                    jkmVar = (jkm) continuation;
                    int i47 = jkmVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        jkmVar.i = i47 - Level.ALL_INT;
                    } else {
                        jkmVar = new jkm(this, continuation);
                    }
                } else {
                    jkmVar = new jkm(this, continuation);
                }
                Object obj24 = jkmVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = jkmVar.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    jcm jcmVar8 = new jcm(addVar, b8);
                    jkmVar.i = 1;
                    if (ycdVar.collect(jcmVar8, jkmVar) == vo6Var24) {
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
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof hmm) {
                    hmmVar = (hmm) continuation;
                    int i49 = hmmVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        hmmVar.i = i49 - Level.ALL_INT;
                    } else {
                        hmmVar = new hmm(this, continuation);
                    }
                } else {
                    hmmVar = new hmm(this, continuation);
                }
                Object obj25 = hmmVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = hmmVar.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    jcm jcmVar9 = new jcm(addVar, (byte) 27);
                    hmmVar.i = 1;
                    if (ycdVar.collect(jcmVar9, hmmVar) == vo6Var25) {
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
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof orm) {
                    ormVar = (orm) continuation;
                    int i51 = ormVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        ormVar.i = i51 - Level.ALL_INT;
                    } else {
                        ormVar = new orm(this, continuation);
                    }
                } else {
                    ormVar = new orm(this, continuation);
                }
                Object obj26 = ormVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = ormVar.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    znm znmVar = new znm(addVar, b9);
                    ormVar.i = 1;
                    if (ycdVar.collect(znmVar, ormVar) == vo6Var26) {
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
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof bsm) {
                    bsmVar = (bsm) continuation;
                    int i53 = bsmVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        bsmVar.i = i53 - Level.ALL_INT;
                    } else {
                        bsmVar = new bsm(this, continuation);
                    }
                } else {
                    bsmVar = new bsm(this, continuation);
                }
                Object obj27 = bsmVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = bsmVar.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    znm znmVar2 = new znm(addVar, (byte) 4);
                    bsmVar.i = 1;
                    if (ycdVar.collect(znmVar2, bsmVar) == vo6Var27) {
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
            default:
                if (continuation instanceof i0n) {
                    i0nVar = (i0n) continuation;
                    int i55 = i0nVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        i0nVar.i = i55 - Level.ALL_INT;
                    } else {
                        i0nVar = new i0n(this, continuation);
                    }
                } else {
                    i0nVar = new i0n(this, continuation);
                }
                Object obj28 = i0nVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = i0nVar.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    znm znmVar3 = new znm(addVar, b10);
                    i0nVar.i = 1;
                    if (ycdVar.collect(znmVar3, i0nVar) == vo6Var28) {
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
        }
    }
}
