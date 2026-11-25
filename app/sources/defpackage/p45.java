package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Debug;
import android.util.Log;
import androidx.compose.material.AnchoredDragFinishedSignal;
import androidx.compose.runtime.b;
import androidx.fragment.app.Fragment;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class p45 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    public static final gh5 c;
    public static final pq8 d;
    public static final pq8 e;
    public static final pq8 f;
    public static final pq8 g;
    public static final pq8 h;

    static {
        byte b2 = 4;
        c = new gh5(false, 1890101041, new vh5(b2));
        d = new pq8("STATE_REG", b2);
        e = new pq8("STATE_COMPLETED", b2);
        f = new pq8("STATE_CANCELLED", b2);
        g = new pq8("NO_RESULT", b2);
        h = new pq8("PARAM_CLAUSE_0", b2);
    }

    public static final int A(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        nxa.b(c2, "Unexpected hex digit: ");
        return 0;
    }

    public static final LinkedHashMap B(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put((String) entry.getKey(), C(entry.getValue()));
        }
        return linkedHashMap2;
    }

    public static final Object C(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), C(entry.getValue()));
            }
            return linkedHashMap;
        }
        if (!(obj instanceof Collection)) {
            return obj;
        }
        ArrayList arrayList = new ArrayList(((Collection) obj).size());
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(C(it.next()));
        }
        return arrayList;
    }

    public static final void D(Throwable th, Continuation continuation) {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).getB();
        }
        ect ectVar = gct.c;
        continuation.resumeWith(new fct(th));
        throw th;
    }

    public static final boolean E(long j, long j2) {
        return j == j2;
    }

    public static final float F(float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f2)) & 8589934591L) / 3)) + 709952852);
        float f3 = fIntBitsToFloat - ((fIntBitsToFloat - (f2 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f3 - ((f3 - (f2 / (f3 * f3))) * 0.33333334f);
    }

    public static final ycd G(ycd ycdVar, CoroutineContext coroutineContext) {
        if (coroutineContext.get(hct.j) != null) {
            bwm.s(coroutineContext, "Flow context cannot contain job in it. Had ");
            return null;
        }
        if (coroutineContext.equals(h.b)) {
            return ycdVar;
        }
        return ycdVar instanceof r5e ? r5e.d((r5e) ycdVar, coroutineContext, 0, null, 6) : new kh4(ycdVar, coroutineContext, 0, null, 12);
    }

    public static final o7l H(o7l o7lVar, vmd vmdVar) {
        return o7lVar.d(new wmd(vmdVar));
    }

    public static final Object I(Object obj) {
        if (obj instanceof JSONObject) {
            return g0((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            if (obj instanceof BigDecimal) {
                return Double.valueOf(((BigDecimal) obj).doubleValue());
            }
            if (Intrinsics.f(obj, JSONObject.NULL)) {
                return null;
            }
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(I(jSONArray.get(i)));
        }
        return arrayList;
    }

    public static final ceh K(emv emvVar) {
        emvVar.getClass();
        if (emvVar instanceof yi6) {
            return ((yi6) emvVar).b;
        }
        if (emvVar instanceof fmv) {
            return K(((fmv) emvVar).a);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int L() {
        boolean zS = S();
        ?? r0 = zS;
        if (T()) {
            r0 = (zS ? 1 : 0) | 2;
        }
        return (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) ? r0 | 4 : r0;
    }

    public static Set M() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final String N(Style style) {
        Object next;
        String id;
        style.getClass();
        Set setA0 = w52.a0(new String[]{"osm-alltrails-lines-private", "at_polyline_anchor", "content.polyline", "recorder_map_divider"});
        Iterator<T> it = style.getStyleLayers().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!setA0.contains(((StyleObjectInfo) next).getId()));
        StyleObjectInfo styleObjectInfo = (StyleObjectInfo) next;
        return (styleObjectInfo == null || (id = styleObjectInfo.getId()) == null) ? "content_map_divider" : id;
    }

    public static int O(Context context, String str, String str2) {
        String packageName;
        Resources resources = context.getResources();
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i > 0) {
            try {
                packageName = context.getResources().getResourcePackageName(i);
                if ("android".equals(packageName)) {
                    packageName = context.getPackageName();
                }
            } catch (Resources.NotFoundException unused) {
                packageName = context.getPackageName();
            }
        } else {
            packageName = context.getPackageName();
        }
        return resources.getIdentifier(str, str2, packageName);
    }

    public static final nbv P(Object obj) {
        if (obj != cn1.b) {
            return (nbv) obj;
        }
        k530.f("Does not contain segment");
        return null;
    }

    public static String Q(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = a;
            cArr[i2] = cArr2[(b2 & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public static final boolean R(Object obj) {
        return obj == cn1.b;
    }

    public static boolean S() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    public static boolean T() {
        boolean zS = S();
        String str = Build.TAGS;
        if ((zS || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zS && new File("/system/xbin/su").exists();
        }
        return true;
    }

    public static int U(int i, int i2, int i3) throws IOException {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        k530.n(d6e.l("PROTOCOL_ERROR padding ", i3, i, " > remaining length "));
        return 0;
    }

    public static final float V(float f2, float f3, float f4) {
        return (f4 * f3) + ((1.0f - f4) * f2);
    }

    public static final int W(int i, float f2, int i2) {
        return i + ((int) Math.round(((double) (i2 - i)) * ((double) f2)));
    }

    public static final o7l X(o7l o7lVar, nvm nvmVar, qvm qvmVar) {
        return o7lVar.d(new rvm(nvmVar, qvmVar));
    }

    public static final o7l Y(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new o96(function1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object Z(yk6 yk6Var, Function0 function0, Function2 function2) {
        f11 f11Var;
        if (yk6Var instanceof f11) {
            f11Var = (f11) yk6Var;
            int i = f11Var.i;
            if ((i & Level.ALL_INT) != 0) {
                f11Var.i = i - Level.ALL_INT;
            } else {
                f11Var = new f11(yk6Var);
            }
        } else {
            f11Var = new f11(yk6Var);
        }
        Object obj = f11Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = f11Var.i;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                l11 l11Var = new l11(function0, function2, continuation, (byte) 0);
                f11Var.i = 1;
                if (al6.a0(l11Var, f11Var) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
        } catch (AnchoredDragFinishedSignal unused) {
        }
        return Unit.a;
    }

    public static ue1 a(int i, float f2, float f3) {
        if ((i & 2) != 0) {
            f3 = 0.0f;
        }
        return new ue1(szr.e, Float.valueOf(f2), new we1(f3), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static String a0(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes);
            return Q(messageDigest.digest());
        } catch (NoSuchAlgorithmException e2) {
            Log.e("FirebaseCrashlytics", "Could not create hashing algorithm: SHA-1, returning empty string.", e2);
            return "";
        }
    }

    public static final void b(Object obj, String str, o7l o7lVar, b2p b2pVar, b2p b2pVar2, Function1 function1, Function1 function2, zh6 zh6Var, rk5 rk5Var, int i, int i2, int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1693837359);
        o7l o7lVar2 = (i3 & 4) != 0 ? l7l.b : o7lVar;
        Object obj2 = null;
        b2p b2pVar3 = (i3 & 8) != 0 ? null : b2pVar;
        b2p b2pVar4 = (i3 & 16) != 0 ? null : b2pVar2;
        Function1 function3 = (i3 & 128) != 0 ? null : function1;
        Function1 function4 = (i3 & 256) != 0 ? null : function2;
        ka3 ka3Var = jy9.g;
        zh6 zh6Var2 = (i3 & 1024) != 0 ? ofj.h : zh6Var;
        mr5 mr5Var = doj.h;
        u1s u1sVarS0 = ut3.s0(r5j.a, wceVar);
        int i4 = i << 3;
        int i5 = (i & SyslogConstants.LOG_ALERT) | 2392584 | (i4 & 7168) | (29360128 & i4) | (234881024 & i4) | (i4 & 1879048192);
        byte b2 = 14;
        int i6 = ((i >> 27) & 14) | ((i2 << 3) & SyslogConstants.LOG_ALERT);
        wceVar.G0(-1481548872);
        zh6 zh6Var3 = zh6Var2;
        p72 p72Var = new p72(obj, mr5Var, u1sVarS0);
        b2s b2sVar = kb20.b;
        Function1 y5zVar = (b2pVar3 == null && b2pVar4 == null && b2pVar4 == null) ? n72.u : new y5z(b2pVar3, b2pVar4, b2pVar4, (byte) 15);
        y5z y5zVar2 = (function3 == null && function4 == null) ? null : new y5z(obj2, function3, function4, b2);
        int i7 = i6 << 15;
        ut3.H(p72Var, str, o7lVar2, y5zVar, y5zVar2, ka3Var, zh6Var3, 1, wceVar, (i5 & SyslogConstants.LOG_ALERT) | ((i5 >> 3) & 896) | (458752 & i7) | (i7 & 3670016), 0);
        wceVar.D();
        wceVar.D();
    }

    public static final void b0(Continuation continuation, j2 j2Var) {
        try {
            Continuation continuationB = ozg.b(continuation);
            ect ectVar = gct.c;
            al6.O0(Unit.a, continuationB);
        } catch (Throwable th) {
            D(th, j2Var);
            throw null;
        }
    }

    public static final void c(Object obj, String str, o7l o7lVar, Function1 function1, zh6 zh6Var, rk5 rk5Var, int i, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1451072229);
        o7l o7lVar2 = (i2 & 4) != 0 ? l7l.b : o7lVar;
        Function1 function2 = (i2 & 16) != 0 ? null : function1;
        ka3 ka3Var = jy9.g;
        zh6 zh6Var2 = (i2 & 64) != 0 ? ofj.h : zh6Var;
        int i3 = (i2 & 512) != 0 ? 1 : 3;
        mr5 mr5Var = doj.h;
        u1s u1sVarS0 = ut3.s0(r5j.a, wceVar);
        int i4 = i << 3;
        int i5 = (i & SyslogConstants.LOG_ALERT) | 520 | (i4 & 7168) | (i4 & 57344) | (i4 & 458752) | (i4 & 3670016) | (i4 & 29360128) | (i4 & 234881024) | (i4 & 1879048192);
        wceVar.G0(2032051394);
        p72 p72Var = new p72(obj, mr5Var, u1sVarS0);
        int i6 = i5 >> 3;
        ut3.H(p72Var, str, o7lVar2, n72.u, function2, ka3Var, zh6Var2, i3, wceVar, (i5 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (i6 & 57344) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128) | (i6 & 234881024) | ((((i >> 27) & 14) << 27) & 1879048192), 0);
        wceVar.D();
        wceVar.D();
    }

    public static final void c0(Function2 function2, Object obj, Continuation continuation) {
        try {
            Continuation continuationB = ozg.b(ozg.a(function2, obj, continuation));
            ect ectVar = gct.c;
            al6.O0(Unit.a, continuationB);
        } catch (Throwable th) {
            D(th, continuation);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x010c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0116  */
    /* JADX WARN: Code duplicated, block: B:105:0x0119  */
    /* JADX WARN: Code duplicated, block: B:107:0x011e  */
    /* JADX WARN: Code duplicated, block: B:110:0x012e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0131  */
    /* JADX WARN: Code duplicated, block: B:114:0x013a  */
    /* JADX WARN: Code duplicated, block: B:116:0x014a  */
    /* JADX WARN: Code duplicated, block: B:133:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x017d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0180  */
    /* JADX WARN: Code duplicated, block: B:138:0x0186  */
    /* JADX WARN: Code duplicated, block: B:139:0x0192  */
    /* JADX WARN: Code duplicated, block: B:141:0x0196  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:149:0x01af  */
    /* JADX WARN: Code duplicated, block: B:151:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:154:0x01be  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:158:0x0222  */
    /* JADX WARN: Code duplicated, block: B:161:0x0235  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:99:0x0104  */
    public static final void d(o7l o7lVar, e1i e1iVar, aso asoVar, l42 l42Var, yy yyVar, nbd nbdVar, boolean z, t51 t51Var, Function1 function1, rk5 rk5Var, int i, int i2) {
        int i3;
        e1i e1iVarA;
        aso csoVar;
        int i4;
        l42 l42Var2;
        int i5;
        yy yyVar2;
        int i6;
        nbd nbdVarH;
        int i7;
        boolean z2;
        int i8;
        t51 t51Var2;
        boolean z3;
        wce wceVar;
        o7l o7lVar2;
        e1i e1iVar2;
        aso asoVar2;
        l42 l42Var3;
        yy yyVar3;
        nbd nbdVar2;
        boolean z4;
        f6s f6sVarE;
        o7l o7lVar3;
        t51 t51VarA;
        yy yyVar4;
        nbd nbdVar3;
        boolean z5;
        o7l o7lVar4;
        int i9;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(53695811);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar2.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                e1iVarA = e1iVar;
                int i11 = wceVar2.h(e1iVarA) ? 32 : 16;
                i3 |= i11;
            } else {
                e1iVarA = e1iVar;
            }
            i3 |= i11;
        } else {
            e1iVarA = e1iVar;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                csoVar = asoVar;
                i3 |= wceVar2.h(csoVar) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (wceVar2.i(false)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    l42Var2 = l42Var;
                    int i13 = wceVar2.h(l42Var2) ? 16384 : 8192;
                    i3 |= i13;
                } else {
                    l42Var2 = l42Var;
                }
                i3 |= i13;
            } else {
                l42Var2 = l42Var;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    yyVar2 = yyVar;
                    if (wceVar2.h(yyVar2)) {
                        i6 = 131072;
                    } else {
                        i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i6;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        nbdVarH = nbdVar;
                        int i14 = wceVar2.h(nbdVarH) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                        i3 |= i14;
                    } else {
                        nbdVarH = nbdVar;
                    }
                    i3 |= i14;
                } else {
                    nbdVarH = nbdVar;
                }
                i7 = i2 & 128;
                if (i7 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (wceVar2.i(z2)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i3 |= i8;
                    }
                    if ((i & 100663296) == 0) {
                        if ((i2 & 256) == 0) {
                            t51Var2 = t51Var;
                            int i15 = wceVar2.h(t51Var2) ? 67108864 : 33554432;
                            i3 |= i15;
                        } else {
                            t51Var2 = t51Var;
                        }
                        i3 |= i15;
                    } else {
                        t51Var2 = t51Var;
                    }
                    if ((i & 805306368) != 0) {
                        if (wceVar2.j(function1)) {
                            i9 = 536870912;
                        } else {
                            i9 = 268435456;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (wceVar2.t0(i3 & 1, z3)) {
                        wceVar2.y0();
                        if ((i & 1) != 0 || wceVar2.R()) {
                            if (i10 != 0) {
                                o7lVar3 = l7l.b;
                            } else {
                                o7lVar3 = o7lVar;
                            }
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                                e1iVarA = h1i.a(0, 0, wceVar2, 3);
                            }
                            if (i12 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                l42Var2 = al6.d;
                            }
                            if (i5 != 0) {
                                yyVar2 = jy9.o;
                            }
                            if ((i2 & 64) != 0) {
                                i3 &= -3670017;
                                nbdVarH = uhj.H(wceVar2);
                            }
                            if (i7 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                t51VarA = uqo.a(wceVar2);
                            } else {
                                t51VarA = t51Var2;
                            }
                            yyVar4 = yyVar2;
                            nbdVar3 = nbdVarH;
                            z5 = z2;
                            o7lVar4 = o7lVar3;
                        } else {
                            wceVar2.w0();
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                            if ((i2 & 64) != 0) {
                                i3 &= -3670017;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                            }
                            csoVar = csoVar;
                            l42Var2 = l42Var2;
                            t51VarA = t51Var2;
                            yyVar4 = yyVar2;
                            nbdVar3 = nbdVarH;
                            z5 = z2;
                            o7lVar4 = o7lVar;
                        }
                        e1i e1iVar3 = e1iVarA;
                        wceVar2.x();
                        int i16 = i3 >> 3;
                        wceVar = wceVar2;
                        jq6.i(o7lVar4, e1iVar3, csoVar, true, nbdVar3, z5, t51VarA, yyVar4, l42Var2, null, null, function1, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (458752 & i16) | (3670016 & i16) | (i16 & 29360128) | ((i3 << 12) & 1879048192), ((i3 >> 12) & 14) | ((i3 >> 18) & 7168), 6400);
                        o7lVar2 = o7lVar4;
                        e1iVar2 = e1iVar3;
                        asoVar2 = csoVar;
                        nbdVar2 = nbdVar3;
                        z4 = z5;
                        t51Var2 = t51VarA;
                        yyVar3 = yyVar4;
                        l42Var3 = l42Var2;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        e1iVar2 = e1iVarA;
                        asoVar2 = csoVar;
                        l42Var3 = l42Var2;
                        yyVar3 = yyVar2;
                        nbdVar2 = nbdVarH;
                        z4 = z2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar2, l42Var3, yyVar3, nbdVar2, z4, t51Var2, function1, i, i2, (byte) 1);
                    }
                }
                i3 |= 12582912;
                z2 = z;
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        t51Var2 = t51Var;
                        if (wceVar2.h(t51Var2)) {
                        }
                        i3 |= i15;
                    } else {
                        t51Var2 = t51Var;
                    }
                    i3 |= i15;
                } else {
                    t51Var2 = t51Var;
                }
                if ((i & 805306368) != 0) {
                    if (wceVar2.j(function1)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i3 |= i9;
                }
                if ((i3 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i3 & 1, z3)) {
                    wceVar2.y0();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        }
                        if (i12 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            l42Var2 = al6.d;
                        }
                        if (i5 != 0) {
                            yyVar2 = jy9.o;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                            nbdVarH = uhj.H(wceVar2);
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            t51VarA = uqo.a(wceVar2);
                        } else {
                            t51VarA = t51Var2;
                        }
                        yyVar4 = yyVar2;
                        nbdVar3 = nbdVarH;
                        z5 = z2;
                        o7lVar4 = o7lVar3;
                    } else {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        }
                        if (i12 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            l42Var2 = al6.d;
                        }
                        if (i5 != 0) {
                            yyVar2 = jy9.o;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                            nbdVarH = uhj.H(wceVar2);
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            t51VarA = uqo.a(wceVar2);
                        } else {
                            t51VarA = t51Var2;
                        }
                        yyVar4 = yyVar2;
                        nbdVar3 = nbdVarH;
                        z5 = z2;
                        o7lVar4 = o7lVar3;
                    }
                    e1i e1iVar4 = e1iVarA;
                    wceVar2.x();
                    int i17 = i3 >> 3;
                    wceVar = wceVar2;
                    jq6.i(o7lVar4, e1iVar4, csoVar, true, nbdVar3, z5, t51VarA, yyVar4, l42Var2, null, null, function1, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (458752 & i17) | (3670016 & i17) | (i17 & 29360128) | ((i3 << 12) & 1879048192), ((i3 >> 12) & 14) | ((i3 >> 18) & 7168), 6400);
                    o7lVar2 = o7lVar4;
                    e1iVar2 = e1iVar4;
                    asoVar2 = csoVar;
                    nbdVar2 = nbdVar3;
                    z4 = z5;
                    t51Var2 = t51VarA;
                    yyVar3 = yyVar4;
                    l42Var3 = l42Var2;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    e1iVar2 = e1iVarA;
                    asoVar2 = csoVar;
                    l42Var3 = l42Var2;
                    yyVar3 = yyVar2;
                    nbdVar2 = nbdVarH;
                    z4 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar2, l42Var3, yyVar3, nbdVar2, z4, t51Var2, function1, i, i2, (byte) 1);
                }
            }
            i3 |= 196608;
            yyVar2 = yyVar;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    nbdVarH = nbdVar;
                    if (wceVar2.h(nbdVarH)) {
                    }
                    i3 |= i14;
                } else {
                    nbdVarH = nbdVar;
                }
                i3 |= i14;
            } else {
                nbdVarH = nbdVar;
            }
            i7 = i2 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (wceVar2.i(z2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i3 |= i8;
                }
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        t51Var2 = t51Var;
                        if (wceVar2.h(t51Var2)) {
                        }
                        i3 |= i15;
                    } else {
                        t51Var2 = t51Var;
                    }
                    i3 |= i15;
                } else {
                    t51Var2 = t51Var;
                }
                if ((i & 805306368) != 0) {
                    if (wceVar2.j(function1)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i3 |= i9;
                }
                if ((i3 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i3 & 1, z3)) {
                    wceVar2.y0();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        }
                        if (i12 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            l42Var2 = al6.d;
                        }
                        if (i5 != 0) {
                            yyVar2 = jy9.o;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                            nbdVarH = uhj.H(wceVar2);
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            t51VarA = uqo.a(wceVar2);
                        } else {
                            t51VarA = t51Var2;
                        }
                        yyVar4 = yyVar2;
                        nbdVar3 = nbdVarH;
                        z5 = z2;
                        o7lVar4 = o7lVar3;
                    } else {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        }
                        if (i12 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            l42Var2 = al6.d;
                        }
                        if (i5 != 0) {
                            yyVar2 = jy9.o;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                            nbdVarH = uhj.H(wceVar2);
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            t51VarA = uqo.a(wceVar2);
                        } else {
                            t51VarA = t51Var2;
                        }
                        yyVar4 = yyVar2;
                        nbdVar3 = nbdVarH;
                        z5 = z2;
                        o7lVar4 = o7lVar3;
                    }
                    e1i e1iVar5 = e1iVarA;
                    wceVar2.x();
                    int i18 = i3 >> 3;
                    wceVar = wceVar2;
                    jq6.i(o7lVar4, e1iVar5, csoVar, true, nbdVar3, z5, t51VarA, yyVar4, l42Var2, null, null, function1, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (458752 & i18) | (3670016 & i18) | (i18 & 29360128) | ((i3 << 12) & 1879048192), ((i3 >> 12) & 14) | ((i3 >> 18) & 7168), 6400);
                    o7lVar2 = o7lVar4;
                    e1iVar2 = e1iVar5;
                    asoVar2 = csoVar;
                    nbdVar2 = nbdVar3;
                    z4 = z5;
                    t51Var2 = t51VarA;
                    yyVar3 = yyVar4;
                    l42Var3 = l42Var2;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    e1iVar2 = e1iVarA;
                    asoVar2 = csoVar;
                    l42Var3 = l42Var2;
                    yyVar3 = yyVar2;
                    nbdVar2 = nbdVarH;
                    z4 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar2, l42Var3, yyVar3, nbdVar2, z4, t51Var2, function1, i, i2, (byte) 1);
                }
            }
            i3 |= 12582912;
            z2 = z;
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    t51Var2 = t51Var;
                    if (wceVar2.h(t51Var2)) {
                    }
                    i3 |= i15;
                } else {
                    t51Var2 = t51Var;
                }
                i3 |= i15;
            } else {
                t51Var2 = t51Var;
            }
            if ((i & 805306368) != 0) {
                if (wceVar2.j(function1)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((i3 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i3 & 1, z3)) {
                wceVar2.y0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                    }
                    if (i12 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        l42Var2 = al6.d;
                    }
                    if (i5 != 0) {
                        yyVar2 = jy9.o;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        nbdVarH = uhj.H(wceVar2);
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        t51VarA = uqo.a(wceVar2);
                    } else {
                        t51VarA = t51Var2;
                    }
                    yyVar4 = yyVar2;
                    nbdVar3 = nbdVarH;
                    z5 = z2;
                    o7lVar4 = o7lVar3;
                } else {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                    }
                    if (i12 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        l42Var2 = al6.d;
                    }
                    if (i5 != 0) {
                        yyVar2 = jy9.o;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        nbdVarH = uhj.H(wceVar2);
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        t51VarA = uqo.a(wceVar2);
                    } else {
                        t51VarA = t51Var2;
                    }
                    yyVar4 = yyVar2;
                    nbdVar3 = nbdVarH;
                    z5 = z2;
                    o7lVar4 = o7lVar3;
                }
                e1i e1iVar6 = e1iVarA;
                wceVar2.x();
                int i19 = i3 >> 3;
                wceVar = wceVar2;
                jq6.i(o7lVar4, e1iVar6, csoVar, true, nbdVar3, z5, t51VarA, yyVar4, l42Var2, null, null, function1, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (458752 & i19) | (3670016 & i19) | (i19 & 29360128) | ((i3 << 12) & 1879048192), ((i3 >> 12) & 14) | ((i3 >> 18) & 7168), 6400);
                o7lVar2 = o7lVar4;
                e1iVar2 = e1iVar6;
                asoVar2 = csoVar;
                nbdVar2 = nbdVar3;
                z4 = z5;
                t51Var2 = t51VarA;
                yyVar3 = yyVar4;
                l42Var3 = l42Var2;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                e1iVar2 = e1iVarA;
                asoVar2 = csoVar;
                l42Var3 = l42Var2;
                yyVar3 = yyVar2;
                nbdVar2 = nbdVarH;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar2, l42Var3, yyVar3, nbdVar2, z4, t51Var2, function1, i, i2, (byte) 1);
            }
        }
        i3 |= 384;
        csoVar = asoVar;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (wceVar2.i(false)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                l42Var2 = l42Var;
                if (wceVar2.h(l42Var2)) {
                }
                i3 |= i13;
            } else {
                l42Var2 = l42Var;
            }
            i3 |= i13;
        } else {
            l42Var2 = l42Var;
        }
        i5 = i2 & 32;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                yyVar2 = yyVar;
                if (wceVar2.h(yyVar2)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i6;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    nbdVarH = nbdVar;
                    if (wceVar2.h(nbdVarH)) {
                    }
                    i3 |= i14;
                } else {
                    nbdVarH = nbdVar;
                }
                i3 |= i14;
            } else {
                nbdVarH = nbdVar;
            }
            i7 = i2 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (wceVar2.i(z2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i3 |= i8;
                }
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        t51Var2 = t51Var;
                        if (wceVar2.h(t51Var2)) {
                        }
                        i3 |= i15;
                    } else {
                        t51Var2 = t51Var;
                    }
                    i3 |= i15;
                } else {
                    t51Var2 = t51Var;
                }
                if ((i & 805306368) != 0) {
                    if (wceVar2.j(function1)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i3 |= i9;
                }
                if ((i3 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i3 & 1, z3)) {
                    wceVar2.y0();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        }
                        if (i12 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            l42Var2 = al6.d;
                        }
                        if (i5 != 0) {
                            yyVar2 = jy9.o;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                            nbdVarH = uhj.H(wceVar2);
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            t51VarA = uqo.a(wceVar2);
                        } else {
                            t51VarA = t51Var2;
                        }
                        yyVar4 = yyVar2;
                        nbdVar3 = nbdVarH;
                        z5 = z2;
                        o7lVar4 = o7lVar3;
                    } else {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        }
                        if (i12 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            l42Var2 = al6.d;
                        }
                        if (i5 != 0) {
                            yyVar2 = jy9.o;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                            nbdVarH = uhj.H(wceVar2);
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            t51VarA = uqo.a(wceVar2);
                        } else {
                            t51VarA = t51Var2;
                        }
                        yyVar4 = yyVar2;
                        nbdVar3 = nbdVarH;
                        z5 = z2;
                        o7lVar4 = o7lVar3;
                    }
                    e1i e1iVar7 = e1iVarA;
                    wceVar2.x();
                    int i110 = i3 >> 3;
                    wceVar = wceVar2;
                    jq6.i(o7lVar4, e1iVar7, csoVar, true, nbdVar3, z5, t51VarA, yyVar4, l42Var2, null, null, function1, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (458752 & i110) | (3670016 & i110) | (i110 & 29360128) | ((i3 << 12) & 1879048192), ((i3 >> 12) & 14) | ((i3 >> 18) & 7168), 6400);
                    o7lVar2 = o7lVar4;
                    e1iVar2 = e1iVar7;
                    asoVar2 = csoVar;
                    nbdVar2 = nbdVar3;
                    z4 = z5;
                    t51Var2 = t51VarA;
                    yyVar3 = yyVar4;
                    l42Var3 = l42Var2;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    e1iVar2 = e1iVarA;
                    asoVar2 = csoVar;
                    l42Var3 = l42Var2;
                    yyVar3 = yyVar2;
                    nbdVar2 = nbdVarH;
                    z4 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar2, l42Var3, yyVar3, nbdVar2, z4, t51Var2, function1, i, i2, (byte) 1);
                }
            }
            i3 |= 12582912;
            z2 = z;
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    t51Var2 = t51Var;
                    if (wceVar2.h(t51Var2)) {
                    }
                    i3 |= i15;
                } else {
                    t51Var2 = t51Var;
                }
                i3 |= i15;
            } else {
                t51Var2 = t51Var;
            }
            if ((i & 805306368) != 0) {
                if (wceVar2.j(function1)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((i3 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i3 & 1, z3)) {
                wceVar2.y0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                    }
                    if (i12 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        l42Var2 = al6.d;
                    }
                    if (i5 != 0) {
                        yyVar2 = jy9.o;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        nbdVarH = uhj.H(wceVar2);
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        t51VarA = uqo.a(wceVar2);
                    } else {
                        t51VarA = t51Var2;
                    }
                    yyVar4 = yyVar2;
                    nbdVar3 = nbdVarH;
                    z5 = z2;
                    o7lVar4 = o7lVar3;
                } else {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                    }
                    if (i12 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        l42Var2 = al6.d;
                    }
                    if (i5 != 0) {
                        yyVar2 = jy9.o;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        nbdVarH = uhj.H(wceVar2);
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        t51VarA = uqo.a(wceVar2);
                    } else {
                        t51VarA = t51Var2;
                    }
                    yyVar4 = yyVar2;
                    nbdVar3 = nbdVarH;
                    z5 = z2;
                    o7lVar4 = o7lVar3;
                }
                e1i e1iVar8 = e1iVarA;
                wceVar2.x();
                int i111 = i3 >> 3;
                wceVar = wceVar2;
                jq6.i(o7lVar4, e1iVar8, csoVar, true, nbdVar3, z5, t51VarA, yyVar4, l42Var2, null, null, function1, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (458752 & i111) | (3670016 & i111) | (i111 & 29360128) | ((i3 << 12) & 1879048192), ((i3 >> 12) & 14) | ((i3 >> 18) & 7168), 6400);
                o7lVar2 = o7lVar4;
                e1iVar2 = e1iVar8;
                asoVar2 = csoVar;
                nbdVar2 = nbdVar3;
                z4 = z5;
                t51Var2 = t51VarA;
                yyVar3 = yyVar4;
                l42Var3 = l42Var2;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                e1iVar2 = e1iVarA;
                asoVar2 = csoVar;
                l42Var3 = l42Var2;
                yyVar3 = yyVar2;
                nbdVar2 = nbdVarH;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar2, l42Var3, yyVar3, nbdVar2, z4, t51Var2, function1, i, i2, (byte) 1);
            }
        }
        i3 |= 196608;
        yyVar2 = yyVar;
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                nbdVarH = nbdVar;
                if (wceVar2.h(nbdVarH)) {
                }
                i3 |= i14;
            } else {
                nbdVarH = nbdVar;
            }
            i3 |= i14;
        } else {
            nbdVarH = nbdVar;
        }
        i7 = i2 & 128;
        if (i7 != 0) {
            if ((12582912 & i) == 0) {
                z2 = z;
                if (wceVar2.i(z2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i3 |= i8;
            }
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    t51Var2 = t51Var;
                    if (wceVar2.h(t51Var2)) {
                    }
                    i3 |= i15;
                } else {
                    t51Var2 = t51Var;
                }
                i3 |= i15;
            } else {
                t51Var2 = t51Var;
            }
            if ((i & 805306368) != 0) {
                if (wceVar2.j(function1)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((i3 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i3 & 1, z3)) {
                wceVar2.y0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                    }
                    if (i12 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        l42Var2 = al6.d;
                    }
                    if (i5 != 0) {
                        yyVar2 = jy9.o;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        nbdVarH = uhj.H(wceVar2);
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        t51VarA = uqo.a(wceVar2);
                    } else {
                        t51VarA = t51Var2;
                    }
                    yyVar4 = yyVar2;
                    nbdVar3 = nbdVarH;
                    z5 = z2;
                    o7lVar4 = o7lVar3;
                } else {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                    }
                    if (i12 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        l42Var2 = al6.d;
                    }
                    if (i5 != 0) {
                        yyVar2 = jy9.o;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        nbdVarH = uhj.H(wceVar2);
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        t51VarA = uqo.a(wceVar2);
                    } else {
                        t51VarA = t51Var2;
                    }
                    yyVar4 = yyVar2;
                    nbdVar3 = nbdVarH;
                    z5 = z2;
                    o7lVar4 = o7lVar3;
                }
                e1i e1iVar9 = e1iVarA;
                wceVar2.x();
                int i112 = i3 >> 3;
                wceVar = wceVar2;
                jq6.i(o7lVar4, e1iVar9, csoVar, true, nbdVar3, z5, t51VarA, yyVar4, l42Var2, null, null, function1, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (458752 & i112) | (3670016 & i112) | (i112 & 29360128) | ((i3 << 12) & 1879048192), ((i3 >> 12) & 14) | ((i3 >> 18) & 7168), 6400);
                o7lVar2 = o7lVar4;
                e1iVar2 = e1iVar9;
                asoVar2 = csoVar;
                nbdVar2 = nbdVar3;
                z4 = z5;
                t51Var2 = t51VarA;
                yyVar3 = yyVar4;
                l42Var3 = l42Var2;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                e1iVar2 = e1iVarA;
                asoVar2 = csoVar;
                l42Var3 = l42Var2;
                yyVar3 = yyVar2;
                nbdVar2 = nbdVarH;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar2, l42Var3, yyVar3, nbdVar2, z4, t51Var2, function1, i, i2, (byte) 1);
            }
        }
        i3 |= 12582912;
        z2 = z;
        if ((i & 100663296) == 0) {
            if ((i2 & 256) == 0) {
                t51Var2 = t51Var;
                if (wceVar2.h(t51Var2)) {
                }
                i3 |= i15;
            } else {
                t51Var2 = t51Var;
            }
            i3 |= i15;
        } else {
            t51Var2 = t51Var;
        }
        if ((i & 805306368) != 0) {
            if (wceVar2.j(function1)) {
                i9 = 536870912;
            } else {
                i9 = 268435456;
            }
            i3 |= i9;
        }
        if ((i3 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i3 & 1, z3)) {
            wceVar2.y0();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    e1iVarA = h1i.a(0, 0, wceVar2, 3);
                }
                if (i12 != 0) {
                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    l42Var2 = al6.d;
                }
                if (i5 != 0) {
                    yyVar2 = jy9.o;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    nbdVarH = uhj.H(wceVar2);
                }
                if (i7 != 0) {
                    z2 = true;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    t51VarA = uqo.a(wceVar2);
                } else {
                    t51VarA = t51Var2;
                }
                yyVar4 = yyVar2;
                nbdVar3 = nbdVarH;
                z5 = z2;
                o7lVar4 = o7lVar3;
            } else {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    e1iVarA = h1i.a(0, 0, wceVar2, 3);
                }
                if (i12 != 0) {
                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    l42Var2 = al6.d;
                }
                if (i5 != 0) {
                    yyVar2 = jy9.o;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    nbdVarH = uhj.H(wceVar2);
                }
                if (i7 != 0) {
                    z2 = true;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    t51VarA = uqo.a(wceVar2);
                } else {
                    t51VarA = t51Var2;
                }
                yyVar4 = yyVar2;
                nbdVar3 = nbdVarH;
                z5 = z2;
                o7lVar4 = o7lVar3;
            }
            e1i e1iVar10 = e1iVarA;
            wceVar2.x();
            int i113 = i3 >> 3;
            wceVar = wceVar2;
            jq6.i(o7lVar4, e1iVar10, csoVar, true, nbdVar3, z5, t51VarA, yyVar4, l42Var2, null, null, function1, wceVar, (i3 & 14) | 24576 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 7168) | (458752 & i113) | (3670016 & i113) | (i113 & 29360128) | ((i3 << 12) & 1879048192), ((i3 >> 12) & 14) | ((i3 >> 18) & 7168), 6400);
            o7lVar2 = o7lVar4;
            e1iVar2 = e1iVar10;
            asoVar2 = csoVar;
            nbdVar2 = nbdVar3;
            z4 = z5;
            t51Var2 = t51VarA;
            yyVar3 = yyVar4;
            l42Var3 = l42Var2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            e1iVar2 = e1iVarA;
            asoVar2 = csoVar;
            l42Var3 = l42Var2;
            yyVar3 = yyVar2;
            nbdVar2 = nbdVarH;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar2, l42Var3, yyVar3, nbdVar2, z4, t51Var2, function1, i, i2, (byte) 1);
        }
    }

    public static String d0(FileInputStream fileInputStream) {
        Scanner scannerUseDelimiter = new Scanner(fileInputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    public static final void e(o7l o7lVar, e1i e1iVar, aso asoVar, l42 l42Var, yy yyVar, nbd nbdVar, boolean z, final bpj bpjVar, rk5 rk5Var, final int i) {
        final o7l o7lVar2;
        final e1i e1iVar2;
        final aso asoVar2;
        final l42 l42Var2;
        final yy yyVar2;
        final nbd nbdVar2;
        final boolean z2;
        e1i e1iVarA;
        int i2;
        o7l o7lVar3;
        aso asoVar3;
        l42 l42Var3;
        boolean z3;
        yy yyVar3;
        nbd nbdVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-740714857);
        int i3 = i | 13315478 | (wceVar.j(bpjVar) ? 67108864 : 33554432);
        if (wceVar.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                e1iVarA = h1i.a(0, 0, wceVar, 3);
                cso csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                g42 g42Var = al6.d;
                ia3 ia3Var = jy9.o;
                cn8 cn8VarH = uhj.H(wceVar);
                i2 = i3 & (-3727473);
                o7lVar3 = l7l.b;
                asoVar3 = csoVar;
                l42Var3 = g42Var;
                z3 = true;
                yyVar3 = ia3Var;
                nbdVar3 = cn8VarH;
            } else {
                wceVar.w0();
                e1iVarA = e1iVar;
                asoVar3 = asoVar;
                l42Var3 = l42Var;
                yyVar3 = yyVar;
                z3 = z;
                i2 = i3 & (-3727473);
                o7lVar3 = o7lVar;
                nbdVar3 = nbdVar;
            }
            wceVar.x();
            d(o7lVar3, e1iVarA, asoVar3, l42Var3, yyVar3, nbdVar3, z3, uqo.a(wceVar), bpjVar, wceVar, ((i2 << 3) & 1879048192) | 12782982, 0);
            o7lVar2 = o7lVar3;
            e1iVar2 = e1iVarA;
            asoVar2 = asoVar3;
            l42Var2 = l42Var3;
            yyVar2 = yyVar3;
            nbdVar2 = nbdVar3;
            z2 = z3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            e1iVar2 = e1iVar;
            asoVar2 = asoVar;
            l42Var2 = l42Var;
            yyVar2 = yyVar;
            nbdVar2 = nbdVar;
            z2 = z;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(e1iVar2, asoVar2, l42Var2, yyVar2, nbdVar2, z2, bpjVar, i) { // from class: cwh
                public final /* synthetic */ e1i c;
                public final /* synthetic */ aso d;
                public final /* synthetic */ l42 e;
                public final /* synthetic */ yy f;
                public final /* synthetic */ nbd g;
                public final /* synthetic */ boolean h;
                public final /* synthetic */ bpj i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    p45.e(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final Object e0(Object obj) {
        if (obj instanceof Map) {
            return f0((Map) obj);
        }
        if (obj instanceof Collection) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                jSONArray.put(e0(it.next()));
            }
            return jSONArray;
        }
        if (!(obj instanceof Object[])) {
            return obj;
        }
        Object[] objArr = (Object[]) obj;
        JSONArray jSONArray2 = new JSONArray();
        int i = 0;
        while (true) {
            if (!(i < objArr.length)) {
                return jSONArray2;
            }
            int i2 = i + 1;
            try {
                jSONArray2.put(e0(objArr[i]));
                i = i2;
            } catch (ArrayIndexOutOfBoundsException e2) {
                wg3.r(e2.getMessage());
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0150  */
    /* JADX WARN: Code duplicated, block: B:115:0x0153  */
    /* JADX WARN: Code duplicated, block: B:118:0x0159  */
    /* JADX WARN: Code duplicated, block: B:119:0x0166  */
    /* JADX WARN: Code duplicated, block: B:121:0x016a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0171  */
    /* JADX WARN: Code duplicated, block: B:125:0x0176  */
    /* JADX WARN: Code duplicated, block: B:126:0x017b  */
    /* JADX WARN: Code duplicated, block: B:128:0x017e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0181  */
    /* JADX WARN: Code duplicated, block: B:132:0x0186  */
    /* JADX WARN: Code duplicated, block: B:133:0x018d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0190  */
    /* JADX WARN: Code duplicated, block: B:138:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:141:0x0200  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00de  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x010d  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public static final void f(o7l o7lVar, e1i e1iVar, aso asoVar, i42 i42Var, ja3 ja3Var, nbd nbdVar, boolean z, t51 t51Var, Function1 function1, rk5 rk5Var, int i, int i2) {
        int i3;
        e1i e1iVarA;
        aso asoVar2;
        int i4;
        i42 i42Var2;
        int i5;
        ja3 ja3Var2;
        int i6;
        nbd nbdVar2;
        int i7;
        boolean z2;
        int i8;
        int i9;
        boolean z3;
        wce wceVar;
        o7l o7lVar2;
        t51 t51Var2;
        e1i e1iVar2;
        aso asoVar3;
        i42 i42Var3;
        ja3 ja3Var3;
        nbd nbdVar3;
        boolean z4;
        f6s f6sVarE;
        o7l o7lVar3;
        int i10;
        aso csoVar;
        i42 i42Var4;
        ja3 ja3Var4;
        nbd nbdVarH;
        o7l o7lVar4;
        int i11;
        i42 i42Var5;
        ja3 ja3Var5;
        nbd nbdVar4;
        t51 t51VarA;
        boolean z5;
        aso asoVar4;
        int i12;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1884325601);
        int i13 = i2 & 1;
        if (i13 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar2.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                e1iVarA = e1iVar;
                int i14 = wceVar2.h(e1iVarA) ? 32 : 16;
                i3 |= i14;
            } else {
                e1iVarA = e1iVar;
            }
            i3 |= i14;
        } else {
            e1iVarA = e1iVar;
        }
        int i15 = i2 & 4;
        if (i15 == 0) {
            if ((i & 384) == 0) {
                asoVar2 = asoVar;
                i3 |= wceVar2.h(asoVar2) ? 256 : 128;
            }
            i4 = i3 | 3072;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    i42Var2 = i42Var;
                    int i16 = wceVar2.h(i42Var2) ? 16384 : 8192;
                    i4 |= i16;
                } else {
                    i42Var2 = i42Var;
                }
                i4 |= i16;
            } else {
                i42Var2 = i42Var;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    ja3Var2 = ja3Var;
                    if (wceVar2.h(ja3Var2)) {
                        i6 = 131072;
                    } else {
                        i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i6;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        nbdVar2 = nbdVar;
                        int i17 = wceVar2.h(nbdVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                        i4 |= i17;
                    } else {
                        nbdVar2 = nbdVar;
                    }
                    i4 |= i17;
                } else {
                    nbdVar2 = nbdVar;
                }
                i7 = i2 & 128;
                if (i7 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (wceVar2.i(z2)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i4 |= i8;
                    }
                    if ((100663296 & i) == 0) {
                        i4 |= 33554432;
                    }
                    if ((805306368 & i) != 0) {
                        if (wceVar2.j(function1)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i4 |= i12;
                    }
                    i9 = i4;
                    if ((i4 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (wceVar2.t0(i9 & 1, z3)) {
                        wceVar2.y0();
                        if ((i & 1) != 0 || wceVar2.R()) {
                            if (i13 != 0) {
                                o7lVar3 = l7l.b;
                            } else {
                                o7lVar3 = o7lVar;
                            }
                            if ((i2 & 2) != 0) {
                                e1iVarA = h1i.a(0, 0, wceVar2, 3);
                                i10 = i9 & (-113);
                            } else {
                                i10 = i9;
                            }
                            if (i15 != 0) {
                                csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                csoVar = asoVar2;
                            }
                            if ((i2 & 16) != 0) {
                                i42Var4 = al6.b;
                                i10 &= -57345;
                            } else {
                                i42Var4 = i42Var2;
                            }
                            if (i5 != 0) {
                                ja3Var4 = jy9.l;
                            } else {
                                ja3Var4 = ja3Var2;
                            }
                            if ((i2 & 64) != 0) {
                                nbdVarH = uhj.H(wceVar2);
                                i10 &= -3670017;
                            } else {
                                nbdVarH = nbdVar2;
                            }
                            if (i7 != 0) {
                                z2 = true;
                            }
                            o7lVar4 = o7lVar3;
                            i11 = (-234881025) & i10;
                            i42Var5 = i42Var4;
                            ja3Var5 = ja3Var4;
                            nbdVar4 = nbdVarH;
                            t51VarA = uqo.a(wceVar2);
                            z5 = z2;
                            asoVar4 = csoVar;
                        } else {
                            wceVar2.w0();
                            int i18 = (i2 & 2) != 0 ? i9 & (-113) : i9;
                            if ((i2 & 16) != 0) {
                                i18 &= -57345;
                            }
                            if ((i2 & 64) != 0) {
                                i18 &= -3670017;
                            }
                            i11 = i18 & (-234881025);
                            t51VarA = t51Var;
                            i42Var5 = i42Var2;
                            ja3Var5 = ja3Var2;
                            nbdVar4 = nbdVar2;
                            z5 = z2;
                            o7lVar4 = o7lVar;
                            asoVar4 = asoVar2;
                        }
                        e1i e1iVar3 = e1iVarA;
                        wceVar2.x();
                        int i19 = i11 >> 3;
                        wceVar = wceVar2;
                        jq6.i(o7lVar4, e1iVar3, asoVar4, false, nbdVar4, z5, t51VarA, null, null, ja3Var5, i42Var5, function1, wceVar, (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (458752 & i19) | (i19 & 3670016), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 6) & 896) | ((i11 >> 18) & 7168), 1792);
                        o7lVar2 = o7lVar4;
                        e1iVar2 = e1iVar3;
                        asoVar3 = asoVar4;
                        nbdVar3 = nbdVar4;
                        z4 = z5;
                        t51Var2 = t51VarA;
                        ja3Var3 = ja3Var5;
                        i42Var3 = i42Var5;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        t51Var2 = t51Var;
                        e1iVar2 = e1iVarA;
                        asoVar3 = asoVar2;
                        i42Var3 = i42Var2;
                        ja3Var3 = ja3Var2;
                        nbdVar3 = nbdVar2;
                        z4 = z2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar3, i42Var3, ja3Var3, nbdVar3, z4, t51Var2, function1, i, i2, (byte) 2);
                    }
                }
                i4 |= 12582912;
                z2 = z;
                if ((100663296 & i) == 0) {
                    i4 |= 33554432;
                }
                if ((805306368 & i) != 0) {
                    if (wceVar2.j(function1)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i9 = i4;
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i9 & 1, z3)) {
                    wceVar2.y0();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                            i10 = i9 & (-113);
                        } else {
                            i10 = i9;
                        }
                        if (i15 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if ((i2 & 16) != 0) {
                            i42Var4 = al6.b;
                            i10 &= -57345;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i5 != 0) {
                            ja3Var4 = jy9.l;
                        } else {
                            ja3Var4 = ja3Var2;
                        }
                        if ((i2 & 64) != 0) {
                            nbdVarH = uhj.H(wceVar2);
                            i10 &= -3670017;
                        } else {
                            nbdVarH = nbdVar2;
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        o7lVar4 = o7lVar3;
                        i11 = (-234881025) & i10;
                        i42Var5 = i42Var4;
                        ja3Var5 = ja3Var4;
                        nbdVar4 = nbdVarH;
                        t51VarA = uqo.a(wceVar2);
                        z5 = z2;
                        asoVar4 = csoVar;
                    } else {
                        if (i13 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                            i10 = i9 & (-113);
                        } else {
                            i10 = i9;
                        }
                        if (i15 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if ((i2 & 16) != 0) {
                            i42Var4 = al6.b;
                            i10 &= -57345;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i5 != 0) {
                            ja3Var4 = jy9.l;
                        } else {
                            ja3Var4 = ja3Var2;
                        }
                        if ((i2 & 64) != 0) {
                            nbdVarH = uhj.H(wceVar2);
                            i10 &= -3670017;
                        } else {
                            nbdVarH = nbdVar2;
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        o7lVar4 = o7lVar3;
                        i11 = (-234881025) & i10;
                        i42Var5 = i42Var4;
                        ja3Var5 = ja3Var4;
                        nbdVar4 = nbdVarH;
                        t51VarA = uqo.a(wceVar2);
                        z5 = z2;
                        asoVar4 = csoVar;
                    }
                    e1i e1iVar4 = e1iVarA;
                    wceVar2.x();
                    int i110 = i11 >> 3;
                    wceVar = wceVar2;
                    jq6.i(o7lVar4, e1iVar4, asoVar4, false, nbdVar4, z5, t51VarA, null, null, ja3Var5, i42Var5, function1, wceVar, (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (458752 & i110) | (i110 & 3670016), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 6) & 896) | ((i11 >> 18) & 7168), 1792);
                    o7lVar2 = o7lVar4;
                    e1iVar2 = e1iVar4;
                    asoVar3 = asoVar4;
                    nbdVar3 = nbdVar4;
                    z4 = z5;
                    t51Var2 = t51VarA;
                    ja3Var3 = ja3Var5;
                    i42Var3 = i42Var5;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    t51Var2 = t51Var;
                    e1iVar2 = e1iVarA;
                    asoVar3 = asoVar2;
                    i42Var3 = i42Var2;
                    ja3Var3 = ja3Var2;
                    nbdVar3 = nbdVar2;
                    z4 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar3, i42Var3, ja3Var3, nbdVar3, z4, t51Var2, function1, i, i2, (byte) 2);
                }
            }
            i4 |= 196608;
            ja3Var2 = ja3Var;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    nbdVar2 = nbdVar;
                    if (wceVar2.h(nbdVar2)) {
                    }
                    i4 |= i17;
                } else {
                    nbdVar2 = nbdVar;
                }
                i4 |= i17;
            } else {
                nbdVar2 = nbdVar;
            }
            i7 = i2 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (wceVar2.i(z2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((100663296 & i) == 0) {
                    i4 |= 33554432;
                }
                if ((805306368 & i) != 0) {
                    if (wceVar2.j(function1)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i9 = i4;
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i9 & 1, z3)) {
                    wceVar2.y0();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                            i10 = i9 & (-113);
                        } else {
                            i10 = i9;
                        }
                        if (i15 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if ((i2 & 16) != 0) {
                            i42Var4 = al6.b;
                            i10 &= -57345;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i5 != 0) {
                            ja3Var4 = jy9.l;
                        } else {
                            ja3Var4 = ja3Var2;
                        }
                        if ((i2 & 64) != 0) {
                            nbdVarH = uhj.H(wceVar2);
                            i10 &= -3670017;
                        } else {
                            nbdVarH = nbdVar2;
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        o7lVar4 = o7lVar3;
                        i11 = (-234881025) & i10;
                        i42Var5 = i42Var4;
                        ja3Var5 = ja3Var4;
                        nbdVar4 = nbdVarH;
                        t51VarA = uqo.a(wceVar2);
                        z5 = z2;
                        asoVar4 = csoVar;
                    } else {
                        if (i13 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                            i10 = i9 & (-113);
                        } else {
                            i10 = i9;
                        }
                        if (i15 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if ((i2 & 16) != 0) {
                            i42Var4 = al6.b;
                            i10 &= -57345;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i5 != 0) {
                            ja3Var4 = jy9.l;
                        } else {
                            ja3Var4 = ja3Var2;
                        }
                        if ((i2 & 64) != 0) {
                            nbdVarH = uhj.H(wceVar2);
                            i10 &= -3670017;
                        } else {
                            nbdVarH = nbdVar2;
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        o7lVar4 = o7lVar3;
                        i11 = (-234881025) & i10;
                        i42Var5 = i42Var4;
                        ja3Var5 = ja3Var4;
                        nbdVar4 = nbdVarH;
                        t51VarA = uqo.a(wceVar2);
                        z5 = z2;
                        asoVar4 = csoVar;
                    }
                    e1i e1iVar5 = e1iVarA;
                    wceVar2.x();
                    int i111 = i11 >> 3;
                    wceVar = wceVar2;
                    jq6.i(o7lVar4, e1iVar5, asoVar4, false, nbdVar4, z5, t51VarA, null, null, ja3Var5, i42Var5, function1, wceVar, (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (458752 & i111) | (i111 & 3670016), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 6) & 896) | ((i11 >> 18) & 7168), 1792);
                    o7lVar2 = o7lVar4;
                    e1iVar2 = e1iVar5;
                    asoVar3 = asoVar4;
                    nbdVar3 = nbdVar4;
                    z4 = z5;
                    t51Var2 = t51VarA;
                    ja3Var3 = ja3Var5;
                    i42Var3 = i42Var5;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    t51Var2 = t51Var;
                    e1iVar2 = e1iVarA;
                    asoVar3 = asoVar2;
                    i42Var3 = i42Var2;
                    ja3Var3 = ja3Var2;
                    nbdVar3 = nbdVar2;
                    z4 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar3, i42Var3, ja3Var3, nbdVar3, z4, t51Var2, function1, i, i2, (byte) 2);
                }
            }
            i4 |= 12582912;
            z2 = z;
            if ((100663296 & i) == 0) {
                i4 |= 33554432;
            }
            if ((805306368 & i) != 0) {
                if (wceVar2.j(function1)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i9 = i4;
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i9 & 1, z3)) {
                wceVar2.y0();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        i10 = i9 & (-113);
                    } else {
                        i10 = i9;
                    }
                    if (i15 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if ((i2 & 16) != 0) {
                        i42Var4 = al6.b;
                        i10 &= -57345;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i5 != 0) {
                        ja3Var4 = jy9.l;
                    } else {
                        ja3Var4 = ja3Var2;
                    }
                    if ((i2 & 64) != 0) {
                        nbdVarH = uhj.H(wceVar2);
                        i10 &= -3670017;
                    } else {
                        nbdVarH = nbdVar2;
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    o7lVar4 = o7lVar3;
                    i11 = (-234881025) & i10;
                    i42Var5 = i42Var4;
                    ja3Var5 = ja3Var4;
                    nbdVar4 = nbdVarH;
                    t51VarA = uqo.a(wceVar2);
                    z5 = z2;
                    asoVar4 = csoVar;
                } else {
                    if (i13 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        i10 = i9 & (-113);
                    } else {
                        i10 = i9;
                    }
                    if (i15 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if ((i2 & 16) != 0) {
                        i42Var4 = al6.b;
                        i10 &= -57345;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i5 != 0) {
                        ja3Var4 = jy9.l;
                    } else {
                        ja3Var4 = ja3Var2;
                    }
                    if ((i2 & 64) != 0) {
                        nbdVarH = uhj.H(wceVar2);
                        i10 &= -3670017;
                    } else {
                        nbdVarH = nbdVar2;
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    o7lVar4 = o7lVar3;
                    i11 = (-234881025) & i10;
                    i42Var5 = i42Var4;
                    ja3Var5 = ja3Var4;
                    nbdVar4 = nbdVarH;
                    t51VarA = uqo.a(wceVar2);
                    z5 = z2;
                    asoVar4 = csoVar;
                }
                e1i e1iVar6 = e1iVarA;
                wceVar2.x();
                int i112 = i11 >> 3;
                wceVar = wceVar2;
                jq6.i(o7lVar4, e1iVar6, asoVar4, false, nbdVar4, z5, t51VarA, null, null, ja3Var5, i42Var5, function1, wceVar, (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (458752 & i112) | (i112 & 3670016), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 6) & 896) | ((i11 >> 18) & 7168), 1792);
                o7lVar2 = o7lVar4;
                e1iVar2 = e1iVar6;
                asoVar3 = asoVar4;
                nbdVar3 = nbdVar4;
                z4 = z5;
                t51Var2 = t51VarA;
                ja3Var3 = ja3Var5;
                i42Var3 = i42Var5;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                t51Var2 = t51Var;
                e1iVar2 = e1iVarA;
                asoVar3 = asoVar2;
                i42Var3 = i42Var2;
                ja3Var3 = ja3Var2;
                nbdVar3 = nbdVar2;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar3, i42Var3, ja3Var3, nbdVar3, z4, t51Var2, function1, i, i2, (byte) 2);
            }
        }
        i3 |= 384;
        asoVar2 = asoVar;
        i4 = i3 | 3072;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                i42Var2 = i42Var;
                if (wceVar2.h(i42Var2)) {
                }
                i4 |= i16;
            } else {
                i42Var2 = i42Var;
            }
            i4 |= i16;
        } else {
            i42Var2 = i42Var;
        }
        i5 = i2 & 32;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                ja3Var2 = ja3Var;
                if (wceVar2.h(ja3Var2)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i6;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    nbdVar2 = nbdVar;
                    if (wceVar2.h(nbdVar2)) {
                    }
                    i4 |= i17;
                } else {
                    nbdVar2 = nbdVar;
                }
                i4 |= i17;
            } else {
                nbdVar2 = nbdVar;
            }
            i7 = i2 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (wceVar2.i(z2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((100663296 & i) == 0) {
                    i4 |= 33554432;
                }
                if ((805306368 & i) != 0) {
                    if (wceVar2.j(function1)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i9 = i4;
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i9 & 1, z3)) {
                    wceVar2.y0();
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                            i10 = i9 & (-113);
                        } else {
                            i10 = i9;
                        }
                        if (i15 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if ((i2 & 16) != 0) {
                            i42Var4 = al6.b;
                            i10 &= -57345;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i5 != 0) {
                            ja3Var4 = jy9.l;
                        } else {
                            ja3Var4 = ja3Var2;
                        }
                        if ((i2 & 64) != 0) {
                            nbdVarH = uhj.H(wceVar2);
                            i10 &= -3670017;
                        } else {
                            nbdVarH = nbdVar2;
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        o7lVar4 = o7lVar3;
                        i11 = (-234881025) & i10;
                        i42Var5 = i42Var4;
                        ja3Var5 = ja3Var4;
                        nbdVar4 = nbdVarH;
                        t51VarA = uqo.a(wceVar2);
                        z5 = z2;
                        asoVar4 = csoVar;
                    } else {
                        if (i13 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar;
                        }
                        if ((i2 & 2) != 0) {
                            e1iVarA = h1i.a(0, 0, wceVar2, 3);
                            i10 = i9 & (-113);
                        } else {
                            i10 = i9;
                        }
                        if (i15 != 0) {
                            csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            csoVar = asoVar2;
                        }
                        if ((i2 & 16) != 0) {
                            i42Var4 = al6.b;
                            i10 &= -57345;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i5 != 0) {
                            ja3Var4 = jy9.l;
                        } else {
                            ja3Var4 = ja3Var2;
                        }
                        if ((i2 & 64) != 0) {
                            nbdVarH = uhj.H(wceVar2);
                            i10 &= -3670017;
                        } else {
                            nbdVarH = nbdVar2;
                        }
                        if (i7 != 0) {
                            z2 = true;
                        }
                        o7lVar4 = o7lVar3;
                        i11 = (-234881025) & i10;
                        i42Var5 = i42Var4;
                        ja3Var5 = ja3Var4;
                        nbdVar4 = nbdVarH;
                        t51VarA = uqo.a(wceVar2);
                        z5 = z2;
                        asoVar4 = csoVar;
                    }
                    e1i e1iVar7 = e1iVarA;
                    wceVar2.x();
                    int i113 = i11 >> 3;
                    wceVar = wceVar2;
                    jq6.i(o7lVar4, e1iVar7, asoVar4, false, nbdVar4, z5, t51VarA, null, null, ja3Var5, i42Var5, function1, wceVar, (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (458752 & i113) | (i113 & 3670016), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 6) & 896) | ((i11 >> 18) & 7168), 1792);
                    o7lVar2 = o7lVar4;
                    e1iVar2 = e1iVar7;
                    asoVar3 = asoVar4;
                    nbdVar3 = nbdVar4;
                    z4 = z5;
                    t51Var2 = t51VarA;
                    ja3Var3 = ja3Var5;
                    i42Var3 = i42Var5;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    t51Var2 = t51Var;
                    e1iVar2 = e1iVarA;
                    asoVar3 = asoVar2;
                    i42Var3 = i42Var2;
                    ja3Var3 = ja3Var2;
                    nbdVar3 = nbdVar2;
                    z4 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar3, i42Var3, ja3Var3, nbdVar3, z4, t51Var2, function1, i, i2, (byte) 2);
                }
            }
            i4 |= 12582912;
            z2 = z;
            if ((100663296 & i) == 0) {
                i4 |= 33554432;
            }
            if ((805306368 & i) != 0) {
                if (wceVar2.j(function1)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i9 = i4;
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i9 & 1, z3)) {
                wceVar2.y0();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        i10 = i9 & (-113);
                    } else {
                        i10 = i9;
                    }
                    if (i15 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if ((i2 & 16) != 0) {
                        i42Var4 = al6.b;
                        i10 &= -57345;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i5 != 0) {
                        ja3Var4 = jy9.l;
                    } else {
                        ja3Var4 = ja3Var2;
                    }
                    if ((i2 & 64) != 0) {
                        nbdVarH = uhj.H(wceVar2);
                        i10 &= -3670017;
                    } else {
                        nbdVarH = nbdVar2;
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    o7lVar4 = o7lVar3;
                    i11 = (-234881025) & i10;
                    i42Var5 = i42Var4;
                    ja3Var5 = ja3Var4;
                    nbdVar4 = nbdVarH;
                    t51VarA = uqo.a(wceVar2);
                    z5 = z2;
                    asoVar4 = csoVar;
                } else {
                    if (i13 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        i10 = i9 & (-113);
                    } else {
                        i10 = i9;
                    }
                    if (i15 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if ((i2 & 16) != 0) {
                        i42Var4 = al6.b;
                        i10 &= -57345;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i5 != 0) {
                        ja3Var4 = jy9.l;
                    } else {
                        ja3Var4 = ja3Var2;
                    }
                    if ((i2 & 64) != 0) {
                        nbdVarH = uhj.H(wceVar2);
                        i10 &= -3670017;
                    } else {
                        nbdVarH = nbdVar2;
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    o7lVar4 = o7lVar3;
                    i11 = (-234881025) & i10;
                    i42Var5 = i42Var4;
                    ja3Var5 = ja3Var4;
                    nbdVar4 = nbdVarH;
                    t51VarA = uqo.a(wceVar2);
                    z5 = z2;
                    asoVar4 = csoVar;
                }
                e1i e1iVar8 = e1iVarA;
                wceVar2.x();
                int i114 = i11 >> 3;
                wceVar = wceVar2;
                jq6.i(o7lVar4, e1iVar8, asoVar4, false, nbdVar4, z5, t51VarA, null, null, ja3Var5, i42Var5, function1, wceVar, (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (458752 & i114) | (i114 & 3670016), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 6) & 896) | ((i11 >> 18) & 7168), 1792);
                o7lVar2 = o7lVar4;
                e1iVar2 = e1iVar8;
                asoVar3 = asoVar4;
                nbdVar3 = nbdVar4;
                z4 = z5;
                t51Var2 = t51VarA;
                ja3Var3 = ja3Var5;
                i42Var3 = i42Var5;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                t51Var2 = t51Var;
                e1iVar2 = e1iVarA;
                asoVar3 = asoVar2;
                i42Var3 = i42Var2;
                ja3Var3 = ja3Var2;
                nbdVar3 = nbdVar2;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar3, i42Var3, ja3Var3, nbdVar3, z4, t51Var2, function1, i, i2, (byte) 2);
            }
        }
        i4 |= 196608;
        ja3Var2 = ja3Var;
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                nbdVar2 = nbdVar;
                if (wceVar2.h(nbdVar2)) {
                }
                i4 |= i17;
            } else {
                nbdVar2 = nbdVar;
            }
            i4 |= i17;
        } else {
            nbdVar2 = nbdVar;
        }
        i7 = i2 & 128;
        if (i7 != 0) {
            if ((12582912 & i) == 0) {
                z2 = z;
                if (wceVar2.i(z2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((100663296 & i) == 0) {
                i4 |= 33554432;
            }
            if ((805306368 & i) != 0) {
                if (wceVar2.j(function1)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i9 = i4;
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i9 & 1, z3)) {
                wceVar2.y0();
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        i10 = i9 & (-113);
                    } else {
                        i10 = i9;
                    }
                    if (i15 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if ((i2 & 16) != 0) {
                        i42Var4 = al6.b;
                        i10 &= -57345;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i5 != 0) {
                        ja3Var4 = jy9.l;
                    } else {
                        ja3Var4 = ja3Var2;
                    }
                    if ((i2 & 64) != 0) {
                        nbdVarH = uhj.H(wceVar2);
                        i10 &= -3670017;
                    } else {
                        nbdVarH = nbdVar2;
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    o7lVar4 = o7lVar3;
                    i11 = (-234881025) & i10;
                    i42Var5 = i42Var4;
                    ja3Var5 = ja3Var4;
                    nbdVar4 = nbdVarH;
                    t51VarA = uqo.a(wceVar2);
                    z5 = z2;
                    asoVar4 = csoVar;
                } else {
                    if (i13 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar;
                    }
                    if ((i2 & 2) != 0) {
                        e1iVarA = h1i.a(0, 0, wceVar2, 3);
                        i10 = i9 & (-113);
                    } else {
                        i10 = i9;
                    }
                    if (i15 != 0) {
                        csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        csoVar = asoVar2;
                    }
                    if ((i2 & 16) != 0) {
                        i42Var4 = al6.b;
                        i10 &= -57345;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i5 != 0) {
                        ja3Var4 = jy9.l;
                    } else {
                        ja3Var4 = ja3Var2;
                    }
                    if ((i2 & 64) != 0) {
                        nbdVarH = uhj.H(wceVar2);
                        i10 &= -3670017;
                    } else {
                        nbdVarH = nbdVar2;
                    }
                    if (i7 != 0) {
                        z2 = true;
                    }
                    o7lVar4 = o7lVar3;
                    i11 = (-234881025) & i10;
                    i42Var5 = i42Var4;
                    ja3Var5 = ja3Var4;
                    nbdVar4 = nbdVarH;
                    t51VarA = uqo.a(wceVar2);
                    z5 = z2;
                    asoVar4 = csoVar;
                }
                e1i e1iVar9 = e1iVarA;
                wceVar2.x();
                int i115 = i11 >> 3;
                wceVar = wceVar2;
                jq6.i(o7lVar4, e1iVar9, asoVar4, false, nbdVar4, z5, t51VarA, null, null, ja3Var5, i42Var5, function1, wceVar, (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (458752 & i115) | (i115 & 3670016), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 6) & 896) | ((i11 >> 18) & 7168), 1792);
                o7lVar2 = o7lVar4;
                e1iVar2 = e1iVar9;
                asoVar3 = asoVar4;
                nbdVar3 = nbdVar4;
                z4 = z5;
                t51Var2 = t51VarA;
                ja3Var3 = ja3Var5;
                i42Var3 = i42Var5;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                t51Var2 = t51Var;
                e1iVar2 = e1iVarA;
                asoVar3 = asoVar2;
                i42Var3 = i42Var2;
                ja3Var3 = ja3Var2;
                nbdVar3 = nbdVar2;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar3, i42Var3, ja3Var3, nbdVar3, z4, t51Var2, function1, i, i2, (byte) 2);
            }
        }
        i4 |= 12582912;
        z2 = z;
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        if ((805306368 & i) != 0) {
            if (wceVar2.j(function1)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i4 |= i12;
        }
        i9 = i4;
        if ((i4 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i9 & 1, z3)) {
            wceVar2.y0();
            if ((i & 1) != 0) {
                if (i13 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                if ((i2 & 2) != 0) {
                    e1iVarA = h1i.a(0, 0, wceVar2, 3);
                    i10 = i9 & (-113);
                } else {
                    i10 = i9;
                }
                if (i15 != 0) {
                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    csoVar = asoVar2;
                }
                if ((i2 & 16) != 0) {
                    i42Var4 = al6.b;
                    i10 &= -57345;
                } else {
                    i42Var4 = i42Var2;
                }
                if (i5 != 0) {
                    ja3Var4 = jy9.l;
                } else {
                    ja3Var4 = ja3Var2;
                }
                if ((i2 & 64) != 0) {
                    nbdVarH = uhj.H(wceVar2);
                    i10 &= -3670017;
                } else {
                    nbdVarH = nbdVar2;
                }
                if (i7 != 0) {
                    z2 = true;
                }
                o7lVar4 = o7lVar3;
                i11 = (-234881025) & i10;
                i42Var5 = i42Var4;
                ja3Var5 = ja3Var4;
                nbdVar4 = nbdVarH;
                t51VarA = uqo.a(wceVar2);
                z5 = z2;
                asoVar4 = csoVar;
            } else {
                if (i13 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar;
                }
                if ((i2 & 2) != 0) {
                    e1iVarA = h1i.a(0, 0, wceVar2, 3);
                    i10 = i9 & (-113);
                } else {
                    i10 = i9;
                }
                if (i15 != 0) {
                    csoVar = new cso(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    csoVar = asoVar2;
                }
                if ((i2 & 16) != 0) {
                    i42Var4 = al6.b;
                    i10 &= -57345;
                } else {
                    i42Var4 = i42Var2;
                }
                if (i5 != 0) {
                    ja3Var4 = jy9.l;
                } else {
                    ja3Var4 = ja3Var2;
                }
                if ((i2 & 64) != 0) {
                    nbdVarH = uhj.H(wceVar2);
                    i10 &= -3670017;
                } else {
                    nbdVarH = nbdVar2;
                }
                if (i7 != 0) {
                    z2 = true;
                }
                o7lVar4 = o7lVar3;
                i11 = (-234881025) & i10;
                i42Var5 = i42Var4;
                ja3Var5 = ja3Var4;
                nbdVar4 = nbdVarH;
                t51VarA = uqo.a(wceVar2);
                z5 = z2;
                asoVar4 = csoVar;
            }
            e1i e1iVar10 = e1iVarA;
            wceVar2.x();
            int i116 = i11 >> 3;
            wceVar = wceVar2;
            jq6.i(o7lVar4, e1iVar10, asoVar4, false, nbdVar4, z5, t51VarA, null, null, ja3Var5, i42Var5, function1, wceVar, (i11 & 14) | 24576 | (i11 & SyslogConstants.LOG_ALERT) | (i11 & 896) | (i11 & 7168) | (458752 & i116) | (i116 & 3670016), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 6) & 896) | ((i11 >> 18) & 7168), 1792);
            o7lVar2 = o7lVar4;
            e1iVar2 = e1iVar10;
            asoVar3 = asoVar4;
            nbdVar3 = nbdVar4;
            z4 = z5;
            t51Var2 = t51VarA;
            ja3Var3 = ja3Var5;
            i42Var3 = i42Var5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            t51Var2 = t51Var;
            e1iVar2 = e1iVarA;
            asoVar3 = asoVar2;
            i42Var3 = i42Var2;
            ja3Var3 = ja3Var2;
            nbdVar3 = nbdVar2;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bg1(o7lVar2, e1iVar2, asoVar3, i42Var3, ja3Var3, nbdVar3, z4, t51Var2, function1, i, i2, (byte) 2);
        }
    }

    public static final JSONObject f0(Map map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = key instanceof String ? (String) key : null;
            if (str != null) {
                jSONObject.put(str, e0(entry.getValue()));
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(final dol dolVar, final unl unlVar, final o7l o7lVar, final zy zyVar, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, rk5 rk5Var, final int i) {
        int i2;
        final o7l o7lVar2;
        final zy zyVar2;
        final Function1 function5;
        Function1 function6;
        final qj5 qj5Var;
        uhl uhlVar;
        wce wceVar;
        Continuation continuation;
        int i3;
        boolean z;
        Function1 function7;
        pp00 pp00Var;
        gbv gbvVar;
        w5x w5xVar;
        qj5 qj5Var2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1964664536);
        if ((i & 6) == 0) {
            i2 = (wceVar2.j(dolVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(unlVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((i & 3072) == 0) {
            zyVar2 = zyVar;
            i2 |= wceVar2.h(zyVar2) ? 2048 : 1024;
        } else {
            zyVar2 = zyVar;
        }
        if ((i & 24576) == 0) {
            function5 = function1;
            i2 |= wceVar2.j(function5) ? 16384 : 8192;
        } else {
            function5 = function1;
        }
        if ((196608 & i) == 0) {
            function6 = function2;
            i2 |= wceVar2.j(function6) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function6 = function2;
        }
        if ((i & 1572864) == 0) {
            i2 |= wceVar2.j(function3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar2.j(function4) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar2.j(null) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) == 38347922 && wceVar2.W()) {
            wceVar2.w0();
            wceVar = wceVar2;
        } else {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            l8i l8iVar = (l8i) wceVar2.n(s5j.a());
            ol20 ol20VarA = r7j.a(wceVar2);
            if (ol20VarA == null) {
                k530.f("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner");
                return;
            }
            ll20 viewModelStore = ol20VarA.getViewModelStore();
            dolVar.getClass();
            vml vmlVar = dolVar.b;
            viewModelStore.getClass();
            vmlVar.S(viewModelStore);
            unlVar.getClass();
            vmlVar.P(unlVar);
            vwl vwlVarB = vmlVar.n().b("composable");
            qj5 qj5Var3 = vwlVarB instanceof qj5 ? (qj5) vwlVarB : null;
            if (qj5Var3 == null) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    final byte b2 = 2;
                    final Function1 function8 = function6;
                    f6sVarE.d = new Function2() { // from class: gol
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    p45.g(dolVar, unlVar, o7lVar2, zyVar2, function5, function8, function3, function4, (rk5) obj, p45.i0(i | 1));
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    p45.g(dolVar, unlVar, o7lVar2, zyVar2, function5, function8, function3, function4, (rk5) obj, p45.i0(i | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    p45.g(dolVar, unlVar, o7lVar2, zyVar2, function5, function8, function3, function4, (rk5) obj, p45.i0(i | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            uhl uhlVarD0 = ut3.d0(qj5Var3.b().e, wceVar2, 0);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.a(0.0f);
                wceVar2.R0(objO0);
            }
            fqw fqwVar = (fqw) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO1);
            }
            final uhl uhlVar2 = (uhl) objO1;
            boolean z2 = ((List) uhlVarD0.getValue()).size() > 1;
            boolean zH = wceVar2.h(uhlVarD0) | wceVar2.j(qj5Var3);
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var) {
                qj5 qj5Var4 = qj5Var3;
                objO2 = new zz0((Object) qj5Var4, (Object) uhlVarD0, (Object) fqwVar, (Object) uhlVar2, (Continuation) null, (byte) 9);
                qj5Var = qj5Var4;
                uhlVar = uhlVarD0;
                wceVar2.R0(objO2);
            } else {
                qj5 qj5Var5 = qj5Var3;
                uhlVar = uhlVarD0;
                qj5Var = qj5Var5;
            }
            egj.w(z2, (Function2) objO2, wceVar2, 0);
            boolean zJ = wceVar2.j(dolVar) | wceVar2.j(l8iVar);
            Object objO3 = wceVar2.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new v5k((Object) dolVar, (Object) l8iVar, (byte) 24);
                wceVar2.R0(objO3);
            }
            isg.f(l8iVar, (Function1) objO3, wceVar2);
            fju fjuVarO = e78.O(wceVar2);
            uhl uhlVarD1 = ut3.d0(vmlVar.q(), wceVar2, 0);
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = pqw.b(new rd1(uhlVarD1, (byte) 22));
                wceVar2.R0(objO4);
            }
            w5x w5xVar2 = (w5x) objO4;
            nml nmlVar = (nml) CollectionsKt.f0((List) w5xVar2.getValue());
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = hgn.a();
                wceVar2.R0(objO5);
            }
            tgl tglVar = (tgl) objO5;
            if (nmlVar != null) {
                wceVar2.F0(-1797563167);
                boolean zJ2 = wceVar2.j(qj5Var) | ((((3670016 & i2) ^ 1572864) > 1048576 && wceVar2.h(function3)) || (i2 & 1572864) == 1048576) | ((57344 & i2) == 16384);
                Object objO6 = wceVar2.o0();
                if (zJ2 || objO6 == pk5Var) {
                    final byte b3 = 0;
                    i3 = i2;
                    z = true;
                    Function1 function9 = new Function1() { // from class: fol
                        /* JADX WARN: Code duplicated, block: B:21:0x0067  */
                        /* JADX WARN: Code duplicated, block: B:34:0x009c  */
                        /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
                        /* JADX WARN: Code duplicated, block: B:66:0x0130  */
                        /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Function1 function10;
                            Function1 function11;
                            Function1 function12;
                            Function1 function13;
                            byte b4 = b3;
                            Object obj2 = null;
                            uhl uhlVar3 = uhlVar2;
                            Function1 function14 = function1;
                            Function1 function15 = function3;
                            qj5 qj5Var6 = qj5Var;
                            qc1 qc1Var = (qc1) obj;
                            switch (b4) {
                                case 0:
                                    enl enlVar = ((nml) qc1Var.a()).c;
                                    enlVar.getClass();
                                    pj5 pj5Var = (pj5) enlVar;
                                    if (((Boolean) ((nqw) qj5Var6.c).getValue()).booleanValue() || ((Boolean) uhlVar3.getValue()).booleanValue()) {
                                        int i4 = enl.g;
                                        for (enl enlVar2 : j740.D(pj5Var)) {
                                            ipa ipaVar = (!(enlVar2 instanceof pj5) || (function10 = ((pj5) enlVar2).k) == null) ? null : (ipa) function10.invoke(qc1Var);
                                            if (ipaVar != null) {
                                                obj2 = ipaVar;
                                                if (obj2 == null) {
                                                    return (ipa) function15.invoke(qc1Var);
                                                }
                                                return obj2;
                                            }
                                        }
                                        if (obj2 == null) {
                                            return (ipa) function15.invoke(qc1Var);
                                        }
                                        return obj2;
                                    }
                                    int i5 = enl.g;
                                    for (enl enlVar3 : j740.D(pj5Var)) {
                                        ipa ipaVar2 = (!(enlVar3 instanceof pj5) || (function11 = ((pj5) enlVar3).i) == null) ? null : (ipa) function11.invoke(qc1Var);
                                        if (ipaVar2 != null) {
                                            obj2 = ipaVar2;
                                            if (obj2 == null) {
                                                return (ipa) function14.invoke(qc1Var);
                                            }
                                            return obj2;
                                        }
                                    }
                                    if (obj2 == null) {
                                        return (ipa) function14.invoke(qc1Var);
                                    }
                                    return obj2;
                                default:
                                    enl enlVar4 = ((nml) qc1Var.b()).c;
                                    enlVar4.getClass();
                                    pj5 pj5Var2 = (pj5) enlVar4;
                                    if (((Boolean) ((nqw) qj5Var6.c).getValue()).booleanValue() || ((Boolean) uhlVar3.getValue()).booleanValue()) {
                                        int i6 = enl.g;
                                        for (enl enlVar5 : j740.D(pj5Var2)) {
                                            w1b w1bVar = (!(enlVar5 instanceof pj5) || (function12 = ((pj5) enlVar5).l) == null) ? null : (w1b) function12.invoke(qc1Var);
                                            if (w1bVar != null) {
                                                obj2 = w1bVar;
                                                if (obj2 == null) {
                                                    return (w1b) function15.invoke(qc1Var);
                                                }
                                                return obj2;
                                            }
                                        }
                                        if (obj2 == null) {
                                            return (w1b) function15.invoke(qc1Var);
                                        }
                                        return obj2;
                                    }
                                    int i7 = enl.g;
                                    for (enl enlVar6 : j740.D(pj5Var2)) {
                                        w1b w1bVar2 = (!(enlVar6 instanceof pj5) || (function13 = ((pj5) enlVar6).j) == null) ? null : (w1b) function13.invoke(qc1Var);
                                        if (w1bVar2 != null) {
                                            obj2 = w1bVar2;
                                            if (obj2 == null) {
                                                return (w1b) function14.invoke(qc1Var);
                                            }
                                            return obj2;
                                        }
                                    }
                                    if (obj2 == null) {
                                        return (w1b) function14.invoke(qc1Var);
                                    }
                                    return obj2;
                            }
                        }
                    };
                    wceVar2.R0(function9);
                    objO6 = function9;
                } else {
                    i3 = i2;
                    z = true;
                }
                Function1 function10 = (Function1) objO6;
                boolean zJ3 = wceVar2.j(qj5Var) | (((((29360128 & i3) ^ 12582912) <= 8388608 || !wceVar2.h(function4)) && (i3 & 12582912) != 8388608) ? false : z) | ((458752 & i3) == 131072 ? z : false);
                Object objO7 = wceVar2.o0();
                if (zJ3 || objO7 == pk5Var) {
                    final byte b4 = 1;
                    function7 = function10;
                    Function1 function11 = new Function1() { // from class: fol
                        /* JADX WARN: Code duplicated, block: B:21:0x0067  */
                        /* JADX WARN: Code duplicated, block: B:34:0x009c  */
                        /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
                        /* JADX WARN: Code duplicated, block: B:66:0x0130  */
                        /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Function1 function12;
                            Function1 function13;
                            Function1 function14;
                            Function1 function15;
                            byte b5 = b4;
                            Object obj2 = null;
                            uhl uhlVar3 = uhlVar2;
                            Function1 function16 = function2;
                            Function1 function17 = function4;
                            qj5 qj5Var6 = qj5Var;
                            qc1 qc1Var = (qc1) obj;
                            switch (b5) {
                                case 0:
                                    enl enlVar = ((nml) qc1Var.a()).c;
                                    enlVar.getClass();
                                    pj5 pj5Var = (pj5) enlVar;
                                    if (((Boolean) ((nqw) qj5Var6.c).getValue()).booleanValue() || ((Boolean) uhlVar3.getValue()).booleanValue()) {
                                        int i4 = enl.g;
                                        for (enl enlVar2 : j740.D(pj5Var)) {
                                            ipa ipaVar = (!(enlVar2 instanceof pj5) || (function12 = ((pj5) enlVar2).k) == null) ? null : (ipa) function12.invoke(qc1Var);
                                            if (ipaVar != null) {
                                                obj2 = ipaVar;
                                                if (obj2 == null) {
                                                    return (ipa) function17.invoke(qc1Var);
                                                }
                                                return obj2;
                                            }
                                        }
                                        if (obj2 == null) {
                                            return (ipa) function17.invoke(qc1Var);
                                        }
                                        return obj2;
                                    }
                                    int i5 = enl.g;
                                    for (enl enlVar3 : j740.D(pj5Var)) {
                                        ipa ipaVar2 = (!(enlVar3 instanceof pj5) || (function13 = ((pj5) enlVar3).i) == null) ? null : (ipa) function13.invoke(qc1Var);
                                        if (ipaVar2 != null) {
                                            obj2 = ipaVar2;
                                            if (obj2 == null) {
                                                return (ipa) function16.invoke(qc1Var);
                                            }
                                            return obj2;
                                        }
                                    }
                                    if (obj2 == null) {
                                        return (ipa) function16.invoke(qc1Var);
                                    }
                                    return obj2;
                                default:
                                    enl enlVar4 = ((nml) qc1Var.b()).c;
                                    enlVar4.getClass();
                                    pj5 pj5Var2 = (pj5) enlVar4;
                                    if (((Boolean) ((nqw) qj5Var6.c).getValue()).booleanValue() || ((Boolean) uhlVar3.getValue()).booleanValue()) {
                                        int i6 = enl.g;
                                        for (enl enlVar5 : j740.D(pj5Var2)) {
                                            w1b w1bVar = (!(enlVar5 instanceof pj5) || (function14 = ((pj5) enlVar5).l) == null) ? null : (w1b) function14.invoke(qc1Var);
                                            if (w1bVar != null) {
                                                obj2 = w1bVar;
                                                if (obj2 == null) {
                                                    return (w1b) function17.invoke(qc1Var);
                                                }
                                                return obj2;
                                            }
                                        }
                                        if (obj2 == null) {
                                            return (w1b) function17.invoke(qc1Var);
                                        }
                                        return obj2;
                                    }
                                    int i7 = enl.g;
                                    for (enl enlVar6 : j740.D(pj5Var2)) {
                                        w1b w1bVar2 = (!(enlVar6 instanceof pj5) || (function15 = ((pj5) enlVar6).j) == null) ? null : (w1b) function15.invoke(qc1Var);
                                        if (w1bVar2 != null) {
                                            obj2 = w1bVar2;
                                            if (obj2 == null) {
                                                return (w1b) function16.invoke(qc1Var);
                                            }
                                            return obj2;
                                        }
                                    }
                                    if (obj2 == null) {
                                        return (w1b) function16.invoke(qc1Var);
                                    }
                                    return obj2;
                            }
                        }
                    };
                    wceVar2.R0(function11);
                    objO7 = function11;
                } else {
                    function7 = function10;
                }
                Function1 function12 = (Function1) objO7;
                boolean z3 = (234881024 & i3) == 67108864 ? z : false;
                Object objO8 = wceVar2.o0();
                if (z3 || objO8 == pk5Var) {
                    objO8 = new t9l((byte) 19);
                    wceVar2.R0(objO8);
                }
                Function1 function13 = (Function1) objO8;
                Boolean bool = Boolean.TRUE;
                boolean zJ4 = wceVar2.j(qj5Var);
                uhl uhlVar3 = uhlVar2;
                Object objO9 = wceVar2.o0();
                if (zJ4 || objO9 == pk5Var) {
                    objO9 = new v5k((Object) w5xVar2, (Object) qj5Var, (byte) 25);
                    wceVar2.R0(objO9);
                }
                isg.f(bool, (Function1) objO9, wceVar2);
                Object objO10 = wceVar2.o0();
                if (objO10 == pk5Var) {
                    objO10 = new gbv(nmlVar);
                    wceVar2.R0(objO10);
                }
                gbv gbvVar2 = (gbv) objO10;
                pp00 pp00VarP = hzg.P(gbvVar2, "entry", wceVar2, 56);
                if (((Boolean) uhlVar3.getValue()).booleanValue()) {
                    wceVar2.F0(-1795329152);
                    Float fValueOf = Float.valueOf(fqwVar.g());
                    boolean zH2 = wceVar2.h(uhlVar) | wceVar2.j(gbvVar2);
                    Object objO11 = wceVar2.o0();
                    if (zH2 || objO11 == pk5Var) {
                        continuation = null;
                        objO11 = new n0j(gbvVar2, uhlVar, fqwVar, continuation, (byte) 28);
                        wceVar2.R0(objO11);
                    } else {
                        continuation = null;
                    }
                    isg.k(wceVar2, fValueOf, (Function2) objO11);
                    wceVar2.C();
                    pp00Var = pp00VarP;
                    gbvVar = gbvVar2;
                } else {
                    continuation = null;
                    wceVar2.F0(-1794910745);
                    boolean zJ5 = wceVar2.j(gbvVar2) | wceVar2.j(nmlVar) | wceVar2.h(pp00VarP);
                    Object objO12 = wceVar2.o0();
                    if (zJ5 || objO12 == pk5Var) {
                        pp00Var = pp00VarP;
                        gbvVar = gbvVar2;
                        objO12 = new yz0(gbvVar, nmlVar, pp00Var, continuation, (byte) 14);
                        wceVar2.R0(objO12);
                    } else {
                        pp00Var = pp00VarP;
                        gbvVar = gbvVar2;
                    }
                    isg.k(wceVar2, nmlVar, (Function2) objO12);
                    wceVar2.C();
                }
                boolean zJ6 = wceVar2.j(tglVar) | wceVar2.j(qj5Var) | wceVar2.h(function7) | wceVar2.h(function12) | wceVar2.h(function13);
                Object objO13 = wceVar2.o0();
                if (zJ6 || objO13 == pk5Var) {
                    qj5 qj5Var6 = qj5Var;
                    w5xVar = w5xVar2;
                    objO13 = new tx4(tglVar, qj5Var6, function7, function12, function13, w5xVar, uhlVar3);
                    qj5Var2 = qj5Var6;
                    uhlVar3 = uhlVar3;
                    wceVar2.R0(objO13);
                } else {
                    qj5Var2 = qj5Var;
                    w5xVar = w5xVar2;
                }
                Function1 function14 = (Function1) objO13;
                Object objO14 = wceVar2.o0();
                if (objO14 == pk5Var) {
                    objO14 = new t9l((byte) 23);
                    wceVar2.R0(objO14);
                }
                w5x w5xVar3 = w5xVar;
                pp00 pp00Var2 = pp00Var;
                oo3.a(pp00Var2, o7lVar, function14, zyVar, (Function1) objO14, szr.K(820763100, wceVar2, new z6b(gbvVar, nmlVar, fjuVarO, uhlVar3, w5xVar3, (byte) 2)), wceVar2, ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 221184 | (i3 & 7168));
                wceVar = wceVar2;
                Object objJ0 = pp00Var2.a.j0();
                Object value = ((nqw) pp00Var2.d).getValue();
                boolean zH3 = wceVar.h(pp00Var2) | wceVar.j(dolVar) | wceVar.j(nmlVar) | wceVar.j(qj5Var2) | wceVar.j(tglVar);
                Object objO15 = wceVar.o0();
                if (zH3 || objO15 == pk5Var) {
                    q65 q65Var = new q65(pp00Var2, dolVar, nmlVar, tglVar, w5xVar3, qj5Var2, null, (byte) 2);
                    wceVar.R0(q65Var);
                    objO15 = q65Var;
                }
                isg.m(objJ0, value, (Function2) objO15, wceVar);
                wceVar.C();
            } else {
                wceVar = wceVar2;
                vmlVar = vmlVar;
                continuation = null;
                wceVar.F0(-1789758886);
                wceVar.C();
            }
            vwl vwlVarB2 = vmlVar.n().b("dialog");
            pd9 pd9Var = vwlVarB2 instanceof pd9 ? (pd9) vwlVarB2 : continuation;
            if (pd9Var == 0) {
                f6s f6sVarE2 = wceVar.E();
                if (f6sVarE2 != null) {
                    final byte b5 = 0;
                    f6sVarE2.d = new Function2() { // from class: gol
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (b5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    p45.g(dolVar, unlVar, o7lVar, zyVar, function1, function2, function3, function4, (rk5) obj, p45.i0(i | 1));
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    p45.g(dolVar, unlVar, o7lVar, zyVar, function1, function2, function3, function4, (rk5) obj, p45.i0(i | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    p45.g(dolVar, unlVar, o7lVar, zyVar, function1, function2, function3, function4, (rk5) obj, p45.i0(i | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            oo3.e(pd9Var, wceVar, 0);
        }
        f6s f6sVarE3 = wceVar.E();
        if (f6sVarE3 != null) {
            final byte b6 = 1;
            f6sVarE3.d = new Function2() { // from class: gol
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (b6) {
                        case 0:
                            ((Integer) obj2).getClass();
                            p45.g(dolVar, unlVar, o7lVar, zyVar, function1, function2, function3, function4, (rk5) obj, p45.i0(i | 1));
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            p45.g(dolVar, unlVar, o7lVar, zyVar, function1, function2, function3, function4, (rk5) obj, p45.i0(i | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            p45.g(dolVar, unlVar, o7lVar, zyVar, function1, function2, function3, function4, (rk5) obj, p45.i0(i | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final LinkedHashMap g0(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            linkedHashMap.put(next, I(jSONObject.get(next)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0143  */
    /* JADX WARN: Code duplicated, block: B:102:0x0149  */
    /* JADX WARN: Code duplicated, block: B:104:0x0155  */
    /* JADX WARN: Code duplicated, block: B:106:0x0159  */
    /* JADX WARN: Code duplicated, block: B:108:0x015f  */
    /* JADX WARN: Code duplicated, block: B:110:0x016c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0171  */
    /* JADX WARN: Code duplicated, block: B:116:0x0178  */
    /* JADX WARN: Code duplicated, block: B:120:0x019c  */
    /* JADX WARN: Code duplicated, block: B:121:0x019e  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x0104  */
    /* JADX WARN: Code duplicated, block: B:86:0x0113  */
    /* JADX WARN: Code duplicated, block: B:96:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0137  */
    public static final void h(dol dolVar, Object obj, o7l o7lVar, zy zyVar, Map map, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        int i5;
        int i6;
        int i7;
        Function1 function6;
        int i8;
        Function1 function7;
        Function1 function8;
        char c2;
        int i9;
        byte b2;
        int i10;
        pk5 pk5Var;
        Function1 function9;
        Function1 function10;
        int i11;
        Map map2;
        Function1 function11;
        zy zyVar2;
        Function1 function12;
        o7l o7lVar3;
        Function1 function13;
        Function1 function14;
        Object objO0;
        Object objO1;
        boolean z;
        boolean z2;
        Object objO2;
        Function1 function15;
        Function1 function16;
        Function1 function17;
        Map map3;
        Function1 function18;
        zy zyVar3;
        o7l o7lVar4;
        f6s f6sVarE;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1476019057);
        if ((i & 6) == 0) {
            i3 = (wceVar.j(dolVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(obj) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i4 = 224256 | i3;
            i5 = i2 & 64;
            if (i5 != 0) {
                if ((1572864 & i) == 0) {
                    if (wceVar.j(function1)) {
                        i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i6 = 524288;
                    }
                    i4 |= i6;
                }
                i7 = i2 & 128;
                if (i7 != 0) {
                    if ((12582912 & i) == 0) {
                        function6 = function2;
                        if (wceVar.j(function6)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i4 |= i8;
                    }
                    if ((i & 100663296) == 0) {
                        if ((i2 & 256) == 0) {
                            function7 = function3;
                            int i13 = wceVar.j(function7) ? 67108864 : 33554432;
                            i4 |= i13;
                        } else {
                            function7 = function3;
                        }
                        i4 |= i13;
                    } else {
                        function7 = function3;
                    }
                    if ((i & 805306368) == 0) {
                        if ((i2 & 512) == 0) {
                            function8 = function4;
                            int i14 = wceVar.j(function8) ? 536870912 : 268435456;
                            i4 |= i14;
                        } else {
                            function8 = function4;
                        }
                        i4 |= i14;
                    } else {
                        function8 = function4;
                    }
                    if (wceVar.j(function5)) {
                        c2 = ' ';
                    } else {
                        c2 = 16;
                    }
                    i9 = 6 | c2;
                    b2 = 18;
                    if ((i4 & 306783379) != 306783378 && (i9 & 19) == 18 && wceVar.W()) {
                        wceVar.w0();
                        zyVar3 = zyVar;
                        function18 = function1;
                        function16 = function6;
                        function15 = function8;
                        function17 = function7;
                        o7lVar4 = o7lVar2;
                        map3 = map;
                    } else {
                        wceVar.y0();
                        i10 = i & 1;
                        pk5Var = qk5.a;
                        if (i10 != 0 || wceVar.R()) {
                            if (i12 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            ka3 ka3Var = jy9.c;
                            aaa aaaVar = aaa.b;
                            aaaVar.getClass();
                            if (i5 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new t9l(b2);
                                    wceVar.R0(objO1);
                                }
                                function9 = (Function1) objO1;
                            } else {
                                function9 = function1;
                            }
                            if (i7 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new t9l((byte) 20);
                                    wceVar.R0(objO0);
                                }
                                function10 = (Function1) objO0;
                            } else {
                                function10 = function6;
                            }
                            if ((i2 & 256) != 0) {
                                i4 &= -234881025;
                                function7 = function9;
                            }
                            if ((i2 & 512) != 0) {
                                i4 &= -1879048193;
                                function8 = function10;
                            }
                            i11 = i4;
                            map2 = aaaVar;
                            function11 = function7;
                            zyVar2 = ka3Var;
                            function12 = function9;
                            o7lVar3 = o7lVar2;
                            function13 = function10;
                            function14 = function8;
                        } else {
                            wceVar.w0();
                            if ((i2 & 256) != 0) {
                                i4 &= -234881025;
                            }
                            if ((i2 & 512) != 0) {
                                i4 &= -1879048193;
                            }
                            function12 = function1;
                            o7lVar3 = o7lVar2;
                            i11 = i4;
                            function13 = function6;
                            function14 = function8;
                            map2 = map;
                            function11 = function7;
                            zyVar2 = zyVar;
                        }
                        wceVar.x();
                        boolean zH = wceVar.h(null) | wceVar.h(obj);
                        Function1 function19 = function12;
                        o7l o7lVar5 = o7lVar3;
                        if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | zH;
                        objO2 = wceVar.o0();
                        if (z2 || objO2 == pk5Var) {
                            vnl vnlVar = new vnl(dolVar.b.n(), obj, map2);
                            function5.invoke(vnlVar);
                            objO2 = vnlVar.a();
                            wceVar.R0(objO2);
                        }
                        int i15 = i11 >> 6;
                        g(dolVar, (unl) objO2, o7lVar5, zyVar2, function19, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i15) | (458752 & i15) | (3670016 & i15) | (i15 & 29360128) | 100663296);
                        function15 = function14;
                        function16 = function13;
                        function17 = function11;
                        map3 = map2;
                        function18 = function19;
                        zyVar3 = zyVar2;
                        o7lVar4 = o7lVar5;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new cai(dolVar, obj, o7lVar4, zyVar3, map3, function18, function16, function17, function15, function5, i, i2);
                    }
                }
                i4 |= 12582912;
                function6 = function2;
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        function7 = function3;
                        if (wceVar.j(function7)) {
                        }
                        i4 |= i13;
                    } else {
                        function7 = function3;
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                if ((i & 805306368) == 0) {
                    if ((i2 & 512) == 0) {
                        function8 = function4;
                        if (wceVar.j(function8)) {
                        }
                        i4 |= i14;
                    } else {
                        function8 = function4;
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                if (wceVar.j(function5)) {
                    c2 = ' ';
                } else {
                    c2 = 16;
                }
                i9 = 6 | c2;
                b2 = 18;
                if ((i4 & 306783379) != 306783378) {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var2 = jy9.c;
                        aaa aaaVar2 = aaa.b;
                        aaaVar2.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar2;
                        function11 = function7;
                        zyVar2 = ka3Var2;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var3 = jy9.c;
                        aaa aaaVar3 = aaa.b;
                        aaaVar3.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar3;
                        function11 = function7;
                        zyVar2 = ka3Var3;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    }
                    wceVar.x();
                    boolean zH2 = wceVar.h(null) | wceVar.h(obj);
                    Function1 function110 = function12;
                    o7l o7lVar6 = o7lVar3;
                    if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | zH2;
                    objO2 = wceVar.o0();
                    if (z2) {
                        vnl vnlVar2 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar2);
                        objO2 = vnlVar2.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar3 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar3);
                        objO2 = vnlVar3.a();
                        wceVar.R0(objO2);
                    }
                    int i16 = i11 >> 6;
                    g(dolVar, (unl) objO2, o7lVar6, zyVar2, function110, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i16) | (458752 & i16) | (3670016 & i16) | (i16 & 29360128) | 100663296);
                    function15 = function14;
                    function16 = function13;
                    function17 = function11;
                    map3 = map2;
                    function18 = function110;
                    zyVar3 = zyVar2;
                    o7lVar4 = o7lVar6;
                } else {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var4 = jy9.c;
                        aaa aaaVar4 = aaa.b;
                        aaaVar4.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar4;
                        function11 = function7;
                        zyVar2 = ka3Var4;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var5 = jy9.c;
                        aaa aaaVar5 = aaa.b;
                        aaaVar5.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar5;
                        function11 = function7;
                        zyVar2 = ka3Var5;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    }
                    wceVar.x();
                    boolean zH3 = wceVar.h(null) | wceVar.h(obj);
                    Function1 function111 = function12;
                    o7l o7lVar7 = o7lVar3;
                    if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | zH3;
                    objO2 = wceVar.o0();
                    if (z2) {
                        vnl vnlVar4 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar4);
                        objO2 = vnlVar4.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar5 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar5);
                        objO2 = vnlVar5.a();
                        wceVar.R0(objO2);
                    }
                    int i17 = i11 >> 6;
                    g(dolVar, (unl) objO2, o7lVar7, zyVar2, function111, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i17) | (458752 & i17) | (3670016 & i17) | (i17 & 29360128) | 100663296);
                    function15 = function14;
                    function16 = function13;
                    function17 = function11;
                    map3 = map2;
                    function18 = function111;
                    zyVar3 = zyVar2;
                    o7lVar4 = o7lVar7;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new cai(dolVar, obj, o7lVar4, zyVar3, map3, function18, function16, function17, function15, function5, i, i2);
                }
            }
            i4 = 1797120 | i3;
            i7 = i2 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    function6 = function2;
                    if (wceVar.j(function6)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        function7 = function3;
                        if (wceVar.j(function7)) {
                        }
                        i4 |= i13;
                    } else {
                        function7 = function3;
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                if ((i & 805306368) == 0) {
                    if ((i2 & 512) == 0) {
                        function8 = function4;
                        if (wceVar.j(function8)) {
                        }
                        i4 |= i14;
                    } else {
                        function8 = function4;
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                if (wceVar.j(function5)) {
                    c2 = ' ';
                } else {
                    c2 = 16;
                }
                i9 = 6 | c2;
                b2 = 18;
                if ((i4 & 306783379) != 306783378) {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var6 = jy9.c;
                        aaa aaaVar6 = aaa.b;
                        aaaVar6.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar6;
                        function11 = function7;
                        zyVar2 = ka3Var6;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var7 = jy9.c;
                        aaa aaaVar7 = aaa.b;
                        aaaVar7.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar7;
                        function11 = function7;
                        zyVar2 = ka3Var7;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    }
                    wceVar.x();
                    boolean zH4 = wceVar.h(null) | wceVar.h(obj);
                    Function1 function112 = function12;
                    o7l o7lVar8 = o7lVar3;
                    if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | zH4;
                    objO2 = wceVar.o0();
                    if (z2) {
                        vnl vnlVar6 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar6);
                        objO2 = vnlVar6.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar7 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar7);
                        objO2 = vnlVar7.a();
                        wceVar.R0(objO2);
                    }
                    int i18 = i11 >> 6;
                    g(dolVar, (unl) objO2, o7lVar8, zyVar2, function112, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i18) | (458752 & i18) | (3670016 & i18) | (i18 & 29360128) | 100663296);
                    function15 = function14;
                    function16 = function13;
                    function17 = function11;
                    map3 = map2;
                    function18 = function112;
                    zyVar3 = zyVar2;
                    o7lVar4 = o7lVar8;
                } else {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var8 = jy9.c;
                        aaa aaaVar8 = aaa.b;
                        aaaVar8.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar8;
                        function11 = function7;
                        zyVar2 = ka3Var8;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var9 = jy9.c;
                        aaa aaaVar9 = aaa.b;
                        aaaVar9.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar9;
                        function11 = function7;
                        zyVar2 = ka3Var9;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    }
                    wceVar.x();
                    boolean zH5 = wceVar.h(null) | wceVar.h(obj);
                    Function1 function113 = function12;
                    o7l o7lVar9 = o7lVar3;
                    if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | zH5;
                    objO2 = wceVar.o0();
                    if (z2) {
                        vnl vnlVar8 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar8);
                        objO2 = vnlVar8.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar9 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar9);
                        objO2 = vnlVar9.a();
                        wceVar.R0(objO2);
                    }
                    int i19 = i11 >> 6;
                    g(dolVar, (unl) objO2, o7lVar9, zyVar2, function113, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i19) | (458752 & i19) | (3670016 & i19) | (i19 & 29360128) | 100663296);
                    function15 = function14;
                    function16 = function13;
                    function17 = function11;
                    map3 = map2;
                    function18 = function113;
                    zyVar3 = zyVar2;
                    o7lVar4 = o7lVar9;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new cai(dolVar, obj, o7lVar4, zyVar3, map3, function18, function16, function17, function15, function5, i, i2);
                }
            }
            i4 |= 12582912;
            function6 = function2;
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    function7 = function3;
                    if (wceVar.j(function7)) {
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                i4 |= i13;
            } else {
                function7 = function3;
            }
            if ((i & 805306368) == 0) {
                if ((i2 & 512) == 0) {
                    function8 = function4;
                    if (wceVar.j(function8)) {
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i4 |= i14;
            } else {
                function8 = function4;
            }
            if (wceVar.j(function5)) {
                c2 = ' ';
            } else {
                c2 = 16;
            }
            i9 = 6 | c2;
            b2 = 18;
            if ((i4 & 306783379) != 306783378) {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var10 = jy9.c;
                    aaa aaaVar10 = aaa.b;
                    aaaVar10.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar10;
                    function11 = function7;
                    zyVar2 = ka3Var10;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var11 = jy9.c;
                    aaa aaaVar11 = aaa.b;
                    aaaVar11.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar11;
                    function11 = function7;
                    zyVar2 = ka3Var11;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                }
                wceVar.x();
                boolean zH6 = wceVar.h(null) | wceVar.h(obj);
                Function1 function114 = function12;
                o7l o7lVar10 = o7lVar3;
                if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zH6;
                objO2 = wceVar.o0();
                if (z2) {
                    vnl vnlVar10 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar10);
                    objO2 = vnlVar10.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar11 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar11);
                    objO2 = vnlVar11.a();
                    wceVar.R0(objO2);
                }
                int i110 = i11 >> 6;
                g(dolVar, (unl) objO2, o7lVar10, zyVar2, function114, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i110) | (458752 & i110) | (3670016 & i110) | (i110 & 29360128) | 100663296);
                function15 = function14;
                function16 = function13;
                function17 = function11;
                map3 = map2;
                function18 = function114;
                zyVar3 = zyVar2;
                o7lVar4 = o7lVar10;
            } else {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var12 = jy9.c;
                    aaa aaaVar12 = aaa.b;
                    aaaVar12.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar12;
                    function11 = function7;
                    zyVar2 = ka3Var12;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var13 = jy9.c;
                    aaa aaaVar13 = aaa.b;
                    aaaVar13.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar13;
                    function11 = function7;
                    zyVar2 = ka3Var13;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                }
                wceVar.x();
                boolean zH7 = wceVar.h(null) | wceVar.h(obj);
                Function1 function115 = function12;
                o7l o7lVar11 = o7lVar3;
                if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zH7;
                objO2 = wceVar.o0();
                if (z2) {
                    vnl vnlVar12 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar12);
                    objO2 = vnlVar12.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar13 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar13);
                    objO2 = vnlVar13.a();
                    wceVar.R0(objO2);
                }
                int i111 = i11 >> 6;
                g(dolVar, (unl) objO2, o7lVar11, zyVar2, function115, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i111) | (458752 & i111) | (3670016 & i111) | (i111 & 29360128) | 100663296);
                function15 = function14;
                function16 = function13;
                function17 = function11;
                map3 = map2;
                function18 = function115;
                zyVar3 = zyVar2;
                o7lVar4 = o7lVar11;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new cai(dolVar, obj, o7lVar4, zyVar3, map3, function18, function16, function17, function15, function5, i, i2);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        i4 = 224256 | i3;
        i5 = i2 & 64;
        if (i5 != 0) {
            if ((1572864 & i) == 0) {
                if (wceVar.j(function1)) {
                    i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            i7 = i2 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    function6 = function2;
                    if (wceVar.j(function6)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        function7 = function3;
                        if (wceVar.j(function7)) {
                        }
                        i4 |= i13;
                    } else {
                        function7 = function3;
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                if ((i & 805306368) == 0) {
                    if ((i2 & 512) == 0) {
                        function8 = function4;
                        if (wceVar.j(function8)) {
                        }
                        i4 |= i14;
                    } else {
                        function8 = function4;
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                if (wceVar.j(function5)) {
                    c2 = ' ';
                } else {
                    c2 = 16;
                }
                i9 = 6 | c2;
                b2 = 18;
                if ((i4 & 306783379) != 306783378) {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var14 = jy9.c;
                        aaa aaaVar14 = aaa.b;
                        aaaVar14.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar14;
                        function11 = function7;
                        zyVar2 = ka3Var14;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var15 = jy9.c;
                        aaa aaaVar15 = aaa.b;
                        aaaVar15.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar15;
                        function11 = function7;
                        zyVar2 = ka3Var15;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    }
                    wceVar.x();
                    boolean zH8 = wceVar.h(null) | wceVar.h(obj);
                    Function1 function116 = function12;
                    o7l o7lVar12 = o7lVar3;
                    if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | zH8;
                    objO2 = wceVar.o0();
                    if (z2) {
                        vnl vnlVar14 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar14);
                        objO2 = vnlVar14.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar15 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar15);
                        objO2 = vnlVar15.a();
                        wceVar.R0(objO2);
                    }
                    int i112 = i11 >> 6;
                    g(dolVar, (unl) objO2, o7lVar12, zyVar2, function116, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i112) | (458752 & i112) | (3670016 & i112) | (i112 & 29360128) | 100663296);
                    function15 = function14;
                    function16 = function13;
                    function17 = function11;
                    map3 = map2;
                    function18 = function116;
                    zyVar3 = zyVar2;
                    o7lVar4 = o7lVar12;
                } else {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var16 = jy9.c;
                        aaa aaaVar16 = aaa.b;
                        aaaVar16.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar16;
                        function11 = function7;
                        zyVar2 = ka3Var16;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var17 = jy9.c;
                        aaa aaaVar17 = aaa.b;
                        aaaVar17.getClass();
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l(b2);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 20);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 256) != 0) {
                            i4 &= -234881025;
                            function7 = function9;
                        }
                        if ((i2 & 512) != 0) {
                            i4 &= -1879048193;
                            function8 = function10;
                        }
                        i11 = i4;
                        map2 = aaaVar17;
                        function11 = function7;
                        zyVar2 = ka3Var17;
                        function12 = function9;
                        o7lVar3 = o7lVar2;
                        function13 = function10;
                        function14 = function8;
                    }
                    wceVar.x();
                    boolean zH9 = wceVar.h(null) | wceVar.h(obj);
                    Function1 function117 = function12;
                    o7l o7lVar13 = o7lVar3;
                    if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | zH9;
                    objO2 = wceVar.o0();
                    if (z2) {
                        vnl vnlVar16 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar16);
                        objO2 = vnlVar16.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar17 = new vnl(dolVar.b.n(), obj, map2);
                        function5.invoke(vnlVar17);
                        objO2 = vnlVar17.a();
                        wceVar.R0(objO2);
                    }
                    int i113 = i11 >> 6;
                    g(dolVar, (unl) objO2, o7lVar13, zyVar2, function117, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i113) | (458752 & i113) | (3670016 & i113) | (i113 & 29360128) | 100663296);
                    function15 = function14;
                    function16 = function13;
                    function17 = function11;
                    map3 = map2;
                    function18 = function117;
                    zyVar3 = zyVar2;
                    o7lVar4 = o7lVar13;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new cai(dolVar, obj, o7lVar4, zyVar3, map3, function18, function16, function17, function15, function5, i, i2);
                }
            }
            i4 |= 12582912;
            function6 = function2;
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    function7 = function3;
                    if (wceVar.j(function7)) {
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                i4 |= i13;
            } else {
                function7 = function3;
            }
            if ((i & 805306368) == 0) {
                if ((i2 & 512) == 0) {
                    function8 = function4;
                    if (wceVar.j(function8)) {
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i4 |= i14;
            } else {
                function8 = function4;
            }
            if (wceVar.j(function5)) {
                c2 = ' ';
            } else {
                c2 = 16;
            }
            i9 = 6 | c2;
            b2 = 18;
            if ((i4 & 306783379) != 306783378) {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var18 = jy9.c;
                    aaa aaaVar18 = aaa.b;
                    aaaVar18.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar18;
                    function11 = function7;
                    zyVar2 = ka3Var18;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var19 = jy9.c;
                    aaa aaaVar19 = aaa.b;
                    aaaVar19.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar19;
                    function11 = function7;
                    zyVar2 = ka3Var19;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                }
                wceVar.x();
                boolean zH10 = wceVar.h(null) | wceVar.h(obj);
                Function1 function118 = function12;
                o7l o7lVar14 = o7lVar3;
                if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zH10;
                objO2 = wceVar.o0();
                if (z2) {
                    vnl vnlVar18 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar18);
                    objO2 = vnlVar18.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar19 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar19);
                    objO2 = vnlVar19.a();
                    wceVar.R0(objO2);
                }
                int i114 = i11 >> 6;
                g(dolVar, (unl) objO2, o7lVar14, zyVar2, function118, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i114) | (458752 & i114) | (3670016 & i114) | (i114 & 29360128) | 100663296);
                function15 = function14;
                function16 = function13;
                function17 = function11;
                map3 = map2;
                function18 = function118;
                zyVar3 = zyVar2;
                o7lVar4 = o7lVar14;
            } else {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var110 = jy9.c;
                    aaa aaaVar110 = aaa.b;
                    aaaVar110.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar110;
                    function11 = function7;
                    zyVar2 = ka3Var110;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var111 = jy9.c;
                    aaa aaaVar111 = aaa.b;
                    aaaVar111.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar111;
                    function11 = function7;
                    zyVar2 = ka3Var111;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                }
                wceVar.x();
                boolean zH11 = wceVar.h(null) | wceVar.h(obj);
                Function1 function119 = function12;
                o7l o7lVar15 = o7lVar3;
                if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zH11;
                objO2 = wceVar.o0();
                if (z2) {
                    vnl vnlVar110 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar110);
                    objO2 = vnlVar110.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar111 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar111);
                    objO2 = vnlVar111.a();
                    wceVar.R0(objO2);
                }
                int i115 = i11 >> 6;
                g(dolVar, (unl) objO2, o7lVar15, zyVar2, function119, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i115) | (458752 & i115) | (3670016 & i115) | (i115 & 29360128) | 100663296);
                function15 = function14;
                function16 = function13;
                function17 = function11;
                map3 = map2;
                function18 = function119;
                zyVar3 = zyVar2;
                o7lVar4 = o7lVar15;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new cai(dolVar, obj, o7lVar4, zyVar3, map3, function18, function16, function17, function15, function5, i, i2);
            }
        }
        i4 = 1797120 | i3;
        i7 = i2 & 128;
        if (i7 != 0) {
            if ((12582912 & i) == 0) {
                function6 = function2;
                if (wceVar.j(function6)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    function7 = function3;
                    if (wceVar.j(function7)) {
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                i4 |= i13;
            } else {
                function7 = function3;
            }
            if ((i & 805306368) == 0) {
                if ((i2 & 512) == 0) {
                    function8 = function4;
                    if (wceVar.j(function8)) {
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i4 |= i14;
            } else {
                function8 = function4;
            }
            if (wceVar.j(function5)) {
                c2 = ' ';
            } else {
                c2 = 16;
            }
            i9 = 6 | c2;
            b2 = 18;
            if ((i4 & 306783379) != 306783378) {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var112 = jy9.c;
                    aaa aaaVar112 = aaa.b;
                    aaaVar112.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar112;
                    function11 = function7;
                    zyVar2 = ka3Var112;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var113 = jy9.c;
                    aaa aaaVar113 = aaa.b;
                    aaaVar113.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar113;
                    function11 = function7;
                    zyVar2 = ka3Var113;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                }
                wceVar.x();
                boolean zH12 = wceVar.h(null) | wceVar.h(obj);
                Function1 function1110 = function12;
                o7l o7lVar16 = o7lVar3;
                if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zH12;
                objO2 = wceVar.o0();
                if (z2) {
                    vnl vnlVar112 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar112);
                    objO2 = vnlVar112.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar113 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar113);
                    objO2 = vnlVar113.a();
                    wceVar.R0(objO2);
                }
                int i116 = i11 >> 6;
                g(dolVar, (unl) objO2, o7lVar16, zyVar2, function1110, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i116) | (458752 & i116) | (3670016 & i116) | (i116 & 29360128) | 100663296);
                function15 = function14;
                function16 = function13;
                function17 = function11;
                map3 = map2;
                function18 = function1110;
                zyVar3 = zyVar2;
                o7lVar4 = o7lVar16;
            } else {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var114 = jy9.c;
                    aaa aaaVar114 = aaa.b;
                    aaaVar114.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar114;
                    function11 = function7;
                    zyVar2 = ka3Var114;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var115 = jy9.c;
                    aaa aaaVar115 = aaa.b;
                    aaaVar115.getClass();
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l(b2);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 20);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                        function7 = function9;
                    }
                    if ((i2 & 512) != 0) {
                        i4 &= -1879048193;
                        function8 = function10;
                    }
                    i11 = i4;
                    map2 = aaaVar115;
                    function11 = function7;
                    zyVar2 = ka3Var115;
                    function12 = function9;
                    o7lVar3 = o7lVar2;
                    function13 = function10;
                    function14 = function8;
                }
                wceVar.x();
                boolean zH13 = wceVar.h(null) | wceVar.h(obj);
                Function1 function1111 = function12;
                o7l o7lVar17 = o7lVar3;
                if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | zH13;
                objO2 = wceVar.o0();
                if (z2) {
                    vnl vnlVar114 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar114);
                    objO2 = vnlVar114.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar115 = new vnl(dolVar.b.n(), obj, map2);
                    function5.invoke(vnlVar115);
                    objO2 = vnlVar115.a();
                    wceVar.R0(objO2);
                }
                int i117 = i11 >> 6;
                g(dolVar, (unl) objO2, o7lVar17, zyVar2, function1111, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i117) | (458752 & i117) | (3670016 & i117) | (i117 & 29360128) | 100663296);
                function15 = function14;
                function16 = function13;
                function17 = function11;
                map3 = map2;
                function18 = function1111;
                zyVar3 = zyVar2;
                o7lVar4 = o7lVar17;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new cai(dolVar, obj, o7lVar4, zyVar3, map3, function18, function16, function17, function15, function5, i, i2);
            }
        }
        i4 |= 12582912;
        function6 = function2;
        if ((i & 100663296) == 0) {
            if ((i2 & 256) == 0) {
                function7 = function3;
                if (wceVar.j(function7)) {
                }
                i4 |= i13;
            } else {
                function7 = function3;
            }
            i4 |= i13;
        } else {
            function7 = function3;
        }
        if ((i & 805306368) == 0) {
            if ((i2 & 512) == 0) {
                function8 = function4;
                if (wceVar.j(function8)) {
                }
                i4 |= i14;
            } else {
                function8 = function4;
            }
            i4 |= i14;
        } else {
            function8 = function4;
        }
        if (wceVar.j(function5)) {
            c2 = ' ';
        } else {
            c2 = 16;
        }
        i9 = 6 | c2;
        b2 = 18;
        if ((i4 & 306783379) != 306783378) {
            wceVar.y0();
            i10 = i & 1;
            pk5Var = qk5.a;
            if (i10 != 0) {
                if (i12 != 0) {
                    o7lVar2 = l7l.b;
                }
                ka3 ka3Var116 = jy9.c;
                aaa aaaVar116 = aaa.b;
                aaaVar116.getClass();
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new t9l(b2);
                        wceVar.R0(objO1);
                    }
                    function9 = (Function1) objO1;
                } else {
                    function9 = function1;
                }
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new t9l((byte) 20);
                        wceVar.R0(objO0);
                    }
                    function10 = (Function1) objO0;
                } else {
                    function10 = function6;
                }
                if ((i2 & 256) != 0) {
                    i4 &= -234881025;
                    function7 = function9;
                }
                if ((i2 & 512) != 0) {
                    i4 &= -1879048193;
                    function8 = function10;
                }
                i11 = i4;
                map2 = aaaVar116;
                function11 = function7;
                zyVar2 = ka3Var116;
                function12 = function9;
                o7lVar3 = o7lVar2;
                function13 = function10;
                function14 = function8;
            } else {
                if (i12 != 0) {
                    o7lVar2 = l7l.b;
                }
                ka3 ka3Var117 = jy9.c;
                aaa aaaVar117 = aaa.b;
                aaaVar117.getClass();
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new t9l(b2);
                        wceVar.R0(objO1);
                    }
                    function9 = (Function1) objO1;
                } else {
                    function9 = function1;
                }
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new t9l((byte) 20);
                        wceVar.R0(objO0);
                    }
                    function10 = (Function1) objO0;
                } else {
                    function10 = function6;
                }
                if ((i2 & 256) != 0) {
                    i4 &= -234881025;
                    function7 = function9;
                }
                if ((i2 & 512) != 0) {
                    i4 &= -1879048193;
                    function8 = function10;
                }
                i11 = i4;
                map2 = aaaVar117;
                function11 = function7;
                zyVar2 = ka3Var117;
                function12 = function9;
                o7lVar3 = o7lVar2;
                function13 = function10;
                function14 = function8;
            }
            wceVar.x();
            boolean zH14 = wceVar.h(null) | wceVar.h(obj);
            Function1 function1112 = function12;
            o7l o7lVar18 = o7lVar3;
            if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                z = true;
            } else {
                z = false;
            }
            z2 = z | zH14;
            objO2 = wceVar.o0();
            if (z2) {
                vnl vnlVar116 = new vnl(dolVar.b.n(), obj, map2);
                function5.invoke(vnlVar116);
                objO2 = vnlVar116.a();
                wceVar.R0(objO2);
            } else {
                vnl vnlVar117 = new vnl(dolVar.b.n(), obj, map2);
                function5.invoke(vnlVar117);
                objO2 = vnlVar117.a();
                wceVar.R0(objO2);
            }
            int i118 = i11 >> 6;
            g(dolVar, (unl) objO2, o7lVar18, zyVar2, function1112, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i118) | (458752 & i118) | (3670016 & i118) | (i118 & 29360128) | 100663296);
            function15 = function14;
            function16 = function13;
            function17 = function11;
            map3 = map2;
            function18 = function1112;
            zyVar3 = zyVar2;
            o7lVar4 = o7lVar18;
        } else {
            wceVar.y0();
            i10 = i & 1;
            pk5Var = qk5.a;
            if (i10 != 0) {
                if (i12 != 0) {
                    o7lVar2 = l7l.b;
                }
                ka3 ka3Var118 = jy9.c;
                aaa aaaVar118 = aaa.b;
                aaaVar118.getClass();
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new t9l(b2);
                        wceVar.R0(objO1);
                    }
                    function9 = (Function1) objO1;
                } else {
                    function9 = function1;
                }
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new t9l((byte) 20);
                        wceVar.R0(objO0);
                    }
                    function10 = (Function1) objO0;
                } else {
                    function10 = function6;
                }
                if ((i2 & 256) != 0) {
                    i4 &= -234881025;
                    function7 = function9;
                }
                if ((i2 & 512) != 0) {
                    i4 &= -1879048193;
                    function8 = function10;
                }
                i11 = i4;
                map2 = aaaVar118;
                function11 = function7;
                zyVar2 = ka3Var118;
                function12 = function9;
                o7lVar3 = o7lVar2;
                function13 = function10;
                function14 = function8;
            } else {
                if (i12 != 0) {
                    o7lVar2 = l7l.b;
                }
                ka3 ka3Var119 = jy9.c;
                aaa aaaVar119 = aaa.b;
                aaaVar119.getClass();
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new t9l(b2);
                        wceVar.R0(objO1);
                    }
                    function9 = (Function1) objO1;
                } else {
                    function9 = function1;
                }
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new t9l((byte) 20);
                        wceVar.R0(objO0);
                    }
                    function10 = (Function1) objO0;
                } else {
                    function10 = function6;
                }
                if ((i2 & 256) != 0) {
                    i4 &= -234881025;
                    function7 = function9;
                }
                if ((i2 & 512) != 0) {
                    i4 &= -1879048193;
                    function8 = function10;
                }
                i11 = i4;
                map2 = aaaVar119;
                function11 = function7;
                zyVar2 = ka3Var119;
                function12 = function9;
                o7lVar3 = o7lVar2;
                function13 = function10;
                function14 = function8;
            }
            wceVar.x();
            boolean zH15 = wceVar.h(null) | wceVar.h(obj);
            Function1 function1113 = function12;
            o7l o7lVar19 = o7lVar3;
            if ((i9 & SyslogConstants.LOG_ALERT) == 32) {
                z = true;
            } else {
                z = false;
            }
            z2 = z | zH15;
            objO2 = wceVar.o0();
            if (z2) {
                vnl vnlVar118 = new vnl(dolVar.b.n(), obj, map2);
                function5.invoke(vnlVar118);
                objO2 = vnlVar118.a();
                wceVar.R0(objO2);
            } else {
                vnl vnlVar119 = new vnl(dolVar.b.n(), obj, map2);
                function5.invoke(vnlVar119);
                objO2 = vnlVar119.a();
                wceVar.R0(objO2);
            }
            int i119 = i11 >> 6;
            g(dolVar, (unl) objO2, o7lVar19, zyVar2, function1113, function13, function11, function14, wceVar, (i11 & 8078) | (57344 & i119) | (458752 & i119) | (3670016 & i119) | (i119 & 29360128) | 100663296);
            function15 = function14;
            function16 = function13;
            function17 = function11;
            map3 = map2;
            function18 = function1113;
            zyVar3 = zyVar2;
            o7lVar4 = o7lVar19;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cai(dolVar, obj, o7lVar4, zyVar3, map3, function18, function16, function17, function15, function5, i, i2);
        }
    }

    public static String h0(long j) {
        if (E(j, 12884901888L)) {
            return "Rgb";
        }
        if (E(j, 12884901889L)) {
            return "Xyz";
        }
        if (E(j, 12884901890L)) {
            return "Lab";
        }
        return E(j, 17179869187L) ? "Cmyk" : "Unknown";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:102:0x0137  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:106:0x0148  */
    /* JADX WARN: Code duplicated, block: B:108:0x014e  */
    /* JADX WARN: Code duplicated, block: B:110:0x015b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160  */
    /* JADX WARN: Code duplicated, block: B:116:0x0167  */
    /* JADX WARN: Code duplicated, block: B:120:0x0188  */
    /* JADX WARN: Code duplicated, block: B:121:0x018b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0195  */
    /* JADX WARN: Code duplicated, block: B:125:0x0198  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    public static final void i(dol dolVar, String str, o7l o7lVar, zy zyVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        int i5;
        int i6;
        int i7;
        Function1 function6;
        int i8;
        Function1 function7;
        Function1 function8;
        int i9;
        char c2;
        int i10;
        pk5 pk5Var;
        Function1 function9;
        Function1 function10;
        zy zyVar2;
        Function1 function11;
        Function1 function12;
        Function1 function13;
        int i11;
        Object objO0;
        Object objO1;
        boolean z;
        boolean z2;
        boolean z3;
        Object objO2;
        Function1 function14;
        Function1 function15;
        Function1 function16;
        Function1 function17;
        zy zyVar3;
        o7l o7lVar3;
        f6s f6sVarE;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1840250294);
        if ((i & 6) == 0) {
            i3 = (wceVar.j(dolVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i4 = i3 | 27648;
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    if (wceVar.j(function1)) {
                        i6 = 131072;
                    } else {
                        i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i6;
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                    if ((1572864 & i) == 0) {
                        function6 = function2;
                        if (wceVar.j(function6)) {
                            i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i8 = 524288;
                        }
                        i4 |= i8;
                    }
                    if ((i & 12582912) == 0) {
                        if ((i2 & 128) == 0) {
                            function7 = function3;
                            int i13 = wceVar.j(function7) ? 8388608 : 4194304;
                            i4 |= i13;
                        } else {
                            function7 = function3;
                        }
                        i4 |= i13;
                    } else {
                        function7 = function3;
                    }
                    if ((i & 100663296) == 0) {
                        if ((i2 & 256) == 0) {
                            function8 = function4;
                            int i14 = wceVar.j(function8) ? 67108864 : 33554432;
                            i4 |= i14;
                        } else {
                            function8 = function4;
                        }
                        i4 |= i14;
                    } else {
                        function8 = function4;
                    }
                    i9 = i4 | 805306368;
                    if (wceVar.j(function5)) {
                        c2 = 4;
                    } else {
                        c2 = 2;
                    }
                    if ((i9 & 306783379) != 306783378 && (c2 & 3) == 2 && wceVar.W()) {
                        wceVar.w0();
                        zyVar3 = zyVar;
                        function15 = function7;
                        o7lVar3 = o7lVar2;
                        function16 = function6;
                        function14 = function8;
                        function17 = function1;
                    } else {
                        wceVar.y0();
                        i10 = i & 1;
                        pk5Var = qk5.a;
                        if (i10 != 0 || wceVar.R()) {
                            if (i12 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            ka3 ka3Var = jy9.c;
                            if (i5 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new t9l((byte) 21);
                                    wceVar.R0(objO1);
                                }
                                function9 = (Function1) objO1;
                            } else {
                                function9 = function1;
                            }
                            if (i7 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new t9l((byte) 22);
                                    wceVar.R0(objO0);
                                }
                                function10 = (Function1) objO0;
                            } else {
                                function10 = function6;
                            }
                            if ((i2 & 128) != 0) {
                                i9 &= -29360129;
                                function7 = function9;
                            }
                            if ((i2 & 256) != 0) {
                                i9 &= -234881025;
                                function8 = function10;
                            }
                            Function1 function18 = function7;
                            zyVar2 = ka3Var;
                            function11 = function18;
                            int i15 = i9;
                            function12 = function8;
                            function13 = function10;
                            i11 = i15;
                        } else {
                            wceVar.w0();
                            if ((i2 & 128) != 0) {
                                i9 &= -29360129;
                            }
                            if ((i2 & 256) != 0) {
                                i9 &= -234881025;
                            }
                            function9 = function1;
                            function11 = function7;
                            i11 = i9;
                            zyVar2 = zyVar;
                            function12 = function8;
                            function13 = function6;
                        }
                        wceVar.x();
                        if ((i11 & 57344) == 16384) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Function1 function19 = function11;
                        if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | z | ((c2 & 14) == 4);
                        objO2 = wceVar.o0();
                        if (z3 || objO2 == pk5Var) {
                            vnl vnlVar = new vnl(dolVar.b.n(), str, (String) null);
                            function5.invoke(vnlVar);
                            objO2 = vnlVar.a();
                            wceVar.R0(objO2);
                        }
                        int i16 = i11 & 8078;
                        int i17 = i11 >> 3;
                        int i18 = (i17 & 234881024) | i16 | (i17 & 57344) | (458752 & i17) | (3670016 & i17) | (29360128 & i17);
                        o7l o7lVar4 = o7lVar2;
                        g(dolVar, (unl) objO2, o7lVar4, zyVar2, function9, function13, function19, function12, wceVar, i18);
                        function14 = function12;
                        function15 = function19;
                        function16 = function13;
                        function17 = function9;
                        zyVar3 = zyVar2;
                        o7lVar3 = o7lVar4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new uc9(dolVar, str, o7lVar3, zyVar3, function17, function16, function15, function14, function5, i, i2);
                    }
                }
                i4 |= 1572864;
                function6 = function2;
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        function7 = function3;
                        if (wceVar.j(function7)) {
                        }
                        i4 |= i13;
                    } else {
                        function7 = function3;
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        function8 = function4;
                        if (wceVar.j(function8)) {
                        }
                        i4 |= i14;
                    } else {
                        function8 = function4;
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i9 = i4 | 805306368;
                if (wceVar.j(function5)) {
                    c2 = 4;
                } else {
                    c2 = 2;
                }
                if ((i9 & 306783379) != 306783378) {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var2 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function110 = function7;
                        zyVar2 = ka3Var2;
                        function11 = function110;
                        int i19 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i19;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var3 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function111 = function7;
                        zyVar2 = ka3Var3;
                        function11 = function111;
                        int i110 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i110;
                    }
                    wceVar.x();
                    if ((i11 & 57344) == 16384) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Function1 function112 = function11;
                    if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | z | ((c2 & 14) == 4);
                    objO2 = wceVar.o0();
                    if (z3) {
                        vnl vnlVar2 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar2);
                        objO2 = vnlVar2.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar3 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar3);
                        objO2 = vnlVar3.a();
                        wceVar.R0(objO2);
                    }
                    int i111 = i11 & 8078;
                    int i112 = i11 >> 3;
                    int i113 = (i112 & 234881024) | i111 | (i112 & 57344) | (458752 & i112) | (3670016 & i112) | (29360128 & i112);
                    o7l o7lVar5 = o7lVar2;
                    g(dolVar, (unl) objO2, o7lVar5, zyVar2, function9, function13, function112, function12, wceVar, i113);
                    function14 = function12;
                    function15 = function112;
                    function16 = function13;
                    function17 = function9;
                    zyVar3 = zyVar2;
                    o7lVar3 = o7lVar5;
                } else {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var4 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function113 = function7;
                        zyVar2 = ka3Var4;
                        function11 = function113;
                        int i114 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i114;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var5 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function114 = function7;
                        zyVar2 = ka3Var5;
                        function11 = function114;
                        int i115 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i115;
                    }
                    wceVar.x();
                    if ((i11 & 57344) == 16384) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Function1 function115 = function11;
                    if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | z | ((c2 & 14) == 4);
                    objO2 = wceVar.o0();
                    if (z3) {
                        vnl vnlVar4 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar4);
                        objO2 = vnlVar4.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar5 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar5);
                        objO2 = vnlVar5.a();
                        wceVar.R0(objO2);
                    }
                    int i116 = i11 & 8078;
                    int i117 = i11 >> 3;
                    int i118 = (i117 & 234881024) | i116 | (i117 & 57344) | (458752 & i117) | (3670016 & i117) | (29360128 & i117);
                    o7l o7lVar6 = o7lVar2;
                    g(dolVar, (unl) objO2, o7lVar6, zyVar2, function9, function13, function115, function12, wceVar, i118);
                    function14 = function12;
                    function15 = function115;
                    function16 = function13;
                    function17 = function9;
                    zyVar3 = zyVar2;
                    o7lVar3 = o7lVar6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(dolVar, str, o7lVar3, zyVar3, function17, function16, function15, function14, function5, i, i2);
                }
            }
            i4 = 224256 | i3;
            i7 = i2 & 64;
            if (i7 != 0) {
                if ((1572864 & i) == 0) {
                    function6 = function2;
                    if (wceVar.j(function6)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        function7 = function3;
                        if (wceVar.j(function7)) {
                        }
                        i4 |= i13;
                    } else {
                        function7 = function3;
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        function8 = function4;
                        if (wceVar.j(function8)) {
                        }
                        i4 |= i14;
                    } else {
                        function8 = function4;
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i9 = i4 | 805306368;
                if (wceVar.j(function5)) {
                    c2 = 4;
                } else {
                    c2 = 2;
                }
                if ((i9 & 306783379) != 306783378) {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var6 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function116 = function7;
                        zyVar2 = ka3Var6;
                        function11 = function116;
                        int i119 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i119;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var7 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function117 = function7;
                        zyVar2 = ka3Var7;
                        function11 = function117;
                        int i1110 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i1110;
                    }
                    wceVar.x();
                    if ((i11 & 57344) == 16384) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Function1 function118 = function11;
                    if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | z | ((c2 & 14) == 4);
                    objO2 = wceVar.o0();
                    if (z3) {
                        vnl vnlVar6 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar6);
                        objO2 = vnlVar6.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar7 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar7);
                        objO2 = vnlVar7.a();
                        wceVar.R0(objO2);
                    }
                    int i1111 = i11 & 8078;
                    int i1112 = i11 >> 3;
                    int i1113 = (i1112 & 234881024) | i1111 | (i1112 & 57344) | (458752 & i1112) | (3670016 & i1112) | (29360128 & i1112);
                    o7l o7lVar7 = o7lVar2;
                    g(dolVar, (unl) objO2, o7lVar7, zyVar2, function9, function13, function118, function12, wceVar, i1113);
                    function14 = function12;
                    function15 = function118;
                    function16 = function13;
                    function17 = function9;
                    zyVar3 = zyVar2;
                    o7lVar3 = o7lVar7;
                } else {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var8 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function119 = function7;
                        zyVar2 = ka3Var8;
                        function11 = function119;
                        int i1114 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i1114;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var9 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function1110 = function7;
                        zyVar2 = ka3Var9;
                        function11 = function1110;
                        int i1115 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i1115;
                    }
                    wceVar.x();
                    if ((i11 & 57344) == 16384) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Function1 function1111 = function11;
                    if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | z | ((c2 & 14) == 4);
                    objO2 = wceVar.o0();
                    if (z3) {
                        vnl vnlVar8 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar8);
                        objO2 = vnlVar8.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar9 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar9);
                        objO2 = vnlVar9.a();
                        wceVar.R0(objO2);
                    }
                    int i1116 = i11 & 8078;
                    int i1117 = i11 >> 3;
                    int i1118 = (i1117 & 234881024) | i1116 | (i1117 & 57344) | (458752 & i1117) | (3670016 & i1117) | (29360128 & i1117);
                    o7l o7lVar8 = o7lVar2;
                    g(dolVar, (unl) objO2, o7lVar8, zyVar2, function9, function13, function1111, function12, wceVar, i1118);
                    function14 = function12;
                    function15 = function1111;
                    function16 = function13;
                    function17 = function9;
                    zyVar3 = zyVar2;
                    o7lVar3 = o7lVar8;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(dolVar, str, o7lVar3, zyVar3, function17, function16, function15, function14, function5, i, i2);
                }
            }
            i4 |= 1572864;
            function6 = function2;
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    function7 = function3;
                    if (wceVar.j(function7)) {
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                i4 |= i13;
            } else {
                function7 = function3;
            }
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    function8 = function4;
                    if (wceVar.j(function8)) {
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i4 |= i14;
            } else {
                function8 = function4;
            }
            i9 = i4 | 805306368;
            if (wceVar.j(function5)) {
                c2 = 4;
            } else {
                c2 = 2;
            }
            if ((i9 & 306783379) != 306783378) {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var10 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function1112 = function7;
                    zyVar2 = ka3Var10;
                    function11 = function1112;
                    int i1119 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i1119;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var11 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function1113 = function7;
                    zyVar2 = ka3Var11;
                    function11 = function1113;
                    int i11110 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i11110;
                }
                wceVar.x();
                if ((i11 & 57344) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                Function1 function1114 = function11;
                if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | z | ((c2 & 14) == 4);
                objO2 = wceVar.o0();
                if (z3) {
                    vnl vnlVar10 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar10);
                    objO2 = vnlVar10.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar11 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar11);
                    objO2 = vnlVar11.a();
                    wceVar.R0(objO2);
                }
                int i11111 = i11 & 8078;
                int i11112 = i11 >> 3;
                int i11113 = (i11112 & 234881024) | i11111 | (i11112 & 57344) | (458752 & i11112) | (3670016 & i11112) | (29360128 & i11112);
                o7l o7lVar9 = o7lVar2;
                g(dolVar, (unl) objO2, o7lVar9, zyVar2, function9, function13, function1114, function12, wceVar, i11113);
                function14 = function12;
                function15 = function1114;
                function16 = function13;
                function17 = function9;
                zyVar3 = zyVar2;
                o7lVar3 = o7lVar9;
            } else {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var12 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function1115 = function7;
                    zyVar2 = ka3Var12;
                    function11 = function1115;
                    int i11114 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i11114;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var13 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function1116 = function7;
                    zyVar2 = ka3Var13;
                    function11 = function1116;
                    int i11115 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i11115;
                }
                wceVar.x();
                if ((i11 & 57344) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                Function1 function1117 = function11;
                if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | z | ((c2 & 14) == 4);
                objO2 = wceVar.o0();
                if (z3) {
                    vnl vnlVar12 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar12);
                    objO2 = vnlVar12.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar13 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar13);
                    objO2 = vnlVar13.a();
                    wceVar.R0(objO2);
                }
                int i11116 = i11 & 8078;
                int i11117 = i11 >> 3;
                int i11118 = (i11117 & 234881024) | i11116 | (i11117 & 57344) | (458752 & i11117) | (3670016 & i11117) | (29360128 & i11117);
                o7l o7lVar10 = o7lVar2;
                g(dolVar, (unl) objO2, o7lVar10, zyVar2, function9, function13, function1117, function12, wceVar, i11118);
                function14 = function12;
                function15 = function1117;
                function16 = function13;
                function17 = function9;
                zyVar3 = zyVar2;
                o7lVar3 = o7lVar10;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(dolVar, str, o7lVar3, zyVar3, function17, function16, function15, function14, function5, i, i2);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        i4 = i3 | 27648;
        i5 = i2 & 32;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                if (wceVar.j(function1)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i6;
            }
            i7 = i2 & 64;
            if (i7 != 0) {
                if ((1572864 & i) == 0) {
                    function6 = function2;
                    if (wceVar.j(function6)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        function7 = function3;
                        if (wceVar.j(function7)) {
                        }
                        i4 |= i13;
                    } else {
                        function7 = function3;
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                if ((i & 100663296) == 0) {
                    if ((i2 & 256) == 0) {
                        function8 = function4;
                        if (wceVar.j(function8)) {
                        }
                        i4 |= i14;
                    } else {
                        function8 = function4;
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i9 = i4 | 805306368;
                if (wceVar.j(function5)) {
                    c2 = 4;
                } else {
                    c2 = 2;
                }
                if ((i9 & 306783379) != 306783378) {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var14 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function1118 = function7;
                        zyVar2 = ka3Var14;
                        function11 = function1118;
                        int i11119 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i11119;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var15 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function1119 = function7;
                        zyVar2 = ka3Var15;
                        function11 = function1119;
                        int i111110 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i111110;
                    }
                    wceVar.x();
                    if ((i11 & 57344) == 16384) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Function1 function11110 = function11;
                    if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | z | ((c2 & 14) == 4);
                    objO2 = wceVar.o0();
                    if (z3) {
                        vnl vnlVar14 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar14);
                        objO2 = vnlVar14.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar15 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar15);
                        objO2 = vnlVar15.a();
                        wceVar.R0(objO2);
                    }
                    int i111111 = i11 & 8078;
                    int i111112 = i11 >> 3;
                    int i111113 = (i111112 & 234881024) | i111111 | (i111112 & 57344) | (458752 & i111112) | (3670016 & i111112) | (29360128 & i111112);
                    o7l o7lVar11 = o7lVar2;
                    g(dolVar, (unl) objO2, o7lVar11, zyVar2, function9, function13, function11110, function12, wceVar, i111113);
                    function14 = function12;
                    function15 = function11110;
                    function16 = function13;
                    function17 = function9;
                    zyVar3 = zyVar2;
                    o7lVar3 = o7lVar11;
                } else {
                    wceVar.y0();
                    i10 = i & 1;
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var16 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function11111 = function7;
                        zyVar2 = ka3Var16;
                        function11 = function11111;
                        int i111114 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i111114;
                    } else {
                        if (i12 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        ka3 ka3Var17 = jy9.c;
                        if (i5 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new t9l((byte) 21);
                                wceVar.R0(objO1);
                            }
                            function9 = (Function1) objO1;
                        } else {
                            function9 = function1;
                        }
                        if (i7 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new t9l((byte) 22);
                                wceVar.R0(objO0);
                            }
                            function10 = (Function1) objO0;
                        } else {
                            function10 = function6;
                        }
                        if ((i2 & 128) != 0) {
                            i9 &= -29360129;
                            function7 = function9;
                        }
                        if ((i2 & 256) != 0) {
                            i9 &= -234881025;
                            function8 = function10;
                        }
                        Function1 function11112 = function7;
                        zyVar2 = ka3Var17;
                        function11 = function11112;
                        int i111115 = i9;
                        function12 = function8;
                        function13 = function10;
                        i11 = i111115;
                    }
                    wceVar.x();
                    if ((i11 & 57344) == 16384) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Function1 function11113 = function11;
                    if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | z | ((c2 & 14) == 4);
                    objO2 = wceVar.o0();
                    if (z3) {
                        vnl vnlVar16 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar16);
                        objO2 = vnlVar16.a();
                        wceVar.R0(objO2);
                    } else {
                        vnl vnlVar17 = new vnl(dolVar.b.n(), str, (String) null);
                        function5.invoke(vnlVar17);
                        objO2 = vnlVar17.a();
                        wceVar.R0(objO2);
                    }
                    int i111116 = i11 & 8078;
                    int i111117 = i11 >> 3;
                    int i111118 = (i111117 & 234881024) | i111116 | (i111117 & 57344) | (458752 & i111117) | (3670016 & i111117) | (29360128 & i111117);
                    o7l o7lVar12 = o7lVar2;
                    g(dolVar, (unl) objO2, o7lVar12, zyVar2, function9, function13, function11113, function12, wceVar, i111118);
                    function14 = function12;
                    function15 = function11113;
                    function16 = function13;
                    function17 = function9;
                    zyVar3 = zyVar2;
                    o7lVar3 = o7lVar12;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new uc9(dolVar, str, o7lVar3, zyVar3, function17, function16, function15, function14, function5, i, i2);
                }
            }
            i4 |= 1572864;
            function6 = function2;
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    function7 = function3;
                    if (wceVar.j(function7)) {
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                i4 |= i13;
            } else {
                function7 = function3;
            }
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    function8 = function4;
                    if (wceVar.j(function8)) {
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i4 |= i14;
            } else {
                function8 = function4;
            }
            i9 = i4 | 805306368;
            if (wceVar.j(function5)) {
                c2 = 4;
            } else {
                c2 = 2;
            }
            if ((i9 & 306783379) != 306783378) {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var18 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function11114 = function7;
                    zyVar2 = ka3Var18;
                    function11 = function11114;
                    int i111119 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i111119;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var19 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function11115 = function7;
                    zyVar2 = ka3Var19;
                    function11 = function11115;
                    int i1111110 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i1111110;
                }
                wceVar.x();
                if ((i11 & 57344) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                Function1 function11116 = function11;
                if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | z | ((c2 & 14) == 4);
                objO2 = wceVar.o0();
                if (z3) {
                    vnl vnlVar18 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar18);
                    objO2 = vnlVar18.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar19 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar19);
                    objO2 = vnlVar19.a();
                    wceVar.R0(objO2);
                }
                int i1111111 = i11 & 8078;
                int i1111112 = i11 >> 3;
                int i1111113 = (i1111112 & 234881024) | i1111111 | (i1111112 & 57344) | (458752 & i1111112) | (3670016 & i1111112) | (29360128 & i1111112);
                o7l o7lVar13 = o7lVar2;
                g(dolVar, (unl) objO2, o7lVar13, zyVar2, function9, function13, function11116, function12, wceVar, i1111113);
                function14 = function12;
                function15 = function11116;
                function16 = function13;
                function17 = function9;
                zyVar3 = zyVar2;
                o7lVar3 = o7lVar13;
            } else {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var110 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function11117 = function7;
                    zyVar2 = ka3Var110;
                    function11 = function11117;
                    int i1111114 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i1111114;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var111 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function11118 = function7;
                    zyVar2 = ka3Var111;
                    function11 = function11118;
                    int i1111115 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i1111115;
                }
                wceVar.x();
                if ((i11 & 57344) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                Function1 function11119 = function11;
                if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | z | ((c2 & 14) == 4);
                objO2 = wceVar.o0();
                if (z3) {
                    vnl vnlVar110 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar110);
                    objO2 = vnlVar110.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar111 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar111);
                    objO2 = vnlVar111.a();
                    wceVar.R0(objO2);
                }
                int i1111116 = i11 & 8078;
                int i1111117 = i11 >> 3;
                int i1111118 = (i1111117 & 234881024) | i1111116 | (i1111117 & 57344) | (458752 & i1111117) | (3670016 & i1111117) | (29360128 & i1111117);
                o7l o7lVar14 = o7lVar2;
                g(dolVar, (unl) objO2, o7lVar14, zyVar2, function9, function13, function11119, function12, wceVar, i1111118);
                function14 = function12;
                function15 = function11119;
                function16 = function13;
                function17 = function9;
                zyVar3 = zyVar2;
                o7lVar3 = o7lVar14;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(dolVar, str, o7lVar3, zyVar3, function17, function16, function15, function14, function5, i, i2);
            }
        }
        i4 = 224256 | i3;
        i7 = i2 & 64;
        if (i7 != 0) {
            if ((1572864 & i) == 0) {
                function6 = function2;
                if (wceVar.j(function6)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    function7 = function3;
                    if (wceVar.j(function7)) {
                    }
                    i4 |= i13;
                } else {
                    function7 = function3;
                }
                i4 |= i13;
            } else {
                function7 = function3;
            }
            if ((i & 100663296) == 0) {
                if ((i2 & 256) == 0) {
                    function8 = function4;
                    if (wceVar.j(function8)) {
                    }
                    i4 |= i14;
                } else {
                    function8 = function4;
                }
                i4 |= i14;
            } else {
                function8 = function4;
            }
            i9 = i4 | 805306368;
            if (wceVar.j(function5)) {
                c2 = 4;
            } else {
                c2 = 2;
            }
            if ((i9 & 306783379) != 306783378) {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var112 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function111110 = function7;
                    zyVar2 = ka3Var112;
                    function11 = function111110;
                    int i1111119 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i1111119;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var113 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function111111 = function7;
                    zyVar2 = ka3Var113;
                    function11 = function111111;
                    int i11111110 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i11111110;
                }
                wceVar.x();
                if ((i11 & 57344) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                Function1 function111112 = function11;
                if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | z | ((c2 & 14) == 4);
                objO2 = wceVar.o0();
                if (z3) {
                    vnl vnlVar112 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar112);
                    objO2 = vnlVar112.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar113 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar113);
                    objO2 = vnlVar113.a();
                    wceVar.R0(objO2);
                }
                int i11111111 = i11 & 8078;
                int i11111112 = i11 >> 3;
                int i11111113 = (i11111112 & 234881024) | i11111111 | (i11111112 & 57344) | (458752 & i11111112) | (3670016 & i11111112) | (29360128 & i11111112);
                o7l o7lVar15 = o7lVar2;
                g(dolVar, (unl) objO2, o7lVar15, zyVar2, function9, function13, function111112, function12, wceVar, i11111113);
                function14 = function12;
                function15 = function111112;
                function16 = function13;
                function17 = function9;
                zyVar3 = zyVar2;
                o7lVar3 = o7lVar15;
            } else {
                wceVar.y0();
                i10 = i & 1;
                pk5Var = qk5.a;
                if (i10 != 0) {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var114 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function111113 = function7;
                    zyVar2 = ka3Var114;
                    function11 = function111113;
                    int i11111114 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i11111114;
                } else {
                    if (i12 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    ka3 ka3Var115 = jy9.c;
                    if (i5 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new t9l((byte) 21);
                            wceVar.R0(objO1);
                        }
                        function9 = (Function1) objO1;
                    } else {
                        function9 = function1;
                    }
                    if (i7 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new t9l((byte) 22);
                            wceVar.R0(objO0);
                        }
                        function10 = (Function1) objO0;
                    } else {
                        function10 = function6;
                    }
                    if ((i2 & 128) != 0) {
                        i9 &= -29360129;
                        function7 = function9;
                    }
                    if ((i2 & 256) != 0) {
                        i9 &= -234881025;
                        function8 = function10;
                    }
                    Function1 function111114 = function7;
                    zyVar2 = ka3Var115;
                    function11 = function111114;
                    int i11111115 = i9;
                    function12 = function8;
                    function13 = function10;
                    i11 = i11111115;
                }
                wceVar.x();
                if ((i11 & 57344) == 16384) {
                    z = true;
                } else {
                    z = false;
                }
                Function1 function111115 = function11;
                if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | z | ((c2 & 14) == 4);
                objO2 = wceVar.o0();
                if (z3) {
                    vnl vnlVar114 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar114);
                    objO2 = vnlVar114.a();
                    wceVar.R0(objO2);
                } else {
                    vnl vnlVar115 = new vnl(dolVar.b.n(), str, (String) null);
                    function5.invoke(vnlVar115);
                    objO2 = vnlVar115.a();
                    wceVar.R0(objO2);
                }
                int i11111116 = i11 & 8078;
                int i11111117 = i11 >> 3;
                int i11111118 = (i11111117 & 234881024) | i11111116 | (i11111117 & 57344) | (458752 & i11111117) | (3670016 & i11111117) | (29360128 & i11111117);
                o7l o7lVar16 = o7lVar2;
                g(dolVar, (unl) objO2, o7lVar16, zyVar2, function9, function13, function111115, function12, wceVar, i11111118);
                function14 = function12;
                function15 = function111115;
                function16 = function13;
                function17 = function9;
                zyVar3 = zyVar2;
                o7lVar3 = o7lVar16;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uc9(dolVar, str, o7lVar3, zyVar3, function17, function16, function15, function14, function5, i, i2);
            }
        }
        i4 |= 1572864;
        function6 = function2;
        if ((i & 12582912) == 0) {
            if ((i2 & 128) == 0) {
                function7 = function3;
                if (wceVar.j(function7)) {
                }
                i4 |= i13;
            } else {
                function7 = function3;
            }
            i4 |= i13;
        } else {
            function7 = function3;
        }
        if ((i & 100663296) == 0) {
            if ((i2 & 256) == 0) {
                function8 = function4;
                if (wceVar.j(function8)) {
                }
                i4 |= i14;
            } else {
                function8 = function4;
            }
            i4 |= i14;
        } else {
            function8 = function4;
        }
        i9 = i4 | 805306368;
        if (wceVar.j(function5)) {
            c2 = 4;
        } else {
            c2 = 2;
        }
        if ((i9 & 306783379) != 306783378) {
            wceVar.y0();
            i10 = i & 1;
            pk5Var = qk5.a;
            if (i10 != 0) {
                if (i12 != 0) {
                    o7lVar2 = l7l.b;
                }
                ka3 ka3Var116 = jy9.c;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new t9l((byte) 21);
                        wceVar.R0(objO1);
                    }
                    function9 = (Function1) objO1;
                } else {
                    function9 = function1;
                }
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new t9l((byte) 22);
                        wceVar.R0(objO0);
                    }
                    function10 = (Function1) objO0;
                } else {
                    function10 = function6;
                }
                if ((i2 & 128) != 0) {
                    i9 &= -29360129;
                    function7 = function9;
                }
                if ((i2 & 256) != 0) {
                    i9 &= -234881025;
                    function8 = function10;
                }
                Function1 function111116 = function7;
                zyVar2 = ka3Var116;
                function11 = function111116;
                int i11111119 = i9;
                function12 = function8;
                function13 = function10;
                i11 = i11111119;
            } else {
                if (i12 != 0) {
                    o7lVar2 = l7l.b;
                }
                ka3 ka3Var117 = jy9.c;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new t9l((byte) 21);
                        wceVar.R0(objO1);
                    }
                    function9 = (Function1) objO1;
                } else {
                    function9 = function1;
                }
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new t9l((byte) 22);
                        wceVar.R0(objO0);
                    }
                    function10 = (Function1) objO0;
                } else {
                    function10 = function6;
                }
                if ((i2 & 128) != 0) {
                    i9 &= -29360129;
                    function7 = function9;
                }
                if ((i2 & 256) != 0) {
                    i9 &= -234881025;
                    function8 = function10;
                }
                Function1 function111117 = function7;
                zyVar2 = ka3Var117;
                function11 = function111117;
                int i111111110 = i9;
                function12 = function8;
                function13 = function10;
                i11 = i111111110;
            }
            wceVar.x();
            if ((i11 & 57344) == 16384) {
                z = true;
            } else {
                z = false;
            }
            Function1 function111118 = function11;
            if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | z | ((c2 & 14) == 4);
            objO2 = wceVar.o0();
            if (z3) {
                vnl vnlVar116 = new vnl(dolVar.b.n(), str, (String) null);
                function5.invoke(vnlVar116);
                objO2 = vnlVar116.a();
                wceVar.R0(objO2);
            } else {
                vnl vnlVar117 = new vnl(dolVar.b.n(), str, (String) null);
                function5.invoke(vnlVar117);
                objO2 = vnlVar117.a();
                wceVar.R0(objO2);
            }
            int i111111111 = i11 & 8078;
            int i111111112 = i11 >> 3;
            int i111111113 = (i111111112 & 234881024) | i111111111 | (i111111112 & 57344) | (458752 & i111111112) | (3670016 & i111111112) | (29360128 & i111111112);
            o7l o7lVar17 = o7lVar2;
            g(dolVar, (unl) objO2, o7lVar17, zyVar2, function9, function13, function111118, function12, wceVar, i111111113);
            function14 = function12;
            function15 = function111118;
            function16 = function13;
            function17 = function9;
            zyVar3 = zyVar2;
            o7lVar3 = o7lVar17;
        } else {
            wceVar.y0();
            i10 = i & 1;
            pk5Var = qk5.a;
            if (i10 != 0) {
                if (i12 != 0) {
                    o7lVar2 = l7l.b;
                }
                ka3 ka3Var118 = jy9.c;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new t9l((byte) 21);
                        wceVar.R0(objO1);
                    }
                    function9 = (Function1) objO1;
                } else {
                    function9 = function1;
                }
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new t9l((byte) 22);
                        wceVar.R0(objO0);
                    }
                    function10 = (Function1) objO0;
                } else {
                    function10 = function6;
                }
                if ((i2 & 128) != 0) {
                    i9 &= -29360129;
                    function7 = function9;
                }
                if ((i2 & 256) != 0) {
                    i9 &= -234881025;
                    function8 = function10;
                }
                Function1 function111119 = function7;
                zyVar2 = ka3Var118;
                function11 = function111119;
                int i111111114 = i9;
                function12 = function8;
                function13 = function10;
                i11 = i111111114;
            } else {
                if (i12 != 0) {
                    o7lVar2 = l7l.b;
                }
                ka3 ka3Var119 = jy9.c;
                if (i5 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new t9l((byte) 21);
                        wceVar.R0(objO1);
                    }
                    function9 = (Function1) objO1;
                } else {
                    function9 = function1;
                }
                if (i7 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new t9l((byte) 22);
                        wceVar.R0(objO0);
                    }
                    function10 = (Function1) objO0;
                } else {
                    function10 = function6;
                }
                if ((i2 & 128) != 0) {
                    i9 &= -29360129;
                    function7 = function9;
                }
                if ((i2 & 256) != 0) {
                    i9 &= -234881025;
                    function8 = function10;
                }
                Function1 function1111110 = function7;
                zyVar2 = ka3Var119;
                function11 = function1111110;
                int i111111115 = i9;
                function12 = function8;
                function13 = function10;
                i11 = i111111115;
            }
            wceVar.x();
            if ((i11 & 57344) == 16384) {
                z = true;
            } else {
                z = false;
            }
            Function1 function1111111 = function11;
            if ((i11 & SyslogConstants.LOG_ALERT) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | z | ((c2 & 14) == 4);
            objO2 = wceVar.o0();
            if (z3) {
                vnl vnlVar118 = new vnl(dolVar.b.n(), str, (String) null);
                function5.invoke(vnlVar118);
                objO2 = vnlVar118.a();
                wceVar.R0(objO2);
            } else {
                vnl vnlVar119 = new vnl(dolVar.b.n(), str, (String) null);
                function5.invoke(vnlVar119);
                objO2 = vnlVar119.a();
                wceVar.R0(objO2);
            }
            int i111111116 = i11 & 8078;
            int i111111117 = i11 >> 3;
            int i111111118 = (i111111117 & 234881024) | i111111116 | (i111111117 & 57344) | (458752 & i111111117) | (3670016 & i111111117) | (29360128 & i111111117);
            o7l o7lVar18 = o7lVar2;
            g(dolVar, (unl) objO2, o7lVar18, zyVar2, function9, function13, function1111111, function12, wceVar, i111111118);
            function14 = function12;
            function15 = function1111111;
            function16 = function13;
            function17 = function9;
            zyVar3 = zyVar2;
            o7lVar3 = o7lVar18;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uc9(dolVar, str, o7lVar3, zyVar3, function17, function16, function15, function14, function5, i, i2);
        }
    }

    public static final int i0(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static o7l j(o7l o7lVar, d21 d21Var, lbo lboVar, boolean z, boolean z2, int i) {
        boolean z3 = (i & 8) != 0 ? false : z2;
        return or9.a(o7lVar, d21Var.f, lboVar, z, null, ((nqw) d21Var.k).getValue() != null, null, new z01(d21Var, null), z3, 32);
    }

    public static final o7l j0(o7l o7lVar, g430 g430Var) {
        return o7lVar.d(new eog(g430Var));
    }

    public static final Object k(d21 d21Var, Object obj, float f2, yk6 yk6Var) {
        Object objB = d21Var.b(obj, fil.Default, new a11(d21Var, f2, null), yk6Var);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }

    public static final void l(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(CallerData.NA);
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    public static final Object m(xd5 xd5Var, Continuation continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        xd5Var.i(new swf((Object) d74Var, (byte) 16));
        Object objO = d74Var.o();
        return objO == vo6.COROUTINE_SUSPENDED ? objO : Unit.a;
    }

    public static final Object n(lgw lgwVar, Continuation continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        ((ddw) lgwVar).j(new ymg((Object) d74Var, (byte) 19));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static Object o(njn njnVar, k6l k6lVar, Continuation continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        xs3 xs3Var = new xs3();
        xs3Var.e = d74Var;
        xs3Var.f = k6lVar;
        njnVar.b(xs3Var);
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object p(qmk qmkVar, yk6 yk6Var) {
        reu reuVar;
        if (yk6Var instanceof reu) {
            reuVar = (reu) yk6Var;
            int i = reuVar.i;
            if ((i & Level.ALL_INT) != 0) {
                reuVar.i = i - Level.ALL_INT;
            } else {
                reuVar = new reu(yk6Var);
            }
        } else {
            reuVar = new reu(yk6Var);
        }
        Object objQ = reuVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = reuVar.i;
        if (i2 == 0) {
            hzg.W(objQ);
            reuVar.i = 1;
            objQ = q(qmkVar, reuVar);
            if (objQ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objQ);
        }
        if (objQ != null) {
            return objQ;
        }
        ea20.f();
        return null;
    }

    public static final Object q(qmk qmkVar, yk6 yk6Var) {
        d74 d74Var = new d74(1, ozg.b(yk6Var));
        d74Var.q();
        qmkVar.c(new ilh(d74Var, (byte) 2));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static ycd r(ycd ycdVar, int i) {
        im3 im3Var = im3.SUSPEND;
        if (i < 0 && i != -2 && i != -1) {
            wg3.l(fbu.f(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            im3Var = im3.DROP_OLDEST;
            i = 0;
        }
        int i2 = i;
        im3 im3Var2 = im3Var;
        return ycdVar instanceof r5e ? r5e.d((r5e) ycdVar, null, i2, im3Var2, 1) : new kh4(ycdVar, null, i2, im3Var2, 2);
    }

    public static synchronized long s(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(ggz.ACTIVITY)).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static void t(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e2) {
                Log.e("FirebaseCrashlytics", str, e2);
            }
        }
    }

    public static void u(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static final double v(int i, int i2, int i3, int i4, xtu xtuVar) {
        double d2 = ((double) i3) / ((double) i);
        double d3 = ((double) i4) / ((double) i2);
        int i5 = uh8.a[xtuVar.ordinal()];
        if (i5 == 1) {
            return Math.max(d2, d3);
        }
        if (i5 == 2) {
            return Math.min(d2, d3);
        }
        k530.a();
        return 0.0d;
    }

    public static final List w(List list, boolean z, Object obj) {
        list.getClass();
        return z ? CollectionsKt.t0(list, obj) : list;
    }

    public static final o7l x(o7l o7lVar, ab1 ab1Var) {
        return o7lVar.d(new ib10(ab1Var));
    }

    public static ue1 y(ue1 ue1Var, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f2 = ((Number) ((nqw) ue1Var.c).getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f3 = ((we1) ue1Var.d).a;
        }
        return new ue1(ue1Var.b, Float.valueOf(f2), new we1(f3), ue1Var.e, ue1Var.f, ue1Var.g);
    }

    public static g7 z(Fragment fragment, ceh cehVar, Function0 function0, Function0 function1) {
        return new g7(cehVar, function0, function1, new v91(fragment, (byte) 8));
    }

    public abstract zis J();
}
