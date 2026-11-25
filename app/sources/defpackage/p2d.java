package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p2d implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;

    public /* synthetic */ p2d(ycd ycdVar, byte b) {
        this.b = b;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:147:0x0237  */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:163:0x0276  */
    /* JADX WARN: Code duplicated, block: B:179:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:195:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:211:0x0331  */
    /* JADX WARN: Code duplicated, block: B:227:0x0370  */
    /* JADX WARN: Code duplicated, block: B:243:0x03af  */
    /* JADX WARN: Code duplicated, block: B:259:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:275:0x042b  */
    /* JADX WARN: Code duplicated, block: B:291:0x046a  */
    /* JADX WARN: Code duplicated, block: B:307:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:323:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:339:0x0525  */
    /* JADX WARN: Code duplicated, block: B:355:0x0564  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:371:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:387:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:403:0x061d  */
    /* JADX WARN: Code duplicated, block: B:419:0x065a  */
    /* JADX WARN: Code duplicated, block: B:435:0x0699  */
    /* JADX WARN: Code duplicated, block: B:451:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:83:0x0140  */
    /* JADX WARN: Code duplicated, block: B:99:0x017d  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        n2d n2dVar;
        q2d q2dVar;
        eod eodVar;
        atd atdVar;
        itd itdVar;
        jne jneVar;
        ore oreVar;
        p2f p2fVar;
        qqf qqfVar;
        lph lphVar;
        yph yphVar;
        wqh wqhVar;
        hrh hrhVar;
        c5i c5iVar;
        e5i e5iVar;
        g5i g5iVar;
        m5i m5iVar;
        o5i o5iVar;
        ggi ggiVar;
        fki fkiVar;
        t0j t0jVar;
        k1j k1jVar;
        n5j n5jVar;
        jdj jdjVar;
        qdj qdjVar;
        sdj sdjVar;
        udj udjVar;
        yvj yvjVar;
        byte b = this.b;
        byte b2 = 10;
        byte b3 = 17;
        byte b4 = 2;
        byte b5 = 3;
        byte b6 = 6;
        byte b7 = 16;
        byte b8 = 1;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof n2d) {
                    n2dVar = (n2d) continuation;
                    int i = n2dVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        n2dVar.i = i - Level.ALL_INT;
                    } else {
                        n2dVar = new n2d(this, continuation);
                    }
                } else {
                    n2dVar = new n2d(this, continuation);
                }
                Object obj = n2dVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = n2dVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    p2c p2cVar = new p2c(addVar, b7);
                    n2dVar.i = 1;
                    if (ycdVar.collect(p2cVar, n2dVar) == vo6Var) {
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
                if (continuation instanceof q2d) {
                    q2dVar = (q2d) continuation;
                    int i3 = q2dVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        q2dVar.i = i3 - Level.ALL_INT;
                    } else {
                        q2dVar = new q2d(this, continuation);
                    }
                } else {
                    q2dVar = new q2d(this, continuation);
                }
                Object obj2 = q2dVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = q2dVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    p2c p2cVar2 = new p2c(addVar, b3);
                    q2dVar.i = 1;
                    if (ycdVar.collect(p2cVar2, q2dVar) == vo6Var2) {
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
                if (continuation instanceof eod) {
                    eodVar = (eod) continuation;
                    int i5 = eodVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        eodVar.i = i5 - Level.ALL_INT;
                    } else {
                        eodVar = new eod(this, continuation);
                    }
                } else {
                    eodVar = new eod(this, continuation);
                }
                Object obj3 = eodVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = eodVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    p2c p2cVar3 = new p2c(addVar, (byte) 28);
                    eodVar.i = 1;
                    if (ycdVar.collect(p2cVar3, eodVar) == vo6Var3) {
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
                if (continuation instanceof atd) {
                    atdVar = (atd) continuation;
                    int i7 = atdVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        atdVar.i = i7 - Level.ALL_INT;
                    } else {
                        atdVar = new atd(this, continuation);
                    }
                } else {
                    atdVar = new atd(this, continuation);
                }
                Object obj4 = atdVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = atdVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    bpd bpdVar = new bpd(addVar, b4);
                    atdVar.i = 1;
                    if (ycdVar.collect(bpdVar, atdVar) == vo6Var4) {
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
                if (continuation instanceof itd) {
                    itdVar = (itd) continuation;
                    int i9 = itdVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        itdVar.i = i9 - Level.ALL_INT;
                    } else {
                        itdVar = new itd(this, continuation);
                    }
                } else {
                    itdVar = new itd(this, continuation);
                }
                Object obj5 = itdVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = itdVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    bpd bpdVar2 = new bpd(addVar, b5);
                    itdVar.i = 1;
                    if (ycdVar.collect(bpdVar2, itdVar) == vo6Var5) {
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
                if (continuation instanceof jne) {
                    jneVar = (jne) continuation;
                    int i11 = jneVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        jneVar.i = i11 - Level.ALL_INT;
                    } else {
                        jneVar = new jne(this, continuation);
                    }
                } else {
                    jneVar = new jne(this, continuation);
                }
                Object obj6 = jneVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = jneVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    bpd bpdVar3 = new bpd(addVar, b2);
                    jneVar.i = 1;
                    if (ycdVar.collect(bpdVar3, jneVar) == vo6Var6) {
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
                if (continuation instanceof ore) {
                    oreVar = (ore) continuation;
                    int i13 = oreVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        oreVar.i = i13 - Level.ALL_INT;
                    } else {
                        oreVar = new ore(this, continuation);
                    }
                } else {
                    oreVar = new ore(this, continuation);
                }
                Object obj7 = oreVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = oreVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    bpd bpdVar4 = new bpd(addVar, (byte) 11);
                    oreVar.i = 1;
                    if (ycdVar.collect(bpdVar4, oreVar) == vo6Var7) {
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
                if (continuation instanceof p2f) {
                    p2fVar = (p2f) continuation;
                    int i15 = p2fVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        p2fVar.i = i15 - Level.ALL_INT;
                    } else {
                        p2fVar = new p2f(this, continuation);
                    }
                } else {
                    p2fVar = new p2f(this, continuation);
                }
                Object obj8 = p2fVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = p2fVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    bpd bpdVar5 = new bpd(addVar, (byte) 15);
                    p2fVar.i = 1;
                    if (ycdVar.collect(bpdVar5, p2fVar) == vo6Var8) {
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
                if (continuation instanceof qqf) {
                    qqfVar = (qqf) continuation;
                    int i17 = qqfVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        qqfVar.i = i17 - Level.ALL_INT;
                    } else {
                        qqfVar = new qqf(this, continuation);
                    }
                } else {
                    qqfVar = new qqf(this, continuation);
                }
                Object obj9 = qqfVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = qqfVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    bpd bpdVar6 = new bpd(addVar, (byte) 24);
                    qqfVar.i = 1;
                    if (ycdVar.collect(bpdVar6, qqfVar) == vo6Var9) {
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
                if (continuation instanceof lph) {
                    lphVar = (lph) continuation;
                    int i19 = lphVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        lphVar.i = i19 - Level.ALL_INT;
                    } else {
                        lphVar = new lph(this, continuation);
                    }
                } else {
                    lphVar = new lph(this, continuation);
                }
                Object obj10 = lphVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = lphVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    kgg kggVar = new kgg(addVar, b6);
                    lphVar.i = 1;
                    if (ycdVar.collect(kggVar, lphVar) == vo6Var10) {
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
                if (continuation instanceof yph) {
                    yphVar = (yph) continuation;
                    int i21 = yphVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        yphVar.i = i21 - Level.ALL_INT;
                    } else {
                        yphVar = new yph(this, continuation);
                    }
                } else {
                    yphVar = new yph(this, continuation);
                }
                Object obj11 = yphVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = yphVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    kgg kggVar2 = new kgg(addVar, (byte) 8);
                    yphVar.i = 1;
                    if (ycdVar.collect(kggVar2, yphVar) == vo6Var11) {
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
                if (continuation instanceof wqh) {
                    wqhVar = (wqh) continuation;
                    int i23 = wqhVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        wqhVar.i = i23 - Level.ALL_INT;
                    } else {
                        wqhVar = new wqh(this, continuation);
                    }
                } else {
                    wqhVar = new wqh(this, continuation);
                }
                Object obj12 = wqhVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = wqhVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    kgg kggVar3 = new kgg(addVar, (byte) 9);
                    wqhVar.i = 1;
                    if (ycdVar.collect(kggVar3, wqhVar) == vo6Var12) {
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
                if (continuation instanceof hrh) {
                    hrhVar = (hrh) continuation;
                    int i25 = hrhVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        hrhVar.i = i25 - Level.ALL_INT;
                    } else {
                        hrhVar = new hrh(this, continuation);
                    }
                } else {
                    hrhVar = new hrh(this, continuation);
                }
                Object obj13 = hrhVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = hrhVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    kgg kggVar4 = new kgg(addVar, b2);
                    hrhVar.i = 1;
                    if (ycdVar.collect(kggVar4, hrhVar) == vo6Var13) {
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
                if (continuation instanceof c5i) {
                    c5iVar = (c5i) continuation;
                    int i27 = c5iVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        c5iVar.i = i27 - Level.ALL_INT;
                    } else {
                        c5iVar = new c5i(this, continuation);
                    }
                } else {
                    c5iVar = new c5i(this, continuation);
                }
                Object obj14 = c5iVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = c5iVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    kgg kggVar5 = new kgg(addVar, (byte) 12);
                    c5iVar.i = 1;
                    if (ycdVar.collect(kggVar5, c5iVar) == vo6Var14) {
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
                if (continuation instanceof e5i) {
                    e5iVar = (e5i) continuation;
                    int i29 = e5iVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        e5iVar.i = i29 - Level.ALL_INT;
                    } else {
                        e5iVar = new e5i(this, continuation);
                    }
                } else {
                    e5iVar = new e5i(this, continuation);
                }
                Object obj15 = e5iVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = e5iVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    kgg kggVar6 = new kgg(addVar, HttpConstants.CR);
                    e5iVar.i = 1;
                    if (ycdVar.collect(kggVar6, e5iVar) == vo6Var15) {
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
                if (continuation instanceof g5i) {
                    g5iVar = (g5i) continuation;
                    int i31 = g5iVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        g5iVar.i = i31 - Level.ALL_INT;
                    } else {
                        g5iVar = new g5i(this, continuation);
                    }
                } else {
                    g5iVar = new g5i(this, continuation);
                }
                Object obj16 = g5iVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = g5iVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    kgg kggVar7 = new kgg(addVar, (byte) 14);
                    g5iVar.i = 1;
                    if (ycdVar.collect(kggVar7, g5iVar) == vo6Var16) {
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
                if (continuation instanceof m5i) {
                    m5iVar = (m5i) continuation;
                    int i33 = m5iVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        m5iVar.i = i33 - Level.ALL_INT;
                    } else {
                        m5iVar = new m5i(this, continuation);
                    }
                } else {
                    m5iVar = new m5i(this, continuation);
                }
                Object obj17 = m5iVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = m5iVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    kgg kggVar8 = new kgg(addVar, b3);
                    m5iVar.i = 1;
                    if (ycdVar.collect(kggVar8, m5iVar) == vo6Var17) {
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
                if (continuation instanceof o5i) {
                    o5iVar = (o5i) continuation;
                    int i35 = o5iVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        o5iVar.i = i35 - Level.ALL_INT;
                    } else {
                        o5iVar = new o5i(this, continuation);
                    }
                } else {
                    o5iVar = new o5i(this, continuation);
                }
                Object obj18 = o5iVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = o5iVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    kgg kggVar9 = new kgg(addVar, (byte) 18);
                    o5iVar.i = 1;
                    if (ycdVar.collect(kggVar9, o5iVar) == vo6Var18) {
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
                if (continuation instanceof ggi) {
                    ggiVar = (ggi) continuation;
                    int i37 = ggiVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        ggiVar.i = i37 - Level.ALL_INT;
                    } else {
                        ggiVar = new ggi(this, continuation);
                    }
                } else {
                    ggiVar = new ggi(this, continuation);
                }
                Object obj19 = ggiVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = ggiVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    kgg kggVar10 = new kgg(addVar, (byte) 20);
                    ggiVar.i = 1;
                    if (ycdVar.collect(kggVar10, ggiVar) == vo6Var19) {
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
                if (continuation instanceof fki) {
                    fkiVar = (fki) continuation;
                    int i39 = fkiVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        fkiVar.i = i39 - Level.ALL_INT;
                    } else {
                        fkiVar = new fki(this, continuation);
                    }
                } else {
                    fkiVar = new fki(this, continuation);
                }
                Object obj20 = fkiVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = fkiVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    kgg kggVar11 = new kgg(addVar, (byte) 22);
                    fkiVar.i = 1;
                    if (ycdVar.collect(kggVar11, fkiVar) == vo6Var20) {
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
                if (continuation instanceof t0j) {
                    t0jVar = (t0j) continuation;
                    int i41 = t0jVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        t0jVar.i = i41 - Level.ALL_INT;
                    } else {
                        t0jVar = new t0j(this, continuation);
                    }
                } else {
                    t0jVar = new t0j(this, continuation);
                }
                Object obj21 = t0jVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = t0jVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    kgg kggVar12 = new kgg(addVar, (byte) 29);
                    t0jVar.i = 1;
                    if (ycdVar.collect(kggVar12, t0jVar) == vo6Var21) {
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
                if (continuation instanceof k1j) {
                    k1jVar = (k1j) continuation;
                    int i43 = k1jVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        k1jVar.i = i43 - Level.ALL_INT;
                    } else {
                        k1jVar = new k1j(this, continuation);
                    }
                } else {
                    k1jVar = new k1j(this, continuation);
                }
                Object obj22 = k1jVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = k1jVar.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    m1j m1jVar = new m1j(addVar, (byte) 0);
                    k1jVar.i = 1;
                    if (ycdVar.collect(m1jVar, k1jVar) == vo6Var22) {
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
                if (continuation instanceof n5j) {
                    n5jVar = (n5j) continuation;
                    int i45 = n5jVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        n5jVar.i = i45 - Level.ALL_INT;
                    } else {
                        n5jVar = new n5j(this, continuation);
                    }
                } else {
                    n5jVar = new n5j(this, continuation);
                }
                Object obj23 = n5jVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = n5jVar.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    m1j m1jVar2 = new m1j(addVar, b8);
                    n5jVar.i = 1;
                    if (ycdVar.collect(m1jVar2, n5jVar) == vo6Var23) {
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
                if (continuation instanceof jdj) {
                    jdjVar = (jdj) continuation;
                    int i47 = jdjVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        jdjVar.i = i47 - Level.ALL_INT;
                    } else {
                        jdjVar = new jdj(this, continuation);
                    }
                } else {
                    jdjVar = new jdj(this, continuation);
                }
                Object obj24 = jdjVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = jdjVar.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    m1j m1jVar3 = new m1j(addVar, b4);
                    jdjVar.i = 1;
                    if (ycdVar.collect(m1jVar3, jdjVar) == vo6Var24) {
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
                if (continuation instanceof qdj) {
                    qdjVar = (qdj) continuation;
                    int i49 = qdjVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        qdjVar.i = i49 - Level.ALL_INT;
                    } else {
                        qdjVar = new qdj(this, continuation);
                    }
                } else {
                    qdjVar = new qdj(this, continuation);
                }
                Object obj25 = qdjVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = qdjVar.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    m1j m1jVar4 = new m1j(addVar, b5);
                    qdjVar.i = 1;
                    if (ycdVar.collect(m1jVar4, qdjVar) == vo6Var25) {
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
                if (continuation instanceof sdj) {
                    sdjVar = (sdj) continuation;
                    int i51 = sdjVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        sdjVar.i = i51 - Level.ALL_INT;
                    } else {
                        sdjVar = new sdj(this, continuation);
                    }
                } else {
                    sdjVar = new sdj(this, continuation);
                }
                Object obj26 = sdjVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = sdjVar.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    m1j m1jVar5 = new m1j(addVar, (byte) 4);
                    sdjVar.i = 1;
                    if (ycdVar.collect(m1jVar5, sdjVar) == vo6Var26) {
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
                if (continuation instanceof udj) {
                    udjVar = (udj) continuation;
                    int i53 = udjVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        udjVar.i = i53 - Level.ALL_INT;
                    } else {
                        udjVar = new udj(this, continuation);
                    }
                } else {
                    udjVar = new udj(this, continuation);
                }
                Object obj27 = udjVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = udjVar.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    m1j m1jVar6 = new m1j(addVar, (byte) 5);
                    udjVar.i = 1;
                    if (ycdVar.collect(m1jVar6, udjVar) == vo6Var27) {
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
                Object objCollect = ycdVar.collect(new m1j(addVar, b6), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof yvj) {
                    yvjVar = (yvj) continuation;
                    int i55 = yvjVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        yvjVar.i = i55 - Level.ALL_INT;
                    } else {
                        yvjVar = new yvj(this, continuation);
                    }
                } else {
                    yvjVar = new yvj(this, continuation);
                }
                Object obj28 = yvjVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = yvjVar.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    m1j m1jVar7 = new m1j(addVar, (byte) 7);
                    yvjVar.i = 1;
                    if (ycdVar.collect(m1jVar7, yvjVar) == vo6Var28) {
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
            default:
                Object objCollect2 = ycdVar.collect(new m1j(addVar, b7), continuation);
                return objCollect2 == vo6.COROUTINE_SUSPENDED ? objCollect2 : Unit.a;
        }
    }
}
