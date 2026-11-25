package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ku5 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e6x c;

    public /* synthetic */ ku5(e6x e6xVar, byte b) {
        this.b = b;
        this.c = e6xVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:137:0x0226  */
    /* JADX WARN: Code duplicated, block: B:153:0x0264  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:201:0x0320  */
    /* JADX WARN: Code duplicated, block: B:217:0x035e  */
    /* JADX WARN: Code duplicated, block: B:233:0x039c  */
    /* JADX WARN: Code duplicated, block: B:249:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:265:0x041c  */
    /* JADX WARN: Code duplicated, block: B:281:0x045a  */
    /* JADX WARN: Code duplicated, block: B:297:0x0498  */
    /* JADX WARN: Code duplicated, block: B:313:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:329:0x0515  */
    /* JADX WARN: Code duplicated, block: B:345:0x0554  */
    /* JADX WARN: Code duplicated, block: B:361:0x0592  */
    /* JADX WARN: Code duplicated, block: B:377:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:393:0x0612  */
    /* JADX WARN: Code duplicated, block: B:409:0x0652  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    /* JADX WARN: Code duplicated, block: B:425:0x0692  */
    /* JADX WARN: Code duplicated, block: B:441:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:457:0x070e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:89:0x016b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0031  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        z17 z17Var;
        ce7 ce7Var;
        ee7 ee7Var;
        ue7 ue7Var;
        sn7 sn7Var;
        go7 go7Var;
        io7 io7Var;
        qo7 qo7Var;
        fq7 fq7Var;
        jq7 jq7Var;
        lq7 lq7Var;
        nq7 nq7Var;
        pq7 pq7Var;
        tq7 tq7Var;
        qv7 qv7Var;
        jcb jcbVar;
        ycb ycbVar;
        z9d z9dVar;
        fad fadVar;
        had hadVar;
        wod wodVar;
        igg iggVar;
        lgg lggVar;
        ngg nggVar;
        nki nkiVar;
        rki rkiVar;
        ywj ywjVar;
        d7k d7kVar;
        klm klmVar;
        byte b = this.b;
        byte b2 = 6;
        byte b3 = 8;
        byte b4 = 9;
        byte b5 = 25;
        byte b6 = 29;
        byte b7 = 2;
        byte b8 = 24;
        byte b9 = 23;
        e6x e6xVar = this.c;
        byte b10 = 1;
        switch (b) {
            case 0:
                Object objCollect = e6xVar.collect(new j85(addVar, b2), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 1:
                if (continuation instanceof z17) {
                    z17Var = (z17) continuation;
                    int i = z17Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        z17Var.i = i - Level.ALL_INT;
                    } else {
                        z17Var = new z17(this, continuation);
                    }
                } else {
                    z17Var = new z17(this, continuation);
                }
                Object obj = z17Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = z17Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    jt6 jt6Var = new jt6(addVar, (byte) 3);
                    z17Var.i = 1;
                    if (e6xVar.collect(jt6Var, z17Var) == vo6Var) {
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
            case 2:
                if (continuation instanceof ce7) {
                    ce7Var = (ce7) continuation;
                    int i3 = ce7Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        ce7Var.i = i3 - Level.ALL_INT;
                    } else {
                        ce7Var = new ce7(this, continuation);
                    }
                } else {
                    ce7Var = new ce7(this, continuation);
                }
                Object obj2 = ce7Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = ce7Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    jt6 jt6Var2 = new jt6(addVar, b3);
                    ce7Var.i = 1;
                    if (e6xVar.collect(jt6Var2, ce7Var) == vo6Var2) {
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
            case 3:
                if (continuation instanceof ee7) {
                    ee7Var = (ee7) continuation;
                    int i5 = ee7Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        ee7Var.i = i5 - Level.ALL_INT;
                    } else {
                        ee7Var = new ee7(this, continuation);
                    }
                } else {
                    ee7Var = new ee7(this, continuation);
                }
                Object obj3 = ee7Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = ee7Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    jt6 jt6Var3 = new jt6(addVar, b4);
                    ee7Var.i = 1;
                    if (e6xVar.collect(jt6Var3, ee7Var) == vo6Var3) {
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
            case 4:
                if (continuation instanceof ue7) {
                    ue7Var = (ue7) continuation;
                    int i7 = ue7Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        ue7Var.i = i7 - Level.ALL_INT;
                    } else {
                        ue7Var = new ue7(this, continuation);
                    }
                } else {
                    ue7Var = new ue7(this, continuation);
                }
                Object obj4 = ue7Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = ue7Var.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    jt6 jt6Var4 = new jt6(addVar, (byte) 10);
                    ue7Var.i = 1;
                    if (e6xVar.collect(jt6Var4, ue7Var) == vo6Var4) {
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
            case 5:
                if (continuation instanceof sn7) {
                    sn7Var = (sn7) continuation;
                    int i9 = sn7Var.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        sn7Var.i = i9 - Level.ALL_INT;
                    } else {
                        sn7Var = new sn7(this, continuation);
                    }
                } else {
                    sn7Var = new sn7(this, continuation);
                }
                Object obj5 = sn7Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = sn7Var.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    jt6 jt6Var5 = new jt6(addVar, (byte) 16);
                    sn7Var.i = 1;
                    if (e6xVar.collect(jt6Var5, sn7Var) == vo6Var5) {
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
            case 6:
                if (continuation instanceof go7) {
                    go7Var = (go7) continuation;
                    int i11 = go7Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        go7Var.i = i11 - Level.ALL_INT;
                    } else {
                        go7Var = new go7(this, continuation);
                    }
                } else {
                    go7Var = new go7(this, continuation);
                }
                Object obj6 = go7Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = go7Var.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    jt6 jt6Var6 = new jt6(addVar, (byte) 20);
                    go7Var.i = 1;
                    if (e6xVar.collect(jt6Var6, go7Var) == vo6Var6) {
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
            case 7:
                if (continuation instanceof io7) {
                    io7Var = (io7) continuation;
                    int i13 = io7Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        io7Var.i = i13 - Level.ALL_INT;
                    } else {
                        io7Var = new io7(this, continuation);
                    }
                } else {
                    io7Var = new io7(this, continuation);
                }
                Object obj7 = io7Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = io7Var.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    jt6 jt6Var7 = new jt6(addVar, (byte) 21);
                    io7Var.i = 1;
                    if (e6xVar.collect(jt6Var7, io7Var) == vo6Var7) {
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
            case 8:
                if (continuation instanceof qo7) {
                    qo7Var = (qo7) continuation;
                    int i15 = qo7Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        qo7Var.i = i15 - Level.ALL_INT;
                    } else {
                        qo7Var = new qo7(this, continuation);
                    }
                } else {
                    qo7Var = new qo7(this, continuation);
                }
                Object obj8 = qo7Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = qo7Var.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    jt6 jt6Var8 = new jt6(addVar, b5);
                    qo7Var.i = 1;
                    if (e6xVar.collect(jt6Var8, qo7Var) == vo6Var8) {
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
                if (continuation instanceof fq7) {
                    fq7Var = (fq7) continuation;
                    int i17 = fq7Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        fq7Var.i = i17 - Level.ALL_INT;
                    } else {
                        fq7Var = new fq7(this, continuation);
                    }
                } else {
                    fq7Var = new fq7(this, continuation);
                }
                Object obj9 = fq7Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = fq7Var.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    cp7 cp7Var = new cp7(addVar, (byte) 4);
                    fq7Var.i = 1;
                    if (e6xVar.collect(cp7Var, fq7Var) == vo6Var9) {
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
                if (continuation instanceof jq7) {
                    jq7Var = (jq7) continuation;
                    int i19 = jq7Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        jq7Var.i = i19 - Level.ALL_INT;
                    } else {
                        jq7Var = new jq7(this, continuation);
                    }
                } else {
                    jq7Var = new jq7(this, continuation);
                }
                Object obj10 = jq7Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = jq7Var.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    cp7 cp7Var2 = new cp7(addVar, b2);
                    jq7Var.i = 1;
                    if (e6xVar.collect(cp7Var2, jq7Var) == vo6Var10) {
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
                if (continuation instanceof lq7) {
                    lq7Var = (lq7) continuation;
                    int i21 = lq7Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        lq7Var.i = i21 - Level.ALL_INT;
                    } else {
                        lq7Var = new lq7(this, continuation);
                    }
                } else {
                    lq7Var = new lq7(this, continuation);
                }
                Object obj11 = lq7Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = lq7Var.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    cp7 cp7Var3 = new cp7(addVar, (byte) 7);
                    lq7Var.i = 1;
                    if (e6xVar.collect(cp7Var3, lq7Var) == vo6Var11) {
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
                if (continuation instanceof nq7) {
                    nq7Var = (nq7) continuation;
                    int i23 = nq7Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        nq7Var.i = i23 - Level.ALL_INT;
                    } else {
                        nq7Var = new nq7(this, continuation);
                    }
                } else {
                    nq7Var = new nq7(this, continuation);
                }
                Object obj12 = nq7Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = nq7Var.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    cp7 cp7Var4 = new cp7(addVar, b3);
                    nq7Var.i = 1;
                    if (e6xVar.collect(cp7Var4, nq7Var) == vo6Var12) {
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
                if (continuation instanceof pq7) {
                    pq7Var = (pq7) continuation;
                    int i25 = pq7Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        pq7Var.i = i25 - Level.ALL_INT;
                    } else {
                        pq7Var = new pq7(this, continuation);
                    }
                } else {
                    pq7Var = new pq7(this, continuation);
                }
                Object obj13 = pq7Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = pq7Var.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    cp7 cp7Var5 = new cp7(addVar, b4);
                    pq7Var.i = 1;
                    if (e6xVar.collect(cp7Var5, pq7Var) == vo6Var13) {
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
                if (continuation instanceof tq7) {
                    tq7Var = (tq7) continuation;
                    int i27 = tq7Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        tq7Var.i = i27 - Level.ALL_INT;
                    } else {
                        tq7Var = new tq7(this, continuation);
                    }
                } else {
                    tq7Var = new tq7(this, continuation);
                }
                Object obj14 = tq7Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = tq7Var.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    cp7 cp7Var6 = new cp7(addVar, (byte) 11);
                    tq7Var.i = 1;
                    if (e6xVar.collect(cp7Var6, tq7Var) == vo6Var14) {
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
                if (continuation instanceof qv7) {
                    qv7Var = (qv7) continuation;
                    int i29 = qv7Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        qv7Var.i = i29 - Level.ALL_INT;
                    } else {
                        qv7Var = new qv7(this, continuation);
                    }
                } else {
                    qv7Var = new qv7(this, continuation);
                }
                Object obj15 = qv7Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = qv7Var.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    cp7 cp7Var7 = new cp7(addVar, HttpConstants.CR);
                    qv7Var.i = 1;
                    if (e6xVar.collect(cp7Var7, qv7Var) == vo6Var15) {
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
                if (continuation instanceof jcb) {
                    jcbVar = (jcb) continuation;
                    int i31 = jcbVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        jcbVar.i = i31 - Level.ALL_INT;
                    } else {
                        jcbVar = new jcb(this, continuation);
                    }
                } else {
                    jcbVar = new jcb(this, continuation);
                }
                Object obj16 = jcbVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = jcbVar.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    cp7 cp7Var8 = new cp7(addVar, b6);
                    jcbVar.i = 1;
                    if (e6xVar.collect(cp7Var8, jcbVar) == vo6Var16) {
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
                if (continuation instanceof ycb) {
                    ycbVar = (ycb) continuation;
                    int i33 = ycbVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        ycbVar.i = i33 - Level.ALL_INT;
                    } else {
                        ycbVar = new ycb(this, continuation);
                    }
                } else {
                    ycbVar = new ycb(this, continuation);
                }
                Object obj17 = ycbVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = ycbVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    ncb ncbVar = new ncb(addVar, b7);
                    ycbVar.i = 1;
                    if (e6xVar.collect(ncbVar, ycbVar) == vo6Var17) {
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
                if (continuation instanceof z9d) {
                    z9dVar = (z9d) continuation;
                    int i35 = z9dVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        z9dVar.i = i35 - Level.ALL_INT;
                    } else {
                        z9dVar = new z9d(this, continuation);
                    }
                } else {
                    z9dVar = new z9d(this, continuation);
                }
                Object obj18 = z9dVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = z9dVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    p2c p2cVar = new p2c(addVar, b8);
                    z9dVar.i = 1;
                    if (e6xVar.collect(p2cVar, z9dVar) == vo6Var18) {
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
                if (continuation instanceof fad) {
                    fadVar = (fad) continuation;
                    int i37 = fadVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        fadVar.i = i37 - Level.ALL_INT;
                    } else {
                        fadVar = new fad(this, continuation);
                    }
                } else {
                    fadVar = new fad(this, continuation);
                }
                Object obj19 = fadVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = fadVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    p2c p2cVar2 = new p2c(addVar, b5);
                    fadVar.i = 1;
                    if (e6xVar.collect(p2cVar2, fadVar) == vo6Var19) {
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
                if (continuation instanceof had) {
                    hadVar = (had) continuation;
                    int i39 = hadVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        hadVar.i = i39 - Level.ALL_INT;
                    } else {
                        hadVar = new had(this, continuation);
                    }
                } else {
                    hadVar = new had(this, continuation);
                }
                Object obj20 = hadVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = hadVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    p2c p2cVar3 = new p2c(addVar, (byte) 26);
                    hadVar.i = 1;
                    if (e6xVar.collect(p2cVar3, hadVar) == vo6Var20) {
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
                if (continuation instanceof wod) {
                    wodVar = (wod) continuation;
                    int i41 = wodVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        wodVar.i = i41 - Level.ALL_INT;
                    } else {
                        wodVar = new wod(this, continuation);
                    }
                } else {
                    wodVar = new wod(this, continuation);
                }
                Object obj21 = wodVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = wodVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    p2c p2cVar4 = new p2c(addVar, b6);
                    wodVar.i = 1;
                    if (e6xVar.collect(p2cVar4, wodVar) == vo6Var21) {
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
                if (continuation instanceof igg) {
                    iggVar = (igg) continuation;
                    int i43 = iggVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        iggVar.i = i43 - Level.ALL_INT;
                    } else {
                        iggVar = new igg(this, continuation);
                    }
                } else {
                    iggVar = new igg(this, continuation);
                }
                Object obj22 = iggVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = iggVar.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    kgg kggVar = new kgg(addVar, (byte) 0);
                    iggVar.i = 1;
                    if (e6xVar.collect(kggVar, iggVar) == vo6Var22) {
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
                if (continuation instanceof lgg) {
                    lggVar = (lgg) continuation;
                    int i45 = lggVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        lggVar.i = i45 - Level.ALL_INT;
                    } else {
                        lggVar = new lgg(this, continuation);
                    }
                } else {
                    lggVar = new lgg(this, continuation);
                }
                Object obj23 = lggVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = lggVar.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    kgg kggVar2 = new kgg(addVar, b10);
                    lggVar.i = 1;
                    if (e6xVar.collect(kggVar2, lggVar) == vo6Var23) {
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
                if (continuation instanceof ngg) {
                    nggVar = (ngg) continuation;
                    int i47 = nggVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        nggVar.i = i47 - Level.ALL_INT;
                    } else {
                        nggVar = new ngg(this, continuation);
                    }
                } else {
                    nggVar = new ngg(this, continuation);
                }
                Object obj24 = nggVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = nggVar.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    kgg kggVar3 = new kgg(addVar, b7);
                    nggVar.i = 1;
                    if (e6xVar.collect(kggVar3, nggVar) == vo6Var24) {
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
                if (continuation instanceof nki) {
                    nkiVar = (nki) continuation;
                    int i49 = nkiVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        nkiVar.i = i49 - Level.ALL_INT;
                    } else {
                        nkiVar = new nki(this, continuation);
                    }
                } else {
                    nkiVar = new nki(this, continuation);
                }
                Object obj25 = nkiVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = nkiVar.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    kgg kggVar4 = new kgg(addVar, b9);
                    nkiVar.i = 1;
                    if (e6xVar.collect(kggVar4, nkiVar) == vo6Var25) {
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
                if (continuation instanceof rki) {
                    rkiVar = (rki) continuation;
                    int i51 = rkiVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        rkiVar.i = i51 - Level.ALL_INT;
                    } else {
                        rkiVar = new rki(this, continuation);
                    }
                } else {
                    rkiVar = new rki(this, continuation);
                }
                Object obj26 = rkiVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = rkiVar.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    kgg kggVar5 = new kgg(addVar, b8);
                    rkiVar.i = 1;
                    if (e6xVar.collect(kggVar5, rkiVar) == vo6Var26) {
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
                if (continuation instanceof ywj) {
                    ywjVar = (ywj) continuation;
                    int i53 = ywjVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        ywjVar.i = i53 - Level.ALL_INT;
                    } else {
                        ywjVar = new ywj(this, continuation);
                    }
                } else {
                    ywjVar = new ywj(this, continuation);
                }
                Object obj27 = ywjVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = ywjVar.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    m1j m1jVar = new m1j(addVar, (byte) 12);
                    ywjVar.i = 1;
                    if (e6xVar.collect(m1jVar, ywjVar) == vo6Var27) {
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
                if (continuation instanceof d7k) {
                    d7kVar = (d7k) continuation;
                    int i55 = d7kVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        d7kVar.i = i55 - Level.ALL_INT;
                    } else {
                        d7kVar = new d7k(this, continuation);
                    }
                } else {
                    d7kVar = new d7k(this, continuation);
                }
                Object obj28 = d7kVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = d7kVar.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    m1j m1jVar2 = new m1j(addVar, (byte) 15);
                    d7kVar.i = 1;
                    if (e6xVar.collect(m1jVar2, d7kVar) == vo6Var28) {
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
                if (continuation instanceof klm) {
                    klmVar = (klm) continuation;
                    int i57 = klmVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        klmVar.i = i57 - Level.ALL_INT;
                    } else {
                        klmVar = new klm(this, continuation);
                    }
                } else {
                    klmVar = new klm(this, continuation);
                }
                Object obj29 = klmVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = klmVar.i;
                if (i58 == 0) {
                    hzg.W(obj29);
                    jcm jcmVar = new jcm(addVar, b9);
                    klmVar.i = 1;
                    if (e6xVar.collect(jcmVar, klmVar) == vo6Var29) {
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
