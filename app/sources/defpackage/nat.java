package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.system.ErrnoException;
import android.system.Os;
import android.util.Log;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class nat {
    public static final gh5 b;
    public static final gh5 d;
    public static final r610 j;
    public static final r610 k;
    public static final r610 m;
    public static final cyg o;
    public static final cyg p;
    public static final i650 u;
    public static final gh5 a = new gh5(false, -1025522861, new if4(28));
    public static final gh5 c = new gh5(false, -1131304649, new xh5(17));
    public static final gh5 e = new gh5(false, -1070843984, new li5(21));
    public static final gh5 f = new gh5(false, 637359207, new li5(22));
    public static final gh5 g = new gh5(false, -1014545817, new li5(23));
    public static final r610 h = new r610(true, 5);
    public static final r610 i = new r610(1 == true ? 1 : 0, 1 == true ? 1 : 0);
    public static final r610 l = new r610(1 == true ? 1 : 0, 4);
    public static final r610 n = new r610(0 == true ? 1 : 0, 7);
    public static final cyg q = new cyg(1 == true ? 1 : 0, 0 == true ? 1 : 0);
    public static final cyg r = new cyg(1 == true ? 1 : 0, 1 == true ? 1 : 0);
    public static final bpy s = new bpy(R.string.visitations_dropdown_by_day);
    public static final bpy t = new bpy(R.string.visitations_dropdown_by_month);

    /* JADX WARN: Multi-variable type inference failed */
    static {
        byte b2 = 16;
        b = new gh5(false, 281966631, new xh5(b2));
        byte b3 = 6;
        d = new gh5(false, -2022927499, new hi5(b3));
        byte b4 = 3;
        j = new r610(false, b4);
        byte b5 = 2;
        k = new r610(1 == true ? 1 : 0, b5);
        m = new r610(1 == true ? 1 : 0, b3);
        o = new cyg(1 == true ? 1 : 0, b5);
        p = new cyg(1 == true ? 1 : 0, b4);
        u = new i650(b2);
    }

    public static final rce A(s01 s01Var) {
        rce rceVar = s01Var instanceof rce ? (rce) s01Var : null;
        if (rceVar != null) {
            return rceVar;
        }
        wk5.b("Inconsistent composition");
        lr6.f();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    public static boolean B(int i2, Rect rect, Rect rect2, Rect rect3) {
        int iR;
        int i3;
        int i4;
        boolean zC = C(i2, rect, rect2);
        if (!C(i2, rect, rect3) && zC) {
            if (i2 != 17) {
                if (i2 != 33) {
                    if (i2 != 66) {
                        if (i2 != 130) {
                            k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            return false;
                        }
                        if (rect.bottom <= rect3.top) {
                            if (i2 != 17 && i2 != 66) {
                                iR = R(i2, rect, rect2);
                                if (i2 != 17) {
                                    i3 = rect.left;
                                    i4 = rect3.left;
                                } else if (i2 != 33) {
                                    i3 = rect.top;
                                    i4 = rect3.top;
                                } else if (i2 != 66) {
                                    i3 = rect3.right;
                                    i4 = rect.right;
                                } else {
                                    if (i2 == 130) {
                                        k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                        return false;
                                    }
                                    i3 = rect3.bottom;
                                    i4 = rect.bottom;
                                }
                                if (iR < Math.max(1, i3 - i4)) {
                                }
                            }
                        }
                    } else if (rect.right <= rect3.left) {
                        if (i2 != 17) {
                            iR = R(i2, rect, rect2);
                            if (i2 != 17) {
                                i3 = rect.left;
                                i4 = rect3.left;
                            } else if (i2 != 33) {
                                i3 = rect.top;
                                i4 = rect3.top;
                            } else if (i2 != 66) {
                                i3 = rect3.right;
                                i4 = rect.right;
                            } else {
                                if (i2 == 130) {
                                    k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                    return false;
                                }
                                i3 = rect3.bottom;
                                i4 = rect.bottom;
                            }
                            if (iR < Math.max(1, i3 - i4)) {
                            }
                        }
                    }
                } else if (rect.top >= rect3.bottom) {
                    if (i2 != 17) {
                        iR = R(i2, rect, rect2);
                        if (i2 != 17) {
                            i3 = rect.left;
                            i4 = rect3.left;
                        } else if (i2 != 33) {
                            i3 = rect.top;
                            i4 = rect3.top;
                        } else if (i2 != 66) {
                            i3 = rect3.right;
                            i4 = rect.right;
                        } else {
                            if (i2 == 130) {
                                k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                return false;
                            }
                            i3 = rect3.bottom;
                            i4 = rect.bottom;
                        }
                        if (iR < Math.max(1, i3 - i4)) {
                        }
                    }
                }
            } else if (rect.left >= rect3.right) {
                if (i2 != 17) {
                    iR = R(i2, rect, rect2);
                    if (i2 != 17) {
                        i3 = rect.left;
                        i4 = rect3.left;
                    } else if (i2 != 33) {
                        i3 = rect.top;
                        i4 = rect3.top;
                    } else if (i2 != 66) {
                        i3 = rect3.right;
                        i4 = rect.right;
                    } else {
                        if (i2 == 130) {
                            k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            return false;
                        }
                        i3 = rect3.bottom;
                        i4 = rect.bottom;
                    }
                    if (iR < Math.max(1, i3 - i4)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0025  */
    public static boolean C(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                } else if (rect2.bottom < rect.top) {
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
        } else if (rect2.bottom < rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public static void D(FileDescriptor fileDescriptor) {
        try {
            Os.close(fileDescriptor);
        } catch (ErrnoException e2) {
            Log.e("ExifInterfaceUtils", "Error closing fd.", e2);
        }
    }

    public static void E(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] F(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            jArr[i2] = iArr[i2];
        }
        return jArr;
    }

    public static void G(e1b e1bVar, OutputStream outputStream, int i2) throws IOException {
        byte[] bArr = new byte[8192];
        while (i2 > 0) {
            int iMin = Math.min(i2, 8192);
            int i3 = e1bVar.read(bArr, 0, iMin);
            if (i3 != iMin) {
                k530.n("Failed to copy the given amount of bytes from the inputstream to the output stream.");
                return;
            } else {
                i2 -= i3;
                outputStream.write(bArr, 0, i3);
            }
        }
    }

    public static void H(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i2);
            }
        }
    }

    public static Object I(Class cls) {
        String name;
        String str;
        Package r0 = cls.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace(CoreConstants.DOT, '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            if (name.length() == 0) {
                str = strConcat;
            } else {
                str = name + CoreConstants.DOT + strConcat;
            }
            Class<?> cls2 = Class.forName(str, true, cls.getClassLoader());
            cls2.getClass();
            return cls2.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot access the constructor " + cls.getCanonicalName(), e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName(), e4);
        }
    }

    public static hg1 J(zg1 zg1Var, evd evdVar) {
        Object next;
        evdVar.getClass();
        Iterator it = zg1Var.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((hg1) next).e(), evdVar)) {
                return (hg1) next;
            }
        }
        next = null;
        return (hg1) next;
    }

    public static hc9 K(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("event_name", "");
        strOptString.getClass();
        bqj bqjVarB = null;
        if (!StringsKt.T(strOptString)) {
            double dOptDouble = jSONObject.optDouble(RtspHeaders.Values.TIME, Double.NaN);
            if (!Double.isNaN(dOptDouble)) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_properties");
                if (jSONObjectOptJSONObject != null) {
                    bqj bqjVar = new bqj();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    itKeys.getClass();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        bqjVar.put(next, L(jSONObjectOptJSONObject.opt(next)));
                    }
                    bqjVarB = bqjVar.b();
                }
                return new hc9(strOptString, dOptDouble, bqjVarB);
            }
        }
        return null;
    }

    public static Object L(Object obj) {
        if (Intrinsics.f(obj, JSONObject.NULL)) {
            return null;
        }
        if (obj instanceof JSONObject) {
            bqj bqjVar = new bqj();
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            itKeys.getClass();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bqjVar.put(next, L(jSONObject.get(next)));
            }
            return bqjVar.b();
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        vei veiVarB = a.b();
        JSONArray jSONArray = (JSONArray) obj;
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            veiVarB.add(L(jSONArray.get(i2)));
        }
        return a.a(veiVarB);
    }

    public static String M(String str, String str2) {
        return u.k("ALTER TABLE ", str, " ADD COLUMN ", str2, " STRING NULL");
    }

    public static w66 N() {
        return w66.b;
    }

    public static boolean O(zg1 zg1Var, evd evdVar) {
        evdVar.getClass();
        return zg1Var.B0(evdVar) != null;
    }

    public static final zg2 P(eg2 eg2Var) {
        eg2Var.getClass();
        if (eg2Var.equals(bg2.b)) {
            return new zg2(new bpy(R.string.auth_header_default), null, 10);
        }
        if (eg2Var.equals(yf2.b)) {
            return new zg2(new bpy(R.string.auth_email_header), null, 6);
        }
        if (eg2Var.equals(cg2.b)) {
            return new zg2(new bpy(R.string.auth_welcome_back), null, 14);
        }
        if (eg2Var.equals(dg2.b)) {
            return new zg2(new bpy(R.string.signup_password_prompt), null, 14);
        }
        if (eg2Var.equals(zf2.b)) {
            return new zg2(new bpy(R.string.auth_name_prompt), null, 14);
        }
        if (eg2Var.equals(ag2.b)) {
            return new zg2(new bpy(R.string.button_forgot_password), new bpy(R.string.forgot_password_help_text), 12);
        }
        k530.a();
        return null;
    }

    public static boolean Q(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 > i4 || rect.left >= i4) && rect.left > rect2.left) {
                return true;
            }
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 > i6 || rect.top >= i6) && rect.top > rect2.top) {
                return true;
            }
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                return true;
            }
        } else {
            if (i2 != 130) {
                k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public static int R(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    public static int S(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static boolean T(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] == bArr2[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    public static Object U(Object obj) throws JSONException {
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return obj;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                jSONArray.put(U(it.next()));
            }
            return jSONArray;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof String) {
                jSONObject.put((String) key, U(value));
            }
        }
        return jSONObject;
    }

    public static final ArrayList V(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new vz4(uq50.c(((Number) ((Pair) it.next()).c).longValue())));
        }
        return arrayList;
    }

    public static final ke0 W(ay ayVar) {
        ayVar.getClass();
        int i2 = cy.a[ayVar.ordinal()];
        if (i2 == 1) {
            return ke0.Continue;
        }
        if (i2 == 2) {
            return ke0.Continue;
        }
        if (i2 == 3) {
            return ke0.Continue;
        }
        if (i2 == 4) {
            return ke0.Continue;
        }
        if (i2 == 5) {
            return null;
        }
        k530.a();
        return null;
    }

    public static final me0 X(ay ayVar) {
        ayVar.getClass();
        int i2 = cy.a[ayVar.ordinal()];
        if (i2 == 1) {
            return me0.AddedAsCollaborator;
        }
        if (i2 == 2) {
            return me0.LinkExpired;
        }
        if (i2 == 3) {
            return me0.FullList;
        }
        if (i2 == 4) {
            return me0.Transferred;
        }
        if (i2 == 5) {
            return null;
        }
        k530.a();
        return null;
    }

    public static final void a(h0p h0pVar, w820 w820Var, ufx ufxVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        h0pVar.getClass();
        w820Var.getClass();
        ufxVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1386755380);
        int i3 = i2 | (wceVar.h(h0pVar) ? 4 : 2) | (wceVar.h(w820Var) ? 32 : 16) | (wceVar.h(ufxVar) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            ub ubVar = w820Var.c;
            tfg tfgVarB = ubVar.b();
            o7l o7lVarH0 = ut3.H0(phw.d(o7lVar, 1.0f), 0.0f, 24.0f, 1);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            e78.d(wceVar, phw.g(l7l.b, 105.0f));
            vlf.u.y(new bpy(R.string.achievements_title), new e0g(jy9.p), null, ufxVar, riy.Size400, null, null, 0, 0, null, wceVar, ((i3 << 3) & 7168) | 24576, 0, 996);
            wceVar = wceVar;
            keh.f(ubVar, null, uq50.o0(200, 0, null, 6), null, szr.K(1502410433, wceVar, new lb((Object) h0pVar, (Object) tfgVarB, (Object) ufxVar, (Object) w820Var, (Object) function1, (byte) 0)), wceVar, 24960, 10);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(h0pVar, w820Var, ufxVar, function1, o7lVar, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0142  */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:86:0x016a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0172  */
    /* JADX WARN: Code duplicated, block: B:89:0x0176  */
    /* JADX WARN: Code duplicated, block: B:91:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x0185  */
    /* JADX WARN: Code duplicated, block: B:95:0x0198  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a7  */
    public static final void b(Bitmap bitmap, o7l o7lVar, zh6 zh6Var, fp9 fp9Var, pf3 pf3Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        fp9 fp9Var2;
        pf3 pf3Var2;
        boolean z;
        wce wceVar;
        zh6 zh6Var2;
        pf3 pf3Var3;
        fp9 fp9Var3;
        f6s f6sVarE;
        fp9 fp9Var4;
        int i5;
        pf3 pf3Var4;
        zh6 zh6Var3;
        Context context;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        Float fValueOf;
        float fFloatValue;
        int iCeil;
        boolean zJ;
        Object objO1;
        l61 l61Var;
        zh6 zh6Var4;
        o7l o7lVarS;
        int i6;
        Bitmap bitmap2 = bitmap;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1388157251);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.j(bitmap2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 32 : 16;
        }
        int i7 = i4 | 3456;
        int i8 = i3 & 16;
        if (i8 == 0) {
            if ((i2 & 24576) == 0) {
                fp9Var2 = fp9Var;
                i7 |= wceVar2.h(fp9Var2) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    pf3Var2 = pf3Var;
                    if (wceVar2.h(pf3Var2)) {
                        i6 = 131072;
                    }
                    i7 |= i6;
                } else {
                    pf3Var2 = pf3Var;
                }
                i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                i7 |= i6;
            } else {
                pf3Var2 = pf3Var;
            }
            if ((74899 & i7) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i7 & 1, z)) {
                wceVar2.y0();
                if ((i2 & 1) != 0 || wceVar2.R()) {
                    yh6 yh6Var = ofj.g;
                    if (i8 != 0) {
                        fp9Var2 = null;
                    }
                    if ((i3 & 32) != 0) {
                        pf3Var2 = new pf3(bb20.k);
                        i7 &= -458753;
                    }
                    fp9Var4 = fp9Var2;
                    i5 = i7;
                    pf3Var4 = pf3Var2;
                    zh6Var3 = yh6Var;
                } else {
                    wceVar2.w0();
                    if ((i3 & 32) != 0) {
                        i7 &= -458753;
                    }
                    zh6Var3 = zh6Var;
                    fp9Var4 = fp9Var2;
                    i5 = i7;
                    pf3Var4 = pf3Var2;
                }
                wceVar2.x();
                context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(null, vlf.t);
                    wceVar2.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                if (fp9Var4 == null) {
                    wceVar2.F0(1647856692);
                    wceVar2.w(false);
                    fValueOf = null;
                } else {
                    wceVar2.F0(1647856693);
                    float fX0 = ((j39) wceVar2.n(lm5.h)).x0(fp9Var4.b);
                    wceVar2.w(false);
                    fValueOf = Float.valueOf(fX0);
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                } else {
                    fFloatValue = 200.0f;
                }
                if (Intrinsics.f(pf3Var4.a, null) || fFloatValue <= 0.0f) {
                    iCeil = 0;
                } else {
                    iCeil = (int) Math.ceil(fFloatValue);
                }
                Float fValueOf2 = Float.valueOf(fFloatValue);
                Integer numValueOf = Integer.valueOf(iCeil);
                zJ = wceVar2.j(bitmap2) | wceVar2.f(iCeil) | wceVar2.j(context) | wceVar2.e(fFloatValue);
                objO1 = wceVar2.o0();
                if (zJ || objO1 == pk5Var) {
                    qf3 qf3Var = new qf3(bitmap2, context, fFloatValue, iCeil, uhlVar, null);
                    wceVar2.R0(qf3Var);
                    objO1 = qf3Var;
                }
                isg.l(bitmap2, fValueOf2, numValueOf, (Function2) objO1, wceVar2);
                l61Var = (l61) uhlVar.getValue();
                if (l61Var == null) {
                    wceVar2.F0(1648457534);
                    wceVar2.w(false);
                    wceVar = wceVar2;
                } else {
                    wceVar2.F0(1648457535);
                    if (iCeil > 0) {
                        zh6Var4 = ofj.l;
                    } else {
                        zh6Var4 = zh6Var3;
                    }
                    if (iCeil > 0) {
                        o7lVarS = vbh.S(o7lVar, new vu1(iCeil, (byte) 2));
                    } else {
                        o7lVarS = o7lVar;
                    }
                    oo3.i(l61Var, null, o7lVarS, zh6Var4, wceVar2, (i5 >> 3) & SyslogConstants.LOG_ALERT);
                    wceVar = wceVar2;
                    wceVar.w(false);
                }
                zh6Var2 = zh6Var3;
                fp9Var3 = fp9Var4;
                pf3Var3 = pf3Var4;
            } else {
                bitmap2 = bitmap2;
                wceVar = wceVar2;
                wceVar.w0();
                zh6Var2 = zh6Var;
                pf3Var3 = pf3Var2;
                fp9Var3 = fp9Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(bitmap2, o7lVar, zh6Var2, fp9Var3, pf3Var3, i2, i3, (byte) 3, false);
            }
        }
        i7 = i4 | 28032;
        fp9Var2 = fp9Var;
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                pf3Var2 = pf3Var;
                if (wceVar2.h(pf3Var2)) {
                    i6 = 131072;
                }
                i7 |= i6;
            } else {
                pf3Var2 = pf3Var;
            }
            i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            i7 |= i6;
        } else {
            pf3Var2 = pf3Var;
        }
        if ((74899 & i7) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i7 & 1, z)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                yh6 yh6Var2 = ofj.g;
                if (i8 != 0) {
                    fp9Var2 = null;
                }
                if ((i3 & 32) != 0) {
                    pf3Var2 = new pf3(bb20.k);
                    i7 &= -458753;
                }
                fp9Var4 = fp9Var2;
                i5 = i7;
                pf3Var4 = pf3Var2;
                zh6Var3 = yh6Var2;
            } else {
                yh6 yh6Var3 = ofj.g;
                if (i8 != 0) {
                    fp9Var2 = null;
                }
                if ((i3 & 32) != 0) {
                    pf3Var2 = new pf3(bb20.k);
                    i7 &= -458753;
                }
                fp9Var4 = fp9Var2;
                i5 = i7;
                pf3Var4 = pf3Var2;
                zh6Var3 = yh6Var3;
            }
            wceVar2.x();
            context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            objO0 = wceVar2.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar2.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            if (fp9Var4 == null) {
                wceVar2.F0(1647856692);
                wceVar2.w(false);
                fValueOf = null;
            } else {
                wceVar2.F0(1647856693);
                float fX1 = ((j39) wceVar2.n(lm5.h)).x0(fp9Var4.b);
                wceVar2.w(false);
                fValueOf = Float.valueOf(fX1);
            }
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 200.0f;
            }
            if (Intrinsics.f(pf3Var4.a, null)) {
                iCeil = 0;
            } else {
                iCeil = 0;
            }
            Float fValueOf3 = Float.valueOf(fFloatValue);
            Integer numValueOf2 = Integer.valueOf(iCeil);
            zJ = wceVar2.j(bitmap2) | wceVar2.f(iCeil) | wceVar2.j(context) | wceVar2.e(fFloatValue);
            objO1 = wceVar2.o0();
            if (zJ) {
                qf3 qf3Var2 = new qf3(bitmap2, context, fFloatValue, iCeil, uhlVar, null);
                wceVar2.R0(qf3Var2);
                objO1 = qf3Var2;
            } else {
                qf3 qf3Var3 = new qf3(bitmap2, context, fFloatValue, iCeil, uhlVar, null);
                wceVar2.R0(qf3Var3);
                objO1 = qf3Var3;
            }
            isg.l(bitmap2, fValueOf3, numValueOf2, (Function2) objO1, wceVar2);
            l61Var = (l61) uhlVar.getValue();
            if (l61Var == null) {
                wceVar2.F0(1648457534);
                wceVar2.w(false);
                wceVar = wceVar2;
            } else {
                wceVar2.F0(1648457535);
                if (iCeil > 0) {
                    zh6Var4 = ofj.l;
                } else {
                    zh6Var4 = zh6Var3;
                }
                if (iCeil > 0) {
                    o7lVarS = vbh.S(o7lVar, new vu1(iCeil, (byte) 2));
                } else {
                    o7lVarS = o7lVar;
                }
                oo3.i(l61Var, null, o7lVarS, zh6Var4, wceVar2, (i5 >> 3) & SyslogConstants.LOG_ALERT);
                wceVar = wceVar2;
                wceVar.w(false);
            }
            zh6Var2 = zh6Var3;
            fp9Var3 = fp9Var4;
            pf3Var3 = pf3Var4;
        } else {
            bitmap2 = bitmap2;
            wceVar = wceVar2;
            wceVar.w0();
            zh6Var2 = zh6Var;
            pf3Var3 = pf3Var2;
            fp9Var3 = fp9Var2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi(bitmap2, o7lVar, zh6Var2, fp9Var3, pf3Var3, i2, i3, (byte) 3, false);
        }
    }

    public static final void c(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1182292869);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            float fW = yg8.w(wceVar, R.dimen.space_8);
            float fW2 = yg8.w(wceVar, R.dimen.space_8);
            float fW3 = yg8.w(wceVar, R.dimen.space_24);
            float fW4 = yg8.w(wceVar, R.dimen.space_24);
            l7l l7lVar = l7l.b;
            o7l o7lVarI0 = ut3.I0(l7lVar, fW3, fW, fW4, fW2);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            chg chgVar = chg.v;
            chgVar.f(phw.n(l7lVar, qw2.Large.m634getImageSizeD9Ej5fM()), wceVar, 0);
            wceVar.w(true);
            o7l o7lVarB = phd.b(1.0f, ut3.J0(phw.c(l7lVar, 1.0f).d(new tf20(jy9.m)), 0.0f, 0.0f, yg8.w(wceVar, R.dimen.space_16), 0.0f, 11), true);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarB);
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
            chgVar.p(phw.g(phw.r(ut3.J0(l7lVar, yg8.w(wceVar, R.dimen.space_16), 0.0f, 0.0f, 0.0f, 14), ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp * 0.6f), 16.0f), wceVar, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i2, (byte) 28);
        }
    }

    public static final void d(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1693501076);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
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
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new xi4((byte) 6);
                wceVar.R0(objO0);
            }
            p45.d(null, null, null, null, null, null, false, null, (Function1) objO0, wceVar, 805306368, 511);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xx4(i2);
        }
    }

    public static final void e(qy9 qy9Var, Function1 function1, Function1 function2, Function0 function0, Function0 function3, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1795115535);
        int i3 = i2 | (wceVar.h(qy9Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            chg.y.C(new apy(qy9Var.f), null, 0.0f, 0.0f, null, null, false, null, szr.K(198962764, wceVar, new lb((Object) qy9Var, function1, (Object) function2, (Object) function3, (Object) function0, (byte) 5)), wceVar, 907542528, 190);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(qy9Var, function1, function2, function0, function3, i2);
        }
    }

    public static final void f(n030 n030Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(621821252);
        int i3 = (wceVar.h(n030Var) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            n030Var.c(wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0(n030Var, i2, HttpConstants.CR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    public static final void g(n77 n77Var, o89 o89Var, h99 h99Var, nr7 nr7Var, i6r i6rVar, boolean z, bb9 bb9Var, boolean z2, t77 t77Var, rk5 rk5Var, int i2) {
        int i3;
        n77 n77Var2;
        wce wceVar;
        Object h87Var;
        pk5 pk5Var;
        hqw hqwVar;
        boolean z3;
        ?? r4;
        Object jy6Var;
        t77 t77Var2;
        int i4;
        int i5;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(535777552);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(n77Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(o89Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(h99Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(nr7Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (i2 & 32768) == 0 ? wceVar2.h(i6rVar) : wceVar2.j(i6rVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.h(bb9Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar2.i(z2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= (i2 & 134217728) == 0 ? wceVar2.h(t77Var) : wceVar2.j(t77Var) ? 67108864 : 33554432;
        }
        int i6 = 805306368 & i2;
        l7l l7lVar = l7l.b;
        if (i6 == 0) {
            i3 |= wceVar2.h(l7lVar) ? 536870912 : 268435456;
        }
        if (wceVar2.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            float fB0 = cn1.b0(wceVar2, dpy.c((View) wceVar2.n(AndroidCompositionLocals_androidKt.f)));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.b(0);
                wceVar2.R0(objO0);
            }
            hqw hqwVar2 = (hqw) objO0;
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            boolean z4 = n77Var.d;
            int i7 = i3 & 234881024;
            boolean z5 = i7 == 67108864 || ((i3 & 134217728) != 0 && wceVar2.j(t77Var));
            Object objO1 = wceVar2.o0();
            if (z5 || objO1 == pk5Var2) {
                pk5Var = pk5Var2;
                hqwVar = hqwVar2;
                z3 = true;
                r4 = 0;
                h87Var = new h87(0, t77Var, t77.class, "onRefresh", "onRefresh()V", 0, (byte) 0);
                wceVar2.R0(h87Var);
            } else {
                h87Var = objO1;
                hqwVar = hqwVar2;
                pk5Var = pk5Var2;
                z3 = true;
                r4 = 0;
            }
            ypr yprVarO = r9j.O(z4, (Function0) ((dfh) h87Var), 56.0f + fB0, wceVar2, 4);
            w5x w5xVarO = ghj.O(e1iVarA, wceVar2, r4);
            o7l o7lVarY = f9j.y(o41.O(phw.d(r20, 1.0f)), yprVarO);
            mok mokVarC = rj3.c(jy9.c, r4);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarY);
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
            Object objO2 = wceVar2.o0();
            pk5 pk5Var3 = pk5Var;
            if (objO2 == pk5Var3) {
                objO2 = new g32(hqwVar, (byte) 9);
                wceVar2.R0(objO2);
            }
            int i8 = i3;
            ?? r22 = r4;
            boolean z6 = z3;
            i(n77Var, o89Var, h99Var, nr7Var, i6rVar, t77Var, e1iVarA, (Function1) objO2, wceVar2, 32768 | (i3 & 14) | 12582912 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (i3 & 57344) | ((i3 >> 9) & 458752));
            n77Var2 = n77Var;
            upr.b(n77Var2.d, yprVarO, fk3.a.a(l7lVar, jy9.d), 0L, 0L, wceVar2, 64);
            boolean z7 = n77Var2.c;
            boolean z8 = (i7 == 67108864 || ((i8 & 134217728) != 0 && wceVar2.j(t77Var))) ? z6 : r22 == true ? 1 : 0;
            Object objO3 = wceVar2.o0();
            if (z8 || objO3 == pk5Var3) {
                t77Var2 = t77Var;
                i4 = 67108864;
                i5 = i7;
                jy6Var = new jy6(0, t77Var2, t77.class, "onNavigateBackClick", "onNavigateBackClick()V", 0, (byte) 23);
                wceVar2.R0(jy6Var);
            } else {
                i5 = i7;
                jy6Var = objO3;
                t77Var2 = t77Var;
                i4 = 67108864;
            }
            dfh dfhVar = (dfh) jy6Var;
            ?? r7 = (i5 == i4 || ((i8 & 134217728) != 0 && wceVar2.j(t77Var2))) ? 1 : r22 == true ? 1 : 0;
            Object objO4 = wceVar2.o0();
            if (r7 != 0 || objO4 == pk5Var3) {
                objO4 = new jy6(0, t77Var2, t77.class, "onBookmarkCtaClick", "onBookmarkCtaClick()V", 0, (byte) 24);
                wceVar2.R0(objO4);
            }
            dfh dfhVar2 = (dfh) objO4;
            ?? r8 = (i5 == i4 || ((i8 & 134217728) != 0 && wceVar2.j(t77Var2))) ? 1 : r22 == true ? 1 : 0;
            Object objO5 = wceVar2.o0();
            if (r8 != 0 || objO5 == pk5Var3) {
                objO5 = new jy6(0, t77Var2, t77.class, "onShareCtaClick", "onShareCtaClick()V", 0, (byte) 25);
                wceVar2.R0(objO5);
            }
            dfh dfhVar3 = (dfh) objO5;
            ?? r9 = (i5 == i4 || ((i8 & 134217728) != 0 && wceVar2.j(t77Var2))) ? 1 : r22 == true ? 1 : 0;
            Object objO6 = wceVar2.o0();
            if (r9 != 0 || objO6 == pk5Var3) {
                objO6 = new jy6(0, t77Var2, t77.class, "onSendToGarminClick", "onSendToGarminClick()V", 0, (byte) 26);
                wceVar2.R0(objO6);
            }
            dfh dfhVar4 = (dfh) objO6;
            ?? r10 = (i5 == i4 || ((i8 & 134217728) != 0 && wceVar2.j(t77Var2))) ? 1 : r22 == true ? 1 : 0;
            Object objO7 = wceVar2.o0();
            if (r10 != 0 || objO7 == pk5Var3) {
                objO7 = new jy6(0, t77Var2, t77.class, "onSendToCorosClick", "onSendToCorosClick()V", 0, (byte) 27);
                wceVar2.R0(objO7);
            }
            dfh dfhVar5 = (dfh) objO7;
            ?? r11 = (i5 == i4 || ((i8 & 134217728) != 0 && wceVar2.j(t77Var2))) ? 1 : r22 == true ? 1 : 0;
            Object objO8 = wceVar2.o0();
            if (r11 != 0 || objO8 == pk5Var3) {
                objO8 = new jy6(0, t77Var2, t77.class, "onExportRouteFileClick", "onExportRouteFileClick()V", 0, (byte) 28);
                wceVar2.R0(objO8);
            }
            dfh dfhVar6 = (dfh) objO8;
            ?? r12 = (i5 == i4 || ((i8 & 134217728) != 0 && wceVar2.j(t77Var2))) ? 1 : r22 == true ? 1 : 0;
            Object objO9 = wceVar2.o0();
            if (r12 != 0 || objO9 == pk5Var3) {
                objO9 = new jy6(0, t77Var2, t77.class, "onInviteFriendsClick", "onInviteFriendsClick()V", 0, (byte) 29);
                wceVar2.R0(objO9);
            }
            Function0 function0 = (Function0) ((dfh) objO9);
            int i9 = i8 >> 6;
            p510.i(hqwVar, w5xVarO, z7, z, bb9Var, (Function0) dfhVar, (Function0) dfhVar2, (Function0) dfhVar3, (Function0) dfhVar4, (Function0) dfhVar5, (Function0) dfhVar6, function0, z2, null, wceVar2, (i9 & 7168) | 6 | (i9 & 57344), (i8 >> 15) & 896);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            n77Var2 = n77Var;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f87(n77Var2, o89Var, h99Var, nr7Var, i6rVar, z, bb9Var, z2, t77Var, i2);
        }
    }

    public static final void h(o77 o77Var, final o89 o89Var, final h99 h99Var, final nr7 nr7Var, final i6r i6rVar, final boolean z, final bb9 bb9Var, final boolean z2, final t77 t77Var, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        o77Var.getClass();
        o89Var.getClass();
        h99Var.getClass();
        nr7Var.getClass();
        i6rVar.getClass();
        bb9Var.getClass();
        t77Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2105331640);
        byte b2 = 4;
        int i3 = i2 | (wceVar.h(o77Var) ? 4 : 2) | (wceVar.h(o89Var) ? 32 : 16) | (wceVar.h(h99Var) ? 256 : 128) | (wceVar.h(nr7Var) ? 2048 : 1024) | (wceVar.j(i6rVar) ? 16384 : 8192) | (wceVar.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(bb9Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.i(z2) ? 8388608 : 4194304) | (wceVar.j(t77Var) ? 67108864 : 33554432) | 805306368;
        if (wceVar.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new ys6(b2);
                wceVar.R0(objO0);
            }
            oo3.b(o77Var, null, (Function1) objO0, null, null, null, szr.K(-1734070270, wceVar, new a4e() { // from class: d87
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    o77 o77Var2 = (o77) obj2;
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((ic1) obj).getClass();
                    o77Var2.getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(o77Var2) ? 32 : 16;
                    }
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
                        boolean z3 = o77Var2 instanceof m77;
                        t77 t77Var2 = t77Var;
                        if (z3) {
                            wceVar2.F0(5784557);
                            nat.j(t77Var2, wceVar2, 0);
                            wceVar2.w(false);
                        } else if (o77Var2 instanceof n77) {
                            wceVar2.F0(5791411);
                            nat.g((n77) o77Var2, o89Var, h99Var, nr7Var, i6rVar, z, bb9Var, z2, t77Var2, wceVar2, ((iIntValue >> 3) & 14) | 32768);
                            wceVar2.w(false);
                        } else {
                            if (!(o77Var2 instanceof l77)) {
                                throw yjx.p(wceVar2, 5783090, false);
                            }
                            wceVar2.F0(5811910);
                            mwr.f((l77) o77Var2, t77Var2, wceVar2, (iIntValue >> 3) & 14);
                            wceVar2.w(false);
                        }
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, (i3 & 14) | 1573248, 58);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xf(o77Var, o89Var, h99Var, nr7Var, i6rVar, z, bb9Var, z2, t77Var, o7lVar2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0191  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:130:0x0229  */
    /* JADX WARN: Code duplicated, block: B:134:0x0235  */
    /* JADX WARN: Code duplicated, block: B:143:0x0268  */
    /* JADX WARN: Code duplicated, block: B:147:0x0272  */
    /* JADX WARN: Code duplicated, block: B:97:0x0183  */
    /* JADX WARN: Code duplicated, block: B:98:0x0185  */
    public static final void i(final n77 n77Var, o89 o89Var, final h99 h99Var, final nr7 nr7Var, final i6r i6rVar, t77 t77Var, e1i e1iVar, final Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        e1i e1iVar2;
        t77 t77Var2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO0;
        final t77 t77Var3;
        boolean z6;
        int i4;
        long j2;
        int i5;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objO1;
        int i6;
        Object objO2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1522690140);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(n77Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o89Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(h99Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(nr7Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (i2 & 32768) == 0 ? wceVar.h(i6rVar) : wceVar.j(i6rVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (i2 & 262144) == 0 ? wceVar.h(t77Var) : wceVar.j(t77Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            e1iVar2 = e1iVar;
            i3 |= wceVar.h(e1iVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            e1iVar2 = e1iVar;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar.j(function1) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i3 & 1, (i3 & 4793491) != 4793490)) {
            mx8 mx8Var = zfx.a;
            final long jD = py8.d.d(wceVar);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            zfx.b.getClass();
            cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, y29.G, 7);
            o7l o7lVarB = phd.b(1.0f, phw.d(l7lVar, 1.0f), true);
            boolean zG = wceVar.g(jD) | ((i3 & 7168) == 2048) | ((3670016 & i3) == 1048576);
            int i7 = 458752 & i3;
            if (i7 != 131072) {
                t77Var2 = t77Var;
                boolean z10 = (i3 & 262144) != 0 && wceVar.j(t77Var2);
                boolean z11 = zG | z10;
                if ((i3 & 29360128) == 8388608) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z12 = z11 | z;
                if ((i3 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z13 = z12 | z2;
                if ((57344 & i3) != 16384 || ((i3 & 32768) != 0 && wceVar.j(i6rVar))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z14 = z13 | z3;
                int i8 = i3;
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z14;
                objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (!z5 || objO0 == pk5Var) {
                    final e1i e1iVar3 = e1iVar2;
                    t77Var3 = t77Var2;
                    z6 = true;
                    i4 = 131072;
                    Function1 function2 = new Function1() { // from class: g87
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            m0i m0iVar = (m0i) obj;
                            m0iVar.getClass();
                            l7l l7lVar2 = l7l.b;
                            ejs ejsVar = bb20.k;
                            final long j3 = jD;
                            final o7l o7lVarH0 = ut3.H0(a930.o(yg8.n(l7lVar2, j3, ejsVar)), y29.G, 0.0f, 2);
                            nr7 nr7Var2 = nr7Var;
                            e1i e1iVar4 = e1iVar3;
                            final t77 t77Var4 = t77Var3;
                            m0i.e(m0iVar, null, null, new gh5(true, 1668511727, new a87(nr7Var2, e1iVar4, t77Var4, function1)), 3);
                            final n77 n77Var2 = n77Var;
                            int size = n77Var2.b.b.size();
                            z64 z64Var = new z64(n77Var2, (byte) 21);
                            final h99 h99Var2 = h99Var;
                            final i6r i6rVar2 = i6rVar;
                            m0i.g(m0iVar, size, z64Var, new gh5(true, 1297232696, new a4e() { // from class: b87
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.a4e
                                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    boolean z15;
                                    final int iIntValue = ((Integer) obj3).intValue();
                                    rk5 rk5Var2 = (rk5) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    ((exh) obj2).getClass();
                                    if ((iIntValue2 & 48) == 0) {
                                        iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                                    }
                                    final byte b2 = 1;
                                    final byte b3 = 0;
                                    wce wceVar2 = (wce) rk5Var2;
                                    if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                        n77 n77Var3 = n77Var2;
                                        v87 v87Var = (v87) CollectionsKt.W(iIntValue, n77Var3.b);
                                        if (v87Var == null) {
                                            wceVar2.F0(-256278426);
                                            wceVar2.w(false);
                                        } else {
                                            wceVar2.F0(-256278425);
                                            boolean z16 = v87Var instanceof s87;
                                            final t77 t77Var5 = t77Var4;
                                            o7l o7lVar = o7lVarH0;
                                            pk5 pk5Var2 = qk5.a;
                                            if (z16) {
                                                wceVar2.F0(1390347704);
                                                s87 s87Var = (s87) v87Var;
                                                boolean zJ = wceVar2.j(t77Var5);
                                                Object objO3 = wceVar2.o0();
                                                if (zJ || objO3 == pk5Var2) {
                                                    h87 h87Var = new h87(0, t77Var5, t77.class, "onCustomizeRouteMenuItemClick", "onCustomizeRouteMenuItemClick()V", 0, (byte) 1);
                                                    wceVar2.R0(h87Var);
                                                    objO3 = h87Var;
                                                }
                                                Function0 function0 = (Function0) ((dfh) objO3);
                                                boolean zJ2 = wceVar2.j(t77Var5);
                                                Object objO4 = wceVar2.o0();
                                                if (zJ2 || objO4 == pk5Var2) {
                                                    h87 h87Var2 = new h87(0, t77Var5, t77.class, "onRenameRouteMenuItemClick", "onRenameRouteMenuItemClick()V", 0, (byte) 5);
                                                    wceVar2.R0(h87Var2);
                                                    objO4 = h87Var2;
                                                }
                                                Function0 function3 = (Function0) ((dfh) objO4);
                                                boolean zJ3 = wceVar2.j(t77Var5);
                                                Object objO5 = wceVar2.o0();
                                                if (zJ3 || objO5 == pk5Var2) {
                                                    objO5 = new h87(0, t77Var5, t77.class, "onSuggestNewTrailMenuItemClick", "onSuggestNewTrailMenuItemClick()V", 0, (byte) 6);
                                                    wceVar2.R0(objO5);
                                                }
                                                Function0 function4 = (Function0) ((dfh) objO5);
                                                boolean zJ4 = wceVar2.j(t77Var5);
                                                Object objO6 = wceVar2.o0();
                                                if (zJ4 || objO6 == pk5Var2) {
                                                    h87 h87Var3 = new h87(0, t77Var5, t77.class, "onDeleteCustomRouteMenuItemClick", "onDeleteCustomRouteMenuItemClick()V", 0, (byte) 7);
                                                    wceVar2.R0(h87Var3);
                                                    objO6 = h87Var3;
                                                }
                                                Function0 function5 = (Function0) ((dfh) objO6);
                                                boolean zJ5 = wceVar2.j(t77Var5);
                                                Object objO7 = wceVar2.o0();
                                                if (zJ5 || objO7 == pk5Var2) {
                                                    h87 h87Var4 = new h87(0, t77Var5, t77.class, "onOverflowMenuClick", "onOverflowMenuClick()V", 0, (byte) 8);
                                                    wceVar2.R0(h87Var4);
                                                    objO7 = h87Var4;
                                                }
                                                Function0 function6 = (Function0) ((dfh) objO7);
                                                boolean z17 = (wceVar2.j(t77Var5) ? 1 : 0) | ((iIntValue2 & SyslogConstants.LOG_ALERT) != 32 ? (byte) 0 : (byte) 1);
                                                Object objO8 = wceVar2.o0();
                                                if (z17 != 0 || objO8 == pk5Var2) {
                                                    objO8 = new Function0() { // from class: c87
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            switch (b3) {
                                                                case 0:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 1:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 2:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 3:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                default:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                            }
                                                            return Unit.a;
                                                        }
                                                    };
                                                    wceVar2.R0(objO8);
                                                }
                                                z0v.f(s87Var, function0, function3, function4, function5, function6, oy2.C(o7lVar, null, (Function0) objO8), wceVar2, 0, 0);
                                                wceVar2 = wceVar2;
                                                wceVar2.w(false);
                                                Unit unit = Unit.a;
                                            } else {
                                                if (v87Var instanceof p87) {
                                                    wceVar2.F0(1390376161);
                                                    p87 p87Var = (p87) v87Var;
                                                    boolean zJ6 = wceVar2.j(t77Var5) | ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32);
                                                    Object objO9 = wceVar2.o0();
                                                    if (zJ6 || objO9 == pk5Var2) {
                                                        objO9 = new Function0() { // from class: c87
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                switch (b2) {
                                                                    case 0:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 1:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 2:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 3:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    default:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                }
                                                                return Unit.a;
                                                            }
                                                        };
                                                        wceVar2.R0(objO9);
                                                    }
                                                    o7l o7lVarC = oy2.C(o7lVar, null, (Function0) objO9);
                                                    boolean zJ7 = wceVar2.j(t77Var5);
                                                    Object objO10 = wceVar2.o0();
                                                    if (zJ7 || objO10 == pk5Var2) {
                                                        h87 h87Var5 = new h87(0, t77Var5, t77.class, "onRouteDescriptionExpandClick", "onRouteDescriptionExpandClick()V", 0, (byte) 9);
                                                        wceVar2.R0(h87Var5);
                                                        objO10 = h87Var5;
                                                    }
                                                    fos.g(p87Var, o7lVarC, (Function0) ((dfh) objO10), wceVar2, 0);
                                                    wceVar2.w(false);
                                                    Unit unit2 = Unit.a;
                                                } else {
                                                    if (v87Var instanceof t87) {
                                                        wceVar2.F0(1390392901);
                                                        l7l l7lVar3 = l7l.b;
                                                        o7l o7lVarN = yg8.n(a930.o(l7lVar3), j3, bb20.k);
                                                        boolean zJ8 = ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.j(t77Var5);
                                                        Object objO11 = wceVar2.o0();
                                                        if (zJ8 || objO11 == pk5Var2) {
                                                            final byte b4 = 2;
                                                            objO11 = new Function0() { // from class: c87
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    switch (b4) {
                                                                        case 0:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 1:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 2:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 3:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        default:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar2.R0(objO11);
                                                        }
                                                        o7l o7lVarC2 = oy2.C(o7lVarN, null, (Function0) objO11);
                                                        x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                                                        int iHashCode2 = Long.hashCode(wceVar2.T);
                                                        q2q q2qVarP2 = wceVar2.p();
                                                        o7l o7lVarF2 = e78.F(wceVar2, o7lVarC2);
                                                        jk5.j0.getClass();
                                                        vuh vuhVar2 = ik5.b;
                                                        wceVar2.J0();
                                                        if (wceVar2.S) {
                                                            wceVar2.o(vuhVar2);
                                                        } else {
                                                            wceVar2.U0();
                                                        }
                                                        h7z.f(wceVar2, x05VarA2, ik5.g);
                                                        h7z.f(wceVar2, q2qVarP2, ik5.f);
                                                        h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                                                        h7z.e(wceVar2, ik5.k);
                                                        h7z.f(wceVar2, o7lVarF2, ik5.d);
                                                        float f2 = y29.G;
                                                        e78.d(wceVar2, phw.g(l7lVar3, f2));
                                                        tb20.e((t87) v87Var, i6rVar2, t77Var5, o7lVar, wceVar2, 64);
                                                        e78.d(wceVar2, phw.g(l7lVar3, f2));
                                                        jy9.t.C(null, null, 0.0f, wceVar2, 0, 7);
                                                        wceVar2.w(true);
                                                        wceVar2.w(false);
                                                        Unit unit3 = Unit.a;
                                                    } else {
                                                        boolean z18 = true;
                                                        if (v87Var instanceof o87) {
                                                            wceVar2.F0(1390427204);
                                                            o87 o87Var = (o87) v87Var;
                                                            boolean zJ9 = wceVar2.j(t77Var5);
                                                            Object objO12 = wceVar2.o0();
                                                            if (zJ9 || objO12 == pk5Var2) {
                                                                h87 h87Var6 = new h87(0, t77Var5, t77.class, "onCustomizeRouteButtonClick", "onCustomizeRouteButtonClick()V", 0, (byte) 2);
                                                                wceVar2.R0(h87Var6);
                                                                objO12 = h87Var6;
                                                            }
                                                            Function0 function7 = (Function0) ((dfh) objO12);
                                                            boolean zJ10 = wceVar2.j(t77Var5);
                                                            Object objO13 = wceVar2.o0();
                                                            if (zJ10 || objO13 == pk5Var2) {
                                                                h87 h87Var7 = new h87(0, t77Var5, t77.class, "onPreviewRouteClick", "onPreviewRouteClick()V", 0, (byte) 3);
                                                                wceVar2.R0(h87Var7);
                                                                objO13 = h87Var7;
                                                            }
                                                            Function0 function8 = (Function0) ((dfh) objO13);
                                                            boolean zJ11 = wceVar2.j(t77Var5);
                                                            Object objO14 = wceVar2.o0();
                                                            if (zJ11 || objO14 == pk5Var2) {
                                                                h87 h87Var8 = new h87(0, t77Var5, t77.class, "onDirectionsClick", "onDirectionsClick()V", 0, (byte) 4);
                                                                wceVar2.R0(h87Var8);
                                                                objO14 = h87Var8;
                                                            }
                                                            Function0 function9 = (Function0) ((dfh) objO14);
                                                            boolean zJ12 = wceVar2.j(t77Var5);
                                                            if ((iIntValue2 & SyslogConstants.LOG_ALERT) != 32) {
                                                                z18 = false;
                                                            }
                                                            boolean z19 = zJ12 | z18;
                                                            Object objO15 = wceVar2.o0();
                                                            if (z19 || objO15 == pk5Var2) {
                                                                final byte b5 = 3;
                                                                objO15 = new Function0() { // from class: c87
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        switch (b5) {
                                                                            case 0:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                            case 1:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                            case 2:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                            case 3:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                            default:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                        }
                                                                        return Unit.a;
                                                                    }
                                                                };
                                                                wceVar2.R0(objO15);
                                                            }
                                                            p9q.d(o87Var, function7, function8, function9, oy2.C(o7lVar, null, (Function0) objO15), wceVar2, 0);
                                                            wceVar2 = wceVar2;
                                                            wceVar2.w(false);
                                                            Unit unit4 = Unit.a;
                                                        } else if (v87Var instanceof r87) {
                                                            wceVar2.F0(1390448298);
                                                            r87 r87Var = (r87) v87Var;
                                                            boolean zJ13 = wceVar2.j(t77Var5) | ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32);
                                                            Object objO16 = wceVar2.o0();
                                                            if (zJ13 || objO16 == pk5Var2) {
                                                                final byte b6 = 4;
                                                                objO16 = new Function0() { // from class: c87
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        switch (b6) {
                                                                            case 0:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                            case 1:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                            case 2:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                            case 3:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                            default:
                                                                                t77Var5.a2(iIntValue);
                                                                                break;
                                                                        }
                                                                        return Unit.a;
                                                                    }
                                                                };
                                                                wceVar2.R0(objO16);
                                                            }
                                                            cvt.e(r87Var, h99Var2, t77Var5, oy2.C(o7lVar, null, (Function0) objO16), wceVar2, 0);
                                                            wceVar2.w(false);
                                                            Unit unit5 = Unit.a;
                                                        } else if (v87Var instanceof q87) {
                                                            wceVar2.F0(1390465318);
                                                            tfg tfgVar = ((q87) v87Var).a;
                                                            zfx.b.getClass();
                                                            mcj.w(tfgVar, ut3.J0(o7lVar, 0.0f, y29.H, 0.0f, 0.0f, 13), wceVar2, 0);
                                                            wceVar2.w(false);
                                                            Unit unit6 = Unit.a;
                                                        } else {
                                                            if (!(v87Var instanceof u87)) {
                                                                throw yjx.p(wceVar2, 1390348253, false);
                                                            }
                                                            wceVar2.F0(1390474494);
                                                            nv20 nv20Var = ((u87) v87Var).a;
                                                            boolean zJ14 = wceVar2.j(t77Var5);
                                                            Object objO17 = wceVar2.o0();
                                                            if (zJ14 || objO17 == pk5Var2) {
                                                                ft4 ft4Var = new ft4(1, t77Var5, t77.class, "onWaypointClick", "onWaypointClick-S5PnurQ(J)V", 0, (byte) 22);
                                                                wceVar2.R0(ft4Var);
                                                                objO17 = ft4Var;
                                                            }
                                                            Function1 function10 = (Function1) ((dfh) objO17);
                                                            boolean zJ15 = wceVar2.j(t77Var5) | wceVar2.h(n77Var3);
                                                            Object objO18 = wceVar2.o0();
                                                            if (zJ15 || objO18 == pk5Var2) {
                                                                objO18 = new bp5(t77Var5, n77Var3, HttpConstants.CR);
                                                                wceVar2.R0(objO18);
                                                            }
                                                            zfx.b.getClass();
                                                            lwi.G(nv20Var, function10, (Function0) objO18, ut3.J0(o7lVar, 0.0f, y29.H, 0.0f, 0.0f, 13), null, wceVar2, 0, 16);
                                                            wceVar2 = wceVar2;
                                                            z15 = false;
                                                            wceVar2.w(false);
                                                            Unit unit7 = Unit.a;
                                                        }
                                                    }
                                                    z15 = false;
                                                }
                                                wceVar2.w(z15);
                                            }
                                            z15 = false;
                                            wceVar2.w(z15);
                                        }
                                    } else {
                                        wceVar2.w0();
                                    }
                                    return Unit.a;
                                }
                            }), 4);
                            return Unit.a;
                        }
                    };
                    j2 = jD;
                    wceVar.R0(function2);
                    objO0 = function2;
                } else {
                    j2 = jD;
                    z6 = true;
                    i4 = 131072;
                    t77Var3 = t77Var2;
                }
                i5 = i4;
                z7 = z6;
                z8 = false;
                p45.d(o7lVarB, e1iVar, csoVarN, null, null, null, false, null, (Function1) objO0, wceVar, (i8 >> 15) & SyslogConstants.LOG_ALERT, 504);
                wceVar = wceVar;
                if (i7 != i5 || ((i8 & 262144) != 0 && wceVar.j(t77Var3))) {
                    z9 = z7;
                } else {
                    z9 = false;
                }
                objO1 = wceVar.o0();
                if (!z9 || objO1 == pk5Var) {
                    i6 = i5;
                    ft4 ft4Var = new ft4(1, t77Var, t77.class, "onDownloadCtaClick", "onDownloadCtaClick(Lcom/qazaqtour/infra/map/domain/QazaqTourMapDomain$Identity;)V", 0, (byte) 23);
                    t77Var3 = t77Var;
                    wceVar.R0(ft4Var);
                    objO1 = ft4Var;
                } else {
                    i6 = i5;
                }
                Function1 function3 = (Function1) ((dfh) objO1);
                if (i7 != i6 || ((i8 & 262144) != 0 && wceVar.j(t77Var3))) {
                    z8 = true;
                }
                objO2 = wceVar.o0();
                if (z8 || objO2 == pk5Var) {
                    objO2 = new ft4(1, t77Var, t77.class, "onMapCtaClick", "onMapCtaClick(Lcom/qazaqtour/infra/map/domain/QazaqTourMapDomain$Identity;)V", 0, (byte) 24);
                    wceVar.R0(objO2);
                }
                uwm.i(o89Var, function3, (Function1) ((dfh) objO2), yg8.n(l7lVar, j2, bb20.k), wceVar, (i8 >> 3) & 14, 0);
                wceVar.w(true);
            } else {
                t77Var2 = t77Var;
            }
            boolean z15 = zG | z10;
            if ((i3 & 29360128) == 8388608) {
                z = true;
            } else {
                z = false;
            }
            boolean z16 = z15 | z;
            if ((i3 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z17 = z16 | z2;
            if ((57344 & i3) != 16384) {
                z3 = true;
            } else {
                z3 = true;
            }
            boolean z18 = z17 | z3;
            int i9 = i3;
            if ((i3 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z18;
            objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z5) {
                final e1i e1iVar4 = e1iVar2;
                t77Var3 = t77Var2;
                z6 = true;
                i4 = 131072;
                Function1 function4 = new Function1() { // from class: g87
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        m0i m0iVar = (m0i) obj;
                        m0iVar.getClass();
                        l7l l7lVar2 = l7l.b;
                        ejs ejsVar = bb20.k;
                        final long j3 = jD;
                        final o7l o7lVarH0 = ut3.H0(a930.o(yg8.n(l7lVar2, j3, ejsVar)), y29.G, 0.0f, 2);
                        nr7 nr7Var2 = nr7Var;
                        e1i e1iVar5 = e1iVar4;
                        final t77 t77Var4 = t77Var3;
                        m0i.e(m0iVar, null, null, new gh5(true, 1668511727, new a87(nr7Var2, e1iVar5, t77Var4, function1)), 3);
                        final n77 n77Var2 = n77Var;
                        int size = n77Var2.b.b.size();
                        z64 z64Var = new z64(n77Var2, (byte) 21);
                        final h99 h99Var2 = h99Var;
                        final i6r i6rVar2 = i6rVar;
                        m0i.g(m0iVar, size, z64Var, new gh5(true, 1297232696, new a4e() { // from class: b87
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // defpackage.a4e
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                boolean z19;
                                final int iIntValue = ((Integer) obj3).intValue();
                                rk5 rk5Var2 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((exh) obj2).getClass();
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                                }
                                final byte b2 = 1;
                                final byte b3 = 0;
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                    n77 n77Var3 = n77Var2;
                                    v87 v87Var = (v87) CollectionsKt.W(iIntValue, n77Var3.b);
                                    if (v87Var == null) {
                                        wceVar2.F0(-256278426);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(-256278425);
                                        boolean z110 = v87Var instanceof s87;
                                        final t77 t77Var5 = t77Var4;
                                        o7l o7lVar = o7lVarH0;
                                        pk5 pk5Var3 = qk5.a;
                                        if (z110) {
                                            wceVar2.F0(1390347704);
                                            s87 s87Var = (s87) v87Var;
                                            boolean zJ = wceVar2.j(t77Var5);
                                            Object objO3 = wceVar2.o0();
                                            if (zJ || objO3 == pk5Var3) {
                                                h87 h87Var = new h87(0, t77Var5, t77.class, "onCustomizeRouteMenuItemClick", "onCustomizeRouteMenuItemClick()V", 0, (byte) 1);
                                                wceVar2.R0(h87Var);
                                                objO3 = h87Var;
                                            }
                                            Function0 function0 = (Function0) ((dfh) objO3);
                                            boolean zJ2 = wceVar2.j(t77Var5);
                                            Object objO4 = wceVar2.o0();
                                            if (zJ2 || objO4 == pk5Var3) {
                                                h87 h87Var2 = new h87(0, t77Var5, t77.class, "onRenameRouteMenuItemClick", "onRenameRouteMenuItemClick()V", 0, (byte) 5);
                                                wceVar2.R0(h87Var2);
                                                objO4 = h87Var2;
                                            }
                                            Function0 function5 = (Function0) ((dfh) objO4);
                                            boolean zJ3 = wceVar2.j(t77Var5);
                                            Object objO5 = wceVar2.o0();
                                            if (zJ3 || objO5 == pk5Var3) {
                                                objO5 = new h87(0, t77Var5, t77.class, "onSuggestNewTrailMenuItemClick", "onSuggestNewTrailMenuItemClick()V", 0, (byte) 6);
                                                wceVar2.R0(objO5);
                                            }
                                            Function0 function6 = (Function0) ((dfh) objO5);
                                            boolean zJ4 = wceVar2.j(t77Var5);
                                            Object objO6 = wceVar2.o0();
                                            if (zJ4 || objO6 == pk5Var3) {
                                                h87 h87Var3 = new h87(0, t77Var5, t77.class, "onDeleteCustomRouteMenuItemClick", "onDeleteCustomRouteMenuItemClick()V", 0, (byte) 7);
                                                wceVar2.R0(h87Var3);
                                                objO6 = h87Var3;
                                            }
                                            Function0 function7 = (Function0) ((dfh) objO6);
                                            boolean zJ5 = wceVar2.j(t77Var5);
                                            Object objO7 = wceVar2.o0();
                                            if (zJ5 || objO7 == pk5Var3) {
                                                h87 h87Var4 = new h87(0, t77Var5, t77.class, "onOverflowMenuClick", "onOverflowMenuClick()V", 0, (byte) 8);
                                                wceVar2.R0(h87Var4);
                                                objO7 = h87Var4;
                                            }
                                            Function0 function8 = (Function0) ((dfh) objO7);
                                            boolean z111 = (wceVar2.j(t77Var5) ? 1 : 0) | ((iIntValue2 & SyslogConstants.LOG_ALERT) != 32 ? (byte) 0 : (byte) 1);
                                            Object objO8 = wceVar2.o0();
                                            if (z111 != 0 || objO8 == pk5Var3) {
                                                objO8 = new Function0() { // from class: c87
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        switch (b3) {
                                                            case 0:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                            case 1:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                            case 2:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                            case 3:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                            default:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                        }
                                                        return Unit.a;
                                                    }
                                                };
                                                wceVar2.R0(objO8);
                                            }
                                            z0v.f(s87Var, function0, function5, function6, function7, function8, oy2.C(o7lVar, null, (Function0) objO8), wceVar2, 0, 0);
                                            wceVar2 = wceVar2;
                                            wceVar2.w(false);
                                            Unit unit = Unit.a;
                                        } else {
                                            if (v87Var instanceof p87) {
                                                wceVar2.F0(1390376161);
                                                p87 p87Var = (p87) v87Var;
                                                boolean zJ6 = wceVar2.j(t77Var5) | ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32);
                                                Object objO9 = wceVar2.o0();
                                                if (zJ6 || objO9 == pk5Var3) {
                                                    objO9 = new Function0() { // from class: c87
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            switch (b2) {
                                                                case 0:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 1:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 2:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 3:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                default:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                            }
                                                            return Unit.a;
                                                        }
                                                    };
                                                    wceVar2.R0(objO9);
                                                }
                                                o7l o7lVarC = oy2.C(o7lVar, null, (Function0) objO9);
                                                boolean zJ7 = wceVar2.j(t77Var5);
                                                Object objO10 = wceVar2.o0();
                                                if (zJ7 || objO10 == pk5Var3) {
                                                    h87 h87Var5 = new h87(0, t77Var5, t77.class, "onRouteDescriptionExpandClick", "onRouteDescriptionExpandClick()V", 0, (byte) 9);
                                                    wceVar2.R0(h87Var5);
                                                    objO10 = h87Var5;
                                                }
                                                fos.g(p87Var, o7lVarC, (Function0) ((dfh) objO10), wceVar2, 0);
                                                wceVar2.w(false);
                                                Unit unit2 = Unit.a;
                                            } else {
                                                if (v87Var instanceof t87) {
                                                    wceVar2.F0(1390392901);
                                                    l7l l7lVar3 = l7l.b;
                                                    o7l o7lVarN = yg8.n(a930.o(l7lVar3), j3, bb20.k);
                                                    boolean zJ8 = ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.j(t77Var5);
                                                    Object objO11 = wceVar2.o0();
                                                    if (zJ8 || objO11 == pk5Var3) {
                                                        final byte b4 = 2;
                                                        objO11 = new Function0() { // from class: c87
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                switch (b4) {
                                                                    case 0:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 1:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 2:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 3:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    default:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                }
                                                                return Unit.a;
                                                            }
                                                        };
                                                        wceVar2.R0(objO11);
                                                    }
                                                    o7l o7lVarC2 = oy2.C(o7lVarN, null, (Function0) objO11);
                                                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                                                    int iHashCode2 = Long.hashCode(wceVar2.T);
                                                    q2q q2qVarP2 = wceVar2.p();
                                                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarC2);
                                                    jk5.j0.getClass();
                                                    vuh vuhVar2 = ik5.b;
                                                    wceVar2.J0();
                                                    if (wceVar2.S) {
                                                        wceVar2.o(vuhVar2);
                                                    } else {
                                                        wceVar2.U0();
                                                    }
                                                    h7z.f(wceVar2, x05VarA2, ik5.g);
                                                    h7z.f(wceVar2, q2qVarP2, ik5.f);
                                                    h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                                                    h7z.e(wceVar2, ik5.k);
                                                    h7z.f(wceVar2, o7lVarF2, ik5.d);
                                                    float f2 = y29.G;
                                                    e78.d(wceVar2, phw.g(l7lVar3, f2));
                                                    tb20.e((t87) v87Var, i6rVar2, t77Var5, o7lVar, wceVar2, 64);
                                                    e78.d(wceVar2, phw.g(l7lVar3, f2));
                                                    jy9.t.C(null, null, 0.0f, wceVar2, 0, 7);
                                                    wceVar2.w(true);
                                                    wceVar2.w(false);
                                                    Unit unit3 = Unit.a;
                                                } else {
                                                    boolean z112 = true;
                                                    if (v87Var instanceof o87) {
                                                        wceVar2.F0(1390427204);
                                                        o87 o87Var = (o87) v87Var;
                                                        boolean zJ9 = wceVar2.j(t77Var5);
                                                        Object objO12 = wceVar2.o0();
                                                        if (zJ9 || objO12 == pk5Var3) {
                                                            h87 h87Var6 = new h87(0, t77Var5, t77.class, "onCustomizeRouteButtonClick", "onCustomizeRouteButtonClick()V", 0, (byte) 2);
                                                            wceVar2.R0(h87Var6);
                                                            objO12 = h87Var6;
                                                        }
                                                        Function0 function9 = (Function0) ((dfh) objO12);
                                                        boolean zJ10 = wceVar2.j(t77Var5);
                                                        Object objO13 = wceVar2.o0();
                                                        if (zJ10 || objO13 == pk5Var3) {
                                                            h87 h87Var7 = new h87(0, t77Var5, t77.class, "onPreviewRouteClick", "onPreviewRouteClick()V", 0, (byte) 3);
                                                            wceVar2.R0(h87Var7);
                                                            objO13 = h87Var7;
                                                        }
                                                        Function0 function10 = (Function0) ((dfh) objO13);
                                                        boolean zJ11 = wceVar2.j(t77Var5);
                                                        Object objO14 = wceVar2.o0();
                                                        if (zJ11 || objO14 == pk5Var3) {
                                                            h87 h87Var8 = new h87(0, t77Var5, t77.class, "onDirectionsClick", "onDirectionsClick()V", 0, (byte) 4);
                                                            wceVar2.R0(h87Var8);
                                                            objO14 = h87Var8;
                                                        }
                                                        Function0 function11 = (Function0) ((dfh) objO14);
                                                        boolean zJ12 = wceVar2.j(t77Var5);
                                                        if ((iIntValue2 & SyslogConstants.LOG_ALERT) != 32) {
                                                            z112 = false;
                                                        }
                                                        boolean z113 = zJ12 | z112;
                                                        Object objO15 = wceVar2.o0();
                                                        if (z113 || objO15 == pk5Var3) {
                                                            final byte b5 = 3;
                                                            objO15 = new Function0() { // from class: c87
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    switch (b5) {
                                                                        case 0:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 1:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 2:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 3:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        default:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar2.R0(objO15);
                                                        }
                                                        p9q.d(o87Var, function9, function10, function11, oy2.C(o7lVar, null, (Function0) objO15), wceVar2, 0);
                                                        wceVar2 = wceVar2;
                                                        wceVar2.w(false);
                                                        Unit unit4 = Unit.a;
                                                    } else if (v87Var instanceof r87) {
                                                        wceVar2.F0(1390448298);
                                                        r87 r87Var = (r87) v87Var;
                                                        boolean zJ13 = wceVar2.j(t77Var5) | ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32);
                                                        Object objO16 = wceVar2.o0();
                                                        if (zJ13 || objO16 == pk5Var3) {
                                                            final byte b6 = 4;
                                                            objO16 = new Function0() { // from class: c87
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    switch (b6) {
                                                                        case 0:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 1:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 2:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 3:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        default:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar2.R0(objO16);
                                                        }
                                                        cvt.e(r87Var, h99Var2, t77Var5, oy2.C(o7lVar, null, (Function0) objO16), wceVar2, 0);
                                                        wceVar2.w(false);
                                                        Unit unit5 = Unit.a;
                                                    } else if (v87Var instanceof q87) {
                                                        wceVar2.F0(1390465318);
                                                        tfg tfgVar = ((q87) v87Var).a;
                                                        zfx.b.getClass();
                                                        mcj.w(tfgVar, ut3.J0(o7lVar, 0.0f, y29.H, 0.0f, 0.0f, 13), wceVar2, 0);
                                                        wceVar2.w(false);
                                                        Unit unit6 = Unit.a;
                                                    } else {
                                                        if (!(v87Var instanceof u87)) {
                                                            throw yjx.p(wceVar2, 1390348253, false);
                                                        }
                                                        wceVar2.F0(1390474494);
                                                        nv20 nv20Var = ((u87) v87Var).a;
                                                        boolean zJ14 = wceVar2.j(t77Var5);
                                                        Object objO17 = wceVar2.o0();
                                                        if (zJ14 || objO17 == pk5Var3) {
                                                            ft4 ft4Var2 = new ft4(1, t77Var5, t77.class, "onWaypointClick", "onWaypointClick-S5PnurQ(J)V", 0, (byte) 22);
                                                            wceVar2.R0(ft4Var2);
                                                            objO17 = ft4Var2;
                                                        }
                                                        Function1 function12 = (Function1) ((dfh) objO17);
                                                        boolean zJ15 = wceVar2.j(t77Var5) | wceVar2.h(n77Var3);
                                                        Object objO18 = wceVar2.o0();
                                                        if (zJ15 || objO18 == pk5Var3) {
                                                            objO18 = new bp5(t77Var5, n77Var3, HttpConstants.CR);
                                                            wceVar2.R0(objO18);
                                                        }
                                                        zfx.b.getClass();
                                                        lwi.G(nv20Var, function12, (Function0) objO18, ut3.J0(o7lVar, 0.0f, y29.H, 0.0f, 0.0f, 13), null, wceVar2, 0, 16);
                                                        wceVar2 = wceVar2;
                                                        z19 = false;
                                                        wceVar2.w(false);
                                                        Unit unit7 = Unit.a;
                                                    }
                                                }
                                                z19 = false;
                                            }
                                            wceVar2.w(z19);
                                        }
                                        z19 = false;
                                        wceVar2.w(z19);
                                    }
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        }), 4);
                        return Unit.a;
                    }
                };
                j2 = jD;
                wceVar.R0(function4);
                objO0 = function4;
            } else {
                final e1i e1iVar5 = e1iVar2;
                t77Var3 = t77Var2;
                z6 = true;
                i4 = 131072;
                Function1 function5 = new Function1() { // from class: g87
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        m0i m0iVar = (m0i) obj;
                        m0iVar.getClass();
                        l7l l7lVar2 = l7l.b;
                        ejs ejsVar = bb20.k;
                        final long j3 = jD;
                        final o7l o7lVarH0 = ut3.H0(a930.o(yg8.n(l7lVar2, j3, ejsVar)), y29.G, 0.0f, 2);
                        nr7 nr7Var2 = nr7Var;
                        e1i e1iVar6 = e1iVar5;
                        final t77 t77Var4 = t77Var3;
                        m0i.e(m0iVar, null, null, new gh5(true, 1668511727, new a87(nr7Var2, e1iVar6, t77Var4, function1)), 3);
                        final n77 n77Var2 = n77Var;
                        int size = n77Var2.b.b.size();
                        z64 z64Var = new z64(n77Var2, (byte) 21);
                        final h99 h99Var2 = h99Var;
                        final i6r i6rVar2 = i6rVar;
                        m0i.g(m0iVar, size, z64Var, new gh5(true, 1297232696, new a4e() { // from class: b87
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // defpackage.a4e
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                boolean z19;
                                final int iIntValue = ((Integer) obj3).intValue();
                                rk5 rk5Var2 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((exh) obj2).getClass();
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                                }
                                final byte b2 = 1;
                                final byte b3 = 0;
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                    n77 n77Var3 = n77Var2;
                                    v87 v87Var = (v87) CollectionsKt.W(iIntValue, n77Var3.b);
                                    if (v87Var == null) {
                                        wceVar2.F0(-256278426);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(-256278425);
                                        boolean z110 = v87Var instanceof s87;
                                        final t77 t77Var5 = t77Var4;
                                        o7l o7lVar = o7lVarH0;
                                        pk5 pk5Var3 = qk5.a;
                                        if (z110) {
                                            wceVar2.F0(1390347704);
                                            s87 s87Var = (s87) v87Var;
                                            boolean zJ = wceVar2.j(t77Var5);
                                            Object objO3 = wceVar2.o0();
                                            if (zJ || objO3 == pk5Var3) {
                                                h87 h87Var = new h87(0, t77Var5, t77.class, "onCustomizeRouteMenuItemClick", "onCustomizeRouteMenuItemClick()V", 0, (byte) 1);
                                                wceVar2.R0(h87Var);
                                                objO3 = h87Var;
                                            }
                                            Function0 function0 = (Function0) ((dfh) objO3);
                                            boolean zJ2 = wceVar2.j(t77Var5);
                                            Object objO4 = wceVar2.o0();
                                            if (zJ2 || objO4 == pk5Var3) {
                                                h87 h87Var2 = new h87(0, t77Var5, t77.class, "onRenameRouteMenuItemClick", "onRenameRouteMenuItemClick()V", 0, (byte) 5);
                                                wceVar2.R0(h87Var2);
                                                objO4 = h87Var2;
                                            }
                                            Function0 function6 = (Function0) ((dfh) objO4);
                                            boolean zJ3 = wceVar2.j(t77Var5);
                                            Object objO5 = wceVar2.o0();
                                            if (zJ3 || objO5 == pk5Var3) {
                                                objO5 = new h87(0, t77Var5, t77.class, "onSuggestNewTrailMenuItemClick", "onSuggestNewTrailMenuItemClick()V", 0, (byte) 6);
                                                wceVar2.R0(objO5);
                                            }
                                            Function0 function7 = (Function0) ((dfh) objO5);
                                            boolean zJ4 = wceVar2.j(t77Var5);
                                            Object objO6 = wceVar2.o0();
                                            if (zJ4 || objO6 == pk5Var3) {
                                                h87 h87Var3 = new h87(0, t77Var5, t77.class, "onDeleteCustomRouteMenuItemClick", "onDeleteCustomRouteMenuItemClick()V", 0, (byte) 7);
                                                wceVar2.R0(h87Var3);
                                                objO6 = h87Var3;
                                            }
                                            Function0 function8 = (Function0) ((dfh) objO6);
                                            boolean zJ5 = wceVar2.j(t77Var5);
                                            Object objO7 = wceVar2.o0();
                                            if (zJ5 || objO7 == pk5Var3) {
                                                h87 h87Var4 = new h87(0, t77Var5, t77.class, "onOverflowMenuClick", "onOverflowMenuClick()V", 0, (byte) 8);
                                                wceVar2.R0(h87Var4);
                                                objO7 = h87Var4;
                                            }
                                            Function0 function9 = (Function0) ((dfh) objO7);
                                            boolean z111 = (wceVar2.j(t77Var5) ? 1 : 0) | ((iIntValue2 & SyslogConstants.LOG_ALERT) != 32 ? (byte) 0 : (byte) 1);
                                            Object objO8 = wceVar2.o0();
                                            if (z111 != 0 || objO8 == pk5Var3) {
                                                objO8 = new Function0() { // from class: c87
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        switch (b3) {
                                                            case 0:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                            case 1:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                            case 2:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                            case 3:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                            default:
                                                                t77Var5.a2(iIntValue);
                                                                break;
                                                        }
                                                        return Unit.a;
                                                    }
                                                };
                                                wceVar2.R0(objO8);
                                            }
                                            z0v.f(s87Var, function0, function6, function7, function8, function9, oy2.C(o7lVar, null, (Function0) objO8), wceVar2, 0, 0);
                                            wceVar2 = wceVar2;
                                            wceVar2.w(false);
                                            Unit unit = Unit.a;
                                        } else {
                                            if (v87Var instanceof p87) {
                                                wceVar2.F0(1390376161);
                                                p87 p87Var = (p87) v87Var;
                                                boolean zJ6 = wceVar2.j(t77Var5) | ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32);
                                                Object objO9 = wceVar2.o0();
                                                if (zJ6 || objO9 == pk5Var3) {
                                                    objO9 = new Function0() { // from class: c87
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            switch (b2) {
                                                                case 0:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 1:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 2:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                case 3:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                                default:
                                                                    t77Var5.a2(iIntValue);
                                                                    break;
                                                            }
                                                            return Unit.a;
                                                        }
                                                    };
                                                    wceVar2.R0(objO9);
                                                }
                                                o7l o7lVarC = oy2.C(o7lVar, null, (Function0) objO9);
                                                boolean zJ7 = wceVar2.j(t77Var5);
                                                Object objO10 = wceVar2.o0();
                                                if (zJ7 || objO10 == pk5Var3) {
                                                    h87 h87Var5 = new h87(0, t77Var5, t77.class, "onRouteDescriptionExpandClick", "onRouteDescriptionExpandClick()V", 0, (byte) 9);
                                                    wceVar2.R0(h87Var5);
                                                    objO10 = h87Var5;
                                                }
                                                fos.g(p87Var, o7lVarC, (Function0) ((dfh) objO10), wceVar2, 0);
                                                wceVar2.w(false);
                                                Unit unit2 = Unit.a;
                                            } else {
                                                if (v87Var instanceof t87) {
                                                    wceVar2.F0(1390392901);
                                                    l7l l7lVar3 = l7l.b;
                                                    o7l o7lVarN = yg8.n(a930.o(l7lVar3), j3, bb20.k);
                                                    boolean zJ8 = ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.j(t77Var5);
                                                    Object objO11 = wceVar2.o0();
                                                    if (zJ8 || objO11 == pk5Var3) {
                                                        final byte b4 = 2;
                                                        objO11 = new Function0() { // from class: c87
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                switch (b4) {
                                                                    case 0:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 1:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 2:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    case 3:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                    default:
                                                                        t77Var5.a2(iIntValue);
                                                                        break;
                                                                }
                                                                return Unit.a;
                                                            }
                                                        };
                                                        wceVar2.R0(objO11);
                                                    }
                                                    o7l o7lVarC2 = oy2.C(o7lVarN, null, (Function0) objO11);
                                                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                                                    int iHashCode2 = Long.hashCode(wceVar2.T);
                                                    q2q q2qVarP2 = wceVar2.p();
                                                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarC2);
                                                    jk5.j0.getClass();
                                                    vuh vuhVar2 = ik5.b;
                                                    wceVar2.J0();
                                                    if (wceVar2.S) {
                                                        wceVar2.o(vuhVar2);
                                                    } else {
                                                        wceVar2.U0();
                                                    }
                                                    h7z.f(wceVar2, x05VarA2, ik5.g);
                                                    h7z.f(wceVar2, q2qVarP2, ik5.f);
                                                    h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                                                    h7z.e(wceVar2, ik5.k);
                                                    h7z.f(wceVar2, o7lVarF2, ik5.d);
                                                    float f2 = y29.G;
                                                    e78.d(wceVar2, phw.g(l7lVar3, f2));
                                                    tb20.e((t87) v87Var, i6rVar2, t77Var5, o7lVar, wceVar2, 64);
                                                    e78.d(wceVar2, phw.g(l7lVar3, f2));
                                                    jy9.t.C(null, null, 0.0f, wceVar2, 0, 7);
                                                    wceVar2.w(true);
                                                    wceVar2.w(false);
                                                    Unit unit3 = Unit.a;
                                                } else {
                                                    boolean z112 = true;
                                                    if (v87Var instanceof o87) {
                                                        wceVar2.F0(1390427204);
                                                        o87 o87Var = (o87) v87Var;
                                                        boolean zJ9 = wceVar2.j(t77Var5);
                                                        Object objO12 = wceVar2.o0();
                                                        if (zJ9 || objO12 == pk5Var3) {
                                                            h87 h87Var6 = new h87(0, t77Var5, t77.class, "onCustomizeRouteButtonClick", "onCustomizeRouteButtonClick()V", 0, (byte) 2);
                                                            wceVar2.R0(h87Var6);
                                                            objO12 = h87Var6;
                                                        }
                                                        Function0 function10 = (Function0) ((dfh) objO12);
                                                        boolean zJ10 = wceVar2.j(t77Var5);
                                                        Object objO13 = wceVar2.o0();
                                                        if (zJ10 || objO13 == pk5Var3) {
                                                            h87 h87Var7 = new h87(0, t77Var5, t77.class, "onPreviewRouteClick", "onPreviewRouteClick()V", 0, (byte) 3);
                                                            wceVar2.R0(h87Var7);
                                                            objO13 = h87Var7;
                                                        }
                                                        Function0 function11 = (Function0) ((dfh) objO13);
                                                        boolean zJ11 = wceVar2.j(t77Var5);
                                                        Object objO14 = wceVar2.o0();
                                                        if (zJ11 || objO14 == pk5Var3) {
                                                            h87 h87Var8 = new h87(0, t77Var5, t77.class, "onDirectionsClick", "onDirectionsClick()V", 0, (byte) 4);
                                                            wceVar2.R0(h87Var8);
                                                            objO14 = h87Var8;
                                                        }
                                                        Function0 function12 = (Function0) ((dfh) objO14);
                                                        boolean zJ12 = wceVar2.j(t77Var5);
                                                        if ((iIntValue2 & SyslogConstants.LOG_ALERT) != 32) {
                                                            z112 = false;
                                                        }
                                                        boolean z113 = zJ12 | z112;
                                                        Object objO15 = wceVar2.o0();
                                                        if (z113 || objO15 == pk5Var3) {
                                                            final byte b5 = 3;
                                                            objO15 = new Function0() { // from class: c87
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    switch (b5) {
                                                                        case 0:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 1:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 2:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 3:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        default:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar2.R0(objO15);
                                                        }
                                                        p9q.d(o87Var, function10, function11, function12, oy2.C(o7lVar, null, (Function0) objO15), wceVar2, 0);
                                                        wceVar2 = wceVar2;
                                                        wceVar2.w(false);
                                                        Unit unit4 = Unit.a;
                                                    } else if (v87Var instanceof r87) {
                                                        wceVar2.F0(1390448298);
                                                        r87 r87Var = (r87) v87Var;
                                                        boolean zJ13 = wceVar2.j(t77Var5) | ((iIntValue2 & SyslogConstants.LOG_ALERT) == 32);
                                                        Object objO16 = wceVar2.o0();
                                                        if (zJ13 || objO16 == pk5Var3) {
                                                            final byte b6 = 4;
                                                            objO16 = new Function0() { // from class: c87
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    switch (b6) {
                                                                        case 0:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 1:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 2:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        case 3:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                        default:
                                                                            t77Var5.a2(iIntValue);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar2.R0(objO16);
                                                        }
                                                        cvt.e(r87Var, h99Var2, t77Var5, oy2.C(o7lVar, null, (Function0) objO16), wceVar2, 0);
                                                        wceVar2.w(false);
                                                        Unit unit5 = Unit.a;
                                                    } else if (v87Var instanceof q87) {
                                                        wceVar2.F0(1390465318);
                                                        tfg tfgVar = ((q87) v87Var).a;
                                                        zfx.b.getClass();
                                                        mcj.w(tfgVar, ut3.J0(o7lVar, 0.0f, y29.H, 0.0f, 0.0f, 13), wceVar2, 0);
                                                        wceVar2.w(false);
                                                        Unit unit6 = Unit.a;
                                                    } else {
                                                        if (!(v87Var instanceof u87)) {
                                                            throw yjx.p(wceVar2, 1390348253, false);
                                                        }
                                                        wceVar2.F0(1390474494);
                                                        nv20 nv20Var = ((u87) v87Var).a;
                                                        boolean zJ14 = wceVar2.j(t77Var5);
                                                        Object objO17 = wceVar2.o0();
                                                        if (zJ14 || objO17 == pk5Var3) {
                                                            ft4 ft4Var2 = new ft4(1, t77Var5, t77.class, "onWaypointClick", "onWaypointClick-S5PnurQ(J)V", 0, (byte) 22);
                                                            wceVar2.R0(ft4Var2);
                                                            objO17 = ft4Var2;
                                                        }
                                                        Function1 function13 = (Function1) ((dfh) objO17);
                                                        boolean zJ15 = wceVar2.j(t77Var5) | wceVar2.h(n77Var3);
                                                        Object objO18 = wceVar2.o0();
                                                        if (zJ15 || objO18 == pk5Var3) {
                                                            objO18 = new bp5(t77Var5, n77Var3, HttpConstants.CR);
                                                            wceVar2.R0(objO18);
                                                        }
                                                        zfx.b.getClass();
                                                        lwi.G(nv20Var, function13, (Function0) objO18, ut3.J0(o7lVar, 0.0f, y29.H, 0.0f, 0.0f, 13), null, wceVar2, 0, 16);
                                                        wceVar2 = wceVar2;
                                                        z19 = false;
                                                        wceVar2.w(false);
                                                        Unit unit7 = Unit.a;
                                                    }
                                                }
                                                z19 = false;
                                            }
                                            wceVar2.w(z19);
                                        }
                                        z19 = false;
                                        wceVar2.w(z19);
                                    }
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        }), 4);
                        return Unit.a;
                    }
                };
                j2 = jD;
                wceVar.R0(function5);
                objO0 = function5;
            }
            i5 = i4;
            z7 = z6;
            z8 = false;
            p45.d(o7lVarB, e1iVar, csoVarN, null, null, null, false, null, (Function1) objO0, wceVar, (i9 >> 15) & SyslogConstants.LOG_ALERT, 504);
            wceVar = wceVar;
            if (i7 != i5) {
                z9 = z7;
            } else {
                z9 = z7;
            }
            objO1 = wceVar.o0();
            if (z9) {
                i6 = i5;
                ft4 ft4Var2 = new ft4(1, t77Var, t77.class, "onDownloadCtaClick", "onDownloadCtaClick(Lcom/qazaqtour/infra/map/domain/QazaqTourMapDomain$Identity;)V", 0, (byte) 23);
                t77Var3 = t77Var;
                wceVar.R0(ft4Var2);
                objO1 = ft4Var2;
            } else {
                i6 = i5;
                ft4 ft4Var3 = new ft4(1, t77Var, t77.class, "onDownloadCtaClick", "onDownloadCtaClick(Lcom/qazaqtour/infra/map/domain/QazaqTourMapDomain$Identity;)V", 0, (byte) 23);
                t77Var3 = t77Var;
                wceVar.R0(ft4Var3);
                objO1 = ft4Var3;
            }
            Function1 function6 = (Function1) ((dfh) objO1);
            if (i7 != i6) {
                z8 = true;
            } else {
                z8 = true;
            }
            objO2 = wceVar.o0();
            if (z8) {
                objO2 = new ft4(1, t77Var, t77.class, "onMapCtaClick", "onMapCtaClick(Lcom/qazaqtour/infra/map/domain/QazaqTourMapDomain$Identity;)V", 0, (byte) 24);
                wceVar.R0(objO2);
            } else {
                objO2 = new ft4(1, t77Var, t77.class, "onMapCtaClick", "onMapCtaClick(Lcom/qazaqtour/infra/map/domain/QazaqTourMapDomain$Identity;)V", 0, (byte) 24);
                wceVar.R0(objO2);
            }
            uwm.i(o89Var, function6, (Function1) ((dfh) objO2), yg8.n(l7lVar, j2, bb20.k), wceVar, (i9 >> 3) & 14, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p94(n77Var, o89Var, h99Var, nr7Var, i6rVar, t77Var, e1iVar, function1, i2, (byte) 3);
        }
    }

    public static final void j(t77 t77Var, rk5 rk5Var, int i2) {
        l7l l7lVar;
        t77 t77Var2 = t77Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(247959261);
        int i3 = (wceVar.h(t77Var2) ? 4 : 2) | i2;
        l7l l7lVar2 = l7l.b;
        int i4 = i3 | (wceVar.h(l7lVar2) ? 32 : 16);
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            o7l o7lVarO = o41.O(phw.d(l7lVar2, 1.0f));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarO);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            uvh uvhVarC = sh5.c(wceVar, o7lVarF2, wa1Var4, 1.0f, true);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVarC);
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
            oy2.l(null, wceVar, 0);
            z0v.g(null, wceVar, 0);
            tb20.f(null, wceVar, 0);
            fos.h(null, wceVar, 0);
            wceVar.w(true);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ys6((byte) 5);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ys6((byte) 6);
                wceVar.R0(objO1);
            }
            uwm.i(m89.a, function1, (Function1) objO1, null, wceVar, 438, 8);
            wceVar.w(true);
            vlf vlfVar = vlf.j;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar, R.string.button_back_content_description);
            String strD1 = uq50.d0(wceVar, R.string.button_back_on_click_label);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            boolean z = (i4 & 14) == 4;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                l7lVar = l7lVar2;
                t77Var2 = t77Var;
                objO2 = new h87(0, t77Var2, t77.class, "onNavigateBackClick", "onNavigateBackClick()V", 0, (byte) 10);
                wceVar.R0(objO2);
            } else {
                t77Var2 = t77Var;
                l7lVar = l7lVar2;
            }
            vlfVar.x(bx8Var, strD0, strD1, ut3.J0(o41.Y(l7lVar), y29.G, y29.C, 0.0f, 0.0f, 12), false, a8gVar, null, y7g.b, (Function0) ((dfh) objO2), wceVar, 12779520, 80);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e87(t77Var2, i2);
        }
    }

    public static final void k(t9c t9cVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        List list;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-907701226);
        int i3 = (wceVar.j(t9cVar) ? 4 : 2) | i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            boolean zH = wceVar.h(t9cVar);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                ArrayList arrayListV = V(t9cVar != null ? t9cVar.a : lac.a);
                if (t9cVar == null || (list = t9cVar.b) == null) {
                    list = lac.b;
                }
                ykk ykkVar = new ykk(V(list));
                int size = arrayListV.size() - 1;
                if (size < 1) {
                    size = 1;
                }
                ArrayList arrayList = new ArrayList(jz4.q(10, arrayListV));
                int i4 = 0;
                for (Object obj : arrayListV) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        iz4.p();
                        throw null;
                    }
                    vz4 vz4Var = (vz4) obj;
                    long j2 = vz4Var.a;
                    arrayList.add(new Pair(Float.valueOf((i4 * 0.5f) / size), vz4Var));
                    i4 = i5;
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, ykkVar));
                Iterator it = ykkVar.iterator();
                int i6 = 0;
                while (true) {
                    ListIterator listIterator = ((eet) it).b;
                    if (!listIterator.hasPrevious()) {
                        objO0 = (Pair[]) CollectionsKt.s0(arrayList, arrayList2).toArray(new Pair[0]);
                        wceVar.R0(objO0);
                        break;
                    }
                    Object objPrevious = listIterator.previous();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        iz4.p();
                        throw null;
                    }
                    vz4 vz4Var2 = (vz4) objPrevious;
                    long j3 = vz4Var2.a;
                    arrayList2.add(new Pair(Float.valueOf(((i7 * 0.5f) / ((List) ykkVar.d).size()) + 0.5f), vz4Var2));
                    i6 = i7;
                }
            }
            Pair[] pairArr = (Pair[]) objO0;
            o7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(o7lVar2, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            rj3.a(yg8.m(hzg.i(phw.g(phw.e(o7lVar2, 1.0f), y29.l), pwt.b(y29.k)), ofj.C((Pair[]) Arrays.copyOf(pairArr, pairArr.length)), null, 0.0f, 6), wceVar, 0);
            o7l o7lVarE2 = phw.e(o7lVar2, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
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
            ka3 ka3Var = jy9.f;
            kdu kduVar = kdu.a;
            r(R.string.fall_foliage_legend_least_colorful, ka3Var, kduVar.a(1.0f, o7lVar2, true), wceVar, 48);
            r(R.string.fall_foliage_legend_peak_color, jy9.g, kduVar.a(1.0f, o7lVar2, true), wceVar, 48);
            r(R.string.fall_foliage_legend_past_peak, jy9.h, kduVar.a(1.0f, o7lVar2, true), wceVar, 48);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(t9cVar, o7lVar2, i2, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0122  */
    /* JADX WARN: Code duplicated, block: B:70:0x0150  */
    /* JADX WARN: Code duplicated, block: B:73:0x015b  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void l(em00 em00Var, Function1 function1, ufx ufxVar, long j2, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        boolean z;
        wce wceVar;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar3;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        boolean z2;
        bpy bpyVar;
        Object objO1;
        Object objO2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2061707864);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.f(em00Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(ufxVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.g(j2) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 == 0) {
            if ((i2 & 24576) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                l7lVar = l7l.b;
                if (i5 != 0) {
                    o7lVar3 = l7lVar;
                } else {
                    o7lVar3 = o7lVar2;
                }
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(Boolean.FALSE, vlf.t);
                    wceVar2.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                z2 = em00Var == em00.Day;
                if (z2) {
                    bpyVar = s;
                } else {
                    bpyVar = t;
                }
                bpy bpyVar2 = bpyVar;
                s2l s2lVar = s2l.h;
                mx8 mx8Var = zfx.a;
                l29 l29Var = l29.d;
                bpy bpyVar3 = new bpy(R.string.accessibility_visitations_dropdown_menu_description);
                fu9 fu9Var = fu9.Small;
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new b000(uhlVar, (byte) 6);
                    wceVar2.R0(objO1);
                }
                s2lVar.g((Function0) objO1, ufxVar, bpyVar3, o7lVar3, bpyVar2, fu9Var, false, null, zBooleanValue, false, wceVar2, ((i4 >> 3) & SyslogConstants.LOG_ALERT) | 817892358 | ((i4 << 3) & 458752), 3072, 21760);
                o7l o7lVar4 = o7lVar3;
                boolean zBooleanValue2 = ((Boolean) uhlVar.getValue()).booleanValue();
                o7l o7lVarN = yg8.n(l7lVar, py8.d.d(wceVar2), bb20.k);
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = new b000(uhlVar, (byte) 7);
                    wceVar2.R0(objO2);
                }
                wceVar = wceVar2;
                k71.a(zBooleanValue2, (Function0) objO2, o7lVarN, j2, null, null, szr.K(-1551895083, wceVar2, new gi3(z2, (Object) function1, (Object) uhlVar, (byte) 5)), wceVar, (i4 & 7168) | 1572912, 48);
                o7lVar2 = o7lVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new h9v(em00Var, function1, ufxVar, j2, o7lVar2, i2, i3);
            }
        }
        i4 |= 24576;
        o7lVar2 = o7lVar;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar3 = l7lVar;
            } else {
                o7lVar3 = o7lVar2;
            }
            objO0 = wceVar2.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            if (em00Var == em00.Day) {
            }
            if (z2) {
                bpyVar = s;
            } else {
                bpyVar = t;
            }
            bpy bpyVar4 = bpyVar;
            s2l s2lVar2 = s2l.h;
            mx8 mx8Var2 = zfx.a;
            l29 l29Var2 = l29.d;
            bpy bpyVar5 = new bpy(R.string.accessibility_visitations_dropdown_menu_description);
            fu9 fu9Var2 = fu9.Small;
            boolean zBooleanValue3 = ((Boolean) uhlVar.getValue()).booleanValue();
            objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new b000(uhlVar, (byte) 6);
                wceVar2.R0(objO1);
            }
            s2lVar2.g((Function0) objO1, ufxVar, bpyVar5, o7lVar3, bpyVar4, fu9Var2, false, null, zBooleanValue3, false, wceVar2, ((i4 >> 3) & SyslogConstants.LOG_ALERT) | 817892358 | ((i4 << 3) & 458752), 3072, 21760);
            o7l o7lVar5 = o7lVar3;
            boolean zBooleanValue4 = ((Boolean) uhlVar.getValue()).booleanValue();
            o7l o7lVarN2 = yg8.n(l7lVar, py8.d.d(wceVar2), bb20.k);
            objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new b000(uhlVar, (byte) 7);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            k71.a(zBooleanValue4, (Function0) objO2, o7lVarN2, j2, null, null, szr.K(-1551895083, wceVar2, new gi3(z2, (Object) function1, (Object) uhlVar, (byte) 5)), wceVar, (i4 & 7168) | 1572912, 48);
            o7lVar2 = o7lVar5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h9v(em00Var, function1, ufxVar, j2, o7lVar2, i2, i3);
        }
    }

    public static final void m(o7l o7lVar, vfx vfxVar, Function0 function0, gh5 gh5Var, gh5 gh5Var2, rk5 rk5Var, int i2) {
        int i3;
        vfx vfxVar2;
        vfx vfxVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-105760386);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(gh5Var2) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                vfxVar3 = py8.d;
            } else {
                wceVar.w0();
                vfxVar3 = vfxVar;
            }
            wceVar.x();
            evg evgVar = evg.w;
            owt owtVar = f9f.a;
            o7lVar.getClass();
            owtVar.getClass();
            vfx vfxVar4 = vfxVar3;
            evgVar.D(vfxVar4, szr.K(-1996466861, wceVar, new ux(gh5Var, (byte) 11)), szr.K(1813555186, wceVar, new ux(gh5Var2, (byte) 12)), androidx.compose.foundation.b.c(phw.o(hzg.i(isg.X(o7lVar, 4.0f, owtVar, false, 28), owtVar), 155.0f, 191.0f), false, null, null, function0, 15), wceVar, 432);
            vfxVar2 = vfxVar4;
        } else {
            wceVar.w0();
            vfxVar2 = vfxVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(o7lVar, (Object) vfxVar2, (Object) function0, (Object) gh5Var, (Object) gh5Var2, i2, (byte) 14);
        }
    }

    public static final void n(String str, Function2 function2, rk5 rk5Var, int i2) {
        int i3;
        str.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1371735020);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function2) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wxr wxrVar = (wxr) al6.L0(new Object[]{null}, wxr.B, new ya20("overlay.hillshade", new zac(d6e.B("https://", str, "/wmts/overlay/hillshade/{z}/{x}/{y}"), (byte) 14), 200.0d), wceVar, 0);
            pgj.j("overlay.hillshade", 8L, 17L, function2, false, null, wceVar, ((i3 << 6) & 7168) | 438, 48);
            Object objD = d6e.d(-1064542226, -492369756, wceVar);
            if (objD == qk5.a) {
                objD = new mxr();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            mxr mxrVar = (mxr) objD;
            ((nqw) mxrVar.v).setValue(new rl9(1.0d));
            Unit unit = Unit.a;
            egj.y(wxrVar, "overlay.hillshade", mxrVar, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fuf(str, function2, i2, b2);
        }
    }

    public static final void o(mnq mnqVar, Function0 function0, Function0 function1, boolean z, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        b2p b2pVarO0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2074134404);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(mnqVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (!wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.w0();
        } else if (mnqVar.b == null) {
            wceVar.F0(-1156202764);
            wceVar.w(false);
        } else {
            wceVar.F0(-1156202763);
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, 16.0f));
            String strA = mnqVar.a(wceVar);
            yh6 yh6Var = z ? ofj.g : ofj.i;
            o7l o7lVarH0 = ut3.H0(phw.e(o7lVar, 1.0f), y29.G, 0.0f, 2);
            if (z) {
                o7lVarH0 = jq6.n(1.0f, phw.i(o7lVarH0, 0.0f, 360.0f, 1), false);
            }
            o7l o7lVarI = hzg.i(o7lVarH0, pwt.b(16.0f));
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new hua(function0, (byte) 15);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarI, false, null, null, (Function0) objO0, 15);
            boolean z3 = (i3 & 896) == 256;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new qk(function1, (byte) 19);
                wceVar.R0(objO1);
            }
            o7l o7lVarL = oy2.L(o7lVarC, true, 1, (Function1) objO1);
            if (((Boolean) wceVar.n(jog.a)).booleanValue()) {
                wceVar.F0(-939283624);
                b2pVarO0 = cn3.o0(R.drawable.poi_pin_other_large, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-939195832);
                wceVar.w(false);
                b2pVarO0 = null;
            }
            p45.b(strA, null, o7lVarL, b2pVarO0, null, null, null, yh6Var, wceVar, 4144, 0, 64496);
            jwo.t(l7lVar, 48.0f, wceVar, false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) mnqVar, function0, function1, z, (Object) o7lVar, i2, (byte) 4);
        }
    }

    public static final void p(String str, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1824411863);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            zyu zyuVarL = szr.L(wceVar);
            zyu zyuVarL2 = szr.L(wceVar);
            mx8 mx8Var = zfx.a;
            long jD = l29.d.d(wceVar);
            long jD2 = o29.d.d(wceVar);
            long jD3 = hz8.d.d(wceVar);
            ioy ioyVar = new ioy(jD, roy.g(11), null, null, gqd.c, 0L, null, 0, 0L, null, null, 0, 16777180);
            o7l o7lVarQ = szr.Q(szr.V(ut3.F0(uq50.m(o7lVar, 1.0f, jD3, pwt.b(4.0f)), 8.0f), zyuVarL, 14), zyuVarL2, true, false);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarQ);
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
            r83.b(str, function1, phw.d(l7l.b, 1.0f), false, ioyVar, new fih(0, 1, 1, 115), null, 0, 0, null, null, new wrw(jD), szr.K(-1356021498, wceVar, new my9((Object) str, (Object) ioyVar, jD2, (byte) 0)), wceVar, (i3 & 14) | 384 | (i3 & SyslogConstants.LOG_ALERT));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ny9(str, function1, o7lVar, i2, (byte) 0);
        }
    }

    public static final void q(rio rioVar, ycd ycdVar, Function2 function2, fc3 fc3Var, rk5 rk5Var, int i2) {
        fc3 fc3Var2;
        int i3;
        fc3 fc3VarU;
        tz00 tz00Var;
        ycdVar.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1310334492);
        int i4 = i2 | (wceVar.h(rioVar) ? 32 : 16) | (wceVar.h(ycdVar) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | 8192;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                i3 = i4 & (-57345);
                fc3VarU = sao.U(false, false, wceVar, 54, 0);
            } else {
                wceVar.w0();
                i3 = i4 & (-57345);
                fc3VarU = fc3Var;
            }
            wceVar.x();
            Unit unit = Unit.a;
            boolean zH = ((i3 & 896) == 256) | wceVar.h(fc3VarU);
            Object objO0 = wceVar.o0();
            Continuation continuation = null;
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new c2f((Object) ycdVar, (Object) fc3VarU, continuation, (byte) 23);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            float f2 = rioVar.a;
            if (-45.0f <= f2 && f2 <= 45.0f) {
                tz00Var = new tz00(Float.valueOf(0.0f), jy9.j, oph.PORTRAIT);
            } else if (45.0f > f2 || f2 > 135.0f) {
                tz00Var = (-135.0f > f2 || f2 > -45.0f) ? new tz00(Float.valueOf(180.0f), jy9.d, oph.PORTRAIT_INVERSE) : new tz00(Float.valueOf(90.0f), jy9.f, oph.LANDSCAPE_INVERSE);
            } else {
                tz00Var = new tz00(Float.valueOf(-90.0f), jy9.h, oph.LANDSCAPE);
            }
            float fFloatValue = ((Number) tz00Var.b).floatValue();
            zy zyVar = (zy) tz00Var.c;
            oph ophVar = (oph) tz00Var.d;
            boolean zContains = w52.a0(new oph[]{oph.LANDSCAPE, oph.LANDSCAPE_INVERSE}).contains(ophVar);
            boolean zH2 = wceVar.h(fc3VarU) | ((i3 & 7168) == 2048) | wceVar.f(ophVar.ordinal());
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                z1c z1cVar = new z1c((Object) fc3VarU, (Object) function2, (Object) ophVar, continuation, (byte) 20);
                wceVar.R0(z1cVar);
                objO1 = z1cVar;
            }
            isg.m(fc3VarU, ophVar, (Function2) objO1, wceVar);
            bx9 bx9Var = lm5.h;
            isg.b(bx9Var.a(new m39(((j39) wceVar.n(bx9Var)).b(), 1.0f)), szr.K(-915177124, wceVar, new dj5(zyVar, zContains, fc3VarU, ophVar, fFloatValue)), wceVar, 56);
            fc3Var2 = fc3VarU;
        } else {
            wceVar.w0();
            fc3Var2 = fc3Var;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) rioVar, (Object) ycdVar, (Object) function2, (Object) fc3Var2, i2, (byte) 10);
        }
    }

    public static final void r(int i2, ka3 ka3Var, o7l o7lVar, rk5 rk5Var, int i3) {
        ka3 ka3Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-130299604);
        int i4 = i3 | (wceVar.f(i2) ? 4 : 2) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            ka3Var2 = ka3Var;
            mok mokVarC = rj3.c(ka3Var2, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(i2);
            uiy uiyVar = uiy.Size50;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, f29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            ka3Var2 = ka3Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0((byte) 27, i2, i3, ka3Var2, o7lVar);
        }
    }

    public static final void s(wm9 wm9Var, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1502762414);
        int i3 = (wceVar.h(wm9Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 24.0f, 0.0f, 2);
            idu iduVarA = hdu.a(al6.f, jy9.l, wceVar, 6);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            dl5.l(wm9Var, function1, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), false, wceVar, (i3 & 14) | ((i3 >> 3) & SyslogConstants.LOG_ALERT), 8);
            e78.d(wceVar, phw.r(l7lVar, 8.0f));
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bpy bpyVar = new bpy(R.string.map);
            mx8 mx8Var = mx8.a;
            ex8 ex8Var = ex8.l;
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hua(function0, (byte) 21);
                wceVar.R0(objO0);
            }
            zvz.d(bpyVar, (Function0) objO0, false, uvhVar, ex8Var, null, false, false, null, wceVar, 384, 480);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gi7(wm9Var, function0, function1, i2, (byte) 1);
        }
    }

    public static final void t(wm9 wm9Var, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        wm9Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2011251893);
        int i3 = i2 | (wceVar.h(wm9Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarJ0 = ut3.J0(yg8.n(o7lVarE, py8.d.d(wceVar), bb20.k), 0.0f, 16.0f, 0.0f, 24.0f, 5);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            s(wm9Var, function1, function0, wceVar, ((i3 << 3) & 896) | (i3 & 14) | ((i3 >> 3) & SyslogConstants.LOG_ALERT));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(wm9Var, function0, function1, i2, (byte) 22);
        }
    }

    public static final void u(mnq mnqVar, Function0 function0, o7l o7lVar, Function0 function1, rk5 rk5Var, int i2) {
        Function0 function2;
        o7l o7lVar2;
        Function0 function3;
        mnq mnqVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1450735622);
        int i3 = (wceVar.h(mnqVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o(mnqVar, function0, function1, false, o7lVar, wceVar, (i3 & 14) | 3072 | (i3 & SyslogConstants.LOG_ALERT) | ((i3 >> 3) & 896) | ((i3 << 6) & 57344));
            mnqVar2 = mnqVar;
            function3 = function0;
            function2 = function1;
            o7lVar2 = o7lVar;
        } else {
            function2 = function1;
            o7lVar2 = o7lVar;
            function3 = function0;
            mnqVar2 = mnqVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf(mnqVar2, function3, o7lVar2, function2, i2);
        }
    }

    public static final void v(h0p h0pVar, tfg tfgVar, ufx ufxVar, int i2, Function1 function1, o7l o7lVar, rk5 rk5Var, int i3) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1897942160);
        int i4 = i3 | (wceVar.h(h0pVar) ? 4 : 2) | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.h(ufxVar) ? 256 : 128) | (wceVar.f(i2) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | 196608;
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            int i5 = i4 & 14;
            boolean z = (i5 == 4) | ((i4 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new qb(h0pVar, i2, null, b2);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, h0pVar, (Function2) objO0);
            l7l l7lVar = l7l.b;
            ln1.c(h0pVar, l7lVar, ut3.M(2, 60.0f, 0.0f), null, 0, 0.0f, null, null, false, null, null, null, null, szr.K(988134065, wceVar, new nb(tfgVar, ufxVar, function1, b2)), wceVar, i5 | 432, 24576, 16376);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(h0pVar, tfgVar, ufxVar, i2, function1, o7lVar2, i3);
        }
    }

    public static final void w(mnq mnqVar, Function0 function0, o7l o7lVar, Function0 function1, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        mnqVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(881182467);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(mnqVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            int i5 = (i4 & 14) | 3072 | (i4 & SyslogConstants.LOG_ALERT) | ((i4 >> 3) & 896) | ((i4 << 6) & 57344);
            l7l l7lVar = l7l.b;
            o(mnqVar, function0, function1, true, l7lVar, wceVar, i5);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) mnqVar, function0, (Object) o7lVar2, function1, i2, (byte) 0);
        }
    }

    public static final void x(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-488040169);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarW = phw.w(phw.e(ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 20.0f, 5), 1.0f), 2);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            chg.v.p(phw.g(phw.r(l7lVar, 128.0f), 16.0f), wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i2, (byte) 29);
        }
    }

    public static final void y(final em00 em00Var, final Function1 function1, final float f2, final i1r i1rVar, final boolean z, rk5 rk5Var, final int i2) {
        int i3;
        f6s f6sVarE;
        Function2 function2;
        vlf vlfVar = vlf.u;
        ja3 ja3Var = jy9.m;
        ofj ofjVar = al6.h;
        em00Var.getClass();
        function1.getClass();
        i1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1174623226);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(em00Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.e(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.f(i1rVar.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.i(z) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            int i4 = i3;
            if (z) {
                wceVar.F0(2102276930);
                o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), f2, 0.0f, 2);
                idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
                vlfVar.y(cy3.f(wceVar, o7lVarF, wa1Var4, R.string.visitations_section_title), new uvh(1.0f, true), null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
                mx8 mx8Var = zfx.a;
                l(em00Var, function1, wy8.d, 0L, null, wceVar, i4 & 126, 16);
                wceVar.w(true);
                wceVar.w(true);
                wceVar.w(false);
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function2 = new Function2() { // from class: xl00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                nat.y(em00Var, function1, f2, i1rVar, z, (rk5) obj, p45.i0(i2 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                nat.y(em00Var, function1, f2, i1rVar, z, (rk5) obj, p45.i0(i2 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                wceVar.F0(2103113000);
                wceVar.w(false);
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar, x05VarA, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar, q2qVarP3, wa1Var6);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar, numValueOf2, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar, qa0Var2);
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar, o7lVarF3, wa1Var8);
                o7l o7lVarH1 = ut3.H0(phw.e(l7lVar, 1.0f), f2, 0.0f, 2);
                idu iduVarA2 = hdu.a(ofjVar, ja3Var, wceVar, 54);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarH1);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA2, wa1Var5);
                h7z.f(wceVar, q2qVarP4, wa1Var6);
                u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
                vlfVar.y(cy3.f(wceVar, o7lVarF4, wa1Var8, R.string.visitations_section_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                wceVar = wceVar;
                i1r.Companion.getClass();
                h1r.a(i1rVar).e(k1r.Small, wceVar, 6);
                wceVar.w(true);
                mx8 mx8Var2 = zfx.a;
                l(em00Var, function1, py8.d, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), ut3.H0(l7lVar, f2 - 8.0f, 0.0f, 2), wceVar, i4 & 126, 0);
                wceVar.w(true);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            function2 = new Function2() { // from class: xl00
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            nat.y(em00Var, function1, f2, i1rVar, z, (rk5) obj, p45.i0(i2 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            nat.y(em00Var, function1, f2, i1rVar, z, (rk5) obj, p45.i0(i2 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void z(cpy cpyVar, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1135884314);
        int i3 = i2 | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            k71.b(function0, null, false, null, null, szr.K(-1440639145, wceVar, new d0d((Object) cpyVar, z, (byte) 5)), wceVar, ((i3 >> 6) & 14) | 196608, 30);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q1r((Object) cpyVar, z, (Object) function0, i2, (byte) 10);
        }
    }
}
