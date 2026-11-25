package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wn7 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;

    public /* synthetic */ wn7(ycd ycdVar, byte b) {
        this.b = b;
        this.c = ycdVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x019c  */
    /* JADX WARN: Code duplicated, block: B:121:0x01db  */
    /* JADX WARN: Code duplicated, block: B:137:0x021a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0258  */
    /* JADX WARN: Code duplicated, block: B:169:0x0295  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:201:0x030f  */
    /* JADX WARN: Code duplicated, block: B:217:0x034c  */
    /* JADX WARN: Code duplicated, block: B:238:0x039c  */
    /* JADX WARN: Code duplicated, block: B:254:0x03db  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:270:0x041a  */
    /* JADX WARN: Code duplicated, block: B:286:0x0459  */
    /* JADX WARN: Code duplicated, block: B:302:0x0497  */
    /* JADX WARN: Code duplicated, block: B:318:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:334:0x0512  */
    /* JADX WARN: Code duplicated, block: B:350:0x054f  */
    /* JADX WARN: Code duplicated, block: B:366:0x058e  */
    /* JADX WARN: Code duplicated, block: B:382:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:398:0x0608  */
    /* JADX WARN: Code duplicated, block: B:414:0x0647  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:430:0x0686  */
    /* JADX WARN: Code duplicated, block: B:446:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:462:0x0700  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x0122  */
    /* JADX WARN: Code duplicated, block: B:89:0x015f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        un7 un7Var;
        ao7 ao7Var;
        co7 co7Var;
        ko7 ko7Var;
        mo7 mo7Var;
        so7 so7Var;
        wo7 wo7Var;
        yo7 yo7Var;
        ap7 ap7Var;
        pp7 pp7Var;
        aq7 aq7Var;
        hq7 hq7Var;
        rq7 rq7Var;
        vq7 vq7Var;
        lg8 lg8Var;
        tj9 tj9Var;
        n5a n5aVar;
        hcb hcbVar;
        lcb lcbVar;
        wcb wcbVar;
        seb sebVar;
        lfb lfbVar;
        rfb rfbVar;
        hub hubVar;
        jub jubVar;
        o1c o1cVar;
        w2c w2cVar;
        u1d u1dVar;
        w1d w1dVar;
        byte b = this.b;
        byte b2 = 26;
        byte b3 = 28;
        byte b4 = 0;
        byte b5 = 18;
        byte b6 = 19;
        ycd ycdVar = this.c;
        byte b7 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof un7) {
                    un7Var = (un7) continuation;
                    int i = un7Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        un7Var.i = i - Level.ALL_INT;
                    } else {
                        un7Var = new un7(this, continuation);
                    }
                } else {
                    un7Var = new un7(this, continuation);
                }
                Object obj = un7Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = un7Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    jt6 jt6Var = new jt6(addVar, (byte) 17);
                    un7Var.i = 1;
                    if (ycdVar.collect(jt6Var, un7Var) == vo6Var) {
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
                if (continuation instanceof ao7) {
                    ao7Var = (ao7) continuation;
                    int i3 = ao7Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        ao7Var.i = i3 - Level.ALL_INT;
                    } else {
                        ao7Var = new ao7(this, continuation);
                    }
                } else {
                    ao7Var = new ao7(this, continuation);
                }
                Object obj2 = ao7Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = ao7Var.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    jt6 jt6Var2 = new jt6(addVar, b5);
                    ao7Var.i = 1;
                    if (ycdVar.collect(jt6Var2, ao7Var) == vo6Var2) {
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
                if (continuation instanceof co7) {
                    co7Var = (co7) continuation;
                    int i5 = co7Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        co7Var.i = i5 - Level.ALL_INT;
                    } else {
                        co7Var = new co7(this, continuation);
                    }
                } else {
                    co7Var = new co7(this, continuation);
                }
                Object obj3 = co7Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = co7Var.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    jt6 jt6Var3 = new jt6(addVar, b6);
                    co7Var.i = 1;
                    if (ycdVar.collect(jt6Var3, co7Var) == vo6Var3) {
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
                if (continuation instanceof ko7) {
                    ko7Var = (ko7) continuation;
                    int i7 = ko7Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        ko7Var.i = i7 - Level.ALL_INT;
                    } else {
                        ko7Var = new ko7(this, continuation);
                    }
                } else {
                    ko7Var = new ko7(this, continuation);
                }
                Object obj4 = ko7Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = ko7Var.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    jt6 jt6Var4 = new jt6(addVar, (byte) 22);
                    ko7Var.i = 1;
                    if (ycdVar.collect(jt6Var4, ko7Var) == vo6Var4) {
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
                if (continuation instanceof mo7) {
                    mo7Var = (mo7) continuation;
                    int i9 = mo7Var.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        mo7Var.i = i9 - Level.ALL_INT;
                    } else {
                        mo7Var = new mo7(this, continuation);
                    }
                } else {
                    mo7Var = new mo7(this, continuation);
                }
                Object obj5 = mo7Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = mo7Var.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    jt6 jt6Var5 = new jt6(addVar, (byte) 23);
                    mo7Var.i = 1;
                    if (ycdVar.collect(jt6Var5, mo7Var) == vo6Var5) {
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
                if (continuation instanceof so7) {
                    so7Var = (so7) continuation;
                    int i11 = so7Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        so7Var.i = i11 - Level.ALL_INT;
                    } else {
                        so7Var = new so7(this, continuation);
                    }
                } else {
                    so7Var = new so7(this, continuation);
                }
                Object obj6 = so7Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = so7Var.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    jt6 jt6Var6 = new jt6(addVar, b2);
                    so7Var.i = 1;
                    if (ycdVar.collect(jt6Var6, so7Var) == vo6Var6) {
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
                if (continuation instanceof wo7) {
                    wo7Var = (wo7) continuation;
                    int i13 = wo7Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        wo7Var.i = i13 - Level.ALL_INT;
                    } else {
                        wo7Var = new wo7(this, continuation);
                    }
                } else {
                    wo7Var = new wo7(this, continuation);
                }
                Object obj7 = wo7Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = wo7Var.i;
                if (i14 == 0) {
                    hzg.W(obj7);
                    jt6 jt6Var7 = new jt6(addVar, b3);
                    wo7Var.i = 1;
                    if (ycdVar.collect(jt6Var7, wo7Var) == vo6Var7) {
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
                if (continuation instanceof yo7) {
                    yo7Var = (yo7) continuation;
                    int i15 = yo7Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        yo7Var.i = i15 - Level.ALL_INT;
                    } else {
                        yo7Var = new yo7(this, continuation);
                    }
                } else {
                    yo7Var = new yo7(this, continuation);
                }
                Object obj8 = yo7Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = yo7Var.i;
                if (i16 == 0) {
                    hzg.W(obj8);
                    jt6 jt6Var8 = new jt6(addVar, (byte) 29);
                    yo7Var.i = 1;
                    if (ycdVar.collect(jt6Var8, yo7Var) == vo6Var8) {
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
                if (continuation instanceof ap7) {
                    ap7Var = (ap7) continuation;
                    int i17 = ap7Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        ap7Var.i = i17 - Level.ALL_INT;
                    } else {
                        ap7Var = new ap7(this, continuation);
                    }
                } else {
                    ap7Var = new ap7(this, continuation);
                }
                Object obj9 = ap7Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = ap7Var.i;
                if (i18 == 0) {
                    hzg.W(obj9);
                    cp7 cp7Var = new cp7(addVar, b4);
                    ap7Var.i = 1;
                    if (ycdVar.collect(cp7Var, ap7Var) == vo6Var9) {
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
                if (continuation instanceof pp7) {
                    pp7Var = (pp7) continuation;
                    int i19 = pp7Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        pp7Var.i = i19 - Level.ALL_INT;
                    } else {
                        pp7Var = new pp7(this, continuation);
                    }
                } else {
                    pp7Var = new pp7(this, continuation);
                }
                Object obj10 = pp7Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = pp7Var.i;
                if (i20 == 0) {
                    hzg.W(obj10);
                    cp7 cp7Var2 = new cp7(addVar, b7);
                    pp7Var.i = 1;
                    if (ycdVar.collect(cp7Var2, pp7Var) == vo6Var10) {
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
                if (continuation instanceof aq7) {
                    aq7Var = (aq7) continuation;
                    int i21 = aq7Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        aq7Var.i = i21 - Level.ALL_INT;
                    } else {
                        aq7Var = new aq7(this, continuation);
                    }
                } else {
                    aq7Var = new aq7(this, continuation);
                }
                Object obj11 = aq7Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = aq7Var.i;
                if (i22 == 0) {
                    hzg.W(obj11);
                    cp7 cp7Var3 = new cp7(addVar, (byte) 3);
                    aq7Var.i = 1;
                    if (ycdVar.collect(cp7Var3, aq7Var) == vo6Var11) {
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
                if (continuation instanceof hq7) {
                    hq7Var = (hq7) continuation;
                    int i23 = hq7Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        hq7Var.i = i23 - Level.ALL_INT;
                    } else {
                        hq7Var = new hq7(this, continuation);
                    }
                } else {
                    hq7Var = new hq7(this, continuation);
                }
                Object obj12 = hq7Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = hq7Var.i;
                if (i24 == 0) {
                    hzg.W(obj12);
                    cp7 cp7Var4 = new cp7(addVar, (byte) 5);
                    hq7Var.i = 1;
                    if (ycdVar.collect(cp7Var4, hq7Var) == vo6Var12) {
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
                if (continuation instanceof rq7) {
                    rq7Var = (rq7) continuation;
                    int i25 = rq7Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        rq7Var.i = i25 - Level.ALL_INT;
                    } else {
                        rq7Var = new rq7(this, continuation);
                    }
                } else {
                    rq7Var = new rq7(this, continuation);
                }
                Object obj13 = rq7Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = rq7Var.i;
                if (i26 == 0) {
                    hzg.W(obj13);
                    cp7 cp7Var5 = new cp7(addVar, (byte) 10);
                    rq7Var.i = 1;
                    if (ycdVar.collect(cp7Var5, rq7Var) == vo6Var13) {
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
                if (continuation instanceof vq7) {
                    vq7Var = (vq7) continuation;
                    int i27 = vq7Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        vq7Var.i = i27 - Level.ALL_INT;
                    } else {
                        vq7Var = new vq7(this, continuation);
                    }
                } else {
                    vq7Var = new vq7(this, continuation);
                }
                Object obj14 = vq7Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = vq7Var.i;
                if (i28 == 0) {
                    hzg.W(obj14);
                    cp7 cp7Var6 = new cp7(addVar, (byte) 12);
                    vq7Var.i = 1;
                    if (ycdVar.collect(cp7Var6, vq7Var) == vo6Var14) {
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
                if (continuation instanceof lg8) {
                    lg8Var = (lg8) continuation;
                    int i29 = lg8Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        lg8Var.i = i29 - Level.ALL_INT;
                    } else {
                        lg8Var = new lg8(this, continuation);
                    }
                } else {
                    lg8Var = new lg8(this, continuation);
                }
                Object obj15 = lg8Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = lg8Var.i;
                if (i30 == 0) {
                    hzg.W(obj15);
                    cp7 cp7Var7 = new cp7(addVar, (byte) 16);
                    lg8Var.i = 1;
                    if (ycdVar.collect(cp7Var7, lg8Var) == vo6Var15) {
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
                Object objCollect = ycdVar.collect(new cp7(addVar, b6), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            case 16:
                if (continuation instanceof tj9) {
                    tj9Var = (tj9) continuation;
                    int i31 = tj9Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        tj9Var.i = i31 - Level.ALL_INT;
                    } else {
                        tj9Var = new tj9(this, continuation);
                    }
                } else {
                    tj9Var = new tj9(this, continuation);
                }
                Object obj16 = tj9Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = tj9Var.i;
                if (i32 == 0) {
                    hzg.W(obj16);
                    cp7 cp7Var8 = new cp7(addVar, (byte) 21);
                    tj9Var.i = 1;
                    if (ycdVar.collect(cp7Var8, tj9Var) == vo6Var16) {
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
                if (continuation instanceof n5a) {
                    n5aVar = (n5a) continuation;
                    int i33 = n5aVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        n5aVar.i = i33 - Level.ALL_INT;
                    } else {
                        n5aVar = new n5a(this, continuation);
                    }
                } else {
                    n5aVar = new n5a(this, continuation);
                }
                Object obj17 = n5aVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = n5aVar.i;
                if (i34 == 0) {
                    hzg.W(obj17);
                    cp7 cp7Var9 = new cp7(addVar, b2);
                    n5aVar.i = 1;
                    if (ycdVar.collect(cp7Var9, n5aVar) == vo6Var17) {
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
                if (continuation instanceof hcb) {
                    hcbVar = (hcb) continuation;
                    int i35 = hcbVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        hcbVar.i = i35 - Level.ALL_INT;
                    } else {
                        hcbVar = new hcb(this, continuation);
                    }
                } else {
                    hcbVar = new hcb(this, continuation);
                }
                Object obj18 = hcbVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = hcbVar.i;
                if (i36 == 0) {
                    hzg.W(obj18);
                    cp7 cp7Var10 = new cp7(addVar, b3);
                    hcbVar.i = 1;
                    if (ycdVar.collect(cp7Var10, hcbVar) == vo6Var18) {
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
                if (continuation instanceof lcb) {
                    lcbVar = (lcb) continuation;
                    int i37 = lcbVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        lcbVar.i = i37 - Level.ALL_INT;
                    } else {
                        lcbVar = new lcb(this, continuation);
                    }
                } else {
                    lcbVar = new lcb(this, continuation);
                }
                Object obj19 = lcbVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = lcbVar.i;
                if (i38 == 0) {
                    hzg.W(obj19);
                    ncb ncbVar = new ncb(addVar, b4);
                    lcbVar.i = 1;
                    if (ycdVar.collect(ncbVar, lcbVar) == vo6Var19) {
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
                if (continuation instanceof wcb) {
                    wcbVar = (wcb) continuation;
                    int i39 = wcbVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        wcbVar.i = i39 - Level.ALL_INT;
                    } else {
                        wcbVar = new wcb(this, continuation);
                    }
                } else {
                    wcbVar = new wcb(this, continuation);
                }
                Object obj20 = wcbVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = wcbVar.i;
                if (i40 == 0) {
                    hzg.W(obj20);
                    ncb ncbVar2 = new ncb(addVar, b7);
                    wcbVar.i = 1;
                    if (ycdVar.collect(ncbVar2, wcbVar) == vo6Var20) {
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
                if (continuation instanceof seb) {
                    sebVar = (seb) continuation;
                    int i41 = sebVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        sebVar.i = i41 - Level.ALL_INT;
                    } else {
                        sebVar = new seb(this, continuation);
                    }
                } else {
                    sebVar = new seb(this, continuation);
                }
                Object obj21 = sebVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = sebVar.i;
                if (i42 == 0) {
                    hzg.W(obj21);
                    ncb ncbVar3 = new ncb(addVar, (byte) 6);
                    sebVar.i = 1;
                    if (ycdVar.collect(ncbVar3, sebVar) == vo6Var21) {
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
                if (continuation instanceof lfb) {
                    lfbVar = (lfb) continuation;
                    int i43 = lfbVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        lfbVar.i = i43 - Level.ALL_INT;
                    } else {
                        lfbVar = new lfb(this, continuation);
                    }
                } else {
                    lfbVar = new lfb(this, continuation);
                }
                Object obj22 = lfbVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = lfbVar.i;
                if (i44 == 0) {
                    hzg.W(obj22);
                    ncb ncbVar4 = new ncb(addVar, (byte) 11);
                    lfbVar.i = 1;
                    if (ycdVar.collect(ncbVar4, lfbVar) == vo6Var22) {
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
                if (continuation instanceof rfb) {
                    rfbVar = (rfb) continuation;
                    int i45 = rfbVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        rfbVar.i = i45 - Level.ALL_INT;
                    } else {
                        rfbVar = new rfb(this, continuation);
                    }
                } else {
                    rfbVar = new rfb(this, continuation);
                }
                Object obj23 = rfbVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = rfbVar.i;
                if (i46 == 0) {
                    hzg.W(obj23);
                    ncb ncbVar5 = new ncb(addVar, HttpConstants.CR);
                    rfbVar.i = 1;
                    if (ycdVar.collect(ncbVar5, rfbVar) == vo6Var23) {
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
                if (continuation instanceof hub) {
                    hubVar = (hub) continuation;
                    int i47 = hubVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        hubVar.i = i47 - Level.ALL_INT;
                    } else {
                        hubVar = new hub(this, continuation);
                    }
                } else {
                    hubVar = new hub(this, continuation);
                }
                Object obj24 = hubVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = hubVar.i;
                if (i48 == 0) {
                    hzg.W(obj24);
                    ncb ncbVar6 = new ncb(addVar, b5);
                    hubVar.i = 1;
                    if (ycdVar.collect(ncbVar6, hubVar) == vo6Var24) {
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
                if (continuation instanceof jub) {
                    jubVar = (jub) continuation;
                    int i49 = jubVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        jubVar.i = i49 - Level.ALL_INT;
                    } else {
                        jubVar = new jub(this, continuation);
                    }
                } else {
                    jubVar = new jub(this, continuation);
                }
                Object obj25 = jubVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = jubVar.i;
                if (i50 == 0) {
                    hzg.W(obj25);
                    ncb ncbVar7 = new ncb(addVar, b6);
                    jubVar.i = 1;
                    if (ycdVar.collect(ncbVar7, jubVar) == vo6Var25) {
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
                if (continuation instanceof o1c) {
                    o1cVar = (o1c) continuation;
                    int i51 = o1cVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        o1cVar.i = i51 - Level.ALL_INT;
                    } else {
                        o1cVar = new o1c(this, continuation);
                    }
                } else {
                    o1cVar = new o1c(this, continuation);
                }
                Object obj26 = o1cVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = o1cVar.i;
                if (i52 == 0) {
                    hzg.W(obj26);
                    ncb ncbVar8 = new ncb(addVar, (byte) 25);
                    o1cVar.i = 1;
                    if (ycdVar.collect(ncbVar8, o1cVar) == vo6Var26) {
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
                if (continuation instanceof w2c) {
                    w2cVar = (w2c) continuation;
                    int i53 = w2cVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        w2cVar.i = i53 - Level.ALL_INT;
                    } else {
                        w2cVar = new w2c(this, continuation);
                    }
                } else {
                    w2cVar = new w2c(this, continuation);
                }
                Object obj27 = w2cVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = w2cVar.i;
                if (i54 == 0) {
                    hzg.W(obj27);
                    p2c p2cVar = new p2c(addVar, (byte) 4);
                    w2cVar.i = 1;
                    if (ycdVar.collect(p2cVar, w2cVar) == vo6Var27) {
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
                if (continuation instanceof u1d) {
                    u1dVar = (u1d) continuation;
                    int i55 = u1dVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        u1dVar.i = i55 - Level.ALL_INT;
                    } else {
                        u1dVar = new u1d(this, continuation);
                    }
                } else {
                    u1dVar = new u1d(this, continuation);
                }
                Object obj28 = u1dVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = u1dVar.i;
                if (i56 == 0) {
                    hzg.W(obj28);
                    p2c p2cVar2 = new p2c(addVar, (byte) 14);
                    u1dVar.i = 1;
                    if (ycdVar.collect(p2cVar2, u1dVar) == vo6Var28) {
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
                if (continuation instanceof w1d) {
                    w1dVar = (w1d) continuation;
                    int i57 = w1dVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        w1dVar.i = i57 - Level.ALL_INT;
                    } else {
                        w1dVar = new w1d(this, continuation);
                    }
                } else {
                    w1dVar = new w1d(this, continuation);
                }
                Object obj29 = w1dVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = w1dVar.i;
                if (i58 == 0) {
                    hzg.W(obj29);
                    p2c p2cVar3 = new p2c(addVar, (byte) 15);
                    w1dVar.i = 1;
                    if (ycdVar.collect(p2cVar3, w1dVar) == vo6Var29) {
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
