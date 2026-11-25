package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xgs implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ xgs(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:143:0x0235  */
    /* JADX WARN: Code duplicated, block: B:159:0x0281  */
    /* JADX WARN: Code duplicated, block: B:198:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:214:0x0342  */
    /* JADX WARN: Code duplicated, block: B:230:0x037e  */
    /* JADX WARN: Code duplicated, block: B:250:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:266:0x0416  */
    /* JADX WARN: Code duplicated, block: B:282:0x0456  */
    /* JADX WARN: Code duplicated, block: B:302:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:318:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:334:0x0526  */
    /* JADX WARN: Code duplicated, block: B:350:0x056b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:369:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:388:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:404:0x063d  */
    /* JADX WARN: Code duplicated, block: B:420:0x0682  */
    /* JADX WARN: Code duplicated, block: B:436:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:452:0x0710  */
    /* JADX WARN: Code duplicated, block: B:468:0x0757  */
    /* JADX WARN: Code duplicated, block: B:491:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:507:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:523:0x082d  */
    /* JADX WARN: Code duplicated, block: B:539:0x0869  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x011d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0162  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        wgs wgsVar;
        zgs zgsVar;
        kls klsVar;
        ols olsVar;
        qls qlsVar;
        int i;
        sls slsVar;
        uls ulsVar;
        wls wlsVar;
        hms hmsVar;
        mxs mxsVar;
        l0t l0tVar;
        n0t n0tVar;
        p0t p0tVar;
        v0t v0tVar;
        nft nftVar;
        pft pftVar;
        rft rftVar;
        tft tftVar;
        vft vftVar;
        xft xftVar;
        zft zftVar;
        bgt bgtVar;
        b40 b40Var;
        String description;
        dgt dgtVar;
        zjt zjtVar;
        gnt gntVar;
        gst gstVar;
        rtt rttVar;
        a5u a5uVar;
        rhu rhuVar;
        zju zjuVar;
        byte b = this.b;
        int iC = 0;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof wgs) {
                    wgsVar = (wgs) continuation;
                    int i2 = wgsVar.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        wgsVar.i = i2 - Level.ALL_INT;
                    } else {
                        wgsVar = new wgs(this, continuation);
                    }
                } else {
                    wgsVar = new wgs(this, continuation);
                }
                Object obj2 = wgsVar.h;
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                int i3 = wgsVar.i;
                if (i3 == 0) {
                    hzg.W(obj2);
                    Object objValueOf = Boolean.valueOf(!((Boolean) obj).booleanValue());
                    wgsVar.i = 1;
                    if (addVar.emit(objValueOf, wgsVar) == obj3) {
                        return obj3;
                    }
                } else {
                    if (i3 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof zgs) {
                    zgsVar = (zgs) continuation;
                    int i4 = zgsVar.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        zgsVar.i = i4 - Level.ALL_INT;
                    } else {
                        zgsVar = new zgs(this, continuation);
                    }
                } else {
                    zgsVar = new zgs(this, continuation);
                }
                Object obj4 = zgsVar.h;
                Object obj5 = vo6.COROUTINE_SUSPENDED;
                int i5 = zgsVar.i;
                if (i5 == 0) {
                    hzg.W(obj4);
                    Object obj6 = Unit.a;
                    zgsVar.i = 1;
                    if (addVar.emit(obj6, zgsVar) == obj5) {
                        return obj5;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof kls) {
                    klsVar = (kls) continuation;
                    int i6 = klsVar.i;
                    if ((i6 & Level.ALL_INT) != 0) {
                        klsVar.i = i6 - Level.ALL_INT;
                    } else {
                        klsVar = new kls(this, continuation);
                    }
                } else {
                    klsVar = new kls(this, continuation);
                }
                Object obj7 = klsVar.h;
                Object obj8 = vo6.COROUTINE_SUSPENDED;
                int i7 = klsVar.i;
                if (i7 == 0) {
                    hzg.W(obj7);
                    Object objValueOf2 = Boolean.valueOf(((sm2) obj).c);
                    klsVar.i = 1;
                    if (addVar.emit(objValueOf2, klsVar) == obj8) {
                        return obj8;
                    }
                } else {
                    if (i7 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof ols) {
                    olsVar = (ols) continuation;
                    int i8 = olsVar.i;
                    if ((i8 & Level.ALL_INT) != 0) {
                        olsVar.i = i8 - Level.ALL_INT;
                    } else {
                        olsVar = new ols(this, continuation);
                    }
                } else {
                    olsVar = new ols(this, continuation);
                }
                Object obj9 = olsVar.h;
                Object obj10 = vo6.COROUTINE_SUSPENDED;
                int i9 = olsVar.i;
                if (i9 == 0) {
                    hzg.W(obj9);
                    Object objValueOf3 = String.valueOf(((ams) obj).a.c);
                    olsVar.i = 1;
                    if (addVar.emit(objValueOf3, olsVar) == obj10) {
                        return obj10;
                    }
                } else {
                    if (i9 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof qls) {
                    qlsVar = (qls) continuation;
                    int i10 = qlsVar.i;
                    if ((i10 & Level.ALL_INT) != 0) {
                        qlsVar.i = i10 - Level.ALL_INT;
                    } else {
                        qlsVar = new qls(this, continuation);
                    }
                } else {
                    qlsVar = new qls(this, continuation);
                }
                Object obj11 = qlsVar.h;
                Object obj12 = vo6.COROUTINE_SUSPENDED;
                int i11 = qlsVar.i;
                if (i11 == 0) {
                    hzg.W(obj11);
                    gm3 gm3Var = ((ams) obj).a;
                    if (gm3Var instanceof y58) {
                        i = R.string.refer_invite_your_friends;
                    } else {
                        if (!(gm3Var instanceof x58)) {
                            k530.a();
                            return null;
                        }
                        i = R.string.refer_invite_more_friends;
                    }
                    Object num = new Integer(i);
                    qlsVar.i = 1;
                    if (addVar.emit(num, qlsVar) == obj12) {
                        return obj12;
                    }
                } else {
                    if (i11 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof sls) {
                    slsVar = (sls) continuation;
                    int i12 = slsVar.i;
                    if ((i12 & Level.ALL_INT) != 0) {
                        slsVar.i = i12 - Level.ALL_INT;
                    } else {
                        slsVar = new sls(this, continuation);
                    }
                } else {
                    slsVar = new sls(this, continuation);
                }
                Object obj13 = slsVar.h;
                Object obj14 = vo6.COROUTINE_SUSPENDED;
                int i13 = slsVar.i;
                if (i13 == 0) {
                    hzg.W(obj13);
                    Object num2 = new Integer(doy.c(((ams) obj).a instanceof y58));
                    slsVar.i = 1;
                    if (addVar.emit(num2, slsVar) == obj14) {
                        return obj14;
                    }
                } else {
                    if (i13 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof uls) {
                    ulsVar = (uls) continuation;
                    int i14 = ulsVar.i;
                    if ((i14 & Level.ALL_INT) != 0) {
                        ulsVar.i = i14 - Level.ALL_INT;
                    } else {
                        ulsVar = new uls(this, continuation);
                    }
                } else {
                    ulsVar = new uls(this, continuation);
                }
                Object obj15 = ulsVar.h;
                Object obj16 = vo6.COROUTINE_SUSPENDED;
                int i15 = ulsVar.i;
                if (i15 == 0) {
                    hzg.W(obj15);
                    Object num3 = new Integer(doy.c(((ams) obj).a instanceof x58));
                    ulsVar.i = 1;
                    if (addVar.emit(num3, ulsVar) == obj16) {
                        return obj16;
                    }
                } else {
                    if (i15 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof wls) {
                    wlsVar = (wls) continuation;
                    int i16 = wlsVar.i;
                    if ((i16 & Level.ALL_INT) != 0) {
                        wlsVar.i = i16 - Level.ALL_INT;
                    } else {
                        wlsVar = new wls(this, continuation);
                    }
                } else {
                    wlsVar = new wls(this, continuation);
                }
                Object obj17 = wlsVar.h;
                Object obj18 = vo6.COROUTINE_SUSPENDED;
                int i17 = wlsVar.i;
                if (i17 == 0) {
                    hzg.W(obj17);
                    Object num4 = new Integer(doy.c(((ams) obj).a instanceof x58));
                    wlsVar.i = 1;
                    if (addVar.emit(num4, wlsVar) == obj18) {
                        return obj18;
                    }
                } else {
                    if (i17 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof hms) {
                    hmsVar = (hms) continuation;
                    int i18 = hmsVar.i;
                    if ((i18 & Level.ALL_INT) != 0) {
                        hmsVar.i = i18 - Level.ALL_INT;
                    } else {
                        hmsVar = new hms(this, continuation);
                    }
                } else {
                    hmsVar = new hms(this, continuation);
                }
                Object obj19 = hmsVar.h;
                Object obj20 = vo6.COROUTINE_SUSPENDED;
                int i19 = hmsVar.i;
                if (i19 == 0) {
                    hzg.W(obj19);
                    Object num5 = new Integer(((qms) obj).b.getTitleResId());
                    hmsVar.i = 1;
                    if (addVar.emit(num5, hmsVar) == obj20) {
                        return obj20;
                    }
                } else {
                    if (i19 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof mxs) {
                    mxsVar = (mxs) continuation;
                    int i20 = mxsVar.i;
                    if ((i20 & Level.ALL_INT) != 0) {
                        mxsVar.i = i20 - Level.ALL_INT;
                    } else {
                        mxsVar = new mxs(this, continuation);
                    }
                } else {
                    mxsVar = new mxs(this, continuation);
                }
                Object obj21 = mxsVar.h;
                Object obj22 = vo6.COROUTINE_SUSPENDED;
                int i21 = mxsVar.i;
                if (i21 == 0) {
                    hzg.W(obj21);
                    Object obj23 = ((mek) obj).f.a;
                    mxsVar.i = 1;
                    if (addVar.emit(obj23, mxsVar) == obj22) {
                        return obj22;
                    }
                } else {
                    if (i21 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof l0t) {
                    l0tVar = (l0t) continuation;
                    int i22 = l0tVar.i;
                    if ((i22 & Level.ALL_INT) != 0) {
                        l0tVar.i = i22 - Level.ALL_INT;
                    } else {
                        l0tVar = new l0t(this, continuation);
                    }
                } else {
                    l0tVar = new l0t(this, continuation);
                }
                Object obj24 = l0tVar.h;
                Object obj25 = vo6.COROUTINE_SUSPENDED;
                int i23 = l0tVar.i;
                if (i23 == 0) {
                    hzg.W(obj24);
                    Object num6 = new Integer(doy.c(((d1t) obj).b != y0t.None));
                    l0tVar.i = 1;
                    if (addVar.emit(num6, l0tVar) == obj25) {
                        return obj25;
                    }
                } else {
                    if (i23 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof n0t) {
                    n0tVar = (n0t) continuation;
                    int i24 = n0tVar.i;
                    if ((i24 & Level.ALL_INT) != 0) {
                        n0tVar.i = i24 - Level.ALL_INT;
                    } else {
                        n0tVar = new n0t(this, continuation);
                    }
                } else {
                    n0tVar = new n0t(this, continuation);
                }
                Object obj26 = n0tVar.h;
                Object obj27 = vo6.COROUTINE_SUSPENDED;
                int i25 = n0tVar.i;
                if (i25 == 0) {
                    hzg.W(obj26);
                    Object num7 = new Integer(doy.c(((d1t) obj).b == y0t.None));
                    n0tVar.i = 1;
                    if (addVar.emit(num7, n0tVar) == obj27) {
                        return obj27;
                    }
                } else {
                    if (i25 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof p0t) {
                    p0tVar = (p0t) continuation;
                    int i26 = p0tVar.i;
                    if ((i26 & Level.ALL_INT) != 0) {
                        p0tVar.i = i26 - Level.ALL_INT;
                    } else {
                        p0tVar = new p0t(this, continuation);
                    }
                } else {
                    p0tVar = new p0t(this, continuation);
                }
                Object obj28 = p0tVar.h;
                Object obj29 = vo6.COROUTINE_SUSPENDED;
                int i27 = p0tVar.i;
                if (i27 == 0) {
                    hzg.W(obj28);
                    Object num8 = new Integer(doy.c(((d1t) obj).c));
                    p0tVar.i = 1;
                    if (addVar.emit(num8, p0tVar) == obj29) {
                        return obj29;
                    }
                } else {
                    if (i27 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof v0t) {
                    v0tVar = (v0t) continuation;
                    int i28 = v0tVar.i;
                    if ((i28 & Level.ALL_INT) != 0) {
                        v0tVar.i = i28 - Level.ALL_INT;
                    } else {
                        v0tVar = new v0t(this, continuation);
                    }
                } else {
                    v0tVar = new v0t(this, continuation);
                }
                Object obj30 = v0tVar.h;
                Object obj31 = vo6.COROUTINE_SUSPENDED;
                int i29 = v0tVar.i;
                if (i29 == 0) {
                    hzg.W(obj30);
                    Object objValueOf4 = Boolean.valueOf(((d1t) obj).d);
                    v0tVar.i = 1;
                    if (addVar.emit(objValueOf4, v0tVar) == obj31) {
                        return obj31;
                    }
                } else {
                    if (i29 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof nft) {
                    nftVar = (nft) continuation;
                    int i30 = nftVar.i;
                    if ((i30 & Level.ALL_INT) != 0) {
                        nftVar.i = i30 - Level.ALL_INT;
                    } else {
                        nftVar = new nft(this, continuation);
                    }
                } else {
                    nftVar = new nft(this, continuation);
                }
                Object obj32 = nftVar.h;
                Object obj33 = vo6.COROUTINE_SUSPENDED;
                int i31 = nftVar.i;
                if (i31 == 0) {
                    hzg.W(obj32);
                    Object f = new Float(((ecs) obj).u);
                    nftVar.i = 1;
                    if (addVar.emit(f, nftVar) == obj33) {
                        return obj33;
                    }
                } else {
                    if (i31 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj32);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof pft) {
                    pftVar = (pft) continuation;
                    int i32 = pftVar.i;
                    if ((i32 & Level.ALL_INT) != 0) {
                        pftVar.i = i32 - Level.ALL_INT;
                    } else {
                        pftVar = new pft(this, continuation);
                    }
                } else {
                    pftVar = new pft(this, continuation);
                }
                Object obj34 = pftVar.h;
                Object obj35 = vo6.COROUTINE_SUSPENDED;
                int i33 = pftVar.i;
                if (i33 == 0) {
                    hzg.W(obj34);
                    ecs ecsVar = (ecs) obj;
                    Object objB = ecsVar.v.length() > 0 ? d6e.B("“", ecsVar.v, "”") : "";
                    pftVar.i = 1;
                    if (addVar.emit(objB, pftVar) == obj35) {
                        return obj35;
                    }
                } else {
                    if (i33 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj34);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof rft) {
                    rftVar = (rft) continuation;
                    int i34 = rftVar.i;
                    if ((i34 & Level.ALL_INT) != 0) {
                        rftVar.i = i34 - Level.ALL_INT;
                    } else {
                        rftVar = new rft(this, continuation);
                    }
                } else {
                    rftVar = new rft(this, continuation);
                }
                Object obj36 = rftVar.h;
                Object obj37 = vo6.COROUTINE_SUSPENDED;
                int i35 = rftVar.i;
                if (i35 == 0) {
                    hzg.W(obj36);
                    Object objValueOf5 = Boolean.valueOf(((ecs) obj).w);
                    rftVar.i = 1;
                    if (addVar.emit(objValueOf5, rftVar) == obj37) {
                        return obj37;
                    }
                } else {
                    if (i35 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj36);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof tft) {
                    tftVar = (tft) continuation;
                    int i36 = tftVar.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        tftVar.i = i36 - Level.ALL_INT;
                    } else {
                        tftVar = new tft(this, continuation);
                    }
                } else {
                    tftVar = new tft(this, continuation);
                }
                Object obj38 = tftVar.h;
                Object obj39 = vo6.COROUTINE_SUSPENDED;
                int i37 = tftVar.i;
                if (i37 == 0) {
                    hzg.W(obj38);
                    Object num9 = new Integer(doy.c(((ecs) obj).x.getShow()));
                    tftVar.i = 1;
                    if (addVar.emit(num9, tftVar) == obj39) {
                        return obj39;
                    }
                } else {
                    if (i37 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj38);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof vft) {
                    vftVar = (vft) continuation;
                    int i38 = vftVar.i;
                    if ((i38 & Level.ALL_INT) != 0) {
                        vftVar.i = i38 - Level.ALL_INT;
                    } else {
                        vftVar = new vft(this, continuation);
                    }
                } else {
                    vftVar = new vft(this, continuation);
                }
                Object obj40 = vftVar.h;
                Object obj41 = vo6.COROUTINE_SUSPENDED;
                int i39 = vftVar.i;
                if (i39 == 0) {
                    hzg.W(obj40);
                    Integer label = ((ecs) obj).x.getLabel();
                    Object num10 = new Integer(label != null ? label.intValue() : R.string.empty);
                    vftVar.i = 1;
                    if (addVar.emit(num10, vftVar) == obj41) {
                        return obj41;
                    }
                } else {
                    if (i39 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj40);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof xft) {
                    xftVar = (xft) continuation;
                    int i40 = xftVar.i;
                    if ((i40 & Level.ALL_INT) != 0) {
                        xftVar.i = i40 - Level.ALL_INT;
                    } else {
                        xftVar = new xft(this, continuation);
                    }
                } else {
                    xftVar = new xft(this, continuation);
                }
                Object obj42 = xftVar.h;
                Object obj43 = vo6.COROUTINE_SUSPENDED;
                int i41 = xftVar.i;
                if (i41 == 0) {
                    hzg.W(obj42);
                    Object obj44 = ((ecs) obj).z;
                    xftVar.i = 1;
                    if (addVar.emit(obj44, xftVar) == obj43) {
                        return obj43;
                    }
                } else {
                    if (i41 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj42);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof zft) {
                    zftVar = (zft) continuation;
                    int i42 = zftVar.i;
                    if ((i42 & Level.ALL_INT) != 0) {
                        zftVar.i = i42 - Level.ALL_INT;
                    } else {
                        zftVar = new zft(this, continuation);
                    }
                } else {
                    zftVar = new zft(this, continuation);
                }
                Object obj45 = zftVar.h;
                Object obj46 = vo6.COROUTINE_SUSPENDED;
                int i43 = zftVar.i;
                if (i43 == 0) {
                    hzg.W(obj45);
                    Object num11 = new Integer(doy.c(!((ecs) obj).z.isEmpty()));
                    zftVar.i = 1;
                    if (addVar.emit(num11, zftVar) == obj46) {
                        return obj46;
                    }
                } else {
                    if (i43 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj45);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof bgt) {
                    bgtVar = (bgt) continuation;
                    int i44 = bgtVar.i;
                    if ((i44 & Level.ALL_INT) != 0) {
                        bgtVar.i = i44 - Level.ALL_INT;
                    } else {
                        bgtVar = new bgt(this, continuation);
                    }
                } else {
                    bgtVar = new bgt(this, continuation);
                }
                Object obj47 = bgtVar.h;
                Object obj48 = vo6.COROUTINE_SUSPENDED;
                int i45 = bgtVar.i;
                if (i45 == 0) {
                    hzg.W(obj47);
                    ecs ecsVar2 = (ecs) obj;
                    float f2 = ecsVar2.u;
                    Object[] objArr = (f2 == 0.0f && ((b40Var = ecsVar2.c) == null || (description = b40Var.getDescription()) == null || description.length() == 0)) ? false : true;
                    boolean z = ecsVar2.i;
                    if (z || f2 == 0.0f) {
                        iC = (z || f2 != 0.0f) ? doy.c(objArr == true || ecsVar2.h != null) : 8;
                    }
                    Object num12 = new Integer(iC);
                    bgtVar.i = 1;
                    if (addVar.emit(num12, bgtVar) == obj48) {
                        return obj48;
                    }
                } else {
                    if (i45 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj47);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof dgt) {
                    dgtVar = (dgt) continuation;
                    int i46 = dgtVar.i;
                    if ((i46 & Level.ALL_INT) != 0) {
                        dgtVar.i = i46 - Level.ALL_INT;
                    } else {
                        dgtVar = new dgt(this, continuation);
                    }
                } else {
                    dgtVar = new dgt(this, continuation);
                }
                Object obj49 = dgtVar.h;
                Object obj50 = vo6.COROUTINE_SUSPENDED;
                int i47 = dgtVar.i;
                if (i47 == 0) {
                    hzg.W(obj49);
                    Object num13 = new Integer(doy.c(!((ecs) obj).A.isEmpty()));
                    dgtVar.i = 1;
                    if (addVar.emit(num13, dgtVar) == obj50) {
                        return obj50;
                    }
                } else {
                    if (i47 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj49);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof zjt) {
                    zjtVar = (zjt) continuation;
                    int i48 = zjtVar.i;
                    if ((i48 & Level.ALL_INT) != 0) {
                        zjtVar.i = i48 - Level.ALL_INT;
                    } else {
                        zjtVar = new zjt(this, continuation);
                    }
                } else {
                    zjtVar = new zjt(this, continuation);
                }
                Object obj51 = zjtVar.h;
                Object obj52 = vo6.COROUTINE_SUSPENDED;
                int i49 = zjtVar.i;
                if (i49 == 0) {
                    hzg.W(obj51);
                    Object objValueOf6 = Boolean.valueOf(((Number) obj).intValue() > 0);
                    zjtVar.i = 1;
                    if (addVar.emit(objValueOf6, zjtVar) == obj52) {
                        return obj52;
                    }
                } else {
                    if (i49 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj51);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof gnt) {
                    gntVar = (gnt) continuation;
                    int i50 = gntVar.i;
                    if ((i50 & Level.ALL_INT) != 0) {
                        gntVar.i = i50 - Level.ALL_INT;
                    } else {
                        gntVar = new gnt(this, continuation);
                    }
                } else {
                    gntVar = new gnt(this, continuation);
                }
                Object obj53 = gntVar.h;
                Object obj54 = vo6.COROUTINE_SUSPENDED;
                int i51 = gntVar.i;
                if (i51 == 0) {
                    hzg.W(obj53);
                    Collection collectionValues = ((jnt) obj).b.values();
                    collectionValues.getClass();
                    Object objM0 = CollectionsKt.M0(collectionValues);
                    gntVar.i = 1;
                    if (addVar.emit(objM0, gntVar) == obj54) {
                        return obj54;
                    }
                } else {
                    if (i51 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj53);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof gst) {
                    gstVar = (gst) continuation;
                    int i52 = gstVar.i;
                    if ((i52 & Level.ALL_INT) != 0) {
                        gstVar.i = i52 - Level.ALL_INT;
                    } else {
                        gstVar = new gst(this, continuation);
                    }
                } else {
                    gstVar = new gst(this, continuation);
                }
                Object obj55 = gstVar.h;
                Object obj56 = vo6.COROUTINE_SUSPENDED;
                int i53 = gstVar.i;
                if (i53 == 0) {
                    hzg.W(obj55);
                    if (!((Collection) ((Pair) obj).b).isEmpty()) {
                        gstVar.i = 1;
                        if (addVar.emit(obj, gstVar) == obj56) {
                            return obj56;
                        }
                    }
                } else {
                    if (i53 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj55);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof rtt) {
                    rttVar = (rtt) continuation;
                    int i54 = rttVar.i;
                    if ((i54 & Level.ALL_INT) != 0) {
                        rttVar.i = i54 - Level.ALL_INT;
                    } else {
                        rttVar = new rtt(this, continuation);
                    }
                } else {
                    rttVar = new rtt(this, continuation);
                }
                Object obj57 = rttVar.h;
                Object obj58 = vo6.COROUTINE_SUSPENDED;
                int i55 = rttVar.i;
                if (i55 == 0) {
                    hzg.W(obj57);
                    Object objValueOf7 = Boolean.valueOf(s9j.S((List) obj) > 0);
                    rttVar.i = 1;
                    if (addVar.emit(objValueOf7, rttVar) == obj58) {
                        return obj58;
                    }
                } else {
                    if (i55 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj57);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof a5u) {
                    a5uVar = (a5u) continuation;
                    int i56 = a5uVar.i;
                    if ((i56 & Level.ALL_INT) != 0) {
                        a5uVar.i = i56 - Level.ALL_INT;
                    } else {
                        a5uVar = new a5u(this, continuation);
                    }
                } else {
                    a5uVar = new a5u(this, continuation);
                }
                Object obj59 = a5uVar.h;
                Object obj60 = vo6.COROUTINE_SUSPENDED;
                int i57 = a5uVar.i;
                if (i57 == 0) {
                    hzg.W(obj59);
                    if (obj instanceof cyt) {
                        a5uVar.i = 1;
                        if (addVar.emit(obj, a5uVar) == obj60) {
                            return obj60;
                        }
                    }
                } else {
                    if (i57 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj59);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof rhu) {
                    rhuVar = (rhu) continuation;
                    int i58 = rhuVar.i;
                    if ((i58 & Level.ALL_INT) != 0) {
                        rhuVar.i = i58 - Level.ALL_INT;
                    } else {
                        rhuVar = new rhu(this, continuation);
                    }
                } else {
                    rhuVar = new rhu(this, continuation);
                }
                Object obj61 = rhuVar.h;
                Object obj62 = vo6.COROUTINE_SUSPENDED;
                int i59 = rhuVar.i;
                if (i59 == 0) {
                    hzg.W(obj61);
                    if (((Boolean) obj).booleanValue()) {
                        rhuVar.i = 1;
                        if (addVar.emit(obj, rhuVar) == obj62) {
                            return obj62;
                        }
                    }
                } else {
                    if (i59 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj61);
                }
                return Unit.a;
            default:
                if (continuation instanceof zju) {
                    zjuVar = (zju) continuation;
                    int i60 = zjuVar.i;
                    if ((i60 & Level.ALL_INT) != 0) {
                        zjuVar.i = i60 - Level.ALL_INT;
                    } else {
                        zjuVar = new zju(this, continuation);
                    }
                } else {
                    zjuVar = new zju(this, continuation);
                }
                Object obj63 = zjuVar.h;
                Object obj64 = vo6.COROUTINE_SUSPENDED;
                int i61 = zjuVar.i;
                if (i61 == 0) {
                    hzg.W(obj63);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj65 : (List) obj) {
                        if (((e120) obj65).c == x120.Trail) {
                            arrayList.add(obj65);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        phd.g(((e120) it.next()).a, arrayList2);
                    }
                    Object objQ0 = CollectionsKt.Q0(arrayList2);
                    zjuVar.i = 1;
                    if (addVar.emit(objQ0, zjuVar) == obj64) {
                        return obj64;
                    }
                } else {
                    if (i61 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj63);
                }
                return Unit.a;
        }
    }
}
