package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vz2 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd[] c;

    public /* synthetic */ vz2(ycd[] ycdVarArr, byte b) {
        this.b = b;
        this.c = ycdVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:121:0x020f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0252  */
    /* JADX WARN: Code duplicated, block: B:153:0x0297  */
    /* JADX WARN: Code duplicated, block: B:169:0x02da  */
    /* JADX WARN: Code duplicated, block: B:185:0x031f  */
    /* JADX WARN: Code duplicated, block: B:201:0x0362  */
    /* JADX WARN: Code duplicated, block: B:217:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0142  */
    /* JADX WARN: Code duplicated, block: B:89:0x0189  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        tz2 tz2Var;
        td6 td6Var;
        yd6 yd6Var;
        eq7 eq7Var;
        nle nleVar;
        skf skfVar;
        obm obmVar;
        wvo wvoVar;
        imp impVar;
        grx grxVar;
        anz anzVar;
        nf00 nf00Var;
        hp10 hp10Var;
        zz10 zz10Var;
        byte b = this.b;
        byte b2 = 4;
        byte b3 = 5;
        byte b4 = 6;
        byte b5 = 2;
        byte b6 = 7;
        byte b7 = 8;
        byte b8 = 0;
        ycd[] ycdVarArr = this.c;
        byte b9 = 3;
        byte b10 = 1;
        Continuation continuation2 = null;
        switch (b) {
            case 0:
                if (continuation instanceof tz2) {
                    tz2Var = (tz2) continuation;
                    int i = tz2Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        tz2Var.i = i - Level.ALL_INT;
                    } else {
                        tz2Var = new tz2(this, continuation);
                    }
                } else {
                    tz2Var = new tz2(this, continuation);
                }
                Object obj = tz2Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = tz2Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    bw2 bw2Var = new bw2(ycdVarArr, (byte) 17);
                    uz2 uz2Var = new uz2(b9, continuation2, b8);
                    tz2Var.i = 1;
                    if (ln1.H(addVar, uz2Var, tz2Var, bw2Var, ycdVarArr) == vo6Var) {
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
                if (continuation instanceof td6) {
                    td6Var = (td6) continuation;
                    int i3 = td6Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        td6Var.i = i3 - Level.ALL_INT;
                    } else {
                        td6Var = new td6(this, continuation);
                    }
                } else {
                    td6Var = new td6(this, continuation);
                }
                Object obj2 = td6Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = td6Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    ud6 ud6Var = new ud6(ycdVarArr, (byte) 0);
                    uz2 uz2Var2 = new uz2(b9, continuation2, b10);
                    td6Var.i = 1;
                    if (ln1.H(addVar, uz2Var2, td6Var, ud6Var, ycdVarArr) == vo6Var2) {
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
                if (continuation instanceof yd6) {
                    yd6Var = (yd6) continuation;
                    int i5 = yd6Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        yd6Var.i = i5 - Level.ALL_INT;
                    } else {
                        yd6Var = new yd6(this, continuation);
                    }
                } else {
                    yd6Var = new yd6(this, continuation);
                }
                Object obj3 = yd6Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = yd6Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    ud6 ud6Var2 = new ud6(ycdVarArr, (byte) 1);
                    uz2 uz2Var3 = new uz2(b9, continuation2, b5);
                    yd6Var.i = 1;
                    if (ln1.H(addVar, uz2Var3, yd6Var, ud6Var2, ycdVarArr) == vo6Var3) {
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
                if (continuation instanceof eq7) {
                    eq7Var = (eq7) continuation;
                    int i7 = eq7Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        eq7Var.i = i7 - Level.ALL_INT;
                    } else {
                        eq7Var = new eq7(this, continuation);
                    }
                } else {
                    eq7Var = new eq7(this, continuation);
                }
                Object obj4 = eq7Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = eq7Var.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    bw2 bw2Var2 = new bw2(ycdVarArr, (byte) 19);
                    uz2 uz2Var4 = new uz2(b9, continuation2, b9);
                    eq7Var.i = 1;
                    if (ln1.H(addVar, uz2Var4, eq7Var, bw2Var2, ycdVarArr) == vo6Var4) {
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
                if (continuation instanceof nle) {
                    nleVar = (nle) continuation;
                    int i9 = nleVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        nleVar.i = i9 - Level.ALL_INT;
                    } else {
                        nleVar = new nle(this, continuation);
                    }
                } else {
                    nleVar = new nle(this, continuation);
                }
                Object obj5 = nleVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = nleVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    ud6 ud6Var3 = new ud6(ycdVarArr, (byte) 3);
                    uz2 uz2Var5 = new uz2(b9, continuation2, b2);
                    nleVar.i = 1;
                    if (ln1.H(addVar, uz2Var5, nleVar, ud6Var3, ycdVarArr) == vo6Var5) {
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
                if (continuation instanceof skf) {
                    skfVar = (skf) continuation;
                    int i11 = skfVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        skfVar.i = i11 - Level.ALL_INT;
                    } else {
                        skfVar = new skf(this, continuation);
                    }
                } else {
                    skfVar = new skf(this, continuation);
                }
                Object obj6 = skfVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = skfVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    bw2 bw2Var3 = new bw2(ycdVarArr, (byte) 20);
                    uz2 uz2Var6 = new uz2(b9, continuation2, b3);
                    skfVar.i = 1;
                    if (ln1.H(addVar, uz2Var6, skfVar, bw2Var3, ycdVarArr) == vo6Var6) {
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
                if (continuation instanceof obm) {
                    obmVar = (obm) continuation;
                    int i13 = obmVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        obmVar.i = i13 - Level.ALL_INT;
                    } else {
                        obmVar = new obm(this, continuation);
                    }
                } else {
                    obmVar = new obm(this, continuation);
                }
                Object obj7 = obmVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = obmVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    ud6 ud6Var4 = new ud6(ycdVarArr, (byte) 4);
                    uz2 uz2Var7 = new uz2(b9, continuation2, b4);
                    obmVar.i = 1;
                    if (ln1.H(addVar, uz2Var7, obmVar, ud6Var4, ycdVarArr) == vo6Var7) {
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
                if (continuation instanceof wvo) {
                    wvoVar = (wvo) continuation;
                    int i15 = wvoVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        wvoVar.i = i15 - Level.ALL_INT;
                    } else {
                        wvoVar = new wvo(this, continuation);
                    }
                } else {
                    wvoVar = new wvo(this, continuation);
                }
                Object obj8 = wvoVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = wvoVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    ud6 ud6Var5 = new ud6(ycdVarArr, (byte) 5);
                    uz2 uz2Var8 = new uz2(b9, continuation2, b6);
                    wvoVar.i = 1;
                    if (ln1.H(addVar, uz2Var8, wvoVar, ud6Var5, ycdVarArr) == vo6Var8) {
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
                if (continuation instanceof imp) {
                    impVar = (imp) continuation;
                    int i17 = impVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        impVar.i = i17 - Level.ALL_INT;
                    } else {
                        impVar = new imp(this, continuation);
                    }
                } else {
                    impVar = new imp(this, continuation);
                }
                Object obj9 = impVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = impVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    ud6 ud6Var6 = new ud6(ycdVarArr, (byte) 6);
                    uz2 uz2Var9 = new uz2(b9, continuation2, b7);
                    impVar.i = 1;
                    if (ln1.H(addVar, uz2Var9, impVar, ud6Var6, ycdVarArr) == vo6Var9) {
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
                if (continuation instanceof grx) {
                    grxVar = (grx) continuation;
                    int i19 = grxVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        grxVar.i = i19 - Level.ALL_INT;
                    } else {
                        grxVar = new grx(this, continuation);
                    }
                } else {
                    grxVar = new grx(this, continuation);
                }
                Object obj10 = grxVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = grxVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    bw2 bw2Var4 = new bw2(ycdVarArr, (byte) 28);
                    uz2 uz2Var10 = new uz2(b9, continuation2, (byte) 9);
                    grxVar.i = 1;
                    if (ln1.H(addVar, uz2Var10, grxVar, bw2Var4, ycdVarArr) == vo6Var10) {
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
                if (continuation instanceof anz) {
                    anzVar = (anz) continuation;
                    int i21 = anzVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        anzVar.i = i21 - Level.ALL_INT;
                    } else {
                        anzVar = new anz(this, continuation);
                    }
                } else {
                    anzVar = new anz(this, continuation);
                }
                Object obj11 = anzVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = anzVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    bnz bnzVar = new bnz(ycdVarArr, (byte) 0);
                    uz2 uz2Var11 = new uz2(b9, continuation2, (byte) 10);
                    anzVar.i = 1;
                    if (ln1.H(addVar, uz2Var11, anzVar, bnzVar, ycdVarArr) == vo6Var11) {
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
                if (continuation instanceof nf00) {
                    nf00Var = (nf00) continuation;
                    int i23 = nf00Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        nf00Var.i = i23 - Level.ALL_INT;
                    } else {
                        nf00Var = new nf00(this, continuation);
                    }
                } else {
                    nf00Var = new nf00(this, continuation);
                }
                Object obj12 = nf00Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = nf00Var.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    bnz bnzVar2 = new bnz(ycdVarArr, (byte) 2);
                    uz2 uz2Var12 = new uz2(b9, continuation2, (byte) 11);
                    nf00Var.i = 1;
                    if (ln1.H(addVar, uz2Var12, nf00Var, bnzVar2, ycdVarArr) == vo6Var12) {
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
                if (continuation instanceof hp10) {
                    hp10Var = (hp10) continuation;
                    int i25 = hp10Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        hp10Var.i = i25 - Level.ALL_INT;
                    } else {
                        hp10Var = new hp10(this, continuation);
                    }
                } else {
                    hp10Var = new hp10(this, continuation);
                }
                Object obj13 = hp10Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = hp10Var.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    ud6 ud6Var7 = new ud6(ycdVarArr, (byte) 7);
                    uz2 uz2Var13 = new uz2(b9, continuation2, (byte) 12);
                    hp10Var.i = 1;
                    if (ln1.H(addVar, uz2Var13, hp10Var, ud6Var7, ycdVarArr) == vo6Var13) {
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
            default:
                if (continuation instanceof zz10) {
                    zz10Var = (zz10) continuation;
                    int i27 = zz10Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        zz10Var.i = i27 - Level.ALL_INT;
                    } else {
                        zz10Var = new zz10(this, continuation);
                    }
                } else {
                    zz10Var = new zz10(this, continuation);
                }
                Object obj14 = zz10Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = zz10Var.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    ud6 ud6Var8 = new ud6(ycdVarArr, (byte) 8);
                    uz2 uz2Var14 = new uz2(b9, continuation2, HttpConstants.CR);
                    zz10Var.i = 1;
                    if (ln1.H(addVar, uz2Var14, zz10Var, ud6Var8, ycdVarArr) == vo6Var14) {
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
        }
    }
}
