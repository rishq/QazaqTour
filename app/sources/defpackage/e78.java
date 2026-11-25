package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Trace;
import android.util.Log;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.net.SyslogConstants;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.google.android.gms.common.api.Status;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class e78 {
    public static final o72 a = new o72();
    public static final m39 b = new m39(1.0f, 1.0f);
    public static final q4h c = new q4h();

    public static final boolean A(ioy ioyVar) {
        kfq kfqVar;
        xfq xfqVar = ioyVar.c;
        f9a f9aVar = (xfqVar == null || (kfqVar = xfqVar.a) == null) ? null : new f9a(kfqVar.b);
        boolean z = false;
        if (f9aVar != null && f9aVar.a == 1) {
            z = true;
        }
        return !z;
    }

    public static final String B() {
        y8c y8cVar = y8c.a;
        return String.format("m.%s", Arrays.copyOf(new Object[]{y8c.p}, 1));
    }

    public static b5c C(String str) {
        b5c[] b5cVarArr = {new b5c(str)};
        y4c y4cVar = new y4c("has");
        y4cVar.a(b5cVarArr[0]);
        return y4cVar.c();
    }

    public static String D(n5g n5gVar) {
        n5gVar.getClass();
        cs3 cs3Var = cs3.e;
        return hct.s(n5gVar.i).c("MD5").e();
    }

    public static final o7l E(rk5 rk5Var, o7l o7lVar) {
        if (o7lVar.b(qa0.G)) {
            return o7lVar;
        }
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1219399079);
        o7l o7lVar2 = (o7l) o7lVar.a(l7l.b, new a2(wceVar, (byte) 4));
        wceVar.D();
        return o7lVar2;
    }

    public static final o7l F(rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(439770924);
        o7l o7lVarE = E(wceVar, o7lVar);
        wceVar.C();
        return o7lVarE;
    }

    public static final o7l G(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new nhh(function1, null));
    }

    public static final o7l H(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new nhh(null, function1));
    }

    public static final s47 I(int i, gnd gndVar) {
        int i2 = jnd.a[gndVar.h1().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return s47.Cancelled;
            }
            if (i2 == 3) {
                gnd gndVarD = yg8.D(gndVar);
                if (gndVarD == null) {
                    k530.l("ActiveParent with no focused child");
                    return null;
                }
                s47 s47VarI = I(i, gndVarD);
                s47 s47Var = s47.None;
                s47 s47Var2 = s47VarI != s47Var ? s47VarI : null;
                if (s47Var2 != null) {
                    return s47Var2;
                }
                if (gndVar.r) {
                    return s47Var;
                }
                gndVar.r = true;
                try {
                    rmd rmdVarE1 = gndVar.e1();
                    o64 o64Var = new o64(i);
                    omd omdVar = (omd) ((a41) ln1.z0(gndVar)).getFocusOwner();
                    gnd gndVarG = omdVar.g();
                    rmdVarE1.k.invoke(o64Var);
                    gnd gndVarG2 = omdVar.g();
                    if (o64Var.a()) {
                        vmd vmdVar = vmd.b;
                        return s47.Cancelled;
                    }
                    if (gndVarG == gndVarG2 || gndVarG2 == null) {
                        return s47Var;
                    }
                    return vmd.d == vmd.c ? s47.Cancelled : s47.Redirected;
                } finally {
                    gndVar.r = false;
                }
            }
            if (i2 != 4) {
                k530.a();
                return null;
            }
        }
        return s47.None;
    }

    public static final s47 J(int i, gnd gndVar) {
        if (!gndVar.s) {
            gndVar.s = true;
            try {
                rmd rmdVarE1 = gndVar.e1();
                o64 o64Var = new o64(i);
                omd omdVar = (omd) ((a41) ln1.z0(gndVar)).getFocusOwner();
                gnd gndVarG = omdVar.g();
                rmdVarE1.j.invoke(o64Var);
                gnd gndVarG2 = omdVar.g();
                if (o64Var.a()) {
                    vmd vmdVar = vmd.b;
                    return s47.Cancelled;
                }
                if (gndVarG != gndVarG2 && gndVarG2 != null) {
                    return vmd.d == vmd.c ? s47.Cancelled : s47.Redirected;
                }
            } finally {
                gndVar.s = false;
            }
        }
        return s47.None;
    }

    public static final s47 K(int i, gnd gndVar) {
        n7l n7lVarT0;
        xs2 xs2Var;
        int i2 = jnd.a[gndVar.h1().ordinal()];
        if (i2 == 1 || i2 == 2) {
            return s47.None;
        }
        if (i2 == 3) {
            gnd gndVarD = yg8.D(gndVar);
            if (gndVarD != null) {
                return I(i, gndVarD);
            }
            k530.l("ActiveParent with no focused child");
            return null;
        }
        if (i2 != 4) {
            k530.a();
            return null;
        }
        if (!gndVar.b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar = gndVar.b.f;
        bvh bvhVarY0 = ln1.y0(gndVar);
        loop0: while (true) {
            if (bvhVarY0 == null) {
                n7lVarT0 = null;
                break;
            }
            if ((((n7l) bvhVarY0.G.g).e & 1024) != 0) {
                while (n7lVar != null) {
                    if ((n7lVar.d & 1024) != 0) {
                        n7lVarT0 = n7lVar;
                        cil cilVar = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof gnd) {
                                break loop0;
                            }
                            if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                int i3 = 0;
                                for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                    if ((n7lVar2.d & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            n7lVarT0 = n7lVar2;
                                        } else {
                                            if (cilVar == null) {
                                                cilVar = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar.c(n7lVar2);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar);
                        }
                    }
                    n7lVar = n7lVar.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
        gnd gndVar2 = (gnd) n7lVarT0;
        if (gndVar2 == null) {
            return s47.None;
        }
        int i4 = jnd.a[gndVar2.h1().ordinal()];
        if (i4 == 1) {
            return J(i, gndVar2);
        }
        if (i4 == 2) {
            return s47.Cancelled;
        }
        if (i4 == 3) {
            return K(i, gndVar2);
        }
        if (i4 != 4) {
            k530.a();
            return null;
        }
        s47 s47VarK = K(i, gndVar2);
        s47 s47Var = s47VarK != s47.None ? s47VarK : null;
        return s47Var == null ? J(i, gndVar2) : s47Var;
    }

    public static final boolean L(gnd gndVar) {
        cil cilVar;
        xs2 xs2Var;
        boolean z;
        xs2 xs2Var2;
        omd omdVar = (omd) ((a41) ln1.z0(gndVar)).getFocusOwner();
        gnd gndVarG = omdVar.g();
        and andVarH1 = gndVar.h1();
        if (gndVarG == gndVar) {
            gndVar.d1(andVarH1, andVarH1);
            return true;
        }
        if ((gndVarG == null || gndVarG.p) && !gndVar.p && !((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).a.D()) {
            return false;
        }
        if (gndVarG != null) {
            cilVar = new cil(new gnd[16]);
            if (!gndVarG.b.o) {
                gmg.b("visitAncestors called on an unattached node");
            }
            n7l n7lVar = gndVarG.b.f;
            bvh bvhVarY0 = ln1.y0(gndVarG);
            while (bvhVarY0 != null) {
                if ((((n7l) bvhVarY0.G.g).e & 1024) != 0) {
                    while (n7lVar != null) {
                        if ((n7lVar.d & 1024) != 0) {
                            n7l n7lVarT0 = n7lVar;
                            cil cilVar2 = null;
                            while (n7lVarT0 != null) {
                                if (n7lVarT0 instanceof gnd) {
                                    cilVar.c((gnd) n7lVarT0);
                                } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                    int i = 0;
                                    for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                        if ((n7lVar2.d & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                Unit unit = Unit.a;
                                                n7lVarT0 = n7lVar2;
                                            } else {
                                                if (cilVar2 == null) {
                                                    cilVar2 = new cil(new n7l[16]);
                                                }
                                                if (n7lVarT0 != null) {
                                                    cilVar2.c(n7lVarT0);
                                                    n7lVarT0 = null;
                                                }
                                                cilVar2.c(n7lVar2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                n7lVarT0 = ln1.t0(cilVar2);
                            }
                        }
                        n7lVar = n7lVar.f;
                    }
                }
                bvhVarY0 = bvhVarY0.w();
                n7lVar = (bvhVarY0 == null || (xs2Var2 = bvhVarY0.G) == null) ? null : (h9y) xs2Var2.f;
            }
        } else {
            cilVar = null;
        }
        Object[] objArr = new gnd[16];
        Object[] objArr2 = new gnd[16];
        if (!gndVar.b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar3 = gndVar.b.f;
        bvh bvhVarY1 = ln1.y0(gndVar);
        boolean z2 = true;
        int i2 = 0;
        int i3 = 0;
        while (bvhVarY1 != null) {
            if ((((n7l) bvhVarY1.G.g).e & 1024) != 0) {
                while (n7lVar3 != null) {
                    if ((n7lVar3.d & 1024) != 0) {
                        n7l n7lVarT1 = n7lVar3;
                        cil cilVar3 = null;
                        while (n7lVarT1 != null) {
                            if (n7lVarT1 instanceof gnd) {
                                gnd gndVar2 = (gnd) n7lVarT1;
                                if (Intrinsics.f(cilVar != null ? Boolean.valueOf(cilVar.l(gndVar2)) : null, Boolean.TRUE)) {
                                    int i4 = i2 + 1;
                                    if (objArr.length < i4) {
                                        int length = objArr.length;
                                        Object[] objArr3 = new Object[Math.max(i4, length * 2)];
                                        System.arraycopy(objArr, 0, objArr3, 0, length);
                                        objArr = objArr3;
                                    }
                                    objArr[i2] = gndVar2;
                                    i2 = i4;
                                } else {
                                    omdVar = omdVar;
                                    int i5 = i3 + 1;
                                    if (objArr2.length < i5) {
                                        int length2 = objArr2.length;
                                        Object[] objArr4 = new Object[Math.max(i5, length2 * 2)];
                                        System.arraycopy(objArr2, 0, objArr4, 0, length2);
                                        objArr2 = objArr4;
                                    }
                                    objArr2[i3] = gndVar2;
                                    i3 = i5;
                                }
                                if (gndVar2 == gndVarG) {
                                    z2 = false;
                                }
                                z = false;
                            } else {
                                omdVar = omdVar;
                                z = true;
                            }
                            if (z && (n7lVarT1.d & 1024) != 0 && (n7lVarT1 instanceof du8)) {
                                int i6 = 0;
                                for (n7l n7lVar4 = ((du8) n7lVarT1).q; n7lVar4 != null; n7lVar4 = n7lVar4.g) {
                                    if ((n7lVar4.d & 1024) != 0) {
                                        int i7 = i6 + 1;
                                        if (i7 == 1) {
                                            Unit unit2 = Unit.a;
                                            n7lVarT1 = n7lVar4;
                                            i7 = i7;
                                        } else {
                                            cil cilVar4 = cilVar3 == null ? new cil(new n7l[16]) : cilVar3;
                                            if (n7lVarT1 != null) {
                                                cilVar4.c(n7lVarT1);
                                                n7lVarT1 = null;
                                            }
                                            cilVar4.c(n7lVar4);
                                            cilVar3 = cilVar4;
                                        }
                                        i6 = i7;
                                    }
                                }
                                if (i6 != 1) {
                                    n7lVarT1 = ln1.t0(cilVar3);
                                }
                            } else {
                                n7lVarT1 = ln1.t0(cilVar3);
                            }
                        }
                    }
                    n7lVar3 = n7lVar3.f;
                    omdVar = omdVar;
                }
            }
            omd omdVar2 = omdVar;
            bvhVarY1 = bvhVarY1.w();
            n7lVar3 = (bvhVarY1 == null || (xs2Var = bvhVarY1.G) == null) ? null : (h9y) xs2Var.f;
            omdVar = omdVar2;
        }
        omd omdVar3 = omdVar;
        if (z2 && gndVarG != null && !n(gndVarG, false)) {
            return false;
        }
        isg.N(gndVar, new v91(gndVar, (byte) 7));
        int i8 = jnd.a[gndVar.h1().ordinal()];
        if (i8 != 1 && i8 != 2) {
            if (i8 != 3 && i8 != 4) {
                k530.a();
                return false;
            }
            ((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).j(gndVar);
        }
        if (z2 && gndVarG != null) {
            gndVarG.d1(and.Active, and.Inactive);
            Unit unit3 = Unit.a;
        }
        if (cilVar != null) {
            int i9 = cilVar.d - 1;
            Object[] objArr5 = cilVar.b;
            if (i9 < objArr5.length) {
                while (i9 >= 0) {
                    gnd gndVar3 = (gnd) objArr5[i9];
                    if (omdVar3.g() != gndVar) {
                        return false;
                    }
                    gndVar3.d1(and.ActiveParent, and.Inactive);
                    i9--;
                }
            }
            Unit unit4 = Unit.a;
        }
        int i10 = i3 - 1;
        if (i10 < objArr2.length) {
            while (i10 >= 0) {
                gnd gndVar4 = (gnd) objArr2[i10];
                if (omdVar3.g() != gndVar) {
                    return false;
                }
                gndVar4.d1(gndVar4 == gndVarG ? and.Active : and.Inactive, and.ActiveParent);
                i10--;
            }
        }
        if (omdVar3.g() != gndVar) {
            return false;
        }
        gndVar.d1(andVarH1, and.Active);
        return omdVar3.g() == gndVar;
    }

    public static int M(j1s j1sVar) throws IOException {
        try {
            fm3 fm3Var = j1sVar.c;
            j1sVar.n(1L);
            long j = 0;
            while (true) {
                long j2 = j + 1;
                if (!j1sVar.request(j2)) {
                    break;
                }
                byte bF = fm3Var.f(j);
                if ((bF >= 48 && bF <= 57) || (j == 0 && bF == 45)) {
                    j = j2;
                }
                if (j != 0) {
                    break;
                }
                String string = Integer.toString(bF, CharsKt.checkRadix(16));
                string.getClass();
                throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
            }
            long jO = fm3Var.o();
            String strJ = j1sVar.J(Long.MAX_VALUE);
            if (jO >= 0 && jO <= 2147483647L && strJ.length() <= 0) {
                return (int) jO;
            }
            throw new IOException("expected an int but was \"" + jO + strJ + '\"');
        } catch (NumberFormatException e) {
            k530.n(e.getMessage());
            return 0;
        }
    }

    public static final n72 N(Object obj, u1s u1sVar, Function1 function1, Function1 function2, zh6 zh6Var, int i, mr5 mr5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1645646697);
        if ((i2 & 4) != 0) {
            function1 = n72.u;
        }
        if ((i2 & 8) != 0) {
            function2 = null;
        }
        if ((i2 & 16) != 0) {
            zh6Var = ofj.h;
        }
        if ((i2 & 32) != 0) {
            i = 1;
        }
        if ((i2 & 64) != 0) {
            mr5Var = doj.h;
        }
        p72 p72Var = new p72(obj, mr5Var, u1sVar);
        wceVar.G0(952940650);
        Trace.beginSection("rememberAsyncImagePainter");
        try {
            rcg rcgVarA = kb20.a(p72Var.b(), wceVar);
            Y(rcgVarA);
            wceVar.G0(1094691773);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new n72(rcgVarA, p72Var.a());
                wceVar.R0(objO0);
            }
            n72 n72Var = (n72) objO0;
            wceVar.D();
            n72Var.m = function1;
            n72Var.n = function2;
            n72Var.o = zh6Var;
            n72Var.p = i;
            n72Var.q = ((Boolean) wceVar.n(jog.a)).booleanValue();
            ((nqw) n72Var.t).setValue(p72Var.a());
            ((nqw) n72Var.s).setValue(rcgVarA);
            n72Var.d();
            wceVar.D();
            Trace.endSection();
            wceVar.D();
            return n72Var;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static final fju O(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(1967007413);
        Object[] objArr = new Object[0];
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = new a8j((byte) 9);
            wceVar.R0(objO0);
        }
        fju fjuVar = (fju) al6.L0(objArr, fju.f, (Function0) objO0, wceVar, 384);
        fjuVar.d = (iju) wceVar.n(kju.a);
        wceVar.C();
        return fjuVar;
    }

    public static final Object P(m7i m7iVar, k7i k7iVar, Function2 function2, Continuation continuation) {
        if (k7iVar == k7i.INITIALIZED) {
            k530.l("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
            return null;
        }
        if (m7iVar.b() == k7i.DESTROYED) {
            return Unit.a;
        }
        Object objA0 = al6.a0(new esp(m7iVar, k7iVar, function2, null, (byte) 1), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }

    public static final Object Q(l8i l8iVar, k7i k7iVar, Function2 function2, Continuation continuation) {
        Object objP = P(l8iVar.getLifecycle(), k7iVar, function2, continuation);
        return objP == vo6.COROUTINE_SUSPENDED ? objP : Unit.a;
    }

    public static void R(Status status, Object obj, hey heyVar) {
        if (status.isSuccess()) {
            heyVar.b(obj);
        } else {
            heyVar.a(p510.Q(status));
        }
    }

    public static b5c S(Pair[] pairArr, b5c b5cVar) {
        y4c y4cVar = new y4c("case");
        for (Pair pair : pairArr) {
            y4cVar.a((b5c) pair.b);
            y4cVar.a((b5c) pair.c);
        }
        y4cVar.b.add(b5cVar);
        return y4cVar.c();
    }

    public static final o7l T(o7l o7lVar, String str) {
        return o7lVar.d(new qhy(str));
    }

    public static final void U(List list, v71 v71Var) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        List list2 = list;
        v71 v71Var2 = v71Var;
        Path path = v71Var2.a;
        int i = path.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        path.rewind();
        v71Var2.k(i);
        rrp rrpVar = list2.isEmpty() ? zqp.c : (rrp) list2.get(0);
        int size = list2.size();
        float f11 = 0.0f;
        int i2 = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        while (i2 < size) {
            rrp rrpVar2 = (rrp) list2.get(i2);
            if (rrpVar2 instanceof zqp) {
                v71Var2.d();
                path = path;
                size = size;
                f11 = f11;
                i2 = i2;
                rrpVar2 = rrpVar2;
                f12 = f16;
                f14 = f12;
                f13 = f17;
                f15 = f13;
            } else {
                if (rrpVar2 instanceof lrp) {
                    lrp lrpVar = (lrp) rrpVar2;
                    float f18 = lrpVar.c;
                    f14 += f18;
                    float f19 = lrpVar.d;
                    f15 += f19;
                    path.rMoveTo(f18, f19);
                    path = path;
                    f16 = f14;
                    f17 = f15;
                } else if (rrpVar2 instanceof drp) {
                    drp drpVar = (drp) rrpVar2;
                    float f20 = drpVar.c;
                    float f21 = drpVar.d;
                    v71Var2.g(f20, f21);
                    f15 = f21;
                    f17 = f15;
                    f14 = f20;
                    f16 = f14;
                } else if (rrpVar2 instanceof krp) {
                    krp krpVar = (krp) rrpVar2;
                    float f22 = krpVar.d;
                    float f23 = krpVar.c;
                    v71Var2.i(f23, f22);
                    f14 += f23;
                    f15 += f22;
                } else if (rrpVar2 instanceof crp) {
                    crp crpVar = (crp) rrpVar2;
                    float f24 = crpVar.d;
                    float f25 = crpVar.c;
                    v71Var2.f(f25, f24);
                    f14 = f25;
                    f15 = f24;
                } else if (rrpVar2 instanceof jrp) {
                    float f26 = ((jrp) rrpVar2).c;
                    v71Var2.i(f26, f11);
                    f14 += f26;
                } else if (rrpVar2 instanceof brp) {
                    float f27 = ((brp) rrpVar2).c;
                    v71Var2.f(f27, f15);
                    f14 = f27;
                } else if (rrpVar2 instanceof prp) {
                    float f28 = ((prp) rrpVar2).c;
                    v71Var2.i(f11, f28);
                    f15 += f28;
                } else if (rrpVar2 instanceof qrp) {
                    float f29 = ((qrp) rrpVar2).c;
                    v71Var2.f(f14, f29);
                    f15 = f29;
                } else {
                    if (rrpVar2 instanceof irp) {
                        irp irpVar = (irp) rrpVar2;
                        path.rCubicTo(irpVar.c, irpVar.d, irpVar.e, irpVar.f, irpVar.g, irpVar.h);
                        f3 = irpVar.e + f14;
                        f4 = irpVar.f + f15;
                        f14 += irpVar.g;
                        f10 = irpVar.h;
                    } else {
                        if (rrpVar2 instanceof arp) {
                            arp arpVar = (arp) rrpVar2;
                            path.cubicTo(arpVar.c, arpVar.d, arpVar.e, arpVar.f, arpVar.g, arpVar.h);
                            f3 = arpVar.e;
                            f5 = arpVar.f;
                            f6 = arpVar.g;
                            f7 = arpVar.h;
                        } else if (rrpVar2 instanceof nrp) {
                            if (rrpVar.a) {
                                f8 = f14 - f12;
                                f9 = f15 - f13;
                            } else {
                                f8 = f11;
                                f9 = f8;
                            }
                            nrp nrpVar = (nrp) rrpVar2;
                            path.rCubicTo(f8, f9, nrpVar.c, nrpVar.d, nrpVar.e, nrpVar.f);
                            f3 = nrpVar.c + f14;
                            f4 = nrpVar.d + f15;
                            f14 += nrpVar.e;
                            f10 = nrpVar.f;
                        } else if (rrpVar2 instanceof frp) {
                            if (rrpVar.a) {
                                f14 = (f14 * 2.0f) - f12;
                                f15 = (2.0f * f15) - f13;
                            }
                            frp frpVar = (frp) rrpVar2;
                            path.cubicTo(f14, f15, frpVar.c, frpVar.d, frpVar.e, frpVar.f);
                            f3 = frpVar.c;
                            f5 = frpVar.d;
                            f6 = frpVar.e;
                            f7 = frpVar.f;
                        } else if (rrpVar2 instanceof mrp) {
                            mrp mrpVar = (mrp) rrpVar2;
                            float f30 = mrpVar.f;
                            float f31 = mrpVar.e;
                            float f32 = mrpVar.d;
                            float f33 = mrpVar.c;
                            path.rQuadTo(f33, f32, f31, f30);
                            float f34 = f33 + f14;
                            float f35 = f32 + f15;
                            f14 += f31;
                            f15 += f30;
                            f12 = f34;
                            f13 = f35;
                        } else if (rrpVar2 instanceof erp) {
                            erp erpVar = (erp) rrpVar2;
                            float f36 = erpVar.f;
                            float f37 = erpVar.e;
                            float f38 = erpVar.d;
                            f3 = erpVar.c;
                            path.quadTo(f3, f38, f37, f36);
                            f15 = f36;
                            f14 = f37;
                            f13 = f38;
                            f12 = f3;
                        } else if (rrpVar2 instanceof orp) {
                            if (rrpVar.b) {
                                f = f14 - f12;
                                f2 = f15 - f13;
                            } else {
                                f = f11;
                                f2 = f;
                            }
                            orp orpVar = (orp) rrpVar2;
                            float f39 = orpVar.d;
                            float f40 = orpVar.c;
                            path.rQuadTo(f, f2, f40, f39);
                            f3 = f + f14;
                            f4 = f2 + f15;
                            f14 += f40;
                            f15 += f39;
                            f13 = f4;
                            f12 = f3;
                        } else if (rrpVar2 instanceof grp) {
                            if (rrpVar.b) {
                                f14 = (f14 * 2.0f) - f12;
                                f15 = (2.0f * f15) - f13;
                            }
                            grp grpVar = (grp) rrpVar2;
                            float f41 = grpVar.d;
                            float f42 = grpVar.c;
                            path.quadTo(f14, f15, f42, f41);
                            path = path;
                            size = size;
                            f11 = f11;
                            i2 = i2;
                            f13 = f15;
                            rrpVar2 = rrpVar2;
                            f15 = f41;
                            f12 = f14;
                            f14 = f42;
                        } else if (rrpVar2 instanceof hrp) {
                            hrp hrpVar = (hrp) rrpVar2;
                            float f43 = hrpVar.h + f14;
                            float f44 = hrpVar.i + f15;
                            size = size;
                            f11 = 0.0f;
                            path = path;
                            i2 = i2;
                            x(v71Var, f14, f15, f43, f44, hrpVar.c, hrpVar.d, hrpVar.e, hrpVar.f, hrpVar.g);
                            f12 = f43;
                            f14 = f12;
                            f13 = f44;
                            f15 = f13;
                            rrpVar2 = rrpVar2;
                        } else {
                            path = path;
                            size = size;
                            f11 = f11;
                            i2 = i2;
                            if (!(rrpVar2 instanceof yqp)) {
                                k530.a();
                                return;
                            }
                            yqp yqpVar = (yqp) rrpVar2;
                            float f45 = yqpVar.i;
                            float f46 = yqpVar.h;
                            rrpVar2 = rrpVar2;
                            x(v71Var, f14, f15, f46, f45, yqpVar.c, yqpVar.d, yqpVar.e, yqpVar.f, yqpVar.g);
                            f13 = f45;
                            f15 = f13;
                            f12 = f46;
                            f14 = f12;
                        }
                        path = path;
                        f14 = f6;
                        f15 = f7;
                        f13 = f5;
                        f12 = f3;
                    }
                    f15 += f10;
                    f13 = f4;
                    f12 = f3;
                }
                rrpVar2 = rrpVar2;
            }
            i2++;
            list2 = list;
            v71Var2 = v71Var;
            size = size;
            path = path;
            rrpVar = rrpVar2;
            f11 = f11;
        }
    }

    public static final String V(byte b2) {
        if (b2 == 1) {
            return "quotation mark '\"'";
        }
        if (b2 == 2) {
            return "string escape sequence '\\'";
        }
        if (b2 == 4) {
            return "comma ','";
        }
        if (b2 == 5) {
            return "colon ':'";
        }
        if (b2 == 6) {
            return "start of the object '{'";
        }
        if (b2 == 7) {
            return "end of the object '}'";
        }
        if (b2 == 8) {
            return "start of the array '['";
        }
        if (b2 == 9) {
            return "end of the array ']'";
        }
        if (b2 == 10) {
            return "end of the input";
        }
        return b2 == 127 ? "invalid token" : "valid token";
    }

    public static boolean W(njn njnVar, mzn mznVar, x3e x3eVar) {
        if (!(njnVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) njnVar).call();
            if (objCall == null) {
                v9a.complete(mznVar);
                return true;
            }
            try {
                Object objApply = x3eVar.apply(objCall);
                cn1.d0(objApply, "The mapper returned a null ObservableSource");
                njn njnVar2 = (njn) objApply;
                if (!(njnVar2 instanceof Callable)) {
                    njnVar2.b(mznVar);
                    return true;
                }
                try {
                    Object objCall2 = ((Callable) njnVar2).call();
                    if (objCall2 == null) {
                        v9a.complete(mznVar);
                        return true;
                    }
                    hjn hjnVar = new hjn(objCall2, mznVar);
                    mznVar.c(hjnVar);
                    hjnVar.run();
                    return true;
                } catch (Throwable th) {
                    hvo.K(th);
                    v9a.error(th, mznVar);
                    return true;
                }
            } catch (Throwable th2) {
                hvo.K(th2);
                v9a.error(th2, mznVar);
                return true;
            }
        } catch (Throwable th3) {
            hvo.K(th3);
            v9a.error(th3, mznVar);
            return true;
        }
    }

    public static void X(String str) {
        throw new IllegalArgumentException(u.j("Unsupported type: ", str, ". ", d6e.B("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }

    public static final void Y(rcg rcgVar) {
        Object obj = rcgVar.b;
        if (obj instanceof pcg) {
            k530.l("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
            return;
        }
        if (obj instanceof l61) {
            X("ImageBitmap");
            throw null;
        }
        if (obj instanceof reg) {
            X("ImageVector");
            throw null;
        }
        if (obj instanceof b2p) {
            X("Painter");
            throw null;
        }
        if (rcgVar.c == null) {
            return;
        }
        k530.l("request.target must be null.");
    }

    public static Set Z(vkf vkfVar) {
        int size = vkfVar.size();
        TreeSet treeSet = null;
        for (int i = 0; i < size; i++) {
            if ("Vary".equalsIgnoreCase(vkfVar.k(i))) {
                String strP = vkfVar.p(i);
                if (treeSet == null) {
                    adx.a.getClass();
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    comparator.getClass();
                    treeSet = new TreeSet(comparator);
                }
                Iterator it = StringsKt.b0(strP, new char[]{','}).iterator();
                while (it.hasNext()) {
                    treeSet.add(StringsKt.r0((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? jaa.b : treeSet;
    }

    public static final void a(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-709502251);
        byte b2 = 2;
        byte b3 = 1;
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            bx9 bx9Var = kju.a;
            iju ijuVar = (iju) wceVar.n(bx9Var);
            fju fjuVarO = O(wceVar);
            Object[] objArr = {ijuVar};
            fzq fzqVar = new fzq(new hpg((byte) 10), new nwh(ijuVar, fjuVarO, b3), (byte) 19);
            boolean zJ = wceVar.j(ijuVar) | wceVar.j(fjuVarO);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new sb1(ijuVar, fjuVarO, (byte) 8);
                wceVar.R0(objO0);
            }
            q1i q1iVar = (q1i) al6.L0(objArr, fzqVar, (Function0) objO0, wceVar, 0);
            isg.b(bx9Var.a(q1iVar), szr.K(-412824043, wceVar, new jd9(gh5Var, q1iVar, b2)), wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1i(gh5Var, i);
        }
    }

    public static final Object a0(Function1 function1, yk6 yk6Var) {
        if (yk6Var.getContext().get(hct.i) == null) {
            return isg.F(yk6Var.getContext()).j(function1, yk6Var);
        }
        rbc.f();
        return null;
    }

    public static final void b(elj eljVar, o7l o7lVar, boolean z, int i, zh6 zh6Var, rk5 rk5Var, int i2, int i3, int i4) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1331239405);
        boolean z2 = (i4 & 4) != 0 ? true : z;
        int i5 = (i4 & 64) != 0 ? 1 : i;
        s1t s1tVar = s1t.AUTOMATIC;
        ka3 ka3Var = jy9.g;
        zh6 zh6Var2 = (i4 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? ofj.h : zh6Var;
        h82 h82Var = h82.AUTOMATIC;
        boolean z3 = z2;
        int i6 = i5;
        rkj rkjVarM = a930.m(eljVar, z3, null, i6, wceVar, 896);
        wceVar.G0(185157769);
        boolean zH = wceVar.h(rkjVarM);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new dni(rkjVarM, (byte) 7);
            wceVar.R0(objO0);
        }
        wceVar.D();
        c(eljVar, (Function0) objO0, o7lVar, false, false, true, false, s1tVar, false, null, ka3Var, zh6Var2, true, false, null, h82Var, false, wceVar, ((i2 << 3) & 896) | 1073741832, 32768 | ((i3 >> 15) & SyslogConstants.LOG_ALERT), 0);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ukj(eljVar, o7lVar, z3, i6, s1tVar, zh6Var2, h82Var, i2, i3, i4);
        }
    }

    public static final void c(elj eljVar, Function0 function0, o7l o7lVar, boolean z, boolean z2, boolean z3, boolean z4, s1t s1tVar, boolean z5, zlj zljVar, zy zyVar, zh6 zh6Var, boolean z6, boolean z7, Map map, h82 h82Var, boolean z8, rk5 rk5Var, int i, int i2, int i3) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(382909894);
        o7l o7lVar2 = (i3 & 4) != 0 ? l7l.b : o7lVar;
        boolean z9 = (i3 & 8) != 0 ? false : z;
        boolean z10 = (i3 & 16) != 0 ? false : z2;
        boolean z11 = (i3 & 32) != 0 ? true : z3;
        boolean z12 = (i3 & 64) != 0 ? false : z4;
        s1t s1tVar2 = (i3 & 128) != 0 ? s1t.AUTOMATIC : s1tVar;
        boolean z13 = (i3 & 256) != 0 ? false : z5;
        zlj zljVar2 = (i3 & 512) != 0 ? null : zljVar;
        zy zyVar2 = (i3 & 1024) != 0 ? jy9.g : zyVar;
        zh6 zh6Var2 = (i3 & 2048) != 0 ? ofj.h : zh6Var;
        boolean z14 = (i3 & 4096) != 0 ? true : z6;
        boolean z15 = (i3 & 8192) != 0 ? false : z7;
        Map map2 = (i3 & 16384) != 0 ? null : map;
        h82 h82Var2 = (32768 & i3) != 0 ? h82.AUTOMATIC : h82Var;
        boolean z16 = (i3 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? false : z8;
        wceVar.G0(185152185);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = new ylj();
            wceVar.R0(objO0);
        }
        ylj yljVar = (ylj) objO0;
        wceVar.D();
        wceVar.G0(185152232);
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = new Matrix();
            wceVar.R0(objO1);
        }
        Matrix matrix = (Matrix) objO1;
        wceVar.D();
        wceVar.G0(185152312);
        boolean zH = wceVar.h(eljVar);
        Object objO2 = wceVar.o0();
        if (zH || objO2 == pk5Var) {
            objO2 = b.d(null, vlf.t);
            wceVar.R0(objO2);
        }
        uhl uhlVar = (uhl) objO2;
        wceVar.D();
        wceVar.G0(185152364);
        if (eljVar == null || eljVar.b() == 0.0f) {
            boolean z17 = z13;
            h82 h82Var3 = h82Var2;
            boolean z18 = z12;
            s1t s1tVar3 = s1tVar2;
            zy zyVar3 = zyVar2;
            zh6 zh6Var3 = zh6Var2;
            boolean z19 = z10;
            boolean z20 = z14;
            boolean z21 = z15;
            boolean z22 = z16;
            zlj zljVar3 = zljVar2;
            rj3.a(o7lVar2, wceVar, (i >> 6) & 14);
            wceVar.D();
            f6s f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new skj(eljVar, function0, o7lVar2, z9, z19, z11, z18, s1tVar3, z17, zljVar3, zyVar3, zh6Var3, z20, z21, map2, h82Var3, z22, i, i2, i3, (byte) 0);
                return;
            }
            return;
        }
        wceVar.D();
        zy zyVar4 = zyVar2;
        zlj zljVar4 = zljVar2;
        Rect rect = eljVar.k;
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        o7l o7lVarB = iyi.B(rect.width(), rect.height(), o7lVar2);
        o7l o7lVar3 = o7lVar2;
        zh6 zh6Var4 = zh6Var2;
        Map map3 = map2;
        boolean z23 = z9;
        boolean z24 = z11;
        boolean z25 = z12;
        s1t s1tVar4 = s1tVar2;
        h82 h82Var4 = h82Var2;
        boolean z26 = z16;
        tkj tkjVar = new tkj(rect, zh6Var4, zyVar4, matrix, yljVar, z25, z26, s1tVar4, h82Var4, eljVar, map3, zljVar4, z23, z10, z24, z13, z14, z15, context, function0, uhlVar);
        boolean z27 = z13;
        boolean z28 = z10;
        boolean z29 = z14;
        boolean z30 = z15;
        o41.a(0, wceVar, o7lVarB, tkjVar);
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new skj(eljVar, function0, o7lVar3, z23, z28, z24, z25, s1tVar4, z27, zljVar4, zyVar4, zh6Var4, z29, z30, map3, h82Var4, z26, i, i2, i3, (byte) 1);
        }
    }

    public static final void d(rk5 rk5Var, o7l o7lVar) {
        qj3 qj3Var = qj3.h;
        wce wceVar = (wce) rk5Var;
        int iHashCode = Long.hashCode(wceVar.N());
        o7l o7lVarF = F(rk5Var, o7lVar);
        q2q q2qVarP = wceVar.P();
        jk5.j0.getClass();
        vuh vuhVar = ik5.b;
        wceVar.J0();
        if (wceVar.U()) {
            wceVar.o(vuhVar);
        } else {
            wceVar.U0();
        }
        h7z.f(wceVar, qj3Var, ik5.g);
        h7z.f(wceVar, q2qVarP, ik5.f);
        h7z.e(wceVar, ik5.k);
        h7z.f(wceVar, o7lVarF, ik5.d);
        h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
        wceVar.z();
    }

    public static final void e(cj9 cj9Var, al5 al5Var) {
        al5Var.getClass();
        al5Var.a(cj9Var);
    }

    public static b5c g(b5c... b5cVarArr) {
        y4c y4cVar = new y4c("all");
        for (b5c b5cVar : b5cVarArr) {
            y4cVar.a(b5cVar);
        }
        return y4cVar.c();
    }

    public static zn2 h(Fragment fragment) {
        ij ijVar = new ij((byte) 4);
        fragment.getClass();
        return new zn2(fragment, ijVar);
    }

    public static vn2 i(Fragment fragment) {
        return new vn2(new ij((byte) 5));
    }

    public static final byte k(char c2) {
        if (c2 < '~') {
            return gi4.b[c2];
        }
        return (byte) 0;
    }

    public static final void l(int i, int i2) {
        if (i == i2) {
            return;
        }
        k530.l(fbu.e(i, i2, "Class declares ", " type parameters, but ", " were provided."));
    }

    public static final void m(long j, lbo lboVar) {
        if (lboVar == lbo.Vertical) {
            if (b96.g(j) != Integer.MAX_VALUE) {
                return;
            }
            jmg.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (b96.h(j) != Integer.MAX_VALUE) {
                return;
            }
            jmg.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static final boolean n(gnd gndVar, boolean z) {
        int i = jnd.a[gndVar.h1().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return z;
            }
            if (i == 3) {
                gnd gndVarD = yg8.D(gndVar);
                if (!(gndVarD != null ? n(gndVarD, z) : true)) {
                    return false;
                }
                gndVar.d1(and.ActiveParent, and.Inactive);
                return true;
            }
            if (i != 4) {
                k530.a();
                return false;
            }
        }
        return true;
    }

    public static final uhl o(lgl lglVar, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = b.d(Boolean.FALSE, vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = new amd(lglVar, uhlVar, null, (byte) 2);
            wceVar.R0(objO1);
        }
        isg.k(wceVar, lglVar, (Function2) objO1);
        return uhlVar;
    }

    public static final o7l p(o7l o7lVar, y3e y3eVar) {
        return o7lVar.d(new ok5(y3eVar));
    }

    public static ArrayList q(List list, HttpURLConnection httpURLConnection, FacebookException facebookException) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new h4f((e4f) it.next(), httpURLConnection, new FacebookRequestError(facebookException)));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00eb A[Catch: JSONException -> 0x0120, TryCatch #0 {JSONException -> 0x0120, blocks: (B:5:0x001b, B:7:0x0021, B:9:0x002b, B:11:0x002f, B:14:0x003c, B:49:0x00eb, B:35:0x007e, B:32:0x0075, B:29:0x006b, B:26:0x0063, B:23:0x005c, B:20:0x0052, B:17:0x0048, B:38:0x0092, B:41:0x009f, B:43:0x00a8, B:47:0x00c0, B:55:0x00fe, B:57:0x0106, B:58:0x010c), top: B:98:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106 A[Catch: JSONException -> 0x0120, TryCatch #0 {JSONException -> 0x0120, blocks: (B:5:0x001b, B:7:0x0021, B:9:0x002b, B:11:0x002f, B:14:0x003c, B:49:0x00eb, B:35:0x007e, B:32:0x0075, B:29:0x006b, B:26:0x0063, B:23:0x005c, B:20:0x0052, B:17:0x0048, B:38:0x0092, B:41:0x009f, B:43:0x00a8, B:47:0x00c0, B:55:0x00fe, B:57:0x0106, B:58:0x010c), top: B:98:0x001b }] */
    public static h4f r(e4f e4fVar, HttpURLConnection httpURLConnection, Object obj, Object obj2) throws JSONException {
        FacebookRequestError facebookRequestError;
        AccessToken accessToken;
        AccessToken accessToken2;
        int i;
        String str;
        String str2;
        boolean z;
        boolean z2;
        String str3;
        String str4;
        int i2;
        Object obj3 = obj;
        jy9 jy9Var = g7.g;
        if (obj3 instanceof JSONObject) {
            pk5 pk5Var = FacebookRequestError.k;
            JSONObject jSONObject = (JSONObject) obj3;
            try {
                if (jSONObject.has("code")) {
                    int i3 = jSONObject.getInt("code");
                    Object objU = bb20.U(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                    if (objU != null && (objU instanceof JSONObject)) {
                        boolean zOptBoolean = false;
                        int iOptInt = -1;
                        if (((JSONObject) objU).has("error")) {
                            JSONObject jSONObject2 = (JSONObject) bb20.U((JSONObject) objU, "error", null);
                            String strOptString = jSONObject2 == null ? null : jSONObject2.optString(LinkHeader.Parameters.Type, null);
                            String strOptString2 = jSONObject2 == null ? null : jSONObject2.optString(ContentType.Message.TYPE, null);
                            int iOptInt2 = jSONObject2 == null ? -1 : jSONObject2.optInt("code", -1);
                            if (jSONObject2 != null) {
                                iOptInt = jSONObject2.optInt("error_subcode", -1);
                            }
                            String strOptString3 = jSONObject2 == null ? null : jSONObject2.optString("error_user_msg", null);
                            String strOptString4 = jSONObject2 == null ? null : jSONObject2.optString("error_user_title", null);
                            if (jSONObject2 != null) {
                                zOptBoolean = jSONObject2.optBoolean("is_transient", false);
                            }
                            str2 = strOptString;
                            str = strOptString2;
                            str4 = strOptString3;
                            str3 = strOptString4;
                            z = zOptBoolean;
                            z2 = true;
                            i = iOptInt2;
                        } else {
                            if (((JSONObject) objU).has("error_code") || ((JSONObject) objU).has("error_msg") || ((JSONObject) objU).has("error_reason")) {
                                String strOptString5 = ((JSONObject) objU).optString("error_reason", null);
                                String strOptString6 = ((JSONObject) objU).optString("error_msg", null);
                                int iOptInt3 = ((JSONObject) objU).optInt("error_code", -1);
                                iOptInt = ((JSONObject) objU).optInt("error_subcode", -1);
                                i = iOptInt3;
                                str = strOptString6;
                                str2 = strOptString5;
                                z = false;
                                z2 = true;
                                str3 = null;
                                str4 = null;
                            } else {
                                i = -1;
                                z2 = false;
                                z = false;
                                str2 = null;
                                str = null;
                                str3 = null;
                                str4 = null;
                                i2 = -1;
                            }
                            if (z2) {
                                facebookRequestError = new FacebookRequestError(i3, i, i2, str2, str, str3, str4, obj2, null, z);
                            } else {
                                if (i3 <= 299) {
                                }
                                if (jSONObject.has("body")) {
                                }
                                facebookRequestError = new FacebookRequestError(i3, -1, -1, null, null, null, null, obj2, null, false);
                            }
                        }
                        i2 = iOptInt;
                        if (z2) {
                            facebookRequestError = new FacebookRequestError(i3, i, i2, str2, str, str3, str4, obj2, null, z);
                        } else {
                            if (i3 <= 299) {
                            }
                            if (jSONObject.has("body")) {
                            }
                            facebookRequestError = new FacebookRequestError(i3, -1, -1, null, null, null, null, obj2, null, false);
                        }
                    } else if (i3 <= 299 || 200 > i3) {
                        if (jSONObject.has("body")) {
                        }
                        facebookRequestError = new FacebookRequestError(i3, -1, -1, null, null, null, null, obj2, null, false);
                    } else {
                        facebookRequestError = null;
                    }
                } else {
                    facebookRequestError = null;
                }
            } catch (JSONException unused) {
            }
            if (facebookRequestError != null) {
                Log.e("h4f", facebookRequestError.toString());
                if (facebookRequestError.c == 190 && (accessToken = e4fVar.a) != null) {
                    Date date = AccessToken.m;
                    if (accessToken.equals(hzg.w())) {
                        if (facebookRequestError.d != 493) {
                            jy9Var.I().u(null, true);
                        } else {
                            AccessToken accessTokenW = hzg.w();
                            if (Intrinsics.f(accessTokenW == null ? null : Boolean.valueOf(new Date().after(accessTokenW.b)), Boolean.FALSE) && (accessToken2 = (AccessToken) jy9Var.I().d) != null) {
                                jy9Var.I().u(new AccessToken(accessToken2.f, accessToken2.i, accessToken2.j, accessToken2.c, accessToken2.d, accessToken2.e, accessToken2.g, new Date(), new Date(), accessToken2.k), true);
                            }
                        }
                    }
                }
                return new h4f(e4fVar, httpURLConnection, facebookRequestError);
            }
            Object objU2 = bb20.U(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
            if (objU2 instanceof JSONObject) {
                JSONObject jSONObject3 = (JSONObject) objU2;
                return new h4f(e4fVar, httpURLConnection, jSONObject3.toString(), jSONObject3);
            }
            if (objU2 instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objU2;
                String string = jSONArray.toString();
                e4fVar.getClass();
                string.getClass();
                return new h4f(e4fVar, httpURLConnection, null, jSONArray, null);
            }
            obj3 = JSONObject.NULL;
            obj3.getClass();
        }
        if (obj3 == JSONObject.NULL) {
            return new h4f(e4fVar, httpURLConnection, obj3.toString(), null);
        }
        lr6.k(Intrinsics.j(obj3.getClass().getSimpleName(), "Got unexpected object type in response, class: "));
        return null;
    }

    public static ArrayList s(InputStream inputStream, HttpURLConnection httpURLConnection, g4f g4fVar) throws Throwable {
        Object obj;
        String strU0 = bb20.u0(inputStream);
        ug5 ug5Var = ahj.d;
        ug5.q(ohj.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strU0.length()), strU0);
        Object objNextValue = new JSONTokener(strU0).nextValue();
        objNextValue.getClass();
        int size = g4fVar.d.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 0;
        if (size == 1) {
            e4f e4fVar = (e4f) g4fVar.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("body", objNextValue);
                jSONObject.put("code", httpURLConnection.getResponseCode());
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                obj = jSONArray;
            } catch (IOException e) {
                arrayList.add(new h4f(e4fVar, httpURLConnection, new FacebookRequestError(e)));
                obj = objNextValue;
            } catch (JSONException e2) {
                arrayList.add(new h4f(e4fVar, httpURLConnection, new FacebookRequestError(e2)));
                obj = objNextValue;
            }
        } else {
            obj = objNextValue;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj;
            if (jSONArray2.length() == size) {
                int length = jSONArray2.length();
                if (length > 0) {
                    while (true) {
                        int i2 = i + 1;
                        e4f e4fVar2 = (e4f) g4fVar.get(i);
                        try {
                            Object obj2 = ((JSONArray) obj).get(i);
                            obj2.getClass();
                            arrayList.add(r(e4fVar2, httpURLConnection, obj2, objNextValue));
                        } catch (FacebookException e3) {
                            arrayList.add(new h4f(e4fVar2, httpURLConnection, new FacebookRequestError(e3)));
                        } catch (JSONException e4) {
                            arrayList.add(new h4f(e4fVar2, httpURLConnection, new FacebookRequestError(e4)));
                        }
                        if (i2 >= length) {
                            break;
                        }
                        i = i2;
                    }
                }
                ug5 ug5Var2 = ahj.d;
                ug5.q(ohj.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", g4fVar.c, Integer.valueOf(strU0.length()), arrayList);
                return arrayList;
            }
        }
        lr6.k("Unexpected number of results");
        return null;
    }

    public static p3 t(peh pehVar, List list, int i) {
        if ((i & 1) != 0) {
            list = y9a.b;
        }
        y9a y9aVar = y9a.b;
        pehVar.getClass();
        list.getClass();
        y9aVar.getClass();
        if (!e4y.a()) {
            ceh cehVar = pehVar instanceof ceh ? (ceh) pehVar : null;
            List listS = cehVar != null ? u84.s(cehVar) : null;
            if (listS == null) {
                listS = y9aVar;
            }
            l(listS.size(), list.size());
        }
        return v(pehVar, list, false, y9aVar, 8);
    }

    public static final p3 u(peh pehVar, List list, boolean z, List list2, ceh cehVar) {
        pehVar.getClass();
        list.getClass();
        list2.getClass();
        if (e4y.a()) {
            return p9q.v(pehVar, list, z, cehVar);
        }
        return new kcw(pehVar, list, z, new hlg(list2), null, false, false, false, cehVar);
    }

    public static p3 v(peh pehVar, List list, boolean z, List list2, int i) {
        if ((i & 1) != 0) {
            list = y9a.b;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            list2 = y9a.b;
        }
        return u(pehVar, list, z, list2, null);
    }

    public static o7l w(o7l o7lVar) {
        px8 px8Var = px8.Current;
        o7lVar.getClass();
        px8Var.getClass();
        return p(o7lVar, new km3((Object) px8Var, (byte) 3));
    }

    public static final void x(v71 v71Var, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dSin) + (d * dCos)) / d10;
        double d13 = ((d2 * dCos) + ((-d) * dSin)) / d6;
        double d14 = ((d4 * dSin) + (d3 * dCos)) / d10;
        double d15 = ((d4 * dCos) + ((-d3) * dSin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = (d12 + d14) / 2.0d;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 == 0.0d) {
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d20) / 1.99999d);
            x(v71Var, d, d2, d3, d4, d10 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d21);
        double d22 = d16 * dSqrt2;
        double d23 = dSqrt2 * d17;
        if (z == z2) {
            d8 = d18 - d23;
            d9 = d19 + d22;
        } else {
            d8 = d18 + d23;
            d9 = d19 - d22;
        }
        double dAtan2 = Math.atan2(d13 - d9, d12 - d8);
        double dAtan3 = Math.atan2(d15 - d9, d14 - d8) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d24 = d8 * d10;
        double d25 = d9 * d6;
        double d26 = (d24 * dCos) - (d25 * dSin);
        double d27 = (d25 * dCos) + (d24 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d11);
        double dSin2 = Math.sin(d11);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d28 = -d10;
        double d29 = d28 * dCos2;
        double d30 = d6 * dSin2;
        double d31 = (d29 * dSin3) - (d30 * dCos3);
        double d32 = d28 * dSin2;
        double d33 = d6 * dCos2;
        double d34 = (dCos3 * d33) + (dSin3 * d32);
        double d35 = dAtan3 / ((double) iCeil);
        double d36 = dAtan2;
        double d37 = d31;
        int i = 0;
        double d38 = d34;
        double d39 = d2;
        while (i < iCeil) {
            double d40 = d36 + d35;
            double dSin4 = Math.sin(d40);
            double dCos4 = Math.cos(d40);
            int i2 = iCeil;
            double d41 = (((d10 * dCos2) * dCos4) + d26) - (d30 * dSin4);
            double d42 = (d33 * dSin4) + (d10 * dSin2 * dCos4) + d27;
            double d43 = (d29 * dSin4) - (d30 * dCos4);
            double d44 = (dCos4 * d33) + (dSin4 * d32);
            double d45 = d40 - d36;
            double dTan = Math.tan(d45 / 2.0d);
            double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
            v71Var.a.cubicTo((float) ((d37 * dSqrt3) + d), (float) ((d38 * dSqrt3) + d39), (float) (d41 - (dSqrt3 * d43)), (float) (d42 - (dSqrt3 * d44)), (float) d41, (float) d42);
            d35 = d35;
            dSin2 = dSin2;
            d26 = d26;
            d = d41;
            i++;
            d32 = d32;
            d36 = d40;
            d38 = d44;
            d37 = d43;
            iCeil = i2;
            d39 = d42;
            d10 = d5;
        }
    }

    public static b5c y(String str) {
        str.getClass();
        b5c[] b5cVarArr = {new b5c(str)};
        y4c y4cVar = new y4c("get");
        y4cVar.a(b5cVarArr[0]);
        return y4cVar.c();
    }

    public static final String z() {
        y8c y8cVar = y8c.a;
        return String.format("m.%s", Arrays.copyOf(new Object[]{y8c.q}, 1));
    }

    public abstract int f(int i, int i2, huh huhVar, jdq jdqVar, int i3);

    public Integer j(jdq jdqVar) {
        return null;
    }
}
