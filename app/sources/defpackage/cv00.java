package defpackage;

import androidx.compose.foundation.b;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cv00 {
    public static final List a = iz4.j(Integer.valueOf(R.string.trip_assistant_input_suggestion_yosemite), Integer.valueOf(R.string.trip_assistant_input_suggestion_yucatan), Integer.valueOf(R.string.trip_assistant_input_suggestion_iceland), Integer.valueOf(R.string.trip_assistant_input_suggestion_joshua_tree));

    public static final void a(int i, rk5 rk5Var, o7l o7lVar, String str, Function0 function0) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-422595213);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            owt owtVarB = pwt.b(y29.n);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(l7lVar, owtVarB);
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = b.c(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), false, uq50.d0(wceVar, R.string.trip_assistant_input_suggestion_click_label), new put(0), function0, 9);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarC, y29.F, y29.D);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.J(dpy.f(str), null, null, o29.d, viy.Size100, 0, 1, null, null, null, wceVar, 1597440, 934);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vdf(str, function0, o7lVar2, i, (byte) 3);
        }
    }

    public static final void b(int i, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        o7l o7lVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1669130828);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.F0(-2011919282);
            List list = a;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(uq50.d0(wceVar, ((Number) it.next()).intValue()));
            }
            wceVar.w(false);
            int size = (arrayList.size() + 1) / 2;
            zyu zyuVarL = szr.L(wceVar);
            o7lVar2 = l7l.b;
            o7l o7lVarH0 = ut3.H0(szr.Q(o7lVar2, zyuVarL, true, false), ew00.a, 0.0f, 2);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            wceVar.F0(1251902310);
            for (List<String> list2 : CollectionsKt.R0(arrayList, size, size, true)) {
                zfx.b.getClass();
                idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 0);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVar2);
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
                wceVar.F0(970705739);
                for (String str : list2) {
                    boolean zH = ((i2 & 14) == 4) | wceVar.h(str);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new o49((byte) 6, str, function1);
                        wceVar.R0(objO0);
                    }
                    a(0, wceVar, null, str, (Function0) objO0);
                }
                wceVar.w(false);
                wceVar.w(true);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new br(function1, o7lVar2, i, (byte) 4);
        }
    }
}
