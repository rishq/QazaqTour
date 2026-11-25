package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bdn implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ c6x c;

    public /* synthetic */ bdn(c6x c6xVar, byte b) {
        this.b = b;
        this.c = c6xVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x019a  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:137:0x0218  */
    /* JADX WARN: Code duplicated, block: B:153:0x0257  */
    /* JADX WARN: Code duplicated, block: B:169:0x0296  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:201:0x0314  */
    /* JADX WARN: Code duplicated, block: B:217:0x0351  */
    /* JADX WARN: Code duplicated, block: B:233:0x038f  */
    /* JADX WARN: Code duplicated, block: B:249:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:265:0x040b  */
    /* JADX WARN: Code duplicated, block: B:281:0x0449  */
    /* JADX WARN: Code duplicated, block: B:297:0x0487  */
    /* JADX WARN: Code duplicated, block: B:313:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:329:0x0502  */
    /* JADX WARN: Code duplicated, block: B:345:0x0540  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x011c  */
    /* JADX WARN: Code duplicated, block: B:89:0x015b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        zcn zcnVar;
        q9s q9sVar;
        t9s t9sVar;
        das dasVar;
        fas fasVar;
        has hasVar;
        jas jasVar;
        las lasVar;
        nas nasVar;
        pas pasVar;
        ras rasVar;
        tas tasVar;
        vas vasVar;
        xas xasVar;
        oft oftVar;
        qft qftVar;
        sft sftVar;
        uft uftVar;
        wft wftVar;
        yft yftVar;
        agt agtVar;
        cgt cgtVar;
        byte b = this.b;
        byte b2 = 8;
        c6x c6xVar = this.c;
        byte b3 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof zcn) {
                    zcnVar = (zcn) continuation;
                    int i = zcnVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        zcnVar.i = i - Level.ALL_INT;
                    } else {
                        zcnVar = new zcn(this, continuation);
                    }
                } else {
                    zcnVar = new zcn(this, continuation);
                }
                Object obj = zcnVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = zcnVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    znm znmVar = new znm(addVar, b2);
                    zcnVar.i = 1;
                    if (c6xVar.collect(znmVar, zcnVar) == vo6Var) {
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
                if (continuation instanceof q9s) {
                    q9sVar = (q9s) continuation;
                    int i3 = q9sVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        q9sVar.i = i3 - Level.ALL_INT;
                    } else {
                        q9sVar = new q9s(this, continuation);
                    }
                } else {
                    q9sVar = new q9s(this, continuation);
                }
                Object obj2 = q9sVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = q9sVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    s9s s9sVar = new s9s(addVar, (byte) 0);
                    q9sVar.i = 1;
                    if (c6xVar.collect(s9sVar, q9sVar) == vo6Var2) {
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
                if (continuation instanceof t9s) {
                    t9sVar = (t9s) continuation;
                    int i5 = t9sVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        t9sVar.i = i5 - Level.ALL_INT;
                    } else {
                        t9sVar = new t9s(this, continuation);
                    }
                } else {
                    t9sVar = new t9s(this, continuation);
                }
                Object obj3 = t9sVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = t9sVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    s9s s9sVar2 = new s9s(addVar, b3);
                    t9sVar.i = 1;
                    if (c6xVar.collect(s9sVar2, t9sVar) == vo6Var3) {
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
                if (continuation instanceof das) {
                    dasVar = (das) continuation;
                    int i7 = dasVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        dasVar.i = i7 - Level.ALL_INT;
                    } else {
                        dasVar = new das(this, continuation);
                    }
                } else {
                    dasVar = new das(this, continuation);
                }
                Object obj4 = dasVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = dasVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    s9s s9sVar3 = new s9s(addVar, (byte) 2);
                    dasVar.i = 1;
                    if (c6xVar.collect(s9sVar3, dasVar) == vo6Var4) {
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
                if (continuation instanceof fas) {
                    fasVar = (fas) continuation;
                    int i9 = fasVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        fasVar.i = i9 - Level.ALL_INT;
                    } else {
                        fasVar = new fas(this, continuation);
                    }
                } else {
                    fasVar = new fas(this, continuation);
                }
                Object obj5 = fasVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = fasVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    s9s s9sVar4 = new s9s(addVar, (byte) 3);
                    fasVar.i = 1;
                    if (c6xVar.collect(s9sVar4, fasVar) == vo6Var5) {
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
                if (continuation instanceof has) {
                    hasVar = (has) continuation;
                    int i11 = hasVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        hasVar.i = i11 - Level.ALL_INT;
                    } else {
                        hasVar = new has(this, continuation);
                    }
                } else {
                    hasVar = new has(this, continuation);
                }
                Object obj6 = hasVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = hasVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    s9s s9sVar5 = new s9s(addVar, (byte) 4);
                    hasVar.i = 1;
                    if (c6xVar.collect(s9sVar5, hasVar) == vo6Var6) {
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
                if (continuation instanceof jas) {
                    jasVar = (jas) continuation;
                    int i13 = jasVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        jasVar.i = i13 - Level.ALL_INT;
                    } else {
                        jasVar = new jas(this, continuation);
                    }
                } else {
                    jasVar = new jas(this, continuation);
                }
                Object obj7 = jasVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = jasVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    s9s s9sVar6 = new s9s(addVar, (byte) 5);
                    jasVar.i = 1;
                    if (c6xVar.collect(s9sVar6, jasVar) == vo6Var7) {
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
                if (continuation instanceof las) {
                    lasVar = (las) continuation;
                    int i15 = lasVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        lasVar.i = i15 - Level.ALL_INT;
                    } else {
                        lasVar = new las(this, continuation);
                    }
                } else {
                    lasVar = new las(this, continuation);
                }
                Object obj8 = lasVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = lasVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    s9s s9sVar7 = new s9s(addVar, (byte) 6);
                    lasVar.i = 1;
                    if (c6xVar.collect(s9sVar7, lasVar) == vo6Var8) {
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
                if (continuation instanceof nas) {
                    nasVar = (nas) continuation;
                    int i17 = nasVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        nasVar.i = i17 - Level.ALL_INT;
                    } else {
                        nasVar = new nas(this, continuation);
                    }
                } else {
                    nasVar = new nas(this, continuation);
                }
                Object obj9 = nasVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = nasVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    s9s s9sVar8 = new s9s(addVar, (byte) 7);
                    nasVar.i = 1;
                    if (c6xVar.collect(s9sVar8, nasVar) == vo6Var9) {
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
                if (continuation instanceof pas) {
                    pasVar = (pas) continuation;
                    int i19 = pasVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        pasVar.i = i19 - Level.ALL_INT;
                    } else {
                        pasVar = new pas(this, continuation);
                    }
                } else {
                    pasVar = new pas(this, continuation);
                }
                Object obj10 = pasVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = pasVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    s9s s9sVar9 = new s9s(addVar, b2);
                    pasVar.i = 1;
                    if (c6xVar.collect(s9sVar9, pasVar) == vo6Var10) {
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
                if (continuation instanceof ras) {
                    rasVar = (ras) continuation;
                    int i21 = rasVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        rasVar.i = i21 - Level.ALL_INT;
                    } else {
                        rasVar = new ras(this, continuation);
                    }
                } else {
                    rasVar = new ras(this, continuation);
                }
                Object obj11 = rasVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = rasVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    s9s s9sVar10 = new s9s(addVar, (byte) 9);
                    rasVar.i = 1;
                    if (c6xVar.collect(s9sVar10, rasVar) == vo6Var11) {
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
                if (continuation instanceof tas) {
                    tasVar = (tas) continuation;
                    int i23 = tasVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        tasVar.i = i23 - Level.ALL_INT;
                    } else {
                        tasVar = new tas(this, continuation);
                    }
                } else {
                    tasVar = new tas(this, continuation);
                }
                Object obj12 = tasVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = tasVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    s9s s9sVar11 = new s9s(addVar, (byte) 10);
                    tasVar.i = 1;
                    if (c6xVar.collect(s9sVar11, tasVar) == vo6Var12) {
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
                if (continuation instanceof vas) {
                    vasVar = (vas) continuation;
                    int i25 = vasVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        vasVar.i = i25 - Level.ALL_INT;
                    } else {
                        vasVar = new vas(this, continuation);
                    }
                } else {
                    vasVar = new vas(this, continuation);
                }
                Object obj13 = vasVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = vasVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    s9s s9sVar12 = new s9s(addVar, (byte) 11);
                    vasVar.i = 1;
                    if (c6xVar.collect(s9sVar12, vasVar) == vo6Var13) {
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
                if (continuation instanceof xas) {
                    xasVar = (xas) continuation;
                    int i27 = xasVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        xasVar.i = i27 - Level.ALL_INT;
                    } else {
                        xasVar = new xas(this, continuation);
                    }
                } else {
                    xasVar = new xas(this, continuation);
                }
                Object obj14 = xasVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = xasVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    s9s s9sVar13 = new s9s(addVar, (byte) 12);
                    xasVar.i = 1;
                    if (c6xVar.collect(s9sVar13, xasVar) == vo6Var14) {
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
                if (continuation instanceof oft) {
                    oftVar = (oft) continuation;
                    int i29 = oftVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        oftVar.i = i29 - Level.ALL_INT;
                    } else {
                        oftVar = new oft(this, continuation);
                    }
                } else {
                    oftVar = new oft(this, continuation);
                }
                Object obj15 = oftVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = oftVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    xgs xgsVar = new xgs(addVar, (byte) 15);
                    oftVar.i = 1;
                    if (c6xVar.collect(xgsVar, oftVar) == vo6Var15) {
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
                if (continuation instanceof qft) {
                    qftVar = (qft) continuation;
                    int i31 = qftVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        qftVar.i = i31 - Level.ALL_INT;
                    } else {
                        qftVar = new qft(this, continuation);
                    }
                } else {
                    qftVar = new qft(this, continuation);
                }
                Object obj16 = qftVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = qftVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    xgs xgsVar2 = new xgs(addVar, (byte) 16);
                    qftVar.i = 1;
                    if (c6xVar.collect(xgsVar2, qftVar) == vo6Var16) {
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
                if (continuation instanceof sft) {
                    sftVar = (sft) continuation;
                    int i33 = sftVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        sftVar.i = i33 - Level.ALL_INT;
                    } else {
                        sftVar = new sft(this, continuation);
                    }
                } else {
                    sftVar = new sft(this, continuation);
                }
                Object obj17 = sftVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = sftVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    xgs xgsVar3 = new xgs(addVar, (byte) 17);
                    sftVar.i = 1;
                    if (c6xVar.collect(xgsVar3, sftVar) == vo6Var17) {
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
                if (continuation instanceof uft) {
                    uftVar = (uft) continuation;
                    int i35 = uftVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        uftVar.i = i35 - Level.ALL_INT;
                    } else {
                        uftVar = new uft(this, continuation);
                    }
                } else {
                    uftVar = new uft(this, continuation);
                }
                Object obj18 = uftVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = uftVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    xgs xgsVar4 = new xgs(addVar, (byte) 18);
                    uftVar.i = 1;
                    if (c6xVar.collect(xgsVar4, uftVar) == vo6Var18) {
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
                if (continuation instanceof wft) {
                    wftVar = (wft) continuation;
                    int i37 = wftVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        wftVar.i = i37 - Level.ALL_INT;
                    } else {
                        wftVar = new wft(this, continuation);
                    }
                } else {
                    wftVar = new wft(this, continuation);
                }
                Object obj19 = wftVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = wftVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    xgs xgsVar5 = new xgs(addVar, (byte) 19);
                    wftVar.i = 1;
                    if (c6xVar.collect(xgsVar5, wftVar) == vo6Var19) {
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
                if (continuation instanceof yft) {
                    yftVar = (yft) continuation;
                    int i39 = yftVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        yftVar.i = i39 - Level.ALL_INT;
                    } else {
                        yftVar = new yft(this, continuation);
                    }
                } else {
                    yftVar = new yft(this, continuation);
                }
                Object obj20 = yftVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = yftVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    xgs xgsVar6 = new xgs(addVar, (byte) 20);
                    yftVar.i = 1;
                    if (c6xVar.collect(xgsVar6, yftVar) == vo6Var20) {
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
                if (continuation instanceof agt) {
                    agtVar = (agt) continuation;
                    int i41 = agtVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        agtVar.i = i41 - Level.ALL_INT;
                    } else {
                        agtVar = new agt(this, continuation);
                    }
                } else {
                    agtVar = new agt(this, continuation);
                }
                Object obj21 = agtVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = agtVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    xgs xgsVar7 = new xgs(addVar, (byte) 21);
                    agtVar.i = 1;
                    if (c6xVar.collect(xgsVar7, agtVar) == vo6Var21) {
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
            default:
                if (continuation instanceof cgt) {
                    cgtVar = (cgt) continuation;
                    int i43 = cgtVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        cgtVar.i = i43 - Level.ALL_INT;
                    } else {
                        cgtVar = new cgt(this, continuation);
                    }
                } else {
                    cgtVar = new cgt(this, continuation);
                }
                Object obj22 = cgtVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = cgtVar.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    xgs xgsVar8 = new xgs(addVar, (byte) 22);
                    cgtVar.i = 1;
                    if (c6xVar.collect(xgsVar8, cgtVar) == vo6Var22) {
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
        }
    }
}
