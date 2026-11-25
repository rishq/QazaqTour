package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class efb implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nw3 c;

    public /* synthetic */ efb(nw3 nw3Var, byte b) {
        this.b = b;
        this.c = nw3Var;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0195  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:137:0x0211  */
    /* JADX WARN: Code duplicated, block: B:153:0x0250  */
    /* JADX WARN: Code duplicated, block: B:169:0x028f  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0117  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        cfb cfbVar;
        ffb ffbVar;
        hfb hfbVar;
        exe exeVar;
        z2h z2hVar;
        wwj wwjVar;
        ibm ibmVar;
        uem uemVar;
        wbs wbsVar;
        x4v x4vVar;
        z4v z4vVar;
        n0w n0wVar;
        byte b = this.b;
        byte b2 = 5;
        byte b3 = 7;
        nw3 nw3Var = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof cfb) {
                    cfbVar = (cfb) continuation;
                    int i = cfbVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        cfbVar.i = i - Level.ALL_INT;
                    } else {
                        cfbVar = new cfb(this, continuation);
                    }
                } else {
                    cfbVar = new cfb(this, continuation);
                }
                Object obj = cfbVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = cfbVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    ncb ncbVar = new ncb(addVar, b3);
                    cfbVar.i = 1;
                    if (nw3Var.collect(ncbVar, cfbVar) == vo6Var) {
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
                if (continuation instanceof ffb) {
                    ffbVar = (ffb) continuation;
                    int i3 = ffbVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        ffbVar.i = i3 - Level.ALL_INT;
                    } else {
                        ffbVar = new ffb(this, continuation);
                    }
                } else {
                    ffbVar = new ffb(this, continuation);
                }
                Object obj2 = ffbVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = ffbVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    ncb ncbVar2 = new ncb(addVar, (byte) 8);
                    ffbVar.i = 1;
                    if (nw3Var.collect(ncbVar2, ffbVar) == vo6Var2) {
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
                if (continuation instanceof hfb) {
                    hfbVar = (hfb) continuation;
                    int i5 = hfbVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        hfbVar.i = i5 - Level.ALL_INT;
                    } else {
                        hfbVar = new hfb(this, continuation);
                    }
                } else {
                    hfbVar = new hfb(this, continuation);
                }
                Object obj3 = hfbVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = hfbVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    ncb ncbVar3 = new ncb(addVar, (byte) 9);
                    hfbVar.i = 1;
                    if (nw3Var.collect(ncbVar3, hfbVar) == vo6Var3) {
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
                if (continuation instanceof exe) {
                    exeVar = (exe) continuation;
                    int i7 = exeVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        exeVar.i = i7 - Level.ALL_INT;
                    } else {
                        exeVar = new exe(this, continuation);
                    }
                } else {
                    exeVar = new exe(this, continuation);
                }
                Object obj4 = exeVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = exeVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    bpd bpdVar = new bpd(addVar, (byte) 14);
                    exeVar.i = 1;
                    if (nw3Var.collect(bpdVar, exeVar) == vo6Var4) {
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
                if (continuation instanceof z2h) {
                    z2hVar = (z2h) continuation;
                    int i9 = z2hVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        z2hVar.i = i9 - Level.ALL_INT;
                    } else {
                        z2hVar = new z2h(this, continuation);
                    }
                } else {
                    z2hVar = new z2h(this, continuation);
                }
                Object obj5 = z2hVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = z2hVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    kgg kggVar = new kgg(addVar, b2);
                    z2hVar.i = 1;
                    if (nw3Var.collect(kggVar, z2hVar) == vo6Var5) {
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
                if (continuation instanceof wwj) {
                    wwjVar = (wwj) continuation;
                    int i11 = wwjVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        wwjVar.i = i11 - Level.ALL_INT;
                    } else {
                        wwjVar = new wwj(this, continuation);
                    }
                } else {
                    wwjVar = new wwj(this, continuation);
                }
                Object obj6 = wwjVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = wwjVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    m1j m1jVar = new m1j(addVar, (byte) 11);
                    wwjVar.i = 1;
                    if (nw3Var.collect(m1jVar, wwjVar) == vo6Var6) {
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
                if (continuation instanceof ibm) {
                    ibmVar = (ibm) continuation;
                    int i13 = ibmVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        ibmVar.i = i13 - Level.ALL_INT;
                    } else {
                        ibmVar = new ibm(this, continuation);
                    }
                } else {
                    ibmVar = new ibm(this, continuation);
                }
                Object obj7 = ibmVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = ibmVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    mnl mnlVar = new mnl(addVar, (byte) 24);
                    ibmVar.i = 1;
                    if (nw3Var.collect(mnlVar, ibmVar) == vo6Var7) {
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
                if (continuation instanceof uem) {
                    uemVar = (uem) continuation;
                    int i15 = uemVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        uemVar.i = i15 - Level.ALL_INT;
                    } else {
                        uemVar = new uem(this, continuation);
                    }
                } else {
                    uemVar = new uem(this, continuation);
                }
                Object obj8 = uemVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = uemVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    jcm jcmVar = new jcm(addVar, (byte) 12);
                    uemVar.i = 1;
                    if (nw3Var.collect(jcmVar, uemVar) == vo6Var8) {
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
                if (continuation instanceof wbs) {
                    wbsVar = (wbs) continuation;
                    int i17 = wbsVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        wbsVar.i = i17 - Level.ALL_INT;
                    } else {
                        wbsVar = new wbs(this, continuation);
                    }
                } else {
                    wbsVar = new wbs(this, continuation);
                }
                Object obj9 = wbsVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = wbsVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    s9s s9sVar = new s9s(addVar, (byte) 15);
                    wbsVar.i = 1;
                    if (nw3Var.collect(s9sVar, wbsVar) == vo6Var9) {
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
                if (continuation instanceof x4v) {
                    x4vVar = (x4v) continuation;
                    int i19 = x4vVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        x4vVar.i = i19 - Level.ALL_INT;
                    } else {
                        x4vVar = new x4v(this, continuation);
                    }
                } else {
                    x4vVar = new x4v(this, continuation);
                }
                Object obj10 = x4vVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = x4vVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    inu inuVar = new inu(addVar, (byte) 4);
                    x4vVar.i = 1;
                    if (nw3Var.collect(inuVar, x4vVar) == vo6Var10) {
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
                if (continuation instanceof z4v) {
                    z4vVar = (z4v) continuation;
                    int i21 = z4vVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        z4vVar.i = i21 - Level.ALL_INT;
                    } else {
                        z4vVar = new z4v(this, continuation);
                    }
                } else {
                    z4vVar = new z4v(this, continuation);
                }
                Object obj11 = z4vVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = z4vVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    inu inuVar2 = new inu(addVar, b2);
                    z4vVar.i = 1;
                    if (nw3Var.collect(inuVar2, z4vVar) == vo6Var11) {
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
            default:
                if (continuation instanceof n0w) {
                    n0wVar = (n0w) continuation;
                    int i23 = n0wVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        n0wVar.i = i23 - Level.ALL_INT;
                    } else {
                        n0wVar = new n0w(this, continuation);
                    }
                } else {
                    n0wVar = new n0w(this, continuation);
                }
                Object obj12 = n0wVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = n0wVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    inu inuVar3 = new inu(addVar, b3);
                    n0wVar.i = 1;
                    if (nw3Var.collect(inuVar3, n0wVar) == vo6Var12) {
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
        }
    }
}
