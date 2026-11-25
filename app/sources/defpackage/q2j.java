package defpackage;

import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q2j implements gb30 {
    public static final /* synthetic */ int b = 0;
    public static final /* synthetic */ int c = 0;

    public static final void A(List list, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1015723146);
        byte b2 = 2;
        int i2 = (wceVar.h(list) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.H;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            boolean zE = wceVar.e(f);
            Object objO0 = wceVar.o0();
            if (zE || objO0 == qk5.a) {
                objO0 = new wfj(f, b2);
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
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
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(271902656);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                y((pqx) it.next(), wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d01(list, i, (byte) 8);
        }
    }

    public static final void B(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(944512783);
        int i2 = i | 6;
        byte b2 = 25;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.E;
            x05 x05VarA = v05.a(new j42(f, true, new b31(b2)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            jy9Var.F(phw.o(l7lVar, 94.0f, 22.0f), 2.0f, false, wceVar, 54, 4);
            jy9Var.F(phw.o(l7lVar, 342.0f, 256.0f), f, false, wceVar, 6, 4);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, b2);
        }
    }

    public static final void C(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(588904498);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.H, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            wceVar.F0(-70733197);
            for (int i3 = 0; i3 < 2; i3++) {
                d(null, wceVar, 0);
            }
            wceVar.w(false);
            B(null, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 23);
        }
    }

    public static final void D(pgy pgyVar, Function0 function0, Function1 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-35279017);
        int i2 = i | (wceVar.h(pgyVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            r(pgyVar, function0, function1, function2, wceVar, i2 & 8190);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) pgyVar, (Object) function0, (Object) function1, (Object) function2, (Object) o7lVar, i, (byte) 2);
        }
    }

    public static final void E(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1229488036);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarV = phw.v(phw.e(l7lVar, 1.0f), 3);
            float f = y29.C;
            o7l o7lVarJ0 = ut3.J0(o7lVarV, 0.0f, f, 0.0f, y29.G, 5);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            vlf.u.y(new bpy(R.string.preference_title_connect_device), new uvh(1.0f, true), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            e78.d(wceVar, phw.r(l7lVar, f));
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.D, uq50.d0(wceVar, R.string.send_to_device_accessibility_close_content_description), uq50.d0(wceVar, R.string.send_to_device_accessibility_close_on_click_label), null, false, a8g.SMALL, null, null, function0, wceVar, ((i2 << 24) & 234881024) | 196608, 216);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i, (byte) 26);
        }
    }

    public static final void F(List list, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        int i3;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(148218813);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                z = true;
            }
            o7l o7lVarW = phw.w(o7lVar, 3);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.Q(yg8.n(o7lVarW, d19.d.d(wceVar), bb20.k), z, new ege(list, (byte) 3), wceVar, (i3 >> 3) & SyslogConstants.LOG_ALERT), wceVar, 0);
        } else {
            wceVar.w0();
        }
        boolean z2 = z;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w1x(list, o7lVar, z2, i, i2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void G(q000 q000Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        l7l l7lVar;
        jy9 jy9Var = jy9.r;
        q000Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-564625987);
        int i2 = i | (wceVar.h(q000Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            if (q000Var.a()) {
                wceVar.F0(-497672076);
                bpy text = q000Var.getText();
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                l7lVar = l7lVar2;
                jy9Var.E(text, null, function0, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 48, 4080);
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                wceVar.F0(-497439297);
                bpy text2 = q000Var.getText();
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                jy9Var.y(text2, null, function0, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 48, 4080);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(q000Var, function0, o7lVar2, i, (byte) 16);
        }
    }

    public static final void H(List list, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        List list2;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(203617935);
        int i2 = (wceVar.i(z) ? 32 : 16) | i | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarW = phw.w(o7lVar, 3);
            mx8 mx8Var = zfx.a;
            list2 = list;
            rj3.a(c4z.c(yg8.n(o7lVarW, d19.d.d(wceVar), bb20.k), list2, null, null, !z, 6), wceVar, 0);
        } else {
            list2 = list;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q1r((Object) list2, z, (Object) o7lVar, i, (byte) 9);
        }
    }

    public static int I(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    public static final bsq J(qg1 qg1Var) {
        og1 qtqVar;
        og1 bm4Var;
        sg1 sg1Var = sg1.PointAnnotation;
        sg1Var.getClass();
        int i = pg1.a[sg1Var.ordinal()];
        if (i != 1) {
            if (i == 2) {
                xs2 xs2Var = qg1Var.b;
                if (xs2Var == null) {
                    Intrinsics.l("delegateProvider");
                    throw null;
                }
                bm4Var = new bm4(xs2Var);
            } else if (i == 3) {
                xs2 xs2Var2 = qg1Var.b;
                if (xs2Var2 == null) {
                    Intrinsics.l("delegateProvider");
                    throw null;
                }
                qtqVar = new buq(xs2Var2, buq.w.incrementAndGet(), "polylineAnnotation", auq.b);
                Boolean bool = Boolean.FALSE;
                LinkedHashMap linkedHashMap = qtqVar.b;
                linkedHashMap.put("line-join", bool);
                linkedHashMap.put("line-sort-key", bool);
                linkedHashMap.put("line-z-offset", bool);
                linkedHashMap.put("line-blur", bool);
                linkedHashMap.put("line-border-color", bool);
                linkedHashMap.put("line-border-width", bool);
                linkedHashMap.put("line-color", bool);
                linkedHashMap.put("line-emissive-strength", bool);
                linkedHashMap.put("line-gap-width", bool);
                linkedHashMap.put("line-offset", bool);
                linkedHashMap.put("line-opacity", bool);
                linkedHashMap.put("line-pattern", bool);
                linkedHashMap.put("line-width", bool);
                linkedHashMap.put("line-border-color-use-theme", bool);
                linkedHashMap.put("line-color-use-theme", bool);
            } else {
                if (i != 4) {
                    k530.a();
                    return null;
                }
                xs2 xs2Var3 = qg1Var.b;
                if (xs2Var3 == null) {
                    Intrinsics.l("delegateProvider");
                    throw null;
                }
                bm4Var = new bsq(xs2Var3);
            }
            int i2 = qg1Var.d;
            int i3 = qg1Var.e;
            bm4Var.d = i2;
            bm4Var.e = i3;
            qg1Var.c.add(new WeakReference(bm4Var));
            return (bsq) bm4Var;
        }
        xs2 xs2Var4 = qg1Var.b;
        if (xs2Var4 == null) {
            Intrinsics.l("delegateProvider");
            throw null;
        }
        qtqVar = new qtq(xs2Var4, qtq.w.incrementAndGet(), "polygonAnnotation", ptq.b);
        Boolean bool2 = Boolean.FALSE;
        LinkedHashMap linkedHashMap2 = qtqVar.b;
        linkedHashMap2.put("fill-construct-bridge-guard-rail", bool2);
        linkedHashMap2.put("fill-sort-key", bool2);
        linkedHashMap2.put("fill-bridge-guard-rail-color", bool2);
        linkedHashMap2.put("fill-color", bool2);
        linkedHashMap2.put("fill-opacity", bool2);
        linkedHashMap2.put("fill-outline-color", bool2);
        linkedHashMap2.put("fill-pattern", bool2);
        linkedHashMap2.put("fill-tunnel-structure-color", bool2);
        linkedHashMap2.put("fill-z-offset", bool2);
        linkedHashMap2.put("fill-bridge-guard-rail-color-use-theme", bool2);
        linkedHashMap2.put("fill-color-use-theme", bool2);
        linkedHashMap2.put("fill-outline-color-use-theme", bool2);
        linkedHashMap2.put("fill-tunnel-structure-color-use-theme", bool2);
        bm4Var = qtqVar;
        int i4 = qg1Var.d;
        int i5 = qg1Var.e;
        bm4Var.d = i4;
        bm4Var.e = i5;
        qg1Var.c.add(new WeakReference(bm4Var));
        return (bsq) bm4Var;
    }

    public static c4l L(c4l c4lVar, huh huhVar, ioy ioyVar, j39 j39Var, fqd fqdVar) {
        if (c4lVar != null && huhVar == c4lVar.a && koy.e(ioyVar, huhVar).equals(c4lVar.b) && j39Var.b() == c4lVar.c.b && fqdVar == c4lVar.d) {
            return c4lVar;
        }
        c4l c4lVar2 = c4l.h;
        if (c4lVar2 != null && huhVar == c4lVar2.a && koy.e(ioyVar, huhVar).equals(c4lVar2.b) && j39Var.b() == c4lVar2.c.b && fqdVar == c4lVar2.d) {
            return c4lVar2;
        }
        c4l c4lVar3 = new c4l(huhVar, koy.e(ioyVar, huhVar), new m39(j39Var.b(), j39Var.u0()), fqdVar);
        c4l.h = c4lVar3;
        return c4lVar3;
    }

    public static swf N(alk alkVar) {
        return new swf((Object) alkVar, (byte) 7);
    }

    public static void O() {
        int i = h5p.b;
    }

    public static NotificationChannelGroup P(NotificationManager notificationManager, String str) {
        return notificationManager.getNotificationChannelGroup(str);
    }

    public static f2w Q(rnw rnwVar) {
        if (rnwVar instanceof pnw) {
            return null;
        }
        if (!(rnwVar instanceof qnw)) {
            k530.a();
            return null;
        }
        zeg zegVar = ((qnw) rnwVar).a;
        m3a m3aVar = new m3a();
        ArrayList arrayList = zegVar.b;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new gq(((fq) it.next()).a));
        }
        snw snwVar = new snw(m3aVar, arrayList2);
        f2w f2wVar = new f2w();
        f2wVar.c = snwVar;
        f2wVar.e = new y6g(arrayList2);
        f2wVar.g = new k3a();
        return f2wVar;
    }

    public static int R(t7f t7fVar) {
        if (!(t7fVar instanceof d8v)) {
            return t7fVar.a();
        }
        d8v d8vVar = (d8v) t7fVar;
        if (d8vVar.n() == 0) {
            return 1;
        }
        int iN = d8vVar.n();
        int iR = 0;
        for (int i = 0; i < iN; i++) {
            t7f t7fVarM = d8vVar.m(i);
            t7fVarM.getClass();
            iR += R(t7fVarM);
        }
        return iR;
    }

    public static final void S(String str) {
        r01.d(s39.z("RestorePurchaseLogger".concat(str)), null);
    }

    public static final yj T(mk1 mk1Var, Function1 function1) {
        return mk1Var.registerForActivityResult(new slf(), new rn10(function1, (byte) 0));
    }

    public static final yj U(Fragment fragment, Function1 function1) {
        yj yjVarRegisterForActivityResult = fragment.registerForActivityResult(new slf(), new rn10(function1, (byte) 1));
        yjVarRegisterForActivityResult.getClass();
        return yjVarRegisterForActivityResult;
    }

    public static final foj V(Function1 function1, rk5 rk5Var, int i) {
        function1.getClass();
        slf slfVar = new slf();
        boolean z = (((i & 14) ^ 6) > 4 && ((wce) rk5Var).h(function1)) || (i & 6) == 4;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (z || objO0 == qk5.a) {
            objO0 = new chy(function1, (byte) 14);
            wceVar.R0(objO0);
        }
        return nh60.t(slfVar, (Function1) objO0, wceVar, 0);
    }

    public static final kds W(kds kdsVar, xm6 xm6Var) {
        kdsVar.getClass();
        xm6Var.getClass();
        return kds.a(kdsVar, false, false, CollectionsKt.o0(xm6Var, kdsVar.c), null, null, null, false, false, false, null, 1019);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    public static final t210 X(t210 t210Var, zg1 zg1Var) {
        t210 t210VarI;
        t210Var.getClass();
        if (dh1.a(t210Var) == zg1Var) {
            return t210Var;
        }
        ch1 ch1Var = (ch1) dh1.b.getValue(t210Var, dh1.a[0]);
        if (ch1Var != null) {
            if (t210Var.isEmpty()) {
                t210VarI = t210Var;
            } else {
                i52 i52Var = t210Var.b;
                ArrayList arrayList = new ArrayList();
                for (Object obj : i52Var) {
                    if (!Intrinsics.f((ch1) obj, ch1Var)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == t210Var.b.d()) {
                    t210VarI = t210Var;
                } else {
                    t210.c.getClass();
                    t210VarI = z930.i(arrayList);
                }
            }
            if (t210VarI != null) {
                t210Var = t210VarI;
            }
        }
        if (zg1Var.iterator().hasNext() || !zg1Var.isEmpty()) {
            ch1 ch1Var2 = new ch1(zg1Var);
            z930 z930Var = t210.c;
            ceh cehVarB = ch1.b();
            z930Var.getClass();
            String strT = cehVarB.t();
            strT.getClass();
            if (t210Var.b.get(z930Var.k(strT)) == null) {
                return t210Var.isEmpty() ? new t210(a.c(ch1Var2)) : z930.i(CollectionsKt.t0(CollectionsKt.M0(t210Var), ch1Var2));
            }
        }
        return t210Var;
    }

    public static final t210 Y(zg1 zg1Var) {
        zg1Var.getClass();
        if (zg1Var.isEmpty()) {
            t210.c.getClass();
            return t210.d;
        }
        z930 z930Var = t210.c;
        List listC = a.c(new ch1(zg1Var));
        z930Var.getClass();
        return z930.i(listC);
    }

    public static void Z(long j, rd50 rd50Var, xs30[] xs30VarArr) {
        int i;
        int iO;
        int iT;
        while (true) {
            if (rd50Var.n() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (rd50Var.n() == 0) {
                    i = -1;
                    break;
                }
                int iT2 = rd50Var.t();
                i2 += iT2;
                if (iT2 != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            do {
                if (rd50Var.n() == 0) {
                    i3 = -1;
                    break;
                } else {
                    iT = rd50Var.t();
                    i3 += iT;
                }
            } while (iT == 255);
            int i4 = rd50Var.b + i3;
            if (i3 == -1 || i3 > rd50Var.n()) {
                uwm.T("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = rd50Var.c;
            } else if (i == 4 && i3 >= 8) {
                int iT3 = rd50Var.t();
                int iX = rd50Var.x();
                if (iX == 49) {
                    iO = rd50Var.o();
                    iX = 49;
                } else {
                    iO = 0;
                }
                int iT4 = rd50Var.t();
                if (iX == 47) {
                    rd50Var.k(1);
                    iX = 47;
                }
                boolean z = iT3 == 181 && (iX == 49 || iX == 47) && iT4 == 3;
                if (iX == 49) {
                    z &= iO == 1195456820;
                }
                if (z) {
                    a0(j, rd50Var, xs30VarArr);
                }
            }
            rd50Var.j(i4);
        }
    }

    public static final void a(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1621179820);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            byte b2 = 25;
            idu iduVarA = hdu.a(new j42(13.0f, true, new b31(b2)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, o7lVar2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            o7l o7lVarN = phw.n(o7lVar2, 48.0f);
            zfx.b.getClass();
            jy9Var.F(o7lVarN, y29.E, false, wceVar, 6, 4);
            x05 x05VarA = v05.a(new j42(5.0f, true, new b31(b2)), jy9.o, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            jy9Var.F(phw.o(o7lVar2, 61.0f, 12.0f), 2.0f, false, wceVar, 54, 4);
            jy9Var.F(phw.o(o7lVar2, 94.0f, 16.0f), 2.0f, false, wceVar, 54, 4);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar2, i, (byte) 24);
        }
    }

    public static void a0(long j, rd50 rd50Var, xs30[] xs30VarArr) {
        int iT = rd50Var.t();
        if ((iT & 64) != 0) {
            int i = iT & 31;
            rd50Var.k(1);
            int i2 = rd50Var.b;
            for (xs30 xs30Var : xs30VarArr) {
                int i3 = i * 3;
                rd50Var.j(i2);
                xs30Var.b(i3, rd50Var);
                i150.f(j != -9223372036854775807L);
                xs30Var.c(j, 1, i3, 0, null);
            }
        }
    }

    public static final void b(Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(761244153);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            chg.y.C(new apy("Braze & Other Vendors Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(1296759836, wceVar, new zt1(function1, (byte) 11)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s5p(function1, i, (byte) 23);
        }
    }

    public static final void c(final float f, rk5 rk5Var, final int i, final int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(565136732);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.e(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                f = 400.0f;
            }
            bx9 bx9Var = biw.a;
            jy9.G.F(ut3.J0(phw.g(phw.e(l7l.b, 1.0f), f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0.0f, false, wceVar, 0, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: o2j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    q2j.c(f, (rk5) obj, iI0, i2 ? 1 : 0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(147473274);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.E;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            jy9Var.F(phw.o(l7lVar, 94.0f, 22.0f), 2.0f, false, wceVar, 54, 4);
            jy9Var.F(phw.o(l7lVar, 342.0f, 120.0f), f, false, wceVar, 6, 4);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 26);
        }
    }

    public static final void e(rvp rvpVar, Function0 function0, Function1 function1, Function0 function2, Function0 function3, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function1 function4;
        o7l o7lVar2;
        rvpVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(173941122);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(rvpVar) : wceVar.j(rvpVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function4 = function1;
            i2 |= wceVar.j(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function3) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = b.a(0.0f);
                wceVar.R0(objO0);
            }
            fqw fqwVar = (fqw) objO0;
            float fG = fqwVar.g();
            long jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fG)) & 4294967295L;
            gh5 gh5VarK = szr.K(699329895, wceVar, new zgy(rvpVar, function2, fqwVar, b2));
            rvp rvpVar2 = rvp.d;
            x2j.m(rvpVar, function4, function3, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), gh5VarK, wceVar, (i3 & 14) | 24576 | ((i3 >> 3) & SyslogConstants.LOG_ALERT) | ((i3 >> 6) & 896));
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            o7lVar2 = l7lVar;
            vlfVar.r(bx8.D, "Close", "Close terrain sheet", null, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 21) & 234881024) | 197040, 216);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) rvpVar, (Object) function0, (Object) function1, (Object) function2, (Object) function3, (Object) o7lVar2, i, (byte) 17);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(533396867);
        if (wceVar.t0(i & 1, i != 0)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, 24.0f, 1);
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
            wceVar.F0(-1655110333);
            int i2 = 0;
            while (i2 < 4) {
                float f = i2 == 3 ? 0.65f : 1.0f;
                bx9 bx9Var = biw.a;
                jy9.G.F(phw.g(phw.e(l7lVar, f), 20.0f), 0.0f, false, wceVar, 0, 6);
                i2++;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 18);
        }
    }

    public static final void g(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1969158032);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            l7l l7lVar = l7l.b;
            jy9Var.F(phw.g(phw.r(l7lVar, 172.0f), 32.0f), 0.0f, false, wceVar, 6, 6);
            jy9Var.F(phw.g(phw.r(l7lVar, 48.0f), 16.0f), 0.0f, false, wceVar, 6, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 20);
        }
    }

    public static final void h(b220 b220Var, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(375730105);
        int i2 = i | (wceVar.h(b220Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            c6x c6xVar = b220Var.d.j;
            boolean zH = wceVar.h(c6xVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                pm9 pm9Var = (pm9) c6xVar.getValue();
                vn9 vn9Var = pm9Var.b;
                if (vn9Var instanceof pn9) {
                    vn9Var.getClass();
                    pm9Var = new pm9(pn9.a, vn9Var);
                }
                objO0 = al6.O(pm9Var);
                wceVar.R0(objO0);
            }
            vhl vhlVar = (vhl) objO0;
            boolean zJ = wceVar.j(c6xVar) | wceVar.j(vhlVar);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new lki((Object) c6xVar, (Object) vhlVar, (Continuation) null, (byte) 17);
                wceVar.R0(objO1);
            }
            isg.m(c6xVar, vhlVar, (Function2) objO1, wceVar);
            int i3 = i2 << 6;
            waj.C(yhz.a(b220Var.d, null, false, vhlVar, false, 31231), o7lVar, null, function0, function1, wceVar, (i3 & 7168) | 48 | (i3 & 57344), 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) b220Var, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 15);
        }
    }

    public static final void i(final tfg tfgVar, final tfg tfgVar2, final Function0 function0, final Function1 function1, final Function1 function2, o7l o7lVar, rk5 rk5Var, final int i) {
        Function0 function3;
        wce wceVar;
        final o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1599361731);
        int i2 = (wceVar2.h(tfgVar) ? 4 : 2) | i | (wceVar2.h(tfgVar2) ? 32 : 16);
        if ((i & 384) == 0) {
            function3 = function0;
            i2 |= wceVar2.j(function3) ? 256 : 128;
        } else {
            function3 = function0;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : tfgVar.b) {
                    if (obj instanceof b220) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (tfgVar2.b.contains(Long.valueOf(((b220) obj2).d.a))) {
                        arrayList2.add(obj2);
                    }
                }
                objO0 = isg.c0(CollectionsKt.F0(10, arrayList2));
                wceVar2.R0(objO0);
            }
            tfg tfgVar3 = (tfg) objO0;
            wceVar2.F0(-280939651);
            ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar3));
            Iterator it = tfgVar3.b.iterator();
            while (it.hasNext()) {
                arrayList3.add(((pm9) ut3.d0(((b220) it.next()).d.j, wceVar2, 0).getValue()).b);
            }
            wceVar2.w(false);
            ArrayList arrayListU0 = CollectionsKt.U0(tfgVar3, isg.c0(arrayList3));
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : arrayListU0) {
                vn9 vn9Var = (vn9) ((Pair) obj3).c;
                if (!(vn9Var instanceof pn9) && !(vn9Var instanceof sn9) && !(vn9Var instanceof rn9)) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add((b220) ((Pair) it2.next()).b);
            }
            egc egcVar = egc.w;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = sjk.e(new Pair(f7w.MidExpanded, n6w.b), new Pair(f7w.Expanded, k6w.b), new Pair(f7w.Hidden, m6w.b));
                wceVar2.R0(objO1);
            }
            f7w f7wVar = f7w.MidExpanded;
            zfx.b.getClass();
            Map mapE = sjk.e(new Pair(f7wVar, Float.valueOf(u84.Q(y29.E, wceVar2))), new Pair(f7w.Expanded, Float.valueOf(u84.Q(y29.J, wceVar2))));
            gh5 gh5VarK = szr.K(-1336994015, wceVar2, new kzh((Object) arrayList5, (Object) function1, (Object) tfgVar3, (Object) function2, (byte) 17));
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            egcVar.j(l7lVar, gh5VarK, (Map) objO1, false, f7wVar, null, null, null, null, null, function3, mapE, null, wceVar, 24630, (i3 >> 6) & 14, 5096);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: enj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    q2j.i(tfgVar, tfgVar2, function0, function1, function2, o7lVar2, (rk5) obj4, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void j(int i, rk5 rk5Var, Function0 function0, Function1 function1, boolean z) {
        int i2;
        boolean z2;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(995290213);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            z2 = z;
            c5q.e(z2, null, 0.0f, false, null, null, szr.K(-1784151631, wceVar, new apl(function0, function1)), wceVar, (i2 & 14) | 1572864, 62);
        } else {
            z2 = z;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tl9(z2, function1, function0, i);
        }
    }

    public static final void l(cpy cpyVar, y2e y2eVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        o7l o7lVar2;
        cpyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1414955028);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.j(y2eVar) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            fos.c(54.0f, phw.d(l7lVar, 1.0f), gh5Var, wceVar, 438, 0);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            Unit unit = Unit.a;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = es6.j;
                wceVar.R0(objO0);
            }
            o7l o7lVarA = owx.a(o7lVarD2, unit, (PointerInputEventHandler) objO0);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new c4p((byte) 25);
                wceVar.R0(objO1);
            }
            b0f.e(o7lVarA, 0.5f, (Function1) objO1, false, wceVar, 432, 8);
            fos.j(cpyVar, new bpy(R.string.trail_details_premium_insights_unlock_cta), i1r.Plus, y2eVar, fk3.a.a(l7lVar, jy9.d), mce.Transparent, wceVar, (i2 & 14) | 196992 | ((i2 << 6) & 7168), 0);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) cpyVar, (Object) y2eVar, (Object) o7lVar2, (Object) gh5Var, i, (byte) 12);
        }
    }

    public static final void m(String str, final long j, Function0 function0, final Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1196023078);
        byte b2 = 2;
        int i2 = i | (wceVar2.h(str) ? 4 : 2) | (wceVar2.g(j) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.h(o7lVar) ? 16384 : 8192);
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            l61 l61VarU = szi.U(str, wceVar2, i2 & 14);
            int i3 = i2 >> 3;
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            ri1.a.getClass();
            String strA = ri1.a(context);
            boolean zH = wceVar2.h(strA) | ((((i3 & 14) ^ 6) > 4 && wceVar2.g(j)) || (i3 & 6) == 4);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                oeg oegVar = new oeg(strA, d6e.j(j, "photos/", "/image"), zdg.c, tdg.b, "", false, null, false, false, null, null, null, null, null, null, 65504);
                pcg pcgVar = new pcg(context);
                pcgVar.c = oegVar.p;
                pcgVar.b(false);
                objO0 = pcgVar.a();
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            thj.s((rcg) objO0, null, o7lVar, szr.K(-1388730387, wceVar2, new e8q(l61VarU, b2)), szr.K(-846853177, wceVar2, new zf(function0, (byte) 5)), szr.K(869968931, wceVar2, new a4e() { // from class: kaq
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    rk5 rk5Var2 = (rk5) obj3;
                    int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iD & 1, (iD & 129) != 128)) {
                        Long lValueOf = Long.valueOf(j);
                        Function0 function2 = function1;
                        boolean zH2 = wceVar3.h(function2);
                        Object objO1 = wceVar3.o0();
                        if (zH2 || objO1 == qk5.a) {
                            objO1 = new mc5(function2, null, (byte) 15);
                            wceVar3.R0(objO1);
                        }
                        isg.k(wceVar3, lValueOf, (Function2) objO1);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), null, null, null, ofj.g, wceVar, ((i2 >> 6) & 896) | 1794096, 48, 128904);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iic(str, j, function0, function1, o7lVar, i);
        }
    }

    public static final void n(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-248249468);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, eg4.e, wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 21);
        }
    }

    public static final void o(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(243056425);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, eg4.f, wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 22);
        }
    }

    public static final void p(apy apyVar, cpy cpyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(775475291);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(apyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(cpyVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            c5q.g(l7lVar, null, null, null, 0, 0, szr.K(-1522163840, wceVar, new ggm(apyVar, cpyVar, function0, (byte) 29)), wceVar, ((i3 >> 9) & 14) | 1572864, 62);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) apyVar, (Object) cpyVar, (Object) function0, (Object) o7lVar2, i, (byte) 17);
        }
    }

    public static final void q(eer eerVar, Function0 function0, float f, rk5 rk5Var, int i) {
        int i2;
        float f2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1408804800);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(eerVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i & 384;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 256 : 128;
        }
        int i4 = i2 | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(phw.v(l7lVar, 3), 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarW = e78.w(androidx.compose.foundation.b.c(hzg.i(yg8.n(o7lVarE, my8.d.d(wceVar), pwt.b(16.0f)), pwt.b(16.0f)), false, uq50.d0(wceVar, R.string.profile_upgrade_banner_on_click_label), null, function0, 13));
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarW);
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
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = eerVar.b;
            h1rVar.getClass();
            h1r.a(i1rVar).a(ut3.H0(l7lVar, 16.0f, 0.0f, 2), wceVar, 6);
            vlf vlfVar = vlf.u;
            o7l o7lVarH0 = ut3.H0(new uvh(1.0f, true), 0.0f, 16.0f, 1);
            cpy cpyVar = eerVar.a;
            m29 m29Var = m29.d;
            vlfVar.I(cpyVar, o7lVarH0, null, m29Var, null, 2, 4, null, null, null, wceVar, 1769472, 0, 916);
            wceVar = wceVar;
            ofj ofjVar = ofj.p;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 16.0f, 16.0f, 16.0f, 1);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.k, "Upsell Toast Arrow", o7lVarJ0, m8g.Medium, m29Var, wceVar, 3120, 0);
            wceVar.w(true);
            f2 = 16.0f;
        } else {
            wceVar.w0();
            f2 = f;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4(eerVar, function0, f2, i);
        }
    }

    public static final void r(pgy pgyVar, Function0 function0, Function1 function1, Function0 function2, rk5 rk5Var, int i) {
        int i2;
        Function0 function3;
        Function0 function4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(250101585);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pgyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function3 = function0;
            i2 |= wceVar.j(function3) ? 32 : 16;
        } else {
            function3 = function0;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function4 = function2;
            i2 |= wceVar.j(function4) ? 2048 : 1024;
        } else {
            function4 = function2;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            rvp rvpVar = pgyVar.d;
            int i3 = i2 & 896;
            boolean z = i3 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new lp5(function1, (byte) 6);
                wceVar.R0(objO0);
            }
            Function1 function5 = (Function1) objO0;
            boolean z2 = i3 == 256;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new vlx(function1, (byte) 9);
                wceVar.R0(objO1);
            }
            Function0 function6 = (Function0) objO1;
            boolean z3 = i3 == 256;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new vlx(function1, (byte) 10);
                wceVar.R0(objO2);
            }
            rvp rvpVar2 = rvp.d;
            e(rvpVar, function3, function5, function6, (Function0) objO2, null, wceVar, i2 & SyslogConstants.LOG_ALERT);
            vlf.u.y(pgyVar.a, l7l.b, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            wceVar = wceVar;
            p(pgyVar.b, pgyVar.c, function4, null, wceVar, (i2 >> 3) & 896);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) pgyVar, function0, (b4e) function1, (Object) function2, i, (byte) 16);
        }
    }

    public static final void s(tfg tfgVar, Function1 function1, pjt pjtVar, boolean z, o7l o7lVar, boolean z2, ket ketVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        o7l o7lVar3;
        char c2;
        String string;
        function1.getClass();
        pjtVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1266938430);
        int i2 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        Function1 function2 = function1;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.f(pjtVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            i3 |= wceVar.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i3 |= (2097152 & i) == 0 ? wceVar.h(ketVar) : wceVar.j(ketVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                o7lVar3 = l7l.b;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar;
            }
            wceVar.x();
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            o7l o7lVarE = phw.e(o7lVar3, 1.0f);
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
            wceVar.F0(-268561104);
            wce wceVar2 = wceVar;
            int i4 = 0;
            for (Object obj : tfgVar.b) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                int i6 = i3 << 3;
                mri.m((ykt) obj, z, function2, pjtVar, i4, wceVar2, (i6 & 896) | ((i3 >> 6) & SyslogConstants.LOG_ALERT) | (i6 & 7168), 0);
                wce wceVar3 = wceVar2;
                jy9 jy9Var = jy9.t;
                jy9Var.D(null, null, 0.0f, wceVar3, 0, 7);
                if (z2 && i5 % 3 == 0) {
                    wceVar3.F0(656692045);
                    context.getClass();
                    int i7 = ((i5 / 4) - 1) % 3;
                    if (i7 != 0) {
                        c2 = 2;
                        if (i7 == 1) {
                            string = context.getString(R.string.ad_unit_android_reviews2);
                            string.getClass();
                        } else if (i7 != 2) {
                            string = context.getString(R.string.ad_unit_android_reviews1);
                            string.getClass();
                        } else {
                            string = context.getString(R.string.ad_unit_android_reviews3);
                            string.getClass();
                        }
                    } else {
                        c2 = 2;
                        string = context.getString(R.string.ad_unit_android_reviews1);
                        string.getClass();
                    }
                    z7j.l(string, null, ketVar, wceVar3, (i3 >> 12) & 896);
                    jy9Var.D(null, null, 0.0f, wceVar3, 0, 7);
                    wceVar3.w(false);
                } else {
                    wceVar3.F0(656965930);
                    wceVar3.w(false);
                }
                function2 = function1;
                wceVar2 = wceVar3;
                i4 = i5;
            }
            wceVar = wceVar2;
            wceVar.w(false);
            wceVar.w(true);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ag(tfgVar, function1, pjtVar, z, o7lVar2, z2, ketVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v5, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r14v5, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r14v6, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v0, types: [vlf] */
    /* JADX WARN: Type inference failed for: r4v20, types: [ofj] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [wu9] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Enum] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void t(v3v v3vVar, o7l o7lVar, rk5 rk5Var, int i) {
        ?? r14;
        String str;
        String str2;
        String str3;
        ?? r13;
        int i2;
        ?? r10;
        f600 f600Var;
        String str4;
        ?? r15;
        ?? r2;
        String strConcat;
        lb10 w3lVar;
        ?? r3 = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1500247457);
        int i3 = i | (wceVar.h(v3vVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            if (v3vVar != null) {
                boolean zF = Intrinsics.f(v3vVar.e, Boolean.TRUE);
                lb10 lb10Var = v3vVar.f;
                if (zF) {
                    if (lb10Var != null) {
                        w3lVar = new xih(lb10Var.e());
                    } else {
                        w3lVar = null;
                    }
                } else if (lb10Var != null) {
                    w3lVar = new w3l(lb10Var.b());
                } else {
                    w3lVar = null;
                }
                if (w3lVar != null) {
                    Serializable serializableH = chj.H(w3lVar, context, 1);
                    ect ectVar = gct.c;
                    if (serializableH instanceof fct) {
                        serializableH = null;
                    }
                    str = (String) serializableH;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            j42 j42Var = new j42(2.0f, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            o7l o7lVarX = phw.x(o7lVar, 1);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarX);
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
            Double d = v3vVar != null ? v3vVar.b : null;
            if (d == null || d.doubleValue() <= 0.0d) {
                str2 = str;
                str3 = null;
                r13 = 0;
                wce wceVar2 = wceVar;
                i2 = 1;
                wceVar2.F0(-1830358499);
                wceVar2.w(false);
                r10 = wceVar2;
            } else {
                wceVar.F0(-1830592983);
                double dDoubleValue = d.doubleValue();
                Integer num = v3vVar.d;
                str2 = str;
                r13 = 0;
                wce wceVar3 = wceVar;
                str3 = null;
                i2 = 1;
                wgj.q(dDoubleValue, null, null, num != null ? num.intValue() : 0, new eyr(null, null, 31), wceVar3, 24576, 6);
                wceVar3.w(false);
                r10 = wceVar3;
            }
            ?? r5 = v3vVar != null ? v3vVar.c : str3;
            if (r5 == 0) {
                r10.F0(-1830290238);
                r10.w(r13);
                r15 = r10;
                r2 = r13;
                str4 = str2;
            } else {
                r10.F0(-1830290237);
                int i4 = y5v.a[r5.ordinal()];
                if (i4 == i2) {
                    f600Var = b600.f;
                } else if (i4 == 2) {
                    f600Var = d600.f;
                } else if (i4 == 3) {
                    f600Var = c600.f;
                } else {
                    if (i4 != 4) {
                        k530.a();
                        return;
                    }
                    f600Var = e600.f;
                }
                f600 f600Var2 = f600Var;
                ofj.p.o(f600Var2.e, cy3.h(R.string.trail_difficulty_icon_content_description, r13, r10), null, m8g.ExtraSmall, f600Var2.d, r10, 3072, 4);
                bpy bpyVar = f600Var2.b;
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                o29 o29Var = o29.d;
                ?? r16 = r10;
                boolean z = r13 == true ? 1 : 0;
                str4 = str2;
                r3.I(bpyVar, null, null, o29Var, uiyVar, 0, 0, null, null, null, r16, 24576, 0, 998);
                r16.w(z);
                r2 = z;
                r15 = r16;
            }
            if (str4 != null) {
                bpy bpyVarH = yjx.h(-1829639361, R.string.list_item_separator_dot, r15);
                uiy uiyVar2 = uiy.Size100;
                mx8 mx8Var2 = zfx.a;
                o29 o29Var2 = o29.d;
                r3.I(bpyVarH, null, null, o29Var2, uiyVar2, 0, 0, null, null, null, r15, 24576, 0, 998);
                r3.I(new apy(str4), null, null, o29Var2, uiyVar2, 0, 0, null, null, null, r15, 24576, 0, 998);
                r15.w(r2);
            } else {
                r15.F0(-1829149251);
                r15.w(r2);
            }
            ?? r6 = v3vVar != null ? v3vVar.g : str3;
            if (r6 == 0) {
                r15.F0(-1829057306);
                r15.w(r2);
            } else {
                r15.F0(-474643845);
                long j = r6.b;
                Resources resources = (Resources) r15.n(AndroidCompositionLocals_androidKt.c);
                resources.getClass();
                cv9 cv9Var = cv9.MINUTES;
                if (wu9.p(j, cv9Var) == 0.0d) {
                    strConcat = "";
                } else {
                    double dP = wu9.p(j, cv9Var) / wu9.q(bb20.G0(1, cv9.HOURS), cv9Var);
                    if (dP < 1.0d) {
                        String string = resources.getString(R.string.time_hours_unit_only_ultra_short);
                        string.getClass();
                        strConcat = "<1 ".concat(string);
                    } else {
                        int i5 = (int) dP;
                        String string2 = resources.getString(R.string.time_hours_unit_only_ultra_short);
                        string2.getClass();
                        strConcat = i5 + "–" + (i5 + 1) + " " + string2;
                    }
                }
                String str5 = strConcat;
                r15.w(r2);
                str3 = str5;
            }
            if (mbj.h0(str3)) {
                bpy bpyVarH2 = yjx.h(-1828931352, R.string.list_item_separator_dot, r15);
                uiy uiyVar3 = uiy.Size100;
                mx8 mx8Var3 = zfx.a;
                o29 o29Var3 = o29.d;
                r3.I(bpyVarH2, null, null, o29Var3, uiyVar3, 0, 0, null, null, null, r15, 24576, 0, 998);
                r3.I(dpy.f(str3), null, null, o29Var3, uiyVar3, 0, 0, null, null, null, r15, 24576, 0, 998);
                r15.w(r2);
            } else {
                r15.F0(-1828449891);
                r15.w(r2);
            }
            r15.w(true);
            r14 = r15;
        } else {
            wceVar.w0();
            r14 = wceVar;
        }
        f6s f6sVarE = r14.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(v3vVar, o7lVar, i, (byte) 19);
        }
    }

    public static final void u(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(148933084);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            jy9.r.t(new bpy(R.string.share_memory_share_button_label), new bpy(R.string.share_memory_share_button_label), function0, phw.e(o7lVar, 1.0f), null, false, false, null, new w8g(R.drawable.ic_share), 0, 0, wceVar, (i2 << 6) & 896, 0, 3824);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function0, o7lVar, i, (byte) 2);
        }
    }

    public static final void v(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(624885478);
        if (wceVar.t0(i & 1, i != 0)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 4.0f, 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            if (0.4f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(0.4f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.4f, true);
            float f = y29.C;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            byte b2 = 25;
            jy9Var.F(phw.g(phw.r(l7lVar, 96.0f), 24.0f), 0.0f, false, wceVar, 6, 6);
            jy9Var.F(phw.g(phw.r(l7lVar, 48.0f), 16.0f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
            if (0.6f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar2 = new uvh(0.6f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.6f, true);
            x05 x05VarA2 = v05.a(new j42(f, true, new b31(b2)), ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            jy9Var.F(phw.g(phw.r(l7lVar, 96.0f), 24.0f), 0.0f, false, wceVar, 6, 6);
            jy9Var.F(phw.g(phw.r(l7lVar, 48.0f), 16.0f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 19);
        }
    }

    public static final void w(arx arxVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(278749112);
        int i2 = (i & 6) == 0 ? (wceVar.h(arxVar) ? 4 : 2) | i : i;
        if (!wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            wceVar.w0();
        } else if (arxVar.equals(yqx.a)) {
            wceVar.F0(1589927612);
            wceVar.w(false);
        } else if (arxVar.equals(zqx.a)) {
            x(6, wceVar, yjx.h(1589929143, R.string.activity_summary_streak_restart, wceVar), false);
            wceVar.w(false);
        } else {
            if (!(arxVar instanceof xqx)) {
                throw yjx.p(wceVar, 1589926821, false);
            }
            wceVar.F0(2043345676);
            int i3 = ((xqx) arxVar).a;
            String strV = uq50.V(R.plurals.activity_summary_streak_months, i3, new Object[]{Integer.valueOf(i3)}, wceVar);
            String strC0 = uq50.c0(R.string.activity_summary_streak_active, new Object[]{strV}, wceVar);
            int iR = StringsKt.R(strC0, strV, 0, false, 6);
            StringBuilder sb = new StringBuilder(16);
            new ArrayList();
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            sb.append(strC0);
            if (iR >= 0) {
                arrayList.add(new sf1(new nvw(0L, 0L, grd.k, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65531), iR, strV.length() + iR, 8));
            }
            String string = sb.toString();
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                arrayList2.add(((sf1) arrayList.get(i4)).a(sb.length()));
            }
            x(6, wceVar, new toy(new vf1(string, arrayList2)), true);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(arxVar, i, (byte) 28);
        }
    }

    public static final void x(int i, rk5 rk5Var, cpy cpyVar, boolean z) {
        l29 l29Var;
        l29 l29Var2 = l29.d;
        dx8 dx8Var = dx8.E;
        ofj ofjVar = ofj.p;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1733446278);
        int i2 = i | (wceVar.h(cpyVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.x, true, new b31((byte) 25)), ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            if (z) {
                wceVar.F0(1975322730);
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ofjVar.h(dx8Var, null, null, m8g.ExtraSmall, l29Var2, wceVar, 3120, 4);
                l29Var = l29Var2;
                wceVar.w(false);
            } else {
                l29Var = l29Var2;
                if (z) {
                    throw yjx.p(wceVar, 63718544, false);
                }
                wceVar.F0(1975589764);
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                ofjVar.i(null, m8g.ExtraSmall, l29Var, wceVar, 3120);
                wceVar.w(false);
            }
            vlf.u.I(cpyVar, null, null, l29Var, uiy.Size100, 0, 0, null, null, null, wceVar, ((i2 >> 3) & 14) | 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new urj(z, cpyVar, i, (byte) 2);
        }
    }

    public static final void y(pqx pqxVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-516383625);
        int i2 = i | (wceVar.h(pqxVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.A;
            byte b2 = 25;
            x05 x05VarA = v05.a(new j42(f, true, new b31(b2)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            idu iduVarA = hdu.a(new j42(f, true, new b31(b2)), jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            cpy cpyVar = pqxVar.a;
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            g0g g0gVar = dz.a;
            vlfVar.y(cpyVar, new i730(g0gVar), null, l29Var, riyVar, null, null, 0, 1, null, wceVar, 100687872, 0, 740);
            vlfVar.I(pqxVar.b, new i730(g0gVar), null, l29Var, uiy.Size150, 0, 1, null, null, null, wceVar, 1597440, 0, 932);
            wceVar.w(true);
            vlfVar.I(pqxVar.c, null, null, o29.d, uiy.Size50, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(pqxVar, i, (byte) 9);
        }
    }

    public static final void z(vqx vqxVar, arx arxVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVarN;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1448071362);
        int i2 = i | (wceVar.h(vqxVar) ? 4 : 2) | (wceVar.h(arxVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarI = hzg.i(phw.e(o7lVar, 1.0f), owtVarB);
            boolean z = arxVar instanceof xqx;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-27161413);
                int i3 = zd.b;
                long jD = ry8.d.d(wceVar);
                boolean zG = wceVar.g(jD);
                Object objO0 = wceVar.o0();
                if (zG || objO0 == qk5.a) {
                    objO0 = new ae(jD);
                    wceVar.R0(objO0);
                }
                o7lVarN = yg8.m(l7lVar, (ae) objO0, owtVarB, 0.0f, 4);
                wceVar.w(false);
            } else {
                wceVar.F0(-27159224);
                o7lVarN = yg8.n(l7lVar, ry8.d.d(wceVar), owtVarB);
                wceVar.w(false);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarI.d(o7lVarN), false, null, new put(0), function0, 11);
            float f = y29.E;
            o7l o7lVarF0 = ut3.F0(o7lVarC, f);
            byte b2 = 25;
            x05 x05VarA = v05.a(new j42(f, true, new b31(b2)), jy9.o, wceVar, 0);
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
            idu iduVarA = hdu.a(new j42(y29.x, true, new b31(b2)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            uoy uoyVar = vqxVar.a;
            riy riyVar = riy.Size100;
            l29 l29Var = l29.d;
            vlfVar.y(uoyVar, null, null, l29Var, riyVar, null, null, 0, 1, null, wceVar, 100687872, 0, 742);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            wceVar = wceVar;
            ofjVar.o(bx8.z, null, null, m8g.ExtraSmall, l29Var, wceVar, 3120, 4);
            wceVar.w(true);
            A(vqxVar.b, wceVar, 0);
            w(arxVar, wceVar, (i2 >> 3) & 14);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) vqxVar, (Object) arxVar, function0, o7lVar, i, (byte) 25);
        }
    }

    public abstract boolean[] K(String str);

    public int M() {
        return 10;
    }

    @Override // defpackage.gb30
    public cc3 k(String str, l13 l13Var, EnumMap enumMap) {
        if (str.isEmpty()) {
            k530.l("Found empty contents");
            return null;
        }
        int iM = M();
        naa naaVar = naa.MARGIN;
        if (enumMap.containsKey(naaVar)) {
            iM = Integer.parseInt(enumMap.get(naaVar).toString());
        }
        boolean[] zArrK = K(str);
        int length = zArrK.length;
        int i = iM + length;
        int iMax = Math.max(200, i);
        int iMax2 = Math.max(1, 200);
        int i2 = iMax / i;
        int i3 = (iMax - (length * i2)) / 2;
        cc3 cc3Var = new cc3(iMax, iMax2);
        int i4 = 0;
        while (i4 < length) {
            if (zArrK[i4]) {
                cc3Var.c(i3, 0, i2, iMax2);
            }
            i4++;
            i3 += i2;
        }
        return cc3Var;
    }
}
