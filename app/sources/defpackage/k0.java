package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;

    public /* synthetic */ k0(ycd ycdVar, byte b) {
        this.b = b;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x019d  */
    /* JADX WARN: Code duplicated, block: B:121:0x01db  */
    /* JADX WARN: Code duplicated, block: B:137:0x0219  */
    /* JADX WARN: Code duplicated, block: B:153:0x0256  */
    /* JADX WARN: Code duplicated, block: B:169:0x0295  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:201:0x0311  */
    /* JADX WARN: Code duplicated, block: B:217:0x034e  */
    /* JADX WARN: Code duplicated, block: B:233:0x038b  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:265:0x0409  */
    /* JADX WARN: Code duplicated, block: B:281:0x0446  */
    /* JADX WARN: Code duplicated, block: B:297:0x0485  */
    /* JADX WARN: Code duplicated, block: B:313:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:329:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:345:0x053e  */
    /* JADX WARN: Code duplicated, block: B:366:0x0590  */
    /* JADX WARN: Code duplicated, block: B:382:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:398:0x060e  */
    /* JADX WARN: Code duplicated, block: B:414:0x064b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:430:0x0688  */
    /* JADX WARN: Code duplicated, block: B:446:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:462:0x0705  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:73:0x0121  */
    /* JADX WARN: Code duplicated, block: B:89:0x015f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        h0 h0Var;
        wi wiVar;
        iw1 iw1Var;
        rw1 rw1Var;
        dx1 dx1Var;
        mx1 mx1Var;
        rx1 rx1Var;
        tk2 tk2Var;
        bz2 bz2Var;
        o53 o53Var;
        o93 o93Var;
        g75 g75Var;
        l95 l95Var;
        jv5 jv5Var;
        lv5 lv5Var;
        by5 by5Var;
        vd6 vd6Var;
        zd6 zd6Var;
        he6 he6Var;
        at6 at6Var;
        ht6 ht6Var;
        x07 x07Var;
        c27 c27Var;
        d47 d47Var;
        pd7 pd7Var;
        bh7 bh7Var;
        cn7 cn7Var;
        en7 en7Var;
        qn7 qn7Var;
        byte b = this.b;
        byte b2 = 16;
        byte b3 = 24;
        byte b4 = 25;
        byte b5 = 0;
        byte b6 = 15;
        ycd ycdVar = this.c;
        byte b7 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof h0) {
                    h0Var = (h0) continuation;
                    int i = h0Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        h0Var.i = i - Level.ALL_INT;
                    } else {
                        h0Var = new h0(this, continuation);
                    }
                } else {
                    h0Var = new h0(this, continuation);
                }
                Object obj = h0Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = h0Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    j0 j0Var = new j0(addVar, b5);
                    h0Var.i = 1;
                    if (ycdVar.collect(j0Var, h0Var) == vo6Var) {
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
                if (continuation instanceof wi) {
                    wiVar = (wi) continuation;
                    int i3 = wiVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        wiVar.i = i3 - Level.ALL_INT;
                    } else {
                        wiVar = new wi(this, continuation);
                    }
                } else {
                    wiVar = new wi(this, continuation);
                }
                Object obj2 = wiVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = wiVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    j0 j0Var2 = new j0(addVar, (byte) 3);
                    wiVar.i = 1;
                    if (ycdVar.collect(j0Var2, wiVar) == vo6Var2) {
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
                if (continuation instanceof iw1) {
                    iw1Var = (iw1) continuation;
                    int i5 = iw1Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        iw1Var.i = i5 - Level.ALL_INT;
                    } else {
                        iw1Var = new iw1(this, continuation);
                    }
                } else {
                    iw1Var = new iw1(this, continuation);
                }
                Object obj3 = iw1Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = iw1Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    j0 j0Var3 = new j0(addVar, (byte) 14);
                    iw1Var.i = 1;
                    if (ycdVar.collect(j0Var3, iw1Var) == vo6Var3) {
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
                if (continuation instanceof rw1) {
                    rw1Var = (rw1) continuation;
                    int i7 = rw1Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        rw1Var.i = i7 - Level.ALL_INT;
                    } else {
                        rw1Var = new rw1(this, continuation);
                    }
                } else {
                    rw1Var = new rw1(this, continuation);
                }
                Object obj4 = rw1Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = rw1Var.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    j0 j0Var4 = new j0(addVar, b6);
                    rw1Var.i = 1;
                    if (ycdVar.collect(j0Var4, rw1Var) == vo6Var4) {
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
                if (continuation instanceof dx1) {
                    dx1Var = (dx1) continuation;
                    int i9 = dx1Var.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        dx1Var.i = i9 - Level.ALL_INT;
                    } else {
                        dx1Var = new dx1(this, continuation);
                    }
                } else {
                    dx1Var = new dx1(this, continuation);
                }
                Object obj5 = dx1Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = dx1Var.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    j0 j0Var5 = new j0(addVar, b2);
                    dx1Var.i = 1;
                    if (ycdVar.collect(j0Var5, dx1Var) == vo6Var5) {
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
                if (continuation instanceof mx1) {
                    mx1Var = (mx1) continuation;
                    int i11 = mx1Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        mx1Var.i = i11 - Level.ALL_INT;
                    } else {
                        mx1Var = new mx1(this, continuation);
                    }
                } else {
                    mx1Var = new mx1(this, continuation);
                }
                Object obj6 = mx1Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = mx1Var.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    j0 j0Var6 = new j0(addVar, (byte) 17);
                    mx1Var.i = 1;
                    if (ycdVar.collect(j0Var6, mx1Var) == vo6Var6) {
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
                if (continuation instanceof rx1) {
                    rx1Var = (rx1) continuation;
                    int i13 = rx1Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        rx1Var.i = i13 - Level.ALL_INT;
                    } else {
                        rx1Var = new rx1(this, continuation);
                    }
                } else {
                    rx1Var = new rx1(this, continuation);
                }
                Object obj7 = rx1Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = rx1Var.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    j0 j0Var7 = new j0(addVar, (byte) 18);
                    rx1Var.i = 1;
                    if (ycdVar.collect(j0Var7, rx1Var) == vo6Var7) {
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
                Object objCollect = ycdVar.collect(new j0(addVar, (byte) 21), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 8:
                if (continuation instanceof tk2) {
                    tk2Var = (tk2) continuation;
                    int i15 = tk2Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        tk2Var.i = i15 - Level.ALL_INT;
                    } else {
                        tk2Var = new tk2(this, continuation);
                    }
                } else {
                    tk2Var = new tk2(this, continuation);
                }
                Object obj8 = tk2Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = tk2Var.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    j0 j0Var8 = new j0(addVar, (byte) 22);
                    tk2Var.i = 1;
                    if (ycdVar.collect(j0Var8, tk2Var) == vo6Var8) {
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
                if (continuation instanceof bz2) {
                    bz2Var = (bz2) continuation;
                    int i17 = bz2Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        bz2Var.i = i17 - Level.ALL_INT;
                    } else {
                        bz2Var = new bz2(this, continuation);
                    }
                } else {
                    bz2Var = new bz2(this, continuation);
                }
                Object obj9 = bz2Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = bz2Var.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    j0 j0Var9 = new j0(addVar, (byte) 23);
                    bz2Var.i = 1;
                    if (ycdVar.collect(j0Var9, bz2Var) == vo6Var9) {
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
                if (continuation instanceof o53) {
                    o53Var = (o53) continuation;
                    int i19 = o53Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        o53Var.i = i19 - Level.ALL_INT;
                    } else {
                        o53Var = new o53(this, continuation);
                    }
                } else {
                    o53Var = new o53(this, continuation);
                }
                Object obj10 = o53Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = o53Var.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    j0 j0Var10 = new j0(addVar, b3);
                    o53Var.i = 1;
                    if (ycdVar.collect(j0Var10, o53Var) == vo6Var10) {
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
                if (continuation instanceof o93) {
                    o93Var = (o93) continuation;
                    int i21 = o93Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        o93Var.i = i21 - Level.ALL_INT;
                    } else {
                        o93Var = new o93(this, continuation);
                    }
                } else {
                    o93Var = new o93(this, continuation);
                }
                Object obj11 = o93Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = o93Var.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    j0 j0Var11 = new j0(addVar, b4);
                    o93Var.i = 1;
                    if (ycdVar.collect(j0Var11, o93Var) == vo6Var11) {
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
                if (continuation instanceof g75) {
                    g75Var = (g75) continuation;
                    int i23 = g75Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        g75Var.i = i23 - Level.ALL_INT;
                    } else {
                        g75Var = new g75(this, continuation);
                    }
                } else {
                    g75Var = new g75(this, continuation);
                }
                Object obj12 = g75Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = g75Var.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    j0 j0Var12 = new j0(addVar, (byte) 28);
                    g75Var.i = 1;
                    if (ycdVar.collect(j0Var12, g75Var) == vo6Var12) {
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
                if (continuation instanceof l95) {
                    l95Var = (l95) continuation;
                    int i25 = l95Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        l95Var.i = i25 - Level.ALL_INT;
                    } else {
                        l95Var = new l95(this, continuation);
                    }
                } else {
                    l95Var = new l95(this, continuation);
                }
                Object obj13 = l95Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = l95Var.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    j85 j85Var = new j85(addVar, b7);
                    l95Var.i = 1;
                    if (ycdVar.collect(j85Var, l95Var) == vo6Var13) {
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
                if (continuation instanceof jv5) {
                    jv5Var = (jv5) continuation;
                    int i27 = jv5Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        jv5Var.i = i27 - Level.ALL_INT;
                    } else {
                        jv5Var = new jv5(this, continuation);
                    }
                } else {
                    jv5Var = new jv5(this, continuation);
                }
                Object obj14 = jv5Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = jv5Var.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    j85 j85Var2 = new j85(addVar, (byte) 9);
                    jv5Var.i = 1;
                    if (ycdVar.collect(j85Var2, jv5Var) == vo6Var14) {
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
            case 15:
                if (continuation instanceof lv5) {
                    lv5Var = (lv5) continuation;
                    int i29 = lv5Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        lv5Var.i = i29 - Level.ALL_INT;
                    } else {
                        lv5Var = new lv5(this, continuation);
                    }
                } else {
                    lv5Var = new lv5(this, continuation);
                }
                Object obj15 = lv5Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = lv5Var.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    j85 j85Var3 = new j85(addVar, (byte) 10);
                    lv5Var.i = 1;
                    if (ycdVar.collect(j85Var3, lv5Var) == vo6Var15) {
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
            case 16:
                if (continuation instanceof by5) {
                    by5Var = (by5) continuation;
                    int i31 = by5Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        by5Var.i = i31 - Level.ALL_INT;
                    } else {
                        by5Var = new by5(this, continuation);
                    }
                } else {
                    by5Var = new by5(this, continuation);
                }
                Object obj16 = by5Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = by5Var.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    j85 j85Var4 = new j85(addVar, b2);
                    by5Var.i = 1;
                    if (ycdVar.collect(j85Var4, by5Var) == vo6Var16) {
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
            case 17:
                if (continuation instanceof vd6) {
                    vd6Var = (vd6) continuation;
                    int i33 = vd6Var.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        vd6Var.i = i33 - Level.ALL_INT;
                    } else {
                        vd6Var = new vd6(this, continuation);
                    }
                } else {
                    vd6Var = new vd6(this, continuation);
                }
                Object obj17 = vd6Var.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = vd6Var.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    j85 j85Var5 = new j85(addVar, b3);
                    vd6Var.i = 1;
                    if (ycdVar.collect(j85Var5, vd6Var) == vo6Var17) {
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
            case 18:
                if (continuation instanceof zd6) {
                    zd6Var = (zd6) continuation;
                    int i35 = zd6Var.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        zd6Var.i = i35 - Level.ALL_INT;
                    } else {
                        zd6Var = new zd6(this, continuation);
                    }
                } else {
                    zd6Var = new zd6(this, continuation);
                }
                Object obj18 = zd6Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = zd6Var.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    j85 j85Var6 = new j85(addVar, b4);
                    zd6Var.i = 1;
                    if (ycdVar.collect(j85Var6, zd6Var) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof he6) {
                    he6Var = (he6) continuation;
                    int i37 = he6Var.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        he6Var.i = i37 - Level.ALL_INT;
                    } else {
                        he6Var = new he6(this, continuation);
                    }
                } else {
                    he6Var = new he6(this, continuation);
                }
                Object obj19 = he6Var.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = he6Var.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    j85 j85Var7 = new j85(addVar, (byte) 26);
                    he6Var.i = 1;
                    if (ycdVar.collect(j85Var7, he6Var) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof at6) {
                    at6Var = (at6) continuation;
                    int i39 = at6Var.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        at6Var.i = i39 - Level.ALL_INT;
                    } else {
                        at6Var = new at6(this, continuation);
                    }
                } else {
                    at6Var = new at6(this, continuation);
                }
                Object obj20 = at6Var.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = at6Var.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    j85 j85Var8 = new j85(addVar, (byte) 27);
                    at6Var.i = 1;
                    if (ycdVar.collect(j85Var8, at6Var) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof ht6) {
                    ht6Var = (ht6) continuation;
                    int i41 = ht6Var.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        ht6Var.i = i41 - Level.ALL_INT;
                    } else {
                        ht6Var = new ht6(this, continuation);
                    }
                } else {
                    ht6Var = new ht6(this, continuation);
                }
                Object obj21 = ht6Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = ht6Var.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    jt6 jt6Var = new jt6(addVar, b5);
                    ht6Var.i = 1;
                    if (ycdVar.collect(jt6Var, ht6Var) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (i42 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof x07) {
                    x07Var = (x07) continuation;
                    int i43 = x07Var.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        x07Var.i = i43 - Level.ALL_INT;
                    } else {
                        x07Var = new x07(this, continuation);
                    }
                } else {
                    x07Var = new x07(this, continuation);
                }
                Object obj22 = x07Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = x07Var.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    jt6 jt6Var2 = new jt6(addVar, (byte) 2);
                    x07Var.i = 1;
                    if (ycdVar.collect(jt6Var2, x07Var) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i44 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof c27) {
                    c27Var = (c27) continuation;
                    int i45 = c27Var.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        c27Var.i = i45 - Level.ALL_INT;
                    } else {
                        c27Var = new c27(this, continuation);
                    }
                } else {
                    c27Var = new c27(this, continuation);
                }
                Object obj23 = c27Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = c27Var.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    jt6 jt6Var3 = new jt6(addVar, (byte) 4);
                    c27Var.i = 1;
                    if (ycdVar.collect(jt6Var3, c27Var) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i46 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof d47) {
                    d47Var = (d47) continuation;
                    int i47 = d47Var.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        d47Var.i = i47 - Level.ALL_INT;
                    } else {
                        d47Var = new d47(this, continuation);
                    }
                } else {
                    d47Var = new d47(this, continuation);
                }
                Object obj24 = d47Var.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = d47Var.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    jt6 jt6Var4 = new jt6(addVar, (byte) 5);
                    d47Var.i = 1;
                    if (ycdVar.collect(jt6Var4, d47Var) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof pd7) {
                    pd7Var = (pd7) continuation;
                    int i49 = pd7Var.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        pd7Var.i = i49 - Level.ALL_INT;
                    } else {
                        pd7Var = new pd7(this, continuation);
                    }
                } else {
                    pd7Var = new pd7(this, continuation);
                }
                Object obj25 = pd7Var.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = pd7Var.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    jt6 jt6Var5 = new jt6(addVar, (byte) 6);
                    pd7Var.i = 1;
                    if (ycdVar.collect(jt6Var5, pd7Var) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i50 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof bh7) {
                    bh7Var = (bh7) continuation;
                    int i51 = bh7Var.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        bh7Var.i = i51 - Level.ALL_INT;
                    } else {
                        bh7Var = new bh7(this, continuation);
                    }
                } else {
                    bh7Var = new bh7(this, continuation);
                }
                Object obj26 = bh7Var.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = bh7Var.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    jt6 jt6Var6 = new jt6(addVar, (byte) 11);
                    bh7Var.i = 1;
                    if (ycdVar.collect(jt6Var6, bh7Var) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i52 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof cn7) {
                    cn7Var = (cn7) continuation;
                    int i53 = cn7Var.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        cn7Var.i = i53 - Level.ALL_INT;
                    } else {
                        cn7Var = new cn7(this, continuation);
                    }
                } else {
                    cn7Var = new cn7(this, continuation);
                }
                Object obj27 = cn7Var.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = cn7Var.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    jt6 jt6Var7 = new jt6(addVar, (byte) 12);
                    cn7Var.i = 1;
                    if (ycdVar.collect(jt6Var7, cn7Var) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof en7) {
                    en7Var = (en7) continuation;
                    int i55 = en7Var.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        en7Var.i = i55 - Level.ALL_INT;
                    } else {
                        en7Var = new en7(this, continuation);
                    }
                } else {
                    en7Var = new en7(this, continuation);
                }
                Object obj28 = en7Var.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = en7Var.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    jt6 jt6Var8 = new jt6(addVar, HttpConstants.CR);
                    en7Var.i = 1;
                    if (ycdVar.collect(jt6Var8, en7Var) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            default:
                if (continuation instanceof qn7) {
                    qn7Var = (qn7) continuation;
                    int i57 = qn7Var.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        qn7Var.i = i57 - Level.ALL_INT;
                    } else {
                        qn7Var = new qn7(this, continuation);
                    }
                } else {
                    qn7Var = new qn7(this, continuation);
                }
                Object obj29 = qn7Var.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = qn7Var.i;
                if (i58 == 0) {
                    hzg.W(obj29);
                    jt6 jt6Var9 = new jt6(addVar, b6);
                    qn7Var.i = 1;
                    if (ycdVar.collect(jt6Var9, qn7Var) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
        }
    }
}
