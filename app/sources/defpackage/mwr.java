package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.format.DateFormat;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Proxy;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class mwr {
    public static final gh5 a = new gh5(false, 1909852313, new if4(27));
    public static final gh5 b = new gh5(false, -850579854, new xh5(6));
    public static final gh5 c = new gh5(false, 1613682736, new xh5(7));
    public static final gh5 d = new gh5(false, -217021970, new xh5(8));
    public static final gh5 e = new gh5(false, -2047726676, new xh5(9));
    public static final gh5 f = new gh5(false, -815595381, new xh5(10));
    public static final gh5 g = new gh5(false, 416535914, new xh5(11));
    public static final gh5 h = new gh5(false, 1222947877, new qh5(26));
    public static final gh5 i = new gh5(false, -1986661594, new qh5(27));
    public static final gh5 j = new gh5(false, -1051717681, new xh5(12));
    public static final gh5 k = new gh5(false, 1412544909, new xh5(HttpConstants.CR));
    public static final gh5 l = new gh5(false, 1735950779, new hi5(5));
    public static final gh5 m = new gh5(false, -317593777, new li5(20));
    public static final ti5 n = new ti5(15);
    public static final i650 o = new i650(14);

    public static final c410 A(c410 c410Var, boolean z) {
        if (c410Var == null) {
            return null;
        }
        if (!c410Var.c()) {
            vmh vmhVarB = c410Var.b();
            vmhVarB.getClass();
            if (t410.c(vmhVarB, f6.o, null)) {
                sc20 sc20VarA = c410Var.a();
                sc20VarA.getClass();
                if (sc20VarA == sc20.OUT_VARIANCE) {
                    return new d410((vmh) z(vmhVarB).b, sc20VarA);
                }
                if (z) {
                    return new d410((vmh) z(vmhVarB).a, sc20VarA);
                }
                x84 x84Var = new x84();
                m410 m410Var = new m410(x84Var);
                if (!x84Var.e()) {
                    try {
                        return m410Var.i(c410Var, null, 0);
                    } catch (k410 unused) {
                        return null;
                    }
                }
            }
        }
        return c410Var;
    }

    public static final o7l B(o7l o7lVar, float f2, float f3, rwv rwvVar) {
        boolean z;
        int i2;
        if (rwvVar != null) {
            i2 = 0;
            z = true;
        } else {
            z = false;
            i2 = 3;
        }
        return ((fp9.a(f2, 0.0f) <= 0 || fp9.a(f3, 0.0f) <= 0) && !z) ? o7lVar : ln1.Z(o7lVar, new nf3(f2, f3, i2, rwvVar, z));
    }

    public static c71 C(Handler handler) {
        return new c71(handler, (byte) 2);
    }

    public static final Object D(Class cls, Map map, List list) {
        cls.getClass();
        map.getClass();
        list.getClass();
        v2y v2yVarB = myh.b(new e6(map, (byte) 3));
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new gg1(cls, map, myh.b(new x5(cls, map, (byte) 2)), v2yVarB, list));
        objNewProxyInstance.getClass();
        return objNewProxyInstance;
    }

    public static /* synthetic */ Object E(Class cls, Map map) {
        Set setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList(jz4.q(10, setKeySet));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
        }
        return D(cls, map, arrayList);
    }

    public static final dgd F(bvt bvtVar, boolean z, String[] strArr, Function1 function1) {
        bvtVar.getClass();
        return new dgd(p45.r(bvtVar.k().a((String[]) Arrays.copyOf(strArr, strArr.length), true), -1), bvtVar, z, function1);
    }

    public static ArrayList G(etx etxVar, etx etxVar2) {
        ArrayList arrayList = new ArrayList();
        gtx gtxVar = gtx.PRIV;
        arrayList.add(new dtx(itx.a(gtxVar, etxVar), itx.a(gtx.JPEG, etxVar2)));
        arrayList.add(new dtx(itx.a(gtxVar, etxVar), itx.a(gtx.JPEG_R, etxVar2)));
        return arrayList;
    }

    public static final String H(wq10 wq10Var) {
        String username;
        if (wq10Var != null) {
            if (mbj.h0(wq10Var.getFirstName()) && mbj.h0(wq10Var.getLastName())) {
                return d6e.o(wq10Var.getFirstName(), ServerSentEventKt.SPACE, wq10Var.getLastName());
            }
            return (!mbj.h0(wq10Var.getUsername()) || (username = wq10Var.getUsername()) == null) ? "" : username;
        }
        return "";
    }

    public static final vfh I(dfh dfhVar) {
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        for (Object obj3 : dfhVar.getParameters()) {
            if (((vfh) obj3).b() == ufh.EXTENSION_RECEIVER) {
                if (z) {
                    return (vfh) obj;
                }
                z = true;
                obj2 = obj3;
            }
        }
        if (z) {
            obj = obj2;
        }
        return (vfh) obj;
    }

    public static final ArrayList J(aeh aehVar) {
        aehVar.getClass();
        List parameters = aehVar.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((vfh) obj).b() == ufh.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void K(vmh vmhVar) {
        vmhVar.getClass();
        vmhVar.g0();
    }

    public static final float L(rk5 rk5Var) {
        return (float) (((double) ((Configuration) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.a)).screenHeightDp) * 0.75d);
    }

    public static final qgn M(qgn qgnVar, qgn qgnVar2) {
        qgnVar.getClass();
        return new qin(qgnVar, new f84(new oi5((byte) 27), (byte) 24), (byte) 0).F(new f84(new z64(qgnVar2, (byte) 12), (byte) 25));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    public static final vmh N(vmh vmhVar, ArrayList arrayList) {
        d410 d410Var;
        vmhVar.R().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            q210 q210Var = (q210) it.next();
            q210Var.getClass();
            vmh vmhVar2 = q210Var.c;
            vmh vmhVar3 = q210Var.b;
            t310 t310Var = q210Var.a;
            xmh.a.b(vmhVar3, vmhVar2);
            if (Intrinsics.f(vmhVar3, vmhVar2)) {
                d410Var = new d410(vmhVar3);
            } else {
                sc20 sc20VarS = t310Var.s();
                sc20 sc20Var = sc20.IN_VARIANCE;
                if (sc20VarS == sc20Var) {
                    d410Var = new d410(vmhVar3);
                } else if (zkh.F(vmhVar3) && t310Var.s() != sc20Var) {
                    sc20 sc20Var2 = sc20.OUT_VARIANCE;
                    if (sc20Var2 == t310Var.s()) {
                        sc20Var2 = sc20.INVARIANT;
                    }
                    d410Var = new d410(vmhVar2, sc20Var2);
                } else {
                    if (vmhVar2 == null) {
                        zkh.a(140);
                        throw null;
                    }
                    if (zkh.y(vmhVar2) && vmhVar2.d0()) {
                        if (sc20Var == t310Var.s()) {
                            sc20Var = sc20.INVARIANT;
                        }
                        d410Var = new d410(vmhVar3, sc20Var);
                    } else {
                        sc20 sc20Var3 = sc20.OUT_VARIANCE;
                        if (sc20Var3 == t310Var.s()) {
                            sc20Var3 = sc20.INVARIANT;
                        }
                        d410Var = new d410(vmhVar2, sc20Var3);
                    }
                }
            }
            arrayList2.add(d410Var);
        }
        return f6j.W(vmhVar, arrayList2, null, 6);
    }

    public static final boolean O(vmh vmhVar) {
        vmhVar.getClass();
        do4 do4VarC = vmhVar.c0().C();
        if (do4VarC != null && lmg.a(do4VarC) && lmg.a(do4VarC) && !y69.g((x9l) do4VarC).equals(k2x.h)) {
            return true;
        }
        do4 do4VarC2 = vmhVar.c0().C();
        t310 t310Var = do4VarC2 instanceof t310 ? (t310) do4VarC2 : null;
        return t310Var == null ? false : O(z7j.M(t310Var));
    }

    public static final fj P(n720 n720Var, vok vokVar, pdg pdgVar) {
        m720 m720Var;
        oeg oegVar;
        long j2;
        String str;
        n720Var.getClass();
        vokVar.getClass();
        pdgVar.getClass();
        String str2 = pdgVar.b;
        int i2 = n720Var.c;
        m720 m720Var2 = n720Var.f;
        long j3 = i2;
        boolean z = n720Var.b;
        String str3 = pdgVar.a;
        if (z) {
            str3.getClass();
            j2 = j3;
            m720Var = m720Var2;
            oegVar = new oeg(str3, d6e.j(j3, "maps/", "/photos/0"), heg.c, tdg.b, str2, false, null, false, false, null, null, null, null, null, null, 65504);
        } else {
            m720Var = m720Var2;
            str3.getClass();
            j2 = j3;
            oegVar = new oeg(str3, d6e.j(j3, "v4/maps/", "/static_map"), new ydg(250, 250), udg.b, str2, false, null, false, false, null, null, null, null, null, null, 65504);
        }
        apy apyVar = new apy(n720Var.e);
        try {
            str = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).format(ZonedDateTime.parse(n720Var.d, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX")));
            str.getClass();
        } catch (DateTimeParseException e2) {
            y.b("AchievementsBottomSheet", "Error parsing date for achievement activity mini card", e2);
            str = "";
        }
        return new fj(j2, oegVar.p, apyVar, new apy(str), e8x.d(m720Var.b, vokVar), e8x.e(m720Var.d, vokVar), e4l.a);
    }

    public static final qin Q(qgn qgnVar) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        byte b2 = 23;
        byte b3 = 0;
        return new qin(new qin(qgnVar.z(new LinkedHashMap(aaaVar), new f84(new qi5(b2), (byte) 21)), new f84(new oi5((byte) 25), (byte) 22), b3), new f84(new oi5((byte) 26), b2), b3);
    }

    public static final o7l R(o7l o7lVar, boolean z, lgl lglVar, sig sigVar, boolean z2, put putVar, Function1 function1) {
        o7l o7lVarD;
        if (sigVar instanceof xig) {
            o7lVarD = new xwy(z, lglVar, (xig) sigVar, false, z2, putVar, function1);
        } else if (sigVar == null) {
            o7lVarD = new xwy(z, lglVar, null, false, z2, putVar, function1);
        } else {
            l7l l7lVar = l7l.b;
            o7lVarD = lglVar != null ? tig.a(l7lVar, lglVar, sigVar).d(new xwy(z, lglVar, null, false, z2, putVar, function1)) : e78.p(l7lVar, new fev(sigVar, z, z2, putVar, function1, (byte) 1));
        }
        return o7lVar.d(o7lVarD);
    }

    public static o7l S(o7l o7lVar, boolean z, put putVar, Function1 function1) {
        return o7lVar.d(new xwy(z, null, null, true, true, putVar, function1));
    }

    public static final o7l T(bxy bxyVar, lgl lglVar, lut lutVar, boolean z, put putVar, Function0 function0) {
        if (lutVar != null) {
            return new wr00(bxyVar, lglVar, lutVar, z, putVar, function0);
        }
        if (lutVar == null) {
            return new wr00(bxyVar, lglVar, null, z, putVar, function0);
        }
        l7l l7lVar = l7l.b;
        return lglVar != null ? tig.a(l7lVar, lglVar, lutVar).d(new wr00(bxyVar, lglVar, null, z, putVar, function0)) : e78.p(l7lVar, new ywy(lutVar, bxyVar, z, putVar, function0));
    }

    public static final void a(Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(338279702);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            ss4.i.e(new bpy(R.string.navigator_airplane_mode_battery_modal_title), null, new bpy(R.string.navigator_airplane_mode_battery_modal_description), khg.a, szr.K(124670360, wceVar, new zw(function0, b2)), null, null, function0, null, null, wceVar, ((i3 << 21) & 29360128) | 27648, 0, 866);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dr(function0, i2, (byte) 1);
        }
    }

    public static final void b(boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1351888999);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 12.0f, 7);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new q0(function1, (byte) 19);
                wceVar.R0(objO0);
            }
            int i5 = ((i3 << 9) & 7168) | 390;
            shj.f(lm2.a, (Function0) objO0, o7lVarJ0, z, wceVar, i5, 0);
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            boolean z3 = i4 == 32;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new q0(function1, (byte) 20);
                wceVar.R0(objO1);
            }
            shj.f(km2.a, (Function0) objO1, o7lVarJ1, z, wceVar, i5, 0);
            s(ut3.H0(l7lVar, 16.0f, 0.0f, 2), wceVar, 6);
            jy9 jy9Var = jy9.r;
            o7l o7lVarJ2 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 32.0f, 0.0f, 0.0f, 13);
            bpy bpyVar = new bpy(R.string.auth_button_title_email);
            xp3 xp3Var = xp3.MEDIUM;
            boolean z4 = i4 == 32;
            Object objO2 = wceVar.o0();
            if (z4 || objO2 == pk5Var) {
                objO2 = new q0(function1, (byte) 21);
                wceVar.R0(objO2);
            }
            jy9Var.E(bpyVar, null, (Function0) objO2, o7lVarJ2, xp3Var, z, false, null, null, 0, 0, wceVar, ((i3 << 15) & 458752) | 27696, 4032);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new og2(z, function1, o7lVar2, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    public static final void c(c6x c6xVar, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        tfg tfgVar;
        c6xVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1019501493);
        int i3 = (wceVar.h(c6xVar) ? 4 : 2) | i2 | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            eu4 eu4Var = (eu4) ut3.d0(c6xVar, wceVar, i3 & 14).getValue();
            du4 du4Var = eu4Var instanceof du4 ? (du4) eu4Var : null;
            if (du4Var == null) {
                tfgVar = null;
            } else {
                du4 du4Var2 = du4Var.a.b.size() > 1 ? du4Var : null;
                if (du4Var2 != null) {
                    tfgVar = du4Var2.a;
                } else {
                    tfgVar = null;
                }
            }
            if (tfgVar != null) {
                wceVar.F0(488407960);
                d(tfgVar, function0, null, wceVar, (i3 >> 3) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else if (du4Var == null || !z) {
                wceVar.F0(-2038962611);
                wceVar.w(false);
            } else {
                wceVar.F0(488414382);
                e((i3 >> 9) & 14, wceVar, null, function1);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gx4(c6xVar, z, function0, function1, i2);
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
    public static final void d(tfg tfgVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1470692122);
        int i3 = (i2 & 6) == 0 ? i2 | (wceVar.h(tfgVar) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            float f2 = y29.t;
            l7l l7lVar = l7l.b;
            o7l o7lVarI = phw.i(l7lVar, f2, 0.0f, 2);
            owt owtVar = pwt.a;
            o7l o7lVarI2 = hzg.i(o7lVarI, owtVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(b.c(uq50.m(o7lVarI2, 1.0f, gz8.d.d(wceVar), owtVar), false, uq50.d0(wceVar, R.string.collaborators_drawer_title), new put(0), function0, 9), 6.0f);
            mok mokVarC = rj3.c(jy9.g, false);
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
            e3o e3oVar = e3o.c;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            context.getClass();
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (ex4 ex4Var : tfgVar.b) {
                long j2 = ex4Var.d;
                ri1.a.getClass();
                String str = new oeg(ri1.a(context), d6e.j(j2, "v3/profile_photos/", "/image"), heg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
                str.getClass();
                arrayList.add(new uw2(d6e.B(ex4Var.a, ServerSentEventKt.SPACE, ex4Var.b), ex4Var.e, new sw2(str)));
            }
            e3oVar.k(arrayList, null, function0, qw2.Small, wceVar, ((i4 << 3) & 896) | 27648, 2);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) tfgVar, (Object) function0, (Object) o7lVar2, i2, (byte) 14);
        }
    }

    public static final void e(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1373203090);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            float f2 = y29.t;
            l7l l7lVar = l7l.b;
            o7l o7lVarI = phw.i(l7lVar, f2, 0.0f, 2);
            owt owtVar = pwt.a;
            o7l o7lVarI2 = hzg.i(o7lVarI, owtVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarC = b.c(uq50.m(yg8.n(o7lVarI2, py8.d.d(wceVar), bb20.k), 1.0f, gz8.d.d(wceVar), owtVar), false, uq50.d0(wceVar, R.string.collaborators_drawer_add_collaborators), new put(0), function0, 9);
            zfx.b.getClass();
            float f3 = y29.D;
            float f4 = y29.E;
            float f5 = y29.C;
            o7l o7lVarI0 = ut3.I0(o7lVarC, f3, f5, f4, f5);
            idu iduVarA = hdu.a(new j42(6.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            ofj.p.o(new w8g(R.drawable.ic_denali_connect), null, null, m8g.ExtraSmall, l29.d, wceVar, 3120, 4);
            vlf.u.J(new bpy(R.string.collaborators_drawer_title), null, null, null, viy.Size100, 2, 1, null, null, null, wceVar, 1794048, 910);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i2, (byte) 4);
        }
    }

    public static final void f(l77 l77Var, t77 t77Var, rk5 rk5Var, int i2) {
        int i3;
        l77 l77Var2;
        wce wceVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        qa0 qa0Var;
        float f2;
        cpy cpyVar = l77Var.a;
        t77Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(713170486);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(l77Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(t77Var) : wceVar2.j(t77Var) ? 32 : 16;
        }
        int i4 = i2 & 384;
        l7l l7lVar = l7l.b;
        if (i4 == 0) {
            i3 |= wceVar2.h(l7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zH = wceVar2.h(l77Var.d);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new x5(t77Var, l77Var, (byte) 14);
                wceVar2.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            o7l o7lVarY = o41.Y(l7lVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarD = phw.d(yg8.n(o7lVarY, py8.d.d(wceVar2), bb20.k), 1.0f);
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
            wa1 wa1Var3 = ik5.g;
            h7z.f(wceVar2, mokVarC, wa1Var3);
            wa1 wa1Var4 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var5 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var5);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar2, qa0Var2);
            wa1 wa1Var6 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var6);
            vlf vlfVar = vlf.j;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar2, R.string.button_back_content_description);
            String strD1 = uq50.d0(wceVar2, R.string.button_back_on_click_label);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            bx8 bx8Var = bx8.l;
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32 || ((i3 & 64) != 0 && wceVar2.j(t77Var));
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                wa1Var = wa1Var3;
                wa1Var2 = wa1Var6;
                qa0Var = qa0Var2;
                f2 = 1.0f;
                jy6 jy6Var = new jy6(0, t77Var, t77.class, "onNavigateBackClick", "onNavigateBackClick()V", 0, (byte) 22);
                wceVar2.R0(jy6Var);
                objO1 = jy6Var;
            } else {
                wa1Var = wa1Var3;
                wa1Var2 = wa1Var6;
                qa0Var = qa0Var2;
                f2 = 1.0f;
            }
            y7g y7gVar = y7g.b;
            float f3 = y29.C;
            float f4 = y29.G;
            vlfVar.r(bx8Var, strD0, strD1, ut3.J0(l7lVar, f4, f3, 0.0f, 0.0f, 12), false, a8gVar, null, y7gVar, (Function0) ((dfh) objO1), wceVar2, 12779520, 80);
            ia3 ia3Var = jy9.p;
            jy9 jy9Var = al6.f;
            o7l o7lVarD2 = phw.d(l7lVar, f2);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarD2, y29.H, 0.0f, 2);
            x05 x05VarA = v05.a(jy9Var, ia3Var, wceVar2, 54);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarH0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var4);
            u.A(iHashCode2, wceVar2, wa1Var5, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var2);
            elv.i.D(hx8.g, cpyVar.c(wceVar2, 0), null, n8g.Medium, null, wceVar2, 3072, 20);
            e78.d(wceVar2, phw.g(l7lVar, f4));
            vlf vlfVar2 = vlf.u;
            vlfVar2.y(cpyVar, null, new uhy(3), l29.d, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 994);
            e78.d(wceVar2, phw.g(l7lVar, f3));
            l77Var2 = l77Var;
            vlfVar2.I(l77Var2.b, null, new uhy(3), o29.d, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 994);
            e78.d(wceVar2, phw.g(l7lVar, f4));
            jy9 jy9Var2 = jy9.r;
            bpy bpyVar = l77Var2.c;
            jy9Var2.E(bpyVar, bpyVar, function0, null, null, false, false, null, null, 0, 0, wceVar2, 0, 4088);
            wceVar = wceVar2;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            l77Var2 = l77Var;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(l77Var2, t77Var, i2);
        }
    }

    public static final void g(le8 le8Var, cso csoVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        le8Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(332534079);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(le8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(csoVar) ? 32 : 16;
        }
        int i4 = i3 | (wceVar.j(function1) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (!wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            wceVar.w0();
        } else if (le8Var instanceof ke8) {
            wceVar.F0(1737676858);
            u((ke8) le8Var, csoVar, function1, o7lVar, wceVar, i4 & 8190);
            wceVar.w(false);
        } else if (le8Var instanceof ie8) {
            wceVar.F0(1737683004);
            fos.i(csoVar, o7lVar, wceVar, ((i4 >> 6) & SyslogConstants.LOG_ALERT) | ((i4 >> 3) & 14));
            wceVar.w(false);
        } else {
            if (!(le8Var instanceof he8)) {
                throw yjx.p(wceVar, 1737675524, false);
            }
            wceVar.F0(1737692355);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) le8Var, (Object) csoVar, (Object) function1, (Object) o7lVar, i2, (byte) 2);
        }
    }

    public static final void h(je8 je8Var, Function0 function0, float f2, o7l o7lVar, rk5 rk5Var, int i2) {
        Function0 function1;
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2062334174);
        int i3 = i2 | (wceVar2.h(je8Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            function1 = function0;
            i3 |= wceVar2.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i4 = i3 | (wceVar2.e(f2) ? 256 : 128) | 3072;
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            long jD = cz8.d.d(wceVar2);
            owt owtVarB = pwt.b(y29.m);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(uq50.m(phw.i(phw.t(l7lVar, 48.0f, 0.0f, 2), 62.0f, 0.0f, 2), 1.0f, vz4.c(jD, f2), owtVarB), owtVarB);
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar2);
            }
            o7l o7lVarB = b.b(o7lVarI, (lgl) objO0, (sig) wceVar2.n(tig.a), true, null, null, function1, 24);
            x05 x05VarA = v05.a(new j42(y29.A, false, new pt3((byte) 25)), jy9.p, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarB);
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
            wceVar = wceVar2;
            vlf.u.J(je8Var.a, null, null, null, viy.Size50, 0, 0, null, null, null, wceVar, 24576, 1006);
            x8g x8gVar = je8Var.b;
            if (x8gVar == null) {
                wceVar.F0(-1121320524);
                wceVar.w(false);
            } else {
                wceVar.F0(-1121320523);
                if (je8Var.c) {
                    wceVar.F0(-837659309);
                    fos.c(y29.C, null, szr.K(-1258023904, wceVar, new uv1(x8gVar, (byte) 2)), wceVar, 384, 2);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-837333127);
                    ofj.p.o(x8gVar, null, null, null, null, wceVar, 48, 28);
                    wceVar.w(false);
                }
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee8(je8Var, function0, f2, o7lVar2, i2);
        }
    }

    public static final void i(je8 je8Var, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-173601304);
        int i3 = i2 | (wceVar.h(je8Var) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            w5x w5xVarB = ub1.b(z ? 1.0f : 0.0f, uq50.o0(300, 0, vx9.b, 2), "enter animation", wceVar, 3072, 20);
            h(je8Var, function0, ((Number) w5xVarB.getValue()).floatValue(), null, wceVar, (i3 & 14) | ((i3 >> 3) & SyslogConstants.LOG_ALERT));
            wceVar = wceVar;
            if (z) {
                wceVar.F0(1644344161);
                w(((Number) w5xVarB.getValue()).floatValue(), 0, wceVar, fk3.a.b(l7lVar));
                wceVar.w(false);
            } else {
                wceVar.F0(1644464596);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) je8Var, z, (Object) function0, i2, (byte) 8);
        }
    }

    public static final void j(boolean z, bpy bpyVar, bpy bpyVar2, int i2, Function0 function0, rk5 rk5Var, int i3) {
        int i4;
        bpy bpyVar3;
        bpy bpyVar4;
        Function0 function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1582829820);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.i(z) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            bpyVar3 = bpyVar;
            i4 |= wceVar.h(bpyVar3) ? 32 : 16;
        } else {
            bpyVar3 = bpyVar;
        }
        if ((i3 & 384) == 0) {
            bpyVar4 = bpyVar2;
            i4 |= wceVar.h(bpyVar4) ? 256 : 128;
        } else {
            bpyVar4 = bpyVar2;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.f(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            function1 = function0;
            i4 |= wceVar.j(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.D;
            o7l o7lVarC = b.c(ut3.H0(o7lVarE, 0.0f, f2, 1), false, null, null, function1, 15);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            b2p b2pVarO0 = cn3.o0(i2, wceVar, (i4 >> 9) & 14);
            yh6 yh6Var = ofj.g;
            o7l o7lVarI = hzg.i(phw.n(l7lVar, 48.0f), pwt.b(y29.l));
            mx8 mx8Var = zfx.a;
            int i5 = i4;
            oo3.h(b2pVarO0, null, yg8.n(o7lVarI, ey8.d.d(wceVar), bb20.k), null, yh6Var, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
            e78.d(wceVar, phw.r(l7lVar, f2));
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size200;
            vlfVar.I(bpyVar3, new uvh(1.0f, true), null, null, uiyVar, 2, 1, null, null, null, wceVar, ((i5 >> 3) & 14) | 1794048, 0, 908);
            wceVar = wceVar;
            if (z) {
                wceVar.F0(1482503178);
                vlfVar.I(bpyVar4, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, ((i5 >> 6) & 14) | 24576, 0, 998);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1482689922);
                wceVar.w(false);
            }
            e78.d(wceVar, phw.r(l7lVar, f2));
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = mx8.a;
            ofjVar.r(bx8.w, null, null, null, wceVar, 48, 28);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pb9(z, bpyVar, bpyVar2, i2, function0, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:104:0x0201  */
    /* JADX WARN: Code duplicated, block: B:107:0x020b  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0116  */
    /* JADX WARN: Code duplicated, block: B:85:0x011a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0140  */
    /* JADX WARN: Code duplicated, block: B:89:0x0144  */
    /* JADX WARN: Code duplicated, block: B:92:0x018f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0193  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d3  */
    public static final void k(final boolean z, final boolean z2, final boolean z3, final boolean z4, final Function0 function0, final Function0 function1, final Function0 function2, final o7l o7lVar, boolean z5, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        Function0 function3;
        Function0 function4;
        Function0 function5;
        boolean z6;
        int i5;
        boolean z7;
        boolean z8;
        f6s f6sVarE;
        boolean z9;
        vuh vuhVar;
        int i6;
        int i7;
        boolean z10;
        jy9 jy9Var;
        float f2;
        l7l l7lVar;
        int i8;
        int i9;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(12850632);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.i(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.i(z3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.i(z4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function3 = function0;
            i4 |= wceVar.j(function3) ? 16384 : 8192;
        } else {
            function3 = function0;
        }
        if ((196608 & i2) == 0) {
            function4 = function1;
            i4 |= wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function4 = function1;
        }
        if ((1572864 & i2) == 0) {
            function5 = function2;
            i4 |= wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function5 = function2;
        }
        if ((12582912 & i2) == 0) {
            i4 |= wceVar.h(o7lVar) ? 8388608 : 4194304;
        }
        int i10 = i3 & 256;
        if (i10 == 0) {
            if ((100663296 & i2) == 0) {
                z6 = z5;
                i4 |= wceVar.i(z6) ? 67108864 : 33554432;
            }
            i5 = i4;
            if ((38347923 & i4) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (wceVar.t0(i5 & 1, z7)) {
                if (i10 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                bpy bpyVarF = cy3.f(wceVar, o7lVarF, ik5.d, R.string.connected_device_picker_garmin_label);
                if (z) {
                    i6 = R.string.connected_device_picker_status_connected;
                } else {
                    i6 = R.string.connected_device_picker_status_not_connected;
                }
                i7 = (i5 >> 24) & 14;
                j(z9, bpyVarF, new bpy(i6), 2131231219, function3, wceVar, i7 | (i5 & 57344));
                z10 = z9;
                jy9Var = jy9.t;
                f2 = y29.A;
                l7lVar = l7l.b;
                jy9Var.C(ut3.H0(l7lVar, 0.0f, f2, 1), null, 0.0f, wceVar, 0, 6);
                bpy bpyVar = new bpy(R.string.connected_device_picker_coros_label);
                if (z2) {
                    i8 = R.string.connected_device_picker_status_connected;
                } else {
                    i8 = R.string.connected_device_picker_status_not_connected;
                }
                j(z10, bpyVar, new bpy(i8), 2131231064, function4, wceVar, i7 | ((i5 >> 3) & 57344));
                wceVar = wceVar;
                if (z4) {
                    wceVar.F0(1404510925);
                    jy9Var.C(ut3.H0(l7lVar, 0.0f, f2, 1), null, 0.0f, wceVar, 0, 6);
                    bpy bpyVar2 = new bpy(R.string.navigator_bottom_sheet_action_health_connect);
                    if (z3) {
                        i9 = R.string.connected_device_picker_status_connected;
                    } else {
                        i9 = R.string.connected_device_picker_status_not_connected;
                    }
                    z8 = z10;
                    j(z8, bpyVar2, new bpy(i9), 2131231258, function5, wceVar, i7 | ((i5 >> 6) & 57344));
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    z8 = z10;
                    wceVar.F0(1405025060);
                    wceVar.w(false);
                }
                wceVar.w(true);
            } else {
                wceVar.w0();
                z8 = z6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final boolean z11 = z8;
                f6sVarE.d = new Function2() { // from class: ob9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        mwr.k(z, z2, z3, z4, function0, function1, function2, o7lVar, z11, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 100663296;
        z6 = z5;
        i5 = i4;
        if ((38347923 & i4) != 38347922) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (wceVar.t0(i5 & 1, z7)) {
            if (i10 != 0) {
                z9 = true;
            } else {
                z9 = z6;
            }
            o7l o7lVarE2 = phw.e(o7lVar, 1.0f);
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            bpy bpyVarF2 = cy3.f(wceVar, o7lVarF2, ik5.d, R.string.connected_device_picker_garmin_label);
            if (z) {
                i6 = R.string.connected_device_picker_status_connected;
            } else {
                i6 = R.string.connected_device_picker_status_not_connected;
            }
            i7 = (i5 >> 24) & 14;
            j(z9, bpyVarF2, new bpy(i6), 2131231219, function3, wceVar, i7 | (i5 & 57344));
            z10 = z9;
            jy9Var = jy9.t;
            f2 = y29.A;
            l7lVar = l7l.b;
            jy9Var.C(ut3.H0(l7lVar, 0.0f, f2, 1), null, 0.0f, wceVar, 0, 6);
            bpy bpyVar3 = new bpy(R.string.connected_device_picker_coros_label);
            if (z2) {
                i8 = R.string.connected_device_picker_status_connected;
            } else {
                i8 = R.string.connected_device_picker_status_not_connected;
            }
            j(z10, bpyVar3, new bpy(i8), 2131231064, function4, wceVar, i7 | ((i5 >> 3) & 57344));
            wceVar = wceVar;
            if (z4) {
                wceVar.F0(1404510925);
                jy9Var.C(ut3.H0(l7lVar, 0.0f, f2, 1), null, 0.0f, wceVar, 0, 6);
                bpy bpyVar4 = new bpy(R.string.navigator_bottom_sheet_action_health_connect);
                if (z3) {
                    i9 = R.string.connected_device_picker_status_connected;
                } else {
                    i9 = R.string.connected_device_picker_status_not_connected;
                }
                z8 = z10;
                j(z8, bpyVar4, new bpy(i9), 2131231258, function5, wceVar, i7 | ((i5 >> 6) & 57344));
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                z8 = z10;
                wceVar.F0(1405025060);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
            z8 = z6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final boolean z12 = z8;
            f6sVarE.d = new Function2() { // from class: ob9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mwr.k(z, z2, z3, z4, function0, function1, function2, o7lVar, z12, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(cso csoVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(93154497);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(csoVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3;
            b5f b5fVar = new b5f(3);
            byte b3 = 25;
            j42 j42Var = new j42(2.0f, true, new b31(b3));
            j42 j42Var2 = new j42(2.0f, true, new b31(b3));
            Object objO0 = wceVar.o0();
            byte b4 = 9;
            if (objO0 == qk5.a) {
                objO0 = new m1e(b4);
                wceVar.R0(objO0);
            }
            cm60.o(b5fVar, o7lVar, null, csoVar, j42Var, j42Var2, null, false, null, (Function1) objO0, wceVar, (i4 & SyslogConstants.LOG_ALERT) | ((i4 << 9) & 7168), 6, 916);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ge8(csoVar, o7lVar, i2, b2);
        }
    }

    public static final void m(boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        Function0 function3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1750066392);
        int i3 = i2 | (wceVar2.i(z) ? 4 : 2) | (wceVar2.i(z2) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            o7l o7lVarY = o41.Y(phw.e(o7lVar, 1.0f));
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarY, y29.G, y29.E);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarG0);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(bx8.l, uq50.d0(wceVar2, R.string.button_back_content_description), uq50.d0(wceVar2, R.string.button_back_on_click_label), null, false, a8g.SMALL, null, y7g.b, function0, wceVar2, ((i3 << 18) & 234881024) | 12779520, 88);
            wceVar = wceVar2;
            if (z) {
                wceVar.F0(-1997865933);
                function3 = function2;
                t(((i3 >> 6) & SyslogConstants.LOG_ALERT) | ((i3 >> 3) & 14) | 384, wceVar, function1, function3, z2);
                wceVar.w(false);
            } else {
                function3 = function2;
                wceVar.F0(-1997678538);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            function3 = function2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ebb(z, z2, function0, function1, function3, o7lVar, i2);
        }
    }

    public static final void n(htf htfVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1479002744);
        byte b2 = 4;
        int i3 = (wceVar.h(htfVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarN = jq6.n(1.3333334f, phw.e(l7l.b, 1.0f), false);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarN, ry8.d.d(wceVar), bb20.k);
            if (htfVar != null) {
                if (htfVar instanceof dtf) {
                    wceVar.F0(-1098460686);
                    p45.c(((dtf) htfVar).b(), null, o7lVarN2, null, ofj.g, wceVar, 1572912, 4024);
                    wceVar.w(false);
                } else if (htfVar instanceof gtf) {
                    wceVar.F0(-312521192);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarN2);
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
                    ofj ofjVar = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    ofjVar.o(ex8.n, null, null, m8g.Medium, null, wceVar, 3120, 20);
                    wceVar = wceVar;
                    wceVar.w(true);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, -312530424, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(htfVar, i2, b2);
        }
    }

    public static final void o(drf drfVar, Function0 function0, rk5 rk5Var, int i2) {
        boolean z;
        Function0 function1 = function0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1667141383);
        int i3 = i2 | (wceVar.h(drfVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, y29.C, 1);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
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
            qw2 qw2Var = qw2.Medium;
            String str = drfVar.b;
            str.getClass();
            sw2 sw2Var = new sw2(str);
            String str2 = drfVar.a;
            qw2Var.getClass();
            cm60.b(sw2Var, str2, qw2Var, yg8.n(hzg.i(phw.n(l7lVar, qw2Var.m634getImageSizeD9Ej5fM()), pwt.a), ry8.d.d(wceVar), bb20.k), null, false, wceVar, 384, 48);
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(drfVar.a);
            uiy uiyVar = uiy.Size150;
            vlfVar.I(apyVarF, null, null, null, uiyVar, 2, 1, null, null, null, wceVar, 1794048, 0, 910);
            wceVar = wceVar;
            if (drfVar.c) {
                vlfVar.I(yjx.h(1385537198, R.string.hike_together_organizer, wceVar), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar = wceVar;
                z = false;
                wceVar.w(false);
            } else {
                z = false;
                wceVar.F0(1385773077);
                wceVar.w(false);
            }
            if (function0 == null) {
                wceVar.F0(1385808726);
                wceVar.w(z);
                function1 = function0;
            } else {
                function1 = function0;
                wce wceVar2 = wceVar;
                vlfVar.t(yjx.h(1385808727, R.string.hike_together_leave, wceVar), uiyVar, b.c(l7lVar, false, null, null, function1, 15), false, null, null, null, o29.d, null, null, 0, 0, ujy.c, 0, wceVar2, 48, 3072, 24312);
                wceVar = wceVar2;
                wceVar.w(z);
            }
            wceVar.w(r23);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(drfVar, function1, i2, (byte) 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:113:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:114:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:117:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:118:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:125:0x040f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0411  */
    /* JADX WARN: Code duplicated, block: B:130:0x041a  */
    /* JADX WARN: Code duplicated, block: B:133:0x042c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0438  */
    /* JADX WARN: Code duplicated, block: B:140:0x045c  */
    /* JADX WARN: Code duplicated, block: B:142:0x045f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0474  */
    /* JADX WARN: Code duplicated, block: B:145:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:146:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:150:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:154:0x0501  */
    /* JADX WARN: Code duplicated, block: B:156:0x0520  */
    /* JADX WARN: Code duplicated, block: B:157:0x0522  */
    /* JADX WARN: Code duplicated, block: B:163:0x0531  */
    /* JADX WARN: Code duplicated, block: B:165:0x0561  */
    /* JADX WARN: Code duplicated, block: B:168:0x057b  */
    /* JADX WARN: Code duplicated, block: B:170:0x059f  */
    /* JADX WARN: Code duplicated, block: B:171:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:177:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:180:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:183:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:186:0x0608  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x031f  */
    /* JADX WARN: Code duplicated, block: B:91:0x032e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0393  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void p(ksf ksfVar, Function1 function1, rk5 rk5Var, int i2) {
        Function1 function2;
        wce wceVar;
        float f2;
        boolean z;
        byte b2;
        byte b3;
        wce wceVar2;
        jy9 jy9Var;
        boolean z2;
        int i3;
        boolean z3;
        Object obj;
        String str;
        l7l l7lVar;
        int i4;
        int i5;
        wce wceVar3;
        int i6;
        erf erfVar;
        boolean z4;
        boolean z5;
        Object obj2;
        boolean z6;
        Object obj3;
        Object objO0;
        uhl uhlVar;
        Object obj4;
        fk3 fk3Var;
        uhl uhlVar2;
        wce wceVar4;
        boolean z7;
        boolean zF;
        Object obj5;
        fk3 fk3Var2;
        duf dufVar;
        wce wceVar5;
        Object obj6;
        wce wceVar6;
        wce wceVar7;
        boolean z8;
        uhl uhlVar3;
        Object obj7;
        Object objO1;
        Object obj8;
        Object objO2;
        Object obj9;
        boolean z9;
        Function1 function3;
        Object obj10;
        int i7;
        int i8;
        Function0 function0;
        Object obj11;
        wce wceVar8;
        Object obj12;
        ejs ejsVar = bb20.k;
        ka3 ka3Var = jy9.j;
        wce wceVar9 = (wce) rk5Var;
        wceVar9.H0(-1623979173);
        int i9 = (i2 & 6) == 0 ? (wceVar9.h(ksfVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i9 |= wceVar9.j(function1) ? 32 : 16;
        }
        int i10 = i2 & 384;
        l7l l7lVar2 = l7l.b;
        if (i10 == 0) {
            i9 |= wceVar9.h(l7lVar2) ? 256 : 128;
        }
        if (wceVar9.t0(i9 & 1, (i9 & 147) != 146)) {
            Object objO3 = wceVar9.o0();
            Object obj13 = qk5.a;
            Object obj14 = objO3;
            if (objO3 == obj13) {
                Object objD = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar9.R0(objD);
                obj14 = objD;
            }
            uhl uhlVar4 = (uhl) obj14;
            o7l o7lVarD = phw.d(l7lVar2, 1.0f);
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            o7l o7lVarN = yg8.n(o7lVarD, py8Var.d(wceVar9), ejsVar);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar9.T);
            q2q q2qVarP = wceVar9.p();
            o7l o7lVarF = e78.F(wceVar9, o7lVarN);
            jk5.j0.getClass();
            Function0 function4 = ik5.b;
            wceVar9.J0();
            if (wceVar9.S) {
                wceVar9.o(function4);
            } else {
                wceVar9.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar9, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar9, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar9, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar9, qa0Var);
            int i11 = i9;
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar9, o7lVarF, wa1Var4);
            o7l o7lVarO = o41.O(szr.V(phw.d(l7lVar2, 1.0f), szr.L(wceVar9), 14));
            erf erfVar2 = ksfVar.i;
            boolean z10 = ksfVar.g;
            LocalDate localDate = ksfVar.c;
            htf htfVar = ksfVar.b;
            duf dufVar2 = ksfVar.j;
            if (erfVar2 == null) {
                zfx.b.getClass();
                f2 = y29.G;
            } else {
                zfx.b.getClass();
                f2 = y29.K;
            }
            o7l o7lVarJ0 = ut3.J0(o7lVarO, 0.0f, 0.0f, 0.0f, f2, 7);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar9, 0);
            int iHashCode2 = Long.hashCode(wceVar9.T);
            q2q q2qVarP2 = wceVar9.p();
            o7l o7lVarF2 = e78.F(wceVar9, o7lVarJ0);
            wceVar9.J0();
            if (wceVar9.S) {
                wceVar9.o(function4);
            } else {
                wceVar9.U0();
            }
            h7z.f(wceVar9, x05VarA, wa1Var);
            h7z.f(wceVar9, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar9, wa1Var3, wceVar9, qa0Var);
            h7z.f(wceVar9, o7lVarF2, wa1Var4);
            n(htfVar, wceVar9, 0);
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            float f3 = y29.G;
            o7l o7lVarQ0 = ln1.q0(o7lVarE, 0.0f, -f3, 1);
            float f4 = y29.m;
            o7l o7lVarF0 = ut3.F0(yg8.n(hzg.i(o7lVarQ0, pwt.d(f4, f4, 0.0f, 0.0f, 12)), py8Var.d(wceVar9), ejsVar), f3);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar9, 0);
            int iHashCode3 = Long.hashCode(wceVar9.T);
            q2q q2qVarP3 = wceVar9.p();
            o7l o7lVarF3 = e78.F(wceVar9, o7lVarF0);
            wceVar9.J0();
            if (wceVar9.S) {
                wceVar9.o(function4);
            } else {
                wceVar9.U0();
            }
            h7z.f(wceVar9, x05VarA2, wa1Var);
            h7z.f(wceVar9, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar9, wa1Var3, wceVar9, qa0Var);
            h7z.f(wceVar9, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(dpy.f(ksfVar.a), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, f3, 7), null, null, riy.Size400, null, null, 0, 0, null, wceVar9, 24576, 0, 1004);
            wce wceVar10 = wceVar9;
            if (htfVar != null) {
                if (htfVar instanceof ftf) {
                    wceVar10.F0(882190088);
                    yhz yhzVar = ((ftf) htfVar).a;
                    boolean z11 = (i11 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO4 = wceVar10.o0();
                    if (z11 || objO4 == obj13) {
                        Object kp5Var = new kp5(function1, (byte) 29);
                        wceVar10.R0(kp5Var);
                        obj12 = kp5Var;
                    } else {
                        obj12 = objO4;
                    }
                    waj.D(yhzVar, null, 0.0f, 0.0f, null, null, null, (Function0) obj12, wceVar10, 0, 126);
                    wce wceVar11 = wceVar10;
                    b2 = 0;
                    wceVar11.w(false);
                    Unit unit = Unit.a;
                    wceVar8 = wceVar11;
                } else {
                    b2 = 0;
                    if (htfVar instanceof etf) {
                        wceVar10.F0(882198239);
                        dsj dsjVar = ((etf) htfVar).c;
                        boolean z12 = (i11 & SyslogConstants.LOG_ALERT) == 32;
                        Object objO5 = wceVar10.o0();
                        Object obj15 = objO5;
                        if (z12 || objO5 == obj13) {
                            Object fsfVar = new fsf(function1, b2);
                            wceVar10.R0(fsfVar);
                            obj15 = fsfVar;
                        }
                        waj.f(dsjVar, null, 0.0f, null, null, null, null, (Function0) obj15, wceVar10, 0, 126);
                        wce wceVar12 = wceVar10;
                        wceVar12.w(false);
                        Unit unit2 = Unit.a;
                        b3 = 0;
                        wceVar2 = wceVar12;
                    } else if (htfVar instanceof gtf) {
                        wceVar10.F0(882205949);
                        x(wceVar10, 0);
                        wceVar10.w(false);
                        Unit unit3 = Unit.a;
                        wceVar8 = wceVar10;
                    } else {
                        z = false;
                    }
                    jy9Var = jy9.t;
                    float f5 = y29.E;
                    z2 = b3;
                    jy9Var.C(ut3.J0(l7lVar2, 0.0f, f3, 0.0f, f5, 5), null, 0.0f, wceVar2, 0, 6);
                    boolean zIs24HourFormat = DateFormat.is24HourFormat((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
                    String strW = p9q.w(localDate);
                    String strX = p9q.x(ksfVar.d, localDate, ksfVar.e, zIs24HourFormat);
                    i3 = i11 & SyslogConstants.LOG_ALERT;
                    if (i3 == 32) {
                        z3 = true;
                    } else {
                        z3 = z2 ? 1 : 0;
                    }
                    Object objO6 = wceVar2.o0();
                    obj = objO6;
                    if (z3 || objO6 == obj13) {
                        Object fsfVar2 = new fsf(function1, (byte) 1);
                        wceVar2.R0(fsfVar2);
                        obj = fsfVar2;
                    }
                    y(strW, strX, (Function0) obj, wceVar2, z2 ? 1 : 0);
                    jy9Var.C(ut3.J0(l7lVar2, 0.0f, f5, 0.0f, f3, 5), null, 0.0f, wceVar2, 0, 6);
                    str = ksfVar.f;
                    if (str == null) {
                        wceVar2.F0(1579543101);
                        wceVar2.w(z2);
                        i4 = i3;
                        i5 = z2 ? 1 : 0;
                        l7lVar = l7lVar2;
                        wceVar3 = wceVar2;
                    } else {
                        wceVar2.F0(1579543102);
                        v(R.string.hike_together_notes_label, wceVar2, z2 ? 1 : 0);
                        wce wceVar13 = wceVar2;
                        l7lVar = l7lVar2;
                        i4 = i3;
                        vlfVar.I(new apy(str), null, null, null, uiy.Size150, 0, 0, null, null, null, wceVar13, 24576, 0, 1006);
                        wce wceVar14 = wceVar13;
                        jy9Var.C(ut3.H0(l7lVar, 0.0f, f3, 1), null, 0.0f, wceVar14, 0, 6);
                        i5 = 0;
                        wceVar14.w(false);
                        wceVar3 = wceVar14;
                    }
                    v(R.string.hike_together_whos_going, wceVar3, i5);
                    wceVar3.F0(882253248);
                    for (drf drfVar : ksfVar.h.b) {
                        if (drfVar.d || z10) {
                            i7 = i4;
                            i8 = 0;
                            wceVar3.F0(314130947);
                            wceVar3.w(false);
                            function0 = null;
                        } else {
                            wceVar3.F0(314019347);
                            i7 = i4;
                            boolean z13 = i7 == 32;
                            Object objO7 = wceVar3.o0();
                            if (z13 || objO7 == obj13) {
                                Object fsfVar3 = new fsf(function1, (byte) 2);
                                wceVar3.R0(fsfVar3);
                                obj11 = fsfVar3;
                            } else {
                                obj11 = objO7;
                            }
                            function0 = (Function0) obj11;
                            i8 = 0;
                            wceVar3.w(false);
                        }
                        o(drfVar, function0, wceVar3, i8);
                        i4 = i7;
                    }
                    i6 = i4;
                    jwo.r(wceVar3, false, true, true);
                    erfVar = erfVar2;
                    if (erfVar == erf.Share) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z14 = !z10;
                    if (i6 == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    Object objO8 = wceVar3.o0();
                    obj2 = objO8;
                    if (z5 || objO8 == obj13) {
                        Object kp5Var2 = new kp5(function1, (byte) 26);
                        wceVar3.R0(kp5Var2);
                        obj2 = kp5Var2;
                    }
                    Function0 function5 = (Function0) obj2;
                    if (i6 == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Object objO9 = wceVar3.o0();
                    obj3 = objO9;
                    if (z6 || objO9 == obj13) {
                        Object kp5Var3 = new kp5(function1, (byte) 27);
                        wceVar3.R0(kp5Var3);
                        obj3 = kp5Var3;
                    }
                    Function0 function6 = (Function0) obj3;
                    objO0 = wceVar3.o0();
                    if (objO0 == obj13) {
                        uhlVar = uhlVar4;
                        Object dmfVar = new dmf(uhlVar, (byte) 1);
                        wceVar3.R0(dmfVar);
                        obj4 = dmfVar;
                    } else {
                        uhlVar = uhlVar4;
                        obj4 = objO0;
                    }
                    ka3 ka3Var2 = jy9.d;
                    fk3Var = fk3.a;
                    wce wceVar15 = wceVar3;
                    uhlVar2 = uhlVar;
                    m(z4, z14, function5, function6, (Function0) obj4, fk3Var.a(l7lVar, ka3Var2), wceVar15, 24576);
                    wceVar4 = wceVar15;
                    if (erfVar != null || !(dufVar2 instanceof cuf)) {
                        erfVar = null;
                    }
                    if (erfVar == null) {
                        wceVar4.F0(1406259807);
                        wceVar4.w(false);
                        dufVar = dufVar2;
                        fk3Var2 = fk3Var;
                        wceVar5 = wceVar4;
                    } else {
                        wceVar4.F0(1406259808);
                        bpy bpyVar = new bpy(erfVar.getLabelRes());
                        boolean z15 = ksfVar.g;
                        boolean z16 = !z15;
                        o7l o7lVarE2 = phw.e(fk3Var.a(l7lVar, ka3Var), 1.0f);
                        mx8 mx8Var2 = zfx.a;
                        o7l o7lVarO2 = o41.O(yg8.n(o7lVarE2, py8.d.d(wceVar4), ejsVar));
                        zfx.b.getClass();
                        o7l o7lVarG0 = ut3.G0(o7lVarO2, y29.G, y29.D);
                        if (i6 == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zF = z7 | wceVar4.f(erfVar.ordinal());
                        Object objO10 = wceVar4.o0();
                        obj5 = objO10;
                        if (zF || objO10 == obj13) {
                            Object y2eVar = new y2e(HttpConstants.CR, erfVar, function1);
                            wceVar4.R0(y2eVar);
                            obj5 = y2eVar;
                        }
                        fk3Var2 = fk3Var;
                        dufVar = dufVar2;
                        zvz.d(bpyVar, (Function0) obj5, true, o7lVarG0, null, null, z16, z15, null, wceVar4, 384, 304);
                        wce wceVar16 = wceVar4;
                        Unit unit4 = Unit.a;
                        wceVar16.w(false);
                        wceVar5 = wceVar16;
                    }
                    if (dufVar instanceof buf) {
                        wceVar5.F0(1406988463);
                        e3o e3oVar = e3o.u;
                        cpy bpyVar2 = new bpy(((buf) dufVar).a);
                        c39 c39Var = c39.SHORT;
                        o7l o7lVarO3 = o41.O(fk3Var2.a(l7lVar, ka3Var));
                        if (i6 == 32) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        Object objO11 = wceVar5.o0();
                        obj6 = obj13;
                        if (!z9 || objO11 == obj6) {
                            function3 = function1;
                            Object kp5Var4 = new kp5(function3, (byte) 28);
                            wceVar5.R0(kp5Var4);
                            obj10 = kp5Var4;
                        } else {
                            function3 = function1;
                            obj10 = objO11;
                        }
                        Function0 function7 = (Function0) obj10;
                        function2 = function3;
                        wce wceVar17 = wceVar5;
                        e3oVar.g(bpyVar2, function7, o7lVarO3, c39Var, null, null, null, null, null, null, null, false, wceVar17, 3072, 0, 4080);
                        wce wceVar18 = wceVar17;
                        wceVar18.w(false);
                        wceVar6 = wceVar18;
                    } else {
                        function2 = function1;
                        obj6 = r3;
                        wceVar5.F0(1407334733);
                        wceVar5.w(false);
                        wceVar6 = wceVar5;
                    }
                    if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                        wceVar6.F0(1407425842);
                        ss4 ss4Var = ss4.i;
                        cpy bpyVar3 = new bpy(R.string.hike_together_delete_confirm_title);
                        cpy bpyVar4 = new bpy(R.string.hike_together_delete_confirm_body);
                        bpy bpyVar5 = new bpy(R.string.delete);
                        if (i6 == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        Object objO12 = wceVar6.o0();
                        if (!z8 || objO12 == obj6) {
                            uhlVar3 = uhlVar2;
                            Object bq5Var = new bq5(function2, uhlVar3, (byte) 3);
                            wceVar6.R0(bq5Var);
                            obj7 = bq5Var;
                        } else {
                            uhlVar3 = uhlVar2;
                            obj7 = objO12;
                        }
                        tb60 tb60Var = new tb60(bpyVar5, (Function0) obj7);
                        bpy bpyVar6 = new bpy(R.string.keep);
                        objO1 = wceVar6.o0();
                        obj8 = objO1;
                        if (objO1 == obj6) {
                            Object dmfVar2 = new dmf(uhlVar3, (byte) 4);
                            wceVar6.R0(dmfVar2);
                            obj8 = dmfVar2;
                        }
                        tb60 tb60Var2 = new tb60(bpyVar6, (Function0) obj8);
                        objO2 = wceVar6.o0();
                        obj9 = objO2;
                        if (objO2 == obj6) {
                            Object dmfVar3 = new dmf(uhlVar3, (byte) 5);
                            wceVar6.R0(dmfVar3);
                            obj9 = dmfVar3;
                        }
                        wce wceVar19 = wceVar6;
                        ss4Var.a(bpyVar3, tb60Var, tb60Var2, null, null, bpyVar4, null, (Function0) obj9, null, null, wceVar19, 12582912, 0, 856);
                        wce wceVar20 = wceVar19;
                        wceVar20.w(false);
                        wceVar7 = wceVar20;
                    } else {
                        wceVar6.F0(1408169005);
                        wceVar6.w(false);
                        wceVar7 = wceVar6;
                    }
                    wceVar7.w(true);
                    wceVar = wceVar7;
                }
                b3 = b2;
                wceVar2 = wceVar8;
                jy9Var = jy9.t;
                float f6 = y29.E;
                z2 = b3;
                jy9Var.C(ut3.J0(l7lVar2, 0.0f, f3, 0.0f, f6, 5), null, 0.0f, wceVar2, 0, 6);
                boolean zIs24HourFormat2 = DateFormat.is24HourFormat((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
                String strW2 = p9q.w(localDate);
                String strX2 = p9q.x(ksfVar.d, localDate, ksfVar.e, zIs24HourFormat2);
                i3 = i11 & SyslogConstants.LOG_ALERT;
                if (i3 == 32) {
                    z3 = true;
                } else {
                    z3 = z2 ? 1 : 0;
                }
                Object objO13 = wceVar2.o0();
                obj = objO13;
                if (z3) {
                    Object fsfVar4 = new fsf(function1, (byte) 1);
                    wceVar2.R0(fsfVar4);
                    obj = fsfVar4;
                } else {
                    Object fsfVar5 = new fsf(function1, (byte) 1);
                    wceVar2.R0(fsfVar5);
                    obj = fsfVar5;
                }
                y(strW2, strX2, (Function0) obj, wceVar2, z2 ? 1 : 0);
                jy9Var.C(ut3.J0(l7lVar2, 0.0f, f6, 0.0f, f3, 5), null, 0.0f, wceVar2, 0, 6);
                str = ksfVar.f;
                if (str == null) {
                    wceVar2.F0(1579543101);
                    wceVar2.w(z2);
                    i4 = i3;
                    i5 = z2 ? 1 : 0;
                    l7lVar = l7lVar2;
                    wceVar3 = wceVar2;
                } else {
                    wceVar2.F0(1579543102);
                    v(R.string.hike_together_notes_label, wceVar2, z2 ? 1 : 0);
                    wce wceVar110 = wceVar2;
                    l7lVar = l7lVar2;
                    i4 = i3;
                    vlfVar.I(new apy(str), null, null, null, uiy.Size150, 0, 0, null, null, null, wceVar110, 24576, 0, 1006);
                    wce wceVar111 = wceVar110;
                    jy9Var.C(ut3.H0(l7lVar, 0.0f, f3, 1), null, 0.0f, wceVar111, 0, 6);
                    i5 = 0;
                    wceVar111.w(false);
                    wceVar3 = wceVar111;
                }
                v(R.string.hike_together_whos_going, wceVar3, i5);
                wceVar3.F0(882253248);
                while (r2.hasNext()) {
                    if (drfVar.d) {
                        i7 = i4;
                        i8 = 0;
                        wceVar3.F0(314130947);
                        wceVar3.w(false);
                        function0 = null;
                    } else {
                        i7 = i4;
                        i8 = 0;
                        wceVar3.F0(314130947);
                        wceVar3.w(false);
                        function0 = null;
                    }
                    o(drfVar, function0, wceVar3, i8);
                    i4 = i7;
                }
                i6 = i4;
                jwo.r(wceVar3, false, true, true);
                erfVar = erfVar2;
                if (erfVar == erf.Share) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z17 = !z10;
                if (i6 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Object objO14 = wceVar3.o0();
                obj2 = objO14;
                if (z5) {
                    Object kp5Var5 = new kp5(function1, (byte) 26);
                    wceVar3.R0(kp5Var5);
                    obj2 = kp5Var5;
                } else {
                    Object kp5Var6 = new kp5(function1, (byte) 26);
                    wceVar3.R0(kp5Var6);
                    obj2 = kp5Var6;
                }
                Function0 function8 = (Function0) obj2;
                if (i6 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Object objO15 = wceVar3.o0();
                obj3 = objO15;
                if (z6) {
                    Object kp5Var7 = new kp5(function1, (byte) 27);
                    wceVar3.R0(kp5Var7);
                    obj3 = kp5Var7;
                } else {
                    Object kp5Var8 = new kp5(function1, (byte) 27);
                    wceVar3.R0(kp5Var8);
                    obj3 = kp5Var8;
                }
                Function0 function9 = (Function0) obj3;
                objO0 = wceVar3.o0();
                if (objO0 == obj13) {
                    uhlVar = uhlVar4;
                    Object dmfVar4 = new dmf(uhlVar, (byte) 1);
                    wceVar3.R0(dmfVar4);
                    obj4 = dmfVar4;
                } else {
                    uhlVar = uhlVar4;
                    obj4 = objO0;
                }
                ka3 ka3Var3 = jy9.d;
                fk3Var = fk3.a;
                wce wceVar112 = wceVar3;
                uhlVar2 = uhlVar;
                m(z4, z17, function8, function9, (Function0) obj4, fk3Var.a(l7lVar, ka3Var3), wceVar112, 24576);
                wceVar4 = wceVar112;
                if (erfVar != null) {
                    erfVar = null;
                } else {
                    erfVar = null;
                }
                if (erfVar == null) {
                    wceVar4.F0(1406259807);
                    wceVar4.w(false);
                    dufVar = dufVar2;
                    fk3Var2 = fk3Var;
                    wceVar5 = wceVar4;
                } else {
                    wceVar4.F0(1406259808);
                    bpy bpyVar7 = new bpy(erfVar.getLabelRes());
                    boolean z18 = ksfVar.g;
                    boolean z19 = !z18;
                    o7l o7lVarE3 = phw.e(fk3Var.a(l7lVar, ka3Var), 1.0f);
                    mx8 mx8Var3 = zfx.a;
                    o7l o7lVarO4 = o41.O(yg8.n(o7lVarE3, py8.d.d(wceVar4), ejsVar));
                    zfx.b.getClass();
                    o7l o7lVarG1 = ut3.G0(o7lVarO4, y29.G, y29.D);
                    if (i6 == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zF = z7 | wceVar4.f(erfVar.ordinal());
                    Object objO16 = wceVar4.o0();
                    obj5 = objO16;
                    if (zF) {
                        Object y2eVar2 = new y2e(HttpConstants.CR, erfVar, function1);
                        wceVar4.R0(y2eVar2);
                        obj5 = y2eVar2;
                    } else {
                        Object y2eVar3 = new y2e(HttpConstants.CR, erfVar, function1);
                        wceVar4.R0(y2eVar3);
                        obj5 = y2eVar3;
                    }
                    fk3Var2 = fk3Var;
                    dufVar = dufVar2;
                    zvz.d(bpyVar7, (Function0) obj5, true, o7lVarG1, null, null, z19, z18, null, wceVar4, 384, 304);
                    wce wceVar113 = wceVar4;
                    Unit unit5 = Unit.a;
                    wceVar113.w(false);
                    wceVar5 = wceVar113;
                }
                if (dufVar instanceof buf) {
                    wceVar5.F0(1406988463);
                    e3o e3oVar2 = e3o.u;
                    cpy bpyVar8 = new bpy(((buf) dufVar).a);
                    c39 c39Var2 = c39.SHORT;
                    o7l o7lVarO5 = o41.O(fk3Var2.a(l7lVar, ka3Var));
                    if (i6 == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    Object objO17 = wceVar5.o0();
                    obj6 = obj13;
                    if (z9) {
                        function3 = function1;
                        Object kp5Var9 = new kp5(function3, (byte) 28);
                        wceVar5.R0(kp5Var9);
                        obj10 = kp5Var9;
                    } else {
                        function3 = function1;
                        Object kp5Var10 = new kp5(function3, (byte) 28);
                        wceVar5.R0(kp5Var10);
                        obj10 = kp5Var10;
                    }
                    Function0 function10 = (Function0) obj10;
                    function2 = function3;
                    wce wceVar114 = wceVar5;
                    e3oVar2.g(bpyVar8, function10, o7lVarO5, c39Var2, null, null, null, null, null, null, null, false, wceVar114, 3072, 0, 4080);
                    wce wceVar115 = wceVar114;
                    wceVar115.w(false);
                    wceVar6 = wceVar115;
                } else {
                    function2 = function1;
                    obj6 = r3;
                    wceVar5.F0(1407334733);
                    wceVar5.w(false);
                    wceVar6 = wceVar5;
                }
                if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                    wceVar6.F0(1407425842);
                    ss4 ss4Var2 = ss4.i;
                    cpy bpyVar9 = new bpy(R.string.hike_together_delete_confirm_title);
                    cpy bpyVar10 = new bpy(R.string.hike_together_delete_confirm_body);
                    bpy bpyVar11 = new bpy(R.string.delete);
                    if (i6 == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    Object objO18 = wceVar6.o0();
                    if (z8) {
                        uhlVar3 = uhlVar2;
                        Object bq5Var2 = new bq5(function2, uhlVar3, (byte) 3);
                        wceVar6.R0(bq5Var2);
                        obj7 = bq5Var2;
                    } else {
                        uhlVar3 = uhlVar2;
                        Object bq5Var3 = new bq5(function2, uhlVar3, (byte) 3);
                        wceVar6.R0(bq5Var3);
                        obj7 = bq5Var3;
                    }
                    tb60 tb60Var3 = new tb60(bpyVar11, (Function0) obj7);
                    bpy bpyVar12 = new bpy(R.string.keep);
                    objO1 = wceVar6.o0();
                    obj8 = objO1;
                    if (objO1 == obj6) {
                        Object dmfVar5 = new dmf(uhlVar3, (byte) 4);
                        wceVar6.R0(dmfVar5);
                        obj8 = dmfVar5;
                    }
                    tb60 tb60Var4 = new tb60(bpyVar12, (Function0) obj8);
                    objO2 = wceVar6.o0();
                    obj9 = objO2;
                    if (objO2 == obj6) {
                        Object dmfVar6 = new dmf(uhlVar3, (byte) 5);
                        wceVar6.R0(dmfVar6);
                        obj9 = dmfVar6;
                    }
                    wce wceVar116 = wceVar6;
                    ss4Var2.a(bpyVar9, tb60Var3, tb60Var4, null, null, bpyVar10, null, (Function0) obj9, null, null, wceVar116, 12582912, 0, 856);
                    wce wceVar21 = wceVar116;
                    wceVar21.w(false);
                    wceVar7 = wceVar21;
                } else {
                    wceVar6.F0(1408169005);
                    wceVar6.w(false);
                    wceVar7 = wceVar6;
                }
                wceVar7.w(true);
                wceVar = wceVar7;
            } else {
                z = false;
            }
            throw yjx.p(wceVar10, 882187770, z);
        }
        function2 = function1;
        wceVar9.w0();
        wceVar = wceVar9;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(ksfVar, function2, i2);
        }
    }

    public static final void q(lsf lsfVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        l7l l7lVar;
        ka3 ka3Var = jy9.g;
        lsfVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1071156391);
        int i3 = i2 | (wceVar.h(lsfVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zEquals = lsfVar.equals(jsf.a);
            l7l l7lVar2 = l7l.b;
            if (zEquals) {
                wceVar.F0(787212381);
                o7l o7lVarD = phw.d(l7lVar2, 1.0f);
                mok mokVarC = rj3.c(ka3Var, false);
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
                hct hctVar = hct.k;
                mx8 mx8Var = zfx.a;
                hctVar.g(0, 2, wceVar, null, l29.d);
                wceVar.w(true);
                wceVar.w(false);
                l7lVar = l7lVar2;
            } else if (lsfVar.equals(isf.a)) {
                wceVar.F0(787477834);
                o7l o7lVarD2 = phw.d(l7lVar2, 1.0f);
                mok mokVarC2 = rj3.c(ka3Var, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                bpy bpyVarF = cy3.f(wceVar, o7lVarF2, ik5.d, R.string.hike_together_invite_unavailable_title);
                bpy bpyVar = new bpy(R.string.hike_together_invite_unavailable_body);
                bpy bpyVar2 = new bpy(R.string.explore_trails);
                boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z || objO0 == qk5.a) {
                    objO0 = new kp5(function1, (byte) 25);
                    wceVar.R0(objO0);
                }
                l7lVar = l7lVar2;
                f6j.i(R.drawable.illustration_denali_butterfly_multiple, bpyVarF, bpyVar, bpyVar2, null, (Function0) objO0, null, 0.0f, wceVar, 0, 208);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                if (!(lsfVar instanceof ksf)) {
                    throw yjx.p(wceVar, 1410865989, false);
                }
                wceVar.F0(788088348);
                p((ksf) lsfVar, function1, wceVar, i3 & 1022);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(lsfVar, function1, o7lVar2, i2, (byte) 7);
        }
    }

    public static final void r(pph pphVar, Function0 function0, rk5 rk5Var, int i2) {
        pphVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(854500504);
        int i3 = (wceVar.h(pphVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        byte b2 = 0;
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Unit unit = Unit.a;
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (objO1 == pk5Var) {
                objO1 = new fph(uhlVar, continuation, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.getClass();
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new c2f((Object) function0, (Object) uhlVar, continuation, (byte) 22);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, bool, (Function2) objO2);
            Object objO3 = wceVar.o0();
            byte b4 = 6;
            if (objO3 == pk5Var) {
                objO3 = new dmf(uhlVar, b4);
                wceVar.R0(objO3);
            }
            o81.b(null, (Function0) objO3, new fwq(b4, b2), szr.K(1900945301, wceVar, new voh(uhlVar, pphVar)), wceVar, 28032);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new eph(pphVar, function0, i2, b3);
        }
    }

    public static final void s(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1747555014);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jy9 jy9Var = jy9.t;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.D(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, 0.0f, wceVar, 0, 6);
            vlf vlfVar = vlf.u;
            o7l o7lVarH0 = ut3.H0(l7l.b, 12.0f, 0.0f, 2);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new y92((byte) 7);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarH0, false, (Function1) objO0);
            String lowerCase = uq50.d0(wceVar, R.string.or_label).toLowerCase(Locale.ROOT);
            apy apyVarG = yjx.g(lowerCase, lowerCase);
            tiy tiyVar = tiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.C(apyVarG, tiyVar, o7lVarC, null, new uhy(3), o29.d, 0, 0, null, wceVar, 48, 0, 968);
            wceVar = wceVar;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.D(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, 0.0f, wceVar, 0, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 8);
        }
    }

    public static final void t(int i2, rk5 rk5Var, Function0 function0, Function0 function1, boolean z) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(465917735);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.F;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar, R.string.overflow_menu_button_content_description);
            String strD1 = uq50.d0(wceVar, R.string.overflow_menu_button_on_click_label);
            y7g y7gVar = y7g.b;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new dmf(uhlVar, (byte) 2);
                wceVar.R0(objO1);
            }
            vlfVar.x(fx8Var, strD0, strD1, null, z, a8gVar, null, y7gVar, (Function0) objO1, wceVar, ((i3 << 12) & 57344) | 113442816, 72);
            wceVar = wceVar;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new dmf(uhlVar, (byte) 3);
                wceVar.R0(objO2);
            }
            k71.a(zBooleanValue, (Function0) objO2, yg8.n(l7lVar, py8.d.d(wceVar), bb20.k), 0L, null, null, szr.K(1855714574, wceVar, new s9f(function0, function1, uhlVar, (byte) 1)), wceVar, 1572912, 56);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rz5(z, function0, function1, i2, (byte) 1);
        }
    }

    public static final void u(ke8 ke8Var, cso csoVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1978912861);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(ke8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(csoVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            o7lVar2 = o7lVar;
            i3 |= wceVar.h(o7lVar2) ? 2048 : 1024;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            ofj ofjVar = al6.h;
            boolean z = ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new yb8((Object) ke8Var, (Object) function1, (byte) 17);
                wceVar.R0(objO0);
            }
            p45.f(o7lVar2, null, csoVar, ofjVar, null, null, false, null, (Function1) objO0, wceVar, ((i3 >> 9) & 14) | 24576 | ((i3 << 3) & 896), 490);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee(ke8Var, csoVar, function1, o7lVar, i2, HttpConstants.CR);
        }
    }

    public static final void v(int i2, rk5 rk5Var, int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-64198403);
        int i4 = (wceVar.f(i2) ? 4 : 2) | i3;
        if (wceVar.t0(i4 & 1, (i4 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(i2);
            viy viyVar = viy.Size150;
            zfx.b.getClass();
            vlfVar.J(bpyVar, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.C, 7), null, null, viyVar, 0, 0, null, null, null, wceVar, 24576, 1004);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i2, i3, (byte) 4);
        }
    }

    public static final void w(float f2, int i2, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1257416768);
        int i3 = (wceVar.e(f2) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarB0 = ln1.b0(o7lVar, 0.0f, 0.0f, f2, 0.0f, 0L, null, 524283);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = xx.i;
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB0);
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
            cd2.e(4.0f, pwt.b(y29.m), null, wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h90(f2, o7lVar, i2, (byte) 3);
        }
    }

    public static final void x(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1170413287);
        byte b2 = 25;
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            ia3 ia3Var = jy9.p;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, true, new b31(b2));
            o7l o7lVarF0 = ut3.F0(yg8.n(hzg.i(phw.e(l7l.b, 1.0f), pwt.b(y29.l)), ry8.d.d(wceVar), bb20.k), y29.G);
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 48);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.I, null, null, m8g.Small, null, wceVar, 3120, 20);
            vlf.u.I(new bpy(R.string.hike_together_trail_unavailable), null, null, null, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i2, (byte) 25);
        }
    }

    public static final void y(String str, String str2, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-911043048);
        int i3 = (wceVar.h(str) ? 4 : 2) | i2 | (wceVar.h(str2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            c5q.g(phw.e(l7l.b, 1.0f), al6.h, null, jy9.m, 0, 0, szr.K(-421977581, wceVar, new pk(function0, str, str2, (byte) 26)), wceVar, 1575990, 52);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(str, str2, function0, i2, (byte) 8);
        }
    }

    public static final or1 z(vmh vmhVar) {
        q210 q210Var;
        sc20 sc20VarB;
        q210 q210Var2;
        vmhVar.getClass();
        if (vmhVar.g0() instanceof zad) {
            or1 or1VarZ = z(bb20.h0(vmhVar));
            or1 or1VarZ2 = z(bb20.O0(vmhVar));
            return new or1(c8j.T(isg.A(bb20.h0((vmh) or1VarZ.a), bb20.O0((vmh) or1VarZ2.a)), vmhVar), c8j.T(isg.A(bb20.h0((vmh) or1VarZ.b), bb20.O0((vmh) or1VarZ2.b)), vmhVar));
        }
        y210 y210VarC0 = vmhVar.c0();
        if (vmhVar.c0() instanceof y84) {
            y210VarC0.getClass();
            c410 c410VarN = ((y84) y210VarC0).n();
            vmh vmhVarB = c410VarN.b();
            vmhVarB.getClass();
            vmh vmhVarI = t410.i(vmhVarB, vmhVar.d0());
            int i2 = w84.a[c410VarN.a().ordinal()];
            if (i2 == 2) {
                return new or1(vmhVarI, z7j.I(vmhVar).p());
            }
            if (i2 == 3) {
                return new or1(t410.i(z7j.I(vmhVar).o(), vmhVar.d0()), vmhVarI);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + c410VarN);
        }
        if (vmhVar.R().isEmpty() || vmhVar.R().size() != y210VarC0.getParameters().size()) {
            return new or1(vmhVar, vmhVar);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listR = vmhVar.R();
        List parameters = y210VarC0.getParameters();
        parameters.getClass();
        Iterator it = CollectionsKt.U0(listR, parameters).iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        q210Var = (q210) it2.next();
                        q210Var.getClass();
                    } while (xmh.a.b(q210Var.b, q210Var.c));
                } else {
                    z = false;
                    break;
                }
                return new or1(z ? z7j.I(vmhVar).o() : N(vmhVar, arrayList), N(vmhVar, arrayList2));
            }
            Pair pair = (Pair) it.next();
            c410 c410Var = (c410) pair.b;
            t310 t310Var = (t310) pair.c;
            t310Var.getClass();
            sc20 sc20VarS = t310Var.s();
            if (sc20VarS == null) {
                m410.a(35);
                throw null;
            }
            if (c410Var == null) {
                m410.a(36);
                throw null;
            }
            m410 m410Var = m410.b;
            if (c410Var.c()) {
                sc20VarB = sc20.OUT_VARIANCE;
                if (sc20VarB == null) {
                    m410.a(37);
                    throw null;
                }
            } else {
                sc20VarB = m410.b(sc20VarS, c410Var.a());
            }
            int i3 = w84.a[sc20VarB.ordinal()];
            if (i3 == 1) {
                vmh vmhVarB2 = c410Var.b();
                vmhVarB2.getClass();
                vmh vmhVarB3 = c410Var.b();
                vmhVarB3.getClass();
                q210Var2 = new q210(t310Var, vmhVarB2, vmhVarB3);
            } else if (i3 == 2) {
                vmh vmhVarB4 = c410Var.b();
                vmhVarB4.getClass();
                int i4 = y69.a;
                z9l z9lVarC = w69.c(t310Var);
                z9lVarC.getClass();
                vcw vcwVarP = z9lVarC.d().p();
                vcwVarP.getClass();
                q210Var2 = new q210(t310Var, vmhVarB4, vcwVarP);
            } else {
                if (i3 != 3) {
                    k530.a();
                    return null;
                }
                int i5 = y69.a;
                z9l z9lVarC2 = w69.c(t310Var);
                z9lVarC2.getClass();
                vcw vcwVarO = z9lVarC2.d().o();
                vmh vmhVarB5 = c410Var.b();
                vmhVarB5.getClass();
                q210Var2 = new q210(t310Var, vcwVarO, vmhVarB5);
            }
            if (c410Var.c()) {
                arrayList.add(q210Var2);
                arrayList2.add(q210Var2);
            } else {
                or1 or1VarZ3 = z(q210Var2.b);
                vmh vmhVar2 = (vmh) or1VarZ3.a;
                vmh vmhVar3 = (vmh) or1VarZ3.b;
                or1 or1VarZ4 = z(q210Var2.c);
                vmh vmhVar4 = (vmh) or1VarZ4.a;
                vmh vmhVar5 = (vmh) or1VarZ4.b;
                t310 t310Var2 = q210Var2.a;
                q210 q210Var3 = new q210(t310Var2, vmhVar3, vmhVar4);
                q210 q210Var4 = new q210(t310Var2, vmhVar2, vmhVar5);
                arrayList.add(q210Var3);
                arrayList2.add(q210Var4);
            }
        }
    }
}
