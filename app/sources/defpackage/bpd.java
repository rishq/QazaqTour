package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import com.qazaqtour.model.MapIdentifier;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bpd implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ bpd(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x019c  */
    /* JADX WARN: Code duplicated, block: B:133:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:151:0x022a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0266  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:219:0x0330  */
    /* JADX WARN: Code duplicated, block: B:237:0x0371  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:269:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:285:0x0431  */
    /* JADX WARN: Code duplicated, block: B:303:0x0470  */
    /* JADX WARN: Code duplicated, block: B:323:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:343:0x0514  */
    /* JADX WARN: Code duplicated, block: B:362:0x055a  */
    /* JADX WARN: Code duplicated, block: B:390:0x05af  */
    /* JADX WARN: Code duplicated, block: B:406:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:422:0x0635  */
    /* JADX WARN: Code duplicated, block: B:438:0x0676  */
    /* JADX WARN: Code duplicated, block: B:454:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:470:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:489:0x0733  */
    /* JADX WARN: Code duplicated, block: B:505:0x0772  */
    /* JADX WARN: Code duplicated, block: B:525:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0159  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        apd apdVar;
        String firstName;
        String lastName;
        usd usdVar;
        btd btdVar;
        jtd jtdVar;
        Object l;
        c2e c2eVar;
        e2e e2eVar;
        g2e g2eVar;
        i2e i2eVar;
        k2e k2eVar;
        cbe cbeVar;
        kne kneVar;
        pre preVar;
        ose oseVar;
        dxe dxeVar;
        fxe fxeVar;
        q2f q2fVar;
        v2f v2fVar;
        aff affVar;
        pkf pkfVar;
        nmf nmfVar;
        gof gofVar;
        iof iofVar;
        kof kofVar;
        tof tofVar;
        rqf rqfVar;
        txf txfVar;
        vyf vyfVar;
        xyf xyfVar;
        azf azfVar;
        czf czfVar;
        byte b = this.b;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof apd) {
                    apdVar = (apd) continuation;
                    int i = apdVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        apdVar.i = i - Level.ALL_INT;
                    } else {
                        apdVar = new apd(this, continuation);
                    }
                } else {
                    apdVar = new apd(this, continuation);
                }
                Object obj2 = apdVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = apdVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    rod rodVar = (rod) obj;
                    wq10 wq10Var = rodVar.a;
                    String str = "";
                    if (wq10Var == null || (firstName = wq10Var.getFirstName()) == null) {
                        firstName = "";
                    }
                    wq10 wq10Var2 = rodVar.a;
                    if (wq10Var2 != null && (lastName = wq10Var2.getLastName()) != null) {
                        str = lastName;
                    }
                    String strB = d6e.B(firstName, ServerSentEventKt.SPACE, str);
                    Integer num = rodVar.b;
                    j36 j36Var = rodVar.c;
                    znd zndVar = new znd(num, Integer.valueOf(j36Var.a), Integer.valueOf(j36Var.b), strB);
                    apdVar.i = 1;
                    if (addVar.emit(zndVar, apdVar) == vo6Var) {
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
                if (continuation instanceof usd) {
                    usdVar = (usd) continuation;
                    int i3 = usdVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        usdVar.i = i3 - Level.ALL_INT;
                    } else {
                        usdVar = new usd(this, continuation);
                    }
                } else {
                    usdVar = new usd(this, continuation);
                }
                Object obj3 = usdVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = usdVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    Object obj4 = ((Boolean) obj).booleanValue() ? yvk.INSTANCE : ksd.INSTANCE;
                    usdVar.i = 1;
                    if (addVar.emit(obj4, usdVar) == vo6Var2) {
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
                if (continuation instanceof btd) {
                    btdVar = (btd) continuation;
                    int i5 = btdVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        btdVar.i = i5 - Level.ALL_INT;
                    } else {
                        btdVar = new btd(this, continuation);
                    }
                } else {
                    btdVar = new btd(this, continuation);
                }
                Object obj5 = btdVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = btdVar.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    gct gctVar = new gct((tfg) obj);
                    btdVar.i = 1;
                    if (addVar.emit(gctVar, btdVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof jtd) {
                    jtdVar = (jtd) continuation;
                    int i7 = jtdVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        jtdVar.i = i7 - Level.ALL_INT;
                    } else {
                        jtdVar = new jtd(this, continuation);
                    }
                } else {
                    jtdVar = new jtd(this, continuation);
                }
                Object obj6 = jtdVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = jtdVar.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    sm2 sm2Var = (sm2) obj;
                    l = sm2Var.c ? new Long(sm2Var.a) : null;
                    jtdVar.i = 1;
                    if (addVar.emit(l, jtdVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof c2e) {
                    c2eVar = (c2e) continuation;
                    int i9 = c2eVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        c2eVar.i = i9 - Level.ALL_INT;
                    } else {
                        c2eVar = new c2e(this, continuation);
                    }
                } else {
                    c2eVar = new c2e(this, continuation);
                }
                Object obj7 = c2eVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = c2eVar.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    b6j b6jVar = ((s2e) obj).b;
                    c2eVar.i = 1;
                    if (addVar.emit(b6jVar, c2eVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof e2e) {
                    e2eVar = (e2e) continuation;
                    int i11 = e2eVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        e2eVar.i = i11 - Level.ALL_INT;
                    } else {
                        e2eVar = new e2e(this, continuation);
                    }
                } else {
                    e2eVar = new e2e(this, continuation);
                }
                Object obj8 = e2eVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = e2eVar.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    String str2 = ((s2e) obj).c;
                    e2eVar.i = 1;
                    if (addVar.emit(str2, e2eVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof g2e) {
                    g2eVar = (g2e) continuation;
                    int i13 = g2eVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        g2eVar.i = i13 - Level.ALL_INT;
                    } else {
                        g2eVar = new g2e(this, continuation);
                    }
                } else {
                    g2eVar = new g2e(this, continuation);
                }
                Object obj9 = g2eVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = g2eVar.i;
                if (i14 == 0) {
                    hzg.W(obj9);
                    zqi zqiVar = new zqi(((s2e) obj).d);
                    g2eVar.i = 1;
                    if (addVar.emit(zqiVar, g2eVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof i2e) {
                    i2eVar = (i2e) continuation;
                    int i15 = i2eVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        i2eVar.i = i15 - Level.ALL_INT;
                    } else {
                        i2eVar = new i2e(this, continuation);
                    }
                } else {
                    i2eVar = new i2e(this, continuation);
                }
                Object obj10 = i2eVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = i2eVar.i;
                if (i16 == 0) {
                    hzg.W(obj10);
                    zqi zqiVar2 = new zqi(((s2e) obj).f);
                    i2eVar.i = 1;
                    if (addVar.emit(zqiVar2, i2eVar) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof k2e) {
                    k2eVar = (k2e) continuation;
                    int i17 = k2eVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        k2eVar.i = i17 - Level.ALL_INT;
                    } else {
                        k2eVar = new k2e(this, continuation);
                    }
                } else {
                    k2eVar = new k2e(this, continuation);
                }
                Object obj11 = k2eVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = k2eVar.i;
                if (i18 == 0) {
                    hzg.W(obj11);
                    Integer num2 = new Integer(doy.c(((s2e) obj).e));
                    k2eVar.i = 1;
                    if (addVar.emit(num2, k2eVar) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof cbe) {
                    cbeVar = (cbe) continuation;
                    int i19 = cbeVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        cbeVar.i = i19 - Level.ALL_INT;
                    } else {
                        cbeVar = new cbe(this, continuation);
                    }
                } else {
                    cbeVar = new cbe(this, continuation);
                }
                Object obj12 = cbeVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = cbeVar.i;
                if (i20 == 0) {
                    hzg.W(obj12);
                    y700 y700Var = (y700) obj;
                    w700 w700Var = new w700(y700Var != null ? y700Var.e : false, y700Var != null ? y700Var.b : false, y700Var != null ? y700Var.c : false, y700Var != null ? y700Var.d : false);
                    cbeVar.i = 1;
                    if (addVar.emit(w700Var, cbeVar) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof kne) {
                    kneVar = (kne) continuation;
                    int i21 = kneVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        kneVar.i = i21 - Level.ALL_INT;
                    } else {
                        kneVar = new kne(this, continuation);
                    }
                } else {
                    kneVar = new kne(this, continuation);
                }
                Object obj13 = kneVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = kneVar.i;
                if (i22 == 0) {
                    hzg.W(obj13);
                    onx onxVar = ((sm2) obj).d;
                    l = onxVar instanceof nnx ? chj.Z((nnx) onxVar) : null;
                    kneVar.i = 1;
                    if (addVar.emit(l, kneVar) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof pre) {
                    preVar = (pre) continuation;
                    int i23 = preVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        preVar.i = i23 - Level.ALL_INT;
                    } else {
                        preVar = new pre(this, continuation);
                    }
                } else {
                    preVar = new pre(this, continuation);
                }
                Object obj14 = preVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = preVar.i;
                if (i24 == 0) {
                    hzg.W(obj14);
                    List list = (List) obj;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        phd.g(((b40) it.next()).getOriginalMapId(), arrayList);
                    }
                    preVar.i = 1;
                    if (addVar.emit(arrayList, preVar) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof ose) {
                    oseVar = (ose) continuation;
                    int i25 = oseVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        oseVar.i = i25 - Level.ALL_INT;
                    } else {
                        oseVar = new ose(this, continuation);
                    }
                } else {
                    oseVar = new ose(this, continuation);
                }
                Object obj15 = oseVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = oseVar.i;
                if (i26 == 0) {
                    hzg.W(obj15);
                    Object obj16 = ((Boolean) obj).booleanValue() ? oxp.a : nxp.a;
                    oseVar.i = 1;
                    if (addVar.emit(obj16, oseVar) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (i26 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof dxe) {
                    dxeVar = (dxe) continuation;
                    int i27 = dxeVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        dxeVar.i = i27 - Level.ALL_INT;
                    } else {
                        dxeVar = new dxe(this, continuation);
                    }
                } else {
                    dxeVar = new dxe(this, continuation);
                }
                Object obj17 = dxeVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = dxeVar.i;
                if (i28 == 0) {
                    hzg.W(obj17);
                    if (!((nsy) obj).d) {
                        dxeVar.i = 1;
                        if (addVar.emit(obj, dxeVar) == vo6Var14) {
                            return vo6Var14;
                        }
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof fxe) {
                    fxeVar = (fxe) continuation;
                    int i29 = fxeVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        fxeVar.i = i29 - Level.ALL_INT;
                    } else {
                        fxeVar = new fxe(this, continuation);
                    }
                } else {
                    fxeVar = new fxe(this, continuation);
                }
                Object obj18 = fxeVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = fxeVar.i;
                if (i30 == 0) {
                    hzg.W(obj18);
                    b40 b40Var = (b40) obj;
                    b40Var.getClass();
                    MapIdentifier mapIdentifier = new MapIdentifier(b40Var);
                    fxeVar.i = 1;
                    if (addVar.emit(mapIdentifier, fxeVar) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof q2f) {
                    q2fVar = (q2f) continuation;
                    int i31 = q2fVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        q2fVar.i = i31 - Level.ALL_INT;
                    } else {
                        q2fVar = new q2f(this, continuation);
                    }
                } else {
                    q2fVar = new q2f(this, continuation);
                }
                Object obj19 = q2fVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = q2fVar.i;
                if (i32 == 0) {
                    hzg.W(obj19);
                    Boolean boolValueOf = Boolean.valueOf(((eez) obj).isActivelyRecording());
                    q2fVar.i = 1;
                    if (addVar.emit(boolValueOf, q2fVar) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i32 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof v2f) {
                    v2fVar = (v2f) continuation;
                    int i33 = v2fVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        v2fVar.i = i33 - Level.ALL_INT;
                    } else {
                        v2fVar = new v2f(this, continuation);
                    }
                } else {
                    v2fVar = new v2f(this, continuation);
                }
                Object obj20 = v2fVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = v2fVar.i;
                if (i34 == 0) {
                    hzg.W(obj20);
                    z2f z2fVar = ((l2f) obj).a;
                    v2fVar.i = 1;
                    if (addVar.emit(z2fVar, v2fVar) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i34 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof aff) {
                    affVar = (aff) continuation;
                    int i35 = affVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        affVar.i = i35 - Level.ALL_INT;
                    } else {
                        affVar = new aff(this, continuation);
                    }
                } else {
                    affVar = new aff(this, continuation);
                }
                Object obj21 = affVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = affVar.i;
                if (i36 == 0) {
                    hzg.W(obj21);
                    if (((Boolean) obj).booleanValue()) {
                        affVar.i = 1;
                        if (addVar.emit(obj, affVar) == vo6Var18) {
                            return vo6Var18;
                        }
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof pkf) {
                    pkfVar = (pkf) continuation;
                    int i37 = pkfVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        pkfVar.i = i37 - Level.ALL_INT;
                    } else {
                        pkfVar = new pkf(this, continuation);
                    }
                } else {
                    pkfVar = new pkf(this, continuation);
                }
                Object obj22 = pkfVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = pkfVar.i;
                if (i38 == 0) {
                    hzg.W(obj22);
                    Integer num3 = new Integer(s9j.S((List) obj));
                    pkfVar.i = 1;
                    if (addVar.emit(num3, pkfVar) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof nmf) {
                    nmfVar = (nmf) continuation;
                    int i39 = nmfVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        nmfVar.i = i39 - Level.ALL_INT;
                    } else {
                        nmfVar = new nmf(this, continuation);
                    }
                } else {
                    nmfVar = new nmf(this, continuation);
                }
                Object obj23 = nmfVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = nmfVar.i;
                if (i40 == 0) {
                    hzg.W(obj23);
                    cmf cmfVar = (cmf) obj;
                    cmfVar.getClass();
                    qmf qmfVar = new qmf(cmfVar.a, cmfVar.b);
                    nmfVar.i = 1;
                    if (addVar.emit(qmfVar, nmfVar) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof gof) {
                    gofVar = (gof) continuation;
                    int i41 = gofVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        gofVar.i = i41 - Level.ALL_INT;
                    } else {
                        gofVar = new gof(this, continuation);
                    }
                } else {
                    gofVar = new gof(this, continuation);
                }
                Object obj24 = gofVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = gofVar.i;
                if (i42 == 0) {
                    hzg.W(obj24);
                    if (((Boolean) obj).booleanValue()) {
                        gofVar.i = 1;
                        if (addVar.emit(obj, gofVar) == vo6Var21) {
                            return vo6Var21;
                        }
                    }
                } else {
                    if (i42 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof iof) {
                    iofVar = (iof) continuation;
                    int i43 = iofVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        iofVar.i = i43 - Level.ALL_INT;
                    } else {
                        iofVar = new iof(this, continuation);
                    }
                } else {
                    iofVar = new iof(this, continuation);
                }
                Object obj25 = iofVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = iofVar.i;
                if (i44 == 0) {
                    hzg.W(obj25);
                    if (obj instanceof gpf) {
                        iofVar.i = 1;
                        if (addVar.emit(obj, iofVar) == vo6Var22) {
                            return vo6Var22;
                        }
                    }
                } else {
                    if (i44 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof kof) {
                    kofVar = (kof) continuation;
                    int i45 = kofVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        kofVar.i = i45 - Level.ALL_INT;
                    } else {
                        kofVar = new kof(this, continuation);
                    }
                } else {
                    kofVar = new kof(this, continuation);
                }
                Object obj26 = kofVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = kofVar.i;
                if (i46 == 0) {
                    hzg.W(obj26);
                    if (!(((hpf) obj) instanceof cpf)) {
                        kofVar.i = 1;
                        if (addVar.emit(obj, kofVar) == vo6Var23) {
                            return vo6Var23;
                        }
                    }
                } else {
                    if (i46 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof tof) {
                    tofVar = (tof) continuation;
                    int i47 = tofVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        tofVar.i = i47 - Level.ALL_INT;
                    } else {
                        tofVar = new tof(this, continuation);
                    }
                } else {
                    tofVar = new tof(this, continuation);
                }
                Object obj27 = tofVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = tofVar.i;
                if (i48 == 0) {
                    hzg.W(obj27);
                    w700 w700Var2 = (w700) obj;
                    Boolean boolValueOf2 = Boolean.valueOf(w700Var2.a || w700Var2.b || w700Var2.c || w700Var2.d);
                    tofVar.i = 1;
                    if (addVar.emit(boolValueOf2, tofVar) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof rqf) {
                    rqfVar = (rqf) continuation;
                    int i49 = rqfVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        rqfVar.i = i49 - Level.ALL_INT;
                    } else {
                        rqfVar = new rqf(this, continuation);
                    }
                } else {
                    rqfVar = new rqf(this, continuation);
                }
                Object obj28 = rqfVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = rqfVar.i;
                if (i50 == 0) {
                    hzg.W(obj28);
                    Boolean boolValueOf3 = Boolean.valueOf(((oqf) obj) == oqf.TREATMENT);
                    rqfVar.i = 1;
                    if (addVar.emit(boolValueOf3, rqfVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i50 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof txf) {
                    txfVar = (txf) continuation;
                    int i51 = txfVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        txfVar.i = i51 - Level.ALL_INT;
                    } else {
                        txfVar = new txf(this, continuation);
                    }
                } else {
                    txfVar = new txf(this, continuation);
                }
                Object obj29 = txfVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = txfVar.i;
                if (i52 == 0) {
                    hzg.W(obj29);
                    Boolean boolValueOf4 = Boolean.valueOf(((ExploreHeaderViewState) obj).c);
                    txfVar.i = 1;
                    if (addVar.emit(boolValueOf4, txfVar) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i52 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof vyf) {
                    vyfVar = (vyf) continuation;
                    int i53 = vyfVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        vyfVar.i = i53 - Level.ALL_INT;
                    } else {
                        vyfVar = new vyf(this, continuation);
                    }
                } else {
                    vyfVar = new vyf(this, continuation);
                }
                Object obj30 = vyfVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = vyfVar.i;
                if (i54 == 0) {
                    hzg.W(obj30);
                    ((Boolean) obj).getClass();
                    vyfVar.i = 1;
                    if (addVar.emit(obj, vyfVar) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof xyf) {
                    xyfVar = (xyf) continuation;
                    int i55 = xyfVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        xyfVar.i = i55 - Level.ALL_INT;
                    } else {
                        xyfVar = new xyf(this, continuation);
                    }
                } else {
                    xyfVar = new xyf(this, continuation);
                }
                Object obj31 = xyfVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = xyfVar.i;
                if (i56 == 0) {
                    hzg.W(obj31);
                    String str3 = ((ExploreHeaderViewState) obj).b;
                    xyfVar.i = 1;
                    if (addVar.emit(str3, xyfVar) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof azf) {
                    azfVar = (azf) continuation;
                    int i57 = azfVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        azfVar.i = i57 - Level.ALL_INT;
                    } else {
                        azfVar = new azf(this, continuation);
                    }
                } else {
                    azfVar = new azf(this, continuation);
                }
                Object obj32 = azfVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = azfVar.i;
                if (i58 == 0) {
                    hzg.W(obj32);
                    Boolean boolValueOf5 = Boolean.valueOf(((ExploreHeaderViewState) obj).c);
                    azfVar.i = 1;
                    if (addVar.emit(boolValueOf5, azfVar) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj32);
                }
                return Unit.a;
            default:
                if (continuation instanceof czf) {
                    czfVar = (czf) continuation;
                    int i59 = czfVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        czfVar.i = i59 - Level.ALL_INT;
                    } else {
                        czfVar = new czf(this, continuation);
                    }
                } else {
                    czfVar = new czf(this, continuation);
                }
                Object obj33 = czfVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = czfVar.i;
                if (i60 == 0) {
                    hzg.W(obj33);
                    tfg tfgVarC0 = isg.c0((List) obj);
                    czfVar.i = 1;
                    if (addVar.emit(tfgVarC0, czfVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i60 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj33);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ bpd(add addVar, Object obj, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
