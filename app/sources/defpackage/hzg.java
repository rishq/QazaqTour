package defpackage;

import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.animation.PathInterpolator;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.facebook.AccessToken;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.CoordinateBounds;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hzg {
    public static final kwa b;
    public static final kwa c;
    public static final f81 e;
    public static final f81 f;
    public static final gl00 g;
    public static final pq8 a = new pq8("RESUME_TOKEN", (byte) 4);
    public static final f81 d = new f81(1000);

    /* JADX WARN: Type inference failed for: r0v1, types: [kwa] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kwa] */
    static {
        final byte b2 = 0;
        b = new TypeEvaluator() { // from class: kwa
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f2, Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        Point point = (Point) obj;
                        Point point2 = (Point) obj2;
                        double d2 = f2;
                        double dLongitude = ((point2.longitude() - point.longitude()) * d2) + point.longitude();
                        double dLatitude = ((point2.latitude() - point.latitude()) * d2) + point.latitude();
                        if (!point.hasAltitude() || !point2.hasAltitude()) {
                            return Point.fromLngLat(dLongitude, dLatitude);
                        }
                        return Point.fromLngLat(dLongitude, dLatitude, ((point2.altitude() - point.altitude()) * d2) + point.altitude());
                    default:
                        Double d3 = (Double) obj;
                        return Double.valueOf(((((Double) obj2).doubleValue() - d3.doubleValue()) * ((double) f2)) + d3.doubleValue());
                }
            }
        };
        final byte b3 = 1;
        c = new TypeEvaluator() { // from class: kwa
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f2, Object obj, Object obj2) {
                switch (b3) {
                    case 0:
                        Point point = (Point) obj;
                        Point point2 = (Point) obj2;
                        double d2 = f2;
                        double dLongitude = ((point2.longitude() - point.longitude()) * d2) + point.longitude();
                        double dLatitude = ((point2.latitude() - point.latitude()) * d2) + point.latitude();
                        if (!point.hasAltitude() || !point2.hasAltitude()) {
                            return Point.fromLngLat(dLongitude, dLatitude);
                        }
                        return Point.fromLngLat(dLongitude, dLatitude, ((point2.altitude() - point.altitude()) * d2) + point.altitude());
                    default:
                        Double d3 = (Double) obj;
                        return Double.valueOf(((((Double) obj2).doubleValue() - d3.doubleValue()) * ((double) f2)) + d3.doubleValue());
                }
            }
        };
        new f81(1007);
        e = new f81(1008);
        f = new f81(1002);
        g = new gl00((byte) 4);
    }

    public static boolean A() {
        AccessToken accessToken = (AccessToken) g7.g.I().d;
        return (accessToken == null || new Date().after(accessToken.b)) ? false : true;
    }

    public static boolean B(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean C(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || HttpHeaders.Names.PROXY_AUTHORIZATION.equalsIgnoreCase(str) || HttpHeaders.Names.TE.equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HttpHeaders.Names.TRANSFER_ENCODING.equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static final boolean D(vmh vmhVar) {
        vmhVar.getClass();
        od10 od10VarG0 = vmhVar.g0();
        if (od10VarG0 instanceof jua) {
            return true;
        }
        return (od10VarG0 instanceof zad) && (((zad) od10VarG0).k0() instanceof jua);
    }

    public static final boolean E(long j) {
        return ((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0;
    }

    public static final boolean F(float f2, float f3, v71 v71Var) {
        zis zisVar = new zis(f2 - 0.005f, f3 - 0.005f, f2 + 0.005f, f3 + 0.005f);
        v71 v71VarA = z71.a();
        v71.b(v71VarA, zisVar);
        v71 v71VarA2 = z71.a();
        v71VarA2.h(v71Var, v71VarA, 1);
        boolean zIsEmpty = v71VarA2.a.isEmpty();
        v71VarA2.j();
        v71VarA.j();
        return !zIsEmpty;
    }

    public static final boolean G(long j, float f2, float f3, float f4, float f5) {
        float f6 = f2 - f4;
        float f7 = f3 - f5;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f7 * f7) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f6 * f6) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    public static final o7l H(o7l o7lVar, Object obj) {
        return o7lVar.d(new kuh(obj));
    }

    public static final long I(float f2, long j, long j2) {
        float fV = p45.V(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f2);
        float fV2 = p45.V(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f2);
        return (((long) Float.floatToRawIntBits(fV)) << 32) | (((long) Float.floatToRawIntBits(fV2)) & 4294967295L);
    }

    public static final boolean J(Long l) {
        return (l == null || l.longValue() == 0) ? false : true;
    }

    public static final Object K(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final jn4 L(ckl cklVar) {
        evd evdVar = c2x.a;
        jn4 jn4Var = c2x.o;
        return new jn4(jn4Var.a, ckl.e(cklVar.c().concat(jn4Var.f().c())));
    }

    public static zbr M(to6 to6Var, CoroutineContext coroutineContext, int i, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = h.b;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        im3 im3Var = im3.SUSPEND;
        yo6 yo6Var = yo6.DEFAULT;
        zbr zbrVar = new zbr(go6.b(to6Var, coroutineContext), ut3.I(i, im3Var, null, 4), true, true);
        yo6Var.invoke(function2, zbrVar, zbrVar);
        return zbrVar;
    }

    public static final Object N(q2q q2qVar, bor borVar) {
        borVar.getClass();
        Object objB = q2qVar.get(borVar);
        if (objB == null) {
            objB = borVar.b();
        }
        return ((ec20) objB).a(q2qVar);
    }

    public static final jn4 O(String str) {
        evd evdVar = c2x.a;
        return new jn4(c2x.b, ckl.e(str));
    }

    public static final pp00 P(df1 df1Var, String str, rk5 rk5Var, int i) {
        int i2 = (i & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i2 > 4 && ((wce) rk5Var).h(df1Var)) || (i & 6) == 4;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        Object obj = qk5.a;
        Continuation continuation = null;
        if (z2 || objO0 == obj) {
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            try {
                Object pp00Var = new pp00(df1Var, null, str);
                eo1.H(wpwVarV, wpwVarC, function1E);
                wceVar.R0(pp00Var);
                objO0 = pp00Var;
            } catch (Throwable th) {
                eo1.H(wpwVarV, wpwVarC, function1E);
                throw th;
            }
        }
        pp00 pp00Var2 = (pp00) objO0;
        if (df1Var instanceof gbv) {
            wceVar.F0(-1357590553);
            Object objO1 = wceVar.o0();
            if (objO1 == obj) {
                objO1 = isg.y(h.b, wceVar);
                wceVar.R0(objO1);
            }
            Object obj2 = (to6) objO1;
            boolean zJ = wceVar.j(obj2) | ((i2 > 4 && wceVar.h(df1Var)) || (i & 6) == 4);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == obj) {
                objO2 = new zd00(df1Var, obj2, (byte) 10);
                wceVar.R0(objO2);
            }
            isg.f(obj2, (Function1) objO2, wceVar);
            gbv gbvVar = (gbv) df1Var;
            Object objJ0 = gbvVar.j0();
            Object objK0 = gbvVar.k0();
            if ((i2 <= 4 || !wceVar.h(df1Var)) && (i & 6) != 4) {
                z = false;
            }
            Object objO3 = wceVar.o0();
            if (z || objO3 == obj) {
                objO3 = new lhy((Object) df1Var, continuation, (byte) 18);
                wceVar.R0(objO3);
            }
            isg.m(objJ0, objK0, (Function2) objO3, wceVar);
            wceVar.C();
        } else {
            wceVar.F0(-1356604288);
            pp00Var2.a(df1Var.k0(), wceVar, 0);
            wceVar.C();
        }
        boolean zH = wceVar.h(pp00Var2);
        Object objO4 = wceVar.o0();
        if (zH || objO4 == obj) {
            objO4 = new tc00(pp00Var2, (byte) 3);
            wceVar.R0(objO4);
        }
        isg.f(pp00Var2, (Function1) objO4, wceVar);
        return pp00Var2;
    }

    public static final boolean Q(nhl nhlVar, Object obj, Object obj2) {
        Object objG = nhlVar.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof ohl)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            nhlVar.j(obj);
            return true;
        }
        ohl ohlVar = (ohl) objG;
        boolean zL = ohlVar.l(obj2);
        if (zL && ohlVar.g()) {
            nhlVar.j(obj);
        }
        return zL;
    }

    public static final void R(nhl nhlVar, Object obj) {
        boolean zG;
        long[] jArr = nhlVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = nhlVar.b[i4];
                        Object obj3 = nhlVar.c[i4];
                        if (obj3 instanceof ohl) {
                            ohl ohlVar = (ohl) obj3;
                            ohlVar.l(obj);
                            zG = ohlVar.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            nhlVar.k(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static TimeInterpolator S(Context context, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.motionEasingStandard, typedValue, true)) {
            timeInterpolator = null;
            if (typedValue.type == 3) {
                String strValueOf = String.valueOf(typedValue.string);
                if (!B(strValueOf, "cubic-bezier")) {
                    if (B(strValueOf, "path")) {
                        return new PathInterpolator(syi.D(strValueOf.substring(5, strValueOf.length() - 1)));
                    }
                    k530.l("Invalid motion easing type: ".concat(strValueOf));
                    return null;
                }
                String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
                if (strArrSplit.length == 4) {
                    return new PathInterpolator(v(strArrSplit, 0), v(strArrSplit, 1), v(strArrSplit, 2), v(strArrSplit, 3));
                }
                rbc.g(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
                return null;
            }
            k530.l("Motion easing theme attribute must be a string");
        }
        return timeInterpolator;
    }

    public static int T(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static int U(Object obj) {
        return T(obj == null ? 0 : obj.hashCode());
    }

    public static kbt V(kbt kbtVar) {
        if ((kbtVar != null ? kbtVar.h : null) == null) {
            return kbtVar;
        }
        jbt jbtVarC = kbtVar.c();
        jbtVarC.g = null;
        return jbtVarC.a();
    }

    public static final void W(Object obj) {
        if (obj instanceof fct) {
            throw ((fct) obj).b;
        }
    }

    public static final Shader.TileMode X(int i) {
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i == 3) {
            return Build.VERSION.SDK_INT >= 31 ? t41.i() : Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.CLAMP;
    }

    public static final CoordinateBounds Y(CoordinateBounds coordinateBounds, Point point) {
        CoordinateBounds coordinateBoundsExtend;
        point.getClass();
        if (coordinateBounds != null && (coordinateBoundsExtend = coordinateBounds.extend(point)) != null) {
            return coordinateBoundsExtend;
        }
        CoordinateBounds coordinateBoundsSingleton = CoordinateBounds.singleton(point);
        coordinateBoundsSingleton.getClass();
        return coordinateBoundsSingleton;
    }

    public static final kqd Z(bqd bqdVar) {
        List listAsList = Arrays.asList(bqdVar);
        listAsList.getClass();
        return new kqd(listAsList);
    }

    public static uat a(int i, grd grdVar) {
        return new uat(i, grdVar, new frd(new erd[0]));
    }

    public static final Long a0(long j) {
        if (j == 0) {
            return null;
        }
        return Long.valueOf(j);
    }

    public static final long b(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final Point b0(k8j k8jVar) {
        k8jVar.getClass();
        Point pointFromLngLat = Point.fromLngLat(k8jVar.getLng(), k8jVar.getLat());
        pointFromLngLat.getClass();
        return pointFromLngLat;
    }

    public static final void c(pp00 pp00Var, ip00 ip00Var, Object obj, Object obj2, u2d u2dVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(867041821);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pp00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(ip00Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(obj) : wceVar.j(obj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar.h(obj2) : wceVar.j(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? wceVar.h(u2dVar) : wceVar.j(u2dVar) ? 16384 : 8192;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.w0();
        } else if (pp00Var.i()) {
            ip00Var.h(obj, obj2, u2dVar);
        } else {
            ip00Var.i(obj2, u2dVar);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p(pp00Var, ip00Var, obj, obj2, u2dVar, i, HttpConstants.CR);
        }
    }

    public static final xq10 c0(CameraState cameraState) {
        return new xq10(cameraState.getCenter().latitude(), cameraState.getCenter().longitude(), cameraState.getZoom(), cameraState.getBearing(), cameraState.getPitch());
    }

    public static final void d(nhl nhlVar, Object obj, Object obj2) {
        int iF = nhlVar.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : nhlVar.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof ohl) {
                ((ohl) obj3).a(obj2);
            } else if (obj3 != obj2) {
                ohl ohlVar = new ohl();
                ohlVar.a(obj3);
                ohlVar.a(obj2);
                obj2 = ohlVar;
            }
            obj2 = obj3;
        }
        if (!z) {
            nhlVar.c[iF] = obj2;
            return;
        }
        int i = ~iF;
        nhlVar.b[i] = obj;
        nhlVar.c[i] = obj2;
    }

    public static final jn4 d0(jn4 jn4Var) {
        evd evdVar = c2x.a;
        return new jn4(c2x.a, ckl.e("U".concat(jn4Var.f().c())));
    }

    public static final jn4 e(String str) {
        evd evdVar = c2x.a;
        return new jn4(c2x.i, ckl.e(str));
    }

    public static final q2q e0(cor[] corVarArr, q2q q2qVar, q2q q2qVar2) {
        q2q q2qVar3 = q2q.h;
        p2q p2qVar = new p2q(q2qVar3);
        p2qVar.h = q2qVar3;
        for (cor corVar : corVarArr) {
            bor borVar = corVar.a;
            if (corVar.f || !q2qVar.containsKey(borVar)) {
                p2qVar.put(borVar, borVar.c(corVar, (ec20) q2qVar2.get(borVar)));
            }
        }
        return p2qVar.g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(acr acrVar, Function0 function0, Continuation continuation) {
        xbr xbrVar;
        if (continuation instanceof xbr) {
            xbrVar = (xbr) continuation;
            int i = xbrVar.j;
            if ((i & Level.ALL_INT) != 0) {
                xbrVar.j = i - Level.ALL_INT;
            } else {
                xbrVar = new xbr(continuation);
            }
        } else {
            xbrVar = new xbr(continuation);
        }
        Object obj = xbrVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xbrVar.j;
        try {
            if (i2 == 0) {
                W(obj);
                if (xbrVar.getContext().get(hct.j) != acrVar) {
                    k530.f("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                xbrVar.h = function0;
                xbrVar.j = 1;
                d74 d74Var = new d74(1, ozg.b(xbrVar));
                d74Var.q();
                acrVar.invokeOnClose(new j1(d74Var, (byte) 7));
                if (d74Var.o() == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function0 = xbrVar.h;
                W(obj);
            }
            function0.invoke();
            return Unit.a;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }

    public static final pp00 f0(Object obj, String str, rk5 rk5Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = new pp00(new zhl(obj), null, str);
            wceVar.R0(objO0);
        }
        pp00 pp00Var = (pp00) objO0;
        pp00Var.a(obj, wceVar, (i & 8) | 48 | (i & 14));
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = new f3v(pp00Var, (byte) 10);
            wceVar.R0(objO1);
        }
        isg.f(pp00Var, (Function1) objO1, wceVar);
        return pp00Var;
    }

    public static final jn4 g(String str) {
        evd evdVar = c2x.a;
        return new jn4(c2x.a, ckl.e(str));
    }

    public static final int h(float f2) {
        return Math.round((float) Math.ceil(f2));
    }

    public static final o7l i(o7l o7lVar, rwv rwvVar) {
        return ln1.b0(o7lVar, 0.0f, 0.0f, 0.0f, 0.0f, 0L, rwvVar, 518143);
    }

    public static final o7l j(o7l o7lVar) {
        return ln1.b0(o7lVar, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, 520191);
    }

    public static final jn4 k(String str) {
        evd evdVar = c2x.a;
        return new jn4(c2x.c, ckl.e(str));
    }

    public static nhl l() {
        long[] jArr = juu.a;
        return new nhl();
    }

    public static yf5 m(String str, String str2) {
        vt2 vt2Var = new vt2(str, str2);
        xf5 xf5VarB = yf5.b(vt2.class);
        xf5VarB.e = true;
        xf5VarB.f = new wf5(vt2Var, (byte) 0);
        return xf5VarB.b();
    }

    public static final cp00 n(pp00 pp00Var, o210 o210Var, String str, rk5 rk5Var, int i, int i2) {
        bp00 bp00Var;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zH = ((wce) rk5Var).h(pp00Var);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = new cp00(pp00Var, o210Var, str);
            wceVar.R0(objO0);
        }
        cp00 cp00Var = (cp00) objO0;
        boolean zH2 = wceVar.h(pp00Var) | wceVar.j(cp00Var);
        Object objO1 = wceVar.o0();
        if (zH2 || objO1 == pk5Var) {
            objO1 = new um2(pp00Var, cp00Var, (byte) 22);
            wceVar.R0(objO1);
        }
        isg.f(cp00Var, (Function1) objO1, wceVar);
        if (pp00Var.i() && (bp00Var = (bp00) ((nqw) cp00Var.b).getValue()) != null) {
            pp00 pp00Var2 = cp00Var.c;
            bp00Var.b.h(bp00Var.d.invoke(pp00Var2.f().b()), bp00Var.d.invoke(pp00Var2.f().a()), (u2d) bp00Var.c.invoke(pp00Var2.f()));
        }
        return cp00Var;
    }

    public static final void o(File file) throws IOException {
        if (file.exists() || file.mkdirs() || file.isDirectory()) {
            return;
        }
        k530.n(rr4.i(file, "Could not create directory at "));
    }

    public static final fct p(Throwable th) {
        th.getClass();
        return new fct(th);
    }

    public static AccessToken q(JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt("version") > 1) {
            lr6.k("Unknown AccessToken serialization format.");
            return null;
        }
        String string = jSONObject.getString("token");
        Date date = new Date(jSONObject.getLong("expires_at"));
        JSONArray jSONArray = jSONObject.getJSONArray("permissions");
        JSONArray jSONArray2 = jSONObject.getJSONArray("declined_permissions");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("expired_permissions");
        Date date2 = new Date(jSONObject.getLong("last_refresh"));
        String string2 = jSONObject.getString("source");
        string2.getClass();
        i7 i7VarValueOf = i7.valueOf(string2);
        String string3 = jSONObject.getString("application_id");
        String string4 = jSONObject.getString("user_id");
        Date date3 = new Date(jSONObject.optLong("data_access_expiration_time", 0L));
        String strOptString = jSONObject.optString("graph_domain", null);
        string.getClass();
        string3.getClass();
        string4.getClass();
        jSONArray.getClass();
        ArrayList arrayListE0 = bb20.e0(jSONArray);
        jSONArray2.getClass();
        return new AccessToken(string, string3, string4, arrayListE0, bb20.e0(jSONArray2), jSONArrayOptJSONArray == null ? new ArrayList() : bb20.e0(jSONArrayOptJSONArray), i7VarValueOf, date, date2, date3, strOptString);
    }

    public static final ip00 r(pp00 pp00Var, Object obj, Object obj2, u2d u2dVar, o210 o210Var, rk5 rk5Var, int i) {
        boolean zH = ((wce) rk5Var).h(pp00Var);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            try {
                af1 af1Var = (af1) o210Var.a.invoke(obj2);
                af1Var.d();
                ip00 ip00Var = new ip00(pp00Var, obj, af1Var, o210Var);
                eo1.H(wpwVarV, wpwVarC, function1E);
                wceVar.R0(ip00Var);
                objO0 = ip00Var;
            } catch (Throwable th) {
                eo1.H(wpwVarV, wpwVarC, function1E);
                throw th;
            }
        }
        ip00 ip00Var2 = (ip00) objO0;
        c(pp00Var, ip00Var2, obj, obj2, u2dVar, wceVar, 0);
        boolean zH2 = wceVar.h(pp00Var) | wceVar.h(ip00Var2);
        Object objO1 = wceVar.o0();
        if (zH2 || objO1 == pk5Var) {
            objO1 = new um2(pp00Var, ip00Var2, (byte) 23);
            wceVar.R0(objO1);
        }
        isg.f(ip00Var2, (Function1) objO1, wceVar);
        return ip00Var2;
    }

    public static yf5 s(String str, rbc rbcVar) {
        xf5 xf5VarB = yf5.b(vt2.class);
        xf5VarB.e = true;
        xf5VarB.a(p39.c(Context.class));
        xf5VarB.f = new tg5(str, rbcVar, (byte) 4);
        return xf5VarB.b();
    }

    public static final int t(Cursor cursor, String str) {
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        return -1;
    }

    public static final int u(Cursor cursor, String str) {
        String strH;
        cursor.getClass();
        int iT = t(cursor, str);
        if (iT >= 0) {
            return iT;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            columnNames.getClass();
            strH = w52.H(columnNames, null, null, null, null, 63);
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            strH = "unknown";
        }
        k530.l(u.j("column '", str, "' does not exist. Available columns: ", strH));
        return 0;
    }

    public static float v(String[] strArr, int i) {
        float f2 = Float.parseFloat(strArr[i]);
        if (f2 >= 0.0f && f2 <= 1.0f) {
            return f2;
        }
        ktg.j("Motion easing control point value must be between 0 and 1; instead got: ", f2);
        return 0.0f;
    }

    public static AccessToken w() {
        return (AccessToken) g7.g.I().d;
    }

    public static final Object x(znk znkVar) {
        Object objR = znkVar.r();
        muh muhVar = objR instanceof muh ? (muh) objR : null;
        if (muhVar != null) {
            return muhVar.d0();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y(xr9 xr9Var) {
        if (((n7l) xr9Var).b.o) {
            ln1.w0(xr9Var, 1).p1();
        }
    }

    public static final LinkedHashMap z(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iA = rjk.a(jz4.q(10, setEntrySet));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap2.put(entry.getValue(), entry.getKey());
        }
        return linkedHashMap2;
    }
}
