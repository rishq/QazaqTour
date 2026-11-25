package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a90 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e1s c;

    public /* synthetic */ a90(e1s e1sVar, byte b) {
        this.b = b;
        this.c = e1sVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:137:0x0227  */
    /* JADX WARN: Code duplicated, block: B:153:0x0268  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:201:0x032a  */
    /* JADX WARN: Code duplicated, block: B:217:0x036a  */
    /* JADX WARN: Code duplicated, block: B:233:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:265:0x0429  */
    /* JADX WARN: Code duplicated, block: B:281:0x046a  */
    /* JADX WARN: Code duplicated, block: B:297:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:313:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:329:0x0528  */
    /* JADX WARN: Code duplicated, block: B:345:0x0567  */
    /* JADX WARN: Code duplicated, block: B:361:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:377:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128  */
    /* JADX WARN: Code duplicated, block: B:89:0x0168  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        y80 y80Var;
        vv4 vv4Var;
        z46 z46Var;
        pe9 pe9Var;
        g1a g1aVar;
        k2a k2aVar;
        ylg ylgVar;
        h9m h9mVar;
        k9m k9mVar;
        v9m v9mVar;
        x9m x9mVar;
        eem eemVar;
        iem iemVar;
        sem semVar;
        nim nimVar;
        mnm mnmVar;
        bom bomVar;
        pno pnoVar;
        eoo eooVar;
        jls jlsVar;
        d1w d1wVar;
        ud10 ud10Var;
        ae10 ae10Var;
        ce10 ce10Var;
        byte b = this.b;
        byte b2 = 20;
        byte b3 = 23;
        byte b4 = 25;
        byte b5 = 17;
        e1s e1sVar = this.c;
        byte b6 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof y80) {
                    y80Var = (y80) continuation;
                    int i = y80Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        y80Var.i = i - Level.ALL_INT;
                    } else {
                        y80Var = new y80(this, continuation);
                    }
                } else {
                    y80Var = new y80(this, continuation);
                }
                Object obj = y80Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = y80Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    j0 j0Var = new j0(addVar, (byte) 8);
                    y80Var.i = 1;
                    if (e1sVar.b.collect(j0Var, y80Var) == vo6Var) {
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
                if (continuation instanceof vv4) {
                    vv4Var = (vv4) continuation;
                    int i3 = vv4Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        vv4Var.i = i3 - Level.ALL_INT;
                    } else {
                        vv4Var = new vv4(this, continuation);
                    }
                } else {
                    vv4Var = new vv4(this, continuation);
                }
                Object obj2 = vv4Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = vv4Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    j0 j0Var2 = new j0(addVar, (byte) 27);
                    vv4Var.i = 1;
                    if (e1sVar.b.collect(j0Var2, vv4Var) == vo6Var2) {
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
                if (continuation instanceof z46) {
                    z46Var = (z46) continuation;
                    int i5 = z46Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        z46Var.i = i5 - Level.ALL_INT;
                    } else {
                        z46Var = new z46(this, continuation);
                    }
                } else {
                    z46Var = new z46(this, continuation);
                }
                Object obj3 = z46Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = z46Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    j85 j85Var = new j85(addVar, b5);
                    z46Var.i = 1;
                    if (e1sVar.b.collect(j85Var, z46Var) == vo6Var3) {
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
                if (continuation instanceof pe9) {
                    pe9Var = (pe9) continuation;
                    int i7 = pe9Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        pe9Var.i = i7 - Level.ALL_INT;
                    } else {
                        pe9Var = new pe9(this, continuation);
                    }
                } else {
                    pe9Var = new pe9(this, continuation);
                }
                Object obj4 = pe9Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = pe9Var.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    cp7 cp7Var = new cp7(addVar, b2);
                    pe9Var.i = 1;
                    if (e1sVar.b.collect(cp7Var, pe9Var) == vo6Var4) {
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
                if (continuation instanceof g1a) {
                    g1aVar = (g1a) continuation;
                    int i9 = g1aVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        g1aVar.i = i9 - Level.ALL_INT;
                    } else {
                        g1aVar = new g1a(this, continuation);
                    }
                } else {
                    g1aVar = new g1a(this, continuation);
                }
                Object obj5 = g1aVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = g1aVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    cp7 cp7Var2 = new cp7(addVar, b3);
                    g1aVar.i = 1;
                    if (e1sVar.b.collect(cp7Var2, g1aVar) == vo6Var5) {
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
                if (continuation instanceof k2a) {
                    k2aVar = (k2a) continuation;
                    int i11 = k2aVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        k2aVar.i = i11 - Level.ALL_INT;
                    } else {
                        k2aVar = new k2a(this, continuation);
                    }
                } else {
                    k2aVar = new k2a(this, continuation);
                }
                Object obj6 = k2aVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = k2aVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    cp7 cp7Var3 = new cp7(addVar, b4);
                    k2aVar.i = 1;
                    if (e1sVar.b.collect(cp7Var3, k2aVar) == vo6Var6) {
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
                if (continuation instanceof ylg) {
                    ylgVar = (ylg) continuation;
                    int i13 = ylgVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        ylgVar.i = i13 - Level.ALL_INT;
                    } else {
                        ylgVar = new ylg(this, continuation);
                    }
                } else {
                    ylgVar = new ylg(this, continuation);
                }
                Object obj7 = ylgVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = ylgVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    kgg kggVar = new kgg(addVar, (byte) 3);
                    ylgVar.i = 1;
                    if (e1sVar.b.collect(kggVar, ylgVar) == vo6Var7) {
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
                if (continuation instanceof h9m) {
                    h9mVar = (h9m) continuation;
                    int i15 = h9mVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        h9mVar.i = i15 - Level.ALL_INT;
                    } else {
                        h9mVar = new h9m(this, continuation);
                    }
                } else {
                    h9mVar = new h9m(this, continuation);
                }
                Object obj8 = h9mVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = h9mVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    mnl mnlVar = new mnl(addVar, (byte) 19);
                    h9mVar.i = 1;
                    if (e1sVar.b.collect(mnlVar, h9mVar) == vo6Var8) {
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
                if (continuation instanceof k9m) {
                    k9mVar = (k9m) continuation;
                    int i17 = k9mVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        k9mVar.i = i17 - Level.ALL_INT;
                    } else {
                        k9mVar = new k9m(this, continuation);
                    }
                } else {
                    k9mVar = new k9m(this, continuation);
                }
                Object obj9 = k9mVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = k9mVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    mnl mnlVar2 = new mnl(addVar, b2);
                    k9mVar.i = 1;
                    if (e1sVar.b.collect(mnlVar2, k9mVar) == vo6Var9) {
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
                if (continuation instanceof v9m) {
                    v9mVar = (v9m) continuation;
                    int i19 = v9mVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        v9mVar.i = i19 - Level.ALL_INT;
                    } else {
                        v9mVar = new v9m(this, continuation);
                    }
                } else {
                    v9mVar = new v9m(this, continuation);
                }
                Object obj10 = v9mVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = v9mVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    mnl mnlVar3 = new mnl(addVar, (byte) 22);
                    v9mVar.i = 1;
                    if (e1sVar.b.collect(mnlVar3, v9mVar) == vo6Var10) {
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
                if (continuation instanceof x9m) {
                    x9mVar = (x9m) continuation;
                    int i21 = x9mVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        x9mVar.i = i21 - Level.ALL_INT;
                    } else {
                        x9mVar = new x9m(this, continuation);
                    }
                } else {
                    x9mVar = new x9m(this, continuation);
                }
                Object obj11 = x9mVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = x9mVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    mnl mnlVar4 = new mnl(addVar, b3);
                    x9mVar.i = 1;
                    if (e1sVar.b.collect(mnlVar4, x9mVar) == vo6Var11) {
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
                if (continuation instanceof eem) {
                    eemVar = (eem) continuation;
                    int i23 = eemVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        eemVar.i = i23 - Level.ALL_INT;
                    } else {
                        eemVar = new eem(this, continuation);
                    }
                } else {
                    eemVar = new eem(this, continuation);
                }
                Object obj12 = eemVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = eemVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    jcm jcmVar = new jcm(addVar, (byte) 6);
                    eemVar.i = 1;
                    if (e1sVar.b.collect(jcmVar, eemVar) == vo6Var12) {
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
                if (continuation instanceof iem) {
                    iemVar = (iem) continuation;
                    int i25 = iemVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        iemVar.i = i25 - Level.ALL_INT;
                    } else {
                        iemVar = new iem(this, continuation);
                    }
                } else {
                    iemVar = new iem(this, continuation);
                }
                Object obj13 = iemVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = iemVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    jcm jcmVar2 = new jcm(addVar, (byte) 7);
                    iemVar.i = 1;
                    if (e1sVar.b.collect(jcmVar2, iemVar) == vo6Var13) {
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
                if (continuation instanceof sem) {
                    semVar = (sem) continuation;
                    int i27 = semVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        semVar.i = i27 - Level.ALL_INT;
                    } else {
                        semVar = new sem(this, continuation);
                    }
                } else {
                    semVar = new sem(this, continuation);
                }
                Object obj14 = semVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = semVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    jcm jcmVar3 = new jcm(addVar, (byte) 11);
                    semVar.i = 1;
                    if (e1sVar.b.collect(jcmVar3, semVar) == vo6Var14) {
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
                if (continuation instanceof nim) {
                    nimVar = (nim) continuation;
                    int i29 = nimVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        nimVar.i = i29 - Level.ALL_INT;
                    } else {
                        nimVar = new nim(this, continuation);
                    }
                } else {
                    nimVar = new nim(this, continuation);
                }
                Object obj15 = nimVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = nimVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    jcm jcmVar4 = new jcm(addVar, (byte) 18);
                    nimVar.i = 1;
                    if (e1sVar.b.collect(jcmVar4, nimVar) == vo6Var15) {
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
                if (continuation instanceof mnm) {
                    mnmVar = (mnm) continuation;
                    int i31 = mnmVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        mnmVar.i = i31 - Level.ALL_INT;
                    } else {
                        mnmVar = new mnm(this, continuation);
                    }
                } else {
                    mnmVar = new mnm(this, continuation);
                }
                Object obj16 = mnmVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = mnmVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    jcm jcmVar5 = new jcm(addVar, (byte) 28);
                    mnmVar.i = 1;
                    if (e1sVar.b.collect(jcmVar5, mnmVar) == vo6Var16) {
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
                if (continuation instanceof bom) {
                    bomVar = (bom) continuation;
                    int i33 = bomVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        bomVar.i = i33 - Level.ALL_INT;
                    } else {
                        bomVar = new bom(this, continuation);
                    }
                } else {
                    bomVar = new bom(this, continuation);
                }
                Object obj17 = bomVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = bomVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    znm znmVar = new znm(addVar, b6);
                    bomVar.i = 1;
                    if (e1sVar.b.collect(znmVar, bomVar) == vo6Var17) {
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
                if (continuation instanceof pno) {
                    pnoVar = (pno) continuation;
                    int i35 = pnoVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        pnoVar.i = i35 - Level.ALL_INT;
                    } else {
                        pnoVar = new pno(this, continuation);
                    }
                } else {
                    pnoVar = new pno(this, continuation);
                }
                Object obj18 = pnoVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = pnoVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    znm znmVar2 = new znm(addVar, (byte) 24);
                    pnoVar.i = 1;
                    if (e1sVar.b.collect(znmVar2, pnoVar) == vo6Var18) {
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
                if (continuation instanceof eoo) {
                    eooVar = (eoo) continuation;
                    int i37 = eooVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        eooVar.i = i37 - Level.ALL_INT;
                    } else {
                        eooVar = new eoo(this, continuation);
                    }
                } else {
                    eooVar = new eoo(this, continuation);
                }
                Object obj19 = eooVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = eooVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    znm znmVar3 = new znm(addVar, b4);
                    eooVar.i = 1;
                    if (e1sVar.b.collect(znmVar3, eooVar) == vo6Var19) {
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
                if (continuation instanceof jls) {
                    jlsVar = (jls) continuation;
                    int i39 = jlsVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        jlsVar.i = i39 - Level.ALL_INT;
                    } else {
                        jlsVar = new jls(this, continuation);
                    }
                } else {
                    jlsVar = new jls(this, continuation);
                }
                Object obj20 = jlsVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = jlsVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    xgs xgsVar = new xgs(addVar, (byte) 2);
                    jlsVar.i = 1;
                    if (e1sVar.b.collect(xgsVar, jlsVar) == vo6Var20) {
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
                if (continuation instanceof d1w) {
                    d1wVar = (d1w) continuation;
                    int i41 = d1wVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        d1wVar.i = i41 - Level.ALL_INT;
                    } else {
                        d1wVar = new d1w(this, continuation);
                    }
                } else {
                    d1wVar = new d1w(this, continuation);
                }
                Object obj21 = d1wVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = d1wVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    inu inuVar = new inu(addVar, (byte) 10);
                    d1wVar.i = 1;
                    if (e1sVar.b.collect(inuVar, d1wVar) == vo6Var21) {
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
                if (continuation instanceof ud10) {
                    ud10Var = (ud10) continuation;
                    int i43 = ud10Var.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        ud10Var.i = i43 - Level.ALL_INT;
                    } else {
                        ud10Var = new ud10(this, continuation);
                    }
                } else {
                    ud10Var = new ud10(this, continuation);
                }
                Object obj22 = ud10Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = ud10Var.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    m500 m500Var = new m500(addVar, (byte) 15);
                    ud10Var.i = 1;
                    if (e1sVar.b.collect(m500Var, ud10Var) == vo6Var22) {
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
                if (continuation instanceof ae10) {
                    ae10Var = (ae10) continuation;
                    int i45 = ae10Var.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        ae10Var.i = i45 - Level.ALL_INT;
                    } else {
                        ae10Var = new ae10(this, continuation);
                    }
                } else {
                    ae10Var = new ae10(this, continuation);
                }
                Object obj23 = ae10Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = ae10Var.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    m500 m500Var2 = new m500(addVar, (byte) 16);
                    ae10Var.i = 1;
                    if (e1sVar.b.collect(m500Var2, ae10Var) == vo6Var23) {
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
                if (continuation instanceof ce10) {
                    ce10Var = (ce10) continuation;
                    int i47 = ce10Var.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        ce10Var.i = i47 - Level.ALL_INT;
                    } else {
                        ce10Var = new ce10(this, continuation);
                    }
                } else {
                    ce10Var = new ce10(this, continuation);
                }
                Object obj24 = ce10Var.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = ce10Var.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    m500 m500Var3 = new m500(addVar, b5);
                    ce10Var.i = 1;
                    if (e1sVar.b.collect(m500Var3, ce10Var) == vo6Var24) {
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
