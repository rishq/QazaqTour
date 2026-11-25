package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.shared.poi.ui.PoiSelectionSource$Navigator$DeepLink;
import com.facebook.AccessToken;
import com.facebook.Profile;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class rzi {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;
    public static final /* synthetic */ int c = 0;

    public static final LinkedHashMap A(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                next.getClass();
                String string = jSONObject.getString(next);
                string.getClass();
                linkedHashMap.put(next, string);
            }
            return linkedHashMap;
        } catch (JSONException e) {
            StringBuilder sbU = u.u("Error parsing JSON: ", str, " \n");
            sbU.append(e.getMessage());
            Log.e("Datadome", sbU.toString());
            return linkedHashMap;
        }
    }

    public static final void B(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        UndeliveredElementException undeliveredElementExceptionC = C(function1, obj, null);
        if (undeliveredElementExceptionC != null) {
            si3.E(coroutineContext, undeliveredElementExceptionC);
        }
    }

    public static final UndeliveredElementException C(Function1 function1, Object obj, UndeliveredElementException undeliveredElementException) {
        try {
            function1.invoke(obj);
            return undeliveredElementException;
        } catch (Throwable th) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == th) {
                return new UndeliveredElementException(rr4.j(obj, "Exception in undelivered element handler for "), th);
            }
            lza.a(undeliveredElementException, th);
            return undeliveredElementException;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[RETURN] */
    public static final int E(ufu ufuVar, String str) {
        ufuVar.getClass();
        int columnCount = ufuVar.getColumnCount();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(ufuVar.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String strD = fbu.d('`', "`", str);
        int columnCount2 = ufuVar.getColumnCount();
        while (i < columnCount2) {
            if (strD.equals(ufuVar.getColumnName(i))) {
                if (i >= 0) {
                    return i;
                }
                return -1;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return i;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static String F(q4e q4eVar, int i) {
        String strB;
        boolean z = (i & 1) != 0;
        boolean z2 = (i & 2) != 0;
        q4eVar.getClass();
        StringBuilder sb = new StringBuilder();
        if (z2) {
            if (q4eVar instanceof n96) {
                strB = "<init>";
            } else {
                strB = ((fh8) q4eVar).getName().b();
                strB.getClass();
            }
            sb.append(strB);
        }
        sb.append("(");
        e3s e3sVarE = q4eVar.E();
        if (e3sVarE != null) {
            vmh type = ((awh) e3sVarE).getType();
            type.getClass();
            sb.append(P(type));
        }
        Iterator it = q4eVar.x().iterator();
        while (it.hasNext()) {
            vmh type2 = ((lc20) it.next()).getType();
            type2.getClass();
            sb.append(P(type2));
        }
        sb.append(")");
        if (z) {
            if (q4eVar instanceof n96) {
                sb.append("V");
            } else {
                vmh returnType = q4eVar.getReturnType();
                returnType.getClass();
                ckl cklVar = zkh.e;
                if (zkh.E(returnType, j2x.d)) {
                    vmh returnType2 = q4eVar.getReturnType();
                    returnType2.getClass();
                    if (!t410.e(returnType2) && !(q4eVar instanceof hkr)) {
                        sb.append("V");
                    }
                }
                vmh returnType3 = q4eVar.getReturnType();
                returnType3.getClass();
                sb.append(P(returnType3));
            }
        }
        return sb.toString();
    }

    public static final String G(cw3 cw3Var) {
        if (!w69.n(cw3Var)) {
            eh8 eh8VarH = cw3Var.h();
            x9l x9lVar = eh8VarH instanceof x9l ? (x9l) eh8VarH : null;
            if (x9lVar != null && !x9lVar.getName().c) {
                cw3 cw3VarA = cw3Var.q0();
                gcw gcwVar = cw3VarA instanceof gcw ? (gcw) cw3VarA : null;
                if (gcwVar != null) {
                    String strF = F(gcwVar, 3);
                    String str = v6h.a;
                    jn4 jn4VarG = v6h.g(y69.g(x9lVar).a);
                    return d6e.e(CoreConstants.DOT, jn4VarG != null ? wbh.b(jn4VarG) : b0f.h(x9lVar, e0t.w), strF);
                }
            }
        }
        return null;
    }

    public static boolean H(Object obj, Set set) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static void I() {
        Date date = AccessToken.m;
        AccessToken accessTokenW = hzg.w();
        if (accessTokenW == null) {
            return;
        }
        if (!hzg.A()) {
            rt60.k.l().H(null, true);
        } else {
            bb20.O(new pv5(), accessTokenW.f);
        }
    }

    public static iuv J(Set set, oyq oyqVar) {
        if (set instanceof SortedSet) {
            Collection collection = (SortedSet) set;
            if (!(collection instanceof iuv)) {
                return new juv(collection, oyqVar);
            }
            iuv iuvVar = (iuv) collection;
            return new juv((SortedSet) iuvVar.b, new pyq(Arrays.asList(iuvVar.c, oyqVar)));
        }
        if (set instanceof iuv) {
            iuv iuvVar2 = (iuv) set;
            return new iuv((Set) iuvVar2.b, new pyq(Arrays.asList(iuvVar2.c, oyqVar)));
        }
        set.getClass();
        return new iuv(set, oyqVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean K(q4e q4eVar) {
        q4e q4eVarA;
        if (!Intrinsics.f(((fh8) q4eVar).getName().b(), "remove") || q4eVar.x().size() != 1 || (y69.j(q4eVar).h() instanceof kxh) || zkh.A(q4eVar)) {
            return false;
        }
        List listX = q4eVar.q0().x();
        listX.getClass();
        vmh type = ((lc20) CollectionsKt.x0(listX)).getType();
        type.getClass();
        udh udhVarP = P(type);
        tdh tdhVar = udhVarP instanceof tdh ? (tdh) udhVarP : null;
        if ((tdhVar != null ? tdhVar.i : null) != vch.INT || (q4eVarA = dp3.a(q4eVar)) == null) {
            return false;
        }
        List listX2 = q4eVarA.q0().x();
        listX2.getClass();
        vmh type2 = ((lc20) CollectionsKt.x0(listX2)).getType();
        type2.getClass();
        udh udhVarP2 = P(type2);
        eh8 eh8VarH = q4eVarA.h();
        eh8VarH.getClass();
        fvd fvdVarF = w69.f(eh8VarH);
        fvdVarF.getClass();
        return fvdVarF.equals(j2x.K.a) && (udhVarP2 instanceof sdh) && Intrinsics.f(((sdh) udhVarP2).i, "java/lang/Object");
    }

    public static Collection L(kuk kukVar, g69 g69Var, int i) {
        if ((i & 1) != 0) {
            g69Var = g69.m;
        }
        kuk.a.getClass();
        return kukVar.e(g69Var, x4h.y);
    }

    public static Profile M() {
        return (Profile) rt60.k.l().d;
    }

    public static int N(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static huv O(Set set, cgg cggVar) {
        ln1.B(set, "set1");
        ln1.B(cggVar, "set2");
        return new huv(set, cggVar, (byte) 0);
    }

    public static final udh P(vmh vmhVar) {
        vmhVar.getClass();
        return (udh) b0f.C(vmhVar, r310.i, th5.e);
    }

    public static HashSet Q(Object... objArr) {
        HashSet hashSetR = R(objArr.length);
        Collections.addAll(hashSetR, objArr);
        return hashSetR;
    }

    public static HashSet R(int i) {
        int iCeil;
        if (i < 3) {
            szr.m(i, "expectedSize");
            iCeil = i + 1;
        } else {
            iCeil = i < 1073741824 ? (int) Math.ceil(((double) i) / 0.75d) : Integer.MAX_VALUE;
        }
        return new HashSet(iCeil);
    }

    public static NavigatorComposeFragment S(boolean z, boolean z2, boolean z3, Long l, PoiSelectionSource$Navigator$DeepLink poiSelectionSource$Navigator$DeepLink, qlo qloVar, String str) {
        NavigatorComposeFragment navigatorComposeFragment = new NavigatorComposeFragment();
        Bundle bundleX = ut3.X(new Pair("arg:extend_live_share", Boolean.valueOf(z)), new Pair("arg:auto_extend_live_share", Boolean.valueOf(z2)), new Pair("arg:show_live_share_sheet", Boolean.valueOf(z3)), new Pair("arg:poiId", l), new Pair("arg:poiSelectionSource", poiSelectionSource$Navigator$DeepLink), new Pair("TOOLTIP_ID", str));
        if (qloVar != null) {
            bundleX.putInt("arg:overlay_type", qloVar.ordinal());
        }
        navigatorComposeFragment.setArguments(bundleX);
        return navigatorComposeFragment;
    }

    public static final mm10 T(nnx nnxVar) {
        nnxVar.getClass();
        if (nnxVar != null) {
            if (nnxVar instanceof lnx) {
                return new mm10(chj.Z(nnxVar));
            }
            if (nnxVar instanceof mnx) {
                return null;
            }
        }
        k530.a();
        return null;
    }

    public static final o7l U(o7l o7lVar) {
        o7lVar.getClass();
        return jq6.n(1.44f, phw.g(phw.e(o7lVar, 1.0f), 270.0f), false);
    }

    public static final w1z V(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        uq4 uq4Var = (uq4) wceVar.n(lm5.e);
        boolean zH = wceVar.h(context) | wceVar.h(uq4Var);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new w1z(new kjy(uq4Var, context, (byte) 3));
            wceVar.R0(objO0);
        }
        return (w1z) objO0;
    }

    public static final q9q W(s9q s9qVar) {
        Double distanceTo = s9qVar.getDistanceTo();
        if (distanceTo == null) {
            k530.f("distanceTo is a required field");
            return null;
        }
        double dDoubleValue = distanceTo.doubleValue();
        Double latitude = s9qVar.getLatitude();
        if (latitude == null) {
            k530.f("latitude is a required field");
            return null;
        }
        double dDoubleValue2 = latitude.doubleValue();
        Double longitude = s9qVar.getLongitude();
        if (longitude == null) {
            k530.f("longitude is a required field");
            return null;
        }
        double dDoubleValue3 = longitude.doubleValue();
        x9q photo = s9qVar.getPhoto();
        if (photo != null) {
            return new q9q(dDoubleValue, dDoubleValue2, dDoubleValue3, t8q.a(photo));
        }
        k530.f("photo is a required field");
        return null;
    }

    public static final if0 X(qzi qziVar) {
        if (qziVar instanceof yyi) {
            return qziVar.b ? if0.FirstPartyProfileActivities : if0.ThirdPartyProfileActivities;
        }
        if (qziVar instanceof czi) {
            return vzd.E(qziVar.b);
        }
        if ((qziVar instanceof gzi) || (qziVar instanceof hzi) || (qziVar instanceof kzi) || (qziVar instanceof nzi) || (qziVar instanceof fzi) || (qziVar instanceof ozi) || (qziVar instanceof pzi)) {
            return if0.Unknown;
        }
        k530.a();
        return null;
    }

    public static final ArrayList Y(List list) {
        list.getClass();
        List<kb00> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (kb00 kb00VarA : list2) {
            if (kb00VarA.a) {
                if (kb00VarA instanceof ib00) {
                    kb00VarA = ib00.a((ib00) kb00VarA, false, false, 247);
                } else {
                    if (!(kb00VarA instanceof jb00)) {
                        k530.a();
                        return null;
                    }
                    kb00VarA = jb00.a((jb00) kb00VarA, false, false, 507);
                }
            }
            arrayList.add(kb00VarA);
        }
        return arrayList;
    }

    public static final vf1 Z(p5b p5bVar) {
        p5bVar.getClass();
        tf1 tf1Var = new tf1();
        String str = p5bVar.c;
        String str2 = p5bVar.a;
        String strConcat = str != null ? " - ".concat(str) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        if (p5bVar.f) {
            int iH = tf1Var.h(new nvw(0L, 0L, grd.k, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65531));
            try {
                tf1Var.e("Custom");
                Unit unit = Unit.a;
                tf1Var.g(iH);
                tf1Var.e(" - " + str2 + strConcat);
            } catch (Throwable th) {
                tf1Var.g(iH);
                throw th;
            }
        } else if (Intrinsics.f(str2, "Remote")) {
            int iH2 = tf1Var.h(new nvw(0L, 0L, grd.k, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65531));
            try {
                tf1Var.e(str2);
                Unit unit2 = Unit.a;
                tf1Var.g(iH2);
                tf1Var.e(strConcat);
            } catch (Throwable th2) {
                tf1Var.g(iH2);
                throw th2;
            }
        } else {
            tf1Var.e(str2);
            tf1Var.e(strConcat);
        }
        return tf1Var.i();
    }

    public static final void a(int i, rk5 rk5Var, tfg tfgVar, e1i e1iVar, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1913511185);
        int i2 = (wceVar.h(e1iVar) ? 4 : 2) | i | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            cso csoVarM = ut3.M(1, 0.0f, yg8.w(wceVar, R.dimen.space_200));
            boolean zJ = wceVar.j(context) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            byte b2 = 14;
            if (zJ || objO0 == qk5.a) {
                objO0 = new agm(tfgVar, context, b2);
                wceVar.R0(objO0);
            }
            p45.d(o7lVar, e1iVar, csoVarM, null, null, null, false, null, (Function1) objO0, wceVar, ((i2 >> 6) & 14) | ((i2 << 3) & SyslogConstants.LOG_ALERT), 504);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dge(e1iVar, tfgVar, o7lVar, i, (byte) 1);
        }
    }

    public static final ArrayList a0(List list, long j) {
        kb00 kb00VarA;
        list.getClass();
        List<kb00> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (kb00 kb00Var : list2) {
            if (kb00Var != null) {
                if (kb00Var instanceof jb00) {
                    jb00 jb00Var = (jb00) kb00Var;
                    kb00VarA = jb00.a(jb00Var, v30.b(jb00Var.d, j), false, 507);
                } else if (kb00Var instanceof ib00) {
                    ib00 ib00Var = (ib00) kb00Var;
                    kb00VarA = ib00.a(ib00Var, ib00Var.e.contains(new v30(j)), false, 247);
                }
                arrayList.add(kb00VarA);
            }
            k530.a();
            return null;
        }
        return arrayList;
    }

    public static final void b(g8 g8Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1343435448);
        int i2 = i | (wceVar.h(g8Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (g8Var != null) {
                if (g8Var instanceof e8) {
                    wceVar.F0(-1743683013);
                    dl5.m(function0, o7lVar, null, null, null, null, 0L, null, wceVar, (i2 >> 3) & 126, 252);
                    wceVar.w(false);
                } else if (g8Var instanceof f8) {
                    wceVar.F0(-1743677955);
                    dl5.t(function0, o7lVar, null, null, null, null, 0L, null, wceVar, (i2 >> 3) & 126, 252);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, -1743685234, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) g8Var, (Object) function0, (Object) o7lVar, i, (byte) 8);
        }
    }

    public static final void c(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(940744884);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        byte b2 = 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            d(o7lVar, wceVar, ((i2 << 3) & SyslogConstants.LOG_ALERT) | 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, b2);
        }
    }

    public static final void d(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1645741519);
        if ((i & 6) == 0) {
            i2 = (wceVar.e(20.0f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(1493323174, wceVar, new s3n(o7lVar, (byte) 5)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0168  */
    /* JADX WARN: Code duplicated, block: B:105:0x0176  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:98:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118  */
    public static final void e(final int i, o7l o7lVar, nwv nwvVar, float f, float f2, float f3, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        boolean zJ;
        int i6;
        int i7;
        float f4;
        int i8;
        float f5;
        float f6;
        boolean z;
        final o7l o7lVar3;
        final float f7;
        final float f8;
        final float f9;
        final nwv nwvVar2;
        f6s f6sVarE;
        o7l o7lVar4;
        int i9;
        float f10;
        float f11;
        float f12;
        int i10;
        nwv nwvVar3 = nwvVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-324942949);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                if ((i2 & 512) == 0) {
                    zJ = wceVar.h(nwvVar3);
                } else {
                    zJ = wceVar.j(nwvVar3);
                }
                if (zJ) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    f4 = f;
                    if (wceVar.e(f4)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        f5 = f2;
                        int i12 = wceVar.e(f5) ? 16384 : 8192;
                        i4 |= i12;
                    } else {
                        f5 = f2;
                    }
                    i4 |= i12;
                } else {
                    f5 = f2;
                }
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        f6 = f3;
                        if (wceVar.e(f6)) {
                            i10 = 131072;
                        }
                        i4 |= i10;
                    } else {
                        f6 = f3;
                    }
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    i4 |= i10;
                } else {
                    f6 = f3;
                }
                if ((74899 & i4) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    wceVar.y0();
                    if ((i2 & 1) != 0 || wceVar.R()) {
                        if (i11 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            nwvVar3 = lwv.b;
                        }
                        if (i7 != 0) {
                            f4 = 80.0f;
                        }
                        if ((i3 & 16) != 0) {
                            zfx.b.getClass();
                            i4 &= -57345;
                            f5 = y29.m;
                        }
                        if ((i3 & 32) != 0) {
                            zfx.b.getClass();
                            y29 y29Var = y29.a;
                            i9 = i4 & (-458753);
                            f10 = 3.0f;
                            f11 = f4;
                            f12 = f5;
                        } else {
                            i9 = i4;
                        }
                        wceVar.x();
                        owt owtVarB = pwt.b(f12);
                        mx8 mx8Var = zfx.a;
                        o7l o7lVarM = uq50.m(o7lVar4, f10, f29.d.d(wceVar), owtVarB);
                        zfx.b.getClass();
                        owt owtVarB2 = pwt.b(y29.l);
                        o7lVarM.getClass();
                        nwvVar3.getClass();
                        oo3.h(cn3.o0(i, wceVar, i9 & 14), null, hzg.i(phw.n(isg.X(o7lVarM, nwvVar3.a(), owtVarB2, false, 28), f11), owtVarB), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                        f9 = f10;
                        f8 = f12;
                        f7 = f11;
                        o7lVar3 = o7lVar4;
                    } else {
                        wceVar.w0();
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                        }
                        i9 = i4;
                        o7lVar4 = o7lVar2;
                    }
                    f11 = f4;
                    f12 = f5;
                    f10 = f6;
                    wceVar.x();
                    owt owtVarB3 = pwt.b(f12);
                    mx8 mx8Var2 = zfx.a;
                    o7l o7lVarM2 = uq50.m(o7lVar4, f10, f29.d.d(wceVar), owtVarB3);
                    zfx.b.getClass();
                    owt owtVarB4 = pwt.b(y29.l);
                    o7lVarM2.getClass();
                    nwvVar3.getClass();
                    oo3.h(cn3.o0(i, wceVar, i9 & 14), null, hzg.i(phw.n(isg.X(o7lVarM2, nwvVar3.a(), owtVarB4, false, 28), f11), owtVarB3), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                    f9 = f10;
                    f8 = f12;
                    f7 = f11;
                    o7lVar3 = o7lVar4;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f7 = f4;
                    f8 = f5;
                    f9 = f6;
                }
                nwvVar2 = nwvVar3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: zk10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            rzi.e(i, o7lVar3, nwvVar2, f7, f8, f9, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            f4 = f;
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    f5 = f2;
                    if (wceVar.e(f5)) {
                    }
                    i4 |= i12;
                } else {
                    f5 = f2;
                }
                i4 |= i12;
            } else {
                f5 = f2;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    f6 = f3;
                    if (wceVar.e(f6)) {
                        i10 = 131072;
                    }
                    i4 |= i10;
                } else {
                    f6 = f3;
                }
                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                i4 |= i10;
            } else {
                f6 = f3;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                wceVar.y0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        nwvVar3 = lwv.b;
                    }
                    if (i7 != 0) {
                        f4 = 80.0f;
                    }
                    if ((i3 & 16) != 0) {
                        zfx.b.getClass();
                        i4 &= -57345;
                        f5 = y29.m;
                    }
                    if ((i3 & 32) != 0) {
                        zfx.b.getClass();
                        y29 y29Var2 = y29.a;
                        i9 = i4 & (-458753);
                        f10 = 3.0f;
                        f11 = f4;
                        f12 = f5;
                    } else {
                        i9 = i4;
                        f11 = f4;
                        f12 = f5;
                        f10 = f6;
                    }
                } else {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        nwvVar3 = lwv.b;
                    }
                    if (i7 != 0) {
                        f4 = 80.0f;
                    }
                    if ((i3 & 16) != 0) {
                        zfx.b.getClass();
                        i4 &= -57345;
                        f5 = y29.m;
                    }
                    if ((i3 & 32) != 0) {
                        zfx.b.getClass();
                        y29 y29Var3 = y29.a;
                        i9 = i4 & (-458753);
                        f10 = 3.0f;
                        f11 = f4;
                        f12 = f5;
                    } else {
                        i9 = i4;
                        f11 = f4;
                        f12 = f5;
                        f10 = f6;
                    }
                }
                wceVar.x();
                owt owtVarB5 = pwt.b(f12);
                mx8 mx8Var3 = zfx.a;
                o7l o7lVarM3 = uq50.m(o7lVar4, f10, f29.d.d(wceVar), owtVarB5);
                zfx.b.getClass();
                owt owtVarB6 = pwt.b(y29.l);
                o7lVarM3.getClass();
                nwvVar3.getClass();
                oo3.h(cn3.o0(i, wceVar, i9 & 14), null, hzg.i(phw.n(isg.X(o7lVarM3, nwvVar3.a(), owtVarB6, false, 28), f11), owtVarB5), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                f9 = f10;
                f8 = f12;
                f7 = f11;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                f7 = f4;
                f8 = f5;
                f9 = f6;
            }
            nwvVar2 = nwvVar3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: zk10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rzi.e(i, o7lVar3, nwvVar2, f7, f8, f9, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            if ((i2 & 512) == 0) {
                zJ = wceVar.h(nwvVar3);
            } else {
                zJ = wceVar.j(nwvVar3);
            }
            if (zJ) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i4 |= i6;
        }
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                f4 = f;
                if (wceVar.e(f4)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    f5 = f2;
                    if (wceVar.e(f5)) {
                    }
                    i4 |= i12;
                } else {
                    f5 = f2;
                }
                i4 |= i12;
            } else {
                f5 = f2;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    f6 = f3;
                    if (wceVar.e(f6)) {
                        i10 = 131072;
                    }
                    i4 |= i10;
                } else {
                    f6 = f3;
                }
                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                i4 |= i10;
            } else {
                f6 = f3;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                wceVar.y0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        nwvVar3 = lwv.b;
                    }
                    if (i7 != 0) {
                        f4 = 80.0f;
                    }
                    if ((i3 & 16) != 0) {
                        zfx.b.getClass();
                        i4 &= -57345;
                        f5 = y29.m;
                    }
                    if ((i3 & 32) != 0) {
                        zfx.b.getClass();
                        y29 y29Var4 = y29.a;
                        i9 = i4 & (-458753);
                        f10 = 3.0f;
                        f11 = f4;
                        f12 = f5;
                    } else {
                        i9 = i4;
                        f11 = f4;
                        f12 = f5;
                        f10 = f6;
                    }
                } else {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        nwvVar3 = lwv.b;
                    }
                    if (i7 != 0) {
                        f4 = 80.0f;
                    }
                    if ((i3 & 16) != 0) {
                        zfx.b.getClass();
                        i4 &= -57345;
                        f5 = y29.m;
                    }
                    if ((i3 & 32) != 0) {
                        zfx.b.getClass();
                        y29 y29Var5 = y29.a;
                        i9 = i4 & (-458753);
                        f10 = 3.0f;
                        f11 = f4;
                        f12 = f5;
                    } else {
                        i9 = i4;
                        f11 = f4;
                        f12 = f5;
                        f10 = f6;
                    }
                }
                wceVar.x();
                owt owtVarB7 = pwt.b(f12);
                mx8 mx8Var4 = zfx.a;
                o7l o7lVarM4 = uq50.m(o7lVar4, f10, f29.d.d(wceVar), owtVarB7);
                zfx.b.getClass();
                owt owtVarB8 = pwt.b(y29.l);
                o7lVarM4.getClass();
                nwvVar3.getClass();
                oo3.h(cn3.o0(i, wceVar, i9 & 14), null, hzg.i(phw.n(isg.X(o7lVarM4, nwvVar3.a(), owtVarB8, false, 28), f11), owtVarB7), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                f9 = f10;
                f8 = f12;
                f7 = f11;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                f7 = f4;
                f8 = f5;
                f9 = f6;
            }
            nwvVar2 = nwvVar3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: zk10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rzi.e(i, o7lVar3, nwvVar2, f7, f8, f9, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        f4 = f;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                f5 = f2;
                if (wceVar.e(f5)) {
                }
                i4 |= i12;
            } else {
                f5 = f2;
            }
            i4 |= i12;
        } else {
            f5 = f2;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                f6 = f3;
                if (wceVar.e(f6)) {
                    i10 = 131072;
                }
                i4 |= i10;
            } else {
                f6 = f3;
            }
            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            i4 |= i10;
        } else {
            f6 = f3;
        }
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    nwvVar3 = lwv.b;
                }
                if (i7 != 0) {
                    f4 = 80.0f;
                }
                if ((i3 & 16) != 0) {
                    zfx.b.getClass();
                    i4 &= -57345;
                    f5 = y29.m;
                }
                if ((i3 & 32) != 0) {
                    zfx.b.getClass();
                    y29 y29Var6 = y29.a;
                    i9 = i4 & (-458753);
                    f10 = 3.0f;
                    f11 = f4;
                    f12 = f5;
                } else {
                    i9 = i4;
                    f11 = f4;
                    f12 = f5;
                    f10 = f6;
                }
            } else {
                if (i11 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    nwvVar3 = lwv.b;
                }
                if (i7 != 0) {
                    f4 = 80.0f;
                }
                if ((i3 & 16) != 0) {
                    zfx.b.getClass();
                    i4 &= -57345;
                    f5 = y29.m;
                }
                if ((i3 & 32) != 0) {
                    zfx.b.getClass();
                    y29 y29Var7 = y29.a;
                    i9 = i4 & (-458753);
                    f10 = 3.0f;
                    f11 = f4;
                    f12 = f5;
                } else {
                    i9 = i4;
                    f11 = f4;
                    f12 = f5;
                    f10 = f6;
                }
            }
            wceVar.x();
            owt owtVarB9 = pwt.b(f12);
            mx8 mx8Var5 = zfx.a;
            o7l o7lVarM5 = uq50.m(o7lVar4, f10, f29.d.d(wceVar), owtVarB9);
            zfx.b.getClass();
            owt owtVarB10 = pwt.b(y29.l);
            o7lVarM5.getClass();
            nwvVar3.getClass();
            oo3.h(cn3.o0(i, wceVar, i9 & 14), null, hzg.i(phw.n(isg.X(o7lVarM5, nwvVar3.a(), owtVarB10, false, 28), f11), owtVarB9), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
            f9 = f10;
            f8 = f12;
            f7 = f11;
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            f7 = f4;
            f8 = f5;
            f9 = f6;
        }
        nwvVar2 = nwvVar3;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: zk10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rzi.e(i, o7lVar3, nwvVar2, f7, f8, f9, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(309777568);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarU = U(o7lVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarU, vy8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            hct.k.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, (byte) 9);
        }
    }

    public static final void g(String str, m4g m4gVar, Function0 function0, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        String str2;
        int i2;
        Function0 function1;
        o7l o7lVar2;
        gh5 gh5Var2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(566710343);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (wceVar2.h(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(m4gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function1 = function0;
            i2 |= wceVar2.j(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i & 3072) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((i & 24576) == 0) {
            gh5Var2 = gh5Var;
            i2 |= wceVar2.j(gh5Var2) ? 16384 : 8192;
        } else {
            gh5Var2 = gh5Var;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            o7l o7lVarU = U(o7lVar2);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarU, vy8.d.d(wceVar2), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarN);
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
            x2t x2tVar = x2t.ResetAndPause;
            Function0 function2 = !((Boolean) uhlVar.getValue()).booleanValue() ? function1 : null;
            String strD0 = uq50.d0(wceVar2, R.string.activity_video_play_click_label);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new vyp(uhlVar, (byte) 12);
                wceVar2.R0(objO1);
            }
            Function0 function3 = (Function0) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new vyp(uhlVar, HttpConstants.CR);
                wceVar2.R0(objO2);
            }
            wg20.a(str2, gh5Var2, x2tVar, false, false, null, m4gVar, "application/x-mpegURL", function3, (Function0) objO2, null, null, function2, strD0, false, 0L, null, wceVar2, (i2 & 14) | 918577536 | ((i2 >> 9) & SyslogConstants.LOG_ALERT) | ((i2 << 15) & 3670016), 24576, 101416);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) str, (Object) m4gVar, function1, o7lVar2, (Object) gh5Var, i, (byte) 10);
        }
    }

    public static final void h(j8 j8Var, String str, Function0 function0, f5p f5pVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(91686815);
        int i2 = (wceVar2.h(j8Var) ? 4 : 2) | i | (wceVar2.h(str) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(f5pVar) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            yy4 yy4VarY = p510.Y(e1iVarA, wceVar2);
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            rtu.a(p45.X(o41.T(phw.d(l7l.b, 1.0f)), yy4VarY.f, null), null, szr.K(1744442852, wceVar2, new p0o(str, yy4VarY, f5pVar, (byte) 7)), null, null, null, 0, false, null, 0.0f, 0L, 0L, 0L, py8.d.d(wceVar2), 0L, szr.K(-658845347, wceVar2, new ggm(j8Var, e1iVarA, function0, (byte) 3)), wceVar, 384, 98298);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) j8Var, (Object) str, function0, (Object) f5pVar, i, (byte) 5);
        }
    }

    public static final void i(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        o7l o7lVar2;
        l7l l7lVar;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-326020737);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String strD0 = uq50.d0(wceVar, z ? R.string.notifications_icon_unread_description : R.string.notifications_icon_description);
            idu iduVarA = hdu.a(new j42(2.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar2);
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
                wceVar.F0(343376437);
                l7lVar = l7lVar2;
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 2.0f, 2.0f, 0.0f, 9);
                zfx.b.getClass();
                rj3.a(yg8.n(hzg.i(phw.n(o7lVarJ0, y29.C), pwt.a), bz8.d.d(wceVar), bb20.k), wceVar, 0);
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                wceVar.F0(343662815);
                wceVar.w(false);
            }
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar.x(ax8.m, strD0, strD0, null, false, a8g.SMALL, null, null, function0, wceVar, ((i2 << 21) & 234881024) | 196608, 216);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new moh(z, function0, o7lVar2, i, (byte) 2);
        }
    }

    public static final void j(b9 b9Var, String str, f5p f5pVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(650457279);
        int i2 = (wceVar2.j(b9Var) ? 4 : 2) | i | (wceVar2.h(str) ? 32 : 16) | (wceVar2.j(f5pVar) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            j8 j8Var = (j8) ut3.d0(b9Var.c.d, wceVar2, 0).getValue();
            boolean z = (i2 & 14) == 4 || wceVar2.j(b9Var);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hrm(0, b9Var, b9.class, "retry", "retry()V", 0, (byte) 29);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            h(j8Var, str, (Function0) ((dfh) objO0), f5pVar, wceVar, (i2 & SyslogConstants.LOG_ALERT) | ((i2 << 3) & 7168));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) b9Var, (Object) str, (Object) f5pVar, i, (byte) 6);
        }
    }

    public static final void k(String str, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        str.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1466821265);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2;
            egc egcVar = egc.w;
            f7w f7wVar = f7w.Expanded;
            egcVar.j(null, szr.K(1000062475, wceVar, new e4b(str, b2)), sjk.e(new Pair(f7wVar, new o6w(0.7f)), new Pair(f7w.Hidden, m6w.b)), true, f7wVar, null, null, null, null, null, function0, null, null, wceVar, 28208, (i3 >> 3) & 14, 7137);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jic(str, function0, i, (byte) 1);
        }
    }

    public static final void l(ics icsVar, m4g m4gVar, Function1 function1, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        o7l o7lVar2;
        m4gVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-811380874);
        int i2 = i | (wceVar.h(icsVar) ? 4 : 2) | (wceVar.j(m4gVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zEquals = icsVar.equals(fcs.a);
            boolean z = true;
            l7l l7lVar = l7l.b;
            if (zEquals) {
                wceVar.F0(1947038187);
                f(l7lVar, wceVar, 6);
                wceVar.w(false);
            } else if (icsVar.equals(gcs.a)) {
                wceVar.F0(1947040227);
                gh5Var.invoke(wceVar, 6);
                wceVar.w(false);
            } else {
                if (!(icsVar instanceof hcs)) {
                    throw yjx.p(wceVar, 1947036721, false);
                }
                wceVar.F0(226884172);
                hcs hcsVar = (hcs) icsVar;
                wceVar.A0(1947042481, hcsVar.a);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = hcsVar.b;
                    wceVar.R0(objO0);
                }
                String str = (String) objO0;
                if ((i2 & 896) != 256) {
                    z = false;
                }
                Object objO1 = wceVar.o0();
                if (z || objO1 == pk5Var) {
                    objO1 = new o49((byte) 5, str, function1);
                    wceVar.R0(objO1);
                }
                g(str, m4gVar, (Function0) objO1, l7lVar, gh5Var, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 27654);
                wceVar.w(false);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(icsVar, m4gVar, function1, o7lVar2, gh5Var, i, (byte) 20);
        }
    }

    public static final void m(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(173594038);
        int i4 = i | (wceVar.h(tfgVar) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVar3 = i5 != 0 ? l7l.b : o7lVar;
            if (tfgVar.b.isEmpty()) {
                wceVar.F0(399652332);
                wceVar.w(false);
            } else {
                wceVar.F0(399515684);
                int i6 = j6y.a;
                elv.s.A(new k6y(tfgVar), o6y.Medium, o7lVar3, wceVar, ((i3 << 3) & 896) | 48, 0);
                wceVar.w(false);
            }
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 22, i, i2, tfgVar, o7lVar2);
        }
    }

    public static final void n(tmw tmwVar, emw emwVar, ahz ahzVar, boolean z, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        umw umwVar;
        emwVar.getClass();
        ahzVar.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(920521773);
        int i2 = (wceVar2.j(tmwVar) ? 4 : 2) | i | (wceVar2.h(emwVar) ? 32 : 16) | (wceVar2.h(ahzVar) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= wceVar2.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = i2 | 1572864;
        if (wceVar2.t0(i3 & 1, (i3 & 599187) != 599186)) {
            umw umwVar2 = (umw) hvo.u(tmwVar.m, wceVar2, 0).getValue();
            j7i j7iVar = j7i.ON_RESUME;
            int i4 = i3 & 57344;
            boolean zH = (i4 == 16384) | wceVar2.h(umwVar2);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new ycv((Object) function1, (Object) umwVar2, (byte) 12);
                wceVar2.R0(objO0);
            }
            d0f.h(j7iVar, null, (Function0) objO0, wceVar2, 6);
            Unit unit = Unit.a;
            int i5 = i3 & 14;
            boolean z2 = (i5 == 4 || wceVar2.j(tmwVar)) | ((i3 & 458752) == 131072);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new mdw((Object) tmwVar, (Object) function0, (byte) 2);
                wceVar2.R0(objO1);
            }
            d0f.i(unit, null, (Function1) objO1, wceVar2, 6);
            boolean z3 = i5 == 4 || wceVar2.j(tmwVar);
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                umwVar = umwVar2;
                esu esuVar = new esu(1, tmwVar, tmw.class, "onCompletedClick", "onCompletedClick-gfrnxcY(J)V", 0, (byte) 22);
                wceVar2.R0(esuVar);
                objO2 = esuVar;
            } else {
                umwVar = umwVar2;
            }
            wceVar = wceVar2;
            o(emwVar, umwVar, z, ahzVar, function1, (Function1) ((dfh) objO2), wceVar, ((i3 >> 3) & 910) | ((i3 << 3) & 7168) | i4 | 1572864);
            o7lVar2 = l7l.b;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sz5(tmwVar, emwVar, ahzVar, z, function1, function0, o7lVar2, i);
        }
    }

    public static final void o(emw emwVar, umw umwVar, boolean z, ahz ahzVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        Function1 function3;
        Function1 function4;
        wce wceVar;
        float f;
        int i2;
        l7l l7lVar;
        int i3;
        umw umwVar2 = umwVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1883836551);
        int i4 = (i & 6) == 0 ? ((i & 8) == 0 ? wceVar2.h(emwVar) : wceVar2.j(emwVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= wceVar2.h(umwVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= (i & 4096) == 0 ? wceVar2.h(ahzVar) : wceVar2.j(ahzVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i5 = 1572864 & i;
        l7l l7lVar2 = l7l.b;
        if (i5 == 0) {
            i4 |= wceVar2.h(l7lVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i4 & 1, (599187 & i4) != 599186)) {
            o7l o7lVarV = szr.V(phw.e(phw.c(l7lVar2, 1.0f), 1.0f), szr.L(wceVar2), 14);
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarV, f2, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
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
            int i6 = i4 & 14;
            boolean z2 = i6 == 4 || ((i4 & 8) != 0 && wceVar2.j(emwVar));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                f = f2;
                i2 = i4;
                l7lVar = l7lVar2;
                i3 = 2048;
                djv djvVar = new djv(0, emwVar, emw.class, "onBackArrowPressed", "onBackArrowPressed()V", 0, (byte) 27);
                wceVar2.R0(djvVar);
                objO0 = djvVar;
            } else {
                i2 = i4;
                l7lVar = l7lVar2;
                f = f2;
                i3 = 2048;
            }
            dfh dfhVar = (dfh) objO0;
            boolean z3 = i6 == 4 || ((i2 & 8) != 0 && wceVar2.j(emwVar));
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new djv(0, emwVar, emw.class, "onSettingsClick", "onSettingsClick()V", 0, (byte) 28);
                wceVar2.R0(objO1);
            }
            p((i2 >> 6) & 14, wceVar2, (Function0) dfhVar, (Function0) ((dfh) objO1), z);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.smart_downloads_title);
            riy riyVar = riy.Size400;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, y29.H, 0.0f, 0.0f, 13);
            l7l l7lVar3 = l7lVar;
            Boolean bool = Boolean.TRUE;
            pk5 pk5Var2 = pk5Var;
            vlfVar.y(bpyVar, o7lVarJ0, null, null, riyVar, null, null, 0, 0, bool, wceVar2, 805330944, 0, 492);
            vlfVar.I(new bpy(R.string.smart_downloads_subtitle), ut3.J0(l7lVar3, 0.0f, y29.C, 0.0f, 0.0f, 13), null, null, uiy.Size200, 0, 0, null, bool, null, wceVar2, 100687872, 0, 748);
            wceVar = wceVar2;
            e78.d(wceVar, phw.g(l7lVar3, f));
            wceVar.F0(-2024701758);
            umwVar2 = umwVar;
            int i7 = 0;
            for (Object obj : umwVar2.a) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    iz4.p();
                    throw null;
                }
                yiz yizVar = (yiz) obj;
                boolean zF = ((i2 & 7168) == i3 || ((i2 & 4096) != 0 && wceVar.h(ahzVar))) | wceVar.f(i7);
                Object objO2 = wceVar.o0();
                if (zF || objO2 == pk5Var2) {
                    objO2 = new fmw(ahzVar, i7, function1, function2);
                    wceVar.R0(objO2);
                }
                l7l l7lVar4 = l7lVar3;
                shz.e(yizVar, yizVar.o, (fmw) objO2, ut3.J0(l7lVar4, 0.0f, 0.0f, 0.0f, y29.H, 7), wceVar, 0);
                i7 = i8;
                l7lVar3 = l7lVar4;
                pk5Var2 = pk5Var2;
            }
            function3 = function1;
            function4 = function2;
            wceVar.w(false);
            wceVar.w(true);
        } else {
            function3 = function1;
            function4 = function2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(emwVar, umwVar2, z, ahzVar, function3, function4, i);
        }
    }

    public static final void p(int i, rk5 rk5Var, Function0 function0, Function0 function1, boolean z) {
        int i2;
        pk5 pk5Var;
        int i3;
        float f;
        vlf vlfVar = vlf.j;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1072675507);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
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
            l7l l7lVar = l7l.b;
            o7l o7lVarU0 = ut3.u0(ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, y29.E, 0.0f, 0.0f, 13), czg.Min);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarU0);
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
            pk5 pk5Var2 = qk5.a;
            if (z) {
                wceVar.F0(-1050408071);
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var2) {
                    objO0 = new qhv((byte) 29);
                    wceVar.R0(objO0);
                }
                o7l o7lVarZ = ln1.Z(l7lVar, (Function1) objO0);
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.k;
                a8g a8gVar = a8g.SMALL;
                String strH = cy3.h(R.string.button_back_on_click_label, 0, wceVar);
                String strH2 = cy3.h(R.string.button_back_content_description, 0, wceVar);
                boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var2) {
                    objO1 = new eaw(function0, (byte) 2);
                    wceVar.R0(objO1);
                }
                f = 1.0f;
                pk5Var = pk5Var2;
                i3 = 0;
                vlfVar.r(bx8Var, strH2, strH, o7lVarZ, false, a8gVar, null, null, (Function0) objO1, wceVar, 199680, 208);
                wceVar.w(false);
            } else {
                pk5Var = pk5Var2;
                i3 = 0;
                f = 1.0f;
                wceVar.F0(-1049942637);
                wceVar.w(false);
            }
            e78.d(wceVar, phw.v(new uvh(f, true), 3));
            mx8 mx8Var2 = mx8.a;
            gx8 gx8Var = gx8.A;
            a8g a8gVar2 = a8g.SMALL;
            String strH3 = cy3.h(R.string.settings_click_label, i3, wceVar);
            String strH4 = cy3.h(R.string.label_settings, i3, wceVar);
            if ((i2 & 896) == 256) {
                i3 = 1;
            }
            Object objO2 = wceVar.o0();
            if (i3 != 0 || objO2 == pk5Var) {
                objO2 = new eaw(function1, (byte) 3);
                wceVar.R0(objO2);
            }
            vlfVar.r(gx8Var, strH4, strH3, null, false, a8gVar2, null, null, (Function0) objO2, wceVar, 196608, 216);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rz5(z, function0, function1, i, (byte) 3);
        }
    }

    public static final void q(tfg tfgVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        fqw fqwVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-177459923);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.e(48.0f) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar2.F0(1259709849);
            j39 j39Var = (j39) wceVar2.n(lm5.h);
            vlf vlfVar = vlf.u;
            float fX0 = j39Var.x0(48.0f - isg.E(uiy.Size200, wceVar2, 48));
            wceVar2.w(false);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar2.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = cn3.a(0.0f);
                wceVar2.R0(objO1);
            }
            hb1 hb1Var = (hb1) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = pqw.b(new af8(hb1Var, b2));
                wceVar2.R0(objO2);
            }
            w5x w5xVar = (w5x) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = b.a(0.0f);
                wceVar2.R0(objO3);
            }
            fqw fqwVar2 = (fqw) objO3;
            boolean zJ = wceVar2.j(hb1Var) | wceVar2.e(fX0) | ((i2 & 14) == 4);
            Object objO4 = wceVar2.o0();
            if (zJ || objO4 == pk5Var) {
                fqwVar = fqwVar2;
                h5v h5vVar = new h5v(hb1Var, hqwVar, tfgVar, fqwVar, fX0, null);
                wceVar2.R0(h5vVar);
                objO4 = h5vVar;
            } else {
                fqwVar = fqwVar2;
            }
            isg.k(wceVar2, hqwVar, (Function2) objO4);
            l7l l7lVar = l7l.b;
            o7l o7lVarC = phw.c(ut3.J0(l7lVar, 4.0f, 0.0f, 0.0f, 0.0f, 14), 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar2, 6);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = new suu((Object) fqwVar, (Object) w5xVar, (byte) 10);
                wceVar2.R0(objO5);
            }
            o7l o7lVarZ = ln1.Z(l7lVar, (Function1) objO5);
            cpy cpyVar = (cpy) tfgVar.b.get(hqwVar.g());
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, o7lVarZ, null, o29.d, null, 0, 0, null, null, null, wceVar2, 48, 0, 1012);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vac(i, tfgVar);
        }
    }

    public static final void r(n6f n6fVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1093816405);
        int i2 = i | (wceVar.h(n6fVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new fbi(true);
                wceVar.R0(objO0);
            }
            fbi fbiVar = (fbi) objO0;
            boolean zH = wceVar.h(fbiVar);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = zH | (i3 == 32);
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new sey(fbiVar, function1, (Continuation) null, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, fbiVar, (Function2) objO1);
            o1a o1aVar = n6fVar.a;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            jai jaiVar = new jai(l29Var, 8.0f, 58);
            boolean z2 = i3 == 32;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new dep(function1, (byte) 27);
                wceVar.R0(objO2);
            }
            a3j.h(o1aVar, fbiVar, jaiVar, oy2.L(o7lVar, true, 100, (Function1) objO2), new hai(l29Var, null, null, new tai(8.0f, 1.0f), null, 0.0f, null, null, null, 4086), null, k4q.e, null, wceVar, 1572864, SyslogConstants.LOG_LOCAL4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((byte) 28, i, (Object) n6fVar, (Object) o7lVar, function1);
        }
    }

    public static final void s(cqt cqtVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        cqtVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1450486594);
        int i2 = (wceVar.h(cqtVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean zEquals = cqtVar.equals(xpt.a);
            pk5 pk5Var = qk5.a;
            if (zEquals || cqtVar.equals(aqt.a)) {
                wceVar.F0(1946764095);
                boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z || objO0 == pk5Var) {
                    objO0 = new itz(function1, (byte) 6);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC = oy2.C(o7lVar, null, (Function0) objO0);
                mok mokVarC = rj3.c(jy9.c, false);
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
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                zfj.q(null, wceVar, 0);
                wceVar.w(true);
                wceVar.w(false);
            } else if (cqtVar instanceof bqt) {
                wceVar.F0(1946772967);
                tjt tjtVar = ((bqt) cqtVar).a;
                boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new itz(function1, (byte) 7);
                    wceVar.R0(objO1);
                }
                gfj.z(tjtVar, (Function0) objO1, o7lVar, wceVar, i2 & 896);
                wceVar.w(false);
            } else {
                if (!cqtVar.equals(ypt.a) && !cqtVar.equals(zpt.a)) {
                    throw yjx.p(wceVar, 1946760650, false);
                }
                wceVar.F0(1946783522);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(cqtVar, function1, o7lVar, i, (byte) 15);
        }
    }

    public static final void t(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-780877315);
        byte b2 = 0;
        if (wceVar2.t0(i & 1, (i & 3) != 2)) {
            elj eljVarV = shj.V(R.raw.trail_visitations_preview_graph, wceVar2, 0);
            rkj rkjVarM = a930.m(eljVarV, false, null, 0, wceVar2, 1022);
            boolean zH = wceVar2.h(rkjVarM);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new haf(rkjVarM, (byte) 3);
                wceVar2.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            function0.getClass();
            if (((Boolean) wceVar2.n(jog.a)).booleanValue()) {
                wceVar2.F0(900527888);
                boolean zE = wceVar2.e(1.0f);
                Object objO1 = wceVar2.o0();
                if (zE || objO1 == pk5Var) {
                    objO1 = new kzr(b2);
                    wceVar2.R0(objO1);
                }
                function0 = (Function0) objO1;
                wceVar2.w(false);
            } else {
                wceVar2.F0(900560283);
                wceVar2.w(false);
            }
            wceVar = wceVar2;
            e78.c(eljVarV, function0, o7lVar, false, false, false, false, null, false, null, null, null, false, false, null, null, false, wceVar, 384, 0, 131064);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, (byte) 11);
        }
    }

    public static final void u(i1r i1rVar, Function0 function0, o7l o7lVar, float f, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        i1rVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(880853116);
        if ((i & 6) == 0) {
            i2 = (wceVar2.f(i1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.e(f) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            l7l l7lVar = l7l.b;
            v(i1rVar, ut3.H0(phw.e(l7lVar, 1.0f), f, 0.0f, 2), wceVar2, i2 & 14);
            zfx.b.getClass();
            t(phw.v(jwo.e(l7lVar, y29.E, wceVar2, l7lVar, 1.0f), 3), wceVar2, 6);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trail_visitations_upsell_title);
            riy riyVar = riy.Size300;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar, ut3.H0(phw.e(l7lVar, 1.0f), f, 0.0f, 2), new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 992);
            bpy bpyVarG = jwo.g(l7lVar, y29.C, wceVar2, R.string.trail_visitations_upsell_description);
            tiy tiyVar = tiy.Size150;
            o7l o7lVarK = a930.k(phw.e(l7lVar, 1.0f), 0.6f);
            float f2 = y29.G;
            vlfVar.C(bpyVarG, tiyVar, ut3.H0(o7lVarK, f + f2, 0.0f, 2), null, new uhy(3), l29Var, 0, 0, null, wceVar2, 48, 0, 968);
            e78.d(wceVar2, phw.g(l7lVar, f2));
            jy9.r.y(new bpy(R.string.trail_visitations_show_more), new bpy(R.string.trail_visitations_show_more), function0, ut3.H0(l7lVar, f, 0.0f, 2), null, false, false, null, null, 0, 0, wceVar2, (i2 << 3) & 896, 4080);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) i1rVar, (Object) function0, (Object) o7lVar, f, i, (byte) 11);
        }
    }

    public static final void v(i1r i1rVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(562018671);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(i1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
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
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.visitations_section_title);
            riy riyVar = riy.Size300;
            mx8 mx8Var = zfx.a;
            vlfVar.y(bpyVar, null, null, l29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            i1r.Companion.getClass();
            h1r.a(i1rVar).e(k1r.Small, wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(i1rVar, o7lVar, i, (byte) 11);
        }
    }

    public static final void w(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1911951812);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ss4.i.a(new bpy(R.string.turn_by_turn_turn_off_dialog_title), new tb60(new bpy(R.string.turn_by_turn_turn_off_dialog_confirm), function0), new tb60(new bpy(R.string.turn_by_turn_turn_off_dialog_keep_on), function1), null, null, new bpy(R.string.turn_by_turn_turn_off_dialog_description), cm60.h, null, null, null, wceVar, 1572864, 0, 920);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i0q(function0, function1, i, (byte) 1);
        }
    }

    public static final void x(final float f, final o7l o7lVar, final int i, final int i2, final int i3, rk5 rk5Var, final int i4) {
        int i5;
        int i6;
        int i7;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1040408646);
        if ((i4 & 6) == 0) {
            i5 = (wceVar.e(f) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 = i;
            i5 |= wceVar.f(i6) ? 256 : 128;
        } else {
            i6 = i;
        }
        if ((i4 & 3072) == 0) {
            i5 |= wceVar.f(i2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 = i3;
            i5 |= wceVar.f(i7) ? 16384 : 8192;
        } else {
            i7 = i3;
        }
        byte b2 = 1;
        if (wceVar.t0(i5 & 1, (i5 & 9363) != 9362)) {
            float f2 = 1.0f;
            o7l o7lVarG = phw.g(phw.e(o7lVar, 1.0f), 100.0f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG);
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
            ipt iptVar = new ipt(-1.0f, f, b2);
            l7l l7lVar = l7l.b;
            float f3 = 12.0f * f;
            float f4 = 8.0f * f;
            int i8 = i5;
            e(i6, ln1.Z(l7lVar, iptVar), new jwv(f3, f4), 0.0f, 0.0f, 0.0f, wceVar, (i5 >> 6) & 14, 56);
            e(i7, ln1.Z(l7lVar, new ipt(f2, f, b2)), new jwv(f3, f4), 0.0f, 0.0f, 0.0f, wceVar, (i8 >> 12) & 14, 56);
            e(i2, null, null, 0.0f, 0.0f, 0.0f, wceVar, (i8 >> 9) & 14, 62);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: bl10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rzi.x(f, o7lVar, i, i2, i3, (rk5) obj, p45.i0(i4 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void y(final boolean z, o7l o7lVar, int i, int i2, int i3, rk5 rk5Var, final int i4, final int i5) {
        int i6;
        o7l o7lVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        final o7l o7lVar3;
        final int i14;
        wce wceVar;
        final int i15;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1003040914);
        if ((i4 & 6) == 0) {
            i6 = i4 | (wceVar2.i(z) ? 4 : 2);
        } else {
            i6 = i4;
        }
        int i16 = i5 & 2;
        if (i16 != 0) {
            i7 = i6 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i7 = i6 | (wceVar2.h(o7lVar2) ? 32 : 16);
        }
        int i17 = i5 & 4;
        if (i17 != 0) {
            i9 = i7 | 384;
            i8 = i;
        } else {
            i8 = i;
            i9 = i7 | (wceVar2.f(i8) ? 256 : 128);
        }
        int i18 = i5 & 8;
        if (i18 != 0) {
            i11 = i9 | 3072;
            i10 = i2;
        } else {
            i10 = i2;
            i11 = i9 | (wceVar2.f(i10) ? 2048 : 1024);
        }
        int i19 = i5 & 16;
        if (i19 != 0) {
            i13 = i11 | 24576;
            i12 = i3;
        } else {
            i12 = i3;
            i13 = i11 | (wceVar2.f(i12) ? 16384 : 8192);
        }
        if (wceVar2.t0(i13 & 1, (i13 & 9363) != 9362)) {
            o7l o7lVar4 = i16 != 0 ? l7l.b : o7lVar2;
            if (i17 != 0) {
                i8 = 2131231052;
            }
            if (i18 != 0) {
                i10 = 2131232406;
            }
            if (i19 != 0) {
                i12 = 2131232558;
            }
            Object[] objArr = new Object[0];
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ux00((byte) 29);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar2, 48);
            Boolean bool = (Boolean) wceVar2.n(t7j.a);
            boolean zBooleanValue = bool.booleanValue();
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i13 & 14) == 4) | wceVar2.i(zBooleanValue) | wceVar2.h(uhlVar);
            Object objO1 = wceVar2.o0();
            if (zI || objO1 == pk5Var) {
                objO1 = new yo9(z, zBooleanValue, uhlVar, null);
                wceVar2.R0(objO1);
            }
            isg.m(boolValueOf, bool, (Function2) objO1, wceVar2);
            float f = ((Boolean) uhlVar.getValue()).booleanValue() ? 1.0f : 0.0f;
            wceVar = wceVar2;
            int i20 = i8;
            int i21 = i12;
            o7l o7lVar5 = o7lVar4;
            x(((Number) ub1.b(f, uq50.o0(400, 0, yw8.b, 2), "upsell fan out", wceVar2, 3072, 20).getValue()).floatValue(), o7lVar5, i20, i10, i21, wceVar, i13 & 65520);
            o7lVar3 = o7lVar5;
            i14 = i20;
            i15 = i21;
        } else {
            wceVar2.w0();
            o7lVar3 = o7lVar2;
            i14 = i8;
            wceVar = wceVar2;
            i15 = i12;
        }
        final int i22 = i10;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: al10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rzi.y(z, o7lVar3, i14, i22, i15, (rk5) obj, p45.i0(i4 | 1), i5);
                    return Unit.a;
                }
            };
        }
    }

    public static final void z(zx20 zx20Var, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        uv9 uv9Var;
        zx20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2111094102);
        int i2 = (wceVar.f(zx20Var.ordinal()) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int i3 = ay20.a[zx20Var.ordinal()];
            if (i3 == 1) {
                uv9Var = qv9.h;
            } else if (i3 == 2) {
                uv9Var = tv9.h;
            } else if (i3 == 3) {
                uv9Var = sv9.h;
            } else {
                if (i3 != 4) {
                    k530.a();
                    return;
                }
                uv9Var = rv9.h;
            }
            boolean zIsNightTheme = zx20Var.isNightTheme();
            bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) wceVar.n(bx9Var);
            Context contextCreateConfigurationContext = context.createConfigurationContext(context.getResources().getConfiguration());
            Configuration configuration = contextCreateConfigurationContext.getResources().getConfiguration();
            configuration.uiMode = zIsNightTheme ? 32 : 16;
            Context contextCreateConfigurationContext2 = contextCreateConfigurationContext.createConfigurationContext(configuration);
            contextCreateConfigurationContext2.getClass();
            isg.b(bx9Var.a(contextCreateConfigurationContext2), szr.K(1396667277, wceVar, new cmz(zx20Var, uv9Var, o7lVar, gh5Var)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iu20(zx20Var, o7lVar, gh5Var, i);
        }
    }
}
