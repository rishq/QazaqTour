package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rwj implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1s c;

    public /* synthetic */ rwj(g1s g1sVar, byte b) {
        this.b = b;
        this.c = g1sVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:121:0x0203  */
    /* JADX WARN: Code duplicated, block: B:137:0x0245  */
    /* JADX WARN: Code duplicated, block: B:153:0x0287  */
    /* JADX WARN: Code duplicated, block: B:169:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:185:0x0309  */
    /* JADX WARN: Code duplicated, block: B:201:0x034b  */
    /* JADX WARN: Code duplicated, block: B:217:0x038e  */
    /* JADX WARN: Code duplicated, block: B:233:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:249:0x0412  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:265:0x0453  */
    /* JADX WARN: Code duplicated, block: B:281:0x0494  */
    /* JADX WARN: Code duplicated, block: B:297:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:313:0x0517  */
    /* JADX WARN: Code duplicated, block: B:329:0x0558  */
    /* JADX WARN: Code duplicated, block: B:345:0x0599  */
    /* JADX WARN: Code duplicated, block: B:361:0x05da  */
    /* JADX WARN: Code duplicated, block: B:377:0x061b  */
    /* JADX WARN: Code duplicated, block: B:393:0x065c  */
    /* JADX WARN: Code duplicated, block: B:409:0x069d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:425:0x06de  */
    /* JADX WARN: Code duplicated, block: B:441:0x071f  */
    /* JADX WARN: Code duplicated, block: B:457:0x0760  */
    /* JADX WARN: Code duplicated, block: B:473:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0140  */
    /* JADX WARN: Code duplicated, block: B:89:0x0181  */
    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        pwj pwjVar;
        swj swjVar;
        uwj uwjVar;
        l6m l6mVar;
        bcm bcmVar;
        fcm fcmVar;
        tdm tdmVar;
        oem oemVar;
        g0n g0nVar;
        ppn ppnVar;
        ioo iooVar;
        moo mooVar;
        ooo oooVar;
        uoo uooVar;
        udp udpVar;
        bzp bzpVar;
        v3s v3sVar;
        ybs ybsVar;
        nls nlsVar;
        pls plsVar;
        rls rlsVar;
        tls tlsVar;
        vls vlsVar;
        gms gmsVar;
        k0t k0tVar;
        m0t m0tVar;
        o0t o0tVar;
        u0t u0tVar;
        fnt fntVar;
        qtt qttVar;
        byte b = this.b;
        byte b2 = 27;
        byte b3 = 29;
        byte b4 = 14;
        byte b5 = 4;
        byte b6 = 5;
        byte b7 = 8;
        byte b8 = 10;
        byte b9 = 11;
        byte b10 = 9;
        g1s g1sVar = this.c;
        byte b11 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof pwj) {
                    pwjVar = (pwj) continuation;
                    int i = pwjVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        pwjVar.i = i - Level.ALL_INT;
                    } else {
                        pwjVar = new pwj(this, continuation);
                    }
                } else {
                    pwjVar = new pwj(this, continuation);
                }
                Object obj = pwjVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = pwjVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    m1j m1jVar = new m1j(addVar, b7);
                    pwjVar.i = 1;
                    if (g1sVar.b.collect(m1jVar, pwjVar) == vo6Var) {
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
                if (continuation instanceof swj) {
                    swjVar = (swj) continuation;
                    int i3 = swjVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        swjVar.i = i3 - Level.ALL_INT;
                    } else {
                        swjVar = new swj(this, continuation);
                    }
                } else {
                    swjVar = new swj(this, continuation);
                }
                Object obj2 = swjVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = swjVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    m1j m1jVar2 = new m1j(addVar, b10);
                    swjVar.i = 1;
                    if (g1sVar.b.collect(m1jVar2, swjVar) == vo6Var2) {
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
                if (continuation instanceof uwj) {
                    uwjVar = (uwj) continuation;
                    int i5 = uwjVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        uwjVar.i = i5 - Level.ALL_INT;
                    } else {
                        uwjVar = new uwj(this, continuation);
                    }
                } else {
                    uwjVar = new uwj(this, continuation);
                }
                Object obj3 = uwjVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = uwjVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    m1j m1jVar3 = new m1j(addVar, b8);
                    uwjVar.i = 1;
                    if (g1sVar.b.collect(m1jVar3, uwjVar) == vo6Var3) {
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
                if (continuation instanceof l6m) {
                    l6mVar = (l6m) continuation;
                    int i7 = l6mVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        l6mVar.i = i7 - Level.ALL_INT;
                    } else {
                        l6mVar = new l6m(this, continuation);
                    }
                } else {
                    l6mVar = new l6m(this, continuation);
                }
                Object obj4 = l6mVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = l6mVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    mnl mnlVar = new mnl(addVar, b9);
                    l6mVar.i = 1;
                    if (g1sVar.b.collect(mnlVar, l6mVar) == vo6Var4) {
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
                if (continuation instanceof bcm) {
                    bcmVar = (bcm) continuation;
                    int i9 = bcmVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        bcmVar.i = i9 - Level.ALL_INT;
                    } else {
                        bcmVar = new bcm(this, continuation);
                    }
                } else {
                    bcmVar = new bcm(this, continuation);
                }
                Object obj5 = bcmVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = bcmVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    mnl mnlVar2 = new mnl(addVar, b2);
                    bcmVar.i = 1;
                    if (g1sVar.b.collect(mnlVar2, bcmVar) == vo6Var5) {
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
                if (continuation instanceof fcm) {
                    fcmVar = (fcm) continuation;
                    int i11 = fcmVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        fcmVar.i = i11 - Level.ALL_INT;
                    } else {
                        fcmVar = new fcm(this, continuation);
                    }
                } else {
                    fcmVar = new fcm(this, continuation);
                }
                Object obj6 = fcmVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = fcmVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    mnl mnlVar3 = new mnl(addVar, b3);
                    fcmVar.i = 1;
                    if (g1sVar.b.collect(mnlVar3, fcmVar) == vo6Var6) {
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
                if (continuation instanceof tdm) {
                    tdmVar = (tdm) continuation;
                    int i13 = tdmVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        tdmVar.i = i13 - Level.ALL_INT;
                    } else {
                        tdmVar = new tdm(this, continuation);
                    }
                } else {
                    tdmVar = new tdm(this, continuation);
                }
                Object obj7 = tdmVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = tdmVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    jcm jcmVar = new jcm(addVar, b5);
                    tdmVar.i = 1;
                    if (g1sVar.b.collect(jcmVar, tdmVar) == vo6Var7) {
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
                if (continuation instanceof oem) {
                    oemVar = (oem) continuation;
                    int i15 = oemVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        oemVar.i = i15 - Level.ALL_INT;
                    } else {
                        oemVar = new oem(this, continuation);
                    }
                } else {
                    oemVar = new oem(this, continuation);
                }
                Object obj8 = oemVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = oemVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    jcm jcmVar2 = new jcm(addVar, b10);
                    oemVar.i = 1;
                    if (g1sVar.b.collect(jcmVar2, oemVar) == vo6Var8) {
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
                if (continuation instanceof g0n) {
                    g0nVar = (g0n) continuation;
                    int i17 = g0nVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        g0nVar.i = i17 - Level.ALL_INT;
                    } else {
                        g0nVar = new g0n(this, continuation);
                    }
                } else {
                    g0nVar = new g0n(this, continuation);
                }
                Object obj9 = g0nVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = g0nVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    znm znmVar = new znm(addVar, b6);
                    g0nVar.i = 1;
                    if (g1sVar.b.collect(znmVar, g0nVar) == vo6Var9) {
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
                if (continuation instanceof ppn) {
                    ppnVar = (ppn) continuation;
                    int i19 = ppnVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        ppnVar.i = i19 - Level.ALL_INT;
                    } else {
                        ppnVar = new ppn(this, continuation);
                    }
                } else {
                    ppnVar = new ppn(this, continuation);
                }
                Object obj10 = ppnVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = ppnVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    znm znmVar2 = new znm(addVar, b4);
                    ppnVar.i = 1;
                    if (g1sVar.b.collect(znmVar2, ppnVar) == vo6Var10) {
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
                if (continuation instanceof ioo) {
                    iooVar = (ioo) continuation;
                    int i21 = iooVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        iooVar.i = i21 - Level.ALL_INT;
                    } else {
                        iooVar = new ioo(this, continuation);
                    }
                } else {
                    iooVar = new ioo(this, continuation);
                }
                Object obj11 = iooVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = iooVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    znm znmVar3 = new znm(addVar, b2);
                    iooVar.i = 1;
                    if (g1sVar.b.collect(znmVar3, iooVar) == vo6Var11) {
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
                if (continuation instanceof moo) {
                    mooVar = (moo) continuation;
                    int i23 = mooVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        mooVar.i = i23 - Level.ALL_INT;
                    } else {
                        mooVar = new moo(this, continuation);
                    }
                } else {
                    mooVar = new moo(this, continuation);
                }
                Object obj12 = mooVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = mooVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    znm znmVar4 = new znm(addVar, b3);
                    mooVar.i = 1;
                    if (g1sVar.b.collect(znmVar4, mooVar) == vo6Var12) {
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
                if (continuation instanceof ooo) {
                    oooVar = (ooo) continuation;
                    int i25 = oooVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        oooVar.i = i25 - Level.ALL_INT;
                    } else {
                        oooVar = new ooo(this, continuation);
                    }
                } else {
                    oooVar = new ooo(this, continuation);
                }
                Object obj13 = oooVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = oooVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    qoo qooVar = new qoo(addVar, (byte) 0);
                    oooVar.i = 1;
                    if (g1sVar.b.collect(qooVar, oooVar) == vo6Var13) {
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
                if (continuation instanceof uoo) {
                    uooVar = (uoo) continuation;
                    int i27 = uooVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        uooVar.i = i27 - Level.ALL_INT;
                    } else {
                        uooVar = new uoo(this, continuation);
                    }
                } else {
                    uooVar = new uoo(this, continuation);
                }
                Object obj14 = uooVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = uooVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    qoo qooVar2 = new qoo(addVar, b11);
                    uooVar.i = 1;
                    if (g1sVar.b.collect(qooVar2, uooVar) == vo6Var14) {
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
                if (continuation instanceof udp) {
                    udpVar = (udp) continuation;
                    int i29 = udpVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        udpVar.i = i29 - Level.ALL_INT;
                    } else {
                        udpVar = new udp(this, continuation);
                    }
                } else {
                    udpVar = new udp(this, continuation);
                }
                Object obj15 = udpVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = udpVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    qoo qooVar3 = new qoo(addVar, b10);
                    udpVar.i = 1;
                    if (g1sVar.b.collect(qooVar3, udpVar) == vo6Var15) {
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
                if (continuation instanceof bzp) {
                    bzpVar = (bzp) continuation;
                    int i31 = bzpVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        bzpVar.i = i31 - Level.ALL_INT;
                    } else {
                        bzpVar = new bzp(this, continuation);
                    }
                } else {
                    bzpVar = new bzp(this, continuation);
                }
                Object obj16 = bzpVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = bzpVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    qoo qooVar4 = new qoo(addVar, b4);
                    bzpVar.i = 1;
                    if (g1sVar.b.collect(qooVar4, bzpVar) == vo6Var16) {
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
                if (continuation instanceof v3s) {
                    v3sVar = (v3s) continuation;
                    int i33 = v3sVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        v3sVar.i = i33 - Level.ALL_INT;
                    } else {
                        v3sVar = new v3s(this, continuation);
                    }
                } else {
                    v3sVar = new v3s(this, continuation);
                }
                Object obj17 = v3sVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = v3sVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    qoo qooVar5 = new qoo(addVar, (byte) 21);
                    v3sVar.i = 1;
                    if (g1sVar.b.collect(qooVar5, v3sVar) == vo6Var17) {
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
                if (continuation instanceof ybs) {
                    ybsVar = (ybs) continuation;
                    int i35 = ybsVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        ybsVar.i = i35 - Level.ALL_INT;
                    } else {
                        ybsVar = new ybs(this, continuation);
                    }
                } else {
                    ybsVar = new ybs(this, continuation);
                }
                Object obj18 = ybsVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = ybsVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    s9s s9sVar = new s9s(addVar, (byte) 16);
                    ybsVar.i = 1;
                    if (g1sVar.b.collect(s9sVar, ybsVar) == vo6Var18) {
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
                if (continuation instanceof nls) {
                    nlsVar = (nls) continuation;
                    int i37 = nlsVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        nlsVar.i = i37 - Level.ALL_INT;
                    } else {
                        nlsVar = new nls(this, continuation);
                    }
                } else {
                    nlsVar = new nls(this, continuation);
                }
                Object obj19 = nlsVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = nlsVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    xgs xgsVar = new xgs(addVar, (byte) 3);
                    nlsVar.i = 1;
                    if (g1sVar.b.collect(xgsVar, nlsVar) == vo6Var19) {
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
                if (continuation instanceof pls) {
                    plsVar = (pls) continuation;
                    int i39 = plsVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        plsVar.i = i39 - Level.ALL_INT;
                    } else {
                        plsVar = new pls(this, continuation);
                    }
                } else {
                    plsVar = new pls(this, continuation);
                }
                Object obj20 = plsVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = plsVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    xgs xgsVar2 = new xgs(addVar, b5);
                    plsVar.i = 1;
                    if (g1sVar.b.collect(xgsVar2, plsVar) == vo6Var20) {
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
                if (continuation instanceof rls) {
                    rlsVar = (rls) continuation;
                    int i41 = rlsVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        rlsVar.i = i41 - Level.ALL_INT;
                    } else {
                        rlsVar = new rls(this, continuation);
                    }
                } else {
                    rlsVar = new rls(this, continuation);
                }
                Object obj21 = rlsVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = rlsVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    xgs xgsVar3 = new xgs(addVar, b6);
                    rlsVar.i = 1;
                    if (g1sVar.b.collect(xgsVar3, rlsVar) == vo6Var21) {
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
                if (continuation instanceof tls) {
                    tlsVar = (tls) continuation;
                    int i43 = tlsVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        tlsVar.i = i43 - Level.ALL_INT;
                    } else {
                        tlsVar = new tls(this, continuation);
                    }
                } else {
                    tlsVar = new tls(this, continuation);
                }
                Object obj22 = tlsVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = tlsVar.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    xgs xgsVar4 = new xgs(addVar, (byte) 6);
                    tlsVar.i = 1;
                    if (g1sVar.b.collect(xgsVar4, tlsVar) == vo6Var22) {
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
                if (continuation instanceof vls) {
                    vlsVar = (vls) continuation;
                    int i45 = vlsVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        vlsVar.i = i45 - Level.ALL_INT;
                    } else {
                        vlsVar = new vls(this, continuation);
                    }
                } else {
                    vlsVar = new vls(this, continuation);
                }
                Object obj23 = vlsVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = vlsVar.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    xgs xgsVar5 = new xgs(addVar, (byte) 7);
                    vlsVar.i = 1;
                    if (g1sVar.b.collect(xgsVar5, vlsVar) == vo6Var23) {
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
                if (continuation instanceof gms) {
                    gmsVar = (gms) continuation;
                    int i47 = gmsVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        gmsVar.i = i47 - Level.ALL_INT;
                    } else {
                        gmsVar = new gms(this, continuation);
                    }
                } else {
                    gmsVar = new gms(this, continuation);
                }
                Object obj24 = gmsVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = gmsVar.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    xgs xgsVar6 = new xgs(addVar, b7);
                    gmsVar.i = 1;
                    if (g1sVar.b.collect(xgsVar6, gmsVar) == vo6Var24) {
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
                if (continuation instanceof k0t) {
                    k0tVar = (k0t) continuation;
                    int i49 = k0tVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        k0tVar.i = i49 - Level.ALL_INT;
                    } else {
                        k0tVar = new k0t(this, continuation);
                    }
                } else {
                    k0tVar = new k0t(this, continuation);
                }
                Object obj25 = k0tVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = k0tVar.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    xgs xgsVar7 = new xgs(addVar, b8);
                    k0tVar.i = 1;
                    if (g1sVar.b.collect(xgsVar7, k0tVar) == vo6Var25) {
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
                if (continuation instanceof m0t) {
                    m0tVar = (m0t) continuation;
                    int i51 = m0tVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        m0tVar.i = i51 - Level.ALL_INT;
                    } else {
                        m0tVar = new m0t(this, continuation);
                    }
                } else {
                    m0tVar = new m0t(this, continuation);
                }
                Object obj26 = m0tVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = m0tVar.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    xgs xgsVar8 = new xgs(addVar, b9);
                    m0tVar.i = 1;
                    if (g1sVar.b.collect(xgsVar8, m0tVar) == vo6Var26) {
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
                if (continuation instanceof o0t) {
                    o0tVar = (o0t) continuation;
                    int i53 = o0tVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        o0tVar.i = i53 - Level.ALL_INT;
                    } else {
                        o0tVar = new o0t(this, continuation);
                    }
                } else {
                    o0tVar = new o0t(this, continuation);
                }
                Object obj27 = o0tVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = o0tVar.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    xgs xgsVar9 = new xgs(addVar, (byte) 12);
                    o0tVar.i = 1;
                    if (g1sVar.b.collect(xgsVar9, o0tVar) == vo6Var27) {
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
                if (continuation instanceof u0t) {
                    u0tVar = (u0t) continuation;
                    int i55 = u0tVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        u0tVar.i = i55 - Level.ALL_INT;
                    } else {
                        u0tVar = new u0t(this, continuation);
                    }
                } else {
                    u0tVar = new u0t(this, continuation);
                }
                Object obj28 = u0tVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = u0tVar.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    xgs xgsVar10 = new xgs(addVar, HttpConstants.CR);
                    u0tVar.i = 1;
                    if (g1sVar.b.collect(xgsVar10, u0tVar) == vo6Var28) {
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
                if (continuation instanceof fnt) {
                    fntVar = (fnt) continuation;
                    int i57 = fntVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        fntVar.i = i57 - Level.ALL_INT;
                    } else {
                        fntVar = new fnt(this, continuation);
                    }
                } else {
                    fntVar = new fnt(this, continuation);
                }
                Object obj29 = fntVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = fntVar.i;
                if (i58 == 0) {
                    hzg.W(obj29);
                    xgs xgsVar11 = new xgs(addVar, (byte) 24);
                    fntVar.i = 1;
                    if (g1sVar.b.collect(xgsVar11, fntVar) == vo6Var29) {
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
                if (continuation instanceof qtt) {
                    qttVar = (qtt) continuation;
                    int i59 = qttVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        qttVar.i = i59 - Level.ALL_INT;
                    } else {
                        qttVar = new qtt(this, continuation);
                    }
                } else {
                    qttVar = new qtt(this, continuation);
                }
                Object obj30 = qttVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = qttVar.i;
                if (i60 == 0) {
                    hzg.W(obj30);
                    xgs xgsVar12 = new xgs(addVar, (byte) 26);
                    qttVar.i = 1;
                    if (g1sVar.b.collect(xgsVar12, qttVar) == vo6Var30) {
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
