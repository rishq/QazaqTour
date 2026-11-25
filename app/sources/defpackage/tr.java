package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tr implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cgu c;

    public /* synthetic */ tr(cgu cguVar, byte b) {
        this.b = b;
        this.c = cguVar;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:142:0x0226  */
    /* JADX WARN: Code duplicated, block: B:158:0x0265  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:206:0x0322  */
    /* JADX WARN: Code duplicated, block: B:222:0x035f  */
    /* JADX WARN: Code duplicated, block: B:238:0x039e  */
    /* JADX WARN: Code duplicated, block: B:259:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:275:0x042b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x016d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) throws Throwable {
        rr rrVar;
        tc1 tc1Var;
        s07 s07Var;
        zef zefVar;
        fni fniVar;
        rqi rqiVar;
        bok bokVar;
        i4l i4lVar;
        dcm dcmVar;
        xlm xlmVar;
        cmm cmmVar;
        uyn uynVar;
        wyn wynVar;
        d6w d6wVar;
        mbx mbxVar;
        ua10 ua10Var;
        ya10 ya10Var;
        byte b = this.b;
        byte b2 = 25;
        byte b3 = 26;
        byte b4 = 14;
        byte b5 = 1;
        cgu cguVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof rr) {
                    rrVar = (rr) continuation;
                    int i = rrVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        rrVar.i = i - Level.ALL_INT;
                    } else {
                        rrVar = new rr(this, continuation);
                    }
                } else {
                    rrVar = new rr(this, continuation);
                }
                Object obj = rrVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = rrVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    j0 j0Var = new j0(addVar, (byte) 5);
                    rrVar.i = 1;
                    if (cguVar.collect(j0Var, rrVar) == vo6Var) {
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
                if (continuation instanceof tc1) {
                    tc1Var = (tc1) continuation;
                    int i3 = tc1Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        tc1Var.i = i3 - Level.ALL_INT;
                    } else {
                        tc1Var = new tc1(this, continuation);
                    }
                } else {
                    tc1Var = new tc1(this, continuation);
                }
                Object obj2 = tc1Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = tc1Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    j0 j0Var2 = new j0(addVar, (byte) 11);
                    tc1Var.i = 1;
                    if (cguVar.collect(j0Var2, tc1Var) == vo6Var2) {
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
                Object objCollect = cguVar.collect(new j0(addVar, b3), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 3:
                if (continuation instanceof s07) {
                    s07Var = (s07) continuation;
                    int i5 = s07Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        s07Var.i = i5 - Level.ALL_INT;
                    } else {
                        s07Var = new s07(this, continuation);
                    }
                } else {
                    s07Var = new s07(this, continuation);
                }
                Object obj3 = s07Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = s07Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    jt6 jt6Var = new jt6(addVar, b5);
                    s07Var.i = 1;
                    if (cguVar.collect(jt6Var, s07Var) == vo6Var3) {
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
            case 4:
                if (continuation instanceof zef) {
                    zefVar = (zef) continuation;
                    int i7 = zefVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        zefVar.i = i7 - Level.ALL_INT;
                    } else {
                        zefVar = new zef(this, continuation);
                    }
                } else {
                    zefVar = new zef(this, continuation);
                }
                Object obj4 = zefVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = zefVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    bpd bpdVar = new bpd(addVar, (byte) 17);
                    zefVar.i = 1;
                    if (cguVar.collect(bpdVar, zefVar) == vo6Var4) {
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
            case 5:
                if (continuation instanceof fni) {
                    fniVar = (fni) continuation;
                    int i9 = fniVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        fniVar.i = i9 - Level.ALL_INT;
                    } else {
                        fniVar = new fni(this, continuation);
                    }
                } else {
                    fniVar = new fni(this, continuation);
                }
                Object obj5 = fniVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = fniVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    kgg kggVar = new kgg(addVar, b2);
                    fniVar.i = 1;
                    if (cguVar.collect(kggVar, fniVar) == vo6Var5) {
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
            case 6:
                if (continuation instanceof rqi) {
                    rqiVar = (rqi) continuation;
                    int i11 = rqiVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        rqiVar.i = i11 - Level.ALL_INT;
                    } else {
                        rqiVar = new rqi(this, continuation);
                    }
                } else {
                    rqiVar = new rqi(this, continuation);
                }
                Object obj6 = rqiVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = rqiVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    kgg kggVar2 = new kgg(addVar, (byte) 27);
                    rqiVar.i = 1;
                    if (cguVar.collect(kggVar2, rqiVar) == vo6Var6) {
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
            case 7:
                if (continuation instanceof bok) {
                    bokVar = (bok) continuation;
                    int i13 = bokVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        bokVar.i = i13 - Level.ALL_INT;
                    } else {
                        bokVar = new bok(this, continuation);
                    }
                } else {
                    bokVar = new bok(this, continuation);
                }
                Object obj7 = bokVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = bokVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    m1j m1jVar = new m1j(addVar, (byte) 20);
                    bokVar.i = 1;
                    if (cguVar.collect(m1jVar, bokVar) == vo6Var7) {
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
            case 8:
                if (continuation instanceof i4l) {
                    i4lVar = (i4l) continuation;
                    int i15 = i4lVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        i4lVar.i = i15 - Level.ALL_INT;
                    } else {
                        i4lVar = new i4l(this, continuation);
                    }
                } else {
                    i4lVar = new i4l(this, continuation);
                }
                Object obj8 = i4lVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = i4lVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    m1j m1jVar2 = new m1j(addVar, (byte) 24);
                    i4lVar.i = 1;
                    if (cguVar.collect(m1jVar2, i4lVar) == vo6Var8) {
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
            case 9:
                if (continuation instanceof dcm) {
                    dcmVar = (dcm) continuation;
                    int i17 = dcmVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        dcmVar.i = i17 - Level.ALL_INT;
                    } else {
                        dcmVar = new dcm(this, continuation);
                    }
                } else {
                    dcmVar = new dcm(this, continuation);
                }
                Object obj9 = dcmVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = dcmVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    mnl mnlVar = new mnl(addVar, (byte) 28);
                    dcmVar.i = 1;
                    if (cguVar.collect(mnlVar, dcmVar) == vo6Var9) {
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
            case 10:
                if (continuation instanceof xlm) {
                    xlmVar = (xlm) continuation;
                    int i19 = xlmVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        xlmVar.i = i19 - Level.ALL_INT;
                    } else {
                        xlmVar = new xlm(this, continuation);
                    }
                } else {
                    xlmVar = new xlm(this, continuation);
                }
                Object obj10 = xlmVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = xlmVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    jcm jcmVar = new jcm(addVar, b2);
                    xlmVar.i = 1;
                    if (cguVar.collect(jcmVar, xlmVar) == vo6Var10) {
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
            case 11:
                if (continuation instanceof cmm) {
                    cmmVar = (cmm) continuation;
                    int i21 = cmmVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        cmmVar.i = i21 - Level.ALL_INT;
                    } else {
                        cmmVar = new cmm(this, continuation);
                    }
                } else {
                    cmmVar = new cmm(this, continuation);
                }
                Object obj11 = cmmVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = cmmVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    jcm jcmVar2 = new jcm(addVar, b3);
                    cmmVar.i = 1;
                    if (cguVar.collect(jcmVar2, cmmVar) == vo6Var11) {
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
            case 12:
                if (continuation instanceof uyn) {
                    uynVar = (uyn) continuation;
                    int i23 = uynVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        uynVar.i = i23 - Level.ALL_INT;
                    } else {
                        uynVar = new uyn(this, continuation);
                    }
                } else {
                    uynVar = new uyn(this, continuation);
                }
                Object obj12 = uynVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = uynVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    znm znmVar = new znm(addVar, (byte) 18);
                    uynVar.i = 1;
                    if (cguVar.collect(znmVar, uynVar) == vo6Var12) {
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
            case 13:
                if (continuation instanceof wyn) {
                    wynVar = (wyn) continuation;
                    int i25 = wynVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        wynVar.i = i25 - Level.ALL_INT;
                    } else {
                        wynVar = new wyn(this, continuation);
                    }
                } else {
                    wynVar = new wyn(this, continuation);
                }
                Object obj13 = wynVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = wynVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    znm znmVar2 = new znm(addVar, (byte) 19);
                    wynVar.i = 1;
                    if (cguVar.collect(znmVar2, wynVar) == vo6Var13) {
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
            case 14:
                Object objCollect2 = cguVar.collect(new inu(addVar, (byte) 3), continuation);
                return objCollect2 == vo6.COROUTINE_SUSPENDED ? objCollect2 : Unit.a;
            case 15:
                if (continuation instanceof d6w) {
                    d6wVar = (d6w) continuation;
                    int i27 = d6wVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        d6wVar.i = i27 - Level.ALL_INT;
                    } else {
                        d6wVar = new d6w(this, continuation);
                    }
                } else {
                    d6wVar = new d6w(this, continuation);
                }
                Object obj14 = d6wVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = d6wVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    inu inuVar = new inu(addVar, b4);
                    d6wVar.i = 1;
                    if (cguVar.collect(inuVar, d6wVar) == vo6Var14) {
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
                if (continuation instanceof mbx) {
                    mbxVar = (mbx) continuation;
                    int i29 = mbxVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        mbxVar.i = i29 - Level.ALL_INT;
                    } else {
                        mbxVar = new mbx(this, continuation);
                    }
                } else {
                    mbxVar = new mbx(this, continuation);
                }
                Object obj15 = mbxVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = mbxVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    inu inuVar2 = new inu(addVar, (byte) 21);
                    mbxVar.i = 1;
                    if (cguVar.collect(inuVar2, mbxVar) == vo6Var15) {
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
                if (continuation instanceof ua10) {
                    ua10Var = (ua10) continuation;
                    int i31 = ua10Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        ua10Var.i = i31 - Level.ALL_INT;
                    } else {
                        ua10Var = new ua10(this, continuation);
                    }
                } else {
                    ua10Var = new ua10(this, continuation);
                }
                Object obj16 = ua10Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = ua10Var.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    m500 m500Var = new m500(addVar, HttpConstants.CR);
                    ua10Var.i = 1;
                    if (cguVar.collect(m500Var, ua10Var) == vo6Var16) {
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
            default:
                if (continuation instanceof ya10) {
                    ya10Var = (ya10) continuation;
                    int i33 = ya10Var.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        ya10Var.i = i33 - Level.ALL_INT;
                    } else {
                        ya10Var = new ya10(this, continuation);
                    }
                } else {
                    ya10Var = new ya10(this, continuation);
                }
                Object obj17 = ya10Var.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = ya10Var.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    m500 m500Var2 = new m500(addVar, b4);
                    ya10Var.i = 1;
                    if (cguVar.collect(m500Var2, ya10Var) == vo6Var17) {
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
        }
    }
}
