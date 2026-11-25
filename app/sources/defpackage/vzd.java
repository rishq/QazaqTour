package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.oauth2.OAuth2Activity;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.full.IllegalPropertyDelegateAccessException;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vzd {
    public static final String c = "NoFile-MeSyncTaskSuspending";
    public static final /* synthetic */ int d = 0;
    public static r130 e;
    public final /* synthetic */ byte a;
    public final /* synthetic */ Rect b;

    public /* synthetic */ vzd(Rect rect, byte b) {
        this.a = b;
        this.b = rect;
    }

    public static tfg A(oxz oxzVar, w100 w100Var) {
        x300 eigVar;
        oxzVar.getClass();
        if (oxzVar.equals(gxz.a)) {
            eigVar = chg.g;
        } else {
            byte b = 8;
            if (oxzVar.equals(lxz.a)) {
                eigVar = new eig(false, b);
            } else if (oxzVar.equals(mxz.a)) {
                eigVar = new eig(true, b);
            } else if (oxzVar.equals(kxz.a)) {
                eigVar = egc.i;
            } else if (oxzVar.equals(ixz.a)) {
                eigVar = s2l.q;
            } else {
                if (!oxzVar.equals(hxz.a)) {
                    k530.a();
                    return null;
                }
                eigVar = gjk.n;
            }
        }
        return eigVar.F(w100Var);
    }

    public static final void B(View view, String str, Function1 function1) {
        view.getClass();
        view.setOnClickListener(new edq(function1, (byte) 24));
        tj20.o(view, new h73(str, (byte) 8));
    }

    public static final kvb C(ovb ovbVar) {
        ovbVar.getClass();
        int i = osw.a[ovbVar.ordinal()];
        if (i == 1) {
            return kvb.QazaqTourSort;
        }
        if (i == 2) {
            return kvb.MostPopular;
        }
        if (i == 3) {
            return kvb.Closest;
        }
        if (i == 4) {
            return kvb.NewlyAdded;
        }
        if (i == 5) {
            return kvb.Seasonal;
        }
        k530.a();
        return null;
    }

    public static final ovb D(kvb kvbVar) {
        int i = osw.b[kvbVar.ordinal()];
        if (i == 1) {
            return ovb.BestMatch;
        }
        if (i == 2) {
            return ovb.MostPopular;
        }
        if (i == 3) {
            return ovb.Closest;
        }
        if (i == 4) {
            return ovb.NewlyAdded;
        }
        if (i == 5) {
            return ovb.Seasonal;
        }
        k530.a();
        return null;
    }

    public static final if0 E(boolean z) {
        return z ? if0.FirstPartyProfileCompleted : if0.ThirdPartyProfileCompleted;
    }

    public static final if0 F(boolean z) {
        return z ? if0.FirstPartyProfilePhotos : if0.ThirdPartyProfilePhotos;
    }

    public static final if0 G(boolean z) {
        return z ? if0.FirstPartyProfileReviews : if0.ThirdPartyProfileReviews;
    }

    public static final f8v H(f7w f7wVar) {
        f7wVar.getClass();
        int i = g8v.a[f7wVar.ordinal()];
        if (i == 1) {
            return f8v.Hidden;
        }
        if (i == 2) {
            return f8v.Collapsed;
        }
        if (i == 3) {
            return f8v.MidExpanded;
        }
        if (i == 4) {
            return f8v.Expanded;
        }
        k530.a();
        return null;
    }

    public static String I(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strK;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strK = "null";
            } else {
                try {
                    strK = obj.toString();
                } catch (Exception e2) {
                    String strB = d6e.B(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strB), (Throwable) e2);
                    strK = u.k("<", strB, " threw ", e2.getClass().getName(), ">");
                }
            }
            objArr[i2] = strK;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void a(List list, owt owtVar, rk5 rk5Var, int i) {
        l7l l7lVar;
        float f;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(506752814);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(owtVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar2 = l7l.b;
            float f2 = 1.0f;
            o7l o7lVarI = hzg.i(phw.d(l7lVar2, 1.0f), owtVar);
            zfx.b.getClass();
            y29 y29Var = y29.a;
            o7l o7lVarM = uq50.m(o7lVarI, 1.0f, gz8.d.d(wceVar), owtVar);
            byte b = 25;
            int i3 = 6;
            x05 x05VarA = v05.a(new j42(1.0f, true, new b31(b)), jy9.o, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarM);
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
            wceVar.F0(-1996701638);
            for (List list2 : CollectionsKt.N(2, list)) {
                uvh uvhVar = new uvh(f2, true);
                idu iduVarA = hdu.a(new j42(f2, true, new b31(b)), jy9.l, wceVar, i3);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
                wceVar.F0(728087222);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    o3x o3xVarJ = ((p5f) it.next()).b.j();
                    n3x n3xVar = o3xVarJ instanceof n3x ? (n3x) o3xVarJ : null;
                    o7l o7lVarC = phw.c(new uvh(f2, true), f2);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar3);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP3, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF3, ik5.d);
                    if (n3xVar == null) {
                        wceVar.F0(-1940480632);
                        wceVar.w(false);
                        l7lVar = l7lVar2;
                        f = 1.0f;
                    } else {
                        wceVar.F0(-1940480631);
                        l7lVar = l7lVar2;
                        f = 1.0f;
                        oo3.h(cn3.o0(n3xVar.a, wceVar, 0), null, fk3.a.b(l7lVar2), null, ofj.g, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
                        Unit unit = Unit.a;
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    f2 = f;
                    l7lVar2 = l7lVar;
                    b = b;
                }
                wceVar.w(false);
                wceVar.w(true);
                i3 = 6;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(list, owtVar, i, (byte) 16);
        }
    }

    public static final void b(t1m t1mVar, boolean z, int i, boolean z2, boolean z3, boolean z4, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        b3i b3iVar;
        t1mVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(492315398);
        int i3 = i2 | (wceVar2.f(t1mVar.ordinal()) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.f(i) ? 256 : 128) | (wceVar2.i(z2) ? 2048 : 1024) | (wceVar2.i(z3) ? 16384 : 8192) | (wceVar2.i(z4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function1) ? 8388608 : 4194304) | (wceVar2.j(function2) ? 67108864 : 33554432) | (wceVar2.h(o7lVar) ? 536870912 : 268435456);
        if (wceVar2.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new b3i();
                wceVar2.R0(objO0);
            }
            b3i b3iVar2 = (b3i) objO0;
            boolean z5 = (t1mVar != t1m.PreStart ? true : z3) && !z;
            Boolean boolValueOf = Boolean.valueOf(z5);
            Boolean boolValueOf2 = Boolean.valueOf(z4);
            Boolean boolValueOf3 = Boolean.valueOf(z2);
            boolean z6 = z5;
            boolean zH = ((i3 & 7168) == 2048) | wceVar2.h(b3iVar2) | wceVar2.i(z5) | ((i3 & 458752) == 131072);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                fgm fgmVar = new fgm(b3iVar2, z6, z4, z2, null);
                b3iVar = b3iVar2;
                wceVar2.R0(fgmVar);
                objO1 = fgmVar;
            } else {
                b3iVar = b3iVar2;
            }
            isg.l(boolValueOf, boolValueOf2, boolValueOf3, (Function2) objO1, wceVar2);
            zfx.b.getClass();
            float f = y29.C;
            int iO = u84.O(f, wceVar2);
            boolean zF = wceVar2.f(iO);
            Object objO2 = wceVar2.o0();
            if (zF || objO2 == pk5Var) {
                objO2 = bpa.e(uq50.o0(150, 0, null, 6), new g4v(iO), 2).a(bpa.f(uq50.o0(150, 150, null, 4), 2));
                wceVar2.R0(objO2);
            }
            ipa ipaVar = (ipa) objO2;
            boolean zF2 = wceVar2.f(iO);
            Object objO3 = wceVar2.o0();
            if (zF2 || objO3 == pk5Var) {
                objO3 = bpa.g(uq50.o0(150, 0, null, 6), 2).a(bpa.l(uq50.o0(150, 150, null, 4), new g4v(iO), 2));
                wceVar2.R0(objO3);
            }
            w1b w1bVar = (w1b) objO3;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            j740.c(b3iVar.a, null, ipaVar, w1bVar, null, szr.K(-1977824812, wceVar2, new cgm(function0, i)), wceVar2, 1572870);
            wceVar = wceVar2;
            j740.c(b3iVar.b, null, ipaVar, w1bVar, null, szr.K(192684363, wceVar, new kn(function2, (byte) 15)), wceVar2, 1572870);
            j740.c(b3iVar.c, null, ipaVar, w1bVar, null, szr.K(2140414796, wceVar, new kn(function1, (byte) 16)), wceVar2, 1572870);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dgm(t1mVar, z, i, z2, z3, z4, function0, function1, function2, o7lVar, i2);
        }
    }

    public static final void c(List list, pm9 pm9Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        list.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1762332067);
        int i2 = i | (wceVar.h(list) ? 4 : 2) | (wceVar.h(pm9Var) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarT = e78.T(b.c(o7lVar, false, null, new put(0), function0, 11), "GridMenu.MoreTile");
            float f = y29.C;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarT);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 72.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            a(list, owtVarB, wceVar, i2 & 14);
            if (pm9Var == null) {
                wceVar.F0(-1440010005);
                wceVar.w(false);
            } else {
                wceVar.F0(-1440010004);
                hj30.j(pm9Var, false, function0, ut3.F0(fk3.a.a(l7lVar, jy9.k), f), wceVar, (i2 & 896) | 48);
                wceVar.w(false);
            }
            wceVar.w(true);
            vlf.u.J(new bpy(R.string.map_layer_menu_base_maps_more), null, new uhy(5), null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1002);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) list, (Object) pm9Var, (Object) function0, (Object) o7lVar, i, (byte) 18);
        }
    }

    public static final void d(fhl fhlVar, j7i j7iVar, rk5 rk5Var, int i) {
        fhlVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1770945943);
        byte b = 4;
        if ((((wceVar.h(fhlVar) ? 4 : 2) | i | 48) & 91) == 18 && wceVar.W()) {
            wceVar.w0();
        } else {
            j7iVar = j7i.ON_RESUME;
            wceVar.G0(1157296644);
            boolean zH = wceVar.h(fhlVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new pp(j7iVar, fhlVar, b);
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            f8i f8iVar = (f8i) objO0;
            m7i lifecycle = ((l8i) wceVar.n(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            isg.e(lifecycle, f8iVar, new d81(lifecycle, f8iVar, (byte) 16), wceVar);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(fhlVar, j7iVar, i, (byte) 9);
    }

    public static final void e(Function0 function0, rk5 rk5Var, int i) {
        Function0 function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-123860936);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            function1 = function0;
            l3j.q(function1, ut3.G0(phw.e(l7l.b, 1.0f), 76.0f, 24.0f), 0, 0, 0, wceVar, (i2 & 14) | 48, 28);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function1, i, (byte) 16);
        }
    }

    public static final void f(re7 re7Var, t1m t1mVar, t6m t6mVar, i4m i4mVar, int i, Function0 function0, o7l o7lVar, boolean z, la0 la0Var, Function0 function1, boolean z2, Function0 function2, rk5 rk5Var, int i2) {
        wce wceVar;
        int i3;
        int i4;
        wce wceVar2;
        pk5 pk5Var;
        t1mVar.getClass();
        t6mVar.getClass();
        i4mVar.getClass();
        function0.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1605588900);
        int i5 = i2 | (wceVar3.h(re7Var) ? 4 : 2) | (wceVar3.f(t1mVar.ordinal()) ? 32 : 16) | (wceVar3.h(t6mVar) ? 256 : 128) | (wceVar3.h(i4mVar) ? 2048 : 1024) | (wceVar3.f(i) ? 16384 : 8192) | (wceVar3.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar3.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar3.i(z) ? 8388608 : 4194304) | (wceVar3.h(la0Var) ? 67108864 : 33554432) | (wceVar3.j(function1) ? 536870912 : 268435456);
        int i6 = (wceVar3.i(z2) ? 4 : 2) | (wceVar3.j(function2) ? 32 : 16);
        if (wceVar3.t0(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 19) == 18) ? false : true)) {
            wceVar3.y0();
            if ((i2 & 1) != 0 && !wceVar3.R()) {
                wceVar3.w0();
            }
            wceVar3.x();
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.q, wceVar3, 48);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, ik5.g);
            h7z.f(wceVar3, q2qVarP, ik5.f);
            h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar3, ik5.k);
            h7z.f(wceVar3, o7lVarF, ik5.d);
            if (t1mVar != t1m.PreStart) {
                wceVar3.F0(1359615283);
                int i7 = i5 >> 15;
                l3j.l(i, (i7 & 896) | (i7 & 14) | ((i5 >> 9) & SyslogConstants.LOG_ALERT), wceVar3, function0, z);
                wceVar3.w(false);
            } else {
                wceVar3.F0(1359839196);
                wceVar3.w(false);
            }
            int i8 = i5 & 896;
            boolean z3 = i8 == 256;
            Object objO0 = wceVar3.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO0 == pk5Var2) {
                objO0 = new pam(t6mVar, (byte) 5);
                wceVar3.R0(objO0);
            }
            boolean z4 = false;
            e9j.k(0, wceVar3, null, (Function0) objO0);
            if (re7Var != null) {
                wceVar3.F0(1360043734);
                Unit unit = Unit.a;
                int i9 = i5 & 7168;
                boolean z5 = i9 == 2048;
                Object objO1 = wceVar3.o0();
                if (z5 || objO1 == pk5Var2) {
                    objO1 = new qyj((Object) i4mVar, (byte) 22);
                    wceVar3.R0(objO1);
                }
                isg.f(unit, (Function1) objO1, wceVar3);
                boolean z6 = i8 == 256;
                Object objO2 = wceVar3.o0();
                if (z6 || objO2 == pk5Var2) {
                    i3 = 256;
                    i4 = i9;
                    wceVar2 = wceVar3;
                    pk5Var = pk5Var2;
                    tam tamVar = new tam(0, t6mVar, t6m.class, "onCustomizeRouteClicked", "onCustomizeRouteClicked()V", 0, (byte) 8);
                    wceVar2.R0(tamVar);
                    objO2 = tamVar;
                } else {
                    i3 = 256;
                    i4 = i9;
                    wceVar2 = wceVar3;
                    pk5Var = pk5Var2;
                }
                Function0 function3 = (Function0) ((dfh) objO2);
                boolean z7 = i8 == i3;
                Object objO3 = wceVar2.o0();
                if (z7 || objO3 == pk5Var) {
                    objO3 = new tam(0, t6mVar, t6m.class, "onBuildCustomRouteClicked", "onBuildCustomRouteClicked()V", 0, (byte) 9);
                    wceVar2.R0(objO3);
                }
                Function0 function4 = (Function0) ((dfh) objO3);
                boolean z8 = i8 == i3;
                Object objO4 = wceVar2.o0();
                if (z8 || objO4 == pk5Var) {
                    tam tamVar2 = new tam(0, t6mVar, t6m.class, "onEditCustomRouteClicked", "onEditCustomRouteClicked()V", 0, (byte) 10);
                    wceVar2.R0(tamVar2);
                    objO4 = tamVar2;
                }
                Function0 function5 = (Function0) ((dfh) objO4);
                boolean z9 = i4 == 2048;
                Object objO5 = wceVar2.o0();
                if (z9 || objO5 == pk5Var) {
                    objO5 = new hsk(1, i4mVar, i4m.class, "customRouteExpandedState", "customRouteExpandedState(Z)V", 0, (byte) 21);
                    wceVar2.R0(objO5);
                }
                wceVar = wceVar2;
                uf30.d(re7Var, null, function3, function4, function5, (Function1) ((dfh) objO5), wceVar, i5 & 14);
                z4 = false;
                wceVar.w(false);
            } else {
                function2 = function2;
                wceVar = wceVar3;
                i5 = i5;
                wceVar.F0(1360603036);
                wceVar.w(false);
            }
            if (la0Var.g) {
                wceVar.F0(1360660107);
                j62.b((i5 >> 27) & 14, wceVar, null, function1);
                wceVar.w(z4);
            } else {
                wceVar.F0(1360737948);
                wceVar.w(z4);
            }
            if (z2) {
                wceVar.F0(1360782061);
                o2o.g((i6 >> 3) & 14, wceVar, null, function2);
                wceVar.w(z4);
            } else {
                wceVar.F0(1360857980);
                wceVar.w(z4);
            }
            wceVar.w(true);
        } else {
            function2 = function2;
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new egm(re7Var, t1mVar, t6mVar, i4mVar, i, function0, o7lVar, z, la0Var, function1, z2, function2, i2);
        }
    }

    public static final void g(lmu lmuVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        boolean z;
        float f;
        l7l l7lVar;
        boolean z2;
        boolean z3;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1232953010);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(lmuVar) : wceVar.j(lmuVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            jy9 jy9Var = al6.f;
            zfx.b.getClass();
            float f2 = y29.G;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar2, f2, 0.0f, 2);
            x05 x05VarA = v05.a(jy9Var, jy9.p, wceVar, 54);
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
            boolean zF = lmuVar.f();
            if (zF) {
                wceVar.F0(-1544637375);
                elv elvVar = elv.i;
                mx8 mx8Var = mx8.a;
                f = f2;
                l7lVar = l7lVar2;
                z = zF;
                z2 = false;
                elvVar.D(hx8.g, null, ut3.J0(l7lVar2, 0.0f, y29.J, 0.0f, f2, 5), n8g.Medium, null, wceVar, 3120, 16);
                wceVar.w(false);
            } else {
                z = zF;
                f = f2;
                l7lVar = l7lVar2;
                z2 = false;
                wceVar.F0(-1544337419);
                e78.d(wceVar, phw.n(l7lVar, 135.0f));
                wceVar.F0(1197110652);
                r4i r4iVarD = lmuVar.d();
                h1r h1rVar = i1r.Companion;
                i1r i1rVarC = r4iVarD.c();
                h1rVar.getClass();
                h1r.a(i1rVarC).e(k1r.Large, wceVar, 6);
                wceVar.w(false);
                e78.d(wceVar, phw.n(l7lVar, y29.E));
                wceVar.w(false);
            }
            vlf vlfVar = vlf.u;
            boolean z4 = z2;
            l7l l7lVar3 = l7lVar;
            vlfVar.y(lmuVar.b(), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 6, 1002);
            boolean z5 = z;
            vlfVar.C(z5 ? lmuVar.e() : lmuVar.d().d(), tiy.Size200, ut3.J0(l7lVar3, 0.0f, y29.C, 0.0f, 0.0f, 13), null, new uhy(3), o29.d, 0, 0, null, wceVar, 48, 6, 968);
            jy9 jy9Var2 = jy9.r;
            cpy cpyVarC = z5 ? lmuVar.c() : lmuVar.d().e();
            o7l o7lVarJ0 = ut3.J0(l7lVar3, 0.0f, z5 ? y29.E : f, 0.0f, 0.0f, 13);
            boolean zI = wceVar.i(z5) | ((i2 & SyslogConstants.LOG_ALERT) == 32 ? true : z4) | ((i2 & 896) == 256 ? true : z4);
            Object objO0 = wceVar.o0();
            if (zI || objO0 == qk5.a) {
                z3 = true;
                objO0 = new srh(z5, function0, function1, (byte) 1);
                wceVar.R0(objO0);
            } else {
                z3 = true;
            }
            jy9Var2.E(cpyVarC, null, (Function0) objO0, o7lVarJ0, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
            wceVar = wceVar;
            wceVar.w(z3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) lmuVar, (Object) function0, (Object) function1, i, (byte) 8);
        }
    }

    public static final void h(k3w k3wVar, float f, Function1 function1, Function1 function2, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        Function1 function3;
        gh5 gh5Var2;
        wce wceVar;
        Function1 function4 = function1;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1237410076);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(fk3.a) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(k3wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.i(false) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            function3 = function2;
            i2 |= wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function3 = function2;
        }
        if ((1572864 & i) == 0) {
            gh5Var2 = gh5Var;
            i2 |= wceVar2.j(gh5Var2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            gh5Var2 = gh5Var;
        }
        int i3 = i2;
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = k3wVar.d;
            boolean z = k3wVar.e;
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new lju(k3wVar, (byte) 24);
                wceVar2.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(i4, 0, 2, wceVar2, (Function0) objO0);
            int i5 = i3 & 7168;
            boolean zH = wceVar2.h(yp8VarB) | (i5 == 2048);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new dg(yp8VarB, function4, null, b);
                wceVar2.R0(objO1);
            }
            isg.k(wceVar2, yp8VarB, (Function2) objO1);
            boolean z3 = !z;
            boolean zH2 = (i5 == 2048) | wceVar2.h(yp8VarB);
            Object objO2 = wceVar2.o0();
            if (zH2 || objO2 == pk5Var) {
                objO2 = new suu((Object) function4, (Object) yp8VarB, (byte) 21);
                wceVar2.R0(objO2);
            }
            Function1 function5 = (Function1) objO2;
            gh5 gh5VarK = szr.K(325323705, wceVar2, new lb((Object) yp8VarB, (Object) k3wVar, function4, (Object) function3, (Object) gh5Var2, (byte) 18));
            int i6 = i3 >> 6;
            wceVar = wceVar2;
            l3j.s(k3wVar, function1, false, z3, function5, gh5VarK, wceVar, ((i3 >> 3) & 14) | 196608 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896), 0);
            function4 = function1;
            a3j.q(0, 0, wceVar, z);
            w2w w2wVar = k3wVar.g;
            if (w2wVar == null) {
                wceVar.F0(23061071);
                wceVar.w(false);
            } else {
                wceVar.F0(23061072);
                f6j.l(w2wVar, f, function4, wceVar, i3 & 8078);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hi7(k3wVar, f, function4, function2, gh5Var, i);
        }
    }

    public static final void i(l3w l3wVar, Function1 function1, Function1 function2, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        l3w l3wVar2;
        wce wceVar;
        l3wVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1170260626);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(l3wVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar2.j(gh5Var) ? 16384 : 8192;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            View view = (View) wceVar2.n(AndroidCompositionLocals_androidKt.f);
            Unit unit = Unit.a;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new dep(function1, (byte) 22);
                wceVar2.R0(objO0);
            }
            d0f.i(unit, null, (Function1) objO0, wceVar2, 6);
            boolean zJ = wceVar2.j(view);
            Object objO1 = wceVar2.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new p9e(view, (byte) 5);
                wceVar2.R0(objO1);
            }
            wceVar2.l0((Function0) objO1);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarD);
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
            if (l3wVar instanceof j3w) {
                wceVar2.F0(1507389566);
                wceVar = wceVar2;
                l3j.s(l3wVar, function1, false, false, null, doj.g, wceVar, (i3 & 14) | 196608 | i4 | (i3 & 896), 24);
                l3wVar2 = l3wVar;
                wceVar.w(false);
            } else {
                l3wVar2 = l3wVar;
                if (!(l3wVar2 instanceof k3w)) {
                    throw yjx.p(wceVar2, 1507388065, false);
                }
                wceVar2.F0(1507397417);
                int i5 = 6 | ((i3 << 3) & SyslogConstants.LOG_ALERT);
                int i6 = i3 << 6;
                h((k3w) l3wVar2, fA, function1, function2, gh5Var, wceVar2, (i6 & 3670016) | i5 | (i6 & 7168) | (57344 & i6) | (458752 & i6));
                wceVar = wceVar2;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            l3wVar2 = l3wVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) l3wVar2, (Object) function1, (Object) function2, (Object) gh5Var, i, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0159  */
    /* JADX WARN: Code duplicated, block: B:106:0x018e  */
    /* JADX WARN: Code duplicated, block: B:109:0x019f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:128:0x0205  */
    /* JADX WARN: Code duplicated, block: B:129:0x0207  */
    /* JADX WARN: Code duplicated, block: B:132:0x0213 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x0215  */
    /* JADX WARN: Code duplicated, block: B:136:0x0246  */
    /* JADX WARN: Code duplicated, block: B:137:0x024a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0277  */
    /* JADX WARN: Code duplicated, block: B:141:0x0279  */
    /* JADX WARN: Code duplicated, block: B:144:0x0281 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x0283  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:152:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:159:0x0324  */
    /* JADX WARN: Code duplicated, block: B:162:0x0334  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:81:0x0103  */
    /* JADX WARN: Code duplicated, block: B:83:0x0108  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x011b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0126  */
    /* JADX WARN: Code duplicated, block: B:95:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x013f  */
    public static final void j(final qbx qbxVar, final Function0 function0, final String str, final String str2, final o7l o7lVar, long j, final boolean z, boolean z2, y3e y3eVar, gh5 gh5Var, rk5 rk5Var, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z3;
        final gh5 gh5Var2;
        final long j2;
        final boolean z4;
        y3e y3eVar2;
        wce wceVar;
        f6s f6sVarE;
        long j3;
        boolean z5;
        uhl uhlVarN0;
        boolean z6;
        Object objO0;
        Function1 function1;
        int iP;
        Function1 function2;
        int i7;
        boolean z7;
        boolean zC;
        int i8;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean zH;
        Object objO1;
        int i9;
        int i10;
        boolean z11;
        boolean zH2;
        Object objO2;
        Function1 function3;
        vuh vuhVar;
        boolean z12;
        Object objO3;
        byte b;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objO4;
        Object objInvoke;
        int i11;
        y3e y3eVar3 = y3eVar;
        qbxVar.getClass();
        h0p h0pVar = qbxVar.a;
        function0.getClass();
        str.getClass();
        str2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-837352099);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(qbxVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.h(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar2.h(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        int i12 = i2 & 32;
        if (i12 != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            i3 |= wceVar2.g(j) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i3 |= wceVar2.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i13 = i2 & 128;
        if (i13 == 0) {
            if ((i & 12582912) == 0) {
                i4 = i3 | (wceVar2.i(z2) ? 8388608 : 4194304);
            }
            i5 = i4 | 100663296;
            if ((i & 805306368) == 0) {
                if (wceVar2.j(y3eVar3)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i5 |= i11;
            }
            i6 = i5;
            if ((306783379 & i6) == 306783378) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (wceVar2.t0(i6 & 1, z3)) {
                if (i12 != 0) {
                    j3 = fbx.a;
                } else {
                    j3 = j;
                }
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                uhlVarN0 = al6.N0(function0, wceVar2);
                if ((i6 & 234881024) == 67108864) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (z6 || objO0 == pk5Var) {
                    objO0 = new o0x((byte) 18);
                    wceVar2.R0(objO0);
                }
                function1 = (Function1) objO0;
                iP = h0pVar.p();
                if (h0pVar.m() > 0) {
                    if (z) {
                        i7 = iP;
                        objInvoke = function1.invoke(Integer.valueOf(i7));
                        objInvoke.getClass();
                        function2 = function1;
                        if (qbxVar.c.contains(objInvoke)) {
                        }
                        if (!zC && !z5) {
                            z7 = true;
                        }
                        Object[] objArr = {qbxVar, Integer.valueOf(i7), Boolean.valueOf(z7), new wu9(j3)};
                        boolean zI = wceVar2.i(z7);
                        i8 = i6 & 14;
                        if (i8 == 4) {
                            z8 = true;
                        } else {
                            z8 = z7;
                        }
                        boolean z16 = zI | z8;
                        z9 = z7;
                        if ((i6 & 458752) == 131072) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        zH = z16 | z10 | wceVar2.h(uhlVarN0);
                        objO1 = wceVar2.o0();
                        if (!zH || objO1 == pk5Var) {
                            i9 = i8;
                            i10 = 4;
                            mpn mpnVar = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                            wceVar2.R0(mpnVar);
                            objO1 = mpnVar;
                        } else {
                            i9 = i8;
                            i10 = 4;
                        }
                        isg.n(objArr, (Function2) objO1, wceVar2);
                        if (i9 == i10) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zH2 = wceVar2.h(uhlVarN0) | z11;
                        objO2 = wceVar2.o0();
                        if (zH2 || objO2 == pk5Var) {
                            objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                            wceVar2.R0(objO2);
                        }
                        function3 = (Function1) objO2;
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode = Long.hashCode(wceVar2.T);
                        q2q q2qVarP = wceVar2.p();
                        o7l o7lVarF = e78.F(wceVar2, o7lVar);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar2.J0();
                        long j4 = j3;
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
                        h0p h0pVar2 = qbxVar.a;
                        o7l o7lVarD = phw.d(l7l.b, 1.0f);
                        if (i9 == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objO3 = wceVar2.o0();
                        b = 6;
                        if (z12 || objO3 == pk5Var) {
                            objO3 = new lqw(qbxVar, b);
                            wceVar2.R0(objO3);
                        }
                        Function1 function4 = (Function1) objO3;
                        o7lVarD.getClass();
                        function4.getClass();
                        function3.getClass();
                        o7l o7lVarA = owx.a(o7lVarD, Unit.a, new y03(function4, function3, b));
                        if ((r19 & 896) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        boolean zH3 = wceVar2.h(function3) | z13;
                        if ((r19 & 7168) == 2048) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = zH3 | z14;
                        objO4 = wceVar2.o0();
                        if (z15 || objO4 == pk5Var) {
                            objO4 = new fxq(str, str2, function3, (byte) 1);
                            wceVar2.R0(objO4);
                        }
                        gh5Var2 = gh5Var;
                        int i14 = i6 >> 24;
                        ln1.c(h0pVar2, yhv.c(o7lVarA, false, (Function1) objO4), null, null, 1, 0.0f, null, null, false, null, null, null, null, szr.K(-749457756, wceVar2, new nb(function2, (Object) qbxVar, (b4e) gh5Var2, (byte) 24)), wceVar2, 24576, (i14 & 14) | 24576, 15340);
                        wce wceVar3 = wceVar2;
                        y3e y3eVar4 = y3eVar;
                        y3eVar4.invoke(fk3.a, wceVar3, Integer.valueOf((i14 & SyslogConstants.LOG_ALERT) | 6));
                        wceVar3.w(true);
                        z4 = z5;
                        j2 = j4;
                        wceVar = wceVar3;
                        y3eVar2 = y3eVar4;
                    } else {
                        function2 = function1;
                        i7 = iP;
                    }
                    if (((Boolean) ((nqw) qbxVar.f).getValue()).booleanValue() && !h0pVar.k.b()) {
                        wceVar2.F0(-1536454388);
                        zC = ((i2i) ((e430) wceVar2.n(lm5.u))).c();
                        z7 = false;
                        wceVar2.w(false);
                    }
                    if (!zC) {
                    }
                    Object[] objArr2 = {qbxVar, Integer.valueOf(i7), Boolean.valueOf(z7), new wu9(j3)};
                    boolean zI2 = wceVar2.i(z7);
                    i8 = i6 & 14;
                    if (i8 == 4) {
                        z8 = true;
                    } else {
                        z8 = z7;
                    }
                    boolean z17 = zI2 | z8;
                    z9 = z7;
                    if ((i6 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    zH = z17 | z10 | wceVar2.h(uhlVarN0);
                    objO1 = wceVar2.o0();
                    if (zH) {
                        i9 = i8;
                        i10 = 4;
                        mpn mpnVar2 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                        wceVar2.R0(mpnVar2);
                        objO1 = mpnVar2;
                    } else {
                        i9 = i8;
                        i10 = 4;
                        mpn mpnVar3 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                        wceVar2.R0(mpnVar3);
                        objO1 = mpnVar3;
                    }
                    isg.n(objArr2, (Function2) objO1, wceVar2);
                    if (i9 == i10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zH2 = wceVar2.h(uhlVarN0) | z11;
                    objO2 = wceVar2.o0();
                    if (zH2) {
                        objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                        wceVar2.R0(objO2);
                    } else {
                        objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                        wceVar2.R0(objO2);
                    }
                    function3 = (Function1) objO2;
                    mok mokVarC2 = rj3.c(jy9.c, false);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVar);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar2.J0();
                    long j5 = j3;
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
                    h0p h0pVar3 = qbxVar.a;
                    o7l o7lVarD2 = phw.d(l7l.b, 1.0f);
                    if (i9 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO3 = wceVar2.o0();
                    b = 6;
                    if (z12) {
                        objO3 = new lqw(qbxVar, b);
                        wceVar2.R0(objO3);
                    } else {
                        objO3 = new lqw(qbxVar, b);
                        wceVar2.R0(objO3);
                    }
                    Function1 function5 = (Function1) objO3;
                    o7lVarD2.getClass();
                    function5.getClass();
                    function3.getClass();
                    o7l o7lVarA2 = owx.a(o7lVarD2, Unit.a, new y03(function5, function3, b));
                    if ((r19 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean zH4 = wceVar2.h(function3) | z13;
                    if ((r19 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zH4 | z14;
                    objO4 = wceVar2.o0();
                    if (z15) {
                        objO4 = new fxq(str, str2, function3, (byte) 1);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new fxq(str, str2, function3, (byte) 1);
                        wceVar2.R0(objO4);
                    }
                    gh5Var2 = gh5Var;
                    int i15 = i6 >> 24;
                    ln1.c(h0pVar3, yhv.c(o7lVarA2, false, (Function1) objO4), null, null, 1, 0.0f, null, null, false, null, null, null, null, szr.K(-749457756, wceVar2, new nb(function2, (Object) qbxVar, (b4e) gh5Var2, (byte) 24)), wceVar2, 24576, (i15 & 14) | 24576, 15340);
                    wce wceVar4 = wceVar2;
                    y3e y3eVar5 = y3eVar;
                    y3eVar5.invoke(fk3.a, wceVar4, Integer.valueOf((i15 & SyslogConstants.LOG_ALERT) | 6));
                    wceVar4.w(true);
                    z4 = z5;
                    j2 = j5;
                    wceVar = wceVar4;
                    y3eVar2 = y3eVar5;
                } else {
                    function2 = function1;
                    i7 = iP;
                }
                z7 = false;
                wceVar2.F0(-385444535);
                wceVar2.w(false);
                zC = false;
                if (!zC) {
                }
                Object[] objArr3 = {qbxVar, Integer.valueOf(i7), Boolean.valueOf(z7), new wu9(j3)};
                boolean zI3 = wceVar2.i(z7);
                i8 = i6 & 14;
                if (i8 == 4) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                boolean z18 = zI3 | z8;
                z9 = z7;
                if ((i6 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                zH = z18 | z10 | wceVar2.h(uhlVarN0);
                objO1 = wceVar2.o0();
                if (zH) {
                    i9 = i8;
                    i10 = 4;
                    mpn mpnVar4 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                    wceVar2.R0(mpnVar4);
                    objO1 = mpnVar4;
                } else {
                    i9 = i8;
                    i10 = 4;
                    mpn mpnVar5 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                    wceVar2.R0(mpnVar5);
                    objO1 = mpnVar5;
                }
                isg.n(objArr3, (Function2) objO1, wceVar2);
                if (i9 == i10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zH2 = wceVar2.h(uhlVarN0) | z11;
                objO2 = wceVar2.o0();
                if (zH2) {
                    objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                    wceVar2.R0(objO2);
                } else {
                    objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                    wceVar2.R0(objO2);
                }
                function3 = (Function1) objO2;
                mok mokVarC3 = rj3.c(jy9.c, false);
                int iHashCode3 = Long.hashCode(wceVar2.T);
                q2q q2qVarP3 = wceVar2.p();
                o7l o7lVarF3 = e78.F(wceVar2, o7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                long j6 = j3;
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
                h0p h0pVar4 = qbxVar.a;
                o7l o7lVarD3 = phw.d(l7l.b, 1.0f);
                if (i9 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO3 = wceVar2.o0();
                b = 6;
                if (z12) {
                    objO3 = new lqw(qbxVar, b);
                    wceVar2.R0(objO3);
                } else {
                    objO3 = new lqw(qbxVar, b);
                    wceVar2.R0(objO3);
                }
                Function1 function6 = (Function1) objO3;
                o7lVarD3.getClass();
                function6.getClass();
                function3.getClass();
                o7l o7lVarA3 = owx.a(o7lVarD3, Unit.a, new y03(function6, function3, b));
                if ((r19 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zH5 = wceVar2.h(function3) | z13;
                if ((r19 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zH5 | z14;
                objO4 = wceVar2.o0();
                if (z15) {
                    objO4 = new fxq(str, str2, function3, (byte) 1);
                    wceVar2.R0(objO4);
                } else {
                    objO4 = new fxq(str, str2, function3, (byte) 1);
                    wceVar2.R0(objO4);
                }
                gh5Var2 = gh5Var;
                int i16 = i6 >> 24;
                ln1.c(h0pVar4, yhv.c(o7lVarA3, false, (Function1) objO4), null, null, 1, 0.0f, null, null, false, null, null, null, null, szr.K(-749457756, wceVar2, new nb(function2, (Object) qbxVar, (b4e) gh5Var2, (byte) 24)), wceVar2, 24576, (i16 & 14) | 24576, 15340);
                wce wceVar5 = wceVar2;
                y3e y3eVar6 = y3eVar;
                y3eVar6.invoke(fk3.a, wceVar5, Integer.valueOf((i16 & SyslogConstants.LOG_ALERT) | 6));
                wceVar5.w(true);
                z4 = z5;
                j2 = j6;
                wceVar = wceVar5;
                y3eVar2 = y3eVar6;
            } else {
                gh5Var2 = gh5Var;
                wce wceVar6 = wceVar2;
                wceVar6.w0();
                j2 = j;
                z4 = z2;
                wceVar = wceVar6;
                y3eVar2 = y3eVar3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final y3e y3eVar7 = y3eVar2;
                f6sVarE.d = new Function2() { // from class: hbx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i | 1);
                        vzd.j(qbxVar, function0, str, str2, o7lVar, j2, z, z4, y3eVar7, gh5Var2, (rk5) obj, iI0, i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 12582912;
        i4 = i3;
        i5 = i4 | 100663296;
        if ((i & 805306368) == 0) {
            if (wceVar2.j(y3eVar3)) {
                i11 = 536870912;
            } else {
                i11 = 268435456;
            }
            i5 |= i11;
        }
        i6 = i5;
        if ((306783379 & i6) == 306783378) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (wceVar2.t0(i6 & 1, z3)) {
            if (i12 != 0) {
                j3 = fbx.a;
            } else {
                j3 = j;
            }
            if (i13 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            uhlVarN0 = al6.N0(function0, wceVar2);
            if ((i6 & 234881024) == 67108864) {
                z6 = true;
            } else {
                z6 = false;
            }
            objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z6) {
                objO0 = new o0x((byte) 18);
                wceVar2.R0(objO0);
            } else {
                objO0 = new o0x((byte) 18);
                wceVar2.R0(objO0);
            }
            function1 = (Function1) objO0;
            iP = h0pVar.p();
            if (h0pVar.m() > 0) {
                if (z) {
                    i7 = iP;
                    objInvoke = function1.invoke(Integer.valueOf(i7));
                    objInvoke.getClass();
                    function2 = function1;
                    if (qbxVar.c.contains(objInvoke)) {
                    }
                    if (!zC) {
                    }
                    Object[] objArr4 = {qbxVar, Integer.valueOf(i7), Boolean.valueOf(z7), new wu9(j3)};
                    boolean zI4 = wceVar2.i(z7);
                    i8 = i6 & 14;
                    if (i8 == 4) {
                        z8 = true;
                    } else {
                        z8 = z7;
                    }
                    boolean z19 = zI4 | z8;
                    z9 = z7;
                    if ((i6 & 458752) == 131072) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    zH = z19 | z10 | wceVar2.h(uhlVarN0);
                    objO1 = wceVar2.o0();
                    if (zH) {
                        i9 = i8;
                        i10 = 4;
                        mpn mpnVar6 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                        wceVar2.R0(mpnVar6);
                        objO1 = mpnVar6;
                    } else {
                        i9 = i8;
                        i10 = 4;
                        mpn mpnVar7 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                        wceVar2.R0(mpnVar7);
                        objO1 = mpnVar7;
                    }
                    isg.n(objArr4, (Function2) objO1, wceVar2);
                    if (i9 == i10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zH2 = wceVar2.h(uhlVarN0) | z11;
                    objO2 = wceVar2.o0();
                    if (zH2) {
                        objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                        wceVar2.R0(objO2);
                    } else {
                        objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                        wceVar2.R0(objO2);
                    }
                    function3 = (Function1) objO2;
                    mok mokVarC4 = rj3.c(jy9.c, false);
                    int iHashCode4 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP4 = wceVar2.p();
                    o7l o7lVarF4 = e78.F(wceVar2, o7lVar);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar2.J0();
                    long j7 = j3;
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
                    h0p h0pVar5 = qbxVar.a;
                    o7l o7lVarD4 = phw.d(l7l.b, 1.0f);
                    if (i9 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO3 = wceVar2.o0();
                    b = 6;
                    if (z12) {
                        objO3 = new lqw(qbxVar, b);
                        wceVar2.R0(objO3);
                    } else {
                        objO3 = new lqw(qbxVar, b);
                        wceVar2.R0(objO3);
                    }
                    Function1 function7 = (Function1) objO3;
                    o7lVarD4.getClass();
                    function7.getClass();
                    function3.getClass();
                    o7l o7lVarA4 = owx.a(o7lVarD4, Unit.a, new y03(function7, function3, b));
                    if ((r19 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean zH6 = wceVar2.h(function3) | z13;
                    if ((r19 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = zH6 | z14;
                    objO4 = wceVar2.o0();
                    if (z15) {
                        objO4 = new fxq(str, str2, function3, (byte) 1);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new fxq(str, str2, function3, (byte) 1);
                        wceVar2.R0(objO4);
                    }
                    gh5Var2 = gh5Var;
                    int i17 = i6 >> 24;
                    ln1.c(h0pVar5, yhv.c(o7lVarA4, false, (Function1) objO4), null, null, 1, 0.0f, null, null, false, null, null, null, null, szr.K(-749457756, wceVar2, new nb(function2, (Object) qbxVar, (b4e) gh5Var2, (byte) 24)), wceVar2, 24576, (i17 & 14) | 24576, 15340);
                    wce wceVar7 = wceVar2;
                    y3e y3eVar8 = y3eVar;
                    y3eVar8.invoke(fk3.a, wceVar7, Integer.valueOf((i17 & SyslogConstants.LOG_ALERT) | 6));
                    wceVar7.w(true);
                    z4 = z5;
                    j2 = j7;
                    wceVar = wceVar7;
                    y3eVar2 = y3eVar8;
                } else {
                    function2 = function1;
                    i7 = iP;
                }
                if (((Boolean) ((nqw) qbxVar.f).getValue()).booleanValue()) {
                }
                if (!zC) {
                }
                Object[] objArr5 = {qbxVar, Integer.valueOf(i7), Boolean.valueOf(z7), new wu9(j3)};
                boolean zI5 = wceVar2.i(z7);
                i8 = i6 & 14;
                if (i8 == 4) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                boolean z110 = zI5 | z8;
                z9 = z7;
                if ((i6 & 458752) == 131072) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                zH = z110 | z10 | wceVar2.h(uhlVarN0);
                objO1 = wceVar2.o0();
                if (zH) {
                    i9 = i8;
                    i10 = 4;
                    mpn mpnVar8 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                    wceVar2.R0(mpnVar8);
                    objO1 = mpnVar8;
                } else {
                    i9 = i8;
                    i10 = 4;
                    mpn mpnVar9 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                    wceVar2.R0(mpnVar9);
                    objO1 = mpnVar9;
                }
                isg.n(objArr5, (Function2) objO1, wceVar2);
                if (i9 == i10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zH2 = wceVar2.h(uhlVarN0) | z11;
                objO2 = wceVar2.o0();
                if (zH2) {
                    objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                    wceVar2.R0(objO2);
                } else {
                    objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                    wceVar2.R0(objO2);
                }
                function3 = (Function1) objO2;
                mok mokVarC5 = rj3.c(jy9.c, false);
                int iHashCode5 = Long.hashCode(wceVar2.T);
                q2q q2qVarP5 = wceVar2.p();
                o7l o7lVarF5 = e78.F(wceVar2, o7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                long j8 = j3;
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC5, ik5.g);
                h7z.f(wceVar2, q2qVarP5, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode5), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF5, ik5.d);
                h0p h0pVar6 = qbxVar.a;
                o7l o7lVarD5 = phw.d(l7l.b, 1.0f);
                if (i9 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO3 = wceVar2.o0();
                b = 6;
                if (z12) {
                    objO3 = new lqw(qbxVar, b);
                    wceVar2.R0(objO3);
                } else {
                    objO3 = new lqw(qbxVar, b);
                    wceVar2.R0(objO3);
                }
                Function1 function8 = (Function1) objO3;
                o7lVarD5.getClass();
                function8.getClass();
                function3.getClass();
                o7l o7lVarA5 = owx.a(o7lVarD5, Unit.a, new y03(function8, function3, b));
                if ((r19 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zH7 = wceVar2.h(function3) | z13;
                if ((r19 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zH7 | z14;
                objO4 = wceVar2.o0();
                if (z15) {
                    objO4 = new fxq(str, str2, function3, (byte) 1);
                    wceVar2.R0(objO4);
                } else {
                    objO4 = new fxq(str, str2, function3, (byte) 1);
                    wceVar2.R0(objO4);
                }
                gh5Var2 = gh5Var;
                int i18 = i6 >> 24;
                ln1.c(h0pVar6, yhv.c(o7lVarA5, false, (Function1) objO4), null, null, 1, 0.0f, null, null, false, null, null, null, null, szr.K(-749457756, wceVar2, new nb(function2, (Object) qbxVar, (b4e) gh5Var2, (byte) 24)), wceVar2, 24576, (i18 & 14) | 24576, 15340);
                wce wceVar8 = wceVar2;
                y3e y3eVar9 = y3eVar;
                y3eVar9.invoke(fk3.a, wceVar8, Integer.valueOf((i18 & SyslogConstants.LOG_ALERT) | 6));
                wceVar8.w(true);
                z4 = z5;
                j2 = j8;
                wceVar = wceVar8;
                y3eVar2 = y3eVar9;
            } else {
                function2 = function1;
                i7 = iP;
            }
            z7 = false;
            wceVar2.F0(-385444535);
            wceVar2.w(false);
            zC = false;
            if (!zC) {
            }
            Object[] objArr6 = {qbxVar, Integer.valueOf(i7), Boolean.valueOf(z7), new wu9(j3)};
            boolean zI6 = wceVar2.i(z7);
            i8 = i6 & 14;
            if (i8 == 4) {
                z8 = true;
            } else {
                z8 = z7;
            }
            boolean z111 = zI6 | z8;
            z9 = z7;
            if ((i6 & 458752) == 131072) {
                z10 = true;
            } else {
                z10 = z7;
            }
            zH = z111 | z10 | wceVar2.h(uhlVarN0);
            objO1 = wceVar2.o0();
            if (zH) {
                i9 = i8;
                i10 = 4;
                mpn mpnVar10 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                wceVar2.R0(mpnVar10);
                objO1 = mpnVar10;
            } else {
                i9 = i8;
                i10 = 4;
                mpn mpnVar11 = new mpn(z9, qbxVar, j3, uhlVarN0, (Continuation) null);
                wceVar2.R0(mpnVar11);
                objO1 = mpnVar11;
            }
            isg.n(objArr6, (Function2) objO1, wceVar2);
            if (i9 == i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            zH2 = wceVar2.h(uhlVarN0) | z11;
            objO2 = wceVar2.o0();
            if (zH2) {
                objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                wceVar2.R0(objO2);
            } else {
                objO2 = new mdw((Object) qbxVar, (Object) uhlVarN0, (byte) 9);
                wceVar2.R0(objO2);
            }
            function3 = (Function1) objO2;
            mok mokVarC6 = rj3.c(jy9.c, false);
            int iHashCode6 = Long.hashCode(wceVar2.T);
            q2q q2qVarP6 = wceVar2.p();
            o7l o7lVarF6 = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            long j9 = j3;
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC6, ik5.g);
            h7z.f(wceVar2, q2qVarP6, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode6), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF6, ik5.d);
            h0p h0pVar7 = qbxVar.a;
            o7l o7lVarD6 = phw.d(l7l.b, 1.0f);
            if (i9 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            objO3 = wceVar2.o0();
            b = 6;
            if (z12) {
                objO3 = new lqw(qbxVar, b);
                wceVar2.R0(objO3);
            } else {
                objO3 = new lqw(qbxVar, b);
                wceVar2.R0(objO3);
            }
            Function1 function9 = (Function1) objO3;
            o7lVarD6.getClass();
            function9.getClass();
            function3.getClass();
            o7l o7lVarA6 = owx.a(o7lVarD6, Unit.a, new y03(function9, function3, b));
            if ((r19 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zH8 = wceVar2.h(function3) | z13;
            if ((r19 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zH8 | z14;
            objO4 = wceVar2.o0();
            if (z15) {
                objO4 = new fxq(str, str2, function3, (byte) 1);
                wceVar2.R0(objO4);
            } else {
                objO4 = new fxq(str, str2, function3, (byte) 1);
                wceVar2.R0(objO4);
            }
            gh5Var2 = gh5Var;
            int i19 = i6 >> 24;
            ln1.c(h0pVar7, yhv.c(o7lVarA6, false, (Function1) objO4), null, null, 1, 0.0f, null, null, false, null, null, null, null, szr.K(-749457756, wceVar2, new nb(function2, (Object) qbxVar, (b4e) gh5Var2, (byte) 24)), wceVar2, 24576, (i19 & 14) | 24576, 15340);
            wce wceVar9 = wceVar2;
            y3e y3eVar10 = y3eVar;
            y3eVar10.invoke(fk3.a, wceVar9, Integer.valueOf((i19 & SyslogConstants.LOG_ALERT) | 6));
            wceVar9.w(true);
            z4 = z5;
            j2 = j9;
            wceVar = wceVar9;
            y3eVar2 = y3eVar10;
        } else {
            gh5Var2 = gh5Var;
            wce wceVar10 = wceVar2;
            wceVar10.w0();
            j2 = j;
            z4 = z2;
            wceVar = wceVar10;
            y3eVar2 = y3eVar3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final y3e y3eVar11 = y3eVar2;
            f6sVarE.d = new Function2() { // from class: hbx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    vzd.j(qbxVar, function0, str, str2, o7lVar, j2, z, z4, y3eVar11, gh5Var2, (rk5) obj, iI0, i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final Object k(Object obj, boolean z) {
        vch vchVar;
        obj.getClass();
        if (z) {
            obj = (udh) obj;
            if ((obj instanceof tdh) && (vchVar = ((tdh) obj).i) != null) {
                evd wrapperFqName = vchVar.getWrapperFqName();
                if (wrapperFqName == null) {
                    wbh.a(4);
                    throw null;
                }
                String strReplace = wrapperFqName.a.a.replace(CoreConstants.DOT, '/');
                if (strReplace != null) {
                    return new sdh(strReplace);
                }
                wbh.a(7);
                throw null;
            }
        }
        return obj;
    }

    public static final String l(String str) {
        return d6e.B("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '", str, "')");
    }

    public static String m(cuq cuqVar) {
        StringBuilder sb = new StringBuilder();
        int size = cuqVar.b.a.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = 0;
        }
        for (double[] dArr : cuqVar.a) {
            int i2 = 0;
            while (true) {
                if (i2 < dArr.length) {
                    double dDoubleValue = ((Double) cuqVar.b.b.get(i2)).doubleValue() * dArr[i2];
                    long jRound = dDoubleValue < 0.0d ? Math.round(Math.abs(dDoubleValue)) * (-1) : Math.round(dDoubleValue);
                    long j = jRound - jArr[i2];
                    jArr[i2] = jRound;
                    long j2 = j << 1;
                    if (j < 0) {
                        j2 = ~j2;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    while (j2 >= 32) {
                        sb2.append((char) (((j2 & 31) | 32) + 63));
                        j2 >>= 5;
                    }
                    sb2.append((char) (j2 + 63));
                    sb.append(sb2.toString());
                    i2++;
                }
            }
        }
        return sb.toString();
    }

    public static final boolean n(int i, int i2) {
        return i == i2;
    }

    public static String o(wr3 wr3Var) {
        StringBuilder sb = new StringBuilder(wr3Var.size());
        for (int i = 0; i < wr3Var.size(); i++) {
            byte bD = wr3Var.d(i);
            if (bD == 34) {
                sb.append("\\\"");
            } else if (bD == 39) {
                sb.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb.append(CoreConstants.ESCAPE_CHAR);
                            sb.append((char) (((bD >>> 6) & 3) + 48));
                            sb.append((char) (((bD >>> 3) & 7) + 48));
                            sb.append((char) ((bD & 7) + 48));
                        } else {
                            sb.append((char) bD);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final Activity p(Context context) {
        context.getClass();
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return p(baseContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final l8i q(Context context) {
        if (context == 0) {
            return null;
        }
        if (context instanceof l8i) {
            return (l8i) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return q(baseContext);
    }

    public static x3j r(c7e c7eVar) {
        c7eVar.getClass();
        f8j f8jVar = c7eVar.a;
        id20 id20VarC = f8jVar.c();
        id20 id20VarC0 = szi.c0(s9j.G(f8jVar.e(), 90.0d).c().v(id20VarC).o());
        id20 id20VarC1 = szi.c0(s9j.G(f8jVar.e(), 0.0d).c().v(id20VarC).o());
        List listJ = iz4.j(id20VarC0, id20VarC1, szi.c0(new id20((id20VarC1.l(2) * id20VarC0.l(1)) - (id20VarC1.l(1) * id20VarC0.l(2)), (id20VarC1.l(0) * id20VarC0.l(2)) - (id20VarC1.l(2) * id20VarC0.l(0)), (id20VarC1.l(1) * id20VarC0.l(0)) - (id20VarC1.l(0) * id20VarC0.l(1))).o()));
        listJ.getClass();
        if (listJ.size() <= 0) {
            k530.l("Matrix.fromRowVectors: empty list of vectors (cannot determine dimensions)");
            return null;
        }
        int i = ((kd20) CollectionsKt.U(listJ)).d;
        if (i <= 0) {
            k530.l("Matrix.fromRowVectors: row vectors cannot be empty");
            return null;
        }
        List list = listJ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((kd20) it.next()).d != i) {
                    k530.l("Matrix.fromRowVectors: all row vectors must have same length");
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((kd20) it2.next()).c);
        }
        Iterator it3 = arrayList.iterator();
        if (!it3.hasNext()) {
            k530.o("Empty collection can't be reduced.");
            return null;
        }
        Object next = it3.next();
        while (it3.hasNext()) {
            double[] dArr = (double[]) it3.next();
            pl1 pl1Var = new pl1((byte) 2);
            pl1Var.b((double[]) next);
            pl1Var.b(dArr);
            next = pl1Var.j();
        }
        imk imkVar = new imk(listJ.size(), i, (double[]) next);
        return new x3j(c7eVar, id20VarC, imkVar, imkVar.i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object s(ios iosVar, Member member, Object obj) throws IllegalPropertyDelegateAccessException {
        try {
            w59.o.getClass();
            Object obj2 = w59.q;
            if (obj == obj2 || obj2 == null) {
                List parameters = iosVar.getParameters();
                if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                    Iterator it = parameters.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (((vfh) it.next()).b() != ufh.EXTENSION_RECEIVER);
                }
                throw new RuntimeException(CoreConstants.SINGLE_QUOTE_CHAR + iosVar + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objY = fos.H(iosVar) ? fos.y(iosVar) : obj;
            w59.o.getClass();
            Object obj3 = w59.q;
            if (objY == obj3) {
                objY = null;
            }
            if (!fos.H(iosVar)) {
                obj = null;
            }
            if (obj == obj3) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(fos.E(iosVar));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objY);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objY == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    cls.getClass();
                    objY = xa20.f(cls);
                }
                return method.invoke(null, objY);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                cls2.getClass();
                obj = xa20.f(cls2);
            }
            return method2.invoke(null, objY, obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalPropertyDelegateAccessException("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e2);
        }
    }

    public static Intent t(Context context, String str, String str2) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) OAuth2Activity.class);
        intent.putExtra("extra:authUrl", str);
        intent.putExtra("extra:callerState", str2);
        return intent;
    }

    public static final List u(ckl cklVar) {
        cklVar.getClass();
        String strB = cklVar.b();
        strB.getClass();
        evd evdVar = abh.a;
        if (c.t(strB, "get", false) || c.t(strB, "is", false)) {
            ckl cklVarZ = z(cklVar, "get", null, 12);
            if (cklVarZ == null) {
                cklVarZ = z(cklVar, "is", null, 8);
            }
            return iz4.k(cklVarZ);
        }
        if (c.t(strB, "set", false)) {
            return w52.v(new ckl[]{z(cklVar, "set", null, 4), z(cklVar, "set", "is", 4)});
        }
        List list = (List) ep3.b.get(cklVar);
        return list == null ? y9a.b : list;
    }

    public static final boolean v(hxp hxpVar) {
        hxpVar.getClass();
        return Intrinsics.f(hxpVar, gxp.a);
    }

    public static final boolean w(ios iosVar) {
        iosVar.getClass();
        return cfh.b.f(iosVar.getSignature());
    }

    public static Intent x(Context context, ywn ywnVar) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) OutdoorLensActivity.class);
        t8h t8hVar = u8h.d;
        t8hVar.getClass();
        intent.putExtra("start_destination", t8hVar.c(ywn.Companion.serializer(), ywnVar));
        intent.addFlags(268435456);
        return intent;
    }

    public static final s9p y(z58 z58Var) {
        long jC = z58Var.c("Keys.ParkDownloadContentWorker.AreaId", 0L);
        String strD = z58Var.d("Keys.ParkDownloadContentWorker.ParkName");
        if (strD == null) {
            strD = "";
        }
        return new s9p(new php(jC, strD, new es3(z58Var.b(0.0d, "Keys.ParkDownloadContentWorker.EstimatedDownloadSize")), z58Var.c("Keys.ParkDownloadContentWorker.TrailCount", 0L)), (byte) 0);
    }

    public static ckl z(ckl cklVar, String str, String str2, int i) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if (!cklVar.c) {
            String strC = cklVar.c();
            if (c.t(strC, str, false) && strC.length() != str.length() && ('a' > (cCharAt = strC.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return ckl.e(str2.concat(StringsKt.Y(str, strC)));
                }
                if (!z) {
                    return cklVar;
                }
                String strY = StringsKt.Y(str, strC);
                if (strY.length() != 0 && c5q.C(0, strY)) {
                    if (strY.length() != 1 && c5q.C(1, strY)) {
                        Iterator it = new IntRange(0, strY.length() - 1, 1).iterator();
                        do {
                            if (!((oug) it).d) {
                                next = null;
                                break;
                            }
                            next = ((hug) it).next();
                        } while (c5q.C(((Number) next).intValue(), strY));
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            strY = c5q.O(strY.substring(0, iIntValue)).concat(strY.substring(iIntValue));
                        } else {
                            strY = c5q.O(strY);
                        }
                    } else if (strY.length() != 0 && 'A' <= (cCharAt2 = strY.charAt(0)) && cCharAt2 < '[') {
                        strY = Character.toLowerCase(cCharAt2) + strY.substring(1);
                    }
                }
                if (ckl.f(strY)) {
                    return ckl.e(strY);
                }
            }
        }
        return null;
    }
}
