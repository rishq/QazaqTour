package defpackage;

import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.parks.b;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d1o implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d1o(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:126:0x0213  */
    /* JADX WARN: Code duplicated, block: B:142:0x0254  */
    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0296  */
    /* JADX WARN: Code duplicated, block: B:174:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:190:0x0319  */
    /* JADX WARN: Code duplicated, block: B:206:0x035a  */
    /* JADX WARN: Code duplicated, block: B:222:0x039b  */
    /* JADX WARN: Code duplicated, block: B:238:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:254:0x041d  */
    /* JADX WARN: Code duplicated, block: B:270:0x045e  */
    /* JADX WARN: Code duplicated, block: B:286:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:302:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:318:0x0523  */
    /* JADX WARN: Code duplicated, block: B:334:0x0566  */
    /* JADX WARN: Code duplicated, block: B:350:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:366:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:382:0x062d  */
    /* JADX WARN: Code duplicated, block: B:398:0x066f  */
    /* JADX WARN: Code duplicated, block: B:414:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:430:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:446:0x073d  */
    /* JADX WARN: Code duplicated, block: B:462:0x0780  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x0109  */
    /* JADX WARN: Code duplicated, block: B:78:0x014c  */
    /* JADX WARN: Code duplicated, block: B:94:0x018f  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        b1o b1oVar;
        yco ycoVar;
        wno wnoVar;
        zno znoVar;
        doo dooVar;
        yoo yooVar;
        tvo tvoVar;
        xvo xvoVar;
        g6p g6pVar;
        h7p h7pVar;
        qbp qbpVar;
        wbp wbpVar;
        wdp wdpVar;
        xjp xjpVar;
        jmp jmpVar;
        zpp zppVar;
        tsp tspVar;
        kkq kkqVar;
        n7s n7sVar;
        x8s x8sVar;
        z8s z8sVar;
        bas basVar;
        o9s o9sVar;
        pes pesVar;
        kgs kgsVar;
        h4t h4tVar;
        mst mstVar;
        bmu bmuVar;
        ksu ksuVar;
        byte b = this.b;
        byte b2 = 0;
        byte b3 = 24;
        byte b4 = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        Continuation continuation2 = null;
        byte b5 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof b1o) {
                    b1oVar = (b1o) continuation;
                    int i = b1oVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        b1oVar.i = i - Level.ALL_INT;
                    } else {
                        b1oVar = new b1o(this, continuation);
                    }
                } else {
                    b1oVar = new b1o(this, continuation);
                }
                Object obj3 = b1oVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = b1oVar.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    ybk ybkVar = new ybk((Object) addVar, obj, (byte) 21);
                    b1oVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar, b1oVar) == vo6Var) {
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
                if (continuation instanceof yco) {
                    ycoVar = (yco) continuation;
                    int i3 = ycoVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        ycoVar.i = i3 - Level.ALL_INT;
                    } else {
                        ycoVar = new yco(this, continuation);
                    }
                } else {
                    ycoVar = new yco(this, continuation);
                }
                Object obj4 = ycoVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = ycoVar.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    znm znmVar = new znm(addVar, (cdo) obj, (byte) 22);
                    ycoVar.i = 1;
                    if (((gv6) obj2).collect(znmVar, ycoVar) == vo6Var2) {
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
                if (continuation instanceof wno) {
                    wnoVar = (wno) continuation;
                    int i5 = wnoVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        wnoVar.i = i5 - Level.ALL_INT;
                    } else {
                        wnoVar = new wno(this, continuation);
                    }
                } else {
                    wnoVar = new wno(this, continuation);
                }
                Object obj5 = wnoVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = wnoVar.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    yno ynoVar = new yno(addVar, (ipo) obj, b2);
                    wnoVar.i = 1;
                    if (((g1s) obj2).b.collect(ynoVar, wnoVar) == vo6Var3) {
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
                if (continuation instanceof zno) {
                    znoVar = (zno) continuation;
                    int i7 = znoVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        znoVar.i = i7 - Level.ALL_INT;
                    } else {
                        znoVar = new zno(this, continuation);
                    }
                } else {
                    znoVar = new zno(this, continuation);
                }
                Object obj6 = znoVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = znoVar.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    k1a k1aVar = new k1a(addVar, (tfg) obj);
                    znoVar.i = 1;
                    if (((e1s) obj2).b.collect(k1aVar, znoVar) == vo6Var4) {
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
                if (continuation instanceof doo) {
                    dooVar = (doo) continuation;
                    int i9 = dooVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        dooVar.i = i9 - Level.ALL_INT;
                    } else {
                        dooVar = new doo(this, continuation);
                    }
                } else {
                    dooVar = new doo(this, continuation);
                }
                Object obj7 = dooVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = dooVar.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    ycd[] ycdVarArr = (ycd[]) obj2;
                    bw2 bw2Var = new bw2(ycdVarArr, b3);
                    k1g k1gVar = new k1g(continuation2, obj, (byte) 17);
                    dooVar.i = 1;
                    if (ln1.H(addVar, k1gVar, dooVar, bw2Var, ycdVarArr) == vo6Var5) {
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
                if (continuation instanceof yoo) {
                    yooVar = (yoo) continuation;
                    int i11 = yooVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        yooVar.i = i11 - Level.ALL_INT;
                    } else {
                        yooVar = new yoo(this, continuation);
                    }
                } else {
                    yooVar = new yoo(this, continuation);
                }
                Object obj8 = yooVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = yooVar.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    yno ynoVar2 = new yno(addVar, (ipo) obj, (byte) 3);
                    yooVar.i = 1;
                    if (((t23) obj2).collect(ynoVar2, yooVar) == vo6Var6) {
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
                if (continuation instanceof tvo) {
                    tvoVar = (tvo) continuation;
                    int i13 = tvoVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        tvoVar.i = i13 - Level.ALL_INT;
                    } else {
                        tvoVar = new tvo(this, continuation);
                    }
                } else {
                    tvoVar = new tvo(this, continuation);
                }
                Object obj9 = tvoVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = tvoVar.i;
                if (i14 == 0) {
                    hzg.W(obj9);
                    ybk ybkVar2 = new ybk(addVar, (vuo) obj, b3);
                    tvoVar.i = 1;
                    if (((cgu) obj2).collect(ybkVar2, tvoVar) == vo6Var7) {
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
                if (continuation instanceof xvo) {
                    xvoVar = (xvo) continuation;
                    int i15 = xvoVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        xvoVar.i = i15 - Level.ALL_INT;
                    } else {
                        xvoVar = new xvo(this, continuation);
                    }
                } else {
                    xvoVar = new xvo(this, continuation);
                }
                Object obj10 = xvoVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = xvoVar.i;
                if (i16 == 0) {
                    hzg.W(obj10);
                    ybk ybkVar3 = new ybk((Object) addVar, obj, (byte) 25);
                    xvoVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar3, xvoVar) == vo6Var8) {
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
                if (continuation instanceof g6p) {
                    g6pVar = (g6p) continuation;
                    int i17 = g6pVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        g6pVar.i = i17 - Level.ALL_INT;
                    } else {
                        g6pVar = new g6p(this, continuation);
                    }
                } else {
                    g6pVar = new g6p(this, continuation);
                }
                Object obj11 = g6pVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = g6pVar.i;
                if (i18 == 0) {
                    hzg.W(obj11);
                    ybk ybkVar4 = new ybk((Object) addVar, obj, (byte) 27);
                    g6pVar.i = 1;
                    if (((vpn) obj2).collect(ybkVar4, g6pVar) == vo6Var9) {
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
                if (continuation instanceof h7p) {
                    h7pVar = (h7p) continuation;
                    int i19 = h7pVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        h7pVar.i = i19 - Level.ALL_INT;
                    } else {
                        h7pVar = new h7p(this, continuation);
                    }
                } else {
                    h7pVar = new h7p(this, continuation);
                }
                Object obj12 = h7pVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = h7pVar.i;
                if (i20 == 0) {
                    hzg.W(obj12);
                    ybk ybkVar5 = new ybk((Object) addVar, obj, (byte) 28);
                    h7pVar.i = 1;
                    if (((ycd) obj2).collect(ybkVar5, h7pVar) == vo6Var10) {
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
                if (continuation instanceof qbp) {
                    qbpVar = (qbp) continuation;
                    int i21 = qbpVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        qbpVar.i = i21 - Level.ALL_INT;
                    } else {
                        qbpVar = new qbp(this, continuation);
                    }
                } else {
                    qbpVar = new qbp(this, continuation);
                }
                Object obj13 = qbpVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = qbpVar.i;
                if (i22 == 0) {
                    hzg.W(obj13);
                    sbp sbpVar = new sbp(addVar, (ybp) obj, (byte) 0);
                    qbpVar.i = 1;
                    if (((rj4) obj2).collect(sbpVar, qbpVar) == vo6Var11) {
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
                if (continuation instanceof wbp) {
                    wbpVar = (wbp) continuation;
                    int i23 = wbpVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        wbpVar.i = i23 - Level.ALL_INT;
                    } else {
                        wbpVar = new wbp(this, continuation);
                    }
                } else {
                    wbpVar = new wbp(this, continuation);
                }
                Object obj14 = wbpVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = wbpVar.i;
                if (i24 == 0) {
                    hzg.W(obj14);
                    sbp sbpVar2 = new sbp(addVar, (ybp) obj, (byte) 1);
                    wbpVar.i = 1;
                    if (((dgd) obj2).collect(sbpVar2, wbpVar) == vo6Var12) {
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
                if (continuation instanceof wdp) {
                    wdpVar = (wdp) continuation;
                    int i25 = wdpVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        wdpVar.i = i25 - Level.ALL_INT;
                    } else {
                        wdpVar = new wdp(this, continuation);
                    }
                } else {
                    wdpVar = new wdp(this, continuation);
                }
                Object obj15 = wdpVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = wdpVar.i;
                if (i26 == 0) {
                    hzg.W(obj15);
                    ybk ybkVar6 = new ybk((Object) addVar, obj, (byte) 29);
                    wdpVar.i = 1;
                    if (((xdd) obj2).collect(ybkVar6, wdpVar) == vo6Var13) {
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
                if (continuation instanceof xjp) {
                    xjpVar = (xjp) continuation;
                    int i27 = xjpVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        xjpVar.i = i27 - Level.ALL_INT;
                    } else {
                        xjpVar = new xjp(this, continuation);
                    }
                } else {
                    xjpVar = new xjp(this, continuation);
                }
                Object obj16 = xjpVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = xjpVar.i;
                if (i28 == 0) {
                    hzg.W(obj16);
                    zjp zjpVar = new zjp(addVar, (k9p) obj, b2);
                    xjpVar.i = 1;
                    if (((nf) obj2).collect(zjpVar, xjpVar) == vo6Var14) {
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
                if (continuation instanceof jmp) {
                    jmpVar = (jmp) continuation;
                    int i29 = jmpVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        jmpVar.i = i29 - Level.ALL_INT;
                    } else {
                        jmpVar = new jmp(this, continuation);
                    }
                } else {
                    jmpVar = new jmp(this, continuation);
                }
                Object obj17 = jmpVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = jmpVar.i;
                if (i30 == 0) {
                    hzg.W(obj17);
                    zjp zjpVar2 = new zjp(addVar, (b) obj, b5);
                    jmpVar.i = 1;
                    if (((vz2) obj2).collect(zjpVar2, jmpVar) == vo6Var15) {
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
                if (continuation instanceof zpp) {
                    zppVar = (zpp) continuation;
                    int i31 = zppVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        zppVar.i = i31 - Level.ALL_INT;
                    } else {
                        zppVar = new zpp(this, continuation);
                    }
                } else {
                    zppVar = new zpp(this, continuation);
                }
                Object obj18 = zppVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = zppVar.i;
                if (i32 == 0) {
                    hzg.W(obj18);
                    zjp zjpVar3 = new zjp(addVar, (bqp) obj, b4);
                    zppVar.i = 1;
                    if (((ycd) obj2).collect(zjpVar3, zppVar) == vo6Var16) {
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
                if (continuation instanceof tsp) {
                    tspVar = (tsp) continuation;
                    int i33 = tspVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        tspVar.i = i33 - Level.ALL_INT;
                    } else {
                        tspVar = new tsp(this, continuation);
                    }
                } else {
                    tspVar = new tsp(this, continuation);
                }
                Object obj19 = tspVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = tspVar.i;
                if (i34 == 0) {
                    hzg.W(obj19);
                    jf8 jf8Var = new jf8(addVar, (String) obj, (byte) 2);
                    tspVar.i = 1;
                    if (((e6x) obj2).collect(jf8Var, tspVar) == vo6Var17) {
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
                if (continuation instanceof kkq) {
                    kkqVar = (kkq) continuation;
                    int i35 = kkqVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        kkqVar.i = i35 - Level.ALL_INT;
                    } else {
                        kkqVar = new kkq(this, continuation);
                    }
                } else {
                    kkqVar = new kkq(this, continuation);
                }
                Object obj20 = kkqVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = kkqVar.i;
                if (i36 == 0) {
                    hzg.W(obj20);
                    le6 le6Var = new le6(addVar, (ArrayList) obj, (byte) 2);
                    kkqVar.i = 1;
                    if (((ycd) obj2).collect(le6Var, kkqVar) == vo6Var18) {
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
                if (continuation instanceof n7s) {
                    n7sVar = (n7s) continuation;
                    int i37 = n7sVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        n7sVar.i = i37 - Level.ALL_INT;
                    } else {
                        n7sVar = new n7s(this, continuation);
                    }
                } else {
                    n7sVar = new n7s(this, continuation);
                }
                Object obj21 = n7sVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = n7sVar.i;
                if (i38 == 0) {
                    hzg.W(obj21);
                    zjp zjpVar4 = new zjp(addVar, (d7s) obj, (byte) 5);
                    n7sVar.i = 1;
                    if (((ycd) obj2).collect(zjpVar4, n7sVar) == vo6Var19) {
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
                if (continuation instanceof x8s) {
                    x8sVar = (x8s) continuation;
                    int i39 = x8sVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        x8sVar.i = i39 - Level.ALL_INT;
                    } else {
                        x8sVar = new x8s(this, continuation);
                    }
                } else {
                    x8sVar = new x8s(this, continuation);
                }
                Object obj22 = x8sVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = x8sVar.i;
                if (i40 == 0) {
                    hzg.W(obj22);
                    g2p g2pVar = new g2p(addVar, (els) obj, (byte) 1);
                    x8sVar.i = 1;
                    if (((ced) obj2).collect(g2pVar, x8sVar) == vo6Var20) {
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
                if (continuation instanceof z8s) {
                    z8sVar = (z8s) continuation;
                    int i41 = z8sVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        z8sVar.i = i41 - Level.ALL_INT;
                    } else {
                        z8sVar = new z8s(this, continuation);
                    }
                } else {
                    z8sVar = new z8s(this, continuation);
                }
                Object obj23 = z8sVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = z8sVar.i;
                if (i42 == 0) {
                    hzg.W(obj23);
                    zjp zjpVar5 = new zjp(addVar, (b9s) obj, (byte) 6);
                    z8sVar.i = 1;
                    if (((ycd) obj2).collect(zjpVar5, z8sVar) == vo6Var21) {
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
                if (continuation instanceof bas) {
                    basVar = (bas) continuation;
                    int i43 = basVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        basVar.i = i43 - Level.ALL_INT;
                    } else {
                        basVar = new bas(this, continuation);
                    }
                } else {
                    basVar = new bas(this, continuation);
                }
                Object obj24 = basVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = basVar.i;
                if (i44 == 0) {
                    hzg.W(obj24);
                    qzj qzjVar = new qzj(addVar, (Resources) obj, b4);
                    basVar.i = 1;
                    if (((c6x) obj2).collect(qzjVar, basVar) == vo6Var22) {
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
                if (continuation instanceof o9s) {
                    o9sVar = (o9s) continuation;
                    int i45 = o9sVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        o9sVar.i = i45 - Level.ALL_INT;
                    } else {
                        o9sVar = new o9s(this, continuation);
                    }
                } else {
                    o9sVar = new o9s(this, continuation);
                }
                Object obj25 = o9sVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = o9sVar.i;
                if (i46 == 0) {
                    hzg.W(obj25);
                    qzj qzjVar2 = new qzj(addVar, (Resources) obj, b5);
                    o9sVar.i = 1;
                    if (((ycd) obj2).collect(qzjVar2, o9sVar) == vo6Var23) {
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
                if (continuation instanceof pes) {
                    pesVar = (pes) continuation;
                    int i47 = pesVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        pesVar.i = i47 - Level.ALL_INT;
                    } else {
                        pesVar = new pes(this, continuation);
                    }
                } else {
                    pesVar = new pes(this, continuation);
                }
                Object obj26 = pesVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = pesVar.i;
                if (i48 == 0) {
                    hzg.W(obj26);
                    zjp zjpVar6 = new zjp(addVar, (dfs) obj, (byte) 8);
                    pesVar.i = 1;
                    if (((w8b) obj2).collect(zjpVar6, pesVar) == vo6Var24) {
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
                if (continuation instanceof kgs) {
                    kgsVar = (kgs) continuation;
                    int i49 = kgsVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        kgsVar.i = i49 - Level.ALL_INT;
                    } else {
                        kgsVar = new kgs(this, continuation);
                    }
                } else {
                    kgsVar = new kgs(this, continuation);
                }
                Object obj27 = kgsVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = kgsVar.i;
                if (i50 == 0) {
                    hzg.W(obj27);
                    zjp zjpVar7 = new zjp(addVar, (mgs) obj, (byte) 9);
                    kgsVar.i = 1;
                    if (((ycd) obj2).collect(zjpVar7, kgsVar) == vo6Var25) {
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
                if (continuation instanceof h4t) {
                    h4tVar = (h4t) continuation;
                    int i51 = h4tVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        h4tVar.i = i51 - Level.ALL_INT;
                    } else {
                        h4tVar = new h4t(this, continuation);
                    }
                } else {
                    h4tVar = new h4t(this, continuation);
                }
                Object obj28 = h4tVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = h4tVar.i;
                if (i52 == 0) {
                    hzg.W(obj28);
                    zjp zjpVar8 = new zjp(addVar, (k4t) obj, (byte) 11);
                    h4tVar.i = 1;
                    if (((dgd) obj2).collect(zjpVar8, h4tVar) == vo6Var26) {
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
                if (continuation instanceof mst) {
                    mstVar = (mst) continuation;
                    int i53 = mstVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        mstVar.i = i53 - Level.ALL_INT;
                    } else {
                        mstVar = new mst(this, continuation);
                    }
                } else {
                    mstVar = new mst(this, continuation);
                }
                Object obj29 = mstVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = mstVar.i;
                if (i54 == 0) {
                    hzg.W(obj29);
                    ycd[] ycdVarArr2 = (ycd[]) obj2;
                    bw2 bw2Var2 = new bw2(ycdVarArr2, (byte) 26);
                    k1g k1gVar2 = new k1g(continuation2, (nst) obj, b3);
                    mstVar.i = 1;
                    if (ln1.H(addVar, k1gVar2, mstVar, bw2Var2, ycdVarArr2) == vo6Var27) {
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
                if (continuation instanceof bmu) {
                    bmuVar = (bmu) continuation;
                    int i55 = bmuVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        bmuVar.i = i55 - Level.ALL_INT;
                    } else {
                        bmuVar = new bmu(this, continuation);
                    }
                } else {
                    bmuVar = new bmu(this, continuation);
                }
                Object obj30 = bmuVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = bmuVar.i;
                if (i56 == 0) {
                    hzg.W(obj30);
                    zjp zjpVar9 = new zjp(addVar, (fmu) obj, HttpConstants.CR);
                    bmuVar.i = 1;
                    if (((ycd) obj2).collect(zjpVar9, bmuVar) == vo6Var28) {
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
                if (continuation instanceof ksu) {
                    ksuVar = (ksu) continuation;
                    int i57 = ksuVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        ksuVar.i = i57 - Level.ALL_INT;
                    } else {
                        ksuVar = new ksu(this, continuation);
                    }
                } else {
                    ksuVar = new ksu(this, continuation);
                }
                Object obj31 = ksuVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = ksuVar.i;
                if (i58 == 0) {
                    hzg.W(obj31);
                    zjp zjpVar10 = new zjp(addVar, (hsu) obj, (byte) 14);
                    ksuVar.i = 1;
                    if (((xdd) obj2).collect(zjpVar10, ksuVar) == vo6Var29) {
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
                Object objCollect = ((ycd) obj2).collect(new zjp(addVar, (llv) obj, (byte) 16), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
        }
    }
}
