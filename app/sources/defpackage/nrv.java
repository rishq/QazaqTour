package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nrv implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nrv(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01be  */
    /* JADX WARN: Code duplicated, block: B:121:0x0200  */
    /* JADX WARN: Code duplicated, block: B:137:0x0242  */
    /* JADX WARN: Code duplicated, block: B:153:0x0284  */
    /* JADX WARN: Code duplicated, block: B:169:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:185:0x030c  */
    /* JADX WARN: Code duplicated, block: B:201:0x034f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0391  */
    /* JADX WARN: Code duplicated, block: B:233:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:249:0x0415  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:265:0x0457  */
    /* JADX WARN: Code duplicated, block: B:281:0x0499  */
    /* JADX WARN: Code duplicated, block: B:297:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:313:0x0522  */
    /* JADX WARN: Code duplicated, block: B:329:0x0568  */
    /* JADX WARN: Code duplicated, block: B:345:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:361:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:377:0x0630  */
    /* JADX WARN: Code duplicated, block: B:393:0x0674  */
    /* JADX WARN: Code duplicated, block: B:409:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:425:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:441:0x073e  */
    /* JADX WARN: Code duplicated, block: B:457:0x0780  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0138  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0030  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) throws Throwable {
        r0w r0wVar;
        j1w j1wVar;
        f6w f6wVar;
        pmw pmwVar;
        h3x h3xVar;
        x3x x3xVar;
        xpx xpxVar;
        iqx iqxVar;
        atx atxVar;
        u0y u0yVar;
        q1z q1zVar;
        d9z d9zVar;
        bdz bdzVar;
        cnz cnzVar;
        u200 u200Var;
        u800 u800Var;
        lt00 lt00Var;
        xv00 xv00Var;
        f110 f110Var;
        i810 i810Var;
        m810 m810Var;
        ef10 ef10Var;
        hf10 hf10Var;
        ip10 ip10Var;
        gw10 gw10Var;
        lw10 lw10Var;
        nw10 nw10Var;
        sw10 sw10Var;
        uw10 uw10Var;
        byte b = this.b;
        byte b2 = 23;
        byte b3 = 29;
        byte b4 = 3;
        byte b5 = 5;
        byte b6 = 0;
        byte b7 = 6;
        Object obj = this.d;
        Object obj2 = this.c;
        byte b8 = 1;
        switch (b) {
            case 0:
                Object objCollect = ((xdd) obj2).collect(new inu(addVar, (orv) obj, b7), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 1:
                if (continuation instanceof r0w) {
                    r0wVar = (r0w) continuation;
                    int i = r0wVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        r0wVar.i = i - Level.ALL_INT;
                    } else {
                        r0wVar = new r0w(this, continuation);
                    }
                } else {
                    r0wVar = new r0w(this, continuation);
                }
                Object obj3 = r0wVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = r0wVar.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    t0w t0wVar = new t0w(addVar, (p1w) obj, (byte) 0);
                    r0wVar.i = 1;
                    if (((vpn) obj2).collect(t0wVar, r0wVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof j1w) {
                    j1wVar = (j1w) continuation;
                    int i3 = j1wVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        j1wVar.i = i3 - Level.ALL_INT;
                    } else {
                        j1wVar = new j1w(this, continuation);
                    }
                } else {
                    j1wVar = new j1w(this, continuation);
                }
                Object obj4 = j1wVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = j1wVar.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    t0w t0wVar2 = new t0w(addVar, (p1w) obj, (byte) 1);
                    j1wVar.i = 1;
                    if (((ycd) obj2).collect(t0wVar2, j1wVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof f6w) {
                    f6wVar = (f6w) continuation;
                    int i5 = f6wVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        f6wVar.i = i5 - Level.ALL_INT;
                    } else {
                        f6wVar = new f6w(this, continuation);
                    }
                } else {
                    f6wVar = new f6w(this, continuation);
                }
                Object obj5 = f6wVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = f6wVar.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    xg7 xg7Var = new xg7(addVar, (s6w) obj, (byte) 1);
                    f6wVar.i = 1;
                    if (((tr) obj2).collect(xg7Var, f6wVar) == vo6Var3) {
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
            case 4:
                if (continuation instanceof pmw) {
                    pmwVar = (pmw) continuation;
                    int i7 = pmwVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        pmwVar.i = i7 - Level.ALL_INT;
                    } else {
                        pmwVar = new pmw(this, continuation);
                    }
                } else {
                    pmwVar = new pmw(this, continuation);
                }
                Object obj6 = pmwVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = pmwVar.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    inu inuVar = new inu(addVar, (tmw) obj, (byte) 16);
                    pmwVar.i = 1;
                    if (((oh4) obj2).collect(inuVar, pmwVar) == vo6Var4) {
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
            case 5:
                if (continuation instanceof h3x) {
                    h3xVar = (h3x) continuation;
                    int i9 = h3xVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        h3xVar.i = i9 - Level.ALL_INT;
                    } else {
                        h3xVar = new h3x(this, continuation);
                    }
                } else {
                    h3xVar = new h3x(this, continuation);
                }
                Object obj7 = h3xVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = h3xVar.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    zjp zjpVar = new zjp(addVar, (j3x) obj, (byte) 20);
                    h3xVar.i = 1;
                    if (((ycd) obj2).collect(zjpVar, h3xVar) == vo6Var5) {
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
            case 6:
                if (continuation instanceof x3x) {
                    x3xVar = (x3x) continuation;
                    int i11 = x3xVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        x3xVar.i = i11 - Level.ALL_INT;
                    } else {
                        x3xVar = new x3x(this, continuation);
                    }
                } else {
                    x3xVar = new x3x(this, continuation);
                }
                Object obj8 = x3xVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = x3xVar.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    zjp zjpVar2 = new zjp(addVar, (ogk) obj, (byte) 21);
                    x3xVar.i = 1;
                    if (((ycd) obj2).collect(zjpVar2, x3xVar) == vo6Var6) {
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
            case 7:
                if (continuation instanceof xpx) {
                    xpxVar = (xpx) continuation;
                    int i13 = xpxVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        xpxVar.i = i13 - Level.ALL_INT;
                    } else {
                        xpxVar = new xpx(this, continuation);
                    }
                } else {
                    xpxVar = new xpx(this, continuation);
                }
                Object obj9 = xpxVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = xpxVar.i;
                if (i14 == 0) {
                    hzg.W(obj9);
                    zjp zjpVar3 = new zjp(addVar, (k3l) obj, b2);
                    xpxVar.i = 1;
                    if (((dbe) obj2).collect(zjpVar3, xpxVar) == vo6Var7) {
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
            case 8:
                if (continuation instanceof iqx) {
                    iqxVar = (iqx) continuation;
                    int i15 = iqxVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        iqxVar.i = i15 - Level.ALL_INT;
                    } else {
                        iqxVar = new iqx(this, continuation);
                    }
                } else {
                    iqxVar = new iqx(this, continuation);
                }
                Object obj10 = iqxVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = iqxVar.i;
                if (i16 == 0) {
                    hzg.W(obj10);
                    inu inuVar2 = new inu(addVar, (f2w) obj, b2);
                    iqxVar.i = 1;
                    if (((ycd) obj2).collect(inuVar2, iqxVar) == vo6Var8) {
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
            case 9:
                if (continuation instanceof atx) {
                    atxVar = (atx) continuation;
                    int i17 = atxVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        atxVar.i = i17 - Level.ALL_INT;
                    } else {
                        atxVar = new atx(this, continuation);
                    }
                } else {
                    atxVar = new atx(this, continuation);
                }
                Object obj11 = atxVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = atxVar.i;
                if (i18 == 0) {
                    hzg.W(obj11);
                    zjp zjpVar4 = new zjp(addVar, (EmbeddedUpsell) obj, (byte) 24);
                    atxVar.i = 1;
                    if (((e6x) obj2).collect(zjpVar4, atxVar) == vo6Var9) {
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
            case 10:
                if (continuation instanceof u0y) {
                    u0yVar = (u0y) continuation;
                    int i19 = u0yVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        u0yVar.i = i19 - Level.ALL_INT;
                    } else {
                        u0yVar = new u0y(this, continuation);
                    }
                } else {
                    u0yVar = new u0y(this, continuation);
                }
                Object obj12 = u0yVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = u0yVar.i;
                if (i20 == 0) {
                    hzg.W(obj12);
                    zjp zjpVar5 = new zjp(addVar, (w0y) obj, (byte) 25);
                    u0yVar.i = 1;
                    if (((g1s) obj2).b.collect(zjpVar5, u0yVar) == vo6Var10) {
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
            case 11:
                if (continuation instanceof q1z) {
                    q1zVar = (q1z) continuation;
                    int i21 = q1zVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        q1zVar.i = i21 - Level.ALL_INT;
                    } else {
                        q1zVar = new q1z(this, continuation);
                    }
                } else {
                    q1zVar = new q1z(this, continuation);
                }
                Object obj13 = q1zVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = q1zVar.i;
                if (i22 == 0) {
                    hzg.W(obj13);
                    zjp zjpVar6 = new zjp(addVar, (List) obj, b3);
                    q1zVar.i = 1;
                    if (((ycd) obj2).collect(zjpVar6, q1zVar) == vo6Var11) {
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
            case 12:
                if (continuation instanceof d9z) {
                    d9zVar = (d9z) continuation;
                    int i23 = d9zVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        d9zVar.i = i23 - Level.ALL_INT;
                    } else {
                        d9zVar = new d9z(this, continuation);
                    }
                } else {
                    d9zVar = new d9z(this, continuation);
                }
                Object obj14 = d9zVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = d9zVar.i;
                if (i24 == 0) {
                    hzg.W(obj14);
                    ycd[] ycdVarArr = (ycd[]) obj2;
                    bw2 bw2Var = new bw2(ycdVarArr, b3);
                    e9z e9zVar = new e9z(null, (j9z) obj);
                    d9zVar.i = 1;
                    if (ln1.H(addVar, e9zVar, d9zVar, bw2Var, ycdVarArr) == vo6Var12) {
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
            case 13:
                if (continuation instanceof bdz) {
                    bdzVar = (bdz) continuation;
                    int i25 = bdzVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        bdzVar.i = i25 - Level.ALL_INT;
                    } else {
                        bdzVar = new bdz(this, continuation);
                    }
                } else {
                    bdzVar = new bdz(this, continuation);
                }
                Object obj15 = bdzVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = bdzVar.i;
                if (i26 == 0) {
                    hzg.W(obj15);
                    ddz ddzVar = new ddz(addVar, (odz) obj, b6);
                    bdzVar.i = 1;
                    if (((ycd) obj2).collect(ddzVar, bdzVar) == vo6Var13) {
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
            case 14:
                if (continuation instanceof cnz) {
                    cnzVar = (cnz) continuation;
                    int i27 = cnzVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        cnzVar.i = i27 - Level.ALL_INT;
                    } else {
                        cnzVar = new cnz(this, continuation);
                    }
                } else {
                    cnzVar = new cnz(this, continuation);
                }
                Object obj16 = cnzVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = cnzVar.i;
                if (i28 == 0) {
                    hzg.W(obj16);
                    ddz ddzVar2 = new ddz(addVar, (snz) obj, b8);
                    cnzVar.i = 1;
                    if (((ced) obj2).collect(ddzVar2, cnzVar) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof u200) {
                    u200Var = (u200) continuation;
                    int i29 = u200Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        u200Var.i = i29 - Level.ALL_INT;
                    } else {
                        u200Var = new u200(this, continuation);
                    }
                } else {
                    u200Var = new u200(this, continuation);
                }
                Object obj17 = u200Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = u200Var.i;
                if (i30 == 0) {
                    hzg.W(obj17);
                    ddz ddzVar3 = new ddz(addVar, (w200) obj, b4);
                    u200Var.i = 1;
                    if (((vpn) obj2).collect(ddzVar3, u200Var) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof u800) {
                    u800Var = (u800) continuation;
                    int i31 = u800Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        u800Var.i = i31 - Level.ALL_INT;
                    } else {
                        u800Var = new u800(this, continuation);
                    }
                } else {
                    u800Var = new u800(this, continuation);
                }
                Object obj18 = u800Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = u800Var.i;
                if (i32 == 0) {
                    hzg.W(obj18);
                    ddz ddzVar4 = new ddz(addVar, (ConcurrentHashMap.KeySetView) obj, b5);
                    u800Var.i = 1;
                    if (((vpn) obj2).collect(ddzVar4, u800Var) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i32 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof lt00) {
                    lt00Var = (lt00) continuation;
                    int i33 = lt00Var.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        lt00Var.i = i33 - Level.ALL_INT;
                    } else {
                        lt00Var = new lt00(this, continuation);
                    }
                } else {
                    lt00Var = new lt00(this, continuation);
                }
                Object obj19 = lt00Var.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = lt00Var.i;
                if (i34 == 0) {
                    hzg.W(obj19);
                    ddz ddzVar5 = new ddz(addVar, (x46) obj, b7);
                    lt00Var.i = 1;
                    if (((x220) obj2).collect(ddzVar5, lt00Var) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i34 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof xv00) {
                    xv00Var = (xv00) continuation;
                    int i35 = xv00Var.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        xv00Var.i = i35 - Level.ALL_INT;
                    } else {
                        xv00Var = new xv00(this, continuation);
                    }
                } else {
                    xv00Var = new xv00(this, continuation);
                }
                Object obj20 = xv00Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = xv00Var.i;
                if (i36 == 0) {
                    hzg.W(obj20);
                    ddz ddzVar6 = new ddz((Object) addVar, obj, (byte) 7);
                    xv00Var.i = 1;
                    if (((x220) obj2).collect(ddzVar6, xv00Var) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof f110) {
                    f110Var = (f110) continuation;
                    int i37 = f110Var.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        f110Var.i = i37 - Level.ALL_INT;
                    } else {
                        f110Var = new f110(this, continuation);
                    }
                } else {
                    f110Var = new f110(this, continuation);
                }
                Object obj21 = f110Var.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = f110Var.i;
                if (i38 == 0) {
                    hzg.W(obj21);
                    g2p g2pVar = new g2p(addVar, (els) obj, (byte) 2);
                    f110Var.i = 1;
                    if (((e1s) obj2).b.collect(g2pVar, f110Var) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof i810) {
                    i810Var = (i810) continuation;
                    int i39 = i810Var.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        i810Var.i = i39 - Level.ALL_INT;
                    } else {
                        i810Var = new i810(this, continuation);
                    }
                } else {
                    i810Var = new i810(this, continuation);
                }
                Object obj22 = i810Var.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = i810Var.i;
                if (i40 == 0) {
                    hzg.W(obj22);
                    ddz ddzVar7 = new ddz((Object) addVar, obj, (byte) 9);
                    i810Var.i = 1;
                    if (((olm) obj2).collect(ddzVar7, i810Var) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof m810) {
                    m810Var = (m810) continuation;
                    int i41 = m810Var.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        m810Var.i = i41 - Level.ALL_INT;
                    } else {
                        m810Var = new m810(this, continuation);
                    }
                } else {
                    m810Var = new m810(this, continuation);
                }
                Object obj23 = m810Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = m810Var.i;
                if (i42 == 0) {
                    hzg.W(obj23);
                    mt6 mt6Var = new mt6(addVar, (Function1) obj, (byte) 1);
                    m810Var.i = 1;
                    if (((olm) obj2).collect(mt6Var, m810Var) == vo6Var21) {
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
            case 22:
                if (continuation instanceof ef10) {
                    ef10Var = (ef10) continuation;
                    int i43 = ef10Var.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        ef10Var.i = i43 - Level.ALL_INT;
                    } else {
                        ef10Var = new ef10(this, continuation);
                    }
                } else {
                    ef10Var = new ef10(this, continuation);
                }
                Object obj24 = ef10Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = ef10Var.i;
                if (i44 == 0) {
                    hzg.W(obj24);
                    gf10 gf10Var = new gf10(addVar, (kf10) obj, (byte) 0);
                    ef10Var.i = 1;
                    if (((ycd) obj2).collect(gf10Var, ef10Var) == vo6Var22) {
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
            case 23:
                if (continuation instanceof hf10) {
                    hf10Var = (hf10) continuation;
                    int i45 = hf10Var.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        hf10Var.i = i45 - Level.ALL_INT;
                    } else {
                        hf10Var = new hf10(this, continuation);
                    }
                } else {
                    hf10Var = new hf10(this, continuation);
                }
                Object obj25 = hf10Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = hf10Var.i;
                if (i46 == 0) {
                    hzg.W(obj25);
                    gf10 gf10Var2 = new gf10(addVar, (kf10) obj, (byte) 1);
                    hf10Var.i = 1;
                    if (((nrv) obj2).collect(gf10Var2, hf10Var) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i46 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof ip10) {
                    ip10Var = (ip10) continuation;
                    int i47 = ip10Var.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        ip10Var.i = i47 - Level.ALL_INT;
                    } else {
                        ip10Var = new ip10(this, continuation);
                    }
                } else {
                    ip10Var = new ip10(this, continuation);
                }
                Object obj26 = ip10Var.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = ip10Var.i;
                if (i48 == 0) {
                    hzg.W(obj26);
                    ddz ddzVar8 = new ddz((Object) addVar, obj, (byte) 12);
                    ip10Var.i = 1;
                    if (((ycd) obj2).collect(ddzVar8, ip10Var) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof gw10) {
                    gw10Var = (gw10) continuation;
                    int i49 = gw10Var.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        gw10Var.i = i49 - Level.ALL_INT;
                    } else {
                        gw10Var = new gw10(this, continuation);
                    }
                } else {
                    gw10Var = new gw10(this, continuation);
                }
                Object obj27 = gw10Var.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = gw10Var.i;
                if (i50 == 0) {
                    hzg.W(obj27);
                    ew10 ew10Var = new ew10(addVar, (jx10) obj, (byte) 1);
                    gw10Var.i = 1;
                    if (((fw10) obj2).collect(ew10Var, gw10Var) == vo6Var25) {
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
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof lw10) {
                    lw10Var = (lw10) continuation;
                    int i51 = lw10Var.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        lw10Var.i = i51 - Level.ALL_INT;
                    } else {
                        lw10Var = new lw10(this, continuation);
                    }
                } else {
                    lw10Var = new lw10(this, continuation);
                }
                Object obj28 = lw10Var.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = lw10Var.i;
                if (i52 == 0) {
                    hzg.W(obj28);
                    ew10 ew10Var2 = new ew10(addVar, (jx10) obj, (byte) 2);
                    lw10Var.i = 1;
                    if (((ced) obj2).collect(ew10Var2, lw10Var) == vo6Var26) {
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
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof nw10) {
                    nw10Var = (nw10) continuation;
                    int i53 = nw10Var.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        nw10Var.i = i53 - Level.ALL_INT;
                    } else {
                        nw10Var = new nw10(this, continuation);
                    }
                } else {
                    nw10Var = new nw10(this, continuation);
                }
                Object obj29 = nw10Var.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = nw10Var.i;
                if (i54 == 0) {
                    hzg.W(obj29);
                    ew10 ew10Var3 = new ew10(addVar, (jx10) obj, (byte) 3);
                    nw10Var.i = 1;
                    if (((ced) obj2).collect(ew10Var3, nw10Var) == vo6Var27) {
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
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof sw10) {
                    sw10Var = (sw10) continuation;
                    int i55 = sw10Var.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        sw10Var.i = i55 - Level.ALL_INT;
                    } else {
                        sw10Var = new sw10(this, continuation);
                    }
                } else {
                    sw10Var = new sw10(this, continuation);
                }
                Object obj30 = sw10Var.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = sw10Var.i;
                if (i56 == 0) {
                    hzg.W(obj30);
                    ew10 ew10Var4 = new ew10(addVar, (jx10) obj, (byte) 5);
                    sw10Var.i = 1;
                    if (((fw10) obj2).collect(ew10Var4, sw10Var) == vo6Var28) {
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
            default:
                if (continuation instanceof uw10) {
                    uw10Var = (uw10) continuation;
                    int i57 = uw10Var.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        uw10Var.i = i57 - Level.ALL_INT;
                    } else {
                        uw10Var = new uw10(this, continuation);
                    }
                } else {
                    uw10Var = new uw10(this, continuation);
                }
                Object obj31 = uw10Var.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = uw10Var.i;
                if (i58 == 0) {
                    hzg.W(obj31);
                    ew10 ew10Var5 = new ew10(addVar, (jx10) obj, (byte) 6);
                    uw10Var.i = 1;
                    if (((nrv) obj2).collect(ew10Var5, uw10Var) == vo6Var29) {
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
        }
    }
}
