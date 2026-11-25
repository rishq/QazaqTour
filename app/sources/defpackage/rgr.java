package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class rgr {
    public static final o7l a = phw.a(l7l.b, 167.0f, 104.0f);

    public static final void a(lfr lfrVar, rfr rfrVar, Integer num, Function2 function2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(983288821);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(lfrVar) : wceVar2.j(lfrVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar2.h(rfrVar) : wceVar2.j(rfrVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(num) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zH = wceVar2.h(lfrVar.a);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                tfg tfgVar = lfrVar.a;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((kfr) it.next()).a);
                }
                objO0 = isg.c0(arrayList);
                wceVar2.R0(objO0);
            }
            tfg tfgVar2 = (tfg) objO0;
            a13 a13Var = a13.a;
            tfg tfgVar3 = lfrVar.b;
            float fC = rfrVar.c();
            int i3 = i2 >> 3;
            f13 f13VarA = rfrVar.a(wceVar2);
            r03 r03VarB = rfrVar.b();
            boolean z = ((i2 & 14) == 4 || ((i2 & 8) != 0 && wceVar2.j(lfrVar))) | ((i2 & 7168) == 2048);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new yyq(lfrVar, function2, (byte) 4);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            a13Var.a(tfgVar2, tfgVar3, o7lVar, fC, 4.0f, 24.0f, 88.0f, f13VarA, r03VarB, null, null, num, (Function1) objO1, wceVar, ((i2 >> 6) & 896) | 1794048, i3 & SyslogConstants.LOG_ALERT, 1536);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) lfrVar, (Object) rfrVar, (Object) num, (Object) function2, (Object) o7lVar, i, (byte) 9);
        }
    }

    public static final void b(mfr mfrVar, Integer num, Integer num2, Function1 function1, Function2 function2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function1 function3;
        wce wceVar;
        Object gmqVar;
        pk5 pk5Var;
        yp8 yp8Var;
        mfr mfrVar2 = mfrVar;
        int i3 = mfrVar2.d;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-172777048);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(mfrVar2) : wceVar2.j(mfrVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(num) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(num2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function3 = function1;
            i2 |= wceVar2.j(function3) ? 2048 : 1024;
        } else {
            function3 = function1;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i4 = i2;
        boolean z = true;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            wceVar2.A0(1464989789, wceVar2.b0(Integer.valueOf(mfrVar2.c), num));
            int i5 = i4 & 14;
            boolean z2 = i5 == 4 || ((i4 & 8) != 0 && wceVar2.j(mfrVar2));
            Object objO0 = wceVar2.o0();
            boolean z3 = z2;
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO0 == pk5Var2) {
                objO0 = new w8r(mfrVar2, (byte) 3);
                wceVar2.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(i3, 0, 2, wceVar2, (Function0) objO0);
            wceVar2.w(false);
            Integer numValueOf = Integer.valueOf(i3);
            boolean zH = wceVar2.h(yp8VarB) | (i5 == 4 || ((i4 & 8) != 0 && wceVar2.j(mfrVar2))) | ((i4 & 7168) == 2048);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var2) {
                pk5Var = pk5Var2;
                gmqVar = new gmq((Object) yp8VarB, (Object) mfrVar, (Object) function3, (Continuation) null, (byte) 5);
                yp8Var = yp8VarB;
                mfrVar2 = mfrVar;
                wceVar2.R0(gmqVar);
            } else {
                pk5Var = pk5Var2;
                gmqVar = objO1;
                yp8Var = yp8VarB;
            }
            isg.m(yp8Var, numValueOf, (Function2) gmqVar, wceVar2);
            if (i5 != 4 && ((i4 & 8) == 0 || !wceVar2.j(mfrVar2))) {
                z = false;
            }
            Object objO2 = wceVar2.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new ucr(mfrVar2, (byte) 2);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            ln1.c(yp8Var, o7lVar, null, null, 0, 0.0f, null, null, false, (Function1) objO2, null, null, null, szr.K(1019485161, wceVar2, new nb((Object) mfrVar2, (Object) num2, (Object) function2, (byte) 17)), wceVar, (i4 >> 12) & SyslogConstants.LOG_ALERT, 24576, 15356);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr(mfrVar2, num, num2, function1, function2, o7lVar, i, HttpConstants.CR);
        }
    }

    public static final void c(tfr tfrVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1715934748);
        int i2 = i | (wceVar.h(tfrVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ia3 ia3Var = jy9.p;
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(phw.e(l7lVar, 1.0f), 24.0f);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            q8g.a(cn3.o0(R.drawable.illustration_denali_shroom, wceVar, 0), null, phw.n(l7lVar, 70.0f), l29Var.d(wceVar), wceVar, 440, 0);
            vlf.u.I(tfrVar.a, ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 32.0f, 5), new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24624, 0, 992);
            j740.b(y05.a, tfrVar.b, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(918098538, wceVar, new kn(function0, (byte) 21)), wceVar, 1600518, 18);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(tfrVar, function0, i, (byte) 27);
        }
    }

    public static final void d(sfr sfrVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1337673945);
        int i2 = (wceVar.h(sfrVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            for (jfr jfrVar : sfrVar.a.b) {
                boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(jfrVar);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new ngr(function1, jfrVar, (byte) 0);
                    wceVar.R0(objO0);
                }
                ifr.a(jfrVar, (Function0) objO0, a, wceVar, 392);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(sfrVar, function1, i, (byte) 26);
        }
    }

    public static final void e(ce8 ce8Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-640098373);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? wceVar.h(ce8Var) : wceVar.j(ce8Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarG0 = ut3.G0(l7l.b, 24.0f, 32.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.progress_title);
            riy riyVar = riy.Size400;
            mx8 mx8Var = zfx.a;
            vlfVar.y(bpyVar, null, null, o29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            if (ce8Var == null) {
                wceVar.F0(1429197176);
                wceVar.w(false);
            } else {
                wceVar.F0(1429197177);
                vlfVar.y(ce8Var.b, null, null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(ce8Var, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00da  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109  */
    /* JADX WARN: Code duplicated, block: B:91:0x012c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0130  */
    /* JADX WARN: Code duplicated, block: B:95:0x0186  */
    /* JADX WARN: Code duplicated, block: B:98:0x0192  */
    public static final void f(final w820 w820Var, final Function1 function1, final Function1 function2, final Function2 function3, final Function1 function4, final Function0 function0, Function0 function5, o7l o7lVar, int i, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        Function1 function6;
        Function2 function7;
        Function1 function8;
        Function0 function9;
        o7l o7lVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        Function0 function10;
        wce wceVar;
        final o7l o7lVar3;
        final int i9;
        f6s f6sVarE;
        vuh vuhVar;
        w820Var.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function0.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-963369878);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(w820Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function6 = function2;
            i4 |= wceVar2.j(function6) ? 256 : 128;
        } else {
            function6 = function2;
        }
        if ((i2 & 3072) == 0) {
            function7 = function3;
            i4 |= wceVar2.j(function7) ? 2048 : 1024;
        } else {
            function7 = function3;
        }
        if ((i2 & 24576) == 0) {
            function8 = function4;
            i4 |= wceVar2.j(function8) ? 16384 : 8192;
        } else {
            function8 = function4;
        }
        if ((196608 & i2) == 0) {
            function9 = function0;
            i4 |= wceVar2.j(function9) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function9 = function0;
        }
        if ((1572864 & i2) == 0) {
            i4 |= wceVar2.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i10 = i3 & 128;
        if (i10 == 0) {
            if ((12582912 & i2) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 8388608 : 4194304;
            }
            i5 = i3 & 256;
            if (i5 != 0) {
                if ((100663296 & i2) == 0) {
                    i6 = i;
                    if (wceVar2.f(i6)) {
                        i7 = 67108864;
                    } else {
                        i7 = 33554432;
                    }
                    i4 |= i7;
                }
                i8 = i4;
                if ((38347923 & i4) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i8 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVar2);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    lnh lnhVar = w820Var.d;
                    gh5 gh5Var = sm30.e;
                    function10 = function5;
                    gh5 gh5VarK = szr.K(-594417067, wceVar2, new cgm(i6, function10));
                    gh5 gh5VarK2 = szr.K(1914314655, wceVar2, new dl4((Object) w820Var, (Object) function1, (Object) function6, (Object) function7, (Object) function8, (Object) function9, (byte) 11));
                    wceVar = wceVar2;
                    khg.k(lnhVar, gh5Var, gh5VarK, gh5VarK2, wceVar, 3504);
                    wceVar.w(true);
                } else {
                    function10 = function5;
                    wceVar = wceVar2;
                    wceVar.w0();
                }
                o7lVar3 = o7lVar2;
                i9 = i6;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final Function0 function11 = function10;
                    f6sVarE.d = new Function2() { // from class: ogr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            rgr.f(w820Var, function1, function2, function3, function4, function0, function11, o7lVar3, i9, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 100663296;
            i6 = i;
            i8 = i4;
            if ((38347923 & i4) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i8 & 1, z)) {
                if (i10 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                mok mokVarC2 = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, o7lVar2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC2, ik5.g);
                h7z.f(wceVar2, q2qVarP2, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF2, ik5.d);
                lnh lnhVar2 = w820Var.d;
                gh5 gh5Var2 = sm30.e;
                function10 = function5;
                gh5 gh5VarK3 = szr.K(-594417067, wceVar2, new cgm(i6, function10));
                gh5 gh5VarK4 = szr.K(1914314655, wceVar2, new dl4((Object) w820Var, (Object) function1, (Object) function6, (Object) function7, (Object) function8, (Object) function9, (byte) 11));
                wceVar = wceVar2;
                khg.k(lnhVar2, gh5Var2, gh5VarK3, gh5VarK4, wceVar, 3504);
                wceVar.w(true);
            } else {
                function10 = function5;
                wceVar = wceVar2;
                wceVar.w0();
            }
            o7lVar3 = o7lVar2;
            i9 = i6;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final Function0 function12 = function10;
                f6sVarE.d = new Function2() { // from class: ogr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rgr.f(w820Var, function1, function2, function3, function4, function0, function12, o7lVar3, i9, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 12582912;
        o7lVar2 = o7lVar;
        i5 = i3 & 256;
        if (i5 != 0) {
            if ((100663296 & i2) == 0) {
                i6 = i;
                if (wceVar2.f(i6)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i4 |= i7;
            }
            i8 = i4;
            if ((38347923 & i4) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i8 & 1, z)) {
                if (i10 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                mok mokVarC3 = rj3.c(jy9.c, false);
                int iHashCode3 = Long.hashCode(wceVar2.T);
                q2q q2qVarP3 = wceVar2.p();
                o7l o7lVarF3 = e78.F(wceVar2, o7lVar2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC3, ik5.g);
                h7z.f(wceVar2, q2qVarP3, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF3, ik5.d);
                lnh lnhVar3 = w820Var.d;
                gh5 gh5Var3 = sm30.e;
                function10 = function5;
                gh5 gh5VarK5 = szr.K(-594417067, wceVar2, new cgm(i6, function10));
                gh5 gh5VarK6 = szr.K(1914314655, wceVar2, new dl4((Object) w820Var, (Object) function1, (Object) function6, (Object) function7, (Object) function8, (Object) function9, (byte) 11));
                wceVar = wceVar2;
                khg.k(lnhVar3, gh5Var3, gh5VarK5, gh5VarK6, wceVar, 3504);
                wceVar.w(true);
            } else {
                function10 = function5;
                wceVar = wceVar2;
                wceVar.w0();
            }
            o7lVar3 = o7lVar2;
            i9 = i6;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final Function0 function13 = function10;
                f6sVarE.d = new Function2() { // from class: ogr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rgr.f(w820Var, function1, function2, function3, function4, function0, function13, o7lVar3, i9, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 100663296;
        i6 = i;
        i8 = i4;
        if ((38347923 & i4) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i8 & 1, z)) {
            if (i10 != 0) {
                o7lVar2 = l7l.b;
            }
            if (i5 != 0) {
                i6 = 0;
            }
            mok mokVarC4 = rj3.c(jy9.c, false);
            int iHashCode4 = Long.hashCode(wceVar2.T);
            q2q q2qVarP4 = wceVar2.p();
            o7l o7lVarF4 = e78.F(wceVar2, o7lVar2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC4, ik5.g);
            h7z.f(wceVar2, q2qVarP4, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF4, ik5.d);
            lnh lnhVar4 = w820Var.d;
            gh5 gh5Var4 = sm30.e;
            function10 = function5;
            gh5 gh5VarK7 = szr.K(-594417067, wceVar2, new cgm(i6, function10));
            gh5 gh5VarK8 = szr.K(1914314655, wceVar2, new dl4((Object) w820Var, (Object) function1, (Object) function6, (Object) function7, (Object) function8, (Object) function9, (byte) 11));
            wceVar = wceVar2;
            khg.k(lnhVar4, gh5Var4, gh5VarK7, gh5VarK8, wceVar, 3504);
            wceVar.w(true);
        } else {
            function10 = function5;
            wceVar = wceVar2;
            wceVar.w0();
        }
        o7lVar3 = o7lVar2;
        i9 = i6;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final Function0 function14 = function10;
            f6sVarE.d = new Function2() { // from class: ogr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rgr.f(w820Var, function1, function2, function3, function4, function0, function14, o7lVar3, i9, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(vfr vfrVar, ce8 ce8Var, Integer num, Function1 function1, Function1 function2, Function2 function3, Function1 function4, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        vfr vfrVar2;
        Function1 function5;
        o7l o7lVar2;
        wa1 wa1Var;
        boolean z;
        byte b;
        boolean z2;
        ufr ufrVar;
        wce wceVar2;
        Function0 function6 = function0;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1761793973);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar3.h(vfrVar) : wceVar3.j(vfrVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar3.h(ce8Var) : wceVar3.j(ce8Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar3.h(num) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar3.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar3.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar3.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar3.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar3.j(function6) ? 8388608 : 4194304;
        }
        int i3 = i2 | 100663296;
        if (wceVar3.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar3, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar3, x05VarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var4);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar3, qa0Var);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var5);
            int i4 = i3 >> 3;
            int i5 = i4 & 14;
            x2j.n(ce8Var, phw.e(ut3.H0(l7lVar, 24.0f, 0.0f, 2), 1.0f), function1, wceVar3, 48 | i5 | (i4 & 896));
            e(ce8Var, wceVar3, i5);
            o7l o7lVarV = szr.V(l7lVar, szr.L(wceVar3), 14);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar3, 0);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, o7lVarV);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA2, wa1Var2);
            h7z.f(wceVar3, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar3, wa1Var4, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF2, wa1Var5);
            o7l o7lVarG = phw.g(phw.e(ut3.H0(l7lVar, 0.0f, 32.0f, 1), 1.0f), 227.0f);
            vfrVar2 = vfrVar;
            ofr ofrVar = vfrVar2.b;
            ufr ufrVar2 = vfrVar2.a;
            if (ofrVar instanceof mfr) {
                wceVar3.F0(-1495216270);
                mfr mfrVar = (mfr) ofrVar;
                b = 6;
                ufrVar = ufrVar2;
                wa1Var = wa1Var3;
                z = true;
                z2 = false;
                b(mfrVar, ce8Var != null ? Integer.valueOf(ce8Var.a) : null, num, function2, function3, o7lVarG, wceVar3, (i4 & 7168) | 196616 | (i3 & 896) | (57344 & i4));
                wceVar2 = wceVar3;
                wceVar2.w(false);
                Unit unit = Unit.a;
            } else {
                wa1Var = wa1Var3;
                z = true;
                b = 6;
                if (!(ofrVar instanceof nfr)) {
                    throw yjx.p(wceVar3, -1495218780, false);
                }
                wceVar3.F0(-1495202488);
                lfr lfrVar = ((nfr) ofrVar).a;
                qfr qfrVar = qfr.a;
                lfr lfrVar2 = lfr.c;
                z2 = false;
                ufrVar = ufrVar2;
                a(lfrVar, qfrVar, num, function3, o7lVarG, wceVar3, 24576 | (i3 & 896) | ((i3 >> 6) & 7168));
                wceVar2 = wceVar3;
                wceVar2.w(false);
                Unit unit2 = Unit.a;
            }
            e0g e0gVar = new e0g(jy9.p);
            mok mokVarC = rj3.c(jy9.c, z2);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, e0gVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var2);
            h7z.f(wceVar2, q2qVarP3, wa1Var);
            u.A(iHashCode3, wceVar2, wa1Var4, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var5);
            ipa ipaVarA = bpa.f(null, 3).a(bpa.h(null, 7));
            w1b w1bVar = w1b.b;
            function5 = function4;
            wce wceVar4 = wceVar2;
            j740.g(ufrVar instanceof sfr, null, ipaVarA, w1bVar, null, szr.K(1843908545, wceVar2, new xun(vfrVar2, function5, (byte) 5)), wceVar4, 196992, 18);
            function6 = function0;
            j740.g(ufrVar instanceof tfr, null, bpa.f(null, 3).a(bpa.h(null, 7)), w1bVar, null, szr.K(-457586390, wceVar4, new xun(vfrVar2, function6, b)), wceVar4, 196992, 18);
            wceVar = wceVar4;
            jwo.r(wceVar, z, z, z);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar3;
            vfrVar2 = vfrVar;
            function5 = function4;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pgr(vfrVar2, ce8Var, num, function1, function2, function3, function5, function6, o7lVar2, i);
        }
    }
}
