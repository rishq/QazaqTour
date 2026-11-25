package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z7j {
    public static final int a = 9;
    public static final int b = 6;
    public static final int c = 10;
    public static final int d = 5;
    public static final int e = 15;

    public static final AnimatorSet A(ArrayList arrayList) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public static final d410 B(vmh vmhVar, sc20 sc20Var, t310 t310Var) {
        vmhVar.getClass();
        sc20Var.getClass();
        if ((t310Var != null ? t310Var.s() : null) == sc20Var) {
            sc20Var = sc20.INVARIANT;
        }
        return new d410(vmhVar, sc20Var);
    }

    public static boolean C(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final boolean D(int i, int i2) {
        return i == i2;
    }

    public static final void E(vmh vmhVar, vmh vmhVar2, LinkedHashSet linkedHashSet, Set set) {
        do4 do4VarC = vmhVar.c0().C();
        if (do4VarC instanceof t310) {
            if (!Intrinsics.f(vmhVar.c0(), vmhVar2.c0())) {
                linkedHashSet.add(do4VarC);
                return;
            }
            for (vmh vmhVar3 : ((t310) do4VarC).getUpperBounds()) {
                vmhVar3.getClass();
                E(vmhVar3, vmhVar2, linkedHashSet, set);
            }
            return;
        }
        do4 do4VarC2 = vmhVar.c0().C();
        eo4 eo4Var = do4VarC2 instanceof eo4 ? (eo4) do4VarC2 : null;
        List listK = eo4Var != null ? eo4Var.K() : null;
        int i = 0;
        for (c410 c410Var : vmhVar.R()) {
            int i2 = i + 1;
            t310 t310Var = listK != null ? (t310) CollectionsKt.W(i, listK) : null;
            if ((t310Var == null || set == null || !set.contains(t310Var)) && !c410Var.c() && !CollectionsKt.O(c410Var.b().c0().C(), linkedHashSet) && !Intrinsics.f(c410Var.b().c0(), vmhVar2.c0())) {
                vmh vmhVarB = c410Var.b();
                vmhVarB.getClass();
                E(vmhVarB, vmhVar2, linkedHashSet, set);
            }
            i = i2;
        }
    }

    public static Method F(Class cls, Class[] clsArr) throws NoSuchMethodException {
        try {
            Method declaredMethod = cls.getDeclaredMethod("openConnection", clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException e2) {
            Class superclass = cls.getSuperclass();
            if (superclass != null) {
                return F(superclass, clsArr);
            }
            throw e2;
        }
    }

    public static final ys0 G(gyv gyvVar) {
        switch (h3w.a[gyvVar.ordinal()]) {
            case 1:
                return ys0.ParkStamp;
            case 2:
                return ys0.Challenge;
            case 3:
                return ys0.Trail;
            case 4:
                return ys0.TrailCardOnGalleryGrid;
            case 5:
                return ys0.TrailCardTransparentAsset;
            case 6:
                return ys0.TrailCardAndPolylineAsset;
            case 7:
                return ys0.Recap;
            default:
                k530.a();
                return null;
        }
    }

    public static final String H(znk znkVar) {
        String string;
        Object objX = hzg.x(znkVar);
        if (objX == null) {
            znkVar.r();
            objX = null;
        }
        return (objX == null || (string = objX.toString()) == null) ? "null" : string;
    }

    public static final zkh I(vmh vmhVar) {
        vmhVar.getClass();
        zkh zkhVarD = vmhVar.c0().d();
        zkhVarD.getClass();
        return zkhVarD;
    }

    public static final et3 J(gyv gyvVar) {
        switch (h3w.a[gyvVar.ordinal()]) {
            case 1:
                return et3.StampShare;
            case 2:
                return et3.ChallengeShare;
            case 3:
            case 4:
            case 5:
            case 6:
                return et3.TrailShare;
            case 7:
                return et3.RecapShare;
            default:
                k530.a();
                return null;
        }
    }

    public static final Object K(she sheVar, uhe uheVar) {
        sheVar.getClass();
        uheVar.getClass();
        if (sheVar.l(uheVar)) {
            return sheVar.k(uheVar);
        }
        return null;
    }

    public static final Object L(she sheVar, uhe uheVar, int i) {
        sheVar.getClass();
        uheVar.getClass();
        sheVar.o(uheVar);
        ovc ovcVar = sheVar.b;
        the theVar = uheVar.d;
        ovcVar.getClass();
        lkw lkwVar = ovcVar.a;
        if (!theVar.d) {
            k530.l("getRepeatedField() can only be called on repeated fields.");
            return null;
        }
        Object obj = lkwVar.get(theVar);
        if (i < (obj == null ? 0 : ((List) obj).size())) {
            sheVar.o(uheVar);
            if (theVar.d) {
                Object obj2 = lkwVar.get(theVar);
                if (obj2 != null) {
                    return uheVar.a(((List) obj2).get(i));
                }
                throw new IndexOutOfBoundsException();
            }
            k530.l("getRepeatedField() can only be called on repeated fields.");
        }
        return null;
    }

    public static final vmh M(t310 t310Var) {
        Object obj;
        List upperBounds = t310Var.getUpperBounds();
        upperBounds.getClass();
        upperBounds.isEmpty();
        List upperBounds2 = t310Var.getUpperBounds();
        upperBounds2.getClass();
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            do4 do4VarC = ((vmh) next).c0().C();
            x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
            if (x9lVar != null && x9lVar.L() != ln4.INTERFACE && x9lVar.L() != ln4.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        vmh vmhVar = (vmh) obj;
        if (vmhVar != null) {
            return vmhVar;
        }
        List upperBounds3 = t310Var.getUpperBounds();
        upperBounds3.getClass();
        Object objU = CollectionsKt.U(upperBounds3);
        objU.getClass();
        return (vmh) objU;
    }

    public static final boolean N(t310 t310Var, y210 y210Var, Set set) {
        t310Var.getClass();
        List upperBounds = t310Var.getUpperBounds();
        upperBounds.getClass();
        List<vmh> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (vmh vmhVar : list) {
            vmhVar.getClass();
            if (z(vmhVar, t310Var.H().c0(), set) && (y210Var == null || Intrinsics.f(vmhVar.c0(), y210Var))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean O(vmh vmhVar, vmh vmhVar2) {
        vmhVar.getClass();
        vmhVar2.getClass();
        return xmh.a.b(vmhVar, vmhVar2);
    }

    public static final boolean P(vcw vcwVar) {
        return (vcwVar instanceof jua) && ((jua) vcwVar).e.isUnresolved();
    }

    public static final od10 Q(vmh vmhVar) {
        vmhVar.getClass();
        od10 od10VarG = t410.g(vmhVar);
        od10VarG.getClass();
        return od10VarG;
    }

    public static final double R(double d2, double d3) {
        double d4 = ((((d3 - d2) + 540.0d) % 360.0d) - 180.0d) + d2;
        double dPow = Math.pow(10.0d, 6.0d);
        return ((double) gmk.a(d4 * dPow)) / dPow;
    }

    public static final qbx S(rk5 rk5Var, int i) {
        boolean zF = ((wce) rk5Var).f(i);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zF || objO0 == pk5Var) {
            objO0 = new ieb(i);
            wceVar.R0(objO0);
        }
        yp8 yp8VarB = k0p.b(0, 0, 3, wceVar, (Function0) objO0);
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = isg.y(h.b, wceVar);
            wceVar.R0(objO1);
        }
        to6 to6Var = (to6) objO1;
        boolean zH = wceVar.h(yp8VarB) | wceVar.h(to6Var);
        Object objO2 = wceVar.o0();
        if (zH || objO2 == pk5Var) {
            objO2 = new qbx(yp8VarB, to6Var);
            wceVar.R0(objO2);
        }
        qbx qbxVar = (qbx) objO2;
        boolean zH2 = wceVar.h(qbxVar);
        Object objO3 = wceVar.o0();
        if (zH2 || objO3 == pk5Var) {
            objO3 = new egt(qbxVar, null, (byte) 22);
            wceVar.R0(objO3);
        }
        isg.k(wceVar, qbxVar, (Function2) objO3);
        return qbxVar;
    }

    public static final vmh T(vmh vmhVar, zg1 zg1Var) {
        return (vmhVar.getAnnotations().isEmpty() && zg1Var.isEmpty()) ? vmhVar : vmhVar.g0().j0(q2j.X(vmhVar.a0(), zg1Var));
    }

    public static final od10 U(vmh vmhVar) {
        od10 od10VarX;
        vmhVar.getClass();
        od10 od10VarG0 = vmhVar.g0();
        if (od10VarG0 instanceof zad) {
            zad zadVar = (zad) od10VarG0;
            vcw vcwVarX = zadVar.c;
            if (!vcwVarX.c0().getParameters().isEmpty() && vcwVarX.c0().C() != null) {
                List parameters = vcwVarX.c0().getParameters();
                parameters.getClass();
                List list = parameters;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new r2x((t310) it.next()));
                }
                vcwVarX = f6j.X(vcwVarX, arrayList, null, 2);
            }
            vcw vcwVarX2 = zadVar.d;
            if (!vcwVarX2.c0().getParameters().isEmpty() && vcwVarX2.c0().C() != null) {
                List parameters2 = vcwVarX2.c0().getParameters();
                parameters2.getClass();
                List list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new r2x((t310) it2.next()));
                }
                vcwVarX2 = f6j.X(vcwVarX2, arrayList2, null, 2);
            }
            od10VarX = isg.A(vcwVarX, vcwVarX2);
        } else {
            if (!(od10VarG0 instanceof vcw)) {
                k530.a();
                return null;
            }
            vcw vcwVar = (vcw) od10VarG0;
            boolean zIsEmpty = vcwVar.c0().getParameters().isEmpty();
            od10VarX = vcwVar;
            if (!zIsEmpty) {
                do4 do4VarC = vcwVar.c0().C();
                od10VarX = vcwVar;
                if (do4VarC != null) {
                    List parameters3 = vcwVar.c0().getParameters();
                    parameters3.getClass();
                    List list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new r2x((t310) it3.next()));
                    }
                    od10VarX = f6j.X(vcwVar, arrayList3, null, 2);
                }
            }
        }
        return c8j.T(od10VarX, od10VarG0);
    }

    public static final void V(View view, boolean z) {
        view.getClass();
        view.setVisibility(doy.c(z));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object W(e1i e1iVar, List list, pdo pdoVar, Function1 function1, yk6 yk6Var) {
        eeo eeoVar;
        Object next;
        t0i t0iVar;
        t0i t0iVar2;
        qdo qdoVar;
        if (yk6Var instanceof eeo) {
            eeoVar = (eeo) yk6Var;
            int i = eeoVar.m;
            if ((i & Level.ALL_INT) != 0) {
                eeoVar.m = i - Level.ALL_INT;
            } else {
                eeoVar = new eeo(yk6Var);
            }
        } else {
            eeoVar = new eeo(yk6Var);
        }
        Object obj = eeoVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = eeoVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            s0i s0iVarH = e1iVar.h();
            int iF = (((int) (s0iVarH.f() >> 32)) / 2) + s0iVarH.l;
            Iterator it = s0iVarH.k.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    t0i t0iVar3 = (t0i) next;
                    int iAbs = Math.abs(((t0iVar3.p / 2) + t0iVar3.o) - iF);
                    do {
                        Object next2 = it.next();
                        t0i t0iVar4 = (t0i) next2;
                        int iAbs2 = Math.abs(((t0iVar4.p / 2) + t0iVar4.o) - iF);
                        if (iAbs > iAbs2) {
                            next = next2;
                            iAbs = iAbs2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            t0iVar = (t0i) next;
            if (t0iVar != null) {
                int i3 = ((t0iVar.p / 2) + t0iVar.o) - iF;
                if (Math.abs(i3) > 4) {
                    eeoVar.h = list;
                    eeoVar.i = pdoVar;
                    eeoVar.j = function1;
                    eeoVar.k = t0iVar;
                    eeoVar.m = 1;
                    if (thj.A(e1iVar, i3, uq50.b0(0.0f, 7, null), eeoVar) == vo6Var) {
                        return vo6Var;
                    }
                    t0iVar2 = t0iVar;
                } else {
                    qdoVar = (qdo) CollectionsKt.W(t0iVar.a, list);
                    if (qdoVar != null && !Intrinsics.f(qdoVar.getDestination(), pdoVar)) {
                        function1.invoke(qdoVar.getDestination());
                    }
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        t0iVar2 = eeoVar.k;
        function1 = eeoVar.j;
        pdoVar = eeoVar.i;
        list = eeoVar.h;
        hzg.W(obj);
        t0iVar = t0iVar2;
        qdoVar = (qdo) CollectionsKt.W(t0iVar.a, list);
        if (qdoVar != null) {
            function1.invoke(qdoVar.getDestination());
        }
        return Unit.a;
    }

    public static final d2w X(vyv vyvVar) {
        if (Intrinsics.f(vyvVar, ryv.e)) {
            return d2w.INSTAGRAM;
        }
        if (Intrinsics.f(vyvVar, uyv.e)) {
            return d2w.TIKTOK;
        }
        if (Intrinsics.f(vyvVar, syv.e)) {
            return d2w.MESSAGES;
        }
        if (Intrinsics.f(vyvVar, pyv.e)) {
            return d2w.FACEBOOK;
        }
        if (Intrinsics.f(vyvVar, tyv.e) || Intrinsics.f(vyvVar, nyv.e) || Intrinsics.f(vyvVar, oyv.e) || Intrinsics.f(vyvVar, qyv.e)) {
            return null;
        }
        k530.a();
        return null;
    }

    public static final sdz Y(kci kciVar) {
        double distanceTotal = kciVar.getDistanceTotal();
        long timeTotal = kciVar.getTimeTotal();
        cv9 cv9Var = cv9.SECONDS;
        return new sdz(distanceTotal, kciVar.getSpeedAverage(), kciVar.getSpeedMax(), kciVar.getElevationGain(), kciVar.getElevationGain(), bb20.H0(timeTotal, cv9Var), bb20.H0(kciVar.getTimeMoving(), cv9Var));
    }

    public static String Z(int i) {
        if (i == 0) {
            return "inadequate";
        }
        if (i == 1) {
            return "adequate";
        }
        if (i != 2) {
            return i != 3 ? "" : "inadequate";
        }
        return "complete";
    }

    public static final void a(lko lkoVar, Function1 function1, Function1 function2, Function1 function3, rk5 rk5Var, int i) {
        lkoVar.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1086438103);
        int i2 = (wceVar.h(lkoVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (lkoVar instanceof kko) {
            wceVar.F0(-389953730);
            s2j.N(((kko) lkoVar).a, function1, null, wceVar, i2 & SyslogConstants.LOG_ALERT);
            wceVar.w(false);
        } else if (lkoVar instanceof jko) {
            wceVar.F0(-389947437);
            t2j.H(((jko) lkoVar).a, function2, null, function3, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 3072);
            wceVar.w(false);
        } else {
            if (!(lkoVar instanceof iko)) {
                throw yjx.p(wceVar, -389955705, false);
            }
            wceVar.F0(-389938227);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) lkoVar, function1, (b4e) function2, (Object) function3, i, (byte) 20);
        }
    }

    public static final void a0(String str, StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    public static final void b(lko lkoVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        lkoVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-187049846);
        int i2 = (wceVar.h(lkoVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (lkoVar instanceof kko) {
            wceVar.F0(633733021);
            s2j.O(((kko) lkoVar).a, function1, null, wceVar, i2 & SyslogConstants.LOG_ALERT);
            wceVar.w(false);
        } else if (lkoVar instanceof jko) {
            wceVar.F0(633739199);
            t2j.J(((jko) lkoVar).a, function2, null, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT);
            wceVar.w(false);
        } else {
            if (!(lkoVar instanceof iko)) {
                throw yjx.p(wceVar, 633730993, false);
            }
            wceVar.F0(633746766);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) lkoVar, (Object) function1, (Object) function2, i, (byte) 16);
        }
    }

    public static void b0(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                k530.j(rr4.q(new StringBuilder(String.valueOf(i2).length() + 9), "at index ", i2));
                return;
            }
        }
    }

    public static final void c(lko lkoVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, rk5 rk5Var, int i) {
        lkoVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(972775013);
        int i2 = i | (wceVar.h(lkoVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192);
        if (!wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.w0();
        } else if (lkoVar instanceof kko) {
            wceVar.F0(-1466072062);
            s2j.P(((kko) lkoVar).a, function1, function3, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | ((i2 >> 6) & 896));
            wceVar.w(false);
        } else if (lkoVar instanceof jko) {
            wceVar.F0(-1466064475);
            t2j.K(((jko) lkoVar).a, function0, function3, function2, null, wceVar, (i2 & 7168) | (i2 & SyslogConstants.LOG_ALERT) | ((i2 >> 6) & 896));
            wceVar = wceVar;
            wceVar.w(false);
        } else {
            if (!(lkoVar instanceof iko)) {
                throw yjx.p(wceVar, -1466073624, false);
            }
            wceVar.F0(-1466042103);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(lkoVar, function0, function1, function2, function3, i, (byte) 5);
        }
    }

    public static final void d(bs bsVar, lko lkoVar, boolean z, ks ksVar, ipo ipoVar, t6m t6mVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        wce wceVar;
        vlf vlfVar = vlf.t;
        lkoVar.getClass();
        ipoVar.getClass();
        t6mVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1325036779);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(bsVar) : wceVar2.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(lkoVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(ksVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? wceVar2.h(ipoVar) : wceVar2.j(ipoVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar2.h(t6mVar) : wceVar2.j(t6mVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            function1 = function0;
            i2 |= wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function1 = function0;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 599187) != 599186)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlfVar);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            Boolean bool = (Boolean) uhlVar2.getValue();
            bool.getClass();
            int i3 = i2 & 7168;
            boolean z2 = i3 == 2048;
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new ajm(uhlVar2, uhlVar, ksVar, (Continuation) null);
                wceVar2.R0(objO2);
            }
            isg.k(wceVar2, bool, (Function2) objO2);
            boolean z3 = ((458752 & i2) == 131072 || ((i2 & 262144) != 0 && wceVar2.j(t6mVar))) | ((57344 & i2) == 16384 || ((i2 & 32768) != 0 && wceVar2.j(ipoVar)));
            Object objO3 = wceVar2.o0();
            if (z3 || objO3 == pk5Var) {
                objO3 = new agm((Object) t6mVar, (Object) ipoVar, (byte) 2);
                wceVar2.R0(objO3);
            }
            Function1 function2 = (Function1) objO3;
            boolean z4 = ((lkoVar instanceof kko) && z) ? false : true;
            boolean z5 = i3 == 2048;
            boolean z6 = z4;
            Object objO4 = wceVar2.o0();
            if (z5 || objO4 == pk5Var) {
                objO4 = new gr(ksVar, (byte) 10);
                wceVar2.R0(objO4);
            }
            Function0 function3 = (Function0) objO4;
            boolean z7 = i3 == 2048;
            Object objO5 = wceVar2.o0();
            if (z7 || objO5 == pk5Var) {
                objO5 = new gr(ksVar, (byte) 11);
                wceVar2.R0(objO5);
            }
            wceVar = wceVar2;
            cpm.a(bsVar, z6, null, function3, (Function0) objO5, szr.K(634031563, wceVar2, new fm(lkoVar, ksVar, ipoVar, function2, function1, uhlVar2, (byte) 17)), szr.K(1180424204, wceVar2, new psi((Object) lkoVar, (Object) ipoVar, (Object) function2, (byte) 15)), szr.K(1726816845, wceVar2, new iqf((Object) lkoVar, (Object) ipoVar, (Object) function2, (Object) uhlVar, (byte) 21)), wceVar, (i2 & 14) | 14352384, 2);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sz5(bsVar, lkoVar, z, ksVar, ipoVar, t6mVar, function0, i);
        }
    }

    public static final void e(pdo pdoVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        Object unfVar;
        wra wraVar;
        int i2;
        float f;
        pdoVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(614217669);
        int i3 = i | (wceVar2.h(pdoVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128);
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            float f2 = ((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp / 2.0f;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new v0i(e1iVarA);
                wceVar2.R0(objO1);
            }
            hpw hpwVarE0 = x2j.e0((npw) objO1, wceVar2);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = qdo.getEntries();
                wceVar2.R0(objO2);
            }
            wra wraVar2 = (wra) objO2;
            Boolean boolValueOf = Boolean.valueOf(e1iVarA.j.b());
            int i4 = i3 & 14;
            boolean zH = wceVar2.h(e1iVarA) | wceVar2.j(wraVar2) | (i4 == 4);
            int i5 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = zH | (i5 == 32);
            Object objO3 = wceVar2.o0();
            if (z || objO3 == pk5Var) {
                wraVar = wraVar2;
                i2 = i5;
                f = f2;
                unfVar = new unf((Object) e1iVarA, (Object) wraVar, (Object) pdoVar, (Object) function1, (Continuation) null, (byte) 25);
                wceVar2.R0(unfVar);
            } else {
                i2 = i5;
                f = f2;
                wraVar = wraVar2;
                unfVar = objO3;
            }
            isg.m(boolValueOf, pdoVar, (Function2) unfVar, wceVar2);
            boolean zJ = wceVar2.j(wraVar) | (i4 == 4) | wceVar2.h(e1iVarA);
            Object objO4 = wceVar2.o0();
            if (zJ || objO4 == pk5Var) {
                wra wraVar3 = wraVar;
                qcm qcmVar = new qcm((Object) wraVar3, (Object) e1iVarA, (Object) pdoVar, (Continuation) null, (byte) 17);
                wraVar = wraVar3;
                e1iVarA = e1iVarA;
                wceVar2.R0(qcmVar);
                objO4 = qcmVar;
            }
            isg.m(pdoVar, wraVar, (Function2) objO4, wceVar2);
            cso csoVarM = ut3.M(2, f, 0.0f);
            j42 j42Var = new j42(24.0f, true, new b31((byte) 25));
            o7l o7lVarE = phw.e(phw.v(o7lVar, 3), 1.0f);
            boolean zJ2 = wceVar2.j(wraVar) | (i4 == 4) | wceVar2.j(to6Var) | wceVar2.h(e1iVarA) | (i2 == 32);
            Object objO5 = wceVar2.o0();
            if (zJ2 || objO5 == pk5Var) {
                e1i e1iVar = e1iVarA;
                gk gkVar = new gk(wraVar, pdoVar, to6Var, e1iVar, function1, (byte) 11);
                e1iVarA = e1iVar;
                wceVar2.R0(gkVar);
                objO5 = gkVar;
            }
            wceVar = wceVar2;
            p45.f(o7lVarE, e1iVarA, csoVarM, j42Var, null, hpwVarE0, false, null, (Function1) objO5, wceVar, 24576, 424);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) pdoVar, function1, o7lVar, i, (byte) 2);
        }
    }

    public static final void f(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1643949886);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            function1 = function0;
            ss4.i.k(new bpy(R.string.park_download_education_alert_insufficient_title), new tb60(new bpy(R.string.button_ok), function0), null, new bpy(R.string.park_download_education_alert_insufficient_description), null, function1, null, null, wceVar, (i2 << 15) & 458752, 212);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function1, i, (byte) 9);
        }
    }

    public static final void g(gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        bbt bbtVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1458455341);
        int i3 = i & 6;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 = (wceVar.h(l7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (szr.D(wceVar)) {
                mx8 mx8Var = zfx.a;
                bbtVar = ry8.d;
            } else {
                mx8 mx8Var2 = zfx.a;
                bbtVar = py8.d;
            }
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.p);
            o7lVarE.getClass();
            o7l o7lVarF0 = ut3.F0(yg8.n(isg.X(o7lVarE, 8.0f, owtVarB, false, 28), bbtVar.a(wceVar, 0).a, bb20.k), y29.E);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i((i2 >> 3) & 14, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new byp(gh5Var, i, b2);
        }
    }

    public static final void h(ueq ueqVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2074949922);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(ueqVar) : wceVar.j(ueqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (ueqVar instanceof seq) {
                wceVar.F0(-1162041470);
                wceVar.w(false);
            } else {
                if (!(ueqVar instanceof teq)) {
                    throw yjx.p(wceVar, -1162044491, false);
                }
                wceVar.F0(-1663466135);
                si3.q(((teq) ueqVar).a.a, cvt.d, szr.K(62017055, wceVar, new clo(function0, ueqVar)), wceVar, 432);
                wceVar.w(false);
            }
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) ueqVar, (Object) function0, (Object) o7lVar2, i, (byte) 14);
        }
    }

    public static final void i(String str, String str2, String str3, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(82531696);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(str3) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarI = hzg.i(jq6.n(1.5f, o7lVar, false), veq.a);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str;
            p45.c(pcgVar.a(), null, o7lVarD, null, ofj.g, wceVar, 1573296, 4024);
            b0f.e(phw.d(l7lVar, 1.0f), 0.0f, null, false, wceVar, 6, 14);
            wceVar = wceVar;
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.i);
            zfx.b.getClass();
            float f = y29.G;
            j((i2 >> 3) & 126, wceVar, ut3.J0(o7lVarA, f, 0.0f, f, f, 2), str2, str3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p(str, (Object) str2, (Object) str3, (Object) o7lVar, i, (byte) 21);
        }
    }

    public static final void j(int i, rk5 rk5Var, o7l o7lVar, String str, String str2) {
        int i2;
        String str3 = str2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(551275761);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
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
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            riy riyVar = riy.Size300;
            mx8 mx8Var = zfx.a;
            f29 f29Var = f29.d;
            vlfVar.y(apyVar, null, null, f29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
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
            str3 = str2;
            vlfVar.I(new apy(str3), null, null, f29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            ofj ofjVar = ofj.p;
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(l7lVar, y29.A, 0.0f, 0.0f, 0.0f, 14);
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.j, "See more", o7lVarJ0, m8g.Small, f29Var, wceVar, 3120, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) str, (Object) str3, (Object) o7lVar, i, (byte) 15);
        }
    }

    public static final void k(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1593226139);
        if (wceVar.t0(i & 1, i != 0)) {
            chg.v.s(hzg.i(jq6.n(1.5f, l7l.b, false), veq.a), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 11);
        }
    }

    public static final void l(String str, o7l o7lVar, ket ketVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        o7l o7lVar3;
        uhl uhlVar;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1296357181);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? wceVar.h(ketVar) : wceVar.j(ketVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.y0();
            int i4 = i & 1;
            l7l l7lVar = l7l.b;
            if (i4 == 0 || wceVar.R()) {
                o7lVar3 = l7lVar;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar;
            }
            wceVar.x();
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            o7l o7lVarE = phw.e(o7lVar3, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, 0.0f, y29.G, 1);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            o7l o7lVar4 = o7lVar3;
            vlf.u.I(dpy.f(uq50.d0(wceVar, R.string.reviews_ad_eyebrow)), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            int i5 = i3 & 14;
            int i6 = (i3 & 896) ^ 384;
            boolean z = ((i6 > 256 && wceVar.j(ketVar)) || (i3 & 384) == 256) | (i5 == 4);
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                uhlVar = uhlVar2;
                b2 = 1;
                objO1 = new qks(str, uhlVar, ketVar, b2);
                wceVar.R0(objO1);
            } else {
                uhlVar = uhlVar2;
                b2 = 1;
            }
            szr.b((Function1) objO1, ut3.H0(l7lVar, 0.0f, y29.E, b2), null, wceVar, 0, 4);
            jy9 jy9Var = jy9.r;
            apy apyVarF = dpy.f(uq50.d0(wceVar, R.string.remove_ads));
            boolean z2 = (i5 == 4) | ((i6 > 256 && wceVar.j(ketVar)) || (i3 & 384) == 256);
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new wrr(str, ketVar, uhlVar, (byte) 6);
                wceVar.R0(objO2);
            }
            jy9Var.y(apyVarF, null, (Function0) objO2, null, null, false, false, null, null, 0, 0, wceVar, 48, 4088);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) str, (Object) o7lVar2, (Object) ketVar, i, (byte) 0);
        }
    }

    public static final void m(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1453115817);
        if (wceVar.t0(i & 1, i != 0)) {
            zfx.b.getClass();
            o7l o7lVarM = yg8.m(hzg.i(l7l.b, pwt.b(y29.l)), new rci(iz4.j(new vz4(oy8.d.d(wceVar)), new vz4(ny8.d.d(wceVar))), null, 0L, 9187343241974906880L, 0), null, 0.0f, 6);
            float f = y29.C;
            float f2 = y29.A;
            o7l o7lVarG0 = ut3.G0(o7lVarM, f, f2);
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.ExtraSmall;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            gx8 gx8Var = gx8.H;
            String strD0 = uq50.d0(wceVar, R.string.accessibility_custom_routes_route_assistant_badge);
            c09 c09Var = c09.d;
            ofjVar.h(gx8Var, strD0, null, m8gVar, c09Var, wceVar, 3072, 4);
            vlf.u.I(new bpy(R.string.custom_routes_route_assistant_badge), null, null, c09Var, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lus(i, (byte) 7);
        }
    }

    public static final void n(o7l o7lVar, i42 i42Var, rk5 rk5Var, int i, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1514761830);
        int i4 = i | 6;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i | 54;
        } else {
            i3 = i4 | (wceVar.h(i42Var) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (i5 != 0) {
                i42Var = al6.h;
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(i42Var, jy9.m, wceVar, ((((i3 & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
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
            m(wceVar, 0);
            oz2 oz2Var = oz2.Beta;
            oz2Var.getClass();
            new owm((Object) oz2Var, (byte) 7).W(0, 1, wceVar, null);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4(o7lVar, i42Var, i, i2);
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
    public static final void o(tfg tfgVar, ymu ymuVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar;
        ja3 ja3Var = jy9.l;
        h42 h42Var = al6.b;
        ymuVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1191925654);
        int i2 = i | (wceVar2.h(tfgVar) ? 4 : 2) | (wceVar2.f(ymuVar.ordinal()) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            float f = y29.G;
            float f2 = y29.E;
            l7l l7lVar = l7l.b;
            o7l o7lVarI0 = ut3.I0(l7lVar, f, f2, f, f2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarI0);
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
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.C, 7);
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarJ0);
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
            wceVar = wceVar2;
            int i3 = i2;
            l7l l7lVar2 = l7lVar;
            vlf.u.y(new bpy(R.string.saved_parks_sort_sheet_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            wceVar.F0(-1824520624);
            for (xmu xmuVar : tfgVar.b) {
                idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                l7l l7lVar3 = l7lVar2;
                o7l o7lVarF3 = e78.F(wceVar, l7lVar3);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                fb20 fb20Var = fb20.n;
                boolean z = xmuVar.a == ymuVar;
                int i4 = i3;
                boolean zH = ((i4 & 896) == 256) | wceVar.h(xmuVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new ngr(function1, xmuVar, (byte) 20);
                    wceVar.R0(objO0);
                }
                wce wceVar3 = wceVar;
                fb20Var.p(z, (Function0) objO0, null, false, true, null, null, false, szr.K(630010966, wceVar, new sau(xmuVar, (byte) 6)), wceVar3, 100687872, 236);
                wceVar = wceVar3;
                wceVar.w(true);
                i3 = i4;
                l7lVar2 = l7lVar3;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) tfgVar, (Object) ymuVar, (Object) function1, i, (byte) 0);
        }
    }

    public static final void p(e1i e1iVar, tfg tfgVar, Function2 function2, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        e1i e1iVar2 = e1iVar;
        tfg tfgVar2 = tfgVar;
        evo evoVar = evo.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(935982945);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(e1iVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(tfgVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(evoVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            l8i l8iVar = (l8i) wceVar.n(s5j.a);
            uhl uhlVarN0 = al6.N0(evoVar, wceVar);
            uhl uhlVarN1 = al6.N0(function2, wceVar);
            uhl uhlVarN2 = al6.N0(function1, wceVar);
            boolean zJ = ((i2 & 14) == 4) | wceVar.j(l8iVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(uhlVarN1) | wceVar.h(uhlVarN0) | wceVar.h(uhlVarN2);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                fu fuVar = new fu((Object) l8iVar, (Object) e1iVar, (Object) tfgVar2, (Object) uhlVarN1, (Object) uhlVarN0, (Object) uhlVarN2, (Continuation) null, (byte) 15);
                l8iVar = l8iVar;
                e1iVar2 = e1iVar;
                tfgVar2 = tfgVar2;
                wceVar.R0(fuVar);
                objO0 = fuVar;
            }
            isg.l(l8iVar, e1iVar2, tfgVar2, (Function2) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s(e1iVar2, tfgVar2, function2, function1, i);
        }
    }

    public static final void q(tfg tfgVar, Function2 function2, Function1 function1, e1i e1iVar, aso asoVar, o7l o7lVar, l42 l42Var, Function2 function3, Function2 function4, rk5 rk5Var, int i) {
        int i2;
        Function2 function5;
        Function1 function6;
        evo evoVar = evo.b;
        tfgVar.getClass();
        function2.getClass();
        function1.getClass();
        e1iVar.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(607997201);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(evoVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function5 = function2;
            i2 |= wceVar.j(function5) ? 256 : 128;
        } else {
            function5 = function2;
        }
        if ((i & 3072) == 0) {
            function6 = function1;
            i2 |= wceVar.j(function6) ? 2048 : 1024;
        } else {
            function6 = function1;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(e1iVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(asoVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.h(l42Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= wceVar.j(function3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= wceVar.j(function4) ? 536870912 : 268435456;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 306783379) != 306783378)) {
            int i4 = i3 << 3;
            p(e1iVar, tfgVar, function5, function6, wceVar, (i4 & 57344) | ((i3 >> 12) & 14) | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896) | (i4 & 7168));
            boolean z = ((i3 & 234881024) == 67108864) | ((i3 & 14) == 4) | ((i3 & 1879048192) == 536870912);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new qks(function3, tfgVar, function4, (byte) 12);
                wceVar.R0(objO0);
            }
            Function1 function7 = (Function1) objO0;
            int i5 = i3 >> 9;
            p45.d(o7lVar, e1iVar, asoVar, l42Var, null, null, false, null, function7, wceVar, ((i3 >> 18) & 14) | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 896) | (i5 & 57344), 488);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pgr(tfgVar, function2, function1, e1iVar, asoVar, o7lVar, l42Var, function3, function4, i);
        }
    }

    public static final void r(ixx ixxVar, List list, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar;
        pk5 pk5Var;
        int i2;
        list.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1026563835);
        int i3 = i | (wceVar2.j(ixxVar) ? 4 : 2) | (wceVar2.h(list) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function2) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            uhl uhlVarD0 = ut3.d0(ixxVar.h, wceVar2, 0);
            uhl uhlVarD1 = ut3.d0(ixxVar.j, wceVar2, 0);
            int iIntValue = ((Number) ixxVar.f.getValue()).intValue();
            int iIntValue2 = ((Number) uhlVarD0.getValue()).intValue();
            int i4 = i3 & 14;
            boolean z = i4 == 4 || wceVar2.j(ixxVar);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                i2 = i4;
                mtw mtwVar = new mtw(2, ixxVar, ixx.class, "onReportButtonClick", "onReportButtonClick(Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 1);
                wceVar2.R0(mtwVar);
                objO0 = mtwVar;
            } else {
                i2 = i4;
                pk5Var = pk5Var2;
            }
            Function2 function3 = (Function2) ((dfh) objO0);
            boolean z2 = i2 == 4 || wceVar2.j(ixxVar);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new ylx(1, ixxVar, ixx.class, "onExploreTrailButtonClick", "onExploreTrailButtonClick(Ljava/lang/String;)V", 0, (byte) 3);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            s(list, iIntValue, iIntValue2, function1, function3, (Function1) ((dfh) objO1), function2, wceVar, ((i3 >> 3) & 14) | ((i3 << 3) & 7168) | ((i3 << 9) & 3670016));
            if (((Boolean) uhlVarD1.getValue()).booleanValue()) {
                wceVar.F0(-2098158299);
                iyi.g(wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-2098125625);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) ixxVar, (Object) list, (Object) function1, (Object) function2, i, (byte) 26);
        }
    }

    public static final void s(final List list, final int i, final int i2, final Function1 function1, final Function2 function2, final Function1 function3, final Function1 function4, rk5 rk5Var, final int i3) {
        int i4;
        Function2 function5;
        wce wceVar;
        yp8 yp8Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1223803539);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? wceVar2.h(list) : wceVar2.j(list) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar2.f(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar2.f(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            function5 = function2;
            i4 |= wceVar2.j(function5) ? 16384 : 8192;
        } else {
            function5 = function2;
        }
        if ((196608 & i3) == 0) {
            i4 |= wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i3) == 0) {
            i4 |= wceVar2.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i4 & 1, (599187 & i4) != 599186)) {
            int size = list.size() - 1;
            if (size < 0) {
                size = 0;
            }
            int iD = ixr.d(i, 0, size);
            boolean z = (i4 & 14) == 4 || ((i4 & 8) != 0 && wceVar2.j(list));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new xp8(list, (byte) 3);
                wceVar2.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(iD, 0, 2, wceVar2, (Function0) objO0);
            boolean zH = ((i4 & 7168) == 2048) | wceVar2.h(yp8VarB) | ((i4 & 896) == 256);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                yp8Var = yp8VarB;
                x72 x72Var = new x72((Object) yp8Var, i2, (Object) function1, (Continuation) null, (byte) 10);
                wceVar2.R0(x72Var);
                objO1 = x72Var;
            } else {
                yp8Var = yp8VarB;
            }
            isg.k(wceVar2, yp8Var, (Function2) objO1);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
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
            yp8 yp8Var2 = yp8Var;
            ln1.c(yp8Var2, phw.d(l7lVar, 1.0f), null, null, 0, 0.0f, null, null, false, null, null, null, null, szr.K(-1266292492, wceVar2, new fv1((Object) list, (Object) function5, function3, (b4e) function4, (byte) 16)), wceVar2, 48, 24576, 16380);
            ofj.v.k(yp8Var2, o41.O(fk3.a.a(l7lVar, jy9.j)), list.size(), null, gzo.a, 0.0f, 0.0f, wceVar2, 24576, SyslogConstants.LOG_AUDIT);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: gxx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    z7j.s(list, i, i2, function1, function2, function3, function4, (rk5) obj, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0112  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void t(d020 d020Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        Function0 function6;
        Function0 function7;
        o7l o7lVar2;
        int i4;
        boolean z;
        wce wceVar;
        f6s f6sVarE;
        o7l o7lVar3;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1959040395);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar2.h(d020Var) : wceVar2.j(d020Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            function6 = function0;
            i3 |= wceVar2.j(function6) ? 32 : 16;
        } else {
            function6 = function0;
        }
        if ((i & 384) == 0) {
            function7 = function1;
            i3 |= wceVar2.j(function7) ? 256 : 128;
        } else {
            function7 = function1;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar2.j(function3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar2.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i3 |= wceVar2.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i5 = i2 & 128;
        if (i5 == 0) {
            if ((12582912 & i) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar2.h(o7lVar2) ? 8388608 : 4194304;
            }
            i4 = i3;
            if ((4793491 & i4) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                bx9 bx9Var = biw.a;
                vlf vlfVar = vlf.c;
                yf yfVar = new yf(o7lVar3, (Object) d020Var, (Object) function6, (Object) function7, (b4e) function2, (b4e) function3, (b4e) function4, (byte) 25);
                o7lVar2 = o7lVar3;
                wceVar = wceVar2;
                vlfVar.s(false, szr.K(93558624, wceVar2, yfVar), wceVar, 48, 1);
                fz10.b(d020Var, function5, wceVar, (i4 & 14) | 8 | ((i4 >> 15) & SyslogConstants.LOG_ALERT));
            } else {
                wceVar = wceVar2;
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new q94(d020Var, function0, function1, function2, function3, function4, function5, o7lVar2, i, i2);
            }
        }
        i3 |= 12582912;
        o7lVar2 = o7lVar;
        i4 = i3;
        if ((4793491 & i4) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            if (i5 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            bx9 bx9Var2 = biw.a;
            vlf vlfVar2 = vlf.c;
            yf yfVar2 = new yf(o7lVar3, (Object) d020Var, (Object) function6, (Object) function7, (b4e) function2, (b4e) function3, (b4e) function4, (byte) 25);
            o7lVar2 = o7lVar3;
            wceVar = wceVar2;
            vlfVar2.s(false, szr.K(93558624, wceVar2, yfVar2), wceVar, 48, 1);
            fz10.b(d020Var, function5, wceVar, (i4 & 14) | 8 | ((i4 >> 15) & SyslogConstants.LOG_ALERT));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q94(d020Var, function0, function1, function2, function3, function4, function5, o7lVar2, i, i2);
        }
    }

    public static final Object u(e1i e1iVar, int i, lwx lwxVar) {
        Object next;
        Iterator it = e1iVar.h().k.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((t0i) next).a != i);
        t0i t0iVar = (t0i) next;
        if (t0iVar != null) {
            Object objF = e1iVar.f(i, t0iVar.p / 2, lwxVar);
            return objF == vo6.COROUTINE_SUSPENDED ? objF : Unit.a;
        }
        Object objF2 = e1iVar.f(i, 0, lwxVar);
        return objF2 == vo6.COROUTINE_SUSPENDED ? objF2 : Unit.a;
    }

    public static final String v(ouq ouqVar, Resources resources, int i) {
        ouqVar.getClass();
        resources.getClass();
        ThreadLocal threadLocal = gbt.a;
        return String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(resources.getColor(i, null) & 16777215)}, 1));
    }

    public static x7j w(x7j x7jVar, x7j x7jVar2) {
        if (x7jVar != null) {
            y7j y7jVar = x7jVar.a;
            if (!y7jVar.a.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (int i = 0; i < x7jVar2.a.a.size() + y7jVar.a.size(); i++) {
                    Locale locale = i < y7jVar.a.size() ? y7jVar.a.get(i) : x7jVar2.a.a.get(i - y7jVar.a.size());
                    if (locale != null) {
                        linkedHashSet.add(locale);
                    }
                }
                return new x7j(new y7j(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
            }
        }
        return x7j.b;
    }

    public static int x(long j, long j2) {
        if (j > 0 && j2 > 0) {
            long jX = va20.X(j, 8000000L, j2, RoundingMode.HALF_UP);
            if (jX > 0 && jX <= 2147483647L) {
                return (int) jX;
            }
        }
        return -2147483647;
    }

    public static final void y(AnimatorSet animatorSet) {
        Object obj;
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        childAnimations.getClass();
        Iterator<T> it = childAnimations.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Animator animator = (Animator) next;
                long duration = animator.getDuration() + animator.getStartDelay();
                do {
                    Object next2 = it.next();
                    Animator animator2 = (Animator) next2;
                    long duration2 = animator2.getDuration() + animator2.getStartDelay();
                    if (duration < duration2) {
                        next = next2;
                        duration = duration2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Animator animator3 = (Animator) obj;
        if (animator3 != null) {
            long duration3 = animator3.getDuration() + animator3.getStartDelay();
            if (duration3 > 3500) {
                double d2 = 3500.0d / duration3;
                ArrayList<Animator> childAnimations2 = animatorSet.getChildAnimations();
                childAnimations2.getClass();
                for (Animator animator4 : childAnimations2) {
                    animator4.setStartDelay((long) (animator4.getStartDelay() * d2));
                    animator4.setDuration((long) (animator4.getDuration() * d2));
                }
            }
        }
    }

    public static final boolean z(vmh vmhVar, y210 y210Var, Set set) {
        boolean z;
        if (Intrinsics.f(vmhVar.c0(), y210Var)) {
            return true;
        }
        do4 do4VarC = vmhVar.c0().C();
        eo4 eo4Var = do4VarC instanceof eo4 ? (eo4) do4VarC : null;
        List listK = eo4Var != null ? eo4Var.K() : null;
        Iterable iterableT0 = CollectionsKt.T0(vmhVar.R());
        if (!(iterableT0 instanceof Collection) || !((Collection) iterableT0).isEmpty()) {
            Iterator it = iterableT0.iterator();
            do {
                s3 s3Var = (s3) it;
                if (((Iterator) s3Var.d).hasNext()) {
                    IndexedValue indexedValue = (IndexedValue) s3Var.next();
                    int i = indexedValue.a;
                    c410 c410Var = (c410) indexedValue.b;
                    t310 t310Var = listK != null ? (t310) CollectionsKt.W(i, listK) : null;
                    if ((t310Var == null || set == null || !set.contains(t310Var)) && !c410Var.c()) {
                        vmh vmhVarB = c410Var.b();
                        vmhVarB.getClass();
                        z = z(vmhVarB, y210Var, set);
                    } else {
                        z = false;
                    }
                }
            } while (!z);
            return true;
        }
        return false;
    }
}
