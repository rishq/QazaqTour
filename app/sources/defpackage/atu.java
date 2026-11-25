package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class atu implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;

    public /* synthetic */ atu(ycd ycdVar, byte b) {
        this.b = b;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0196  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:137:0x0212  */
    /* JADX WARN: Code duplicated, block: B:153:0x024f  */
    /* JADX WARN: Code duplicated, block: B:169:0x028e  */
    /* JADX WARN: Code duplicated, block: B:185:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:201:0x030a  */
    /* JADX WARN: Code duplicated, block: B:217:0x0348  */
    /* JADX WARN: Code duplicated, block: B:233:0x0387  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:73:0x011b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0159  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        ysu ysuVar;
        u9y u9yVar;
        s8z s8zVar;
        y8z y8zVar;
        edz edzVar;
        oez oezVar;
        qnz qnzVar;
        gzz gzzVar;
        y300 y300Var;
        g400 g400Var;
        q800 q800Var;
        nd00 nd00Var;
        j110 j110Var;
        ur10 ur10Var;
        zu10 zu10Var;
        bv10 bv10Var;
        byte b = this.b;
        byte b2 = 2;
        byte b3 = 19;
        byte b4 = 20;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof ysu) {
                    ysuVar = (ysu) continuation;
                    int i = ysuVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        ysuVar.i = i - Level.ALL_INT;
                    } else {
                        ysuVar = new ysu(this, continuation);
                    }
                } else {
                    ysuVar = new ysu(this, continuation);
                }
                Object obj = ysuVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = ysuVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    inu inuVar = new inu(addVar, b2);
                    ysuVar.i = 1;
                    if (ycdVar.collect(inuVar, ysuVar) == vo6Var) {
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
                if (continuation instanceof u9y) {
                    u9yVar = (u9y) continuation;
                    int i3 = u9yVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        u9yVar.i = i3 - Level.ALL_INT;
                    } else {
                        u9yVar = new u9y(this, continuation);
                    }
                } else {
                    u9yVar = new u9y(this, continuation);
                }
                Object obj2 = u9yVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = u9yVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    inu inuVar2 = new inu(addVar, (byte) 24);
                    u9yVar.i = 1;
                    if (ycdVar.collect(inuVar2, u9yVar) == vo6Var2) {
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
                if (continuation instanceof s8z) {
                    s8zVar = (s8z) continuation;
                    int i5 = s8zVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        s8zVar.i = i5 - Level.ALL_INT;
                    } else {
                        s8zVar = new s8z(this, continuation);
                    }
                } else {
                    s8zVar = new s8z(this, continuation);
                }
                Object obj3 = s8zVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = s8zVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    inu inuVar3 = new inu(addVar, (byte) 28);
                    s8zVar.i = 1;
                    if (ycdVar.collect(inuVar3, s8zVar) == vo6Var3) {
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
                if (continuation instanceof y8z) {
                    y8zVar = (y8z) continuation;
                    int i7 = y8zVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        y8zVar.i = i7 - Level.ALL_INT;
                    } else {
                        y8zVar = new y8z(this, continuation);
                    }
                } else {
                    y8zVar = new y8z(this, continuation);
                }
                Object obj4 = y8zVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = y8zVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    a9z a9zVar = new a9z(addVar, (byte) 0);
                    y8zVar.i = 1;
                    if (ycdVar.collect(a9zVar, y8zVar) == vo6Var4) {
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
                if (continuation instanceof edz) {
                    edzVar = (edz) continuation;
                    int i9 = edzVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        edzVar.i = i9 - Level.ALL_INT;
                    } else {
                        edzVar = new edz(this, continuation);
                    }
                } else {
                    edzVar = new edz(this, continuation);
                }
                Object obj5 = edzVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = edzVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    a9z a9zVar2 = new a9z(addVar, (byte) 3);
                    edzVar.i = 1;
                    if (ycdVar.collect(a9zVar2, edzVar) == vo6Var5) {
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
                if (continuation instanceof oez) {
                    oezVar = (oez) continuation;
                    int i11 = oezVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        oezVar.i = i11 - Level.ALL_INT;
                    } else {
                        oezVar = new oez(this, continuation);
                    }
                } else {
                    oezVar = new oez(this, continuation);
                }
                Object obj6 = oezVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = oezVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    a9z a9zVar3 = new a9z(addVar, (byte) 4);
                    oezVar.i = 1;
                    if (ycdVar.collect(a9zVar3, oezVar) == vo6Var6) {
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
                if (continuation instanceof qnz) {
                    qnzVar = (qnz) continuation;
                    int i13 = qnzVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        qnzVar.i = i13 - Level.ALL_INT;
                    } else {
                        qnzVar = new qnz(this, continuation);
                    }
                } else {
                    qnzVar = new qnz(this, continuation);
                }
                Object obj7 = qnzVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = qnzVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    a9z a9zVar4 = new a9z(addVar, (byte) 12);
                    qnzVar.i = 1;
                    if (ycdVar.collect(a9zVar4, qnzVar) == vo6Var7) {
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
                if (continuation instanceof gzz) {
                    gzzVar = (gzz) continuation;
                    int i15 = gzzVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        gzzVar.i = i15 - Level.ALL_INT;
                    } else {
                        gzzVar = new gzz(this, continuation);
                    }
                } else {
                    gzzVar = new gzz(this, continuation);
                }
                Object obj8 = gzzVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = gzzVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    a9z a9zVar5 = new a9z(addVar, b3);
                    gzzVar.i = 1;
                    if (ycdVar.collect(a9zVar5, gzzVar) == vo6Var8) {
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
                if (continuation instanceof y300) {
                    y300Var = (y300) continuation;
                    int i17 = y300Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        y300Var.i = i17 - Level.ALL_INT;
                    } else {
                        y300Var = new y300(this, continuation);
                    }
                } else {
                    y300Var = new y300(this, continuation);
                }
                Object obj9 = y300Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = y300Var.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    a9z a9zVar6 = new a9z(addVar, b4);
                    y300Var.i = 1;
                    if (ycdVar.collect(a9zVar6, y300Var) == vo6Var9) {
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
                if (continuation instanceof g400) {
                    g400Var = (g400) continuation;
                    int i19 = g400Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        g400Var.i = i19 - Level.ALL_INT;
                    } else {
                        g400Var = new g400(this, continuation);
                    }
                } else {
                    g400Var = new g400(this, continuation);
                }
                Object obj10 = g400Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = g400Var.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    a9z a9zVar7 = new a9z(addVar, (byte) 21);
                    g400Var.i = 1;
                    if (ycdVar.collect(a9zVar7, g400Var) == vo6Var10) {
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
                if (continuation instanceof q800) {
                    q800Var = (q800) continuation;
                    int i21 = q800Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        q800Var.i = i21 - Level.ALL_INT;
                    } else {
                        q800Var = new q800(this, continuation);
                    }
                } else {
                    q800Var = new q800(this, continuation);
                }
                Object obj11 = q800Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = q800Var.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    m500 m500Var = new m500(addVar, b2);
                    q800Var.i = 1;
                    if (ycdVar.collect(m500Var, q800Var) == vo6Var11) {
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
                if (continuation instanceof nd00) {
                    nd00Var = (nd00) continuation;
                    int i23 = nd00Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        nd00Var.i = i23 - Level.ALL_INT;
                    } else {
                        nd00Var = new nd00(this, continuation);
                    }
                } else {
                    nd00Var = new nd00(this, continuation);
                }
                Object obj12 = nd00Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = nd00Var.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    m500 m500Var2 = new m500(addVar, (byte) 6);
                    nd00Var.i = 1;
                    if (ycdVar.collect(m500Var2, nd00Var) == vo6Var12) {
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
                if (continuation instanceof j110) {
                    j110Var = (j110) continuation;
                    int i25 = j110Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        j110Var.i = i25 - Level.ALL_INT;
                    } else {
                        j110Var = new j110(this, continuation);
                    }
                } else {
                    j110Var = new j110(this, continuation);
                }
                Object obj13 = j110Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = j110Var.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    m500 m500Var3 = new m500(addVar, (byte) 9);
                    j110Var.i = 1;
                    if (ycdVar.collect(m500Var3, j110Var) == vo6Var13) {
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
                if (continuation instanceof ur10) {
                    ur10Var = (ur10) continuation;
                    int i27 = ur10Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        ur10Var.i = i27 - Level.ALL_INT;
                    } else {
                        ur10Var = new ur10(this, continuation);
                    }
                } else {
                    ur10Var = new ur10(this, continuation);
                }
                Object obj14 = ur10Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = ur10Var.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    m500 m500Var4 = new m500(addVar, (byte) 18);
                    ur10Var.i = 1;
                    if (ycdVar.collect(m500Var4, ur10Var) == vo6Var14) {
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
                if (continuation instanceof zu10) {
                    zu10Var = (zu10) continuation;
                    int i29 = zu10Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        zu10Var.i = i29 - Level.ALL_INT;
                    } else {
                        zu10Var = new zu10(this, continuation);
                    }
                } else {
                    zu10Var = new zu10(this, continuation);
                }
                Object obj15 = zu10Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = zu10Var.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    m500 m500Var5 = new m500(addVar, b3);
                    zu10Var.i = 1;
                    if (ycdVar.collect(m500Var5, zu10Var) == vo6Var15) {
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
            default:
                if (continuation instanceof bv10) {
                    bv10Var = (bv10) continuation;
                    int i31 = bv10Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        bv10Var.i = i31 - Level.ALL_INT;
                    } else {
                        bv10Var = new bv10(this, continuation);
                    }
                } else {
                    bv10Var = new bv10(this, continuation);
                }
                Object obj16 = bv10Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = bv10Var.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    m500 m500Var6 = new m500(addVar, b4);
                    bv10Var.i = 1;
                    if (ycdVar.collect(m500Var6, bv10Var) == vo6Var16) {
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
        }
    }
}
