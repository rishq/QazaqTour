package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.areas.AreaTrailListActivity;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a9 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a9(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:137:0x0239  */
    /* JADX WARN: Code duplicated, block: B:153:0x027c  */
    /* JADX WARN: Code duplicated, block: B:169:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:185:0x0302  */
    /* JADX WARN: Code duplicated, block: B:201:0x0343  */
    /* JADX WARN: Code duplicated, block: B:217:0x0384  */
    /* JADX WARN: Code duplicated, block: B:233:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:249:0x040e  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:265:0x044f  */
    /* JADX WARN: Code duplicated, block: B:281:0x0492  */
    /* JADX WARN: Code duplicated, block: B:297:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:313:0x0516  */
    /* JADX WARN: Code duplicated, block: B:329:0x0557  */
    /* JADX WARN: Code duplicated, block: B:345:0x059d  */
    /* JADX WARN: Code duplicated, block: B:361:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:377:0x0623  */
    /* JADX WARN: Code duplicated, block: B:393:0x0664  */
    /* JADX WARN: Code duplicated, block: B:409:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:425:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:441:0x072a  */
    /* JADX WARN: Code duplicated, block: B:457:0x076b  */
    /* JADX WARN: Code duplicated, block: B:473:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x0130  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        x8 x8Var;
        gd gdVar;
        zl zlVar;
        zu zuVar;
        ry ryVar;
        y00 y00Var;
        xd1 xd1Var;
        hs1 hs1Var;
        ox1 ox1Var;
        wx1 wx1Var;
        hy1 hy1Var;
        n22 n22Var;
        sj4 sj4Var;
        n95 n95Var;
        ja5 ja5Var;
        nx5 nx5Var;
        aa6 aa6Var;
        je6 je6Var;
        kt6 kt6Var;
        g27 g27Var;
        b47 b47Var;
        f77 f77Var;
        vg7 vg7Var;
        eo7 eo7Var;
        rp7 rp7Var;
        wp7 wp7Var;
        yp7 yp7Var;
        hf8 hf8Var;
        e2a e2aVar;
        i2a i2aVar;
        byte b = this.b;
        byte b2 = 9;
        byte b3 = 16;
        byte b4 = 18;
        byte b5 = 2;
        byte b6 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Continuation continuation2 = null;
        byte b7 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof x8) {
                    x8Var = (x8) continuation;
                    int i = x8Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        x8Var.i = i - Level.ALL_INT;
                    } else {
                        x8Var = new x8(this, continuation);
                    }
                } else {
                    x8Var = new x8(this, continuation);
                }
                Object obj3 = x8Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = x8Var.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    z8 z8Var = new z8(addVar, (b9) obj, b6);
                    x8Var.i = 1;
                    if (((ycd) obj2).collect(z8Var, x8Var) == vo6Var) {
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
            case 1:
                if (continuation instanceof gd) {
                    gdVar = (gd) continuation;
                    int i3 = gdVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        gdVar.i = i3 - Level.ALL_INT;
                    } else {
                        gdVar = new gd(this, continuation);
                    }
                } else {
                    gdVar = new gd(this, continuation);
                }
                Object obj4 = gdVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = gdVar.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    z8 z8Var2 = new z8(addVar, (dd) obj, b7);
                    gdVar.i = 1;
                    if (((tr) obj2).collect(z8Var2, gdVar) == vo6Var2) {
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
            case 2:
                if (continuation instanceof zl) {
                    zlVar = (zl) continuation;
                    int i5 = zlVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        zlVar.i = i5 - Level.ALL_INT;
                    } else {
                        zlVar = new zl(this, continuation);
                    }
                } else {
                    zlVar = new zl(this, continuation);
                }
                Object obj5 = zlVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = zlVar.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    z8 z8Var3 = new z8(addVar, (d3i) obj, b5);
                    zlVar.i = 1;
                    if (((ycd) obj2).collect(z8Var3, zlVar) == vo6Var3) {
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
                if (continuation instanceof zu) {
                    zuVar = (zu) continuation;
                    int i7 = zuVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        zuVar.i = i7 - Level.ALL_INT;
                    } else {
                        zuVar = new zu(this, continuation);
                    }
                } else {
                    zuVar = new zu(this, continuation);
                }
                Object obj6 = zuVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = zuVar.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    z8 z8Var4 = new z8(addVar, (bv) obj, (byte) 3);
                    zuVar.i = 1;
                    if (((vpn) obj2).collect(z8Var4, zuVar) == vo6Var4) {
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
                if (continuation instanceof ry) {
                    ryVar = (ry) continuation;
                    int i9 = ryVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        ryVar.i = i9 - Level.ALL_INT;
                    } else {
                        ryVar = new ry(this, continuation);
                    }
                } else {
                    ryVar = new ry(this, continuation);
                }
                Object obj7 = ryVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = ryVar.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    z8 z8Var5 = new z8(addVar, (ty) obj, (byte) 4);
                    ryVar.i = 1;
                    if (((ycd) obj2).collect(z8Var5, ryVar) == vo6Var5) {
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
                if (continuation instanceof y00) {
                    y00Var = (y00) continuation;
                    int i11 = y00Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        y00Var.i = i11 - Level.ALL_INT;
                    } else {
                        y00Var = new y00(this, continuation);
                    }
                } else {
                    y00Var = new y00(this, continuation);
                }
                Object obj8 = y00Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = y00Var.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    z8 z8Var6 = new z8(addVar, (QazaqTourSettingsFragment) obj, (byte) 5);
                    y00Var.i = 1;
                    if (((ycd) obj2).collect(z8Var6, y00Var) == vo6Var6) {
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
                if (continuation instanceof xd1) {
                    xd1Var = (xd1) continuation;
                    int i13 = xd1Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        xd1Var.i = i13 - Level.ALL_INT;
                    } else {
                        xd1Var = new xd1(this, continuation);
                    }
                } else {
                    xd1Var = new xd1(this, continuation);
                }
                Object obj9 = xd1Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = xd1Var.i;
                if (i14 == 0) {
                    hzg.W(obj9);
                    z8 z8Var7 = new z8(addVar, (uhl) obj, b2);
                    xd1Var.i = 1;
                    if (((w8b) obj2).collect(z8Var7, xd1Var) == vo6Var7) {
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
                if (continuation instanceof hs1) {
                    hs1Var = (hs1) continuation;
                    int i15 = hs1Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        hs1Var.i = i15 - Level.ALL_INT;
                    } else {
                        hs1Var = new hs1(this, continuation);
                    }
                } else {
                    hs1Var = new hs1(this, continuation);
                }
                Object obj10 = hs1Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = hs1Var.i;
                if (i16 == 0) {
                    hzg.W(obj10);
                    z8 z8Var8 = new z8(addVar, (mq50) obj, (byte) 10);
                    hs1Var.i = 1;
                    if (((ycd) obj2).collect(z8Var8, hs1Var) == vo6Var8) {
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
                if (continuation instanceof ox1) {
                    ox1Var = (ox1) continuation;
                    int i17 = ox1Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        ox1Var.i = i17 - Level.ALL_INT;
                    } else {
                        ox1Var = new ox1(this, continuation);
                    }
                } else {
                    ox1Var = new ox1(this, continuation);
                }
                Object obj11 = ox1Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = ox1Var.i;
                if (i18 == 0) {
                    hzg.W(obj11);
                    z8 z8Var9 = new z8(addVar, (vie) obj, (byte) 11);
                    ox1Var.i = 1;
                    if (((oh4) obj2).collect(z8Var9, ox1Var) == vo6Var9) {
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
                if (continuation instanceof wx1) {
                    wx1Var = (wx1) continuation;
                    int i19 = wx1Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        wx1Var.i = i19 - Level.ALL_INT;
                    } else {
                        wx1Var = new wx1(this, continuation);
                    }
                } else {
                    wx1Var = new wx1(this, continuation);
                }
                Object obj12 = wx1Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = wx1Var.i;
                if (i20 == 0) {
                    hzg.W(obj12);
                    ycd[] ycdVarArr = (ycd[]) obj2;
                    bw2 bw2Var = new bw2(ycdVarArr, b3);
                    v8 v8Var = new v8(continuation2, (ky1) obj, b2);
                    wx1Var.i = 1;
                    if (ln1.H(addVar, v8Var, wx1Var, bw2Var, ycdVarArr) == vo6Var10) {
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
                if (continuation instanceof hy1) {
                    hy1Var = (hy1) continuation;
                    int i21 = hy1Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        hy1Var.i = i21 - Level.ALL_INT;
                    } else {
                        hy1Var = new hy1(this, continuation);
                    }
                } else {
                    hy1Var = new hy1(this, continuation);
                }
                Object obj13 = hy1Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = hy1Var.i;
                if (i22 == 0) {
                    hzg.W(obj13);
                    by1 by1Var = new by1(addVar, (ky1) obj, (byte) 2);
                    hy1Var.i = 1;
                    if (((e6x) obj2).collect(by1Var, hy1Var) == vo6Var11) {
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
                if (continuation instanceof n22) {
                    n22Var = (n22) continuation;
                    int i23 = n22Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        n22Var.i = i23 - Level.ALL_INT;
                    } else {
                        n22Var = new n22(this, continuation);
                    }
                } else {
                    n22Var = new n22(this, continuation);
                }
                Object obj14 = n22Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = n22Var.i;
                if (i24 == 0) {
                    hzg.W(obj14);
                    z8 z8Var10 = new z8(addVar, (AreaTrailListActivity) obj, (byte) 12);
                    n22Var.i = 1;
                    if (((ycd) obj2).collect(z8Var10, n22Var) == vo6Var12) {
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
                if (continuation instanceof sj4) {
                    sj4Var = (sj4) continuation;
                    int i25 = sj4Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        sj4Var.i = i25 - Level.ALL_INT;
                    } else {
                        sj4Var = new sj4(this, continuation);
                    }
                } else {
                    sj4Var = new sj4(this, continuation);
                }
                Object obj15 = sj4Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = sj4Var.i;
                if (i26 == 0) {
                    hzg.W(obj15);
                    z8 z8Var11 = new z8(addVar, (ov9) obj, b3);
                    sj4Var.i = 1;
                    if (((rj4) obj2).collect(z8Var11, sj4Var) == vo6Var13) {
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
                if (continuation instanceof n95) {
                    n95Var = (n95) continuation;
                    int i27 = n95Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        n95Var.i = i27 - Level.ALL_INT;
                    } else {
                        n95Var = new n95(this, continuation);
                    }
                } else {
                    n95Var = new n95(this, continuation);
                }
                Object obj16 = n95Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = n95Var.i;
                if (i28 == 0) {
                    hzg.W(obj16);
                    z8 z8Var12 = new z8(addVar, (ftg) obj, (byte) 17);
                    n95Var.i = 1;
                    if (((ced) obj2).collect(z8Var12, n95Var) == vo6Var14) {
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
            case 14:
                if (continuation instanceof ja5) {
                    ja5Var = (ja5) continuation;
                    int i29 = ja5Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        ja5Var.i = i29 - Level.ALL_INT;
                    } else {
                        ja5Var = new ja5(this, continuation);
                    }
                } else {
                    ja5Var = new ja5(this, continuation);
                }
                Object obj17 = ja5Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = ja5Var.i;
                if (i30 == 0) {
                    hzg.W(obj17);
                    z8 z8Var13 = new z8(addVar, (la5) obj, b4);
                    ja5Var.i = 1;
                    if (((oh4) obj2).collect(z8Var13, ja5Var) == vo6Var15) {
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
            case 15:
                if (continuation instanceof nx5) {
                    nx5Var = (nx5) continuation;
                    int i31 = nx5Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        nx5Var.i = i31 - Level.ALL_INT;
                    } else {
                        nx5Var = new nx5(this, continuation);
                    }
                } else {
                    nx5Var = new nx5(this, continuation);
                }
                Object obj18 = nx5Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = nx5Var.i;
                if (i32 == 0) {
                    hzg.W(obj18);
                    z8 z8Var14 = new z8(addVar, (jg2) obj, (byte) 20);
                    nx5Var.i = 1;
                    if (((g1s) obj2).b.collect(z8Var14, nx5Var) == vo6Var16) {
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
            case 16:
                if (continuation instanceof aa6) {
                    aa6Var = (aa6) continuation;
                    int i33 = aa6Var.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        aa6Var.i = i33 - Level.ALL_INT;
                    } else {
                        aa6Var = new aa6(this, continuation);
                    }
                } else {
                    aa6Var = new aa6(this, continuation);
                }
                Object obj19 = aa6Var.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = aa6Var.i;
                if (i34 == 0) {
                    hzg.W(obj19);
                    z8 z8Var15 = new z8(addVar, (xs4) obj, (byte) 21);
                    aa6Var.i = 1;
                    if (((g1s) obj2).b.collect(z8Var15, aa6Var) == vo6Var17) {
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
            case 17:
                if (continuation instanceof je6) {
                    je6Var = (je6) continuation;
                    int i35 = je6Var.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        je6Var.i = i35 - Level.ALL_INT;
                    } else {
                        je6Var = new je6(this, continuation);
                    }
                } else {
                    je6Var = new je6(this, continuation);
                }
                Object obj20 = je6Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = je6Var.i;
                if (i36 == 0) {
                    hzg.W(obj20);
                    le6 le6Var = new le6(addVar, (ArrayList) obj, (byte) 0);
                    je6Var.i = 1;
                    if (((k0) obj2).collect(le6Var, je6Var) == vo6Var18) {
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
            case 18:
                if (continuation instanceof kt6) {
                    kt6Var = (kt6) continuation;
                    int i37 = kt6Var.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        kt6Var.i = i37 - Level.ALL_INT;
                    } else {
                        kt6Var = new kt6(this, continuation);
                    }
                } else {
                    kt6Var = new kt6(this, continuation);
                }
                Object obj21 = kt6Var.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = kt6Var.i;
                if (i38 == 0) {
                    hzg.W(obj21);
                    mt6 mt6Var = new mt6(addVar, (Function1) obj, (byte) 0);
                    kt6Var.i = 1;
                    if (((ycd) obj2).collect(mt6Var, kt6Var) == vo6Var19) {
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
            case 19:
                if (continuation instanceof g27) {
                    g27Var = (g27) continuation;
                    int i39 = g27Var.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        g27Var.i = i39 - Level.ALL_INT;
                    } else {
                        g27Var = new g27(this, continuation);
                    }
                } else {
                    g27Var = new g27(this, continuation);
                }
                Object obj22 = g27Var.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = g27Var.i;
                if (i40 == 0) {
                    hzg.W(obj22);
                    z8 z8Var16 = new z8(addVar, (Location) obj, (byte) 22);
                    g27Var.i = 1;
                    if (((ycd) obj2).collect(z8Var16, g27Var) == vo6Var20) {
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
            case 20:
                if (continuation instanceof b47) {
                    b47Var = (b47) continuation;
                    int i41 = b47Var.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        b47Var.i = i41 - Level.ALL_INT;
                    } else {
                        b47Var = new b47(this, continuation);
                    }
                } else {
                    b47Var = new b47(this, continuation);
                }
                Object obj23 = b47Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = b47Var.i;
                if (i42 == 0) {
                    hzg.W(obj23);
                    z8 z8Var17 = new z8(addVar, (f47) obj, (byte) 23);
                    b47Var.i = 1;
                    if (((ycd) obj2).collect(z8Var17, b47Var) == vo6Var21) {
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
                if (continuation instanceof f77) {
                    f77Var = (f77) continuation;
                    int i43 = f77Var.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        f77Var.i = i43 - Level.ALL_INT;
                    } else {
                        f77Var = new f77(this, continuation);
                    }
                } else {
                    f77Var = new f77(this, continuation);
                }
                Object obj24 = f77Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = f77Var.i;
                if (i44 == 0) {
                    hzg.W(obj24);
                    z8 z8Var18 = new z8(addVar, (CustomRouteDetailsActivity) obj, (byte) 24);
                    f77Var.i = 1;
                    if (((ycd) obj2).collect(z8Var18, f77Var) == vo6Var22) {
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
                if (continuation instanceof vg7) {
                    vg7Var = (vg7) continuation;
                    int i45 = vg7Var.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        vg7Var.i = i45 - Level.ALL_INT;
                    } else {
                        vg7Var = new vg7(this, continuation);
                    }
                } else {
                    vg7Var = new vg7(this, continuation);
                }
                Object obj25 = vg7Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = vg7Var.i;
                if (i46 == 0) {
                    hzg.W(obj25);
                    xg7 xg7Var = new xg7(addVar, (s6w) obj, (byte) 0);
                    vg7Var.i = 1;
                    if (((cgu) obj2).collect(xg7Var, vg7Var) == vo6Var23) {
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
            case 23:
                if (continuation instanceof eo7) {
                    eo7Var = (eo7) continuation;
                    int i47 = eo7Var.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        eo7Var.i = i47 - Level.ALL_INT;
                    } else {
                        eo7Var = new eo7(this, continuation);
                    }
                } else {
                    eo7Var = new eo7(this, continuation);
                }
                Object obj26 = eo7Var.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = eo7Var.i;
                if (i48 == 0) {
                    hzg.W(obj26);
                    ycd[] ycdVarArr2 = (ycd[]) obj2;
                    bw2 bw2Var2 = new bw2(ycdVarArr2, b4);
                    fo7 fo7Var = new fo7(continuation2, (yq7) obj, b6);
                    eo7Var.i = 1;
                    if (ln1.H(addVar, fo7Var, eo7Var, bw2Var2, ycdVarArr2) == vo6Var24) {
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
            case 24:
                if (continuation instanceof rp7) {
                    rp7Var = (rp7) continuation;
                    int i49 = rp7Var.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        rp7Var.i = i49 - Level.ALL_INT;
                    } else {
                        rp7Var = new rp7(this, continuation);
                    }
                } else {
                    rp7Var = new rp7(this, continuation);
                }
                Object obj27 = rp7Var.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = rp7Var.i;
                if (i50 == 0) {
                    hzg.W(obj27);
                    tp7 tp7Var = new tp7(addVar, (yq7) obj, (byte) 0);
                    rp7Var.i = 1;
                    if (((e6x) obj2).collect(tp7Var, rp7Var) == vo6Var25) {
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
                if (continuation instanceof wp7) {
                    wp7Var = (wp7) continuation;
                    int i51 = wp7Var.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        wp7Var.i = i51 - Level.ALL_INT;
                    } else {
                        wp7Var = new wp7(this, continuation);
                    }
                } else {
                    wp7Var = new wp7(this, continuation);
                }
                Object obj28 = wp7Var.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = wp7Var.i;
                if (i52 == 0) {
                    hzg.W(obj28);
                    tp7 tp7Var2 = new tp7(addVar, (yq7) obj, (byte) 1);
                    wp7Var.i = 1;
                    if (((a9) obj2).collect(tp7Var2, wp7Var) == vo6Var26) {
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
                if (continuation instanceof yp7) {
                    yp7Var = (yp7) continuation;
                    int i53 = yp7Var.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        yp7Var.i = i53 - Level.ALL_INT;
                    } else {
                        yp7Var = new yp7(this, continuation);
                    }
                } else {
                    yp7Var = new yp7(this, continuation);
                }
                Object obj29 = yp7Var.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = yp7Var.i;
                if (i54 == 0) {
                    hzg.W(obj29);
                    tp7 tp7Var3 = new tp7(addVar, (yq7) obj, (byte) 2);
                    yp7Var.i = 1;
                    if (((hh4) obj2).collect(tp7Var3, yp7Var) == vo6Var27) {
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
                if (continuation instanceof hf8) {
                    hf8Var = (hf8) continuation;
                    int i55 = hf8Var.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        hf8Var.i = i55 - Level.ALL_INT;
                    } else {
                        hf8Var = new hf8(this, continuation);
                    }
                } else {
                    hf8Var = new hf8(this, continuation);
                }
                Object obj30 = hf8Var.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = hf8Var.i;
                if (i56 == 0) {
                    hzg.W(obj30);
                    jf8 jf8Var = new jf8(addVar, (String) obj, (byte) 0);
                    hf8Var.i = 1;
                    if (((ycd) obj2).collect(jf8Var, hf8Var) == vo6Var28) {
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
                if (continuation instanceof e2a) {
                    e2aVar = (e2a) continuation;
                    int i57 = e2aVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        e2aVar.i = i57 - Level.ALL_INT;
                    } else {
                        e2aVar = new e2a(this, continuation);
                    }
                } else {
                    e2aVar = new e2a(this, continuation);
                }
                Object obj31 = e2aVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = e2aVar.i;
                if (i58 == 0) {
                    hzg.W(obj31);
                    z8 z8Var19 = new z8(addVar, (quq) obj, (byte) 26);
                    e2aVar.i = 1;
                    if (((w8b) obj2).collect(z8Var19, e2aVar) == vo6Var29) {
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
                if (continuation instanceof i2a) {
                    i2aVar = (i2a) continuation;
                    int i59 = i2aVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        i2aVar.i = i59 - Level.ALL_INT;
                    } else {
                        i2aVar = new i2a(this, continuation);
                    }
                } else {
                    i2aVar = new i2a(this, continuation);
                }
                Object obj32 = i2aVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = i2aVar.i;
                if (i60 == 0) {
                    hzg.W(obj32);
                    cp7 cp7Var = new cp7(addVar, (y89) obj);
                    i2aVar.i = 1;
                    if (((e1s) obj2).b.collect(cp7Var, i2aVar) == vo6Var30) {
                        return vo6Var30;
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
