package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kf implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oh4 c;

    public /* synthetic */ kf(oh4 oh4Var, byte b) {
        this.b = b;
        this.c = oh4Var;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0195  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:137:0x0211  */
    /* JADX WARN: Code duplicated, block: B:153:0x0250  */
    /* JADX WARN: Code duplicated, block: B:169:0x028d  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        hf hfVar;
        yr1 yr1Var;
        o8d o8dVar;
        q8d q8dVar;
        u8d u8dVar;
        z8d z8dVar;
        nse nseVar;
        gqi gqiVar;
        fwk fwkVar;
        jql jqlVar;
        jw10 jw10Var;
        byte b = this.b;
        byte b2 = 12;
        byte b3 = 21;
        oh4 oh4Var = this.c;
        byte b4 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof hf) {
                    hfVar = (hf) continuation;
                    int i = hfVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        hfVar.i = i - Level.ALL_INT;
                    } else {
                        hfVar = new hf(this, continuation);
                    }
                } else {
                    hfVar = new hf(this, continuation);
                }
                Object obj = hfVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = hfVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    j0 j0Var = new j0(addVar, b4);
                    hfVar.i = 1;
                    if (oh4Var.collect(j0Var, hfVar) == vo6Var) {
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
                if (continuation instanceof yr1) {
                    yr1Var = (yr1) continuation;
                    int i3 = yr1Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        yr1Var.i = i3 - Level.ALL_INT;
                    } else {
                        yr1Var = new yr1(this, continuation);
                    }
                } else {
                    yr1Var = new yr1(this, continuation);
                }
                Object obj2 = yr1Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = yr1Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    j0 j0Var2 = new j0(addVar, b2);
                    yr1Var.i = 1;
                    if (oh4Var.collect(j0Var2, yr1Var) == vo6Var2) {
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
                if (continuation instanceof o8d) {
                    o8dVar = (o8d) continuation;
                    int i5 = o8dVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        o8dVar.i = i5 - Level.ALL_INT;
                    } else {
                        o8dVar = new o8d(this, continuation);
                    }
                } else {
                    o8dVar = new o8d(this, continuation);
                }
                Object obj3 = o8dVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = o8dVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    p2c p2cVar = new p2c(addVar, (byte) 18);
                    o8dVar.i = 1;
                    if (oh4Var.collect(p2cVar, o8dVar) == vo6Var3) {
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
                if (continuation instanceof q8d) {
                    q8dVar = (q8d) continuation;
                    int i7 = q8dVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        q8dVar.i = i7 - Level.ALL_INT;
                    } else {
                        q8dVar = new q8d(this, continuation);
                    }
                } else {
                    q8dVar = new q8d(this, continuation);
                }
                Object obj4 = q8dVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = q8dVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    p2c p2cVar2 = new p2c(addVar, (byte) 19);
                    q8dVar.i = 1;
                    if (oh4Var.collect(p2cVar2, q8dVar) == vo6Var4) {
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
                if (continuation instanceof u8d) {
                    u8dVar = (u8d) continuation;
                    int i9 = u8dVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        u8dVar.i = i9 - Level.ALL_INT;
                    } else {
                        u8dVar = new u8d(this, continuation);
                    }
                } else {
                    u8dVar = new u8d(this, continuation);
                }
                Object obj5 = u8dVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = u8dVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    p2c p2cVar3 = new p2c(addVar, b3);
                    u8dVar.i = 1;
                    if (oh4Var.collect(p2cVar3, u8dVar) == vo6Var5) {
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
                if (continuation instanceof z8d) {
                    z8dVar = (z8d) continuation;
                    int i11 = z8dVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        z8dVar.i = i11 - Level.ALL_INT;
                    } else {
                        z8dVar = new z8d(this, continuation);
                    }
                } else {
                    z8dVar = new z8d(this, continuation);
                }
                Object obj6 = z8dVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = z8dVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    p2c p2cVar4 = new p2c(addVar, (byte) 23);
                    z8dVar.i = 1;
                    if (oh4Var.collect(p2cVar4, z8dVar) == vo6Var6) {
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
                if (continuation instanceof nse) {
                    nseVar = (nse) continuation;
                    int i13 = nseVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        nseVar.i = i13 - Level.ALL_INT;
                    } else {
                        nseVar = new nse(this, continuation);
                    }
                } else {
                    nseVar = new nse(this, continuation);
                }
                Object obj7 = nseVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = nseVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    bpd bpdVar = new bpd(addVar, b2);
                    nseVar.i = 1;
                    if (oh4Var.collect(bpdVar, nseVar) == vo6Var7) {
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
                if (continuation instanceof gqi) {
                    gqiVar = (gqi) continuation;
                    int i15 = gqiVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        gqiVar.i = i15 - Level.ALL_INT;
                    } else {
                        gqiVar = new gqi(this, continuation);
                    }
                } else {
                    gqiVar = new gqi(this, continuation);
                }
                Object obj8 = gqiVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = gqiVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    kgg kggVar = new kgg(addVar, (byte) 26);
                    gqiVar.i = 1;
                    if (oh4Var.collect(kggVar, gqiVar) == vo6Var8) {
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
                if (continuation instanceof fwk) {
                    fwkVar = (fwk) continuation;
                    int i17 = fwkVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        fwkVar.i = i17 - Level.ALL_INT;
                    } else {
                        fwkVar = new fwk(this, continuation);
                    }
                } else {
                    fwkVar = new fwk(this, continuation);
                }
                Object obj9 = fwkVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = fwkVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    m1j m1jVar = new m1j(addVar, b3);
                    fwkVar.i = 1;
                    if (oh4Var.collect(m1jVar, fwkVar) == vo6Var9) {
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
                if (continuation instanceof jql) {
                    jqlVar = (jql) continuation;
                    int i19 = jqlVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        jqlVar.i = i19 - Level.ALL_INT;
                    } else {
                        jqlVar = new jql(this, continuation);
                    }
                } else {
                    jqlVar = new jql(this, continuation);
                }
                Object obj10 = jqlVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = jqlVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    mnl mnlVar = new mnl(addVar, (byte) 2);
                    jqlVar.i = 1;
                    if (oh4Var.collect(mnlVar, jqlVar) == vo6Var10) {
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
            default:
                if (continuation instanceof jw10) {
                    jw10Var = (jw10) continuation;
                    int i21 = jw10Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        jw10Var.i = i21 - Level.ALL_INT;
                    } else {
                        jw10Var = new jw10(this, continuation);
                    }
                } else {
                    jw10Var = new jw10(this, continuation);
                }
                Object obj11 = jw10Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = jw10Var.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    m500 m500Var = new m500(addVar, b3);
                    jw10Var.i = 1;
                    if (oh4Var.collect(m500Var, jw10Var) == vo6Var11) {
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
        }
    }
}
