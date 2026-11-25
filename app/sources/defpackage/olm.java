package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class olm implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e6x c;

    public /* synthetic */ olm(e6x e6xVar, byte b) {
        this.b = b;
        this.c = e6xVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x019a  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:137:0x0216  */
    /* JADX WARN: Code duplicated, block: B:153:0x0253  */
    /* JADX WARN: Code duplicated, block: B:169:0x0292  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:201:0x0310  */
    /* JADX WARN: Code duplicated, block: B:217:0x034d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:73:0x011e  */
    /* JADX WARN: Code duplicated, block: B:89:0x015b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        mlm mlmVar;
        t3s t3sVar;
        pds pdsVar;
        sds sdsVar;
        xds xdsVar;
        des desVar;
        fes fesVar;
        lxs lxsVar;
        v0w v0wVar;
        x0w x0wVar;
        l1w l1wVar;
        k810 k810Var;
        o810 o810Var;
        bx10 bx10Var;
        byte b = this.b;
        byte b2 = 20;
        byte b3 = 9;
        e6x e6xVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof mlm) {
                    mlmVar = (mlm) continuation;
                    int i = mlmVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        mlmVar.i = i - Level.ALL_INT;
                    } else {
                        mlmVar = new mlm(this, continuation);
                    }
                } else {
                    mlmVar = new mlm(this, continuation);
                }
                Object obj = mlmVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = mlmVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    jcm jcmVar = new jcm(addVar, (byte) 24);
                    mlmVar.i = 1;
                    if (e6xVar.collect(jcmVar, mlmVar) == vo6Var) {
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
                if (continuation instanceof t3s) {
                    t3sVar = (t3s) continuation;
                    int i3 = t3sVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        t3sVar.i = i3 - Level.ALL_INT;
                    } else {
                        t3sVar = new t3s(this, continuation);
                    }
                } else {
                    t3sVar = new t3s(this, continuation);
                }
                Object obj2 = t3sVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = t3sVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    qoo qooVar = new qoo(addVar, b2);
                    t3sVar.i = 1;
                    if (e6xVar.collect(qooVar, t3sVar) == vo6Var2) {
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
                if (continuation instanceof pds) {
                    pdsVar = (pds) continuation;
                    int i5 = pdsVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        pdsVar.i = i5 - Level.ALL_INT;
                    } else {
                        pdsVar = new pds(this, continuation);
                    }
                } else {
                    pdsVar = new pds(this, continuation);
                }
                Object obj3 = pdsVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = pdsVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    s9s s9sVar = new s9s(addVar, (byte) 17);
                    pdsVar.i = 1;
                    if (e6xVar.collect(s9sVar, pdsVar) == vo6Var3) {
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
                if (continuation instanceof sds) {
                    sdsVar = (sds) continuation;
                    int i7 = sdsVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        sdsVar.i = i7 - Level.ALL_INT;
                    } else {
                        sdsVar = new sds(this, continuation);
                    }
                } else {
                    sdsVar = new sds(this, continuation);
                }
                Object obj4 = sdsVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = sdsVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    s9s s9sVar2 = new s9s(addVar, (byte) 18);
                    sdsVar.i = 1;
                    if (e6xVar.collect(s9sVar2, sdsVar) == vo6Var4) {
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
                if (continuation instanceof xds) {
                    xdsVar = (xds) continuation;
                    int i9 = xdsVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        xdsVar.i = i9 - Level.ALL_INT;
                    } else {
                        xdsVar = new xds(this, continuation);
                    }
                } else {
                    xdsVar = new xds(this, continuation);
                }
                Object obj5 = xdsVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = xdsVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    s9s s9sVar3 = new s9s(addVar, (byte) 19);
                    xdsVar.i = 1;
                    if (e6xVar.collect(s9sVar3, xdsVar) == vo6Var5) {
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
                if (continuation instanceof des) {
                    desVar = (des) continuation;
                    int i11 = desVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        desVar.i = i11 - Level.ALL_INT;
                    } else {
                        desVar = new des(this, continuation);
                    }
                } else {
                    desVar = new des(this, continuation);
                }
                Object obj6 = desVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = desVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    s9s s9sVar4 = new s9s(addVar, b2);
                    desVar.i = 1;
                    if (e6xVar.collect(s9sVar4, desVar) == vo6Var6) {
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
                if (continuation instanceof fes) {
                    fesVar = (fes) continuation;
                    int i13 = fesVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        fesVar.i = i13 - Level.ALL_INT;
                    } else {
                        fesVar = new fes(this, continuation);
                    }
                } else {
                    fesVar = new fes(this, continuation);
                }
                Object obj7 = fesVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = fesVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    s9s s9sVar5 = new s9s(addVar, (byte) 21);
                    fesVar.i = 1;
                    if (e6xVar.collect(s9sVar5, fesVar) == vo6Var7) {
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
                if (continuation instanceof lxs) {
                    lxsVar = (lxs) continuation;
                    int i15 = lxsVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        lxsVar.i = i15 - Level.ALL_INT;
                    } else {
                        lxsVar = new lxs(this, continuation);
                    }
                } else {
                    lxsVar = new lxs(this, continuation);
                }
                Object obj8 = lxsVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = lxsVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    xgs xgsVar = new xgs(addVar, b3);
                    lxsVar.i = 1;
                    if (e6xVar.collect(xgsVar, lxsVar) == vo6Var8) {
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
                if (continuation instanceof v0w) {
                    v0wVar = (v0w) continuation;
                    int i17 = v0wVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        v0wVar.i = i17 - Level.ALL_INT;
                    } else {
                        v0wVar = new v0w(this, continuation);
                    }
                } else {
                    v0wVar = new v0w(this, continuation);
                }
                Object obj9 = v0wVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = v0wVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    inu inuVar = new inu(addVar, (byte) 8);
                    v0wVar.i = 1;
                    if (e6xVar.collect(inuVar, v0wVar) == vo6Var9) {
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
                if (continuation instanceof x0w) {
                    x0wVar = (x0w) continuation;
                    int i19 = x0wVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        x0wVar.i = i19 - Level.ALL_INT;
                    } else {
                        x0wVar = new x0w(this, continuation);
                    }
                } else {
                    x0wVar = new x0w(this, continuation);
                }
                Object obj10 = x0wVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = x0wVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    inu inuVar2 = new inu(addVar, b3);
                    x0wVar.i = 1;
                    if (e6xVar.collect(inuVar2, x0wVar) == vo6Var10) {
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
                if (continuation instanceof l1w) {
                    l1wVar = (l1w) continuation;
                    int i21 = l1wVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        l1wVar.i = i21 - Level.ALL_INT;
                    } else {
                        l1wVar = new l1w(this, continuation);
                    }
                } else {
                    l1wVar = new l1w(this, continuation);
                }
                Object obj11 = l1wVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = l1wVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    inu inuVar3 = new inu(addVar, HttpConstants.CR);
                    l1wVar.i = 1;
                    if (e6xVar.collect(inuVar3, l1wVar) == vo6Var11) {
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
                if (continuation instanceof k810) {
                    k810Var = (k810) continuation;
                    int i23 = k810Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        k810Var.i = i23 - Level.ALL_INT;
                    } else {
                        k810Var = new k810(this, continuation);
                    }
                } else {
                    k810Var = new k810(this, continuation);
                }
                Object obj12 = k810Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = k810Var.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    m500 m500Var = new m500(addVar, (byte) 11);
                    k810Var.i = 1;
                    if (e6xVar.collect(m500Var, k810Var) == vo6Var12) {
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
                if (continuation instanceof o810) {
                    o810Var = (o810) continuation;
                    int i25 = o810Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        o810Var.i = i25 - Level.ALL_INT;
                    } else {
                        o810Var = new o810(this, continuation);
                    }
                } else {
                    o810Var = new o810(this, continuation);
                }
                Object obj13 = o810Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = o810Var.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    m500 m500Var2 = new m500(addVar, (byte) 12);
                    o810Var.i = 1;
                    if (e6xVar.collect(m500Var2, o810Var) == vo6Var13) {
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
                if (continuation instanceof bx10) {
                    bx10Var = (bx10) continuation;
                    int i27 = bx10Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        bx10Var.i = i27 - Level.ALL_INT;
                    } else {
                        bx10Var = new bx10(this, continuation);
                    }
                } else {
                    bx10Var = new bx10(this, continuation);
                }
                Object obj14 = bx10Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = bx10Var.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    m500 m500Var3 = new m500(addVar, (byte) 23);
                    bx10Var.i = 1;
                    if (e6xVar.collect(m500Var3, bx10Var) == vo6Var14) {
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
