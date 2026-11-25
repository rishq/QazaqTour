package defpackage;

import android.content.res.Configuration;
import android.icu.text.DateFormatSymbols;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h1q {
    public static final float a;
    public static final float b;

    static {
        mx8 mx8Var = zfx.a;
        zfx.b.getClass();
        float f = y29.H;
        a = f;
        b = f * 8.0f;
    }

    public static final void a(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-221696482);
        int i3 = i & 6;
        kdu kduVar = kdu.a;
        if (i3 == 0) {
            i2 = (wceVar.h(kduVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            e78.d(wceVar, phw.g(kduVar.a(1.0f, l7l.b, true), a));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25((byte) 10, i, z);
        }
    }

    public static final void b(k1q k1qVar, Function1 function1, Function0 function0, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-36644865);
        int i2 = i | (wceVar.h(k1qVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            bx9 bx9Var = AndroidCompositionLocals_androidKt.a;
            boolean zH = wceVar.h((Configuration) wceVar.n(bx9Var));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                objO0 = new i1q(locale);
                wceVar.R0(objO0);
            }
            i1q i1qVar = (i1q) objO0;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            y29 y29Var = y29.a;
            o7l o7lVarF0 = ut3.F0(uq50.m(o7lVarE, 1.0f, gz8.d.d(wceVar), pwt.b(y29.p)), y29.E);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            tfg tfgVar = k1qVar.a;
            tfg tfgVar2 = k1qVar.a;
            int i3 = k1qVar.b;
            int i4 = i2 << 6;
            j(((j1q) tfgVar.b.get(i3)).a, i1qVar, i3 > 0, i3 < tfgVar2.size() + (-1), function0, function2, null, wceVar, i4 & 516096);
            DayOfWeek dayOfWeek = k1qVar.d;
            boolean zH2 = wceVar.h((Configuration) wceVar.n(bx9Var)) | wceVar.f(dayOfWeek.ordinal());
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                String[] weekdays = DateFormatSymbols.getInstance(Locale.getDefault()).getWeekdays(1, 3);
                IntRange intRangeL = ixr.l(0, 7);
                ArrayList arrayList = new ArrayList(jz4.q(10, intRangeL));
                Iterator it = intRangeL.iterator();
                while (((oug) it).d) {
                    DayOfWeek dayOfWeekPlus = dayOfWeek.plus(((hug) it).nextInt());
                    dayOfWeekPlus.getClass();
                    arrayList.add(weekdays[(dayOfWeekPlus.getValue() % 7) + 1]);
                }
                objO1 = isg.c0(arrayList);
                wceVar.R0(objO1);
            }
            m((tfg) objO1, null, wceVar, 0);
            g(((j1q) tfgVar2.b.get(i3)).b, k1qVar.c, i1qVar, function1, null, wceVar, i4 & 7168);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(k1qVar, function1, function0, function2, o7lVar2, i, (byte) 11);
        }
    }

    public static final void c(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1820165315);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            String strH = cy3.h(R.string.permit_trip_date_close_content_description, 0, wceVar);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            o7lVar2 = l7l.b;
            vlfVar.r(bx8.D, strH, strH, o7lVar2, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 6) & 7168) | 196608 | ((i3 << 24) & 234881024), 208);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i, (byte) 18);
        }
    }

    public static final void d(e1q e1qVar, boolean z, i1q i1qVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        long jD;
        ufx ufxVar;
        LocalDate localDate = e1qVar.a;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1803094465);
        int i3 = i & 6;
        kdu kduVar = kdu.a;
        if (i3 == 0) {
            i2 = (wceVar2.h(kduVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(e1qVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(i1qVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            String str = localDate.format(i1qVar.c);
            o7l o7lVarG = phw.g(kduVar.a(1.0f, l7l.b, true), a);
            zfx.b.getClass();
            o7l o7lVarI = hzg.i(ut3.F0(o7lVarG, y29.x), pwt.b(y29.l));
            if (z) {
                wceVar2.F0(1981993207);
                jD = c09.d.d(wceVar2);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1982059516);
                wceVar2.w(false);
                jD = vz4.i;
            }
            o7l o7lVarN = yg8.n(o7lVarI, jD, bb20.k);
            boolean z2 = e1qVar.b;
            boolean z3 = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((57344 & i2) == 16384);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z3 || objO0 == pk5Var) {
                objO0 = new o0o(function1, e1qVar, (byte) 15);
                wceVar2.R0(objO0);
            }
            o7l o7lVarG2 = oie.G(o7lVarN, z, z2, null, (Function0) objO0, 12);
            boolean zH = wceVar2.h(str);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new nln(str, (byte) 7);
                wceVar2.R0(objO1);
            }
            o7l o7lVarC = yhv.c(o7lVarG2, true, (Function1) objO1);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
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
            vlf vlfVar = vlf.u;
            String str2 = localDate.format(i1qVar.b);
            apy apyVarG = yjx.g(str2, str2);
            uiy uiyVar = uiy.Size100;
            boolean z4 = e1qVar.b;
            if (z) {
                ufxVar = m29.d;
            } else {
                ufxVar = z4 ? l29.d : c29.d;
            }
            vlfVar.I(apyVarG, null, null, ufxVar, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) e1qVar, z, (Object) i1qVar, (b4e) function1, i, (byte) 20);
        }
    }

    public static final void e(k1q k1qVar, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(306798851);
        int i2 = i | (wceVar.h(k1qVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            ss4.i.c(function0, null, null, szr.K(367671810, wceVar, new g1q(function0, k1qVar, function1, function3, function4, function2, function5)), wceVar, ((i2 >> 3) & 14) | 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g1q(k1qVar, function0, function1, function2, function3, function4, function5, i);
        }
    }

    public static final void f(LocalDate localDate, Function0 function0, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(948401050);
        int i2 = i | (wceVar.j(localDate) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jy9 jy9Var = jy9.r;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.B(new bpy(R.string.permit_trip_date_clear), new bpy(R.string.permit_trip_date_clear_content_description), function0, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, localDate != null, false, null, 0, 0, wceVar, (i2 << 3) & 896, 4048);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bpy bpyVar = new bpy(R.string.permit_trip_date_select);
            bpy bpyVar2 = new bpy(R.string.permit_trip_date_select_content_description);
            boolean z = localDate != null;
            boolean zJ = wceVar.j(localDate) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new o0o(localDate, function1);
                wceVar.R0(objO0);
            }
            jy9Var.t(bpyVar, bpyVar2, (Function0) objO0, uvhVar, null, z, false, null, null, 0, 0, wceVar, 0, 0, 4048);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) localDate, function0, (Object) function1, (Object) o7lVar2, i, (byte) 17);
        }
    }

    public static final void g(tfg tfgVar, LocalDate localDate, i1q i1qVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        LocalDate localDate2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1342486629);
        int i2 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            localDate2 = localDate;
            i2 |= wceVar.j(localDate2) ? 32 : 16;
        } else {
            localDate2 = localDate;
        }
        i1q i1qVar2 = i1qVar;
        if ((i & 384) == 0) {
            i2 |= wceVar.h(i1qVar2) ? 256 : 128;
        }
        Function1 function2 = function1;
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        boolean z = true;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            float f = 1.0f;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            wceVar.F0(-1581171709);
            for (List list : CollectionsKt.R0(tfgVar, 7, 7, true)) {
                o7l o7lVarE2 = phw.e(l7lVar, f);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                wceVar.F0(961386183);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int i4 = i3 << 3;
                    l((f1q) it.next(), localDate2, i1qVar2, function2, wceVar, (i4 & 896) | 6 | (i4 & 7168) | (i4 & 57344));
                    localDate2 = localDate;
                    i1qVar2 = i1qVar;
                    function2 = function1;
                }
                wceVar.w(false);
                wceVar.w(true);
                i1qVar2 = i1qVar;
                function2 = function1;
                z = true;
                f = 1.0f;
                localDate2 = localDate;
            }
            wceVar.w(false);
            wceVar.w(z);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) tfgVar, (Object) localDate, (Object) i1qVar, (Object) function1, (Object) o7lVar2, i, (byte) 4);
        }
    }

    public static final void h(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar;
        o7l o7lVar2;
        Function0 function1 = function0;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1701885790);
        int i2 = i | (wceVar2.j(function1) ? 4 : 2) | 48;
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.C;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.permit_trip_date_title), new uvh(1.0f, true), null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            e78.d(wceVar2, phw.r(l7lVar, f));
            c(i2 & 14, wceVar2, null, function0);
            wceVar2.w(true);
            function1 = function0;
            vlfVar.C(new bpy(R.string.permit_trip_date_subtitle), tiy.Size200, null, null, null, null, 0, 0, null, wceVar2, 48, 0, 1020);
            wceVar = wceVar2;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function1, o7lVar2, i, (byte) 22);
        }
    }

    public static final void i(x8g x8gVar, int i, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        x8g x8gVar2;
        int i3;
        Function0 function1;
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1255279961);
        if ((i2 & 6) == 0) {
            x8gVar2 = x8gVar;
            i3 = (wceVar2.h(x8gVar2) ? 4 : 2) | i2;
        } else {
            x8gVar2 = x8gVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.f(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function1 = function0;
            i3 |= wceVar2.j(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        int i4 = i3 | 24576;
        if (wceVar2.t0(i4 & 1, (i4 & 9363) != 9362)) {
            String strH = cy3.h(i, 0, wceVar2);
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            vlf.j.x(x8gVar2, strH, strH, l7lVar, z, a8g.SMALL, null, null, function1, wceVar, (i4 & 14) | 196608 | ((i4 >> 3) & 7168) | (57344 & (i4 << 6)) | ((i4 << 15) & 234881024), 192);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pb9(x8gVar, i, z, function0, o7lVar2, i2);
        }
    }

    public static final void j(YearMonth yearMonth, i1q i1qVar, boolean z, boolean z2, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1730071901);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(yearMonth) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(i1qVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = i2 | 1572864;
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            mx8 mx8Var = mx8.a;
            int i4 = i3 >> 3;
            i(bx8.l, R.string.permit_trip_date_previous_month, z, function0, null, wceVar, (i3 & 896) | (i4 & 7168));
            vlf vlfVar = vlf.u;
            uvh uvhVar = new uvh(1.0f, true);
            String str = yearMonth.atDay(1).format(i1qVar.a);
            vlfVar.J(yjx.g(str, str), uvhVar, new uhy(3), null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1000);
            wceVar = wceVar;
            i(bx8.k, R.string.permit_trip_date_next_month, z2, function1, null, wceVar, (i4 & 896) | ((i3 >> 6) & 7168));
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ag(yearMonth, i1qVar, z, z2, function0, function1, o7lVar2, i);
        }
    }

    public static final void k(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(71074990);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(55238115, wceVar, new wwp((byte) 2)), wceVar, 48, 1);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 21);
        }
    }

    public static final void l(f1q f1qVar, LocalDate localDate, i1q i1qVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-310452318);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(kdu.a) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(f1qVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(localDate) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(i1qVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.w0();
        } else if (Intrinsics.f(f1qVar, d1q.a)) {
            wceVar.F0(-1991927109);
            a(wceVar, i2 & 14);
            wceVar.w(false);
        } else {
            if (!(f1qVar instanceof e1q)) {
                throw yjx.p(wceVar, -1991928346, false);
            }
            wceVar.F0(-1991925093);
            e1q e1qVar = (e1q) f1qVar;
            d(e1qVar, Intrinsics.f(e1qVar.a, localDate), i1qVar, function1, wceVar, i2 & 64638);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) f1qVar, (Object) localDate, (Object) i1qVar, (Object) function1, i, (byte) 26);
        }
    }

    public static final void m(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2074783381);
        char c = 2;
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i | 48;
        boolean z = false;
        boolean z2 = true;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            float f = 1.0f;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-2109863853);
            for (String str : tfgVar.b) {
                l7l l7lVar2 = l7lVar;
                vlf vlfVar = vlf.u;
                o7l o7lVarG = phw.g(new uvh(f, z2), a);
                apy apyVarF = dpy.f(str);
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.I(apyVarF, o7lVarG, new uhy(3), o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 992);
                c = 2;
                z2 = true;
                z = z;
                f = f;
                l7lVar = l7lVar2;
            }
            wceVar.w(z);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vep(tfgVar, o7lVar2, i, (byte) 2);
        }
    }
}
