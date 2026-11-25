package defpackage;

import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s4j implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s4j(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x0237  */
    /* JADX WARN: Code duplicated, block: B:153:0x027a  */
    /* JADX WARN: Code duplicated, block: B:169:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:185:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:201:0x0341  */
    /* JADX WARN: Code duplicated, block: B:217:0x0382  */
    /* JADX WARN: Code duplicated, block: B:233:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:249:0x0404  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:265:0x0447  */
    /* JADX WARN: Code duplicated, block: B:281:0x0491  */
    /* JADX WARN: Code duplicated, block: B:297:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:313:0x051f  */
    /* JADX WARN: Code duplicated, block: B:329:0x0562  */
    /* JADX WARN: Code duplicated, block: B:345:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:361:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:377:0x0628  */
    /* JADX WARN: Code duplicated, block: B:393:0x066a  */
    /* JADX WARN: Code duplicated, block: B:409:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:425:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:441:0x072f  */
    /* JADX WARN: Code duplicated, block: B:457:0x0770  */
    /* JADX WARN: Code duplicated, block: B:473:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:73:0x012f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0172  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        q4j q4jVar;
        axj axjVar;
        ozj ozjVar;
        w3k w3kVar;
        e6k e6kVar;
        h6k h6kVar;
        vck vckVar;
        hhk hhkVar;
        l5l l5lVar;
        ejl ejlVar;
        pql pqlVar;
        l1m l1mVar;
        n5m n5mVar;
        f6m f6mVar;
        g6m g6mVar;
        j6m j6mVar;
        p6m p6mVar;
        pbm pbmVar;
        xgm xgmVar;
        amm ammVar;
        emm emmVar;
        jmm jmmVar;
        zmm zmmVar;
        onm onmVar;
        xnm xnmVar;
        cum cumVar;
        ymn ymnVar;
        rpn rpnVar;
        zyn zynVar;
        hzn hznVar;
        byte b = this.b;
        byte b2 = 25;
        byte b3 = HttpConstants.CR;
        byte b4 = 20;
        byte b5 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Continuation continuation2 = null;
        switch (b) {
            case 0:
                if (continuation instanceof q4j) {
                    q4jVar = (q4j) continuation;
                    int i = q4jVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        q4jVar.i = i - Level.ALL_INT;
                    } else {
                        q4jVar = new q4j(this, continuation);
                    }
                } else {
                    q4jVar = new q4j(this, continuation);
                }
                Object obj3 = q4jVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = q4jVar.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    tcb tcbVar = new tcb(addVar, (kvf) obj, (byte) 26);
                    q4jVar.i = 1;
                    if (((nw3) obj2).collect(tcbVar, q4jVar) == vo6Var) {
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
                if (continuation instanceof axj) {
                    axjVar = (axj) continuation;
                    int i3 = axjVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        axjVar.i = i3 - Level.ALL_INT;
                    } else {
                        axjVar = new axj(this, continuation);
                    }
                } else {
                    axjVar = new axj(this, continuation);
                }
                Object obj4 = axjVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = axjVar.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    tcb tcbVar2 = new tcb(addVar, (gxj) obj, (byte) 27);
                    axjVar.i = 1;
                    if (((ycd) obj2).collect(tcbVar2, axjVar) == vo6Var2) {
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
                if (continuation instanceof ozj) {
                    ozjVar = (ozj) continuation;
                    int i5 = ozjVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        ozjVar.i = i5 - Level.ALL_INT;
                    } else {
                        ozjVar = new ozj(this, continuation);
                    }
                } else {
                    ozjVar = new ozj(this, continuation);
                }
                Object obj5 = ozjVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = ozjVar.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    qzj qzjVar = new qzj(addVar, (Resources) obj, (byte) 0);
                    ozjVar.i = 1;
                    if (((t23) obj2).collect(qzjVar, ozjVar) == vo6Var3) {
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
                if (continuation instanceof w3k) {
                    w3kVar = (w3k) continuation;
                    int i7 = w3kVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        w3kVar.i = i7 - Level.ALL_INT;
                    } else {
                        w3kVar = new w3k(this, continuation);
                    }
                } else {
                    w3kVar = new w3k(this, continuation);
                }
                Object obj6 = w3kVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = w3kVar.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    tcb tcbVar3 = new tcb(addVar, (g4k) obj, (byte) 28);
                    w3kVar.i = 1;
                    if (((w8b) obj2).collect(tcbVar3, w3kVar) == vo6Var4) {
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
                if (continuation instanceof e6k) {
                    e6kVar = (e6k) continuation;
                    int i9 = e6kVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        e6kVar.i = i9 - Level.ALL_INT;
                    } else {
                        e6kVar = new e6k(this, continuation);
                    }
                } else {
                    e6kVar = new e6k(this, continuation);
                }
                Object obj7 = e6kVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = e6kVar.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    g6k g6kVar = new g6k(addVar, (j) obj, (byte) 0);
                    e6kVar.i = 1;
                    if (((gv6) obj2).collect(g6kVar, e6kVar) == vo6Var5) {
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
                if (continuation instanceof h6k) {
                    h6kVar = (h6k) continuation;
                    int i11 = h6kVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        h6kVar.i = i11 - Level.ALL_INT;
                    } else {
                        h6kVar = new h6k(this, continuation);
                    }
                } else {
                    h6kVar = new h6k(this, continuation);
                }
                Object obj8 = h6kVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = h6kVar.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    g6k g6kVar2 = new g6k(addVar, (j) obj, (byte) 1);
                    h6kVar.i = 1;
                    if (((ycd) obj2).collect(g6kVar2, h6kVar) == vo6Var6) {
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
                if (continuation instanceof vck) {
                    vckVar = (vck) continuation;
                    int i13 = vckVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        vckVar.i = i13 - Level.ALL_INT;
                    } else {
                        vckVar = new vck(this, continuation);
                    }
                } else {
                    vckVar = new vck(this, continuation);
                }
                Object obj9 = vckVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = vckVar.i;
                if (i14 == 0) {
                    hzg.W(obj9);
                    ybk ybkVar = new ybk((Object) addVar, obj, (byte) 4);
                    vckVar.i = 1;
                    if (((vpn) obj2).collect(ybkVar, vckVar) == vo6Var7) {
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
                if (continuation instanceof hhk) {
                    hhkVar = (hhk) continuation;
                    int i15 = hhkVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        hhkVar.i = i15 - Level.ALL_INT;
                    } else {
                        hhkVar = new hhk(this, continuation);
                    }
                } else {
                    hhkVar = new hhk(this, continuation);
                }
                Object obj10 = hhkVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = hhkVar.i;
                if (i16 == 0) {
                    hzg.W(obj10);
                    ybk ybkVar2 = new ybk((Object) addVar, obj, (byte) 5);
                    hhkVar.i = 1;
                    if (((nfd) obj2).collect(ybkVar2, hhkVar) == vo6Var8) {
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
                if (continuation instanceof l5l) {
                    l5lVar = (l5l) continuation;
                    int i17 = l5lVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        l5lVar.i = i17 - Level.ALL_INT;
                    } else {
                        l5lVar = new l5l(this, continuation);
                    }
                } else {
                    l5lVar = new l5l(this, continuation);
                }
                Object obj11 = l5lVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = l5lVar.i;
                if (i18 == 0) {
                    hzg.W(obj11);
                    m1j m1jVar = new m1j(addVar, (q5l) obj, b2);
                    l5lVar.i = 1;
                    if (((ycd) obj2).collect(m1jVar, l5lVar) == vo6Var9) {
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
                if (continuation instanceof ejl) {
                    ejlVar = (ejl) continuation;
                    int i19 = ejlVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        ejlVar.i = i19 - Level.ALL_INT;
                    } else {
                        ejlVar = new ejl(this, continuation);
                    }
                } else {
                    ejlVar = new ejl(this, continuation);
                }
                Object obj12 = ejlVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = ejlVar.i;
                if (i20 == 0) {
                    hzg.W(obj12);
                    m1j m1jVar2 = new m1j(addVar, (pv5) obj, (byte) 29);
                    ejlVar.i = 1;
                    if (((e6x) obj2).collect(m1jVar2, ejlVar) == vo6Var10) {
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
                if (continuation instanceof pql) {
                    pqlVar = (pql) continuation;
                    int i21 = pqlVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        pqlVar.i = i21 - Level.ALL_INT;
                    } else {
                        pqlVar = new pql(this, continuation);
                    }
                } else {
                    pqlVar = new pql(this, continuation);
                }
                Object obj13 = pqlVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = pqlVar.i;
                if (i22 == 0) {
                    hzg.W(obj13);
                    ybk ybkVar3 = new ybk((Object) addVar, obj, (byte) 8);
                    pqlVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar3, pqlVar) == vo6Var11) {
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
                if (continuation instanceof l1m) {
                    l1mVar = (l1m) continuation;
                    int i23 = l1mVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        l1mVar.i = i23 - Level.ALL_INT;
                    } else {
                        l1mVar = new l1m(this, continuation);
                    }
                } else {
                    l1mVar = new l1m(this, continuation);
                }
                Object obj14 = l1mVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = l1mVar.i;
                if (i24 == 0) {
                    hzg.W(obj14);
                    ycd[] ycdVarArr = (ycd[]) obj2;
                    bw2 bw2Var = new bw2(ycdVarArr, (byte) 22);
                    fo7 fo7Var = new fo7(continuation2, (n1m) obj, (byte) 7);
                    l1mVar.i = 1;
                    if (ln1.H(addVar, fo7Var, l1mVar, bw2Var, ycdVarArr) == vo6Var12) {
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
                if (continuation instanceof n5m) {
                    n5mVar = (n5m) continuation;
                    int i25 = n5mVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        n5mVar.i = i25 - Level.ALL_INT;
                    } else {
                        n5mVar = new n5m(this, continuation);
                    }
                } else {
                    n5mVar = new n5m(this, continuation);
                }
                Object obj15 = n5mVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = n5mVar.i;
                if (i26 == 0) {
                    hzg.W(obj15);
                    ybk ybkVar4 = new ybk((Object) addVar, obj, (byte) 9);
                    n5mVar.i = 1;
                    if (((e1s) obj2).b.collect(ybkVar4, n5mVar) == vo6Var13) {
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
                if (continuation instanceof f6m) {
                    f6mVar = (f6m) continuation;
                    int i27 = f6mVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        f6mVar.i = i27 - Level.ALL_INT;
                    } else {
                        f6mVar = new f6m(this, continuation);
                    }
                } else {
                    f6mVar = new f6m(this, continuation);
                }
                Object obj16 = f6mVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = f6mVar.i;
                if (i28 == 0) {
                    hzg.W(obj16);
                    ycd[] ycdVarArr2 = (ycd[]) obj2;
                    bw2 bw2Var2 = new bw2(ycdVarArr2, (byte) 23);
                    k1g k1gVar = new k1g(continuation2, obj, (byte) 10);
                    f6mVar.i = 1;
                    if (ln1.H(addVar, k1gVar, f6mVar, bw2Var2, ycdVarArr2) == vo6Var14) {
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
                if (continuation instanceof g6m) {
                    g6mVar = (g6m) continuation;
                    int i29 = g6mVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        g6mVar.i = i29 - Level.ALL_INT;
                    } else {
                        g6mVar = new g6m(this, continuation);
                    }
                } else {
                    g6mVar = new g6m(this, continuation);
                }
                Object obj17 = g6mVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = g6mVar.i;
                if (i30 == 0) {
                    hzg.W(obj17);
                    i6m i6mVar = new i6m(addVar, (s6m) obj, (byte) 0);
                    g6mVar.i = 1;
                    if (((e1s) obj2).b.collect(i6mVar, g6mVar) == vo6Var15) {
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
                if (continuation instanceof j6m) {
                    j6mVar = (j6m) continuation;
                    int i31 = j6mVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        j6mVar.i = i31 - Level.ALL_INT;
                    } else {
                        j6mVar = new j6m(this, continuation);
                    }
                } else {
                    j6mVar = new j6m(this, continuation);
                }
                Object obj18 = j6mVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = j6mVar.i;
                if (i32 == 0) {
                    hzg.W(obj18);
                    i6m i6mVar2 = new i6m(addVar, (s6m) obj, (byte) 1);
                    j6mVar.i = 1;
                    if (((hh4) obj2).collect(i6mVar2, j6mVar) == vo6Var16) {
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
                if (continuation instanceof p6m) {
                    p6mVar = (p6m) continuation;
                    int i33 = p6mVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        p6mVar.i = i33 - Level.ALL_INT;
                    } else {
                        p6mVar = new p6m(this, continuation);
                    }
                } else {
                    p6mVar = new p6m(this, continuation);
                }
                Object obj19 = p6mVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = p6mVar.i;
                if (i34 == 0) {
                    hzg.W(obj19);
                    mnl mnlVar = new mnl(addVar, (s6m) obj, b3);
                    p6mVar.i = 1;
                    if (((ycd) obj2).collect(mnlVar, p6mVar) == vo6Var17) {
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
                if (continuation instanceof pbm) {
                    pbmVar = (pbm) continuation;
                    int i35 = pbmVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        pbmVar.i = i35 - Level.ALL_INT;
                    } else {
                        pbmVar = new pbm(this, continuation);
                    }
                } else {
                    pbmVar = new pbm(this, continuation);
                }
                Object obj20 = pbmVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = pbmVar.i;
                if (i36 == 0) {
                    hzg.W(obj20);
                    mnl mnlVar2 = new mnl(addVar, (tbm) obj, b2);
                    pbmVar.i = 1;
                    if (((vz2) obj2).collect(mnlVar2, pbmVar) == vo6Var18) {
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
                if (continuation instanceof xgm) {
                    xgmVar = (xgm) continuation;
                    int i37 = xgmVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        xgmVar.i = i37 - Level.ALL_INT;
                    } else {
                        xgmVar = new xgm(this, continuation);
                    }
                } else {
                    xgmVar = new xgm(this, continuation);
                }
                Object obj21 = xgmVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = xgmVar.i;
                if (i38 == 0) {
                    hzg.W(obj21);
                    ybk ybkVar5 = new ybk((Object) addVar, obj, (byte) 11);
                    xgmVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar5, xgmVar) == vo6Var19) {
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
                if (continuation instanceof amm) {
                    ammVar = (amm) continuation;
                    int i39 = ammVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        ammVar.i = i39 - Level.ALL_INT;
                    } else {
                        ammVar = new amm(this, continuation);
                    }
                } else {
                    ammVar = new amm(this, continuation);
                }
                Object obj22 = ammVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = ammVar.i;
                if (i40 == 0) {
                    hzg.W(obj22);
                    ybk ybkVar6 = new ybk(addVar, (ks) obj, b3);
                    ammVar.i = 1;
                    if (((cgu) obj2).collect(ybkVar6, ammVar) == vo6Var20) {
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
                if (continuation instanceof emm) {
                    emmVar = (emm) continuation;
                    int i41 = emmVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        emmVar.i = i41 - Level.ALL_INT;
                    } else {
                        emmVar = new emm(this, continuation);
                    }
                } else {
                    emmVar = new emm(this, continuation);
                }
                Object obj23 = emmVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = emmVar.i;
                if (i42 == 0) {
                    hzg.W(obj23);
                    ybk ybkVar7 = new ybk((Object) addVar, obj, (byte) 14);
                    emmVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar7, emmVar) == vo6Var21) {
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
                if (continuation instanceof jmm) {
                    jmmVar = (jmm) continuation;
                    int i43 = jmmVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        jmmVar.i = i43 - Level.ALL_INT;
                    } else {
                        jmmVar = new jmm(this, continuation);
                    }
                } else {
                    jmmVar = new jmm(this, continuation);
                }
                Object obj24 = jmmVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = jmmVar.i;
                if (i44 == 0) {
                    hzg.W(obj24);
                    ybk ybkVar8 = new ybk((Object) addVar, obj, (byte) 15);
                    jmmVar.i = 1;
                    if (((ubk) obj2).collect(ybkVar8, jmmVar) == vo6Var22) {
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
                if (continuation instanceof zmm) {
                    zmmVar = (zmm) continuation;
                    int i45 = zmmVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        zmmVar.i = i45 - Level.ALL_INT;
                    } else {
                        zmmVar = new zmm(this, continuation);
                    }
                } else {
                    zmmVar = new zmm(this, continuation);
                }
                Object obj25 = zmmVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = zmmVar.i;
                if (i46 == 0) {
                    hzg.W(obj25);
                    ybk ybkVar9 = new ybk((Object) addVar, obj, (byte) 16);
                    zmmVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar9, zmmVar) == vo6Var23) {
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
                if (continuation instanceof onm) {
                    onmVar = (onm) continuation;
                    int i47 = onmVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        onmVar.i = i47 - Level.ALL_INT;
                    } else {
                        onmVar = new onm(this, continuation);
                    }
                } else {
                    onmVar = new onm(this, continuation);
                }
                Object obj26 = onmVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = onmVar.i;
                if (i48 == 0) {
                    hzg.W(obj26);
                    jcm jcmVar = new jcm(addVar, (qnm) obj);
                    onmVar.i = 1;
                    if (((dk9) obj2).collect(jcmVar, onmVar) == vo6Var24) {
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
                if (continuation instanceof xnm) {
                    xnmVar = (xnm) continuation;
                    int i49 = xnmVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        xnmVar.i = i49 - Level.ALL_INT;
                    } else {
                        xnmVar = new xnm(this, continuation);
                    }
                } else {
                    xnmVar = new xnm(this, continuation);
                }
                Object obj27 = xnmVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = xnmVar.i;
                if (i50 == 0) {
                    hzg.W(obj27);
                    znm znmVar = new znm(addVar, (dom) obj, b5);
                    xnmVar.i = 1;
                    if (((ycd) obj2).collect(znmVar, xnmVar) == vo6Var25) {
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
                if (continuation instanceof cum) {
                    cumVar = (cum) continuation;
                    int i51 = cumVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        cumVar.i = i51 - Level.ALL_INT;
                    } else {
                        cumVar = new cum(this, continuation);
                    }
                } else {
                    cumVar = new cum(this, continuation);
                }
                Object obj28 = cumVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = cumVar.i;
                if (i52 == 0) {
                    hzg.W(obj28);
                    ybk ybkVar10 = new ybk((Object) addVar, obj, (byte) 17);
                    cumVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar10, cumVar) == vo6Var26) {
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
                if (continuation instanceof ymn) {
                    ymnVar = (ymn) continuation;
                    int i53 = ymnVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        ymnVar.i = i53 - Level.ALL_INT;
                    } else {
                        ymnVar = new ymn(this, continuation);
                    }
                } else {
                    ymnVar = new ymn(this, continuation);
                }
                Object obj29 = ymnVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = ymnVar.i;
                if (i54 == 0) {
                    hzg.W(obj29);
                    ybk ybkVar11 = new ybk((Object) addVar, obj, (byte) 18);
                    ymnVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar11, ymnVar) == vo6Var27) {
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
                if (continuation instanceof rpn) {
                    rpnVar = (rpn) continuation;
                    int i55 = rpnVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        rpnVar.i = i55 - Level.ALL_INT;
                    } else {
                        rpnVar = new rpn(this, continuation);
                    }
                } else {
                    rpnVar = new rpn(this, continuation);
                }
                Object obj30 = rpnVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = rpnVar.i;
                if (i56 == 0) {
                    hzg.W(obj30);
                    ybk ybkVar12 = new ybk((Object) addVar, obj, (byte) 19);
                    rpnVar.i = 1;
                    if (((e6x) obj2).collect(ybkVar12, rpnVar) == vo6Var28) {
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
                if (continuation instanceof zyn) {
                    zynVar = (zyn) continuation;
                    int i57 = zynVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        zynVar.i = i57 - Level.ALL_INT;
                    } else {
                        zynVar = new zyn(this, continuation);
                    }
                } else {
                    zynVar = new zyn(this, continuation);
                }
                Object obj31 = zynVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = zynVar.i;
                if (i58 == 0) {
                    hzg.W(obj31);
                    ybk ybkVar13 = new ybk(addVar, (gzn) obj, b4);
                    zynVar.i = 1;
                    if (((oh4) obj2).collect(ybkVar13, zynVar) == vo6Var29) {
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
                if (continuation instanceof hzn) {
                    hznVar = (hzn) continuation;
                    int i59 = hznVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        hznVar.i = i59 - Level.ALL_INT;
                    } else {
                        hznVar = new hzn(this, continuation);
                    }
                } else {
                    hznVar = new hzn(this, continuation);
                }
                Object obj32 = hznVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = hznVar.i;
                if (i60 == 0) {
                    hzg.W(obj32);
                    znm znmVar2 = new znm(addVar, (dgn) obj, b4);
                    hznVar.i = 1;
                    if (((x220) obj2).collect(znmVar2, hznVar) == vo6Var30) {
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
