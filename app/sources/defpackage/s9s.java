package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s9s implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ s9s(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x018f  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:144:0x0211  */
    /* JADX WARN: Code duplicated, block: B:160:0x0251  */
    /* JADX WARN: Code duplicated, block: B:176:0x0294  */
    /* JADX WARN: Code duplicated, block: B:202:0x0317  */
    /* JADX WARN: Code duplicated, block: B:224:0x0364  */
    /* JADX WARN: Code duplicated, block: B:240:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:256:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:272:0x042b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:290:0x046e  */
    /* JADX WARN: Code duplicated, block: B:308:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:324:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:340:0x053f  */
    /* JADX WARN: Code duplicated, block: B:356:0x0586  */
    /* JADX WARN: Code duplicated, block: B:372:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:388:0x0607  */
    /* JADX WARN: Code duplicated, block: B:411:0x065d  */
    /* JADX WARN: Code duplicated, block: B:427:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:443:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x009f  */
    /* JADX WARN: Code duplicated, block: B:462:0x072b  */
    /* JADX WARN: Code duplicated, block: B:481:0x0774  */
    /* JADX WARN: Code duplicated, block: B:497:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:513:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00db  */
    /* JADX WARN: Code duplicated, block: B:76:0x0117  */
    /* JADX WARN: Code duplicated, block: B:92:0x0153  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        r9s r9sVar;
        u9s u9sVar;
        eas easVar;
        gas gasVar;
        ias iasVar;
        kas kasVar;
        mas masVar;
        oas oasVar;
        qas qasVar;
        sas sasVar;
        uas uasVar;
        was wasVar;
        yas yasVar;
        tbs tbsVar;
        vbs vbsVar;
        xbs xbsVar;
        zbs zbsVar;
        qds qdsVar;
        tds tdsVar;
        yds ydsVar;
        ees eesVar;
        ges gesVar;
        kes kesVar;
        mes mesVar;
        oes oesVar;
        afs afsVar;
        cfs cfsVar;
        ufs ufsVar;
        wfs wfsVar;
        fgs fgsVar;
        byte b = this.b;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof r9s) {
                    r9sVar = (r9s) continuation;
                    int i = r9sVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        r9sVar.i = i - Level.ALL_INT;
                    } else {
                        r9sVar = new r9s(this, continuation);
                    }
                } else {
                    r9sVar = new r9s(this, continuation);
                }
                Object obj2 = r9sVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = r9sVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    Integer num = new Integer(doy.c(((ecs) obj).l.e));
                    r9sVar.i = 1;
                    if (addVar.emit(num, r9sVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof u9s) {
                    u9sVar = (u9s) continuation;
                    int i3 = u9sVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        u9sVar.i = i3 - Level.ALL_INT;
                    } else {
                        u9sVar = new u9s(this, continuation);
                    }
                } else {
                    u9sVar = new u9s(this, continuation);
                }
                Object obj3 = u9sVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = u9sVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    Boolean boolValueOf = Boolean.valueOf(((ecs) obj).l.h);
                    u9sVar.i = 1;
                    if (addVar.emit(boolValueOf, u9sVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof eas) {
                    easVar = (eas) continuation;
                    int i5 = easVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        easVar.i = i5 - Level.ALL_INT;
                    } else {
                        easVar = new eas(this, continuation);
                    }
                } else {
                    easVar = new eas(this, continuation);
                }
                Object obj4 = easVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = easVar.i;
                if (i6 == 0) {
                    hzg.W(obj4);
                    String str = ((ecs) obj).l.c;
                    easVar.i = 1;
                    if (addVar.emit(str, easVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof gas) {
                    gasVar = (gas) continuation;
                    int i7 = gasVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        gasVar.i = i7 - Level.ALL_INT;
                    } else {
                        gasVar = new gas(this, continuation);
                    }
                } else {
                    gasVar = new gas(this, continuation);
                }
                Object obj5 = gasVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = gasVar.i;
                if (i8 == 0) {
                    hzg.W(obj5);
                    Integer num2 = new Integer(doy.c(((ecs) obj).q > 2));
                    gasVar.i = 1;
                    if (addVar.emit(num2, gasVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof ias) {
                    iasVar = (ias) continuation;
                    int i9 = iasVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        iasVar.i = i9 - Level.ALL_INT;
                    } else {
                        iasVar = new ias(this, continuation);
                    }
                } else {
                    iasVar = new ias(this, continuation);
                }
                Object obj6 = iasVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = iasVar.i;
                if (i10 == 0) {
                    hzg.W(obj6);
                    Integer num3 = new Integer(doy.c(((ecs) obj).q > 0));
                    iasVar.i = 1;
                    if (addVar.emit(num3, iasVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof kas) {
                    kasVar = (kas) continuation;
                    int i11 = kasVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        kasVar.i = i11 - Level.ALL_INT;
                    } else {
                        kasVar = new kas(this, continuation);
                    }
                } else {
                    kasVar = new kas(this, continuation);
                }
                Object obj7 = kasVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = kasVar.i;
                if (i12 == 0) {
                    hzg.W(obj7);
                    String str2 = ((ecs) obj).m;
                    kasVar.i = 1;
                    if (addVar.emit(str2, kasVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof mas) {
                    masVar = (mas) continuation;
                    int i13 = masVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        masVar.i = i13 - Level.ALL_INT;
                    } else {
                        masVar = new mas(this, continuation);
                    }
                } else {
                    masVar = new mas(this, continuation);
                }
                Object obj8 = masVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = masVar.i;
                if (i14 == 0) {
                    hzg.W(obj8);
                    Integer num4 = new Integer(doy.c(!StringsKt.T(((ecs) obj).m)));
                    masVar.i = 1;
                    if (addVar.emit(num4, masVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof oas) {
                    oasVar = (oas) continuation;
                    int i15 = oasVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        oasVar.i = i15 - Level.ALL_INT;
                    } else {
                        oasVar = new oas(this, continuation);
                    }
                } else {
                    oasVar = new oas(this, continuation);
                }
                Object obj9 = oasVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = oasVar.i;
                if (i16 == 0) {
                    hzg.W(obj9);
                    ecs ecsVar = (ecs) obj;
                    String str3 = ecsVar.r;
                    String str4 = ecsVar.s;
                    String strConcat = (str3.length() == 0 || str4.length() == 0) ? str3.concat(str4) : d6e.B(str3, "  ·  ", str4);
                    oasVar.i = 1;
                    if (addVar.emit(strConcat, oasVar) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof qas) {
                    qasVar = (qas) continuation;
                    int i17 = qasVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        qasVar.i = i17 - Level.ALL_INT;
                    } else {
                        qasVar = new qas(this, continuation);
                    }
                } else {
                    qasVar = new qas(this, continuation);
                }
                Object obj10 = qasVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = qasVar.i;
                if (i18 == 0) {
                    hzg.W(obj10);
                    String str5 = ((ecs) obj).j;
                    qasVar.i = 1;
                    if (addVar.emit(str5, qasVar) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof sas) {
                    sasVar = (sas) continuation;
                    int i19 = sasVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        sasVar.i = i19 - Level.ALL_INT;
                    } else {
                        sasVar = new sas(this, continuation);
                    }
                } else {
                    sasVar = new sas(this, continuation);
                }
                Object obj11 = sasVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = sasVar.i;
                if (i20 == 0) {
                    hzg.W(obj11);
                    Integer num5 = new Integer(doy.c(((ecs) obj).n));
                    sasVar.i = 1;
                    if (addVar.emit(num5, sasVar) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof uas) {
                    uasVar = (uas) continuation;
                    int i21 = uasVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        uasVar.i = i21 - Level.ALL_INT;
                    } else {
                        uasVar = new uas(this, continuation);
                    }
                } else {
                    uasVar = new uas(this, continuation);
                }
                Object obj12 = uasVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = uasVar.i;
                if (i22 == 0) {
                    hzg.W(obj12);
                    Integer num6 = new Integer(doy.c(((ecs) obj).l.b));
                    uasVar.i = 1;
                    if (addVar.emit(num6, uasVar) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof was) {
                    wasVar = (was) continuation;
                    int i23 = wasVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        wasVar.i = i23 - Level.ALL_INT;
                    } else {
                        wasVar = new was(this, continuation);
                    }
                } else {
                    wasVar = new was(this, continuation);
                }
                Object obj13 = wasVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = wasVar.i;
                if (i24 == 0) {
                    hzg.W(obj13);
                    Integer num7 = new Integer(doy.c(((ecs) obj).l.f));
                    wasVar.i = 1;
                    if (addVar.emit(num7, wasVar) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof yas) {
                    yasVar = (yas) continuation;
                    int i25 = yasVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        yasVar.i = i25 - Level.ALL_INT;
                    } else {
                        yasVar = new yas(this, continuation);
                    }
                } else {
                    yasVar = new yas(this, continuation);
                }
                Object obj14 = yasVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = yasVar.i;
                if (i26 == 0) {
                    hzg.W(obj14);
                    Integer num8 = new Integer(doy.c(((ecs) obj).l.g));
                    yasVar.i = 1;
                    if (addVar.emit(num8, yasVar) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (i26 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof tbs) {
                    tbsVar = (tbs) continuation;
                    int i27 = tbsVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        tbsVar.i = i27 - Level.ALL_INT;
                    } else {
                        tbsVar = new tbs(this, continuation);
                    }
                } else {
                    tbsVar = new tbs(this, continuation);
                }
                Object obj15 = tbsVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = tbsVar.i;
                if (i28 == 0) {
                    hzg.W(obj15);
                    if (!((List) obj).isEmpty()) {
                        tbsVar.i = 1;
                        if (addVar.emit(obj, tbsVar) == vo6Var14) {
                            return vo6Var14;
                        }
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof vbs) {
                    vbsVar = (vbs) continuation;
                    int i29 = vbsVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        vbsVar.i = i29 - Level.ALL_INT;
                    } else {
                        vbsVar = new vbs(this, continuation);
                    }
                } else {
                    vbsVar = new vbs(this, continuation);
                }
                Object obj16 = vbsVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = vbsVar.i;
                if (i30 == 0) {
                    hzg.W(obj16);
                    if (!((List) obj).isEmpty()) {
                        vbsVar.i = 1;
                        if (addVar.emit(obj, vbsVar) == vo6Var15) {
                            return vo6Var15;
                        }
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof xbs) {
                    xbsVar = (xbs) continuation;
                    int i31 = xbsVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        xbsVar.i = i31 - Level.ALL_INT;
                    } else {
                        xbsVar = new xbs(this, continuation);
                    }
                } else {
                    xbsVar = new xbs(this, continuation);
                }
                Object obj17 = xbsVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = xbsVar.i;
                if (i32 == 0) {
                    hzg.W(obj17);
                    List<zq20> waypoints = ((b40) obj).getWaypoints();
                    xbsVar.i = 1;
                    if (addVar.emit(waypoints, xbsVar) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i32 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof zbs) {
                    zbsVar = (zbs) continuation;
                    int i33 = zbsVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        zbsVar.i = i33 - Level.ALL_INT;
                    } else {
                        zbsVar = new zbs(this, continuation);
                    }
                } else {
                    zbsVar = new zbs(this, continuation);
                }
                Object obj18 = zbsVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = zbsVar.i;
                if (i34 == 0) {
                    hzg.W(obj18);
                    Set setKeySet = ((ht20) obj).b.keySet();
                    setKeySet.getClass();
                    List listM0 = CollectionsKt.M0(setKeySet);
                    zbsVar.i = 1;
                    if (addVar.emit(listM0, zbsVar) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i34 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof qds) {
                    qdsVar = (qds) continuation;
                    int i35 = qdsVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        qdsVar.i = i35 - Level.ALL_INT;
                    } else {
                        qdsVar = new qds(this, continuation);
                    }
                } else {
                    qdsVar = new qds(this, continuation);
                }
                Object obj19 = qdsVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = qdsVar.i;
                if (i36 == 0) {
                    hzg.W(obj19);
                    Boolean boolValueOf2 = Boolean.valueOf(((kds) obj).a);
                    qdsVar.i = 1;
                    if (addVar.emit(boolValueOf2, qdsVar) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof tds) {
                    tdsVar = (tds) continuation;
                    int i37 = tdsVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        tdsVar.i = i37 - Level.ALL_INT;
                    } else {
                        tdsVar = new tds(this, continuation);
                    }
                } else {
                    tdsVar = new tds(this, continuation);
                }
                Object obj20 = tdsVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = tdsVar.i;
                if (i38 == 0) {
                    hzg.W(obj20);
                    kds kdsVar = (kds) obj;
                    if (kdsVar.a && (kdsVar.g || !kdsVar.f.isEmpty())) {
                        tdsVar.i = 1;
                        if (addVar.emit(obj, tdsVar) == vo6Var19) {
                            return vo6Var19;
                        }
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof yds) {
                    ydsVar = (yds) continuation;
                    int i39 = ydsVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        ydsVar.i = i39 - Level.ALL_INT;
                    } else {
                        ydsVar = new yds(this, continuation);
                    }
                } else {
                    ydsVar = new yds(this, continuation);
                }
                Object obj21 = ydsVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = ydsVar.i;
                if (i40 == 0) {
                    hzg.W(obj21);
                    kds kdsVar2 = (kds) obj;
                    Sequence sequence = dek.b;
                    kdsVar2.getClass();
                    List list = kdsVar2.f;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj22 : list) {
                        if (obj22 instanceof on) {
                            arrayList.add(obj22);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((on) it.next()).a);
                    }
                    Set setQ0 = CollectionsKt.Q0(arrayList2);
                    ydsVar.i = 1;
                    if (addVar.emit(setQ0, ydsVar) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof ees) {
                    eesVar = (ees) continuation;
                    int i41 = eesVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        eesVar.i = i41 - Level.ALL_INT;
                    } else {
                        eesVar = new ees(this, continuation);
                    }
                } else {
                    eesVar = new ees(this, continuation);
                }
                Object obj23 = eesVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = eesVar.i;
                if (i42 == 0) {
                    hzg.W(obj23);
                    kds kdsVar3 = (kds) obj;
                    Pair pair = new Pair(kdsVar3.c, kdsVar3.d);
                    eesVar.i = 1;
                    if (addVar.emit(pair, eesVar) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (i42 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof ges) {
                    gesVar = (ges) continuation;
                    int i43 = gesVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        gesVar.i = i43 - Level.ALL_INT;
                    } else {
                        gesVar = new ges(this, continuation);
                    }
                } else {
                    gesVar = new ges(this, continuation);
                }
                Object obj24 = gesVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = gesVar.i;
                if (i44 == 0) {
                    hzg.W(obj24);
                    Boolean boolValueOf3 = Boolean.valueOf(((kds) obj).b);
                    gesVar.i = 1;
                    if (addVar.emit(boolValueOf3, gesVar) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i44 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof kes) {
                    kesVar = (kes) continuation;
                    int i45 = kesVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        kesVar.i = i45 - Level.ALL_INT;
                    } else {
                        kesVar = new kes(this, continuation);
                    }
                } else {
                    kesVar = new kes(this, continuation);
                }
                Object obj25 = kesVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = kesVar.i;
                if (i46 == 0) {
                    hzg.W(obj25);
                    if (((Boolean) obj).booleanValue()) {
                        kesVar.i = 1;
                        if (addVar.emit(obj, kesVar) == vo6Var23) {
                            return vo6Var23;
                        }
                    }
                } else {
                    if (i46 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof mes) {
                    mesVar = (mes) continuation;
                    int i47 = mesVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        mesVar.i = i47 - Level.ALL_INT;
                    } else {
                        mesVar = new mes(this, continuation);
                    }
                } else {
                    mesVar = new mes(this, continuation);
                }
                Object obj26 = mesVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = mesVar.i;
                if (i48 == 0) {
                    hzg.W(obj26);
                    if (((Boolean) obj).booleanValue()) {
                        mesVar.i = 1;
                        if (addVar.emit(obj, mesVar) == vo6Var24) {
                            return vo6Var24;
                        }
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof oes) {
                    oesVar = (oes) continuation;
                    int i49 = oesVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        oesVar.i = i49 - Level.ALL_INT;
                    } else {
                        oesVar = new oes(this, continuation);
                    }
                } else {
                    oesVar = new oes(this, continuation);
                }
                Object obj27 = oesVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = oesVar.i;
                if (i50 == 0) {
                    hzg.W(obj27);
                    b40 b40Var = ((ecs) obj).c;
                    oesVar.i = 1;
                    if (addVar.emit(b40Var, oesVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i50 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof afs) {
                    afsVar = (afs) continuation;
                    int i51 = afsVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        afsVar.i = i51 - Level.ALL_INT;
                    } else {
                        afsVar = new afs(this, continuation);
                    }
                } else {
                    afsVar = new afs(this, continuation);
                }
                Object obj28 = afsVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = afsVar.i;
                if (i52 == 0) {
                    hzg.W(obj28);
                    b40 b40Var2 = ((ecs) obj).c;
                    afsVar.i = 1;
                    if (addVar.emit(b40Var2, afsVar) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i52 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof cfs) {
                    cfsVar = (cfs) continuation;
                    int i53 = cfsVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        cfsVar.i = i53 - Level.ALL_INT;
                    } else {
                        cfsVar = new cfs(this, continuation);
                    }
                } else {
                    cfsVar = new cfs(this, continuation);
                }
                Object obj29 = cfsVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = cfsVar.i;
                if (i54 == 0) {
                    hzg.W(obj29);
                    b40 b40Var3 = ((ecs) obj).c;
                    cfsVar.i = 1;
                    if (addVar.emit(b40Var3, cfsVar) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof ufs) {
                    ufsVar = (ufs) continuation;
                    int i55 = ufsVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        ufsVar.i = i55 - Level.ALL_INT;
                    } else {
                        ufsVar = new ufs(this, continuation);
                    }
                } else {
                    ufsVar = new ufs(this, continuation);
                }
                Object obj30 = ufsVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = ufsVar.i;
                if (i56 == 0) {
                    hzg.W(obj30);
                    List list2 = ((ngs) obj).b;
                    ufsVar.i = 1;
                    if (addVar.emit(list2, ufsVar) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof wfs) {
                    wfsVar = (wfs) continuation;
                    int i57 = wfsVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        wfsVar.i = i57 - Level.ALL_INT;
                    } else {
                        wfsVar = new wfs(this, continuation);
                    }
                } else {
                    wfsVar = new wfs(this, continuation);
                }
                Object obj31 = wfsVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = wfsVar.i;
                if (i58 == 0) {
                    hzg.W(obj31);
                    List list3 = ((ngs) obj).c;
                    wfsVar.i = 1;
                    if (addVar.emit(list3, wfsVar) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            default:
                if (continuation instanceof fgs) {
                    fgsVar = (fgs) continuation;
                    int i59 = fgsVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        fgsVar.i = i59 - Level.ALL_INT;
                    } else {
                        fgsVar = new fgs(this, continuation);
                    }
                } else {
                    fgsVar = new fgs(this, continuation);
                }
                Object obj32 = fgsVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = fgsVar.i;
                if (i60 == 0) {
                    hzg.W(obj32);
                    if (((ggs) obj).a != 0) {
                        fgsVar.i = 1;
                        if (addVar.emit(obj, fgsVar) == vo6Var30) {
                            return vo6Var30;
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
        }
    }
}
