package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.joran.action.ActionConst;
import com.qazaqtour.qazaqtour.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class o41 {
    public static final pq8 c;
    public static final pq8 d;
    public static final pq8 e;
    public static final bm3 a = new bm3();
    public static final Object b = new Object();
    public static final zis f = new zis(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final pu10 g = new pu10(18);
    public static final pu10 h = new pu10(19);
    public static final pu10 i = new pu10(20);
    public static final pu10 j = new pu10(21);
    public static final pu10 k = new pu10(22);

    static {
        byte b2 = 4;
        c = new pq8(ActionConst.NULL, b2);
        d = new pq8("UNINITIALIZED", b2);
        e = new pq8("DONE", b2);
    }

    public static boolean A() {
        try {
            if (a41.l2 == null) {
                a41.l2 = Class.forName("android.os.SystemProperties");
            }
            Method declaredMethod = a41.m2;
            if (declaredMethod == null) {
                Class cls = a41.l2;
                declaredMethod = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                a41.m2 = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return Intrinsics.f(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final long B(rgv rgvVar, long j2, kfv kfvVar) {
        guh guhVarD;
        guh guhVarE;
        int iA;
        float fC;
        sfl sflVarC = rgvVar.c(kfvVar);
        if (sflVarC == null || (guhVarD = rgvVar.d()) == null || (guhVarE = sflVarC.e()) == null || (iA = kfvVar.a()) > sflVarC.c()) {
            return 9205357640488583168L;
        }
        z1o z1oVarF = rgvVar.f();
        z1oVarF.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (guhVarE.w(guhVarD, z1oVarF.a) >> 32));
        long jH = sflVarC.h(iA);
        if (tny.c(jH)) {
            fC = sflVarC.f(iA);
        } else {
            float f2 = sflVarC.f((int) (jH >> 32));
            float fG = sflVarC.g(((int) (jH & 4294967295L)) - 1);
            fC = ixr.c(fIntBitsToFloat, Math.min(f2, fG), Math.max(f2, fG));
        }
        if (fC == -1.0f) {
            return 9205357640488583168L;
        }
        if (!uug.a(j2, 0L) && Math.abs(fIntBitsToFloat - fC) > ((int) (j2 >> 32)) / 2) {
            return 9205357640488583168L;
        }
        float fA = sflVarC.a(iA);
        if (fA == -1.0f) {
            return 9205357640488583168L;
        }
        return guhVarD.w(guhVarE, (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L));
    }

    public static Intent C(mk1 mk1Var) {
        Intent parentActivityIntent = mk1Var.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strE = E(mk1Var, mk1Var.getComponentName());
            if (strE == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(mk1Var, strE);
            try {
                return E(mk1Var, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strE + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static Intent D(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strE = E(context, componentName);
        if (strE == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strE);
        return E(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String E(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final qvq F(View view) {
        qvq qvqVar = (qvq) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (qvqVar != null) {
            return qvqVar;
        }
        qvq qvqVar2 = new qvq();
        view.setTag(R.id.pooling_container_listener_holder_tag, qvqVar2);
        return qvqVar2;
    }

    public static final String G(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.n(AndroidCompositionLocals_androidKt.a);
        Resources resources = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources();
        if (i2 == 0) {
            return resources.getString(R.string.navigation_menu);
        }
        if (i2 == 1) {
            return resources.getString(R.string.close_drawer);
        }
        if (i2 == 2) {
            return resources.getString(R.string.close_sheet);
        }
        if (i2 == 3) {
            return resources.getString(R.string.default_error_message);
        }
        if (i2 == 4) {
            return resources.getString(R.string.dropdown_menu);
        }
        if (i2 == 5) {
            return resources.getString(R.string.range_start);
        }
        if (i2 == 6) {
            return resources.getString(R.string.range_end);
        }
        return i2 == 7 ? resources.getString(R.string.mc2_snackbar_pane_title) : "";
    }

    public static q0e H(rz1 rz1Var, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        q0e q0eVar = rz1Var.b;
        if (q0eVar != null && Intrinsics.f(q0eVar.b, sQLiteDatabase)) {
            return q0eVar;
        }
        q0e q0eVar2 = new q0e(sQLiteDatabase);
        rz1Var.b = q0eVar2;
        return q0eVar2;
    }

    public static final o7l I(o7l o7lVar) {
        return o7lVar.d(new s3y(j));
    }

    public static final float[] J(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = rr4.a(f3, f10, f4 * f9, f14);
        fArr2[4] = rr4.a(f4, f8, f10 * f2, f14);
        fArr2[5] = rr4.a(f2, f9, f8 * f3, f14);
        fArr2[6] = rr4.a(f4, f6, f3 * f7, f14);
        fArr2[7] = rr4.a(f2, f7, f4 * f5, f14);
        fArr2[8] = rr4.a(f3, f5, f2 * f6, f14);
        return fArr2;
    }

    public static final boolean K(Context context) {
        context.getClass();
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final float[] M(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f2 = fArr[0] * fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        fArr3[0] = (f5 * f6) + (f3 * f4) + f2;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = f10 * f6;
        fArr3[1] = f11 + (f4 * f9) + (f7 * f8);
        float f12 = fArr[2] * f8;
        float f13 = fArr[5];
        float f14 = (fArr2[1] * f13) + f12;
        float f15 = fArr[8];
        fArr3[2] = (f6 * f15) + f14;
        float f16 = fArr[0];
        float f17 = fArr2[3] * f16;
        float f18 = fArr2[4];
        float f19 = (f3 * f18) + f17;
        float f20 = fArr2[5];
        fArr3[3] = (f5 * f20) + f19;
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        fArr3[4] = (f10 * f20) + f23 + (f21 * f22);
        float f24 = fArr[2];
        float f25 = f20 * f15;
        fArr3[5] = f25 + (f13 * fArr2[4]) + (f22 * f24);
        float f26 = f16 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        fArr3[6] = (f5 * f30) + f29;
        float f31 = fArr2[6];
        float f32 = f10 * f30;
        fArr3[7] = f32 + (fArr[4] * f28) + (f21 * f31);
        float f33 = f15 * f30;
        fArr3[8] = f33 + (fArr[5] * fArr2[7]) + (f24 * f31);
        return fArr3;
    }

    public static final float[] N(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        return fArr2;
    }

    public static final o7l O(o7l o7lVar) {
        return o7lVar.d(new s3y(k));
    }

    public static final boolean P(String str) {
        str.getClass();
        return (Intrinsics.f(str, "GET") || Intrinsics.f(str, "HEAD")) ? false : true;
    }

    public static final void Q(float[] fArr, float[] fArr2) {
        float fV = v(0, 0, fArr2, fArr);
        float fV2 = v(0, 1, fArr2, fArr);
        float fV3 = v(0, 2, fArr2, fArr);
        float fV4 = v(0, 3, fArr2, fArr);
        float fV5 = v(1, 0, fArr2, fArr);
        float fV6 = v(1, 1, fArr2, fArr);
        float fV7 = v(1, 2, fArr2, fArr);
        float fV8 = v(1, 3, fArr2, fArr);
        float fV9 = v(2, 0, fArr2, fArr);
        float fV10 = v(2, 1, fArr2, fArr);
        float fV11 = v(2, 2, fArr2, fArr);
        float fV12 = v(2, 3, fArr2, fArr);
        float fV13 = v(3, 0, fArr2, fArr);
        float fV14 = v(3, 1, fArr2, fArr);
        float fV15 = v(3, 2, fArr2, fArr);
        float fV16 = v(3, 3, fArr2, fArr);
        fArr[0] = fV;
        fArr[1] = fV2;
        fArr[2] = fV3;
        fArr[3] = fV4;
        fArr[4] = fV5;
        fArr[5] = fV6;
        fArr[6] = fV7;
        fArr[7] = fV8;
        fArr[8] = fV9;
        fArr[9] = fV10;
        fArr[10] = fV11;
        fArr[11] = fV12;
        fArr[12] = fV13;
        fArr[13] = fV14;
        fArr[14] = fV15;
        fArr[15] = fV16;
    }

    public static final hxh R(opv opvVar, c5h c5hVar) {
        opvVar.getClass();
        c5hVar.getClass();
        return new hxh(opvVar, c5hVar, false);
    }

    public static final de5 S(CoroutineContext coroutineContext, Function2 function2) {
        if (coroutineContext.get(hct.j) == null) {
            return new de5(new ueu(coroutineContext, function2), (byte) 1);
        }
        bwm.s(coroutineContext, "Completable context cannot contain job in it. Its lifecycle should be managed via Disposable handle. Had ");
        return null;
    }

    public static final o7l T(o7l o7lVar) {
        return o7lVar.d(new s3y(g));
    }

    public static Object U(ydv ydvVar, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = list.size() - 1;
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) list.get(i2);
            if (str == null) {
                return null;
            }
            Object objA = ydvVar.a(str);
            if (objA instanceof ydv) {
                ydvVar = (ydv) objA;
            } else {
                if (!(objA instanceof Map)) {
                    return null;
                }
                ydvVar = new gev((Map) objA);
            }
        }
        String str2 = (String) list.get(list.size() - 1);
        if (str2 == null) {
            return null;
        }
        return ydvVar.a(str2);
    }

    public static final long X(zis zisVar) {
        float f2 = zisVar.c - zisVar.a;
        return (((long) Float.floatToRawIntBits(zisVar.d - zisVar.b)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final o7l Y(o7l o7lVar) {
        return o7lVar.d(new s3y(i));
    }

    public static final o7l Z(o7l o7lVar) {
        return o7lVar.d(new s3y(h));
    }

    public static final void a(int i2, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-932836462);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            e78.d(wceVar, yg8.x(o7lVar, function1));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o74(o7lVar, function1, i2, b2);
        }
    }

    public static final Rect a0(qug qugVar) {
        return new Rect(qugVar.c(), qugVar.e(), qugVar.d(), qugVar.a());
    }

    public static final long b(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final Rect b0(zis zisVar) {
        return new Rect((int) zisVar.a, (int) zisVar.b, (int) zisVar.c, (int) zisVar.d);
    }

    public static h05 c(h05 h05Var) {
        o230 o230Var = oo3.d;
        if (p45.E(h05Var.b, 12884901888L)) {
            aut autVar = (aut) h05Var;
            o230 o230Var2 = autVar.d;
            if (!k(o230Var2, o230Var)) {
                return new aut(autVar.a, autVar.h, o230Var, M(i(wp.c.b, o230Var2.a(), o230Var.a()), autVar.i), autVar.k, autVar.n, autVar.e, autVar.f, autVar.g, -1);
            }
        }
        return h05Var;
    }

    public static final RectF c0(zis zisVar) {
        return new RectF(zisVar.a, zisVar.b, zisVar.c, zisVar.d);
    }

    public static final void d(v71 v71Var, p45 p45Var) {
        if (p45Var instanceof jeo) {
            v71.b(v71Var, ((jeo) p45Var).i);
            return;
        }
        if (p45Var instanceof keo) {
            v71.c(v71Var, ((keo) p45Var).i);
        } else if (p45Var instanceof ieo) {
            v71.a(v71Var, ((ieo) p45Var).i);
        } else {
            k530.a();
        }
    }

    public static final zis d0(RectF rectF) {
        return new zis(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final boolean e(byte[] bArr, int i2, int i3, int i4, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5 + i2] != bArr2[i5 + i3]) {
                return false;
            }
        }
        return true;
    }

    public static final String e0(byte b2) {
        char[] cArr = p45.b;
        return new String(new char[]{cArr[(b2 >> 4) & 15], cArr[b2 & 15]});
    }

    public static final Long f(long j2) {
        return new Long(j2);
    }

    public static final String f0(int i2) {
        if (i2 == 0) {
            return "0";
        }
        char[] cArr = p45.b;
        int i3 = 0;
        char[] cArr2 = {cArr[(i2 >> 28) & 15], cArr[(i2 >> 24) & 15], cArr[(i2 >> 20) & 15], cArr[(i2 >> 16) & 15], cArr[(i2 >> 12) & 15], cArr[(i2 >> 8) & 15], cArr[(i2 >> 4) & 15], cArr[i2 & 15]};
        while (i3 < 8 && cArr2[i3] == '0') {
            i3++;
        }
        return c.i(cArr2, i3, 8);
    }

    public static final void g(View view) {
        view.getClass();
        olv olvVarA = slv.a(new uk20(view, null));
        while (olvVarA.hasNext()) {
            ArrayList arrayList = F((View) olvVarA.next()).a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (-1 < size) {
                    ((vj20) arrayList.get(size)).a.e();
                }
            }
        }
    }

    public static JSONArray g0(JSONArray jSONArray) throws JSONException {
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = jSONArray.get(i2);
            if (obj.getClass().equals(String.class)) {
                String strSubstring = (String) obj;
                if (strSubstring.length() > 1024) {
                    strSubstring = strSubstring.substring(0, 1024);
                }
                jSONArray.put(i2, strSubstring);
            } else if (obj.getClass().equals(JSONObject.class)) {
                jSONArray.put(i2, h0((JSONObject) obj));
            } else if (obj.getClass().equals(JSONArray.class)) {
                JSONArray jSONArray2 = (JSONArray) obj;
                g0(jSONArray2);
                jSONArray.put(i2, jSONArray2);
            }
        }
        return jSONArray;
    }

    public static final void h(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            StringBuilder sbP = fbu.p(j2, "size=", " offset=");
            sbP.append(j3);
            sbP.append(" byteCount=");
            sbP.append(j4);
            throw new ArrayIndexOutOfBoundsException(sbP.toString());
        }
    }

    public static JSONObject h0(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        if (jSONObject.length() > 1024) {
            k530.l("Too many properties (more than 1024) in JSON");
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            String str = next;
            try {
                Object obj = jSONObject.get(str);
                if (obj.getClass().equals(String.class)) {
                    String strSubstring = (String) obj;
                    if (strSubstring.length() > 1024) {
                        strSubstring = strSubstring.substring(0, 1024);
                    }
                    jSONObject.put(str, strSubstring);
                } else if (obj.getClass().equals(JSONObject.class)) {
                    jSONObject.put(str, h0((JSONObject) obj));
                } else if (obj.getClass().equals(JSONArray.class)) {
                    JSONArray jSONArray = (JSONArray) obj;
                    g0(jSONArray);
                    jSONObject.put(str, jSONArray);
                }
            } catch (JSONException unused) {
                k530.l("JSON parsing error. Too long (> 1024 chars) or invalid JSON");
                return null;
            }
        }
        return jSONObject;
    }

    public static final float[] i(float[] fArr, float[] fArr2, float[] fArr3) {
        N(fArr, fArr2);
        N(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrJ = J(fArr);
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return M(fArrJ, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    public static final zis i0(guh guhVar) {
        zis zisVarK = szr.k(guhVar, true);
        long jN = guhVar.n(zisVarK.e());
        float f2 = zisVarK.c;
        float f3 = zisVarK.d;
        return cn1.d(jN, guhVar.n((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L)));
    }

    public static int j(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public static final boolean k(o230 o230Var, o230 o230Var2) {
        if (o230Var == o230Var2) {
            return true;
        }
        return Math.abs(o230Var.a - o230Var2.a) < 0.001f && Math.abs(o230Var.b - o230Var2.b) < 0.001f;
    }

    public static final boolean l(View view, View view2) {
        if (view2.equals(view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    public static final boolean m(zis zisVar, long j2) {
        float f2 = zisVar.a;
        float f3 = zisVar.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        if (f2 > fIntBitsToFloat || fIntBitsToFloat > f3) {
            return false;
        }
        float f4 = zisVar.b;
        float f5 = zisVar.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return f4 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f5;
    }

    public static final af1 n(af1 af1Var) {
        af1 af1VarC = af1Var.c();
        int iB = af1VarC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            af1VarC.e(i2, af1Var.a(i2));
        }
        return af1VarC;
    }

    public static rqd o(Context context) {
        ProviderInfo providerInfo;
        pqd pqdVar;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        oo3.C(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            pqdVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                pqdVar = new pqd(str, str2, "emojicompat-emoji-font", null, null, Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                pqdVar = null;
            }
        }
        if (pqdVar == null) {
            return null;
        }
        return new rqd(new qqd(context, pqdVar));
    }

    public static final o66 p(h05 h05Var, h05 h05Var2) {
        if (h05Var == h05Var2) {
            return new m66(h05Var, h05Var, 1);
        }
        return (p45.E(h05Var.b, 12884901888L) && p45.E(h05Var2.b, 12884901888L)) ? new n66((aut) h05Var, (aut) h05Var2) : new o66(h05Var, h05Var2, 0);
    }

    public static tpi q(Looper looper, Object obj, String str) {
        cn1.y(obj, "Listener must not be null");
        cn1.y(looper, "Looper must not be null");
        cn1.y(str, "Listener type must not be null");
        return new tpi(looper, obj, str);
    }

    public static tpi r(Object obj, String str, Executor executor) {
        cn1.y(obj, "Listener must not be null");
        cn1.y(executor, "Executor must not be null");
        return new tpi(obj, str, executor);
    }

    public static rpi s(Object obj, String str) {
        cn1.y(obj, "Listener must not be null");
        cn1.v(str, "Listener type must not be empty");
        return new rpi(obj, str);
    }

    public static final ycd t(ycd ycdVar, long j2) {
        if (j2 >= 0) {
            return j2 == 0 ? ycdVar : new gv6(new qdd(new ul3(j2, (byte) 1), ycdVar, null), (byte) 1);
        }
        k530.l("Debounce timeout should not be negative");
        return null;
    }

    public static final ycd u(ycd ycdVar, long j2) {
        return t(ycdVar, cn1.n0(j2));
    }

    public static final float v(int i2, int i3, float[] fArr, float[] fArr2) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    public static final o7l w(o7l o7lVar, boolean z, lgl lglVar) {
        return o7lVar.d(z ? new lnd(lglVar) : l7l.b);
    }

    public static /* synthetic */ o7l x(o7l o7lVar, lgl lglVar, int i2) {
        if ((i2 & 2) != 0) {
            lglVar = null;
        }
        return w(o7lVar, true, lglVar);
    }

    public static final long y(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public abstract boolean L();

    public abstract void V(boolean z);

    public abstract void W(boolean z);

    public abstract TransformationMethod j0(TransformationMethod transformationMethod);

    public abstract InputFilter[] z(InputFilter[] inputFilterArr);
}
