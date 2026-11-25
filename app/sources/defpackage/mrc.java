package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseBodyNotPresentException;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mrc {
    public final mpv a;
    public final yza b;
    public final to6 c;
    public final io6 d;

    public mrc(mpv mpvVar, yza yzaVar, to6 to6Var, io6 io6Var) {
        mpvVar.getClass();
        yzaVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.a = mpvVar;
        this.b = yzaVar;
        this.c = to6Var;
        this.d = io6Var;
    }

    public static Object g(Object obj) throws Throwable {
        ect ectVar = gct.c;
        if (!(obj instanceof fct)) {
            hzg.W(obj);
            return obj;
        }
        Throwable thB = gct.b(obj);
        if (thB == null) {
            k530.f("No exception for failed result");
            return null;
        }
        if ((thB instanceof ExecuteNetworkCall$ResponseBodyNotPresentException) || ((thB instanceof ExecuteNetworkCall$ResponseFailureException) && ((ExecuteNetworkCall$ResponseFailureException) thB).b == 404)) {
            return null;
        }
        throw thB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        arc arcVar;
        if (yk6Var instanceof arc) {
            arcVar = (arc) yk6Var;
            int i = arcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                arcVar.j = i - Level.ALL_INT;
            } else {
                arcVar = new arc(this, yk6Var);
            }
        } else {
            arcVar = new arc(this, yk6Var);
        }
        Object obj = arcVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = arcVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        brc brcVar = new brc(this, j, null);
        arcVar.j = 1;
        Object objB = this.b.b(brcVar, arcVar);
        return objB == vo6Var ? vo6Var : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        crc crcVar;
        if (yk6Var instanceof crc) {
            crcVar = (crc) yk6Var;
            int i = crcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                crcVar.j = i - Level.ALL_INT;
            } else {
                crcVar = new crc(this, yk6Var);
            }
        } else {
            crcVar = new crc(this, yk6Var);
        }
        Object obj = crcVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = crcVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        bhp bhpVar = bhp.Gallery;
        crcVar.j = 1;
        Object objF = f(j, bhpVar, crcVar);
        return objF == obj2 ? obj2 : objF;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        drc drcVar;
        if (yk6Var instanceof drc) {
            drcVar = (drc) yk6Var;
            int i = drcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                drcVar.j = i - Level.ALL_INT;
            } else {
                drcVar = new drc(this, yk6Var);
            }
        } else {
            drcVar = new drc(this, yk6Var);
        }
        Object obj = drcVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = drcVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        erc ercVar = new erc(this, j, null);
        drcVar.j = 1;
        Object objB = this.b.b(ercVar, drcVar);
        return objB == vo6Var ? vo6Var : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, yk6 yk6Var) {
        frc frcVar;
        if (yk6Var instanceof frc) {
            frcVar = (frc) yk6Var;
            int i = frcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                frcVar.j = i - Level.ALL_INT;
            } else {
                frcVar = new frc(this, yk6Var);
            }
        } else {
            frcVar = new frc(this, yk6Var);
        }
        Object obj = frcVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = frcVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        bhp bhpVar = bhp.TopSights;
        frcVar.j = 1;
        Object objF = f(j, bhpVar, frcVar);
        return objF == obj2 ? obj2 : objF;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, rfa rfaVar, yk6 yk6Var) {
        grc grcVar;
        if (yk6Var instanceof grc) {
            grcVar = (grc) yk6Var;
            int i = grcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                grcVar.j = i - Level.ALL_INT;
            } else {
                grcVar = new grc(this, yk6Var);
            }
        } else {
            grcVar = new grc(this, yk6Var);
        }
        Object obj = grcVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = grcVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        hrc hrcVar = new hrc(this, j, rfaVar, null);
        grcVar.j = 1;
        Object objB = this.b.b(hrcVar, grcVar);
        return objB == vo6Var ? vo6Var : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, bhp bhpVar, yk6 yk6Var) {
        irc ircVar;
        if (yk6Var instanceof irc) {
            ircVar = (irc) yk6Var;
            int i = ircVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ircVar.j = i - Level.ALL_INT;
            } else {
                ircVar = new irc(this, yk6Var);
            }
        } else {
            ircVar = new irc(this, yk6Var);
        }
        Object obj = ircVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ircVar.j;
        if (i2 != 0) {
            if (i2 == 1) {
                hzg.W(obj);
                return ((gct) obj).b;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        jrc jrcVar = new jrc(bhpVar, this, j, null);
        ircVar.j = 1;
        Object objB = this.b.b(jrcVar, ircVar);
        return objB == vo6Var ? vo6Var : objB;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x0208  */
    /* JADX WARN: Code duplicated, block: B:47:0x020a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0241  */
    /* JADX WARN: Code duplicated, block: B:51:0x0243  */
    /* JADX WARN: Code duplicated, block: B:54:0x027e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0280  */
    /* JADX WARN: Code duplicated, block: B:58:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:59:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object h(long j, yk6 yk6Var) {
        krc krcVar;
        et8 et8VarI;
        dt8 dt8Var;
        dt8 dt8Var2;
        dt8 dt8Var3;
        dt8 dt8Var4;
        dt8 dt8Var5;
        mrc mrcVar;
        long j2;
        long j3;
        nfa.a aVar;
        Object objG;
        nfa.a aVar2;
        dt8 dt8Var6;
        dt8 dt8Var7;
        dt8 dt8Var8;
        dt8 dt8Var9;
        dt8 dt8Var10;
        mrc mrcVar2;
        mfa.a aVar3;
        Object objG2;
        dt8 dt8Var11;
        dt8 dt8Var12;
        dt8 dt8Var13;
        dt8 dt8Var14;
        mfa.a aVar4;
        mrc mrcVar3;
        pfa.a aVar5;
        Object objG3;
        mfa.a aVar6;
        dt8 dt8Var15;
        dt8 dt8Var16;
        dt8 dt8Var17;
        nfa.a aVar7;
        pfa.a aVar8;
        mrc mrcVar4;
        pfa.a aVar9;
        Object objG4;
        dt8 dt8Var18;
        dt8 dt8Var19;
        pfa.a aVar10;
        mrc mrcVar5;
        pfa.a aVar11;
        Object objG5;
        long j4;
        pfa.a aVar12;
        ofa.a aVar13;
        Object objG6;
        ofa.a aVar14;
        pfa.a aVar15;
        pfa.a aVar16;
        mfa.a aVar17;
        nfa.a aVar18;
        io6 io6Var = this.d;
        to6 to6Var = this.c;
        if (yk6Var instanceof krc) {
            krcVar = (krc) yk6Var;
            int i = krcVar.y;
            if ((i & Level.ALL_INT) != 0) {
                krcVar.y = i - Level.ALL_INT;
            } else {
                krcVar = new krc(this, yk6Var);
            }
        } else {
            krcVar = new krc(this, yk6Var);
        }
        krc krcVar2 = krcVar;
        Object obj = krcVar2.w;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        Continuation continuation = null;
        try {
            switch (krcVar2.y) {
                case 0:
                    hzg.W(obj);
                    ect ectVar = gct.c;
                    et8 et8VarI2 = ln1.i(to6Var, io6Var, new lrc(continuation, this, j, (byte) 0), 2);
                    et8VarI = ln1.i(to6Var, io6Var, new lrc(continuation, this, j, (byte) 1), 2);
                    et8 et8VarI3 = ln1.i(to6Var, io6Var, new lrc(continuation, this, j, (byte) 2), 2);
                    et8 et8VarI4 = ln1.i(to6Var, io6Var, new lrc(continuation, this, j, (byte) 3), 2);
                    et8 et8VarI5 = ln1.i(to6Var, io6Var, new lrc(continuation, this, j, (byte) 4), 2);
                    et8 et8VarI6 = ln1.i(to6Var, io6Var, new lrc(continuation, this, j, (byte) 5), 2);
                    et8 et8VarI7 = ln1.i(to6Var, io6Var, new lrc(continuation, this, j, (byte) 6), 2);
                    krcVar2.j = this;
                    krcVar2.k = et8VarI;
                    krcVar2.l = et8VarI3;
                    krcVar2.m = et8VarI4;
                    krcVar2.n = et8VarI5;
                    krcVar2.o = et8VarI6;
                    krcVar2.p = et8VarI7;
                    krcVar2.h = j;
                    krcVar2.i = j;
                    krcVar2.y = 1;
                    Object objS = et8VarI2.s(krcVar2);
                    if (objS != vo6Var) {
                        dt8Var = et8VarI7;
                        obj = objS;
                        dt8Var2 = et8VarI3;
                        dt8Var3 = et8VarI4;
                        dt8Var4 = et8VarI6;
                        dt8Var5 = et8VarI5;
                        mrcVar = this;
                        j2 = j;
                        j3 = j2;
                        Object obj2 = ((gct) obj).b;
                        hzg.W(obj2);
                        aVar = (nfa.a) obj2;
                        krcVar2.j = mrcVar;
                        krcVar2.k = null;
                        krcVar2.l = dt8Var2;
                        krcVar2.m = dt8Var3;
                        krcVar2.n = dt8Var5;
                        krcVar2.o = dt8Var4;
                        krcVar2.p = dt8Var;
                        krcVar2.q = aVar;
                        krcVar2.r = mrcVar;
                        krcVar2.h = j3;
                        krcVar2.i = j2;
                        krcVar2.y = 2;
                        objG = et8VarI.g(krcVar2);
                        if (objG == vo6Var) {
                            aVar2 = aVar;
                            obj = objG;
                            dt8Var6 = dt8Var2;
                            dt8Var7 = dt8Var3;
                            dt8Var8 = dt8Var5;
                            dt8Var9 = dt8Var4;
                            dt8Var10 = dt8Var;
                            mrcVar2 = mrcVar;
                            Object obj3 = ((gct) obj).b;
                            mrcVar2.getClass();
                            aVar3 = (mfa.a) g(obj3);
                            krcVar2.j = mrcVar;
                            krcVar2.k = null;
                            krcVar2.l = null;
                            krcVar2.m = dt8Var7;
                            krcVar2.n = dt8Var8;
                            krcVar2.o = dt8Var9;
                            krcVar2.p = dt8Var10;
                            krcVar2.q = aVar2;
                            krcVar2.r = aVar3;
                            krcVar2.s = mrcVar;
                            krcVar2.h = j3;
                            krcVar2.i = j2;
                            krcVar2.y = 3;
                            objG2 = dt8Var6.g(krcVar2);
                            if (objG2 != vo6Var) {
                                dt8Var11 = dt8Var7;
                                dt8Var12 = dt8Var8;
                                dt8Var13 = dt8Var9;
                                dt8Var14 = dt8Var10;
                                aVar4 = aVar3;
                                obj = objG2;
                                mrcVar3 = mrcVar;
                                Object obj4 = ((gct) obj).b;
                                mrcVar3.getClass();
                                aVar5 = (pfa.a) g(obj4);
                                krcVar2.j = mrcVar;
                                krcVar2.k = null;
                                krcVar2.l = null;
                                krcVar2.m = null;
                                krcVar2.n = dt8Var12;
                                krcVar2.o = dt8Var13;
                                krcVar2.p = dt8Var14;
                                krcVar2.q = aVar2;
                                krcVar2.r = aVar4;
                                krcVar2.s = aVar5;
                                krcVar2.t = mrcVar;
                                krcVar2.h = j3;
                                krcVar2.i = j2;
                                krcVar2.y = 4;
                                objG3 = dt8Var11.g(krcVar2);
                                if (objG3 == vo6Var) {
                                    dt8 dt8Var20 = dt8Var14;
                                    aVar6 = aVar4;
                                    dt8Var15 = dt8Var20;
                                    dt8Var16 = dt8Var12;
                                    dt8Var17 = dt8Var13;
                                    aVar7 = aVar2;
                                    aVar8 = aVar5;
                                    obj = objG3;
                                    mrcVar4 = mrcVar;
                                    Object obj5 = ((gct) obj).b;
                                    mrcVar4.getClass();
                                    aVar9 = (pfa.a) g(obj5);
                                    krcVar2.j = null;
                                    krcVar2.k = null;
                                    krcVar2.l = null;
                                    krcVar2.m = null;
                                    krcVar2.n = null;
                                    krcVar2.o = dt8Var17;
                                    krcVar2.p = dt8Var15;
                                    krcVar2.q = aVar7;
                                    krcVar2.r = aVar6;
                                    krcVar2.s = aVar8;
                                    krcVar2.t = aVar9;
                                    krcVar2.u = mrcVar;
                                    krcVar2.h = j3;
                                    krcVar2.i = j2;
                                    krcVar2.y = 5;
                                    objG4 = dt8Var16.g(krcVar2);
                                    if (objG4 != vo6Var) {
                                        dt8Var18 = dt8Var17;
                                        dt8Var19 = dt8Var15;
                                        aVar10 = aVar9;
                                        obj = objG4;
                                        mrcVar5 = mrcVar;
                                        Object obj6 = ((gct) obj).b;
                                        mrcVar5.getClass();
                                        aVar11 = (pfa.a) g(obj6);
                                        krcVar2.j = null;
                                        krcVar2.k = null;
                                        krcVar2.l = null;
                                        krcVar2.m = null;
                                        krcVar2.n = null;
                                        krcVar2.o = null;
                                        krcVar2.p = dt8Var19;
                                        krcVar2.q = aVar7;
                                        krcVar2.r = aVar6;
                                        krcVar2.s = aVar8;
                                        krcVar2.t = aVar10;
                                        krcVar2.u = aVar11;
                                        krcVar2.h = j3;
                                        krcVar2.i = j2;
                                        krcVar2.y = 6;
                                        objG5 = dt8Var18.g(krcVar2);
                                        if (objG5 == vo6Var) {
                                            j4 = j3;
                                            aVar12 = aVar11;
                                            obj = objG5;
                                            long j5 = j4;
                                            Object obj7 = ((gct) obj).b;
                                            hzg.W(obj7);
                                            aVar13 = (ofa.a) obj7;
                                            krcVar2.j = null;
                                            krcVar2.k = null;
                                            krcVar2.l = null;
                                            krcVar2.m = null;
                                            krcVar2.n = null;
                                            krcVar2.o = null;
                                            krcVar2.p = null;
                                            krcVar2.q = aVar7;
                                            krcVar2.r = aVar6;
                                            krcVar2.s = aVar8;
                                            krcVar2.t = aVar10;
                                            krcVar2.u = aVar12;
                                            krcVar2.v = aVar13;
                                            krcVar2.h = j5;
                                            krcVar2.i = j2;
                                            krcVar2.y = 7;
                                            objG6 = dt8Var19.g(krcVar2);
                                            if (objG6 != vo6Var) {
                                                aVar14 = aVar13;
                                                obj = objG6;
                                                aVar15 = aVar12;
                                                aVar16 = aVar8;
                                                aVar17 = aVar6;
                                                aVar18 = aVar7;
                                                Object obj8 = ((gct) obj).b;
                                                hzg.W(obj8);
                                                return new z1e(j2, aVar18, aVar17, aVar16, aVar10, aVar15, aVar14, (ofa.a) obj8);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return vo6Var;
                case 1:
                    j2 = krcVar2.i;
                    j3 = krcVar2.h;
                    dt8Var = krcVar2.p;
                    dt8Var4 = krcVar2.o;
                    dt8Var5 = krcVar2.n;
                    dt8Var3 = krcVar2.m;
                    dt8Var2 = krcVar2.l;
                    et8VarI = krcVar2.k;
                    mrcVar = krcVar2.j;
                    hzg.W(obj);
                    Object obj9 = ((gct) obj).b;
                    hzg.W(obj9);
                    aVar = (nfa.a) obj9;
                    krcVar2.j = mrcVar;
                    krcVar2.k = null;
                    krcVar2.l = dt8Var2;
                    krcVar2.m = dt8Var3;
                    krcVar2.n = dt8Var5;
                    krcVar2.o = dt8Var4;
                    krcVar2.p = dt8Var;
                    krcVar2.q = aVar;
                    krcVar2.r = mrcVar;
                    krcVar2.h = j3;
                    krcVar2.i = j2;
                    krcVar2.y = 2;
                    objG = et8VarI.g(krcVar2);
                    if (objG == vo6Var) {
                        aVar2 = aVar;
                        obj = objG;
                        dt8Var6 = dt8Var2;
                        dt8Var7 = dt8Var3;
                        dt8Var8 = dt8Var5;
                        dt8Var9 = dt8Var4;
                        dt8Var10 = dt8Var;
                        mrcVar2 = mrcVar;
                        Object obj10 = ((gct) obj).b;
                        mrcVar2.getClass();
                        aVar3 = (mfa.a) g(obj10);
                        krcVar2.j = mrcVar;
                        krcVar2.k = null;
                        krcVar2.l = null;
                        krcVar2.m = dt8Var7;
                        krcVar2.n = dt8Var8;
                        krcVar2.o = dt8Var9;
                        krcVar2.p = dt8Var10;
                        krcVar2.q = aVar2;
                        krcVar2.r = aVar3;
                        krcVar2.s = mrcVar;
                        krcVar2.h = j3;
                        krcVar2.i = j2;
                        krcVar2.y = 3;
                        objG2 = dt8Var6.g(krcVar2);
                        if (objG2 != vo6Var) {
                            dt8Var11 = dt8Var7;
                            dt8Var12 = dt8Var8;
                            dt8Var13 = dt8Var9;
                            dt8Var14 = dt8Var10;
                            aVar4 = aVar3;
                            obj = objG2;
                            mrcVar3 = mrcVar;
                            Object obj11 = ((gct) obj).b;
                            mrcVar3.getClass();
                            aVar5 = (pfa.a) g(obj11);
                            krcVar2.j = mrcVar;
                            krcVar2.k = null;
                            krcVar2.l = null;
                            krcVar2.m = null;
                            krcVar2.n = dt8Var12;
                            krcVar2.o = dt8Var13;
                            krcVar2.p = dt8Var14;
                            krcVar2.q = aVar2;
                            krcVar2.r = aVar4;
                            krcVar2.s = aVar5;
                            krcVar2.t = mrcVar;
                            krcVar2.h = j3;
                            krcVar2.i = j2;
                            krcVar2.y = 4;
                            objG3 = dt8Var11.g(krcVar2);
                            if (objG3 == vo6Var) {
                                dt8 dt8Var21 = dt8Var14;
                                aVar6 = aVar4;
                                dt8Var15 = dt8Var21;
                                dt8Var16 = dt8Var12;
                                dt8Var17 = dt8Var13;
                                aVar7 = aVar2;
                                aVar8 = aVar5;
                                obj = objG3;
                                mrcVar4 = mrcVar;
                                Object obj12 = ((gct) obj).b;
                                mrcVar4.getClass();
                                aVar9 = (pfa.a) g(obj12);
                                krcVar2.j = null;
                                krcVar2.k = null;
                                krcVar2.l = null;
                                krcVar2.m = null;
                                krcVar2.n = null;
                                krcVar2.o = dt8Var17;
                                krcVar2.p = dt8Var15;
                                krcVar2.q = aVar7;
                                krcVar2.r = aVar6;
                                krcVar2.s = aVar8;
                                krcVar2.t = aVar9;
                                krcVar2.u = mrcVar;
                                krcVar2.h = j3;
                                krcVar2.i = j2;
                                krcVar2.y = 5;
                                objG4 = dt8Var16.g(krcVar2);
                                if (objG4 != vo6Var) {
                                    dt8Var18 = dt8Var17;
                                    dt8Var19 = dt8Var15;
                                    aVar10 = aVar9;
                                    obj = objG4;
                                    mrcVar5 = mrcVar;
                                    Object obj13 = ((gct) obj).b;
                                    mrcVar5.getClass();
                                    aVar11 = (pfa.a) g(obj13);
                                    krcVar2.j = null;
                                    krcVar2.k = null;
                                    krcVar2.l = null;
                                    krcVar2.m = null;
                                    krcVar2.n = null;
                                    krcVar2.o = null;
                                    krcVar2.p = dt8Var19;
                                    krcVar2.q = aVar7;
                                    krcVar2.r = aVar6;
                                    krcVar2.s = aVar8;
                                    krcVar2.t = aVar10;
                                    krcVar2.u = aVar11;
                                    krcVar2.h = j3;
                                    krcVar2.i = j2;
                                    krcVar2.y = 6;
                                    objG5 = dt8Var18.g(krcVar2);
                                    if (objG5 == vo6Var) {
                                        j4 = j3;
                                        aVar12 = aVar11;
                                        obj = objG5;
                                        long j6 = j4;
                                        Object obj14 = ((gct) obj).b;
                                        hzg.W(obj14);
                                        aVar13 = (ofa.a) obj14;
                                        krcVar2.j = null;
                                        krcVar2.k = null;
                                        krcVar2.l = null;
                                        krcVar2.m = null;
                                        krcVar2.n = null;
                                        krcVar2.o = null;
                                        krcVar2.p = null;
                                        krcVar2.q = aVar7;
                                        krcVar2.r = aVar6;
                                        krcVar2.s = aVar8;
                                        krcVar2.t = aVar10;
                                        krcVar2.u = aVar12;
                                        krcVar2.v = aVar13;
                                        krcVar2.h = j6;
                                        krcVar2.i = j2;
                                        krcVar2.y = 7;
                                        objG6 = dt8Var19.g(krcVar2);
                                        if (objG6 != vo6Var) {
                                            aVar14 = aVar13;
                                            obj = objG6;
                                            aVar15 = aVar12;
                                            aVar16 = aVar8;
                                            aVar17 = aVar6;
                                            aVar18 = aVar7;
                                            Object obj15 = ((gct) obj).b;
                                            hzg.W(obj15);
                                            return new z1e(j2, aVar18, aVar17, aVar16, aVar10, aVar15, aVar14, (ofa.a) obj15);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return vo6Var;
                case 2:
                    j2 = krcVar2.i;
                    j3 = krcVar2.h;
                    mrcVar2 = (mrc) krcVar2.r;
                    nfa.a aVar19 = krcVar2.q;
                    dt8 dt8Var22 = krcVar2.p;
                    dt8Var9 = krcVar2.o;
                    dt8Var8 = krcVar2.n;
                    dt8Var7 = krcVar2.m;
                    dt8Var6 = krcVar2.l;
                    mrcVar = krcVar2.j;
                    hzg.W(obj);
                    aVar2 = aVar19;
                    dt8Var10 = dt8Var22;
                    Object obj16 = ((gct) obj).b;
                    mrcVar2.getClass();
                    aVar3 = (mfa.a) g(obj16);
                    krcVar2.j = mrcVar;
                    krcVar2.k = null;
                    krcVar2.l = null;
                    krcVar2.m = dt8Var7;
                    krcVar2.n = dt8Var8;
                    krcVar2.o = dt8Var9;
                    krcVar2.p = dt8Var10;
                    krcVar2.q = aVar2;
                    krcVar2.r = aVar3;
                    krcVar2.s = mrcVar;
                    krcVar2.h = j3;
                    krcVar2.i = j2;
                    krcVar2.y = 3;
                    objG2 = dt8Var6.g(krcVar2);
                    if (objG2 != vo6Var) {
                        dt8Var11 = dt8Var7;
                        dt8Var12 = dt8Var8;
                        dt8Var13 = dt8Var9;
                        dt8Var14 = dt8Var10;
                        aVar4 = aVar3;
                        obj = objG2;
                        mrcVar3 = mrcVar;
                        Object obj17 = ((gct) obj).b;
                        mrcVar3.getClass();
                        aVar5 = (pfa.a) g(obj17);
                        krcVar2.j = mrcVar;
                        krcVar2.k = null;
                        krcVar2.l = null;
                        krcVar2.m = null;
                        krcVar2.n = dt8Var12;
                        krcVar2.o = dt8Var13;
                        krcVar2.p = dt8Var14;
                        krcVar2.q = aVar2;
                        krcVar2.r = aVar4;
                        krcVar2.s = aVar5;
                        krcVar2.t = mrcVar;
                        krcVar2.h = j3;
                        krcVar2.i = j2;
                        krcVar2.y = 4;
                        objG3 = dt8Var11.g(krcVar2);
                        if (objG3 == vo6Var) {
                            dt8 dt8Var23 = dt8Var14;
                            aVar6 = aVar4;
                            dt8Var15 = dt8Var23;
                            dt8Var16 = dt8Var12;
                            dt8Var17 = dt8Var13;
                            aVar7 = aVar2;
                            aVar8 = aVar5;
                            obj = objG3;
                            mrcVar4 = mrcVar;
                            Object obj18 = ((gct) obj).b;
                            mrcVar4.getClass();
                            aVar9 = (pfa.a) g(obj18);
                            krcVar2.j = null;
                            krcVar2.k = null;
                            krcVar2.l = null;
                            krcVar2.m = null;
                            krcVar2.n = null;
                            krcVar2.o = dt8Var17;
                            krcVar2.p = dt8Var15;
                            krcVar2.q = aVar7;
                            krcVar2.r = aVar6;
                            krcVar2.s = aVar8;
                            krcVar2.t = aVar9;
                            krcVar2.u = mrcVar;
                            krcVar2.h = j3;
                            krcVar2.i = j2;
                            krcVar2.y = 5;
                            objG4 = dt8Var16.g(krcVar2);
                            if (objG4 != vo6Var) {
                                dt8Var18 = dt8Var17;
                                dt8Var19 = dt8Var15;
                                aVar10 = aVar9;
                                obj = objG4;
                                mrcVar5 = mrcVar;
                                Object obj19 = ((gct) obj).b;
                                mrcVar5.getClass();
                                aVar11 = (pfa.a) g(obj19);
                                krcVar2.j = null;
                                krcVar2.k = null;
                                krcVar2.l = null;
                                krcVar2.m = null;
                                krcVar2.n = null;
                                krcVar2.o = null;
                                krcVar2.p = dt8Var19;
                                krcVar2.q = aVar7;
                                krcVar2.r = aVar6;
                                krcVar2.s = aVar8;
                                krcVar2.t = aVar10;
                                krcVar2.u = aVar11;
                                krcVar2.h = j3;
                                krcVar2.i = j2;
                                krcVar2.y = 6;
                                objG5 = dt8Var18.g(krcVar2);
                                if (objG5 == vo6Var) {
                                    j4 = j3;
                                    aVar12 = aVar11;
                                    obj = objG5;
                                    long j7 = j4;
                                    Object obj110 = ((gct) obj).b;
                                    hzg.W(obj110);
                                    aVar13 = (ofa.a) obj110;
                                    krcVar2.j = null;
                                    krcVar2.k = null;
                                    krcVar2.l = null;
                                    krcVar2.m = null;
                                    krcVar2.n = null;
                                    krcVar2.o = null;
                                    krcVar2.p = null;
                                    krcVar2.q = aVar7;
                                    krcVar2.r = aVar6;
                                    krcVar2.s = aVar8;
                                    krcVar2.t = aVar10;
                                    krcVar2.u = aVar12;
                                    krcVar2.v = aVar13;
                                    krcVar2.h = j7;
                                    krcVar2.i = j2;
                                    krcVar2.y = 7;
                                    objG6 = dt8Var19.g(krcVar2);
                                    if (objG6 != vo6Var) {
                                        aVar14 = aVar13;
                                        obj = objG6;
                                        aVar15 = aVar12;
                                        aVar16 = aVar8;
                                        aVar17 = aVar6;
                                        aVar18 = aVar7;
                                        Object obj111 = ((gct) obj).b;
                                        hzg.W(obj111);
                                        return new z1e(j2, aVar18, aVar17, aVar16, aVar10, aVar15, aVar14, (ofa.a) obj111);
                                    }
                                }
                            }
                        }
                    }
                    return vo6Var;
                case 3:
                    j2 = krcVar2.i;
                    j3 = krcVar2.h;
                    mrcVar3 = (mrc) krcVar2.s;
                    aVar4 = (mfa.a) krcVar2.r;
                    aVar2 = krcVar2.q;
                    dt8Var14 = krcVar2.p;
                    dt8Var13 = krcVar2.o;
                    dt8Var12 = krcVar2.n;
                    dt8Var11 = krcVar2.m;
                    mrcVar = krcVar2.j;
                    hzg.W(obj);
                    Object obj112 = ((gct) obj).b;
                    mrcVar3.getClass();
                    aVar5 = (pfa.a) g(obj112);
                    krcVar2.j = mrcVar;
                    krcVar2.k = null;
                    krcVar2.l = null;
                    krcVar2.m = null;
                    krcVar2.n = dt8Var12;
                    krcVar2.o = dt8Var13;
                    krcVar2.p = dt8Var14;
                    krcVar2.q = aVar2;
                    krcVar2.r = aVar4;
                    krcVar2.s = aVar5;
                    krcVar2.t = mrcVar;
                    krcVar2.h = j3;
                    krcVar2.i = j2;
                    krcVar2.y = 4;
                    objG3 = dt8Var11.g(krcVar2);
                    if (objG3 == vo6Var) {
                        dt8 dt8Var24 = dt8Var14;
                        aVar6 = aVar4;
                        dt8Var15 = dt8Var24;
                        dt8Var16 = dt8Var12;
                        dt8Var17 = dt8Var13;
                        aVar7 = aVar2;
                        aVar8 = aVar5;
                        obj = objG3;
                        mrcVar4 = mrcVar;
                        Object obj113 = ((gct) obj).b;
                        mrcVar4.getClass();
                        aVar9 = (pfa.a) g(obj113);
                        krcVar2.j = null;
                        krcVar2.k = null;
                        krcVar2.l = null;
                        krcVar2.m = null;
                        krcVar2.n = null;
                        krcVar2.o = dt8Var17;
                        krcVar2.p = dt8Var15;
                        krcVar2.q = aVar7;
                        krcVar2.r = aVar6;
                        krcVar2.s = aVar8;
                        krcVar2.t = aVar9;
                        krcVar2.u = mrcVar;
                        krcVar2.h = j3;
                        krcVar2.i = j2;
                        krcVar2.y = 5;
                        objG4 = dt8Var16.g(krcVar2);
                        if (objG4 != vo6Var) {
                            dt8Var18 = dt8Var17;
                            dt8Var19 = dt8Var15;
                            aVar10 = aVar9;
                            obj = objG4;
                            mrcVar5 = mrcVar;
                            Object obj114 = ((gct) obj).b;
                            mrcVar5.getClass();
                            aVar11 = (pfa.a) g(obj114);
                            krcVar2.j = null;
                            krcVar2.k = null;
                            krcVar2.l = null;
                            krcVar2.m = null;
                            krcVar2.n = null;
                            krcVar2.o = null;
                            krcVar2.p = dt8Var19;
                            krcVar2.q = aVar7;
                            krcVar2.r = aVar6;
                            krcVar2.s = aVar8;
                            krcVar2.t = aVar10;
                            krcVar2.u = aVar11;
                            krcVar2.h = j3;
                            krcVar2.i = j2;
                            krcVar2.y = 6;
                            objG5 = dt8Var18.g(krcVar2);
                            if (objG5 == vo6Var) {
                                j4 = j3;
                                aVar12 = aVar11;
                                obj = objG5;
                                long j8 = j4;
                                Object obj115 = ((gct) obj).b;
                                hzg.W(obj115);
                                aVar13 = (ofa.a) obj115;
                                krcVar2.j = null;
                                krcVar2.k = null;
                                krcVar2.l = null;
                                krcVar2.m = null;
                                krcVar2.n = null;
                                krcVar2.o = null;
                                krcVar2.p = null;
                                krcVar2.q = aVar7;
                                krcVar2.r = aVar6;
                                krcVar2.s = aVar8;
                                krcVar2.t = aVar10;
                                krcVar2.u = aVar12;
                                krcVar2.v = aVar13;
                                krcVar2.h = j8;
                                krcVar2.i = j2;
                                krcVar2.y = 7;
                                objG6 = dt8Var19.g(krcVar2);
                                if (objG6 != vo6Var) {
                                    aVar14 = aVar13;
                                    obj = objG6;
                                    aVar15 = aVar12;
                                    aVar16 = aVar8;
                                    aVar17 = aVar6;
                                    aVar18 = aVar7;
                                    Object obj116 = ((gct) obj).b;
                                    hzg.W(obj116);
                                    return new z1e(j2, aVar18, aVar17, aVar16, aVar10, aVar15, aVar14, (ofa.a) obj116);
                                }
                            }
                        }
                    }
                    return vo6Var;
                case 4:
                    j2 = krcVar2.i;
                    j3 = krcVar2.h;
                    mrcVar4 = (mrc) krcVar2.t;
                    pfa.a aVar20 = (pfa.a) krcVar2.s;
                    mfa.a aVar21 = (mfa.a) krcVar2.r;
                    nfa.a aVar22 = krcVar2.q;
                    dt8 dt8Var25 = krcVar2.p;
                    dt8Var17 = krcVar2.o;
                    dt8Var16 = krcVar2.n;
                    mrcVar = krcVar2.j;
                    hzg.W(obj);
                    aVar8 = aVar20;
                    dt8Var15 = dt8Var25;
                    aVar7 = aVar22;
                    aVar6 = aVar21;
                    Object obj117 = ((gct) obj).b;
                    mrcVar4.getClass();
                    aVar9 = (pfa.a) g(obj117);
                    krcVar2.j = null;
                    krcVar2.k = null;
                    krcVar2.l = null;
                    krcVar2.m = null;
                    krcVar2.n = null;
                    krcVar2.o = dt8Var17;
                    krcVar2.p = dt8Var15;
                    krcVar2.q = aVar7;
                    krcVar2.r = aVar6;
                    krcVar2.s = aVar8;
                    krcVar2.t = aVar9;
                    krcVar2.u = mrcVar;
                    krcVar2.h = j3;
                    krcVar2.i = j2;
                    krcVar2.y = 5;
                    objG4 = dt8Var16.g(krcVar2);
                    if (objG4 != vo6Var) {
                        dt8Var18 = dt8Var17;
                        dt8Var19 = dt8Var15;
                        aVar10 = aVar9;
                        obj = objG4;
                        mrcVar5 = mrcVar;
                        Object obj118 = ((gct) obj).b;
                        mrcVar5.getClass();
                        aVar11 = (pfa.a) g(obj118);
                        krcVar2.j = null;
                        krcVar2.k = null;
                        krcVar2.l = null;
                        krcVar2.m = null;
                        krcVar2.n = null;
                        krcVar2.o = null;
                        krcVar2.p = dt8Var19;
                        krcVar2.q = aVar7;
                        krcVar2.r = aVar6;
                        krcVar2.s = aVar8;
                        krcVar2.t = aVar10;
                        krcVar2.u = aVar11;
                        krcVar2.h = j3;
                        krcVar2.i = j2;
                        krcVar2.y = 6;
                        objG5 = dt8Var18.g(krcVar2);
                        if (objG5 == vo6Var) {
                            j4 = j3;
                            aVar12 = aVar11;
                            obj = objG5;
                            long j9 = j4;
                            Object obj119 = ((gct) obj).b;
                            hzg.W(obj119);
                            aVar13 = (ofa.a) obj119;
                            krcVar2.j = null;
                            krcVar2.k = null;
                            krcVar2.l = null;
                            krcVar2.m = null;
                            krcVar2.n = null;
                            krcVar2.o = null;
                            krcVar2.p = null;
                            krcVar2.q = aVar7;
                            krcVar2.r = aVar6;
                            krcVar2.s = aVar8;
                            krcVar2.t = aVar10;
                            krcVar2.u = aVar12;
                            krcVar2.v = aVar13;
                            krcVar2.h = j9;
                            krcVar2.i = j2;
                            krcVar2.y = 7;
                            objG6 = dt8Var19.g(krcVar2);
                            if (objG6 != vo6Var) {
                                aVar14 = aVar13;
                                obj = objG6;
                                aVar15 = aVar12;
                                aVar16 = aVar8;
                                aVar17 = aVar6;
                                aVar18 = aVar7;
                                Object obj1110 = ((gct) obj).b;
                                hzg.W(obj1110);
                                return new z1e(j2, aVar18, aVar17, aVar16, aVar10, aVar15, aVar14, (ofa.a) obj1110);
                            }
                        }
                    }
                    return vo6Var;
                case 5:
                    j2 = krcVar2.i;
                    j3 = krcVar2.h;
                    mrcVar5 = (mrc) krcVar2.u;
                    aVar10 = (pfa.a) krcVar2.t;
                    aVar8 = (pfa.a) krcVar2.s;
                    aVar6 = (mfa.a) krcVar2.r;
                    aVar7 = krcVar2.q;
                    dt8Var19 = krcVar2.p;
                    dt8Var18 = krcVar2.o;
                    hzg.W(obj);
                    Object obj1111 = ((gct) obj).b;
                    mrcVar5.getClass();
                    aVar11 = (pfa.a) g(obj1111);
                    krcVar2.j = null;
                    krcVar2.k = null;
                    krcVar2.l = null;
                    krcVar2.m = null;
                    krcVar2.n = null;
                    krcVar2.o = null;
                    krcVar2.p = dt8Var19;
                    krcVar2.q = aVar7;
                    krcVar2.r = aVar6;
                    krcVar2.s = aVar8;
                    krcVar2.t = aVar10;
                    krcVar2.u = aVar11;
                    krcVar2.h = j3;
                    krcVar2.i = j2;
                    krcVar2.y = 6;
                    objG5 = dt8Var18.g(krcVar2);
                    if (objG5 == vo6Var) {
                        j4 = j3;
                        aVar12 = aVar11;
                        obj = objG5;
                        long j10 = j4;
                        Object obj1112 = ((gct) obj).b;
                        hzg.W(obj1112);
                        aVar13 = (ofa.a) obj1112;
                        krcVar2.j = null;
                        krcVar2.k = null;
                        krcVar2.l = null;
                        krcVar2.m = null;
                        krcVar2.n = null;
                        krcVar2.o = null;
                        krcVar2.p = null;
                        krcVar2.q = aVar7;
                        krcVar2.r = aVar6;
                        krcVar2.s = aVar8;
                        krcVar2.t = aVar10;
                        krcVar2.u = aVar12;
                        krcVar2.v = aVar13;
                        krcVar2.h = j10;
                        krcVar2.i = j2;
                        krcVar2.y = 7;
                        objG6 = dt8Var19.g(krcVar2);
                        if (objG6 != vo6Var) {
                            aVar14 = aVar13;
                            obj = objG6;
                            aVar15 = aVar12;
                            aVar16 = aVar8;
                            aVar17 = aVar6;
                            aVar18 = aVar7;
                            Object obj1113 = ((gct) obj).b;
                            hzg.W(obj1113);
                            return new z1e(j2, aVar18, aVar17, aVar16, aVar10, aVar15, aVar14, (ofa.a) obj1113);
                        }
                    }
                    return vo6Var;
                case 6:
                    j2 = krcVar2.i;
                    long j11 = krcVar2.h;
                    pfa.a aVar23 = (pfa.a) krcVar2.u;
                    aVar10 = (pfa.a) krcVar2.t;
                    aVar8 = (pfa.a) krcVar2.s;
                    aVar6 = (mfa.a) krcVar2.r;
                    aVar7 = krcVar2.q;
                    dt8Var19 = krcVar2.p;
                    hzg.W(obj);
                    j4 = j11;
                    aVar12 = aVar23;
                    long j12 = j4;
                    Object obj1114 = ((gct) obj).b;
                    hzg.W(obj1114);
                    aVar13 = (ofa.a) obj1114;
                    krcVar2.j = null;
                    krcVar2.k = null;
                    krcVar2.l = null;
                    krcVar2.m = null;
                    krcVar2.n = null;
                    krcVar2.o = null;
                    krcVar2.p = null;
                    krcVar2.q = aVar7;
                    krcVar2.r = aVar6;
                    krcVar2.s = aVar8;
                    krcVar2.t = aVar10;
                    krcVar2.u = aVar12;
                    krcVar2.v = aVar13;
                    krcVar2.h = j12;
                    krcVar2.i = j2;
                    krcVar2.y = 7;
                    objG6 = dt8Var19.g(krcVar2);
                    if (objG6 != vo6Var) {
                        aVar14 = aVar13;
                        obj = objG6;
                        aVar15 = aVar12;
                        aVar16 = aVar8;
                        aVar17 = aVar6;
                        aVar18 = aVar7;
                        Object obj1115 = ((gct) obj).b;
                        hzg.W(obj1115);
                        return new z1e(j2, aVar18, aVar17, aVar16, aVar10, aVar15, aVar14, (ofa.a) obj1115);
                    }
                    return vo6Var;
                case 7:
                    long j13 = krcVar2.i;
                    ofa.a aVar24 = krcVar2.v;
                    pfa.a aVar25 = (pfa.a) krcVar2.u;
                    pfa.a aVar26 = (pfa.a) krcVar2.t;
                    aVar16 = (pfa.a) krcVar2.s;
                    mfa.a aVar27 = (mfa.a) krcVar2.r;
                    nfa.a aVar28 = krcVar2.q;
                    hzg.W(obj);
                    aVar15 = aVar25;
                    aVar18 = aVar28;
                    aVar10 = aVar26;
                    aVar17 = aVar27;
                    aVar14 = aVar24;
                    j2 = j13;
                    Object obj1116 = ((gct) obj).b;
                    hzg.W(obj1116);
                    return new z1e(j2, aVar18, aVar17, aVar16, aVar10, aVar15, aVar14, (ofa.a) obj1116);
                default:
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
