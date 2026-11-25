package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vpn implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;

    public /* synthetic */ vpn(ycd ycdVar, byte b) {
        this.b = b;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:137:0x022b  */
    /* JADX WARN: Code duplicated, block: B:153:0x026a  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:201:0x0329  */
    /* JADX WARN: Code duplicated, block: B:217:0x0368  */
    /* JADX WARN: Code duplicated, block: B:233:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:265:0x0429  */
    /* JADX WARN: Code duplicated, block: B:281:0x046a  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:313:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:329:0x0529  */
    /* JADX WARN: Code duplicated, block: B:345:0x056a  */
    /* JADX WARN: Code duplicated, block: B:361:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:377:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x012a  */
    /* JADX WARN: Code duplicated, block: B:89:0x016a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        tpn tpnVar;
        apo apoVar;
        e6p e6pVar;
        r8s r8sVar;
        v8s v8sVar;
        sbs sbsVar;
        ubs ubsVar;
        les lesVar;
        f1w f1wVar;
        h1w h1wVar;
        z3x z3xVar;
        u8z u8zVar;
        h9z h9zVar;
        knz knzVar;
        onz onzVar;
        yuz yuzVar;
        dvz dvzVar;
        z400 z400Var;
        g500 g500Var;
        s800 s800Var;
        y800 y800Var;
        yk00 yk00Var;
        p110 p110Var;
        m120 m120Var;
        byte b = this.b;
        byte b2 = 29;
        byte b3 = 2;
        byte b4 = 11;
        byte b5 = HttpConstants.CR;
        byte b6 = 15;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof tpn) {
                    tpnVar = (tpn) continuation;
                    int i = tpnVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        tpnVar.i = i - Level.ALL_INT;
                    } else {
                        tpnVar = new tpn(this, continuation);
                    }
                } else {
                    tpnVar = new tpn(this, continuation);
                }
                Object obj = tpnVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = tpnVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    znm znmVar = new znm(addVar, b6);
                    tpnVar.i = 1;
                    if (((s4j) ycdVar).collect(znmVar, tpnVar) == vo6Var) {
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
                if (continuation instanceof apo) {
                    apoVar = (apo) continuation;
                    int i3 = apoVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        apoVar.i = i3 - Level.ALL_INT;
                    } else {
                        apoVar = new apo(this, continuation);
                    }
                } else {
                    apoVar = new apo(this, continuation);
                }
                Object obj2 = apoVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = apoVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    qoo qooVar = new qoo(addVar, b3);
                    apoVar.i = 1;
                    if (((d1o) ycdVar).collect(qooVar, apoVar) == vo6Var2) {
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
                if (continuation instanceof e6p) {
                    e6pVar = (e6p) continuation;
                    int i5 = e6pVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        e6pVar.i = i5 - Level.ALL_INT;
                    } else {
                        e6pVar = new e6p(this, continuation);
                    }
                } else {
                    e6pVar = new e6p(this, continuation);
                }
                Object obj3 = e6pVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = e6pVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    qoo qooVar2 = new qoo(addVar, (byte) 7);
                    e6pVar.i = 1;
                    if (((gv6) ycdVar).collect(qooVar2, e6pVar) == vo6Var3) {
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
                if (continuation instanceof r8s) {
                    r8sVar = (r8s) continuation;
                    int i7 = r8sVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        r8sVar.i = i7 - Level.ALL_INT;
                    } else {
                        r8sVar = new r8s(this, continuation);
                    }
                } else {
                    r8sVar = new r8s(this, continuation);
                }
                Object obj4 = r8sVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = r8sVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    qoo qooVar3 = new qoo(addVar, (byte) 27);
                    r8sVar.i = 1;
                    if (((t23) ycdVar).collect(qooVar3, r8sVar) == vo6Var4) {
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
                if (continuation instanceof v8s) {
                    v8sVar = (v8s) continuation;
                    int i9 = v8sVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        v8sVar.i = i9 - Level.ALL_INT;
                    } else {
                        v8sVar = new v8s(this, continuation);
                    }
                } else {
                    v8sVar = new v8s(this, continuation);
                }
                Object obj5 = v8sVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = v8sVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    qoo qooVar4 = new qoo(addVar, b2);
                    v8sVar.i = 1;
                    if (((vpn) ycdVar).collect(qooVar4, v8sVar) == vo6Var5) {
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
                if (continuation instanceof sbs) {
                    sbsVar = (sbs) continuation;
                    int i11 = sbsVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        sbsVar.i = i11 - Level.ALL_INT;
                    } else {
                        sbsVar = new sbs(this, continuation);
                    }
                } else {
                    sbsVar = new sbs(this, continuation);
                }
                Object obj6 = sbsVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = sbsVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    s9s s9sVar = new s9s(addVar, b5);
                    sbsVar.i = 1;
                    if (((efb) ycdVar).collect(s9sVar, sbsVar) == vo6Var6) {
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
                if (continuation instanceof ubs) {
                    ubsVar = (ubs) continuation;
                    int i13 = ubsVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        ubsVar.i = i13 - Level.ALL_INT;
                    } else {
                        ubsVar = new ubs(this, continuation);
                    }
                } else {
                    ubsVar = new ubs(this, continuation);
                }
                Object obj7 = ubsVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = ubsVar.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    s9s s9sVar2 = new s9s(addVar, (byte) 14);
                    ubsVar.i = 1;
                    if (((rwj) ycdVar).collect(s9sVar2, ubsVar) == vo6Var7) {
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
                if (continuation instanceof les) {
                    lesVar = (les) continuation;
                    int i15 = lesVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        lesVar.i = i15 - Level.ALL_INT;
                    } else {
                        lesVar = new les(this, continuation);
                    }
                } else {
                    lesVar = new les(this, continuation);
                }
                Object obj8 = lesVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = lesVar.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    s9s s9sVar3 = new s9s(addVar, (byte) 23);
                    lesVar.i = 1;
                    if (((d1o) ycdVar).collect(s9sVar3, lesVar) == vo6Var8) {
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
                if (continuation instanceof f1w) {
                    f1wVar = (f1w) continuation;
                    int i17 = f1wVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        f1wVar.i = i17 - Level.ALL_INT;
                    } else {
                        f1wVar = new f1w(this, continuation);
                    }
                } else {
                    f1wVar = new f1w(this, continuation);
                }
                Object obj9 = f1wVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = f1wVar.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    inu inuVar = new inu(addVar, b4);
                    f1wVar.i = 1;
                    if (((a90) ycdVar).collect(inuVar, f1wVar) == vo6Var9) {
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
                if (continuation instanceof h1w) {
                    h1wVar = (h1w) continuation;
                    int i19 = h1wVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        h1wVar.i = i19 - Level.ALL_INT;
                    } else {
                        h1wVar = new h1w(this, continuation);
                    }
                } else {
                    h1wVar = new h1w(this, continuation);
                }
                Object obj10 = h1wVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = h1wVar.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    inu inuVar2 = new inu(addVar, (byte) 12);
                    h1wVar.i = 1;
                    if (((vpn) ycdVar).collect(inuVar2, h1wVar) == vo6Var10) {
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
                if (continuation instanceof z3x) {
                    z3xVar = (z3x) continuation;
                    int i21 = z3xVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        z3xVar.i = i21 - Level.ALL_INT;
                    } else {
                        z3xVar = new z3x(this, continuation);
                    }
                } else {
                    z3xVar = new z3x(this, continuation);
                }
                Object obj11 = z3xVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = z3xVar.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    inu inuVar3 = new inu(addVar, (byte) 18);
                    z3xVar.i = 1;
                    if (((nrv) ycdVar).collect(inuVar3, z3xVar) == vo6Var11) {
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
                if (continuation instanceof u8z) {
                    u8zVar = (u8z) continuation;
                    int i23 = u8zVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        u8zVar.i = i23 - Level.ALL_INT;
                    } else {
                        u8zVar = new u8z(this, continuation);
                    }
                } else {
                    u8zVar = new u8z(this, continuation);
                }
                Object obj12 = u8zVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = u8zVar.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    inu inuVar4 = new inu(addVar, b2);
                    u8zVar.i = 1;
                    if (((atu) ycdVar).collect(inuVar4, u8zVar) == vo6Var12) {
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
                if (continuation instanceof h9z) {
                    h9zVar = (h9z) continuation;
                    int i25 = h9zVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        h9zVar.i = i25 - Level.ALL_INT;
                    } else {
                        h9zVar = new h9z(this, continuation);
                    }
                } else {
                    h9zVar = new h9z(this, continuation);
                }
                Object obj13 = h9zVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = h9zVar.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    a9z a9zVar = new a9z(addVar, b3);
                    h9zVar.i = 1;
                    if (m4w.m((m4w) ycdVar, a9zVar, h9zVar) == vo6Var13) {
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
                if (continuation instanceof knz) {
                    knzVar = (knz) continuation;
                    int i27 = knzVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        knzVar.i = i27 - Level.ALL_INT;
                    } else {
                        knzVar = new knz(this, continuation);
                    }
                } else {
                    knzVar = new knz(this, continuation);
                }
                Object obj14 = knzVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = knzVar.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    a9z a9zVar2 = new a9z(addVar, (byte) 9);
                    knzVar.i = 1;
                    if (((jnu) ycdVar).collect(a9zVar2, knzVar) == vo6Var14) {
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
                if (continuation instanceof onz) {
                    onzVar = (onz) continuation;
                    int i29 = onzVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        onzVar.i = i29 - Level.ALL_INT;
                    } else {
                        onzVar = new onz(this, continuation);
                    }
                } else {
                    onzVar = new onz(this, continuation);
                }
                Object obj15 = onzVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = onzVar.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    a9z a9zVar3 = new a9z(addVar, b4);
                    onzVar.i = 1;
                    if (((jnu) ycdVar).collect(a9zVar3, onzVar) == vo6Var15) {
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
                if (continuation instanceof yuz) {
                    yuzVar = (yuz) continuation;
                    int i31 = yuzVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        yuzVar.i = i31 - Level.ALL_INT;
                    } else {
                        yuzVar = new yuz(this, continuation);
                    }
                } else {
                    yuzVar = new yuz(this, continuation);
                }
                Object obj16 = yuzVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = yuzVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    a9z a9zVar4 = new a9z(addVar, b5);
                    yuzVar.i = 1;
                    if (((t23) ycdVar).collect(a9zVar4, yuzVar) == vo6Var16) {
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
                if (continuation instanceof dvz) {
                    dvzVar = (dvz) continuation;
                    int i33 = dvzVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        dvzVar.i = i33 - Level.ALL_INT;
                    } else {
                        dvzVar = new dvz(this, continuation);
                    }
                } else {
                    dvzVar = new dvz(this, continuation);
                }
                Object obj17 = dvzVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = dvzVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    a9z a9zVar5 = new a9z(addVar, b6);
                    dvzVar.i = 1;
                    if (((vpn) ycdVar).collect(a9zVar5, dvzVar) == vo6Var17) {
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
                if (continuation instanceof z400) {
                    z400Var = (z400) continuation;
                    int i35 = z400Var.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        z400Var.i = i35 - Level.ALL_INT;
                    } else {
                        z400Var = new z400(this, continuation);
                    }
                } else {
                    z400Var = new z400(this, continuation);
                }
                Object obj18 = z400Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = z400Var.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    a9z a9zVar6 = new a9z(addVar, (byte) 25);
                    z400Var.i = 1;
                    if (((jnu) ycdVar).collect(a9zVar6, z400Var) == vo6Var18) {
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
                if (continuation instanceof g500) {
                    g500Var = (g500) continuation;
                    int i37 = g500Var.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        g500Var.i = i37 - Level.ALL_INT;
                    } else {
                        g500Var = new g500(this, continuation);
                    }
                } else {
                    g500Var = new g500(this, continuation);
                }
                Object obj19 = g500Var.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = g500Var.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    a9z a9zVar7 = new a9z(addVar, (byte) 28);
                    g500Var.i = 1;
                    if (((jnu) ycdVar).collect(a9zVar7, g500Var) == vo6Var19) {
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
                if (continuation instanceof s800) {
                    s800Var = (s800) continuation;
                    int i39 = s800Var.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        s800Var.i = i39 - Level.ALL_INT;
                    } else {
                        s800Var = new s800(this, continuation);
                    }
                } else {
                    s800Var = new s800(this, continuation);
                }
                Object obj20 = s800Var.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = s800Var.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    m500 m500Var = new m500(addVar, (byte) 3);
                    s800Var.i = 1;
                    if (((jnu) ycdVar).collect(m500Var, s800Var) == vo6Var20) {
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
                if (continuation instanceof y800) {
                    y800Var = (y800) continuation;
                    int i41 = y800Var.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        y800Var.i = i41 - Level.ALL_INT;
                    } else {
                        y800Var = new y800(this, continuation);
                    }
                } else {
                    y800Var = new y800(this, continuation);
                }
                Object obj21 = y800Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = y800Var.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    m500 m500Var2 = new m500(addVar, (byte) 5);
                    y800Var.i = 1;
                    if (((vpn) ycdVar).collect(m500Var2, y800Var) == vo6Var21) {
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
                if (continuation instanceof yk00) {
                    yk00Var = (yk00) continuation;
                    int i43 = yk00Var.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        yk00Var.i = i43 - Level.ALL_INT;
                    } else {
                        yk00Var = new yk00(this, continuation);
                    }
                } else {
                    yk00Var = new yk00(this, continuation);
                }
                Object obj22 = yk00Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = yk00Var.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    m500 m500Var3 = new m500(addVar, (byte) 8);
                    yk00Var.i = 1;
                    if (((jnu) ycdVar).collect(m500Var3, yk00Var) == vo6Var22) {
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
                if (continuation instanceof p110) {
                    p110Var = (p110) continuation;
                    int i45 = p110Var.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        p110Var.i = i45 - Level.ALL_INT;
                    } else {
                        p110Var = new p110(this, continuation);
                    }
                } else {
                    p110Var = new p110(this, continuation);
                }
                Object obj23 = p110Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = p110Var.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    m500 m500Var4 = new m500(addVar, (byte) 10);
                    p110Var.i = 1;
                    if (((ced) ycdVar).collect(m500Var4, p110Var) == vo6Var23) {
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
            default:
                if (continuation instanceof m120) {
                    m120Var = (m120) continuation;
                    int i47 = m120Var.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        m120Var.i = i47 - Level.ALL_INT;
                    } else {
                        m120Var = new m120(this, continuation);
                    }
                } else {
                    m120Var = new m120(this, continuation);
                }
                Object obj24 = m120Var.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = m120Var.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    m500 m500Var5 = new m500(addVar, (byte) 26);
                    m120Var.i = 1;
                    if (((dbe) ycdVar).collect(m500Var5, m120Var) == vo6Var24) {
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
        }
    }
}
