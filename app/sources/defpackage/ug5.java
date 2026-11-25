package defpackage;

import androidx.datastore.core.CorruptionException;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceLevelJsonDeserializer;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceLevelJsonSerializer;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.components.ComponentRegistrar;
import com.google.gson.GsonBuilder;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.utils.PolylineUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ug5 implements pox, jvv, f3s, nyq, ap6, wmh {
    public ug5(fcj fcjVar, y9a y9aVar) {
        y9aVar.getClass();
        String str = fcj.d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    public static ArrayList d(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((aor) obj) != aor.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((aor) it.next()).toString());
        }
        return arrayList2;
    }

    public static byte[] f(List list) {
        list.getClass();
        fm3 fm3Var = new fm3();
        for (String str : d(list)) {
            fm3Var.H(str.length());
            fm3Var.Y(str);
        }
        return fm3Var.m(fm3Var.c);
    }

    public static r3c g(ug5 ug5Var, r3c r3cVar, final boolean z, final boolean z2, final boolean z3, final boolean z4, int i) {
        if ((i & 2) != 0) {
            z = r3cVar.n.k();
        }
        if ((i & 4) != 0) {
            z2 = r3cVar.n.f();
        }
        if ((i & 16) != 0) {
            z4 = r3cVar.n.j();
        }
        ug5Var.getClass();
        r3cVar.getClass();
        return r3cVar.n(new Function1() { // from class: s3c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                rvb rvbVar = (rvb) obj;
                rvbVar.getClass();
                return rvb.a(rvbVar, z, z2, z3, z4, false, 16);
            }
        });
    }

    public static tuv h(qyx qyxVar) {
        return new tuv(System.currentTimeMillis() + CoreConstants.MILLIS_IN_ONE_HOUR, new h4d(8), new ruv(true, false, false), 10.0d, 1.2d, 60);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v11 */
    public static an5 i(vcw vcwVar, z5 z5Var, int i, x210 x210Var, boolean z, boolean z2) {
        y210 y210VarC0;
        Boolean bool;
        kz2 kz2Var;
        Object objK;
        boolean zF0 = x2j.f0(x210Var);
        ?? r4 = 0;
        boolean z3 = (z2 && z) ? false : true;
        Object obj = null;
        if (!zF0 && vcwVar.R().isEmpty()) {
            return new an5(null, 1, false);
        }
        do4 do4VarC = vcwVar.c0().C();
        if (do4VarC == null) {
            return new an5(null, 1, false);
        }
        c7h c7hVar = (c7h) z5Var.invoke(Integer.valueOf(i));
        x9l x9lVarB = h310.b(do4VarC, c7hVar, x210Var);
        Boolean boolD = h310.d(c7hVar, x210Var);
        if (x9lVarB == null || (y210VarC0 = x9lVarB.f()) == null) {
            y210VarC0 = vcwVar.c0();
        }
        int iB = i + 1;
        List listR = vcwVar.R();
        List parameters = y210VarC0.getParameters();
        parameters.getClass();
        List list = parameters;
        Iterator it = listR.iterator();
        Iterator it2 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(jz4.q(10, listR), jz4.q(10, list)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            t310 t310Var = (t310) it2.next();
            c410 c410Var = (c410) next;
            byte b = 5;
            if (z3) {
                bool = boolD;
                if (!c410Var.c()) {
                    kz2Var = j(c410Var.b().g0(), z5Var, iB, z2);
                } else if (((c7h) z5Var.invoke(Integer.valueOf(iB))).b() == uen.FORCE_FLEXIBILITY) {
                    od10 od10VarG0 = c410Var.b().g0();
                    kz2Var = new kz2((Object) isg.A(bb20.h0(od10VarG0).h0(r4), bb20.O0(od10VarG0).h0(true)), 1, (byte) 5);
                } else {
                    kz2Var = new kz2((Object) null, 1, b);
                }
            } else {
                bool = boolD;
                kz2Var = new kz2(obj, (int) r4, b);
            }
            iB += kz2Var.b();
            if (kz2Var.g() != null) {
                vmh vmhVarG = kz2Var.g();
                sc20 sc20VarA = c410Var.a();
                sc20VarA.getClass();
                objK = z7j.B(vmhVarG, sc20VarA, t310Var);
            } else if (x9lVarB == null || c410Var.c()) {
                objK = x9lVarB != null ? t410.k(t310Var) : null;
            } else {
                vmh vmhVarB = c410Var.b();
                vmhVarB.getClass();
                sc20 sc20VarA2 = c410Var.a();
                sc20VarA2.getClass();
                objK = z7j.B(vmhVarB, sc20VarA2, t310Var);
            }
            arrayList.add(objK);
            boolD = bool;
            r4 = 0;
            obj = null;
        }
        Boolean bool2 = boolD;
        int i2 = iB - i;
        if (x9lVarB == null && bool2 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((c410) it3.next()) == null);
            }
            return new an5(null, i2, false);
        }
        zg1 annotations = vcwVar.getAnnotations();
        bh1 bh1Var = h310.b;
        if (x9lVarB == null) {
            bh1Var = null;
        }
        t210 t210VarY = q2j.Y(h310.a(w52.v(new zg1[]{annotations, bh1Var, bool2 != null ? h310.e() : null})));
        List listR2 = vcwVar.R();
        Iterator it4 = arrayList.iterator();
        Iterator it5 = listR2.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(jz4.q(10, arrayList), jz4.q(10, listR2)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            c410 c410Var2 = (c410) it5.next();
            c410 c410Var3 = (c410) next2;
            if (c410Var3 != null) {
                c410Var2 = c410Var3;
            }
            arrayList2.add(c410Var2);
        }
        vcw vcwVarZ = isg.Z(t210VarY, y210VarC0, arrayList2, bool2 != null ? bool2.booleanValue() : vcwVar.d0());
        if (c7hVar.a()) {
            vcwVarZ = new y6n(vcwVarZ);
        }
        return new an5(vcwVarZ, i2, bool2 != null && c7hVar.c());
    }

    public static kz2 j(od10 od10Var, z5 z5Var, int i, boolean z) {
        vmh vmhVarC;
        byte b = 5;
        Object objR0 = null;
        if (hzg.D(od10Var)) {
            return new kz2(objR0, 1, b);
        }
        if (!(od10Var instanceof zad)) {
            if (od10Var instanceof vcw) {
                an5 an5VarI = i((vcw) od10Var, z5Var, i, x210.INFLEXIBLE, false, z);
                return new kz2(an5VarI.a() ? c8j.r0(od10Var, an5VarI.c()) : an5VarI.c(), an5VarI.b(), b);
            }
            k530.a();
            return null;
        }
        boolean z2 = od10Var instanceof rzr;
        zad zadVar = (zad) od10Var;
        vcw vcwVar = zadVar.d;
        vcw vcwVar2 = zadVar.c;
        an5 an5VarI2 = i(vcwVar2, z5Var, i, x210.FLEXIBLE_LOWER, z2, z);
        an5 an5VarI3 = i(zadVar.d, z5Var, i, x210.FLEXIBLE_UPPER, z2, z);
        if (an5VarI2.c() != null || an5VarI3.c() != null) {
            if (an5VarI2.a() || an5VarI3.a()) {
                vcw vcwVarC = an5VarI3.c();
                if (vcwVarC != null) {
                    vcw vcwVarC2 = an5VarI2.c();
                    if (vcwVarC2 == null) {
                        vcwVarC2 = vcwVarC;
                    }
                    vmhVarC = isg.A(vcwVarC2, vcwVarC);
                } else {
                    vmhVarC = an5VarI2.c();
                    vmhVarC.getClass();
                }
                objR0 = c8j.r0(od10Var, vmhVarC);
            } else if (z2) {
                vcw vcwVarC3 = an5VarI2.c();
                if (vcwVarC3 == null) {
                    vcwVarC3 = vcwVar2;
                }
                vcw vcwVarC4 = an5VarI3.c();
                if (vcwVarC4 != null) {
                    vcwVar = vcwVarC4;
                }
                objR0 = new rzr(vcwVarC3, vcwVar);
            } else {
                vcw vcwVarC5 = an5VarI2.c();
                if (vcwVarC5 == null) {
                    vcwVarC5 = vcwVar2;
                }
                vcw vcwVarC6 = an5VarI3.c();
                if (vcwVarC6 != null) {
                    vcwVar = vcwVarC6;
                }
                objR0 = isg.A(vcwVarC5, vcwVar);
            }
        }
        return new kz2(objR0, an5VarI2.b(), b);
    }

    public static GsonBuilder m() {
        GsonBuilder gsonBuilderRegisterTypeAdapter = new GsonBuilder().addSerializationExclusionStrategy(new juj()).registerTypeAdapter(a.class, new PrivacyPreferenceLevelJsonDeserializer()).registerTypeAdapter(a.class, new PrivacyPreferenceLevelJsonSerializer());
        gsonBuilderRegisterTypeAdapter.getClass();
        return gsonBuilderRegisterTypeAdapter;
    }

    public static LineString n(fdk fdkVar) {
        MultiLineString multiLineStringT;
        List<List<Point>> listCoordinates;
        fdkVar.getClass();
        b40 b40VarD = fdkVar.d();
        if (b40VarD.getRoutes().isEmpty()) {
            multiLineStringT = !b40VarD.getTracks().isEmpty() ? s7j.T(b40VarD) : null;
        } else {
            multiLineStringT = s7j.S(b40VarD);
        }
        ArrayList arrayListR = (multiLineStringT == null || (listCoordinates = multiLineStringT.coordinates()) == null) ? null : jz4.r(listCoordinates);
        if (arrayListR == null || arrayListR.size() <= 1) {
            return null;
        }
        return LineString.fromLngLats(PolylineUtils.simplify(arrayListR, 5.0E-5d));
    }

    public static boolean o() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static void p(ohj ohjVar, String str, String str2) {
        ohjVar.getClass();
        str.getClass();
        r(ohjVar, str, str2);
    }

    public static void q(ohj ohjVar, String str, String str2, Object... objArr) {
        ohjVar.getClass();
        synchronized (y8c.b) {
        }
    }

    public static void r(ohj ohjVar, String str, String str2) {
        ohjVar.getClass();
        str.getClass();
        synchronized (y8c.b) {
        }
    }

    public static r3c u(r3c r3cVar) {
        r3cVar.getClass();
        return r3c.m(r3cVar, null, null, null, null, false, null, null, false, false, y9a.b, null, null, null, false, false, null, false, false, false, null, null, null, null, 33553919);
    }

    public static r3c v(r3c r3cVar, iap iapVar) {
        r3cVar.getClass();
        return r3c.m(r3cVar, null, null, null, null, false, null, null, false, false, null, null, iapVar, null, false, false, null, false, false, false, null, null, null, null, 33552383);
    }

    public static r3c w(r3c r3cVar, boolean z) {
        r3cVar.getClass();
        return r3c.m(r3cVar, null, null, null, null, z, null, null, false, false, null, null, null, null, false, false, null, false, false, false, null, null, null, null, 33554415);
    }

    public static r3c x(r3c r3cVar, boolean z) {
        r3cVar.getClass();
        return r3c.m(r3cVar, null, null, null, null, false, msw.a(r3cVar.g, false, null, null, z, 7), null, false, false, null, null, null, null, false, false, null, false, false, false, null, null, null, null, 33554399);
    }

    @Override // defpackage.wmh
    public boolean a(y210 y210Var, y210 y210Var2) {
        return y210Var.equals(y210Var2);
    }

    @Override // defpackage.jvv
    public tuv b(qyx qyxVar, JSONObject jSONObject) {
        return h(qyxVar);
    }

    public float e(float f, float f2) {
        return 1.0f;
    }

    @Override // defpackage.f3s
    public vmh getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        return Tasks.d(Boolean.TRUE);
    }

    public synchronized rt60 l() {
        rt60 rt60Var;
        try {
            if (rt60.l == null) {
                g7 g7VarJ = g7.j(y8c.a());
                z6 z6Var = new z6((byte) 3);
                g7VarJ.getClass();
                rt60 rt60Var2 = new rt60();
                rt60Var2.b = g7VarJ;
                rt60Var2.c = z6Var;
                rt60.l = rt60Var2;
            }
            rt60Var = rt60.l;
            if (rt60Var == null) {
                Intrinsics.l("instance");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return rt60Var;
    }

    public List s(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (yf5 yf5Var : componentRegistrar.getComponents()) {
            String str = yf5Var.a;
            if (str != null) {
                tg5 tg5Var = new tg5(str, yf5Var, (byte) 0);
                Set set = yf5Var.b;
                Set set2 = yf5Var.c;
                byte b = yf5Var.d;
                boolean z = yf5Var.e;
                yf5Var = new yf5(str, set, set2, b, z ? 1 : 0, tg5Var, yf5Var.g);
            }
            arrayList.add(yf5Var);
        }
        return arrayList;
    }

    public synchronized void t(String str) {
        str.getClass();
        y8c y8cVar = y8c.a;
        y8c.h(ohj.INCLUDE_ACCESS_TOKENS);
        synchronized (this) {
            ahj.e.put(str, "ACCESS_TOKEN_REMOVED");
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        return true;
    }

    @Override // defpackage.ap6
    public Object c(CorruptionException corruptionException) throws CorruptionException {
        throw corruptionException;
    }
}
