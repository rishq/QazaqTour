package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ncb implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public ncb(add addVar, ezb ezbVar) {
        this.b = (byte) 24;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x039e  */
    /* JADX WARN: Code duplicated, block: B:181:0x03de  */
    /* JADX WARN: Code duplicated, block: B:199:0x0421  */
    /* JADX WARN: Code duplicated, block: B:217:0x0464  */
    /* JADX WARN: Code duplicated, block: B:233:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:249:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:265:0x052a  */
    /* JADX WARN: Code duplicated, block: B:290:0x0577  */
    /* JADX WARN: Code duplicated, block: B:315:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:333:0x0602  */
    /* JADX WARN: Code duplicated, block: B:351:0x0640  */
    /* JADX WARN: Code duplicated, block: B:367:0x0683  */
    /* JADX WARN: Code duplicated, block: B:385:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:401:0x0705  */
    /* JADX WARN: Code duplicated, block: B:417:0x0741  */
    /* JADX WARN: Code duplicated, block: B:435:0x0782  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:453:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:471:0x0804  */
    /* JADX WARN: Code duplicated, block: B:487:0x0847  */
    /* JADX WARN: Code duplicated, block: B:505:0x088a  */
    /* JADX WARN: Code duplicated, block: B:521:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:539:0x0910  */
    /* JADX WARN: Code duplicated, block: B:555:0x0951  */
    /* JADX WARN: Code duplicated, block: B:577:0x099b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x0127  */
    /* JADX WARN: Code duplicated, block: B:93:0x0168  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        mcb mcbVar;
        xcb xcbVar;
        zcb zcbVar;
        cdb cdbVar;
        fdb fdbVar;
        reb rebVar;
        teb tebVar;
        dfb dfbVar;
        gfb gfbVar;
        ifb ifbVar;
        kfb kfbVar;
        mfb mfbVar;
        qfb qfbVar;
        sfb sfbVar;
        bmb bmbVar;
        dmb dmbVar;
        mtb mtbVar;
        otb otbVar;
        iub iubVar;
        kub kubVar;
        mub mubVar;
        bvb bvbVar;
        dvb dvbVar;
        fvb fvbVar;
        dzb dzbVar;
        int i;
        gzb gzbVar;
        String strValueOf;
        String str;
        p1c p1cVar;
        r1c r1cVar;
        x1c x1cVar;
        k2c k2cVar;
        m2c m2cVar;
        byte b = this.b;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof mcb) {
                    mcbVar = (mcb) continuation;
                    int i2 = mcbVar.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        mcbVar.i = i2 - Level.ALL_INT;
                    } else {
                        mcbVar = new mcb(this, continuation);
                    }
                } else {
                    mcbVar = new mcb(this, continuation);
                }
                Object obj2 = mcbVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i3 = mcbVar.i;
                if (i3 == 0) {
                    hzg.W(obj2);
                    irj irjVar = (irj) obj;
                    vie vieVar = irjVar.a;
                    gf30 gf30Var = irjVar.c;
                    qt8 qt8Var = irjVar.d;
                    qt8 qt8Var2 = irjVar.e;
                    hrj hrjVar = (vieVar == null || gf30Var == null || qt8Var == null || qt8Var2 == null) ? null : new hrj(vieVar, gf30Var.a, qt8Var.a, qt8Var2.a);
                    mcbVar.i = 1;
                    if (addVar.emit(hrjVar, mcbVar) == vo6Var) {
                        return vo6Var;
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
                if (continuation instanceof xcb) {
                    xcbVar = (xcb) continuation;
                    int i4 = xcbVar.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        xcbVar.i = i4 - Level.ALL_INT;
                    } else {
                        xcbVar = new xcb(this, continuation);
                    }
                } else {
                    xcbVar = new xcb(this, continuation);
                }
                Object obj3 = xcbVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i5 = xcbVar.i;
                if (i5 == 0) {
                    hzg.W(obj3);
                    wrb wrbVar = (wrb) obj;
                    ulq ulqVar = wrbVar != null ? new ulq(wrbVar.a) : null;
                    xcbVar.i = 1;
                    if (addVar.emit(ulqVar, xcbVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof zcb) {
                    zcbVar = (zcb) continuation;
                    int i6 = zcbVar.i;
                    if ((i6 & Level.ALL_INT) != 0) {
                        zcbVar.i = i6 - Level.ALL_INT;
                    } else {
                        zcbVar = new zcb(this, continuation);
                    }
                } else {
                    zcbVar = new zcb(this, continuation);
                }
                Object obj4 = zcbVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i7 = zcbVar.i;
                if (i7 == 0) {
                    hzg.W(obj4);
                    i43 i43Var = ((mek) obj).f.a;
                    zcbVar.i = 1;
                    if (addVar.emit(i43Var, zcbVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i7 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof cdb) {
                    cdbVar = (cdb) continuation;
                    int i8 = cdbVar.i;
                    if ((i8 & Level.ALL_INT) != 0) {
                        cdbVar.i = i8 - Level.ALL_INT;
                    } else {
                        cdbVar = new cdb(this, continuation);
                    }
                } else {
                    cdbVar = new cdb(this, continuation);
                }
                Object obj5 = cdbVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i9 = cdbVar.i;
                if (i9 == 0) {
                    hzg.W(obj5);
                    if (((Boolean) obj).booleanValue()) {
                        cdbVar.i = 1;
                        if (addVar.emit(obj, cdbVar) == vo6Var4) {
                            return vo6Var4;
                        }
                    }
                } else {
                    if (i9 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof fdb) {
                    fdbVar = (fdb) continuation;
                    int i10 = fdbVar.i;
                    if ((i10 & Level.ALL_INT) != 0) {
                        fdbVar.i = i10 - Level.ALL_INT;
                    } else {
                        fdbVar = new fdb(this, continuation);
                    }
                } else {
                    fdbVar = new fdb(this, continuation);
                }
                Object obj6 = fdbVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i11 = fdbVar.i;
                if (i11 == 0) {
                    hzg.W(obj6);
                    Boolean boolValueOf = Boolean.valueOf(((ExploreHeaderViewState) obj).f);
                    fdbVar.i = 1;
                    if (addVar.emit(boolValueOf, fdbVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i11 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof reb) {
                    rebVar = (reb) continuation;
                    int i12 = rebVar.i;
                    if ((i12 & Level.ALL_INT) != 0) {
                        rebVar.i = i12 - Level.ALL_INT;
                    } else {
                        rebVar = new reb(this, continuation);
                    }
                } else {
                    rebVar = new reb(this, continuation);
                }
                Object obj7 = rebVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i13 = rebVar.i;
                if (i13 == 0) {
                    hzg.W(obj7);
                    if (((Boolean) obj).booleanValue()) {
                        rebVar.i = 1;
                        if (addVar.emit(obj, rebVar) == vo6Var6) {
                            return vo6Var6;
                        }
                    }
                } else {
                    if (i13 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof teb) {
                    tebVar = (teb) continuation;
                    int i14 = tebVar.i;
                    if ((i14 & Level.ALL_INT) != 0) {
                        tebVar.i = i14 - Level.ALL_INT;
                    } else {
                        tebVar = new teb(this, continuation);
                    }
                } else {
                    tebVar = new teb(this, continuation);
                }
                Object obj8 = tebVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i15 = tebVar.i;
                if (i15 == 0) {
                    hzg.W(obj8);
                    Boolean boolValueOf2 = Boolean.valueOf(((gtj) obj).e);
                    tebVar.i = 1;
                    if (addVar.emit(boolValueOf2, tebVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i15 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof dfb) {
                    dfbVar = (dfb) continuation;
                    int i16 = dfbVar.i;
                    if ((i16 & Level.ALL_INT) != 0) {
                        dfbVar.i = i16 - Level.ALL_INT;
                    } else {
                        dfbVar = new dfb(this, continuation);
                    }
                } else {
                    dfbVar = new dfb(this, continuation);
                }
                Object obj9 = dfbVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i17 = dfbVar.i;
                if (i17 == 0) {
                    hzg.W(obj9);
                    if (((v4k) obj) instanceof u4k) {
                        dfbVar.i = 1;
                        if (addVar.emit(obj, dfbVar) == vo6Var8) {
                            return vo6Var8;
                        }
                    }
                } else {
                    if (i17 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof gfb) {
                    gfbVar = (gfb) continuation;
                    int i18 = gfbVar.i;
                    if ((i18 & Level.ALL_INT) != 0) {
                        gfbVar.i = i18 - Level.ALL_INT;
                    } else {
                        gfbVar = new gfb(this, continuation);
                    }
                } else {
                    gfbVar = new gfb(this, continuation);
                }
                Object obj10 = gfbVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i19 = gfbVar.i;
                if (i19 == 0) {
                    hzg.W(obj10);
                    if (((f5k) obj) instanceof e5k) {
                        gfbVar.i = 1;
                        if (addVar.emit(obj, gfbVar) == vo6Var9) {
                            return vo6Var9;
                        }
                    }
                } else {
                    if (i19 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof ifb) {
                    ifbVar = (ifb) continuation;
                    int i20 = ifbVar.i;
                    if ((i20 & Level.ALL_INT) != 0) {
                        ifbVar.i = i20 - Level.ALL_INT;
                    } else {
                        ifbVar = new ifb(this, continuation);
                    }
                } else {
                    ifbVar = new ifb(this, continuation);
                }
                Object obj11 = ifbVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i21 = ifbVar.i;
                if (i21 == 0) {
                    hzg.W(obj11);
                    if (((y4k) obj) instanceof w4k) {
                        ifbVar.i = 1;
                        if (addVar.emit(obj, ifbVar) == vo6Var10) {
                            return vo6Var10;
                        }
                    }
                } else {
                    if (i21 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof kfb) {
                    kfbVar = (kfb) continuation;
                    int i22 = kfbVar.i;
                    if ((i22 & Level.ALL_INT) != 0) {
                        kfbVar.i = i22 - Level.ALL_INT;
                    } else {
                        kfbVar = new kfb(this, continuation);
                    }
                } else {
                    kfbVar = new kfb(this, continuation);
                }
                Object obj12 = kfbVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i23 = kfbVar.i;
                if (i23 == 0) {
                    hzg.W(obj12);
                    Boolean bool = Boolean.TRUE;
                    kfbVar.i = 1;
                    if (addVar.emit(bool, kfbVar) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i23 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof mfb) {
                    mfbVar = (mfb) continuation;
                    int i24 = mfbVar.i;
                    if ((i24 & Level.ALL_INT) != 0) {
                        mfbVar.i = i24 - Level.ALL_INT;
                    } else {
                        mfbVar = new mfb(this, continuation);
                    }
                } else {
                    mfbVar = new mfb(this, continuation);
                }
                Object obj13 = mfbVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i25 = mfbVar.i;
                if (i25 == 0) {
                    hzg.W(obj13);
                    Boolean bool2 = Boolean.FALSE;
                    mfbVar.i = 1;
                    if (addVar.emit(bool2, mfbVar) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i25 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof qfb) {
                    qfbVar = (qfb) continuation;
                    int i26 = qfbVar.i;
                    if ((i26 & Level.ALL_INT) != 0) {
                        qfbVar.i = i26 - Level.ALL_INT;
                    } else {
                        qfbVar = new qfb(this, continuation);
                    }
                } else {
                    qfbVar = new qfb(this, continuation);
                }
                Object obj14 = qfbVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i27 = qfbVar.i;
                if (i27 == 0) {
                    hzg.W(obj14);
                    if (((Boolean) obj).booleanValue()) {
                        qfbVar.i = 1;
                        if (addVar.emit(obj, qfbVar) == vo6Var13) {
                            return vo6Var13;
                        }
                    }
                } else {
                    if (i27 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof sfb) {
                    sfbVar = (sfb) continuation;
                    int i28 = sfbVar.i;
                    if ((i28 & Level.ALL_INT) != 0) {
                        sfbVar.i = i28 - Level.ALL_INT;
                    } else {
                        sfbVar = new sfb(this, continuation);
                    }
                } else {
                    sfbVar = new sfb(this, continuation);
                }
                Object obj15 = sfbVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i29 = sfbVar.i;
                if (i29 == 0) {
                    hzg.W(obj15);
                    Boolean boolValueOf3 = Boolean.valueOf(((gtj) obj).e);
                    sfbVar.i = 1;
                    if (addVar.emit(boolValueOf3, sfbVar) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (i29 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof bmb) {
                    bmbVar = (bmb) continuation;
                    int i30 = bmbVar.i;
                    if ((i30 & Level.ALL_INT) != 0) {
                        bmbVar.i = i30 - Level.ALL_INT;
                    } else {
                        bmbVar = new bmb(this, continuation);
                    }
                } else {
                    bmbVar = new bmb(this, continuation);
                }
                Object obj16 = bmbVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i31 = bmbVar.i;
                if (i31 == 0) {
                    hzg.W(obj16);
                    if (obj instanceof aub) {
                        bmbVar.i = 1;
                        if (addVar.emit(obj, bmbVar) == vo6Var15) {
                            return vo6Var15;
                        }
                    }
                } else {
                    if (i31 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof dmb) {
                    dmbVar = (dmb) continuation;
                    int i32 = dmbVar.i;
                    if ((i32 & Level.ALL_INT) != 0) {
                        dmbVar.i = i32 - Level.ALL_INT;
                    } else {
                        dmbVar = new dmb(this, continuation);
                    }
                } else {
                    dmbVar = new dmb(this, continuation);
                }
                Object obj17 = dmbVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i33 = dmbVar.i;
                if (i33 == 0) {
                    hzg.W(obj17);
                    if (obj instanceof aub) {
                        dmbVar.i = 1;
                        if (addVar.emit(obj, dmbVar) == vo6Var16) {
                            return vo6Var16;
                        }
                    }
                } else {
                    if (i33 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof mtb) {
                    mtbVar = (mtb) continuation;
                    int i34 = mtbVar.i;
                    if ((i34 & Level.ALL_INT) != 0) {
                        mtbVar.i = i34 - Level.ALL_INT;
                    } else {
                        mtbVar = new mtb(this, continuation);
                    }
                } else {
                    mtbVar = new mtb(this, continuation);
                }
                Object obj18 = mtbVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i35 = mtbVar.i;
                if (i35 == 0) {
                    hzg.W(obj18);
                    ftb ftbVar = (ftb) obj;
                    atb atbVar = ftbVar instanceof atb ? (atb) ftbVar : null;
                    vrb vrbVar = atbVar != null ? atbVar.a : null;
                    mtbVar.i = 1;
                    if (addVar.emit(vrbVar, mtbVar) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i35 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof otb) {
                    otbVar = (otb) continuation;
                    int i36 = otbVar.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        otbVar.i = i36 - Level.ALL_INT;
                    } else {
                        otbVar = new otb(this, continuation);
                    }
                } else {
                    otbVar = new otb(this, continuation);
                }
                Object obj19 = otbVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i37 = otbVar.i;
                if (i37 == 0) {
                    hzg.W(obj19);
                    ftb ftbVar2 = (ftb) obj;
                    ctb ctbVar = ftbVar2 instanceof ctb ? (ctb) ftbVar2 : null;
                    wrb wrbVar2 = ctbVar != null ? ctbVar.a : null;
                    otbVar.i = 1;
                    if (addVar.emit(wrbVar2, otbVar) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i37 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof iub) {
                    iubVar = (iub) continuation;
                    int i38 = iubVar.i;
                    if ((i38 & Level.ALL_INT) != 0) {
                        iubVar.i = i38 - Level.ALL_INT;
                    } else {
                        iubVar = new iub(this, continuation);
                    }
                } else {
                    iubVar = new iub(this, continuation);
                }
                Object obj20 = iubVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i39 = iubVar.i;
                if (i39 == 0) {
                    hzg.W(obj20);
                    dub dubVar = new dub((du20) obj);
                    iubVar.i = 1;
                    if (addVar.emit(dubVar, iubVar) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i39 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof kub) {
                    kubVar = (kub) continuation;
                    int i40 = kubVar.i;
                    if ((i40 & Level.ALL_INT) != 0) {
                        kubVar.i = i40 - Level.ALL_INT;
                    } else {
                        kubVar = new kub(this, continuation);
                    }
                } else {
                    kubVar = new kub(this, continuation);
                }
                Object obj21 = kubVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i41 = kubVar.i;
                if (i41 == 0) {
                    hzg.W(obj21);
                    cub cubVar = new cub((wr20) obj);
                    kubVar.i = 1;
                    if (addVar.emit(cubVar, kubVar) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i41 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof mub) {
                    mubVar = (mub) continuation;
                    int i42 = mubVar.i;
                    if ((i42 & Level.ALL_INT) != 0) {
                        mubVar.i = i42 - Level.ALL_INT;
                    } else {
                        mubVar = new mub(this, continuation);
                    }
                } else {
                    mubVar = new mub(this, continuation);
                }
                Object obj22 = mubVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i43 = mubVar.i;
                if (i43 == 0) {
                    hzg.W(obj22);
                    bub bubVar = new bub((pu20) obj);
                    mubVar.i = 1;
                    if (addVar.emit(bubVar, mubVar) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (i43 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof bvb) {
                    bvbVar = (bvb) continuation;
                    int i44 = bvbVar.i;
                    if ((i44 & Level.ALL_INT) != 0) {
                        bvbVar.i = i44 - Level.ALL_INT;
                    } else {
                        bvbVar = new bvb(this, continuation);
                    }
                } else {
                    bvbVar = new bvb(this, continuation);
                }
                Object obj23 = bvbVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i45 = bvbVar.i;
                if (i45 == 0) {
                    hzg.W(obj23);
                    if (((Boolean) obj).booleanValue()) {
                        bvbVar.i = 1;
                        if (addVar.emit(obj, bvbVar) == vo6Var22) {
                            return vo6Var22;
                        }
                    }
                } else {
                    if (i45 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof dvb) {
                    dvbVar = (dvb) continuation;
                    int i46 = dvbVar.i;
                    if ((i46 & Level.ALL_INT) != 0) {
                        dvbVar.i = i46 - Level.ALL_INT;
                    } else {
                        dvbVar = new dvb(this, continuation);
                    }
                } else {
                    dvbVar = new dvb(this, continuation);
                }
                Object obj24 = dvbVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i47 = dvbVar.i;
                if (i47 == 0) {
                    hzg.W(obj24);
                    if (((Boolean) obj).booleanValue()) {
                        dvbVar.i = 1;
                        if (addVar.emit(obj, dvbVar) == vo6Var23) {
                            return vo6Var23;
                        }
                    }
                } else {
                    if (i47 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof fvb) {
                    fvbVar = (fvb) continuation;
                    int i48 = fvbVar.i;
                    if ((i48 & Level.ALL_INT) != 0) {
                        fvbVar.i = i48 - Level.ALL_INT;
                    } else {
                        fvbVar = new fvb(this, continuation);
                    }
                } else {
                    fvbVar = new fvb(this, continuation);
                }
                Object obj25 = fvbVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i49 = fvbVar.i;
                if (i49 == 0) {
                    hzg.W(obj25);
                    Boolean bool3 = (Boolean) obj;
                    bool3.getClass();
                    fvbVar.i = 1;
                    if (addVar.emit(bool3, fvbVar) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i49 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof dzb) {
                    dzbVar = (dzb) continuation;
                    int i50 = dzbVar.i;
                    if ((i50 & Level.ALL_INT) != 0) {
                        dzbVar.i = i50 - Level.ALL_INT;
                    } else {
                        dzbVar = new dzb(this, continuation);
                    }
                } else {
                    dzbVar = new dzb(this, continuation);
                }
                Object obj26 = dzbVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i51 = dzbVar.i;
                if (i51 == 0) {
                    hzg.W(obj26);
                    j3s j3sVar = (j3s) obj;
                    if (j3sVar != null) {
                        g3s g3sVar = j3sVar.a;
                        SimpleDateFormat simpleDateFormat = ezb.d;
                        List listJ = iz4.j(new Pair("AroundPoint", Boolean.valueOf(g3sVar.a)), new Pair("BoundingBox", Boolean.valueOf(g3sVar.b)), new Pair("ExploreLocation", Boolean.valueOf(g3sVar.c)), new Pair("CenterPoint", Boolean.valueOf(g3sVar.d)), new Pair("ExploreBox", Boolean.valueOf(g3sVar.e)));
                        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                        Iterator it = listJ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new jl4((String) ((Pair) it.next()).b, null));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj27 : listJ) {
                            if (((Boolean) ((Pair) obj27).c).booleanValue()) {
                                arrayList2.add(obj27);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add((String) ((Pair) it2.next()).b);
                        }
                        Set setQ0 = CollectionsKt.Q0(arrayList3);
                        tfg tfgVarC0 = isg.c0(arrayList);
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj28 : arrayList) {
                            if (setQ0.contains(((jl4) obj28).a)) {
                                arrayList4.add(obj28);
                            }
                        }
                        bgg bggVarD0 = isg.d0(arrayList4);
                        String str2 = j3sVar.b;
                        Integer num = j3sVar.c;
                        if (num == null || (strValueOf = String.valueOf(num.intValue())) == null) {
                            strValueOf = "None";
                        }
                        String str3 = strValueOf;
                        String strValueOf2 = String.valueOf(j3sVar.d);
                        if (strValueOf2.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String strValueOf3 = String.valueOf(strValueOf2.charAt(0));
                            strValueOf3.getClass();
                            String upperCase = strValueOf3.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            sb.append((Object) upperCase);
                            sb.append(strValueOf2.substring(1));
                            strValueOf2 = sb.toString();
                        }
                        String str4 = strValueOf2;
                        String strValueOf4 = String.valueOf(j3sVar.e);
                        if (strValueOf4.length() > 0) {
                            StringBuilder sb2 = new StringBuilder();
                            String strValueOf5 = String.valueOf(strValueOf4.charAt(0));
                            strValueOf5.getClass();
                            String upperCase2 = strValueOf5.toUpperCase(Locale.ROOT);
                            upperCase2.getClass();
                            sb2.append((Object) upperCase2);
                            sb2.append(strValueOf4.substring(1));
                            strValueOf4 = sb2.toString();
                        }
                        String str5 = strValueOf4;
                        h3s h3sVar = j3sVar.g;
                        fzb fzbVar = h3sVar != null ? new fzb(String.valueOf(h3sVar.a), String.valueOf(h3sVar.b), String.valueOf(h3sVar.c)) : new fzb("—", "—", "—");
                        int i52 = bzb.a[j3sVar.h.ordinal()];
                        if (i52 == 1) {
                            str = "Success";
                        } else if (i52 == 2) {
                            str = "Error";
                        } else {
                            if (i52 != 3) {
                                k530.a();
                                return null;
                            }
                            str = "Offline";
                        }
                        String str6 = str;
                        String str7 = ezb.d.format(new Date(j3sVar.i));
                        str7.getClass();
                        List list = j3sVar.f;
                        ArrayList arrayList5 = new ArrayList(jz4.q(10, list));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList5.add(String.valueOf(((Number) it3.next()).longValue()));
                        }
                        gzbVar = new gzb(tfgVarC0, bggVarD0, str2, str3, str4, str5, fzbVar, str6, str7, arrayList5);
                        i = 1;
                    } else {
                        i = 1;
                        gzbVar = null;
                    }
                    dzbVar.i = i;
                    if (addVar.emit(gzbVar, dzbVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i51 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof p1c) {
                    p1cVar = (p1c) continuation;
                    int i53 = p1cVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        p1cVar.i = i53 - Level.ALL_INT;
                    } else {
                        p1cVar = new p1c(this, continuation);
                    }
                } else {
                    p1cVar = new p1c(this, continuation);
                }
                Object obj29 = p1cVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i54 = p1cVar.i;
                if (i54 == 0) {
                    hzg.W(obj29);
                    if (((Boolean) obj).booleanValue()) {
                        p1cVar.i = 1;
                        if (addVar.emit(obj, p1cVar) == vo6Var26) {
                            return vo6Var26;
                        }
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof r1c) {
                    r1cVar = (r1c) continuation;
                    int i55 = r1cVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        r1cVar.i = i55 - Level.ALL_INT;
                    } else {
                        r1cVar = new r1c(this, continuation);
                    }
                } else {
                    r1cVar = new r1c(this, continuation);
                }
                Object obj30 = r1cVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i56 = r1cVar.i;
                if (i56 == 0) {
                    hzg.W(obj30);
                    Boolean boolValueOf4 = Boolean.valueOf(((Set) obj).contains(qlo.LandBoundariesOverlay));
                    r1cVar.i = 1;
                    if (addVar.emit(boolValueOf4, r1cVar) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof x1c) {
                    x1cVar = (x1c) continuation;
                    int i57 = x1cVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        x1cVar.i = i57 - Level.ALL_INT;
                    } else {
                        x1cVar = new x1c(this, continuation);
                    }
                } else {
                    x1cVar = new x1c(this, continuation);
                }
                Object obj31 = x1cVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i58 = x1cVar.i;
                if (i58 == 0) {
                    hzg.W(obj31);
                    Boolean boolValueOf5 = Boolean.valueOf(((Set) obj).contains(qlo.YourWaypointsOverlay));
                    x1cVar.i = 1;
                    if (addVar.emit(boolValueOf5, x1cVar) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof k2c) {
                    k2cVar = (k2c) continuation;
                    int i59 = k2cVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        k2cVar.i = i59 - Level.ALL_INT;
                    } else {
                        k2cVar = new k2c(this, continuation);
                    }
                } else {
                    k2cVar = new k2c(this, continuation);
                }
                Object obj32 = k2cVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i60 = k2cVar.i;
                if (i60 == 0) {
                    hzg.W(obj32);
                    if (obj instanceof aub) {
                        k2cVar.i = 1;
                        if (addVar.emit(obj, k2cVar) == vo6Var29) {
                            return vo6Var29;
                        }
                    }
                } else {
                    if (i60 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj32);
                }
                return Unit.a;
            default:
                if (continuation instanceof m2c) {
                    m2cVar = (m2c) continuation;
                    int i61 = m2cVar.i;
                    if ((i61 & Level.ALL_INT) != 0) {
                        m2cVar.i = i61 - Level.ALL_INT;
                    } else {
                        m2cVar = new m2c(this, continuation);
                    }
                } else {
                    m2cVar = new m2c(this, continuation);
                }
                Object obj33 = m2cVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i62 = m2cVar.i;
                if (i62 == 0) {
                    hzg.W(obj33);
                    List list2 = ((r3c) obj).c;
                    m2cVar.i = 1;
                    if (addVar.emit(list2, m2cVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i62 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj33);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ ncb(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
