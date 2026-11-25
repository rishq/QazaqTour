package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qz implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g1s c;

    public /* synthetic */ qz(g1s g1sVar, byte b) {
        this.b = b;
        this.c = g1sVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:137:0x0227  */
    /* JADX WARN: Code duplicated, block: B:153:0x0266  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:201:0x0327  */
    /* JADX WARN: Code duplicated, block: B:217:0x0368  */
    /* JADX WARN: Code duplicated, block: B:233:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:265:0x0427  */
    /* JADX WARN: Code duplicated, block: B:281:0x0466  */
    /* JADX WARN: Code duplicated, block: B:297:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:313:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:329:0x0529  */
    /* JADX WARN: Code duplicated, block: B:345:0x0568  */
    /* JADX WARN: Code duplicated, block: B:361:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:377:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:393:0x0626  */
    /* JADX WARN: Code duplicated, block: B:409:0x0666  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:425:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:441:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:457:0x0727  */
    /* JADX WARN: Code duplicated, block: B:473:0x0768  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x016a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        oz ozVar;
        i01 i01Var;
        k01 k01Var;
        av1 av1Var;
        c85 c85Var;
        p95 p95Var;
        r95 r95Var;
        t95 t95Var;
        v95 v95Var;
        av5 av5Var;
        dv5 dv5Var;
        zv5 zv5Var;
        bw5 bw5Var;
        fx5 fx5Var;
        hx5 hx5Var;
        jx5 jx5Var;
        w96 w96Var;
        y96 y96Var;
        oo7 oo7Var;
        uo7 uo7Var;
        jg8 jg8Var;
        ng8 ng8Var;
        bdb bdbVar;
        edb edbVar;
        amb ambVar;
        cmb cmbVar;
        ltb ltbVar;
        ntb ntbVar;
        lub lubVar;
        cvb cvbVar;
        byte b = this.b;
        byte b2 = 7;
        byte b3 = HttpConstants.CR;
        byte b4 = 3;
        byte b5 = 4;
        byte b6 = 14;
        byte b7 = 17;
        byte b8 = 15;
        g1s g1sVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof oz) {
                    ozVar = (oz) continuation;
                    int i = ozVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        ozVar.i = i - Level.ALL_INT;
                    } else {
                        ozVar = new oz(this, continuation);
                    }
                } else {
                    ozVar = new oz(this, continuation);
                }
                Object obj = ozVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = ozVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    j0 j0Var = new j0(addVar, b2);
                    ozVar.i = 1;
                    if (g1sVar.b.collect(j0Var, ozVar) == vo6Var) {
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
                if (continuation instanceof i01) {
                    i01Var = (i01) continuation;
                    int i3 = i01Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        i01Var.i = i3 - Level.ALL_INT;
                    } else {
                        i01Var = new i01(this, continuation);
                    }
                } else {
                    i01Var = new i01(this, continuation);
                }
                Object obj2 = i01Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = i01Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    j0 j0Var2 = new j0(addVar, (byte) 9);
                    i01Var.i = 1;
                    if (g1sVar.b.collect(j0Var2, i01Var) == vo6Var2) {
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
                if (continuation instanceof k01) {
                    k01Var = (k01) continuation;
                    int i5 = k01Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        k01Var.i = i5 - Level.ALL_INT;
                    } else {
                        k01Var = new k01(this, continuation);
                    }
                } else {
                    k01Var = new k01(this, continuation);
                }
                Object obj3 = k01Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = k01Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    j0 j0Var3 = new j0(addVar, (byte) 10);
                    k01Var.i = 1;
                    if (g1sVar.b.collect(j0Var3, k01Var) == vo6Var3) {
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
                if (continuation instanceof av1) {
                    av1Var = (av1) continuation;
                    int i7 = av1Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        av1Var.i = i7 - Level.ALL_INT;
                    } else {
                        av1Var = new av1(this, continuation);
                    }
                } else {
                    av1Var = new av1(this, continuation);
                }
                Object obj4 = av1Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = av1Var.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    j0 j0Var4 = new j0(addVar, b3);
                    av1Var.i = 1;
                    if (g1sVar.b.collect(j0Var4, av1Var) == vo6Var4) {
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
                if (continuation instanceof c85) {
                    c85Var = (c85) continuation;
                    int i9 = c85Var.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        c85Var.i = i9 - Level.ALL_INT;
                    } else {
                        c85Var = new c85(this, continuation);
                    }
                } else {
                    c85Var = new c85(this, continuation);
                }
                Object obj5 = c85Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = c85Var.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    j0 j0Var5 = new j0(addVar, (byte) 29);
                    c85Var.i = 1;
                    if (g1sVar.b.collect(j0Var5, c85Var) == vo6Var5) {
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
                if (continuation instanceof p95) {
                    p95Var = (p95) continuation;
                    int i11 = p95Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        p95Var.i = i11 - Level.ALL_INT;
                    } else {
                        p95Var = new p95(this, continuation);
                    }
                } else {
                    p95Var = new p95(this, continuation);
                }
                Object obj6 = p95Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = p95Var.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    j85 j85Var = new j85(addVar, (byte) 2);
                    p95Var.i = 1;
                    if (g1sVar.b.collect(j85Var, p95Var) == vo6Var6) {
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
                if (continuation instanceof r95) {
                    r95Var = (r95) continuation;
                    int i13 = r95Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        r95Var.i = i13 - Level.ALL_INT;
                    } else {
                        r95Var = new r95(this, continuation);
                    }
                } else {
                    r95Var = new r95(this, continuation);
                }
                Object obj7 = r95Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = r95Var.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    j85 j85Var2 = new j85(addVar, b4);
                    r95Var.i = 1;
                    if (g1sVar.b.collect(j85Var2, r95Var) == vo6Var7) {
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
                if (continuation instanceof t95) {
                    t95Var = (t95) continuation;
                    int i15 = t95Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        t95Var.i = i15 - Level.ALL_INT;
                    } else {
                        t95Var = new t95(this, continuation);
                    }
                } else {
                    t95Var = new t95(this, continuation);
                }
                Object obj8 = t95Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = t95Var.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    j85 j85Var3 = new j85(addVar, b5);
                    t95Var.i = 1;
                    if (g1sVar.b.collect(j85Var3, t95Var) == vo6Var8) {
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
                if (continuation instanceof v95) {
                    v95Var = (v95) continuation;
                    int i17 = v95Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        v95Var.i = i17 - Level.ALL_INT;
                    } else {
                        v95Var = new v95(this, continuation);
                    }
                } else {
                    v95Var = new v95(this, continuation);
                }
                Object obj9 = v95Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = v95Var.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    j85 j85Var4 = new j85(addVar, (byte) 5);
                    v95Var.i = 1;
                    if (g1sVar.b.collect(j85Var4, v95Var) == vo6Var9) {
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
                if (continuation instanceof av5) {
                    av5Var = (av5) continuation;
                    int i19 = av5Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        av5Var.i = i19 - Level.ALL_INT;
                    } else {
                        av5Var = new av5(this, continuation);
                    }
                } else {
                    av5Var = new av5(this, continuation);
                }
                Object obj10 = av5Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = av5Var.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    j85 j85Var5 = new j85(addVar, b2);
                    av5Var.i = 1;
                    if (g1sVar.b.collect(j85Var5, av5Var) == vo6Var10) {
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
                if (continuation instanceof dv5) {
                    dv5Var = (dv5) continuation;
                    int i21 = dv5Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        dv5Var.i = i21 - Level.ALL_INT;
                    } else {
                        dv5Var = new dv5(this, continuation);
                    }
                } else {
                    dv5Var = new dv5(this, continuation);
                }
                Object obj11 = dv5Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = dv5Var.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    j85 j85Var6 = new j85(addVar, (byte) 8);
                    dv5Var.i = 1;
                    if (g1sVar.b.collect(j85Var6, dv5Var) == vo6Var11) {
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
            case 11:
                if (continuation instanceof zv5) {
                    zv5Var = (zv5) continuation;
                    int i23 = zv5Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        zv5Var.i = i23 - Level.ALL_INT;
                    } else {
                        zv5Var = new zv5(this, continuation);
                    }
                } else {
                    zv5Var = new zv5(this, continuation);
                }
                Object obj12 = zv5Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = zv5Var.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    j85 j85Var7 = new j85(addVar, (byte) 11);
                    zv5Var.i = 1;
                    if (g1sVar.b.collect(j85Var7, zv5Var) == vo6Var12) {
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
            case 12:
                if (continuation instanceof bw5) {
                    bw5Var = (bw5) continuation;
                    int i25 = bw5Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        bw5Var.i = i25 - Level.ALL_INT;
                    } else {
                        bw5Var = new bw5(this, continuation);
                    }
                } else {
                    bw5Var = new bw5(this, continuation);
                }
                Object obj13 = bw5Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = bw5Var.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    j85 j85Var8 = new j85(addVar, (byte) 12);
                    bw5Var.i = 1;
                    if (g1sVar.b.collect(j85Var8, bw5Var) == vo6Var13) {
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
            case 13:
                if (continuation instanceof fx5) {
                    fx5Var = (fx5) continuation;
                    int i27 = fx5Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        fx5Var.i = i27 - Level.ALL_INT;
                    } else {
                        fx5Var = new fx5(this, continuation);
                    }
                } else {
                    fx5Var = new fx5(this, continuation);
                }
                Object obj14 = fx5Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = fx5Var.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    j85 j85Var9 = new j85(addVar, b3);
                    fx5Var.i = 1;
                    if (g1sVar.b.collect(j85Var9, fx5Var) == vo6Var14) {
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
            case 14:
                if (continuation instanceof hx5) {
                    hx5Var = (hx5) continuation;
                    int i29 = hx5Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        hx5Var.i = i29 - Level.ALL_INT;
                    } else {
                        hx5Var = new hx5(this, continuation);
                    }
                } else {
                    hx5Var = new hx5(this, continuation);
                }
                Object obj15 = hx5Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = hx5Var.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    j85 j85Var10 = new j85(addVar, b6);
                    hx5Var.i = 1;
                    if (g1sVar.b.collect(j85Var10, hx5Var) == vo6Var15) {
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
            case 15:
                if (continuation instanceof jx5) {
                    jx5Var = (jx5) continuation;
                    int i31 = jx5Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        jx5Var.i = i31 - Level.ALL_INT;
                    } else {
                        jx5Var = new jx5(this, continuation);
                    }
                } else {
                    jx5Var = new jx5(this, continuation);
                }
                Object obj16 = jx5Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = jx5Var.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    j85 j85Var11 = new j85(addVar, b8);
                    jx5Var.i = 1;
                    if (g1sVar.b.collect(j85Var11, jx5Var) == vo6Var16) {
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
            case 16:
                if (continuation instanceof w96) {
                    w96Var = (w96) continuation;
                    int i33 = w96Var.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        w96Var.i = i33 - Level.ALL_INT;
                    } else {
                        w96Var = new w96(this, continuation);
                    }
                } else {
                    w96Var = new w96(this, continuation);
                }
                Object obj17 = w96Var.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = w96Var.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    j85 j85Var12 = new j85(addVar, (byte) 18);
                    w96Var.i = 1;
                    if (g1sVar.b.collect(j85Var12, w96Var) == vo6Var17) {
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
            case 17:
                if (continuation instanceof y96) {
                    y96Var = (y96) continuation;
                    int i35 = y96Var.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        y96Var.i = i35 - Level.ALL_INT;
                    } else {
                        y96Var = new y96(this, continuation);
                    }
                } else {
                    y96Var = new y96(this, continuation);
                }
                Object obj18 = y96Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = y96Var.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    j85 j85Var13 = new j85(addVar, (byte) 19);
                    y96Var.i = 1;
                    if (g1sVar.b.collect(j85Var13, y96Var) == vo6Var18) {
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
            case 18:
                if (continuation instanceof oo7) {
                    oo7Var = (oo7) continuation;
                    int i37 = oo7Var.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        oo7Var.i = i37 - Level.ALL_INT;
                    } else {
                        oo7Var = new oo7(this, continuation);
                    }
                } else {
                    oo7Var = new oo7(this, continuation);
                }
                Object obj19 = oo7Var.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = oo7Var.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    jt6 jt6Var = new jt6(addVar, (byte) 24);
                    oo7Var.i = 1;
                    if (g1sVar.b.collect(jt6Var, oo7Var) == vo6Var19) {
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
            case 19:
                if (continuation instanceof uo7) {
                    uo7Var = (uo7) continuation;
                    int i39 = uo7Var.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        uo7Var.i = i39 - Level.ALL_INT;
                    } else {
                        uo7Var = new uo7(this, continuation);
                    }
                } else {
                    uo7Var = new uo7(this, continuation);
                }
                Object obj20 = uo7Var.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = uo7Var.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    jt6 jt6Var2 = new jt6(addVar, (byte) 27);
                    uo7Var.i = 1;
                    if (g1sVar.b.collect(jt6Var2, uo7Var) == vo6Var20) {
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
            case 20:
                if (continuation instanceof jg8) {
                    jg8Var = (jg8) continuation;
                    int i41 = jg8Var.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        jg8Var.i = i41 - Level.ALL_INT;
                    } else {
                        jg8Var = new jg8(this, continuation);
                    }
                } else {
                    jg8Var = new jg8(this, continuation);
                }
                Object obj21 = jg8Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = jg8Var.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    cp7 cp7Var = new cp7(addVar, b8);
                    jg8Var.i = 1;
                    if (g1sVar.b.collect(cp7Var, jg8Var) == vo6Var21) {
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
            case 21:
                if (continuation instanceof ng8) {
                    ng8Var = (ng8) continuation;
                    int i43 = ng8Var.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        ng8Var.i = i43 - Level.ALL_INT;
                    } else {
                        ng8Var = new ng8(this, continuation);
                    }
                } else {
                    ng8Var = new ng8(this, continuation);
                }
                Object obj22 = ng8Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = ng8Var.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    cp7 cp7Var2 = new cp7(addVar, b7);
                    ng8Var.i = 1;
                    if (g1sVar.b.collect(cp7Var2, ng8Var) == vo6Var22) {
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
            case 22:
                if (continuation instanceof bdb) {
                    bdbVar = (bdb) continuation;
                    int i45 = bdbVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        bdbVar.i = i45 - Level.ALL_INT;
                    } else {
                        bdbVar = new bdb(this, continuation);
                    }
                } else {
                    bdbVar = new bdb(this, continuation);
                }
                Object obj23 = bdbVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = bdbVar.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    ncb ncbVar = new ncb(addVar, b4);
                    bdbVar.i = 1;
                    if (g1sVar.b.collect(ncbVar, bdbVar) == vo6Var23) {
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
            case 23:
                if (continuation instanceof edb) {
                    edbVar = (edb) continuation;
                    int i47 = edbVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        edbVar.i = i47 - Level.ALL_INT;
                    } else {
                        edbVar = new edb(this, continuation);
                    }
                } else {
                    edbVar = new edb(this, continuation);
                }
                Object obj24 = edbVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = edbVar.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    ncb ncbVar2 = new ncb(addVar, b5);
                    edbVar.i = 1;
                    if (g1sVar.b.collect(ncbVar2, edbVar) == vo6Var24) {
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
            case 24:
                if (continuation instanceof amb) {
                    ambVar = (amb) continuation;
                    int i49 = ambVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        ambVar.i = i49 - Level.ALL_INT;
                    } else {
                        ambVar = new amb(this, continuation);
                    }
                } else {
                    ambVar = new amb(this, continuation);
                }
                Object obj25 = ambVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = ambVar.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    ncb ncbVar3 = new ncb(addVar, b6);
                    ambVar.i = 1;
                    if (g1sVar.b.collect(ncbVar3, ambVar) == vo6Var25) {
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
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof cmb) {
                    cmbVar = (cmb) continuation;
                    int i51 = cmbVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        cmbVar.i = i51 - Level.ALL_INT;
                    } else {
                        cmbVar = new cmb(this, continuation);
                    }
                } else {
                    cmbVar = new cmb(this, continuation);
                }
                Object obj26 = cmbVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = cmbVar.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    ncb ncbVar4 = new ncb(addVar, b8);
                    cmbVar.i = 1;
                    if (g1sVar.b.collect(ncbVar4, cmbVar) == vo6Var26) {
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
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof ltb) {
                    ltbVar = (ltb) continuation;
                    int i53 = ltbVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        ltbVar.i = i53 - Level.ALL_INT;
                    } else {
                        ltbVar = new ltb(this, continuation);
                    }
                } else {
                    ltbVar = new ltb(this, continuation);
                }
                Object obj27 = ltbVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = ltbVar.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    ncb ncbVar5 = new ncb(addVar, (byte) 16);
                    ltbVar.i = 1;
                    if (g1sVar.b.collect(ncbVar5, ltbVar) == vo6Var27) {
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
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof ntb) {
                    ntbVar = (ntb) continuation;
                    int i55 = ntbVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        ntbVar.i = i55 - Level.ALL_INT;
                    } else {
                        ntbVar = new ntb(this, continuation);
                    }
                } else {
                    ntbVar = new ntb(this, continuation);
                }
                Object obj28 = ntbVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = ntbVar.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    ncb ncbVar6 = new ncb(addVar, b7);
                    ntbVar.i = 1;
                    if (g1sVar.b.collect(ncbVar6, ntbVar) == vo6Var28) {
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
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof lub) {
                    lubVar = (lub) continuation;
                    int i57 = lubVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        lubVar.i = i57 - Level.ALL_INT;
                    } else {
                        lubVar = new lub(this, continuation);
                    }
                } else {
                    lubVar = new lub(this, continuation);
                }
                Object obj29 = lubVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = lubVar.i;
                if (i58 == 0) {
                    hzg.W(obj29);
                    ncb ncbVar7 = new ncb(addVar, (byte) 20);
                    lubVar.i = 1;
                    if (g1sVar.b.collect(ncbVar7, lubVar) == vo6Var29) {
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
            default:
                if (continuation instanceof cvb) {
                    cvbVar = (cvb) continuation;
                    int i59 = cvbVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        cvbVar.i = i59 - Level.ALL_INT;
                    } else {
                        cvbVar = new cvb(this, continuation);
                    }
                } else {
                    cvbVar = new cvb(this, continuation);
                }
                Object obj30 = cvbVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = cvbVar.i;
                if (i60 == 0) {
                    hzg.W(obj30);
                    ncb ncbVar8 = new ncb(addVar, (byte) 22);
                    cvbVar.i = 1;
                    if (g1sVar.b.collect(ncbVar8, cvbVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i60 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
        }
    }
}
