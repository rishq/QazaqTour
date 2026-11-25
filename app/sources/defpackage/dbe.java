package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dbe implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dgd c;

    public /* synthetic */ dbe(dgd dgdVar, byte b) {
        this.b = b;
        this.c = dgdVar;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0101  */
    /* JADX WARN: Code duplicated, block: B:83:0x013e  */
    /* JADX WARN: Code duplicated, block: B:99:0x017b  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        bbe bbeVar;
        mmn mmnVar;
        umn umnVar;
        wmn wmnVar;
        whp whpVar;
        cip cipVar;
        vlw vlwVar;
        k120 k120Var;
        byte b = this.b;
        byte b2 = 11;
        byte b3 = 9;
        byte b4 = 10;
        dgd dgdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof bbe) {
                    bbeVar = (bbe) continuation;
                    int i = bbeVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        bbeVar.i = i - Level.ALL_INT;
                    } else {
                        bbeVar = new bbe(this, continuation);
                    }
                } else {
                    bbeVar = new bbe(this, continuation);
                }
                Object obj = bbeVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = bbeVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    bpd bpdVar = new bpd(addVar, b3);
                    bbeVar.i = 1;
                    if (dgdVar.collect(bpdVar, bbeVar) == vo6Var) {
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
                if (continuation instanceof mmn) {
                    mmnVar = (mmn) continuation;
                    int i3 = mmnVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        mmnVar.i = i3 - Level.ALL_INT;
                    } else {
                        mmnVar = new mmn(this, continuation);
                    }
                } else {
                    mmnVar = new mmn(this, continuation);
                }
                Object obj2 = mmnVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = mmnVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    znm znmVar = new znm(addVar, b3);
                    mmnVar.i = 1;
                    if (dgdVar.collect(znmVar, mmnVar) == vo6Var2) {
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
                if (continuation instanceof umn) {
                    umnVar = (umn) continuation;
                    int i5 = umnVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        umnVar.i = i5 - Level.ALL_INT;
                    } else {
                        umnVar = new umn(this, continuation);
                    }
                } else {
                    umnVar = new umn(this, continuation);
                }
                Object obj3 = umnVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = umnVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    znm znmVar2 = new znm(addVar, b4);
                    umnVar.i = 1;
                    if (dgdVar.collect(znmVar2, umnVar) == vo6Var3) {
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
                if (continuation instanceof wmn) {
                    wmnVar = (wmn) continuation;
                    int i7 = wmnVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        wmnVar.i = i7 - Level.ALL_INT;
                    } else {
                        wmnVar = new wmn(this, continuation);
                    }
                } else {
                    wmnVar = new wmn(this, continuation);
                }
                Object obj4 = wmnVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = wmnVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    znm znmVar3 = new znm(addVar, b2);
                    wmnVar.i = 1;
                    if (dgdVar.collect(znmVar3, wmnVar) == vo6Var4) {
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
                if (continuation instanceof whp) {
                    whpVar = (whp) continuation;
                    int i9 = whpVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        whpVar.i = i9 - Level.ALL_INT;
                    } else {
                        whpVar = new whp(this, continuation);
                    }
                } else {
                    whpVar = new whp(this, continuation);
                }
                Object obj5 = whpVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = whpVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    qoo qooVar = new qoo(addVar, b4);
                    whpVar.i = 1;
                    if (dgdVar.collect(qooVar, whpVar) == vo6Var5) {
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
                if (continuation instanceof cip) {
                    cipVar = (cip) continuation;
                    int i11 = cipVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        cipVar.i = i11 - Level.ALL_INT;
                    } else {
                        cipVar = new cip(this, continuation);
                    }
                } else {
                    cipVar = new cip(this, continuation);
                }
                Object obj6 = cipVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = cipVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    qoo qooVar2 = new qoo(addVar, b2);
                    cipVar.i = 1;
                    if (dgdVar.collect(qooVar2, cipVar) == vo6Var6) {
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
                if (continuation instanceof vlw) {
                    vlwVar = (vlw) continuation;
                    int i13 = vlwVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        vlwVar.i = i13 - Level.ALL_INT;
                    } else {
                        vlwVar = new vlw(this, continuation);
                    }
                } else {
                    vlwVar = new vlw(this, continuation);
                }
                Object obj7 = vlwVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = vlwVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    inu inuVar = new inu(addVar, (byte) 15);
                    vlwVar.i = 1;
                    if (dgdVar.collect(inuVar, vlwVar) == vo6Var7) {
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
                if (continuation instanceof k120) {
                    k120Var = (k120) continuation;
                    int i15 = k120Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        k120Var.i = i15 - Level.ALL_INT;
                    } else {
                        k120Var = new k120(this, continuation);
                    }
                } else {
                    k120Var = new k120(this, continuation);
                }
                Object obj8 = k120Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = k120Var.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    m500 m500Var = new m500(addVar, (byte) 25);
                    k120Var.i = 1;
                    if (dgdVar.collect(m500Var, k120Var) == vo6Var8) {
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
                Object objCollect = dgdVar.collect(new ds20(addVar, b3), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            default:
                Object objCollect2 = dgdVar.collect(new ds20(addVar, b4), continuation);
                return objCollect2 == vo6.COROUTINE_SUSPENDED ? objCollect2 : Unit.a;
        }
    }
}
