package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ii1 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii1(long j, ov9 ov9Var, Continuation continuation) {
        super(1, continuation);
        this.h = (byte) 7;
        this.j = j;
        this.k = ov9Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.k;
        switch (b) {
            case 0:
                return new ii1((m930) obj, this.j, continuation, (byte) 0);
            case 1:
                return new ii1((q3y) obj, this.j, continuation, (byte) 1);
            case 2:
                return new ii1((n640) obj, this.j, continuation, (byte) 2);
            case 3:
                return new ii1((qt4) obj, this.j, continuation, (byte) 3);
            case 4:
                return new ii1((mq50) obj, this.j, continuation, (byte) 4);
            case 5:
                return new ii1((k930) obj, this.j, continuation, (byte) 5);
            case 6:
                return new ii1((ao6) obj, this.j, continuation, (byte) 6);
            case 7:
                return new ii1(this.j, (ov9) obj, continuation);
            case 8:
                return new ii1((m4c) obj, this.j, continuation, (byte) 8);
            case 9:
                return new ii1((wde) obj, this.j, continuation, (byte) 9);
            case 10:
                return new ii1((zqe) obj, this.j, continuation, (byte) 10);
            case 11:
                return new ii1((qwe) obj, this.j, continuation, (byte) 11);
            case 12:
                return new ii1((m45) obj, this.j, continuation, (byte) 12);
            case 13:
                return new ii1((vge) obj, this.j, continuation, HttpConstants.CR);
            case 14:
                return new ii1((xme) obj, this.j, continuation, (byte) 14);
            case 15:
                return new ii1((m0h) obj, this.j, continuation, (byte) 15);
            case 16:
                return new ii1((p9b) obj, this.j, continuation, (byte) 16);
            case 17:
                return new ii1((tab) obj, this.j, continuation, (byte) 17);
            case 18:
                return new ii1((j5l) obj, this.j, continuation, (byte) 18);
            case 19:
                return new ii1((phm) obj, this.j, continuation, (byte) 19);
            case 20:
                return new ii1((enm) obj, this.j, continuation, (byte) 20);
            case 21:
                return new ii1((phm) obj, this.j, continuation, (byte) 21);
            case 22:
                return new ii1((jnn) obj, this.j, continuation, (byte) 22);
            case 23:
                return new ii1((cdo) obj, this.j, continuation, (byte) 23);
            case 24:
                return new ii1((zdk) obj, this.j, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new ii1((k4t) obj, this.j, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ii1((c0u) obj, this.j, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ii1((hys) obj, this.j, continuation, (byte) 27);
            default:
                return new ii1((mxt) obj, this.j, continuation, (byte) 28);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                break;
        }
        return ((ii1) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        byte b = this.h;
        long j = this.j;
        Object obj4 = this.k;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                m930 m930Var = (m930) obj4;
                hm2 hm2Var = (hm2) m930Var.c;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                if (!hm2Var.k.t()) {
                    throw gi1.b;
                }
                p56 p56Var = (p56) m930Var.d;
                long jP = hm2Var.k.p();
                this.i = true;
                Object objExecuteGetConnectionToOtherUser = p56Var.executeGetConnectionToOtherUser(jP, this.j, this);
                return objExecuteGetConnectionToOtherUser == vo6Var ? vo6Var : objExecuteGetConnectionToOtherUser;
            case 1:
                q3y q3yVar = (q3y) obj4;
                hm2 hm2Var2 = (hm2) q3yVar.c;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                if (!hm2Var2.k.t()) {
                    throw uj1.b;
                }
                p56 p56Var2 = (p56) q3yVar.d;
                long jP2 = hm2Var2.k.p();
                this.i = true;
                Object objExecuteGetConnectionToOtherUser2 = p56Var2.executeGetConnectionToOtherUser(jP2, this.j, this);
                return objExecuteGetConnectionToOtherUser2 == vo6Var2 ? vo6Var2 : objExecuteGetConnectionToOtherUser2;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vf4 vf4Var = (vf4) ((n640) obj4).c;
                this.i = true;
                Object objB = vf4Var.b(j, this);
                return objB == vo6Var3 ? vo6Var3 : objB;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ow4 ow4Var = ((qt4) obj4).b;
                this.i = true;
                Object objE = ow4Var.e(j, this);
                return objE == vo6Var4 ? vo6Var4 : objE;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (z5) {
                    if (z5) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                pa1 pa1Var = new pa1((mq50) obj4, this.j, null, (byte) 4);
                this.i = true;
                Object objY = isi.Y(30000L, pa1Var, this);
                return objY == vo6Var5 ? vo6Var5 : objY;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (z6) {
                    if (z6) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                p56 p56Var3 = (p56) ((k930) obj4).c;
                this.i = true;
                Object connectionContactSuggestions = p56Var3.getConnectionContactSuggestions(j, this);
                return connectionContactSuggestions == vo6Var6 ? vo6Var6 : connectionContactSuggestions;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (z7) {
                    if (z7) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                rca rcaVar = ((ao6) obj4).b;
                pg10 pg10Var = new pg10(j);
                this.i = true;
                Object objD = rcaVar.d(pg10Var, this);
                return objD == vo6Var7 ? vo6Var7 : objD;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (z8) {
                    if (z8) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                a37 a37Var = new a37((ov9) obj4, continuation, b2);
                this.i = true;
                Object objY2 = isi.Y(j, a37Var, this);
                return objY2 == vo6Var8 ? vo6Var8 : objY2;
            case 8:
                m4c m4cVar = (m4c) obj4;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (z9) {
                    if (z9) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                tfj.c(m4cVar.f.a(), "ExportRouteRepositoryImpl", "Getting GPX file from network", null, 12);
                nda ndaVar = m4cVar.a;
                this.i = true;
                Object objB2 = ndaVar.b(j, null, this);
                return objB2 == vo6Var9 ? vo6Var9 : objB2;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (z10) {
                    if (z10) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                zov zovVar = ((wde) obj4).g;
                cea ceaVar = new cea(j);
                this.i = true;
                Object objB3 = zovVar.b(ceaVar, this);
                return objB3 == vo6Var10 ? vo6Var10 : objB3;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (z11) {
                    if (z11) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                tpv tpvVar = ((zqe) obj4).a;
                this.i = true;
                Object objD2 = tpvVar.d(j, this);
                return objD2 == vo6Var11 ? vo6Var11 : objD2;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    ov9 ov9Var = ((qwe) obj4).d;
                    this.i = true;
                    Object objO = ov9Var.O(j, this);
                    if (objO == vo6Var12) {
                        return vo6Var12;
                    }
                    obj2 = objO;
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj2 = ((gct) obj).b;
                }
                Throwable thB = gct.b(obj2);
                return thB == null ? new oyi((c720) obj2) : new lyi(thB);
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (z13) {
                    if (z13) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                m45 m45Var = (m45) obj4;
                spv spvVar = (spv) m45Var.b;
                String keyString = ((n030) m45Var.g).k().getKeyString();
                this.i = true;
                Object objA = spvVar.a(j, keyString, this);
                return objA == vo6Var13 ? vo6Var13 : objA;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (z14) {
                    if (z14) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                gy10 gy10Var = (gy10) ((vge) obj4).d;
                String strValueOf = String.valueOf(j);
                this.i = true;
                Object objA2 = gy10Var.a(strValueOf, this);
                return objA2 == vo6Var14 ? vo6Var14 : objA2;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (z15) {
                    if (z15) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                pgf pgfVar = (pgf) ((xme) obj4).b;
                this.i = true;
                Object objB4 = pgfVar.b(j, this);
                return objB4 == vo6Var15 ? vo6Var15 : objB4;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (z16) {
                    if (z16) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                b0h b0hVar = ((m0h) obj4).a;
                String strValueOf2 = String.valueOf(j);
                this.i = true;
                Object objA3 = b0hVar.a(strValueOf2, this);
                return objA3 == vo6Var16 ? vo6Var16 : objA3;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (z17) {
                    if (z17) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                v720 v720Var = (v720) ((p9b) obj4).d;
                this.i = true;
                Object objC = v720.c(v720Var, this.j, null, this, 6);
                return objC == vo6Var17 ? vo6Var17 : objC;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (z18) {
                    if (z18) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                xea xeaVar = (xea) ((tab) obj4).b;
                this.i = true;
                Object objA4 = xeaVar.a(j, this);
                return objA4 == vo6Var18 ? vo6Var18 : objA4;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    zxm zxmVar = ((j5l) obj4).a;
                    this.i = true;
                    Object objL = zxmVar.l(j, this);
                    if (objL == vo6Var19) {
                        return vo6Var19;
                    }
                    obj3 = objL;
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj3 = ((gct) obj).b;
                }
                return new gct(obj3);
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (z20) {
                    if (z20) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                kpv kpvVar = (kpv) ((phm) obj4).c;
                this.i = true;
                Object objA5 = kpvVar.a(this.j, null, null, this);
                return objA5 == vo6Var20 ? vo6Var20 : objA5;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (z21) {
                    if (z21) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                gpv gpvVar = ((enm) obj4).a;
                this.i = true;
                Object objB5 = gpvVar.b(j, this);
                return objB5 == vo6Var21 ? vo6Var21 : objB5;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (z22) {
                    if (z22) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ean eanVar = (ean) ((phm) obj4).c;
                this.i = true;
                Object objB6 = eanVar.b(j, this);
                return objB6 == vo6Var22 ? vo6Var22 : objB6;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (z23) {
                    if (z23) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                kha khaVar = ((jnn) obj4).a;
                this.i = true;
                Object objC2 = khaVar.c(j, this);
                return objC2 == vo6Var23 ? vo6Var23 : objC2;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (z24) {
                    if (z24) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                p56 p56Var4 = ((cdo) obj4).a;
                this.i = true;
                Object connectionCounts = p56Var4.getConnectionCounts(j, this);
                return connectionCounts == vo6Var24 ? vo6Var24 : connectionCounts;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (z25) {
                    if (z25) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                sda sdaVar = (sda) ((zdk) obj4).c;
                this.i = true;
                Object objA6 = sdaVar.a(j, this);
                return objA6 == vo6Var25 ? vo6Var25 : objA6;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (z26) {
                    if (z26) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                sga sgaVar = ((k4t) obj4).j;
                this.i = true;
                Object objB7 = sgaVar.b(j, this);
                return objB7 == vo6Var26 ? vo6Var26 : objB7;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (z27) {
                    if (z27) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                cma cmaVar = ((c0u) obj4).a;
                this.i = true;
                Object objB8 = cmaVar.b(j, this);
                return objB8 == vo6Var27 ? vo6Var27 : objB8;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (z28) {
                    if (z28) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                jpv jpvVar = (jpv) ((hys) obj4).c;
                this.i = true;
                Object objA7 = jpvVar.a(j, this);
                return objA7 == vo6Var28 ? vo6Var28 : objA7;
            default:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (z29) {
                    if (z29) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                mxt mxtVar = (mxt) obj4;
                spv spvVar2 = (spv) mxtVar.b;
                String keyString2 = ((n030) mxtVar.d).k().getKeyString();
                this.i = true;
                Object objA8 = spvVar2.a(j, keyString2, this);
                return objA8 == vo6Var29 ? vo6Var29 : objA8;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii1(Object obj, long j, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.k = obj;
        this.j = j;
    }
}
