package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j0d {
    static {
        al6.O(new m0d(325, iz4.j(new q0d(new apy("Rating"), new or4(3.0f, 5.0f)), new o0d(new apy("Activity"), "activities", iz4.j(new syc(new apy("Hiking"), "hiking", true), new syc(new apy("Mountain Biking"), "mountain_biking", false), new syc(new apy("Running"), "running", false), new syc(new apy("Road biking"), "road_biking", false), new syc(new apy("Backpacking"), "backpacking", false), new syc(new apy("Walking"), "walking", false)), false), new o0d(new apy("Month"), "months", iz4.j(new syc(new apy("January"), "1", true), new syc(new apy("February"), "2", false), new syc(new apy("March"), "3", false), new syc(new apy("April"), "4", false), new syc(new apy("May"), "5", false), new syc(new apy("June"), "6", false), new syc(new apy("July"), "7", false), new syc(new apy("August"), "8", false), new syc(new apy("September"), "9", false), new syc(new apy("October"), "10", false), new syc(new apy("November"), "11", false), new syc(new apy("December"), "12", false)), false))));
    }

    public static final void a(n0d n0dVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        String strD;
        n0dVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(162142380);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(n0dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = n0dVar instanceof m0d;
            m0d m0dVar = z ? (m0d) n0dVar : null;
            int i3 = m0dVar != null ? m0dVar.b : 0;
            if (!z || i3 <= 0) {
                strD = hza.d(wceVar2, 1200025637, R.string.reviews_search_filter_no_results, wceVar2, false);
            } else {
                wceVar2.F0(1200017708);
                strD = uq50.V(R.plurals.reviews_search_filter_show_results_button, i3, new Object[]{i3 > 100 ? "100+" : String.valueOf(i3)}, wceVar2);
                wceVar2.w(false);
            }
            String str = strD;
            boolean z2 = (i2 & 14) == 4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = pqw.b(new yx5(i3, n0dVar));
                wceVar2.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar2).g, wceVar2);
            o7l o7lVarX = isg.X(phw.e(o7lVar, 1.0f), 20.0f, pwt.b(0.0f), false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarJ0 = ut3.J0(yg8.n(o7lVarX, py8.d.d(wceVar2), bb20.k), 0.0f, 0.0f, 0.0f, gogVarJ.a(), 7);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            jy9 jy9Var = jy9.r;
            zfx.b.getClass();
            float f = y29.E;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, f, 1);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new awc((byte) 3);
                wceVar2.R0(objO1);
            }
            jy9Var.B(new bpy(R.string.reviews_search_filter_clear_button), null, function0, e78.T(yhv.c(o7lVarH0, false, (Function1) objO1), "filter_clear_button"), null, false, false, null, 0, 0, wceVar2, ((i2 << 3) & 896) | 48, 4080);
            o7l o7lVarJ1 = ut3.J0(phw.t(l7lVar, 200.0f, 0.0f, 2), 0.0f, f, f, f, 1);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new awc((byte) 4);
                wceVar2.R0(objO2);
            }
            jy9Var.E(dpy.f(str), null, function1, e78.T(yhv.c(o7lVarJ1, false, (Function1) objO2), "filter_show_results_button"), null, ((Boolean) w5xVar.getValue()).booleanValue(), n0dVar instanceof l0d, null, null, 0, 0, wceVar2, (i2 & 896) | 48, 3984);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) n0dVar, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 21);
        }
    }

    public static final void b(final n0d n0dVar, final float f, h0d h0dVar, final h0x h0xVar, final o7l o7lVar, e1i e1iVar, rk5 rk5Var, final int i) {
        h0d h0dVar2;
        wce wceVar;
        e1i e1iVar2;
        e1i e1iVarA;
        int i2;
        int i3;
        int i4;
        n0dVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1737511978);
        int i5 = (wceVar2.h(n0dVar) ? 4 : 2) | i | (wceVar2.e(f) ? 32 : 16);
        if ((i & 384) == 0) {
            i5 |= wceVar2.h(h0dVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= wceVar2.j(h0xVar) ? 2048 : 1024;
        }
        int i6 = i5 | (wceVar2.h(o7lVar) ? 16384 : 8192) | AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (wceVar2.t0(i6 & 1, (74899 & i6) != 74898)) {
            wceVar2.y0();
            if ((i & 1) == 0 || wceVar2.R()) {
                e1iVarA = h1i.a(0, 0, wceVar2, 3);
                i2 = i6 & (-458753);
            } else {
                wceVar2.w0();
                i2 = i6 & (-458753);
                e1iVarA = e1iVar;
            }
            int i7 = i2;
            wceVar2.x();
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar2.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            int iG = hqwVar.g();
            zfx.b.getClass();
            float f2 = y29.E;
            l7l l7lVar = l7l.b;
            e1i e1iVar3 = e1iVarA;
            psg.g(e1iVar3, f, iG, n0dVar, h0dVar, ut3.H0(l7lVar, f2, 0.0f, 2), wceVar2, (i7 & SyslogConstants.LOG_ALERT) | ((i7 << 9) & 7168) | (57344 & (i7 << 6)));
            e1iVar2 = e1iVar3;
            wceVar = wceVar2;
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new g32(hqwVar, (byte) 14);
                wceVar.R0(objO1);
            }
            o7l o7lVarN0 = cn3.n0(o7lVarA, (Function1) objO1);
            int i8 = i7 & 896;
            boolean z = i8 == 256;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                i3 = i8;
                i4 = i7;
                ijb ijbVar = new ijb(0, h0dVar, h0d.class, "onClearPendingFiltersClick", "onClearPendingFiltersClick()V", 0, (byte) 25);
                h0dVar2 = h0dVar;
                wceVar.R0(ijbVar);
                objO2 = ijbVar;
            } else {
                h0dVar2 = h0dVar;
                i3 = i8;
                i4 = i7;
            }
            Function0 function0 = (Function0) ((dfh) objO2);
            boolean z2 = (i3 == 256) | ((i4 & 7168) == 2048);
            Object objO3 = wceVar.o0();
            if (z2 || objO3 == pk5Var) {
                objO3 = new p2a(h0dVar2, h0xVar, (byte) 25);
                wceVar.R0(objO3);
            }
            a(n0dVar, function0, (Function0) objO3, o7lVarN0, wceVar, i4 & 14);
            wceVar.w(true);
        } else {
            h0dVar2 = h0dVar;
            wceVar = wceVar2;
            wceVar.w0();
            e1iVar2 = e1iVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final h0d h0dVar3 = h0dVar2;
            final e1i e1iVar4 = e1iVar2;
            f6sVarE.d = new Function2() { // from class: i0d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j0d.b(n0dVar, f, h0dVar3, h0xVar, o7lVar, e1iVar4, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }
}
