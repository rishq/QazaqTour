package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u8o {
    public static final gh5 b = new gh5(false, -95765004, new if4(14));
    public static final gh5 c = new gh5(false, 94189013, new if4(15));
    public static final gh5 d = new gh5(false, 352815246, new if4(16));
    public static final gh5 e = new gh5(false, 520532024, new xx4((byte) 20));
    public static final gh5 f = new gh5(false, -935881031, new xx4((byte) 21));
    public static final gh5 g = new gh5(false, 1336091981, new if4(17));
    public static final gh5 h = new gh5(false, 1512420238, new if4(18));
    public static final gh5 i = new gh5(false, 1688748495, new if4(19));
    public static final gh5 j = new gh5(false, -1373662233, new if4(20));
    public static final gh5 k = new gh5(false, 693168287, new if4(21));
    public static final gh5 l = new gh5(false, 1869832113, new xh5(1));
    public static final gh5 m = new gh5(false, -554857830, new xh5(2));
    public static final gh5 n = new gh5(false, -1367887647, new hi5(0));
    public static final gh5 o = new gh5(false, -278057303, new hi5(1));
    public static final gh5 p = new gh5(false, -1064055193, new hi5(2));
    public static final gh5 q = new gh5(false, 1926464466, new gi5(29));
    public static final gh5 r = new gh5(false, -1221410531, new qi5((byte) 0));
    public static final Object s = new Object();
    public static final byx t;
    public static final i650 u;
    public static boolean v;
    public final /* synthetic */ byte a = 27;

    static {
        byte b2 = 8;
        t = new byx(b2);
        u = new i650(b2);
    }

    public static final void A(Throwable th) {
        HashMap map;
        bhc bhcVar;
        if (!v || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        stackTrace.getClass();
        for (StackTraceElement stackTraceElement : stackTrace) {
            ehc ehcVar = ehc.a;
            String className = stackTraceElement.getClassName();
            className.getClass();
            synchronized (ehc.a) {
                map = ehc.b;
                if (map.isEmpty()) {
                    map.put(bhc.AAM, new String[]{"com.facebook.appevents.aam."});
                    map.put(bhc.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
                    map.put(bhc.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
                    map.put(bhc.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
                    map.put(bhc.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
                    map.put(bhc.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
                    map.put(bhc.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
                    map.put(bhc.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
                    map.put(bhc.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
                    map.put(bhc.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
                    map.put(bhc.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
                    map.put(bhc.IapLogging, new String[]{"com.facebook.appevents.iap."});
                    map.put(bhc.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
                }
            }
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    bhcVar = bhc.Unknown;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                bhcVar = (bhc) entry.getKey();
                String[] strArr = (String[]) entry.getValue();
                int length = strArr.length;
                int i2 = 0;
                while (i2 < length) {
                    String str = strArr[i2];
                    i2++;
                    if (c.t(className, str, false)) {
                        break;
                    }
                }
            }
            if (bhcVar != bhc.Unknown) {
                ehc ehcVar2 = ehc.a;
                bhcVar.getClass();
                y8c.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString(bhcVar.toKey(), "15.0.2").apply();
                hashSet.add(bhcVar.toString());
            }
        }
        y8c y8cVar = y8c.a;
        if (!s620.b() || hashSet.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray((Collection) hashSet);
        jtg jtgVar = new jtg();
        jtgVar.b = htg.Analysis;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        jtgVar.g = lValueOf;
        jtgVar.c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer("analysis_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        string.getClass();
        jtgVar.a = string;
        jtgVar.b();
    }

    public static int B(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < 6; i3++) {
            int iCeil = (int) Math.ceil(fArr[i3]);
            iArr[i3] = iCeil;
            if (i2 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i2 = iCeil;
            }
            if (i2 == iCeil) {
                bArr[i3] = (byte) (bArr[i3] + 1);
            }
        }
        return i2;
    }

    public static final float C(int i2) {
        return i2;
    }

    public static final float D(Float f2) {
        return f2.floatValue();
    }

    public static y9a E() {
        return y9a.b;
    }

    public static void F(char c2) {
        String hexString = Integer.toHexString(c2);
        throw new IllegalArgumentException("Illegal character: " + c2 + " (0x" + "0000".substring(0, 4 - hexString.length()).concat(hexString) + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public static boolean G(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    public static boolean H(char c2) {
        return c2 >= 128 && c2 <= 255;
    }

    public static boolean I(char c2) {
        if (c2 == '\r' || c2 == '*' || c2 == '>' || c2 == ' ') {
            return true;
        }
        if (c2 < '0' || c2 > '9') {
            return c2 >= 'A' && c2 <= 'Z';
        }
        return true;
    }

    public static boolean J(AccessibilityManager accessibilityManager) {
        if (Build.VERSION.SDK_INT >= 34) {
            return n7.n(accessibilityManager);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0196  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x012a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0155  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Code duplicated, block: B:87:0x016c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177 A[LOOP:1: B:88:0x0175->B:89:0x0177, LOOP_END] */
    public static int K(int i2, int i3, CharSequence charSequence) {
        float[] fArr;
        int i4;
        int[] iArr;
        byte[] bArr;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        int i9;
        if (i2 >= charSequence.length()) {
            return i3;
        }
        float f2 = 2.0f;
        int i10 = 5;
        float f3 = 1.0f;
        int i11 = 2;
        if (i3 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i3] = 0.0f;
        }
        int i12 = 0;
        while (true) {
            int i13 = i2 + i12;
            if (i13 == charSequence.length()) {
                byte[] bArr2 = new byte[6];
                int[] iArr2 = new int[6];
                int iB = B(fArr, iArr2, bArr2);
                int i14 = 0;
                for (int i15 = 0; i15 < 6; i15++) {
                    i14 += bArr2[i15];
                }
                if (iArr2[0] == iB) {
                    break;
                }
                if (i14 == 1 && bArr2[i10] > 0) {
                    return i10;
                }
                if (i14 != 1 || bArr2[4] <= 0) {
                    if (i14 != 1 || bArr2[i11] <= 0) {
                        return (i14 != 1 || bArr2[3] <= 0) ? 1 : 3;
                    }
                    return i11;
                }
                return 4;
            }
            char cCharAt = charSequence.charAt(i13);
            i12++;
            if (G(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (H(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f2;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + f3;
            }
            int i16 = i10;
            float f4 = f3;
            if (cCharAt == ' ' || (cCharAt >= '0' && cCharAt <= '9')) {
                i4 = i11;
            } else {
                i4 = i11;
                if (cCharAt < 'A' || cCharAt > 'Z') {
                    if (H(cCharAt)) {
                        fArr[1] = fArr[1] + 2.6666667f;
                    } else {
                        fArr[1] = fArr[1] + 1.3333334f;
                    }
                }
                if (cCharAt != ' ' || ((cCharAt >= '0' && cCharAt <= '9') || (cCharAt >= 'a' && cCharAt <= 'z'))) {
                    fArr[i4] = fArr[i4] + 0.6666667f;
                } else if (H(cCharAt)) {
                    fArr[i4] = fArr[i4] + 2.6666667f;
                } else {
                    fArr[i4] = fArr[i4] + 1.3333334f;
                }
                if (I(cCharAt)) {
                    fArr[3] = fArr[3] + 0.6666667f;
                } else if (H(cCharAt)) {
                    fArr[3] = fArr[3] + 4.3333335f;
                } else {
                    fArr[3] = fArr[3] + 3.3333333f;
                }
                if (cCharAt < ' ' && cCharAt <= '^') {
                    fArr[4] = fArr[4] + 0.75f;
                } else if (H(cCharAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
                fArr[i16] = fArr[i16] + f4;
                if (i12 >= 4) {
                    iArr = new int[6];
                    bArr = new byte[6];
                    B(fArr, iArr, bArr);
                    i6 = 0;
                    for (i5 = 0; i5 < 6; i5++) {
                        i6 += bArr[i5];
                    }
                    i7 = iArr[0];
                    i8 = iArr[i16];
                    if (i7 >= i8 && i7 < iArr[1] && i7 < iArr[i4] && i7 < iArr[3] && i7 < iArr[4]) {
                        break;
                    }
                    if (i8 >= i7) {
                        return i16;
                    }
                    b2 = bArr[1];
                    b3 = bArr[i4];
                    b4 = bArr[3];
                    b5 = bArr[4];
                    if (b2 + b3 + b4 + b5 == 0) {
                        return i16;
                    }
                    if (i6 != 1 && b5 > 0) {
                        return 4;
                    }
                    if (i6 != 1 && b3 > 0) {
                        return i4;
                    }
                    if (i6 == 1 || b4 <= 0) {
                        int i17 = iArr[1];
                        i9 = i17 + 1;
                        if (i9 < i7 && i9 < i8 && i9 < iArr[4] && i9 < iArr[i4]) {
                            int i18 = iArr[3];
                            if (i17 >= i18) {
                                if (i17 == i18) {
                                    for (int i19 = i2 + i12 + 1; i19 < charSequence.length(); i19++) {
                                        char cCharAt2 = charSequence.charAt(i19);
                                        if (cCharAt2 == '\r' || cCharAt2 == '*' || cCharAt2 == '>') {
                                            return 3;
                                        }
                                        if (!I(cCharAt2)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i10 = i16;
                f3 = f4;
                i11 = i4;
                f2 = 2.0f;
            }
            fArr[1] = fArr[1] + 0.6666667f;
            if (cCharAt != ' ') {
                fArr[i4] = fArr[i4] + 0.6666667f;
            } else {
                fArr[i4] = fArr[i4] + 0.6666667f;
            }
            if (I(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (H(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (cCharAt < ' ') {
                if (H(cCharAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
            } else if (H(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            fArr[i16] = fArr[i16] + f4;
            if (i12 >= 4) {
                iArr = new int[6];
                bArr = new byte[6];
                B(fArr, iArr, bArr);
                i6 = 0;
                while (i5 < 6) {
                    i6 += bArr[i5];
                }
                i7 = iArr[0];
                i8 = iArr[i16];
                if (i7 >= i8) {
                }
                if (i8 >= i7) {
                    return i16;
                }
                b2 = bArr[1];
                b3 = bArr[i4];
                b4 = bArr[3];
                b5 = bArr[4];
                if (b2 + b3 + b4 + b5 == 0) {
                    return i16;
                }
                if (i6 != 1) {
                }
                if (i6 != 1) {
                }
                if (i6 == 1) {
                }
                int i110 = iArr[1];
                i9 = i110 + 1;
                if (i9 < i7) {
                    continue;
                }
            }
            i10 = i16;
            f3 = f4;
            i11 = i4;
            f2 = 2.0f;
        }
        return 0;
    }

    public static final long L(cjg cjgVar, lbo lboVar, bjg bjgVar, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j2;
        long j3 = cjgVar.g;
        if (lboVar != null) {
            int i2 = bjgVar.a;
            if (i2 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
            } else if (i2 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j3 & 4294967295L));
            }
            if (lboVar == lbo.Horizontal) {
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                j2 = jFloatToRawIntBits2 << 32;
            } else {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j2 = jFloatToRawIntBits3 << 32;
            }
            j3 = j2 | (jFloatToRawIntBits & 4294967295L);
        }
        long jH = z1o.h(M(cjgVar, lboVar, bjgVar), j3);
        if (z || !cjgVar.i) {
            return jH;
        }
        return 0L;
    }

    public static final long M(cjg cjgVar, lbo lboVar, bjg bjgVar) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j2;
        if (lboVar == null) {
            return cjgVar.c;
        }
        int i2 = bjgVar.a;
        if (i2 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (cjgVar.c >> 32));
        } else {
            if (i2 != 2) {
                return cjgVar.c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (cjgVar.c & 4294967295L));
        }
        if (lboVar == lbo.Horizontal) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j2 = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j2 = jFloatToRawIntBits3 << 32;
        }
        return j2 | (4294967295L & jFloatToRawIntBits);
    }

    public static final fkh N(Collection collection, gkh gkhVar) {
        Iterator it = collection.iterator();
        fkh fkhVar = null;
        while (it.hasNext()) {
            fkh fkhVar2 = (fkh) it.next();
            if (Intrinsics.f(fkhVar2.getType(), gkhVar)) {
                if (fkhVar != null) {
                    qfu.h(gkhVar, "Multiple extensions handle the same extension type: ");
                    return null;
                }
                fkhVar = fkhVar2;
            }
        }
        if (fkhVar != null) {
            return fkhVar;
        }
        qfu.h(gkhVar, "No extensions handle the extension type: ");
        return null;
    }

    public static final List O(ArrayList arrayList) {
        List listJ = iz4.j("hiking", "mountain-biking", "trail-running", "running", "backpacking", "walking", "road-biking", "off-road-driving", "camping", "birding", "horseback-riding", "nature-trips", "fishing", "snowshoeing", "scenic-driving", "rock-climbing", "paddle-sports", "cross-country-skiing", "skiing", "surfing");
        ArrayList arrayList2 = new ArrayList(jz4.q(10, listJ));
        byte b2 = 0;
        int i2 = 0;
        for (Object obj : listJ) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            arrayList2.add(new Pair((String) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        return CollectionsKt.B0(arrayList, new qa2(sjk.l(arrayList2), b2));
    }

    public static final ah0 P(iy5 iy5Var) {
        iy5Var.getClass();
        int i2 = jy5.a[iy5Var.ordinal()];
        if (i2 == 1) {
            return ah0.Garmin;
        }
        if (i2 == 2) {
            return ah0.Coros;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x02ca A[PHI: r2
  0x02ca: PHI (r2v12 zi00) = (r2v10 zi00), (r2v14 zi00), (r2v15 zi00), (r2v18 zi00) binds: [B:98:0x02ea, B:95:0x02e1, B:92:0x02d8, B:87:0x02c8] A[DONT_GENERATE, DONT_INLINE]] */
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
    public static final void a(Function0 function0, Function2 function2, zi00 zi00Var, rk5 rk5Var, int i2) {
        Function2 function3;
        List list;
        Object objD0;
        Object objC0;
        tfg tfgVarC0;
        x8g x8gVar;
        Object pair;
        uhl uhlVar;
        uhl uhlVar2;
        boolean z;
        int i3;
        pk5 pk5Var;
        uhl uhlVar3;
        ag9 ag9Var;
        ag9 ag9Var2;
        Integer num;
        zi00 zi00Var2 = zi00Var;
        vlf vlfVar = vlf.t;
        vlf vlfVar2 = vlf.u;
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1923360992);
        int i4 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16) | (wceVar.j(zi00Var2) ? 256 : 128);
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            List listJ = iz4.j(b600.f, d600.f, c600.f, e600.f);
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.d(Integer.valueOf((zi00Var2 == null || (ag9Var2 = zi00Var2.a) == null || (num = ag9Var2.a) == null) ? 0 : num.intValue()), vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar4 = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var2) {
                objO1 = b.d((zi00Var2 == null || (ag9Var = zi00Var2.a) == null) ? null : ag9Var.b, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar5 = (uhl) objO1;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.G;
            float f3 = y29.E;
            o7l o7lVarI0 = ut3.I0(o7lVarE, f3, f2, f3, f2);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI0, py8.d.d(wceVar), bb20.k);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            x2j.y(function0, null, wceVar, (i4 & 14) | 48);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            uhl uhlVar6 = uhlVar4;
            pk5 pk5Var3 = pk5Var2;
            x8g x8gVar2 = null;
            vlfVar2.y(jwo.g(l7lVar, f2, wceVar, R.string.trail_difficulty_button_add_your_rating_title), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f2, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            wce wceVar2 = wceVar;
            o7l o7lVarE3 = jwo.e(l7lVar, f2, wceVar2, l7lVar, 1.0f);
            long jD = l29.d.d(wceVar2);
            float f4 = y29.l;
            o7l o7lVarF0 = ut3.F0(uq50.m(o7lVarE3, 1.0f, jD, pwt.b(f4)), f4);
            x05 x05VarA3 = v05.a(g42Var, ia3Var, wceVar2, 0);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarF0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA3, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            wceVar2.F0(1562402862);
            Iterator it = listJ.iterator();
            int i5 = 0;
            while (true) {
                byte b2 = 5;
                if (!it.hasNext()) {
                    uhl uhlVar7 = uhlVar6;
                    pk5 pk5Var4 = pk5Var3;
                    wceVar2.w(false);
                    wceVar2.w(true);
                    e78.d(wceVar2, phw.g(l7lVar, y29.H));
                    boolean zF = wceVar2.f(((Number) uhlVar7.getValue()).intValue());
                    Object objO2 = wceVar2.o0();
                    if (zF || objO2 == pk5Var4) {
                        int iIntValue = ((Number) uhlVar7.getValue()).intValue();
                        if (iIntValue == 1) {
                            zi00Var2 = zi00Var;
                            if (zi00Var2 != null) {
                                list = zi00Var2.b.a;
                            } else {
                                list = null;
                            }
                        } else if (iIntValue == 3) {
                            zi00Var2 = zi00Var;
                            if (zi00Var2 != null) {
                                list = zi00Var2.b.b;
                            } else {
                                list = null;
                            }
                        } else if (iIntValue == 5) {
                            zi00Var2 = zi00Var;
                            if (zi00Var2 != null) {
                                list = zi00Var2.b.c;
                            } else {
                                list = null;
                            }
                        } else if (iIntValue == 7 && zi00Var != null) {
                            zi00Var2 = zi00Var;
                            list = zi00Var2.b.d;
                        } else {
                            zi00Var2 = zi00Var;
                            list = null;
                        }
                        objD0 = list != null ? isg.d0(list) : null;
                        wceVar2.R0(objD0);
                    } else {
                        objD0 = objO2;
                        zi00Var2 = zi00Var;
                    }
                    bgg bggVar = (bgg) objD0;
                    boolean zH = wceVar2.h(bggVar);
                    Object objO3 = wceVar2.o0();
                    if (zH || objO3 == pk5Var4) {
                        if (bggVar != null) {
                            ArrayList arrayList = new ArrayList();
                            for (ef9 ef9Var : bggVar.b) {
                                String str = ef9Var.b;
                                if (str != null) {
                                    x8gVar = x8gVar2;
                                    pair = new Pair(new jl4(str, x8gVar), ef9Var.a);
                                } else {
                                    x8gVar = x8gVar2;
                                    pair = x8gVar;
                                }
                                if (pair != null) {
                                    arrayList.add(pair);
                                }
                                x8gVar2 = x8gVar;
                            }
                            objC0 = x8gVar2;
                            tfgVarC0 = isg.c0(arrayList);
                        } else {
                            objC0 = null;
                            tfgVarC0 = null;
                        }
                        wceVar2.R0(tfgVarC0);
                        objO3 = tfgVarC0;
                    } else {
                        objC0 = null;
                    }
                    tfg tfgVar = (tfg) objO3;
                    boolean zH2 = wceVar2.h(tfgVar);
                    Object objO4 = wceVar2.o0();
                    if (zH2 || objO4 == pk5Var4) {
                        if (tfgVar != null) {
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar));
                            Iterator it2 = tfgVar.b.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((jl4) ((Pair) it2.next()).b);
                            }
                            objC0 = isg.c0(arrayList2);
                        }
                        wceVar2.R0(objC0);
                        objO4 = objC0;
                    }
                    tfg tfgVar2 = (tfg) objO4;
                    if (tfgVar2 == null || tfgVar2.b.isEmpty() || tfgVar == null) {
                        uhlVar = uhlVar7;
                        uhlVar2 = uhlVar5;
                        z = false;
                        wceVar2.F0(-462352882);
                        wceVar2.w(false);
                    } else {
                        cpy cpyVarH = yjx.h(-463313882, R.string.trail_difficulty_rating_tell_us_why_title, wceVar2);
                        viy viyVar = viy.Size200;
                        mx8 mx8Var2 = zfx.a;
                        uhlVar = uhlVar7;
                        vlfVar2.J(cpyVarH, null, null, l29.d, viyVar, 0, 0, null, null, null, wceVar2, 24576, 998);
                        wceVar2 = wceVar2;
                        e78.d(wceVar2, phw.g(l7lVar, y29.E));
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : tfgVar.b) {
                            Pair pair2 = (Pair) obj;
                            List list2 = (List) uhlVar5.getValue();
                            if (list2 != null && list2.contains(pair2.c)) {
                                arrayList3.add(obj);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add((jl4) ((Pair) it3.next()).b);
                        }
                        Set setQ0 = CollectionsKt.Q0(arrayList4);
                        boolean zH3 = wceVar2.h(tfgVar);
                        Object objO5 = wceVar2.o0();
                        pk5Var4 = pk5Var4;
                        if (zH3 || objO5 == pk5Var4) {
                            uhlVar2 = uhlVar5;
                            objO5 = new o1(uhlVar2, tfgVar, (byte) 4);
                            wceVar2.R0(objO5);
                        } else {
                            uhlVar2 = uhlVar5;
                        }
                        z = false;
                        s(tfgVar2, setQ0, (Function1) objO5, wceVar2, 0);
                        wceVar2.w(false);
                    }
                    o7l o7lVarC = phw.c(phw.e(l7lVar, 1.0f), 1.0f);
                    mok mokVarC = rj3.c(jy9.c, z);
                    int iHashCode4 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP4 = wceVar2.p();
                    o7l o7lVarF4 = e78.F(wceVar2, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP4, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF4, ik5.d);
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarJ0 = ut3.J0(o41.O(fk3.a.a(phw.e(l7lVar, 1.0f), jy9.j)), 0.0f, 0.0f, 0.0f, y29.D, 7);
                    bpy bpyVar = new bpy(R.string.button_submit);
                    boolean z2 = bggVar != null;
                    bpy bpyVar2 = new bpy(R.string.button_submit);
                    boolean z3 = (i4 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO6 = wceVar2.o0();
                    if (z3 || objO6 == pk5Var4) {
                        function3 = function2;
                        objO6 = new mu(function3, uhlVar, uhlVar2, (byte) 0);
                        wceVar2.R0(objO6);
                    } else {
                        function3 = function2;
                    }
                    wce wceVar3 = wceVar2;
                    jy9Var.E(bpyVar, bpyVar2, (Function0) objO6, o7lVarJ0, null, z2, false, null, null, 0, 0, wceVar3, 0, 4048);
                    wceVar = wceVar3;
                    jwo.r(wceVar, true, true, true);
                    break;
                }
                Object next = it.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    iz4.p();
                    throw null;
                }
                f600 f600Var = (f600) next;
                if (i5 > 0) {
                    jwo.q(wceVar2, -1539452942, l7lVar, 1.0f, wceVar2);
                    i3 = 0;
                    wceVar2.w(false);
                } else {
                    i3 = 0;
                    wceVar2.F0(-1539368374);
                    wceVar2.w(false);
                }
                String strC = f600Var.b.c(wceVar2, i3);
                boolean z4 = ((Number) uhlVar6.getValue()).intValue() == f600Var.a;
                boolean zJ = wceVar2.j(f600Var);
                Object objO7 = wceVar2.o0();
                if (zJ) {
                    pk5Var = pk5Var3;
                } else {
                    pk5Var = pk5Var3;
                    if (objO7 != pk5Var) {
                        uhlVar3 = uhlVar6;
                    }
                    g(strC, z4, (Function0) objO7, wceVar2, 0);
                    i5 = i6;
                    pk5Var3 = pk5Var;
                    uhlVar6 = uhlVar3;
                }
                uhlVar3 = uhlVar6;
                objO7 = new pb(uhlVar3, f600Var, b2);
                wceVar2.R0(objO7);
                g(strC, z4, (Function0) objO7, wceVar2, 0);
                i5 = i6;
                pk5Var3 = pk5Var;
                uhlVar6 = uhlVar3;
            }
        } else {
            function3 = function2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me(function0, function3, zi00Var2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:111:0x0234  */
    /* JADX WARN: Code duplicated, block: B:112:0x0238  */
    /* JADX WARN: Code duplicated, block: B:114:0x025b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0265  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00de  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x012b  */
    /* JADX WARN: Code duplicated, block: B:80:0x013f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0164  */
    /* JADX WARN: Code duplicated, block: B:84:0x0166  */
    /* JADX WARN: Code duplicated, block: B:87:0x016b  */
    /* JADX WARN: Code duplicated, block: B:88:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0177  */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    public static final void b(Function0 function0, o7l o7lVar, long j2, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        long j3;
        byte b2;
        boolean z;
        long j4;
        f6s f6sVarE;
        long j5;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        Object objO1;
        fqw fqwVar;
        Object objO2;
        fqw fqwVar2;
        Object objO3;
        uhl uhlVar2;
        Object objO4;
        uhl uhlVar3;
        Object objO5;
        hb1 hb1Var;
        Object objO6;
        j210 j210Var;
        boolean z2;
        boolean z3;
        Object objO7;
        int i5;
        hb1 hb1Var2;
        boolean z4;
        boolean z5;
        boolean z6;
        Object wc1Var;
        long j6;
        uhl uhlVar4;
        Object objO8;
        Object objO9;
        boolean zJ;
        Object objO10;
        vuh vuhVar;
        int i6;
        vlf vlfVar = vlf.t;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1515254938);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.g(800L) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                j3 = j2;
                i4 |= wceVar.g(j3) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (wceVar.j(gh5Var)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            b2 = 0;
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i7 != 0) {
                    j3 = -1;
                }
                j5 = j3;
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(Boolean.FALSE, vlfVar);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.a(Float.NaN);
                    wceVar.R0(objO1);
                }
                fqwVar = (fqw) objO1;
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = b.a(Float.NaN);
                    wceVar.R0(objO2);
                }
                fqwVar2 = (fqw) objO2;
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = b.d(Boolean.FALSE, vlfVar);
                    wceVar.R0(objO3);
                }
                uhlVar2 = (uhl) objO3;
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = b.d(Boolean.FALSE, vlfVar);
                    wceVar.R0(objO4);
                }
                uhlVar3 = (uhl) objO4;
                objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = cn3.a(0.0f);
                    wceVar.R0(objO5);
                }
                hb1Var = (hb1) objO5;
                objO6 = wceVar.o0();
                if (objO6 == pk5Var) {
                    objO6 = uq50.o0(800, 0, yw8.a, 2);
                    wceVar.R0(objO6);
                }
                j210Var = (j210) objO6;
                Boolean bool = (Boolean) uhlVar.getValue();
                bool.getClass();
                Boolean bool2 = (Boolean) uhlVar2.getValue();
                bool2.getClass();
                boolean zJ2 = wceVar.j(hb1Var);
                if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zJ2 | z2;
                objO7 = wceVar.o0();
                if (!z3 || objO7 == pk5Var) {
                    i5 = 2048;
                    objO7 = new vc1(hb1Var, j210Var, function0, uhlVar2, fqwVar, fqwVar2, uhlVar, uhlVar3, null);
                    hb1Var2 = hb1Var;
                    wceVar.R0(objO7);
                } else {
                    hb1Var2 = hb1Var;
                    i5 = 2048;
                }
                isg.m(bool, bool2, (Function2) objO7, wceVar);
                Boolean bool3 = (Boolean) uhlVar2.getValue();
                bool3.getClass();
                if ((i4 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i4 & 7168) == i5) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | z4;
                Object objO11 = wceVar.o0();
                if (!z6 || objO11 == pk5Var) {
                    j6 = j5;
                    wc1Var = new wc1(j6, (Object) uhlVar2, (Object) uhlVar, (Continuation) null, (byte) 0);
                    uhlVar4 = uhlVar2;
                    wceVar.R0(wc1Var);
                } else {
                    wc1Var = objO11;
                    uhlVar4 = uhlVar2;
                    j6 = j5;
                }
                isg.k(wceVar, bool3, (Function2) wc1Var);
                objO8 = wceVar.o0();
                if (objO8 == pk5Var) {
                    objO8 = new rc1(fqwVar2, b2);
                    wceVar.R0(objO8);
                }
                o7l o7lVarF = eo1.F(o7lVar, (Function1) objO8);
                objO9 = wceVar.o0();
                if (objO9 == pk5Var) {
                    objO9 = new z9((byte) 28);
                    wceVar.R0(objO9);
                }
                o7l o7lVarZ = ln1.Z(o7lVarF, (Function1) objO9);
                zJ = wceVar.j(hb1Var2);
                objO10 = wceVar.o0();
                if (zJ || objO10 == pk5Var) {
                    objO10 = new xc1(hb1Var2, fqwVar, uhlVar4, b2);
                    wceVar.R0(objO10);
                }
                mok mokVar = (mok) objO10;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarZ);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar, mokVar, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                mok mokVarC = rj3.c(jy9.c, false);
                int i8 = i4;
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, l7l.b);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                gh5Var.invoke(wceVar, Integer.valueOf((i8 >> 12) & 14));
                wceVar.w(true);
                wceVar.w(true);
                j4 = j6;
            } else {
                wceVar.w0();
                j4 = j3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new sc1(function0, o7lVar, j4, gh5Var, i2, i3);
            }
        }
        i4 |= 3072;
        j3 = j2;
        if ((i2 & 24576) == 0) {
            if (wceVar.j(gh5Var)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i4 |= i6;
        }
        b2 = 0;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i7 != 0) {
                j3 = -1;
            }
            j5 = j3;
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.a(Float.NaN);
                wceVar.R0(objO1);
            }
            fqwVar = (fqw) objO1;
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = b.a(Float.NaN);
                wceVar.R0(objO2);
            }
            fqwVar2 = (fqw) objO2;
            objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO3);
            }
            uhlVar2 = (uhl) objO3;
            objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO4);
            }
            uhlVar3 = (uhl) objO4;
            objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = cn3.a(0.0f);
                wceVar.R0(objO5);
            }
            hb1Var = (hb1) objO5;
            objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = uq50.o0(800, 0, yw8.a, 2);
                wceVar.R0(objO6);
            }
            j210Var = (j210) objO6;
            Boolean bool4 = (Boolean) uhlVar.getValue();
            bool4.getClass();
            Boolean bool5 = (Boolean) uhlVar2.getValue();
            bool5.getClass();
            boolean zJ3 = wceVar.j(hb1Var);
            if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zJ3 | z2;
            objO7 = wceVar.o0();
            if (z3) {
                i5 = 2048;
                objO7 = new vc1(hb1Var, j210Var, function0, uhlVar2, fqwVar, fqwVar2, uhlVar, uhlVar3, null);
                hb1Var2 = hb1Var;
                wceVar.R0(objO7);
            } else {
                i5 = 2048;
                objO7 = new vc1(hb1Var, j210Var, function0, uhlVar2, fqwVar, fqwVar2, uhlVar, uhlVar3, null);
                hb1Var2 = hb1Var;
                wceVar.R0(objO7);
            }
            isg.m(bool4, bool5, (Function2) objO7, wceVar);
            Boolean bool6 = (Boolean) uhlVar2.getValue();
            bool6.getClass();
            if ((i4 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i4 & 7168) == i5) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z5 | z4;
            Object objO12 = wceVar.o0();
            if (z6) {
                j6 = j5;
                wc1Var = new wc1(j6, (Object) uhlVar2, (Object) uhlVar, (Continuation) null, (byte) 0);
                uhlVar4 = uhlVar2;
                wceVar.R0(wc1Var);
            } else {
                j6 = j5;
                wc1Var = new wc1(j6, (Object) uhlVar2, (Object) uhlVar, (Continuation) null, (byte) 0);
                uhlVar4 = uhlVar2;
                wceVar.R0(wc1Var);
            }
            isg.k(wceVar, bool6, (Function2) wc1Var);
            objO8 = wceVar.o0();
            if (objO8 == pk5Var) {
                objO8 = new rc1(fqwVar2, b2);
                wceVar.R0(objO8);
            }
            o7l o7lVarF4 = eo1.F(o7lVar, (Function1) objO8);
            objO9 = wceVar.o0();
            if (objO9 == pk5Var) {
                objO9 = new z9((byte) 28);
                wceVar.R0(objO9);
            }
            o7l o7lVarZ2 = ln1.Z(o7lVarF4, (Function1) objO9);
            zJ = wceVar.j(hb1Var2);
            objO10 = wceVar.o0();
            if (zJ) {
                objO10 = new xc1(hb1Var2, fqwVar, uhlVar4, b2);
                wceVar.R0(objO10);
            } else {
                objO10 = new xc1(hb1Var2, fqwVar, uhlVar4, b2);
                wceVar.R0(objO10);
            }
            mok mokVar2 = (mok) objO10;
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, o7lVarZ2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, mokVar2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF5, wa1Var8);
            mok mokVarC2 = rj3.c(jy9.c, false);
            int i9 = i4;
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF6 = e78.F(wceVar, l7l.b);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF6, wa1Var8);
            gh5Var.invoke(wceVar, Integer.valueOf((i9 >> 12) & 14));
            wceVar.w(true);
            wceVar.w(true);
            j4 = j6;
        } else {
            wceVar.w0();
            j4 = j3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sc1(function0, o7lVar, j4, gh5Var, i2, i3);
        }
    }

    public static final void c(final boolean z, final boolean z2, final boolean z3, final o7l o7lVar, final Function0 function0, final Function0 function1, rk5 rk5Var, final int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1234902072);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(1414107246, wceVar, new c54(o7lVar, z2, function0, z, z3, function1)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: d54
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    u8o.c(z, z2, z3, o7lVar, function0, function1, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(m1i m1iVar, i8e i8eVar, gh5 gh5Var, gh5 gh5Var2, float f2, Function1 function1, rk5 rk5Var, int i2) {
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-733887976);
        int i3 = i2 | (wceVar.j(m1iVar) ? 4 : 2) | (wceVar.f(i8eVar.ordinal()) ? 32 : 16) | (wceVar.e(f2) ? 16384 : 8192) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            ywh ywhVarA = axh.a(wceVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Boolean boolValueOf = Boolean.valueOf(ywhVarA.h.b());
            boolean zH = wceVar.h(ywhVarA);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO1 == pk5Var) {
                objO1 = new hkd(ywhVarA, uhlVar, continuation, (byte) 12);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO1);
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO2);
            }
            uhl uhlVar2 = (uhl) objO2;
            Boolean boolValueOf2 = Boolean.valueOf(e1iVarA.j.b());
            boolean zH2 = wceVar.h(e1iVarA);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new w9e(e1iVarA, uhlVar2, continuation, b2);
                wceVar.R0(objO3);
            }
            isg.k(wceVar, boolValueOf2, (Function2) objO3);
            int i4 = y9e.a[i8eVar.ordinal()];
            if (i4 == 1) {
                wceVar.F0(-1871660717);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar.F0(-1871639544);
                    Unit unit = Unit.a;
                    boolean zH3 = wceVar.h(ywhVarA) | wceVar.h(e1iVarA);
                    Object objO4 = wceVar.o0();
                    if (zH3 || objO4 == pk5Var) {
                        objO4 = new x9e(ywhVarA, e1iVarA, (Continuation) null);
                        wceVar.R0(objO4);
                    }
                    isg.k(wceVar, unit, (Function2) objO4);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1871453110);
                    wceVar.w(false);
                }
                boolean z = (458752 & i3) == 131072;
                Object objO5 = wceVar.o0();
                if (z || objO5 == pk5Var) {
                    objO5 = new ou(function1, uhlVar2, (byte) 4);
                    wceVar.R0(objO5);
                }
                c5q.k(m1iVar, e1iVarA, gh5Var2, (Function1) objO5, wceVar, (i3 & 14) | 392);
                wceVar.w(false);
            } else {
                if (i4 != 2) {
                    throw yjx.p(wceVar, -891677375, false);
                }
                wceVar.F0(-1872162824);
                if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                    wceVar.F0(-1872137528);
                    Unit unit2 = Unit.a;
                    boolean zH4 = wceVar.h(e1iVarA) | wceVar.h(ywhVarA);
                    Object objO6 = wceVar.o0();
                    if (zH4 || objO6 == pk5Var) {
                        objO6 = new x9e(e1iVarA, ywhVarA, (Continuation) null);
                        wceVar.R0(objO6);
                    }
                    isg.k(wceVar, unit2, (Function2) objO6);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1871951094);
                    wceVar.w(false);
                }
                hvo.j(m1iVar, ywhVarA, gh5Var, f2, wceVar, (i3 & 14) | 392 | ((i3 >> 3) & 7168));
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new u9e(m1iVar, i8eVar, gh5Var, gh5Var2, f2, function1, i2, (byte) 1);
        }
    }

    public static final void e(m17 m17Var, m8g m8gVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        wce wceVar;
        o7l o7lVar3;
        m17Var.getClass();
        m8gVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1164695356);
        int i5 = i2 | (wceVar2.h(m17Var) ? 4 : 2);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar2.h(o7lVar2) ? 256 : 128);
        }
        if (wceVar2.t0(i4 & 1, (i4 & 147) != 146)) {
            o7l o7lVar4 = i6 != 0 ? l7l.b : o7lVar2;
            if (m17Var instanceof i17) {
                wceVar2.F0(-1601234394);
                wceVar = wceVar2;
                o7l o7lVar5 = o7lVar4;
                ofj.p.o(((i17) m17Var).a.getSource(wceVar2, 0), null, o7lVar5, m8gVar, null, wceVar, (i4 & 896) | 3120, 16);
                o7lVar4 = o7lVar5;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                if (m17Var instanceof k17) {
                    wceVar.F0(-1714214348);
                    k17 k17Var = (k17) m17Var;
                    r(k17Var.a, k17Var.b, m8gVar, o7lVar4, wceVar, (i4 << 3) & 8064, 0);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    if (!(m17Var instanceof j17)) {
                        throw yjx.p(wceVar, -1714222638, false);
                    }
                    wceVar.F0(-1714207361);
                    o7l o7lVar6 = o7lVar4;
                    q(((j17) m17Var).a, m8gVar, o7lVar6, wceVar, i4 & 1008, 0);
                    o7lVar4 = o7lVar6;
                    wceVar.w(false);
                }
            }
            o7lVar3 = o7lVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((byte) 3, i2, i3, o7lVar3, (Object) m17Var, (Object) m8gVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0138  */
    /* JADX WARN: Code duplicated, block: B:105:0x013d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0143  */
    /* JADX WARN: Code duplicated, block: B:109:0x014e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0151  */
    /* JADX WARN: Code duplicated, block: B:113:0x0157  */
    /* JADX WARN: Code duplicated, block: B:115:0x0163  */
    /* JADX WARN: Code duplicated, block: B:118:0x0168  */
    /* JADX WARN: Code duplicated, block: B:119:0x016b  */
    /* JADX WARN: Code duplicated, block: B:121:0x016f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0172  */
    /* JADX WARN: Code duplicated, block: B:125:0x0178  */
    /* JADX WARN: Code duplicated, block: B:126:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01da  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:138:0x0213  */
    /* JADX WARN: Code duplicated, block: B:140:0x0217  */
    /* JADX WARN: Code duplicated, block: B:142:0x022c  */
    /* JADX WARN: Code duplicated, block: B:143:0x022e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0234  */
    /* JADX WARN: Code duplicated, block: B:147:0x0236  */
    /* JADX WARN: Code duplicated, block: B:150:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x0246  */
    /* JADX WARN: Code duplicated, block: B:156:0x025f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0262  */
    /* JADX WARN: Code duplicated, block: B:160:0x0266  */
    /* JADX WARN: Code duplicated, block: B:161:0x0268  */
    /* JADX WARN: Code duplicated, block: B:164:0x0270 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x0272  */
    /* JADX WARN: Code duplicated, block: B:168:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:170:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:173:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x0101  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x010e  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final void f(final h99 h99Var, final Function0 function0, final Function0 function1, o7l o7lVar, o7l o7lVar2, y3e y3eVar, Function1 function2, Function1 function3, String str, String str2, float f2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar3;
        int i5;
        o7l o7lVar4;
        int i6;
        int i7;
        int i8;
        Function1 function4;
        int i9;
        int i10;
        int i11;
        Function1 function5;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        byte b2;
        boolean z;
        final y3e y3eVar2;
        final String str3;
        final o7l o7lVar5;
        final o7l o7lVar6;
        final Function1 function6;
        final Function1 function7;
        final String str4;
        final float f3;
        f6s f6sVarE;
        o7l o7lVar7;
        pk5 pk5Var;
        Function1 function8;
        int i22;
        String str5;
        String str6;
        float f4;
        Function1 function9;
        vuh vuhVar;
        float f5;
        boolean z2;
        int i23;
        boolean z3;
        boolean z4;
        Object objO0;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objO1;
        Object objO2;
        Object objO3;
        h99Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2046894372);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(h99Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function1) ? 256 : 128;
        }
        int i24 = i3 & 8;
        if (i24 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar3 = o7lVar;
                i4 |= wceVar.h(o7lVar3) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                i7 = i4 | 24576;
                o7lVar4 = o7lVar2;
            } else {
                o7lVar4 = o7lVar2;
                if (wceVar.h(o7lVar4)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i7 = i4 | i6;
            }
            i8 = i3 & 64;
            if (i8 != 0) {
                i10 = i7 | 1572864;
                function4 = function2;
            } else {
                function4 = function2;
                if (wceVar.j(function4)) {
                    i9 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i9 = 524288;
                }
                i10 = i7 | i9;
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i13 = i10 | 12582912;
                function5 = function3;
            } else {
                function5 = function3;
                if (wceVar.j(function5)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i13 = i10 | i12;
            }
            i14 = i3 & 256;
            if (i14 != 0) {
                if ((i2 & 100663296) == 0) {
                    int i25 = i13;
                    if (wceVar.h(str)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i16 = i25 | i15;
                }
                i17 = i3 & 512;
                if (i17 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (wceVar.h(str2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i16 |= i18;
                    }
                    i19 = i3 & 1024;
                    if (i19 != 0) {
                        i21 = 6;
                        i20 = i19;
                    } else {
                        i20 = i19;
                        if (wceVar.e(f2)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                    }
                    b2 = 0;
                    if ((i16 & 306783379) == 306783378 || (i21 & 3) != 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i16 & 1, z)) {
                        o7lVar7 = l7l.b;
                        if (i24 != 0) {
                            o7lVar3 = o7lVar7;
                        }
                        if (i5 == 0) {
                            o7lVar7 = o7lVar4;
                        }
                        pk5Var = qk5.a;
                        if (i8 != 0) {
                            objO3 = wceVar.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new y89(b2);
                                wceVar.R0(objO3);
                            }
                            function8 = (Function1) objO3;
                        } else {
                            function8 = function4;
                        }
                        if (i11 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new y89((byte) 1);
                                wceVar.R0(objO2);
                            }
                            function6 = (Function1) objO2;
                        } else {
                            function6 = function5;
                        }
                        i22 = i16;
                        if (i14 != 0) {
                            str5 = null;
                        } else {
                            str5 = str;
                        }
                        if (i17 != 0) {
                            str6 = null;
                        } else {
                            str6 = str2;
                        }
                        if (i20 != 0) {
                            f4 = 1.0f;
                        } else {
                            f4 = f2;
                        }
                        o7l o7lVarD = phw.d(jq6.n(f4, e78.T(o7lVar3, "trail_details_static_map"), false), 1.0f);
                        mok mokVarC = rj3.c(jy9.c, false);
                        function9 = function8;
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, o7lVarD);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        o7l o7lVar8 = o7lVar3;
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
                        if (h99Var instanceof f99) {
                            wceVar.F0(1174178103);
                            hvo.f(f4, (i21 << 3) & SyslogConstants.LOG_ALERT, wceVar, null);
                            wceVar.w(false);
                            Unit unit = Unit.a;
                        } else {
                            if (h99Var instanceof e99) {
                                wceVar.F0(1174181672);
                                o2o.e(((i22 >> 6) & 14) | ((i22 >> 9) & SyslogConstants.LOG_ALERT), wceVar, o7lVar7, function1);
                                wceVar.w(false);
                                Unit unit2 = Unit.a;
                            } else {
                                if (h99Var instanceof g99) {
                                    throw yjx.p(wceVar, 1174176597, false);
                                }
                                wceVar.F0(1174188057);
                                int i26 = i21;
                                f5 = f4;
                                g99 g99Var = (g99) h99Var;
                                if ((i22 & 3670016) == 1048576) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                i23 = i22 & 14;
                                if (i23 == 4) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z4 = z2 | z3;
                                objO0 = wceVar.o0();
                                if (!z4 || objO0 == pk5Var) {
                                    function7 = function9;
                                    final byte b3 = 0;
                                    objO0 = new Function0() { // from class: z89
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            switch (b3) {
                                                case 0:
                                                    function7.invoke(h99Var);
                                                    break;
                                                default:
                                                    function7.invoke(h99Var);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar.R0(objO0);
                                } else {
                                    function7 = function9;
                                }
                                Function0 function10 = (Function0) objO0;
                                if ((i22 & 29360128) == 8388608) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (i23 == 4) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                z7 = z5 | z6;
                                objO1 = wceVar.o0();
                                if (z7 || objO1 == pk5Var) {
                                    final byte b4 = 1;
                                    objO1 = new Function0() { // from class: z89
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            switch (b4) {
                                                case 0:
                                                    function6.invoke(h99Var);
                                                    break;
                                                default:
                                                    function6.invoke(h99Var);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar.R0(objO1);
                                }
                                int i27 = i22 >> 9;
                                sao.g(g99Var, function0, null, function10, (Function0) objO1, str5, str6, f5, wceVar, (i22 & 126) | (458752 & i27) | (i27 & 3670016) | ((i26 << 21) & 29360128));
                                wceVar.w(false);
                                Unit unit3 = Unit.a;
                            }
                            y3eVar2 = y3eVar;
                            y3eVar2.invoke(fk3.a, wceVar, 54);
                            wceVar.w(true);
                            str4 = str5;
                            str3 = str6;
                            f3 = f5;
                            o7lVar5 = o7lVar8;
                            o7lVar6 = o7lVar7;
                        }
                        function7 = function9;
                        f5 = f4;
                        y3eVar2 = y3eVar;
                        y3eVar2.invoke(fk3.a, wceVar, 54);
                        wceVar.w(true);
                        str4 = str5;
                        str3 = str6;
                        f3 = f5;
                        o7lVar5 = o7lVar8;
                        o7lVar6 = o7lVar7;
                    } else {
                        y3eVar2 = y3eVar;
                        wceVar.w0();
                        str3 = str2;
                        o7lVar5 = o7lVar3;
                        o7lVar6 = o7lVar4;
                        function6 = function5;
                        function7 = function4;
                        str4 = str;
                        f3 = f2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: a99
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i2 | 1);
                                u8o.f(h99Var, function0, function1, o7lVar5, o7lVar6, y3eVar2, function7, function6, str4, str3, f3, (rk5) obj, iI0, i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i16 |= 805306368;
                i19 = i3 & 1024;
                if (i19 != 0) {
                    i21 = 6;
                    i20 = i19;
                } else {
                    i20 = i19;
                    if (wceVar.e(f2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                }
                b2 = 0;
                if ((i16 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (wceVar.t0(i16 & 1, z)) {
                    o7lVar7 = l7l.b;
                    if (i24 != 0) {
                        o7lVar3 = o7lVar7;
                    }
                    if (i5 == 0) {
                        o7lVar7 = o7lVar4;
                    }
                    pk5Var = qk5.a;
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new y89(b2);
                            wceVar.R0(objO3);
                        }
                        function8 = (Function1) objO3;
                    } else {
                        function8 = function4;
                    }
                    if (i11 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new y89((byte) 1);
                            wceVar.R0(objO2);
                        }
                        function6 = (Function1) objO2;
                    } else {
                        function6 = function5;
                    }
                    i22 = i16;
                    if (i14 != 0) {
                        str5 = null;
                    } else {
                        str5 = str;
                    }
                    if (i17 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i20 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    o7l o7lVarD2 = phw.d(jq6.n(f4, e78.T(o7lVar3, "trail_details_static_map"), false), 1.0f);
                    mok mokVarC2 = rj3.c(jy9.c, false);
                    function9 = function8;
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar9 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC2, ik5.g);
                    h7z.f(wceVar, q2qVarP2, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF2, ik5.d);
                    if (h99Var instanceof f99) {
                        wceVar.F0(1174178103);
                        hvo.f(f4, (i21 << 3) & SyslogConstants.LOG_ALERT, wceVar, null);
                        wceVar.w(false);
                        Unit unit4 = Unit.a;
                    } else {
                        if (h99Var instanceof e99) {
                            wceVar.F0(1174181672);
                            o2o.e(((i22 >> 6) & 14) | ((i22 >> 9) & SyslogConstants.LOG_ALERT), wceVar, o7lVar7, function1);
                            wceVar.w(false);
                            Unit unit5 = Unit.a;
                        } else {
                            if (h99Var instanceof g99) {
                                throw yjx.p(wceVar, 1174176597, false);
                            }
                            wceVar.F0(1174188057);
                            int i28 = i21;
                            f5 = f4;
                            g99 g99Var2 = (g99) h99Var;
                            if ((i22 & 3670016) == 1048576) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i23 = i22 & 14;
                            if (i23 == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = z2 | z3;
                            objO0 = wceVar.o0();
                            if (z4) {
                                function7 = function9;
                                final byte b5 = 0;
                                objO0 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b5) {
                                            case 0:
                                                function7.invoke(h99Var);
                                                break;
                                            default:
                                                function7.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO0);
                            } else {
                                function7 = function9;
                                final byte b6 = 0;
                                objO0 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b6) {
                                            case 0:
                                                function7.invoke(h99Var);
                                                break;
                                            default:
                                                function7.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO0);
                            }
                            Function0 function11 = (Function0) objO0;
                            if ((i22 & 29360128) == 8388608) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (i23 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z7 = z5 | z6;
                            objO1 = wceVar.o0();
                            if (z7) {
                                final byte b7 = 1;
                                objO1 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b7) {
                                            case 0:
                                                function6.invoke(h99Var);
                                                break;
                                            default:
                                                function6.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO1);
                            } else {
                                final byte b8 = 1;
                                objO1 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b8) {
                                            case 0:
                                                function6.invoke(h99Var);
                                                break;
                                            default:
                                                function6.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO1);
                            }
                            int i29 = i22 >> 9;
                            sao.g(g99Var2, function0, null, function11, (Function0) objO1, str5, str6, f5, wceVar, (i22 & 126) | (458752 & i29) | (i29 & 3670016) | ((i28 << 21) & 29360128));
                            wceVar.w(false);
                            Unit unit6 = Unit.a;
                        }
                        y3eVar2 = y3eVar;
                        y3eVar2.invoke(fk3.a, wceVar, 54);
                        wceVar.w(true);
                        str4 = str5;
                        str3 = str6;
                        f3 = f5;
                        o7lVar5 = o7lVar9;
                        o7lVar6 = o7lVar7;
                    }
                    function7 = function9;
                    f5 = f4;
                    y3eVar2 = y3eVar;
                    y3eVar2.invoke(fk3.a, wceVar, 54);
                    wceVar.w(true);
                    str4 = str5;
                    str3 = str6;
                    f3 = f5;
                    o7lVar5 = o7lVar9;
                    o7lVar6 = o7lVar7;
                } else {
                    y3eVar2 = y3eVar;
                    wceVar.w0();
                    str3 = str2;
                    o7lVar5 = o7lVar3;
                    o7lVar6 = o7lVar4;
                    function6 = function5;
                    function7 = function4;
                    str4 = str;
                    f3 = f2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: a99
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            u8o.f(h99Var, function0, function1, o7lVar5, o7lVar6, y3eVar2, function7, function6, str4, str3, f3, (rk5) obj, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i13 |= 100663296;
            i16 = i13;
            i17 = i3 & 512;
            if (i17 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (wceVar.h(str2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i16 |= i18;
                }
                i19 = i3 & 1024;
                if (i19 != 0) {
                    i21 = 6;
                    i20 = i19;
                } else {
                    i20 = i19;
                    if (wceVar.e(f2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                }
                b2 = 0;
                if ((i16 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (wceVar.t0(i16 & 1, z)) {
                    o7lVar7 = l7l.b;
                    if (i24 != 0) {
                        o7lVar3 = o7lVar7;
                    }
                    if (i5 == 0) {
                        o7lVar7 = o7lVar4;
                    }
                    pk5Var = qk5.a;
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new y89(b2);
                            wceVar.R0(objO3);
                        }
                        function8 = (Function1) objO3;
                    } else {
                        function8 = function4;
                    }
                    if (i11 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new y89((byte) 1);
                            wceVar.R0(objO2);
                        }
                        function6 = (Function1) objO2;
                    } else {
                        function6 = function5;
                    }
                    i22 = i16;
                    if (i14 != 0) {
                        str5 = null;
                    } else {
                        str5 = str;
                    }
                    if (i17 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i20 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    o7l o7lVarD3 = phw.d(jq6.n(f4, e78.T(o7lVar3, "trail_details_static_map"), false), 1.0f);
                    mok mokVarC3 = rj3.c(jy9.c, false);
                    function9 = function8;
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, o7lVarD3);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar10 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC3, ik5.g);
                    h7z.f(wceVar, q2qVarP3, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF3, ik5.d);
                    if (h99Var instanceof f99) {
                        wceVar.F0(1174178103);
                        hvo.f(f4, (i21 << 3) & SyslogConstants.LOG_ALERT, wceVar, null);
                        wceVar.w(false);
                        Unit unit7 = Unit.a;
                    } else {
                        if (h99Var instanceof e99) {
                            wceVar.F0(1174181672);
                            o2o.e(((i22 >> 6) & 14) | ((i22 >> 9) & SyslogConstants.LOG_ALERT), wceVar, o7lVar7, function1);
                            wceVar.w(false);
                            Unit unit8 = Unit.a;
                        } else {
                            if (h99Var instanceof g99) {
                                throw yjx.p(wceVar, 1174176597, false);
                            }
                            wceVar.F0(1174188057);
                            int i210 = i21;
                            f5 = f4;
                            g99 g99Var3 = (g99) h99Var;
                            if ((i22 & 3670016) == 1048576) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i23 = i22 & 14;
                            if (i23 == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = z2 | z3;
                            objO0 = wceVar.o0();
                            if (z4) {
                                function7 = function9;
                                final byte b9 = 0;
                                objO0 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b9) {
                                            case 0:
                                                function7.invoke(h99Var);
                                                break;
                                            default:
                                                function7.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO0);
                            } else {
                                function7 = function9;
                                final byte b10 = 0;
                                objO0 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b10) {
                                            case 0:
                                                function7.invoke(h99Var);
                                                break;
                                            default:
                                                function7.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO0);
                            }
                            Function0 function12 = (Function0) objO0;
                            if ((i22 & 29360128) == 8388608) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (i23 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z7 = z5 | z6;
                            objO1 = wceVar.o0();
                            if (z7) {
                                final byte b11 = 1;
                                objO1 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b11) {
                                            case 0:
                                                function6.invoke(h99Var);
                                                break;
                                            default:
                                                function6.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO1);
                            } else {
                                final byte b12 = 1;
                                objO1 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b12) {
                                            case 0:
                                                function6.invoke(h99Var);
                                                break;
                                            default:
                                                function6.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO1);
                            }
                            int i211 = i22 >> 9;
                            sao.g(g99Var3, function0, null, function12, (Function0) objO1, str5, str6, f5, wceVar, (i22 & 126) | (458752 & i211) | (i211 & 3670016) | ((i210 << 21) & 29360128));
                            wceVar.w(false);
                            Unit unit9 = Unit.a;
                        }
                        y3eVar2 = y3eVar;
                        y3eVar2.invoke(fk3.a, wceVar, 54);
                        wceVar.w(true);
                        str4 = str5;
                        str3 = str6;
                        f3 = f5;
                        o7lVar5 = o7lVar10;
                        o7lVar6 = o7lVar7;
                    }
                    function7 = function9;
                    f5 = f4;
                    y3eVar2 = y3eVar;
                    y3eVar2.invoke(fk3.a, wceVar, 54);
                    wceVar.w(true);
                    str4 = str5;
                    str3 = str6;
                    f3 = f5;
                    o7lVar5 = o7lVar10;
                    o7lVar6 = o7lVar7;
                } else {
                    y3eVar2 = y3eVar;
                    wceVar.w0();
                    str3 = str2;
                    o7lVar5 = o7lVar3;
                    o7lVar6 = o7lVar4;
                    function6 = function5;
                    function7 = function4;
                    str4 = str;
                    f3 = f2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: a99
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            u8o.f(h99Var, function0, function1, o7lVar5, o7lVar6, y3eVar2, function7, function6, str4, str3, f3, (rk5) obj, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i16 |= 805306368;
            i19 = i3 & 1024;
            if (i19 != 0) {
                i21 = 6;
                i20 = i19;
            } else {
                i20 = i19;
                if (wceVar.e(f2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
            }
            b2 = 0;
            if ((i16 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (wceVar.t0(i16 & 1, z)) {
                o7lVar7 = l7l.b;
                if (i24 != 0) {
                    o7lVar3 = o7lVar7;
                }
                if (i5 == 0) {
                    o7lVar7 = o7lVar4;
                }
                pk5Var = qk5.a;
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new y89(b2);
                        wceVar.R0(objO3);
                    }
                    function8 = (Function1) objO3;
                } else {
                    function8 = function4;
                }
                if (i11 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new y89((byte) 1);
                        wceVar.R0(objO2);
                    }
                    function6 = (Function1) objO2;
                } else {
                    function6 = function5;
                }
                i22 = i16;
                if (i14 != 0) {
                    str5 = null;
                } else {
                    str5 = str;
                }
                if (i17 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i20 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                o7l o7lVarD4 = phw.d(jq6.n(f4, e78.T(o7lVar3, "trail_details_static_map"), false), 1.0f);
                mok mokVarC4 = rj3.c(jy9.c, false);
                function9 = function8;
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarD4);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                o7l o7lVar11 = o7lVar3;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC4, ik5.g);
                h7z.f(wceVar, q2qVarP4, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF4, ik5.d);
                if (h99Var instanceof f99) {
                    wceVar.F0(1174178103);
                    hvo.f(f4, (i21 << 3) & SyslogConstants.LOG_ALERT, wceVar, null);
                    wceVar.w(false);
                    Unit unit10 = Unit.a;
                } else {
                    if (h99Var instanceof e99) {
                        wceVar.F0(1174181672);
                        o2o.e(((i22 >> 6) & 14) | ((i22 >> 9) & SyslogConstants.LOG_ALERT), wceVar, o7lVar7, function1);
                        wceVar.w(false);
                        Unit unit11 = Unit.a;
                    } else {
                        if (h99Var instanceof g99) {
                            throw yjx.p(wceVar, 1174176597, false);
                        }
                        wceVar.F0(1174188057);
                        int i212 = i21;
                        f5 = f4;
                        g99 g99Var4 = (g99) h99Var;
                        if ((i22 & 3670016) == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i23 = i22 & 14;
                        if (i23 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z2 | z3;
                        objO0 = wceVar.o0();
                        if (z4) {
                            function7 = function9;
                            final byte b13 = 0;
                            objO0 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b13) {
                                        case 0:
                                            function7.invoke(h99Var);
                                            break;
                                        default:
                                            function7.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO0);
                        } else {
                            function7 = function9;
                            final byte b14 = 0;
                            objO0 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b14) {
                                        case 0:
                                            function7.invoke(h99Var);
                                            break;
                                        default:
                                            function7.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO0);
                        }
                        Function0 function13 = (Function0) objO0;
                        if ((i22 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i23 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z5 | z6;
                        objO1 = wceVar.o0();
                        if (z7) {
                            final byte b15 = 1;
                            objO1 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b15) {
                                        case 0:
                                            function6.invoke(h99Var);
                                            break;
                                        default:
                                            function6.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO1);
                        } else {
                            final byte b16 = 1;
                            objO1 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b16) {
                                        case 0:
                                            function6.invoke(h99Var);
                                            break;
                                        default:
                                            function6.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO1);
                        }
                        int i213 = i22 >> 9;
                        sao.g(g99Var4, function0, null, function13, (Function0) objO1, str5, str6, f5, wceVar, (i22 & 126) | (458752 & i213) | (i213 & 3670016) | ((i212 << 21) & 29360128));
                        wceVar.w(false);
                        Unit unit12 = Unit.a;
                    }
                    y3eVar2 = y3eVar;
                    y3eVar2.invoke(fk3.a, wceVar, 54);
                    wceVar.w(true);
                    str4 = str5;
                    str3 = str6;
                    f3 = f5;
                    o7lVar5 = o7lVar11;
                    o7lVar6 = o7lVar7;
                }
                function7 = function9;
                f5 = f4;
                y3eVar2 = y3eVar;
                y3eVar2.invoke(fk3.a, wceVar, 54);
                wceVar.w(true);
                str4 = str5;
                str3 = str6;
                f3 = f5;
                o7lVar5 = o7lVar11;
                o7lVar6 = o7lVar7;
            } else {
                y3eVar2 = y3eVar;
                wceVar.w0();
                str3 = str2;
                o7lVar5 = o7lVar3;
                o7lVar6 = o7lVar4;
                function6 = function5;
                function7 = function4;
                str4 = str;
                f3 = f2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: a99
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        u8o.f(h99Var, function0, function1, o7lVar5, o7lVar6, y3eVar2, function7, function6, str4, str3, f3, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        o7lVar3 = o7lVar;
        i5 = i3 & 16;
        if (i5 != 0) {
            i7 = i4 | 24576;
            o7lVar4 = o7lVar2;
        } else {
            o7lVar4 = o7lVar2;
            if (wceVar.h(o7lVar4)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i7 = i4 | i6;
        }
        i8 = i3 & 64;
        if (i8 != 0) {
            i10 = i7 | 1572864;
            function4 = function2;
        } else {
            function4 = function2;
            if (wceVar.j(function4)) {
                i9 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i9 = 524288;
            }
            i10 = i7 | i9;
        }
        i11 = i3 & 128;
        if (i11 != 0) {
            i13 = i10 | 12582912;
            function5 = function3;
        } else {
            function5 = function3;
            if (wceVar.j(function5)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i13 = i10 | i12;
        }
        i14 = i3 & 256;
        if (i14 != 0) {
            if ((i2 & 100663296) == 0) {
                int i214 = i13;
                if (wceVar.h(str)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i16 = i214 | i15;
            }
            i17 = i3 & 512;
            if (i17 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (wceVar.h(str2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i16 |= i18;
                }
                i19 = i3 & 1024;
                if (i19 != 0) {
                    i21 = 6;
                    i20 = i19;
                } else {
                    i20 = i19;
                    if (wceVar.e(f2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                }
                b2 = 0;
                if ((i16 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (wceVar.t0(i16 & 1, z)) {
                    o7lVar7 = l7l.b;
                    if (i24 != 0) {
                        o7lVar3 = o7lVar7;
                    }
                    if (i5 == 0) {
                        o7lVar7 = o7lVar4;
                    }
                    pk5Var = qk5.a;
                    if (i8 != 0) {
                        objO3 = wceVar.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new y89(b2);
                            wceVar.R0(objO3);
                        }
                        function8 = (Function1) objO3;
                    } else {
                        function8 = function4;
                    }
                    if (i11 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new y89((byte) 1);
                            wceVar.R0(objO2);
                        }
                        function6 = (Function1) objO2;
                    } else {
                        function6 = function5;
                    }
                    i22 = i16;
                    if (i14 != 0) {
                        str5 = null;
                    } else {
                        str5 = str;
                    }
                    if (i17 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (i20 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = f2;
                    }
                    o7l o7lVarD5 = phw.d(jq6.n(f4, e78.T(o7lVar3, "trail_details_static_map"), false), 1.0f);
                    mok mokVarC5 = rj3.c(jy9.c, false);
                    function9 = function8;
                    int iHashCode5 = Long.hashCode(wceVar.T);
                    q2q q2qVarP5 = wceVar.p();
                    o7l o7lVarF5 = e78.F(wceVar, o7lVarD5);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar12 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC5, ik5.g);
                    h7z.f(wceVar, q2qVarP5, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF5, ik5.d);
                    if (h99Var instanceof f99) {
                        wceVar.F0(1174178103);
                        hvo.f(f4, (i21 << 3) & SyslogConstants.LOG_ALERT, wceVar, null);
                        wceVar.w(false);
                        Unit unit13 = Unit.a;
                    } else {
                        if (h99Var instanceof e99) {
                            wceVar.F0(1174181672);
                            o2o.e(((i22 >> 6) & 14) | ((i22 >> 9) & SyslogConstants.LOG_ALERT), wceVar, o7lVar7, function1);
                            wceVar.w(false);
                            Unit unit14 = Unit.a;
                        } else {
                            if (h99Var instanceof g99) {
                                throw yjx.p(wceVar, 1174176597, false);
                            }
                            wceVar.F0(1174188057);
                            int i215 = i21;
                            f5 = f4;
                            g99 g99Var5 = (g99) h99Var;
                            if ((i22 & 3670016) == 1048576) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i23 = i22 & 14;
                            if (i23 == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = z2 | z3;
                            objO0 = wceVar.o0();
                            if (z4) {
                                function7 = function9;
                                final byte b17 = 0;
                                objO0 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b17) {
                                            case 0:
                                                function7.invoke(h99Var);
                                                break;
                                            default:
                                                function7.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO0);
                            } else {
                                function7 = function9;
                                final byte b18 = 0;
                                objO0 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b18) {
                                            case 0:
                                                function7.invoke(h99Var);
                                                break;
                                            default:
                                                function7.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO0);
                            }
                            Function0 function14 = (Function0) objO0;
                            if ((i22 & 29360128) == 8388608) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (i23 == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z7 = z5 | z6;
                            objO1 = wceVar.o0();
                            if (z7) {
                                final byte b19 = 1;
                                objO1 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b19) {
                                            case 0:
                                                function6.invoke(h99Var);
                                                break;
                                            default:
                                                function6.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO1);
                            } else {
                                final byte b110 = 1;
                                objO1 = new Function0() { // from class: z89
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b110) {
                                            case 0:
                                                function6.invoke(h99Var);
                                                break;
                                            default:
                                                function6.invoke(h99Var);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar.R0(objO1);
                            }
                            int i216 = i22 >> 9;
                            sao.g(g99Var5, function0, null, function14, (Function0) objO1, str5, str6, f5, wceVar, (i22 & 126) | (458752 & i216) | (i216 & 3670016) | ((i215 << 21) & 29360128));
                            wceVar.w(false);
                            Unit unit15 = Unit.a;
                        }
                        y3eVar2 = y3eVar;
                        y3eVar2.invoke(fk3.a, wceVar, 54);
                        wceVar.w(true);
                        str4 = str5;
                        str3 = str6;
                        f3 = f5;
                        o7lVar5 = o7lVar12;
                        o7lVar6 = o7lVar7;
                    }
                    function7 = function9;
                    f5 = f4;
                    y3eVar2 = y3eVar;
                    y3eVar2.invoke(fk3.a, wceVar, 54);
                    wceVar.w(true);
                    str4 = str5;
                    str3 = str6;
                    f3 = f5;
                    o7lVar5 = o7lVar12;
                    o7lVar6 = o7lVar7;
                } else {
                    y3eVar2 = y3eVar;
                    wceVar.w0();
                    str3 = str2;
                    o7lVar5 = o7lVar3;
                    o7lVar6 = o7lVar4;
                    function6 = function5;
                    function7 = function4;
                    str4 = str;
                    f3 = f2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: a99
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            u8o.f(h99Var, function0, function1, o7lVar5, o7lVar6, y3eVar2, function7, function6, str4, str3, f3, (rk5) obj, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i16 |= 805306368;
            i19 = i3 & 1024;
            if (i19 != 0) {
                i21 = 6;
                i20 = i19;
            } else {
                i20 = i19;
                if (wceVar.e(f2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
            }
            b2 = 0;
            if ((i16 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (wceVar.t0(i16 & 1, z)) {
                o7lVar7 = l7l.b;
                if (i24 != 0) {
                    o7lVar3 = o7lVar7;
                }
                if (i5 == 0) {
                    o7lVar7 = o7lVar4;
                }
                pk5Var = qk5.a;
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new y89(b2);
                        wceVar.R0(objO3);
                    }
                    function8 = (Function1) objO3;
                } else {
                    function8 = function4;
                }
                if (i11 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new y89((byte) 1);
                        wceVar.R0(objO2);
                    }
                    function6 = (Function1) objO2;
                } else {
                    function6 = function5;
                }
                i22 = i16;
                if (i14 != 0) {
                    str5 = null;
                } else {
                    str5 = str;
                }
                if (i17 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i20 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                o7l o7lVarD6 = phw.d(jq6.n(f4, e78.T(o7lVar3, "trail_details_static_map"), false), 1.0f);
                mok mokVarC6 = rj3.c(jy9.c, false);
                function9 = function8;
                int iHashCode6 = Long.hashCode(wceVar.T);
                q2q q2qVarP6 = wceVar.p();
                o7l o7lVarF6 = e78.F(wceVar, o7lVarD6);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                o7l o7lVar13 = o7lVar3;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC6, ik5.g);
                h7z.f(wceVar, q2qVarP6, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode6), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF6, ik5.d);
                if (h99Var instanceof f99) {
                    wceVar.F0(1174178103);
                    hvo.f(f4, (i21 << 3) & SyslogConstants.LOG_ALERT, wceVar, null);
                    wceVar.w(false);
                    Unit unit16 = Unit.a;
                } else {
                    if (h99Var instanceof e99) {
                        wceVar.F0(1174181672);
                        o2o.e(((i22 >> 6) & 14) | ((i22 >> 9) & SyslogConstants.LOG_ALERT), wceVar, o7lVar7, function1);
                        wceVar.w(false);
                        Unit unit17 = Unit.a;
                    } else {
                        if (h99Var instanceof g99) {
                            throw yjx.p(wceVar, 1174176597, false);
                        }
                        wceVar.F0(1174188057);
                        int i217 = i21;
                        f5 = f4;
                        g99 g99Var6 = (g99) h99Var;
                        if ((i22 & 3670016) == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i23 = i22 & 14;
                        if (i23 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z2 | z3;
                        objO0 = wceVar.o0();
                        if (z4) {
                            function7 = function9;
                            final byte b111 = 0;
                            objO0 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b111) {
                                        case 0:
                                            function7.invoke(h99Var);
                                            break;
                                        default:
                                            function7.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO0);
                        } else {
                            function7 = function9;
                            final byte b112 = 0;
                            objO0 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b112) {
                                        case 0:
                                            function7.invoke(h99Var);
                                            break;
                                        default:
                                            function7.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO0);
                        }
                        Function0 function15 = (Function0) objO0;
                        if ((i22 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i23 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z5 | z6;
                        objO1 = wceVar.o0();
                        if (z7) {
                            final byte b113 = 1;
                            objO1 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b113) {
                                        case 0:
                                            function6.invoke(h99Var);
                                            break;
                                        default:
                                            function6.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO1);
                        } else {
                            final byte b114 = 1;
                            objO1 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b114) {
                                        case 0:
                                            function6.invoke(h99Var);
                                            break;
                                        default:
                                            function6.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO1);
                        }
                        int i218 = i22 >> 9;
                        sao.g(g99Var6, function0, null, function15, (Function0) objO1, str5, str6, f5, wceVar, (i22 & 126) | (458752 & i218) | (i218 & 3670016) | ((i217 << 21) & 29360128));
                        wceVar.w(false);
                        Unit unit18 = Unit.a;
                    }
                    y3eVar2 = y3eVar;
                    y3eVar2.invoke(fk3.a, wceVar, 54);
                    wceVar.w(true);
                    str4 = str5;
                    str3 = str6;
                    f3 = f5;
                    o7lVar5 = o7lVar13;
                    o7lVar6 = o7lVar7;
                }
                function7 = function9;
                f5 = f4;
                y3eVar2 = y3eVar;
                y3eVar2.invoke(fk3.a, wceVar, 54);
                wceVar.w(true);
                str4 = str5;
                str3 = str6;
                f3 = f5;
                o7lVar5 = o7lVar13;
                o7lVar6 = o7lVar7;
            } else {
                y3eVar2 = y3eVar;
                wceVar.w0();
                str3 = str2;
                o7lVar5 = o7lVar3;
                o7lVar6 = o7lVar4;
                function6 = function5;
                function7 = function4;
                str4 = str;
                f3 = f2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: a99
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        u8o.f(h99Var, function0, function1, o7lVar5, o7lVar6, y3eVar2, function7, function6, str4, str3, f3, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i13 |= 100663296;
        i16 = i13;
        i17 = i3 & 512;
        if (i17 != 0) {
            if ((i2 & 805306368) == 0) {
                if (wceVar.h(str2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i16 |= i18;
            }
            i19 = i3 & 1024;
            if (i19 != 0) {
                i21 = 6;
                i20 = i19;
            } else {
                i20 = i19;
                if (wceVar.e(f2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
            }
            b2 = 0;
            if ((i16 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (wceVar.t0(i16 & 1, z)) {
                o7lVar7 = l7l.b;
                if (i24 != 0) {
                    o7lVar3 = o7lVar7;
                }
                if (i5 == 0) {
                    o7lVar7 = o7lVar4;
                }
                pk5Var = qk5.a;
                if (i8 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new y89(b2);
                        wceVar.R0(objO3);
                    }
                    function8 = (Function1) objO3;
                } else {
                    function8 = function4;
                }
                if (i11 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new y89((byte) 1);
                        wceVar.R0(objO2);
                    }
                    function6 = (Function1) objO2;
                } else {
                    function6 = function5;
                }
                i22 = i16;
                if (i14 != 0) {
                    str5 = null;
                } else {
                    str5 = str;
                }
                if (i17 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (i20 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                o7l o7lVarD7 = phw.d(jq6.n(f4, e78.T(o7lVar3, "trail_details_static_map"), false), 1.0f);
                mok mokVarC7 = rj3.c(jy9.c, false);
                function9 = function8;
                int iHashCode7 = Long.hashCode(wceVar.T);
                q2q q2qVarP7 = wceVar.p();
                o7l o7lVarF7 = e78.F(wceVar, o7lVarD7);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                o7l o7lVar14 = o7lVar3;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC7, ik5.g);
                h7z.f(wceVar, q2qVarP7, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode7), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF7, ik5.d);
                if (h99Var instanceof f99) {
                    wceVar.F0(1174178103);
                    hvo.f(f4, (i21 << 3) & SyslogConstants.LOG_ALERT, wceVar, null);
                    wceVar.w(false);
                    Unit unit19 = Unit.a;
                } else {
                    if (h99Var instanceof e99) {
                        wceVar.F0(1174181672);
                        o2o.e(((i22 >> 6) & 14) | ((i22 >> 9) & SyslogConstants.LOG_ALERT), wceVar, o7lVar7, function1);
                        wceVar.w(false);
                        Unit unit110 = Unit.a;
                    } else {
                        if (h99Var instanceof g99) {
                            throw yjx.p(wceVar, 1174176597, false);
                        }
                        wceVar.F0(1174188057);
                        int i219 = i21;
                        f5 = f4;
                        g99 g99Var7 = (g99) h99Var;
                        if ((i22 & 3670016) == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i23 = i22 & 14;
                        if (i23 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z2 | z3;
                        objO0 = wceVar.o0();
                        if (z4) {
                            function7 = function9;
                            final byte b115 = 0;
                            objO0 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b115) {
                                        case 0:
                                            function7.invoke(h99Var);
                                            break;
                                        default:
                                            function7.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO0);
                        } else {
                            function7 = function9;
                            final byte b116 = 0;
                            objO0 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b116) {
                                        case 0:
                                            function7.invoke(h99Var);
                                            break;
                                        default:
                                            function7.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO0);
                        }
                        Function0 function16 = (Function0) objO0;
                        if ((i22 & 29360128) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i23 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z5 | z6;
                        objO1 = wceVar.o0();
                        if (z7) {
                            final byte b117 = 1;
                            objO1 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b117) {
                                        case 0:
                                            function6.invoke(h99Var);
                                            break;
                                        default:
                                            function6.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO1);
                        } else {
                            final byte b118 = 1;
                            objO1 = new Function0() { // from class: z89
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (b118) {
                                        case 0:
                                            function6.invoke(h99Var);
                                            break;
                                        default:
                                            function6.invoke(h99Var);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO1);
                        }
                        int i2110 = i22 >> 9;
                        sao.g(g99Var7, function0, null, function16, (Function0) objO1, str5, str6, f5, wceVar, (i22 & 126) | (458752 & i2110) | (i2110 & 3670016) | ((i219 << 21) & 29360128));
                        wceVar.w(false);
                        Unit unit111 = Unit.a;
                    }
                    y3eVar2 = y3eVar;
                    y3eVar2.invoke(fk3.a, wceVar, 54);
                    wceVar.w(true);
                    str4 = str5;
                    str3 = str6;
                    f3 = f5;
                    o7lVar5 = o7lVar14;
                    o7lVar6 = o7lVar7;
                }
                function7 = function9;
                f5 = f4;
                y3eVar2 = y3eVar;
                y3eVar2.invoke(fk3.a, wceVar, 54);
                wceVar.w(true);
                str4 = str5;
                str3 = str6;
                f3 = f5;
                o7lVar5 = o7lVar14;
                o7lVar6 = o7lVar7;
            } else {
                y3eVar2 = y3eVar;
                wceVar.w0();
                str3 = str2;
                o7lVar5 = o7lVar3;
                o7lVar6 = o7lVar4;
                function6 = function5;
                function7 = function4;
                str4 = str;
                f3 = f2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: a99
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        u8o.f(h99Var, function0, function1, o7lVar5, o7lVar6, y3eVar2, function7, function6, str4, str3, f3, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i16 |= 805306368;
        i19 = i3 & 1024;
        if (i19 != 0) {
            i21 = 6;
            i20 = i19;
        } else {
            i20 = i19;
            if (wceVar.e(f2)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
        }
        b2 = 0;
        if ((i16 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (wceVar.t0(i16 & 1, z)) {
            o7lVar7 = l7l.b;
            if (i24 != 0) {
                o7lVar3 = o7lVar7;
            }
            if (i5 == 0) {
                o7lVar7 = o7lVar4;
            }
            pk5Var = qk5.a;
            if (i8 != 0) {
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new y89(b2);
                    wceVar.R0(objO3);
                }
                function8 = (Function1) objO3;
            } else {
                function8 = function4;
            }
            if (i11 != 0) {
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new y89((byte) 1);
                    wceVar.R0(objO2);
                }
                function6 = (Function1) objO2;
            } else {
                function6 = function5;
            }
            i22 = i16;
            if (i14 != 0) {
                str5 = null;
            } else {
                str5 = str;
            }
            if (i17 != 0) {
                str6 = null;
            } else {
                str6 = str2;
            }
            if (i20 != 0) {
                f4 = 1.0f;
            } else {
                f4 = f2;
            }
            o7l o7lVarD8 = phw.d(jq6.n(f4, e78.T(o7lVar3, "trail_details_static_map"), false), 1.0f);
            mok mokVarC8 = rj3.c(jy9.c, false);
            function9 = function8;
            int iHashCode8 = Long.hashCode(wceVar.T);
            q2q q2qVarP8 = wceVar.p();
            o7l o7lVarF8 = e78.F(wceVar, o7lVarD8);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            o7l o7lVar15 = o7lVar3;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC8, ik5.g);
            h7z.f(wceVar, q2qVarP8, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode8), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF8, ik5.d);
            if (h99Var instanceof f99) {
                wceVar.F0(1174178103);
                hvo.f(f4, (i21 << 3) & SyslogConstants.LOG_ALERT, wceVar, null);
                wceVar.w(false);
                Unit unit112 = Unit.a;
            } else {
                if (h99Var instanceof e99) {
                    wceVar.F0(1174181672);
                    o2o.e(((i22 >> 6) & 14) | ((i22 >> 9) & SyslogConstants.LOG_ALERT), wceVar, o7lVar7, function1);
                    wceVar.w(false);
                    Unit unit113 = Unit.a;
                } else {
                    if (h99Var instanceof g99) {
                        throw yjx.p(wceVar, 1174176597, false);
                    }
                    wceVar.F0(1174188057);
                    int i2111 = i21;
                    f5 = f4;
                    g99 g99Var8 = (g99) h99Var;
                    if ((i22 & 3670016) == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i23 = i22 & 14;
                    if (i23 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO0 = wceVar.o0();
                    if (z4) {
                        function7 = function9;
                        final byte b119 = 0;
                        objO0 = new Function0() { // from class: z89
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b119) {
                                    case 0:
                                        function7.invoke(h99Var);
                                        break;
                                    default:
                                        function7.invoke(h99Var);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO0);
                    } else {
                        function7 = function9;
                        final byte b1110 = 0;
                        objO0 = new Function0() { // from class: z89
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b1110) {
                                    case 0:
                                        function7.invoke(h99Var);
                                        break;
                                    default:
                                        function7.invoke(h99Var);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO0);
                    }
                    Function0 function17 = (Function0) objO0;
                    if ((i22 & 29360128) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (i23 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z5 | z6;
                    objO1 = wceVar.o0();
                    if (z7) {
                        final byte b1111 = 1;
                        objO1 = new Function0() { // from class: z89
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b1111) {
                                    case 0:
                                        function6.invoke(h99Var);
                                        break;
                                    default:
                                        function6.invoke(h99Var);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO1);
                    } else {
                        final byte b1112 = 1;
                        objO1 = new Function0() { // from class: z89
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b1112) {
                                    case 0:
                                        function6.invoke(h99Var);
                                        break;
                                    default:
                                        function6.invoke(h99Var);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO1);
                    }
                    int i2112 = i22 >> 9;
                    sao.g(g99Var8, function0, null, function17, (Function0) objO1, str5, str6, f5, wceVar, (i22 & 126) | (458752 & i2112) | (i2112 & 3670016) | ((i2111 << 21) & 29360128));
                    wceVar.w(false);
                    Unit unit114 = Unit.a;
                }
                y3eVar2 = y3eVar;
                y3eVar2.invoke(fk3.a, wceVar, 54);
                wceVar.w(true);
                str4 = str5;
                str3 = str6;
                f3 = f5;
                o7lVar5 = o7lVar15;
                o7lVar6 = o7lVar7;
            }
            function7 = function9;
            f5 = f4;
            y3eVar2 = y3eVar;
            y3eVar2.invoke(fk3.a, wceVar, 54);
            wceVar.w(true);
            str4 = str5;
            str3 = str6;
            f3 = f5;
            o7lVar5 = o7lVar15;
            o7lVar6 = o7lVar7;
        } else {
            y3eVar2 = y3eVar;
            wceVar.w0();
            str3 = str2;
            o7lVar5 = o7lVar3;
            o7lVar6 = o7lVar4;
            function6 = function5;
            function7 = function4;
            str4 = str;
            f3 = f2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: a99
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    u8o.f(h99Var, function0, function1, o7lVar5, o7lVar6, y3eVar2, function7, function6, str4, str3, f3, (rk5) obj, iI0, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(String str, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        tfx tfxVar;
        tfx tfxVar2;
        str.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2100431369);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (z) {
                wceVar.F0(120088999);
                mx8 mx8Var = zfx.a;
                tfxVar = l29.d;
            } else {
                wceVar.F0(120090919);
                mx8 mx8Var2 = zfx.a;
                tfxVar = d19.d;
            }
            long jD = tfxVar.d(wceVar);
            wceVar.w(false);
            if (z) {
                wceVar.F0(120094311);
                tfxVar2 = ry8.d;
            } else {
                wceVar.F0(120096199);
                tfxVar2 = py8.d;
            }
            long jD2 = tfxVar2.d(wceVar);
            wceVar.w(false);
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            float f2 = y29.l;
            o7l o7lVarC = androidx.compose.foundation.b.c(uq50.m(yg8.n(hzg.i(o7lVarE, pwt.b(f2)), jD2, bb20.k), 1.0f, jD, pwt.b(f2)), false, null, null, function0, 15);
            float f3 = y29.E;
            o7l o7lVarG0 = ut3.G0(o7lVarC, f3, f3);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.J(new apy(str), null, new uhy(3), l29.d, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 994);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nu(str, z, function0, i2, (byte) 0);
        }
    }

    public static final void h(a7y a7yVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        a7yVar.getClass();
        String str = a7yVar.c;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2944421);
        int i3 = (wceVar.h(a7yVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            wceVar.F0(-459620392);
            iym.i(a7yVar.a, str, function1, wceVar, i3 & 896);
            e78.d(wceVar, phw.n(l7l.b, 16.0f));
            sao.k(0, wceVar, new uvh(1.0f, true), str, a7yVar.d);
            if (a7yVar.e) {
                wceVar.F0(484079338);
                o2o.f(a7yVar.g, i3 & SyslogConstants.LOG_ALERT, wceVar, null, function0);
                wceVar.w(false);
            } else {
                wceVar.F0(484233098);
                wceVar.w(false);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) a7yVar, function0, function1, o7lVar, i2, (byte) 5);
        }
    }

    public static final void i(m1i m1iVar, i8e i8eVar, gh5 gh5Var, gh5 gh5Var2, float f2, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar;
        i8eVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1256866185);
        int i3 = i2 | (wceVar2.j(m1iVar) ? 4 : 2) | (wceVar2.f(i8eVar.ordinal()) ? 32 : 16) | (wceVar2.e(f2) ? 16384 : 8192) | (wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        boolean z = true;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            c1j c1jVar = m1iVar.e().a;
            if (c1jVar != null) {
                if (c1jVar instanceof a1j) {
                    wceVar2.F0(-962579792);
                    p(i8eVar, wceVar2, (i3 >> 3) & 14);
                    wceVar2.w(false);
                } else if (c1jVar instanceof z0j) {
                    wceVar2.F0(-962577959);
                    if ((i3 & 14) != 4 && !wceVar2.j(m1iVar)) {
                        z = false;
                    }
                    Object objO0 = wceVar2.o0();
                    if (z || objO0 == qk5.a) {
                        q2e q2eVar = new q2e(0, m1iVar, m1i.class, "refresh", "refresh()V", 0, (byte) 6);
                        wceVar2.R0(q2eVar);
                        objO0 = q2eVar;
                    }
                    s7j.r((Function0) ((dfh) objO0), wceVar2, 0);
                    wceVar2.w(false);
                } else if (c1jVar instanceof b1j) {
                    wceVar2.F0(-962574447);
                    wceVar = wceVar2;
                    d(m1iVar, i8eVar, gh5Var, gh5Var2, f2, function1, wceVar, (i3 & 14) | 8 | (i3 & SyslogConstants.LOG_ALERT) | 3456 | (57344 & i3) | (i3 & 458752));
                    wceVar.w(false);
                }
                wceVar = wceVar2;
            }
            throw yjx.p(wceVar2, -962581571, false);
        }
        wceVar = wceVar2;
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new u9e(m1iVar, i8eVar, gh5Var, gh5Var2, f2, function1, i2, (byte) 0);
        }
    }

    public static final void j(boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Function0 function2;
        Function0 function3;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(83393551);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function2 = function0;
            i3 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i2 & 384) == 0) {
            function3 = function1;
            i3 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        int i4 = i3 | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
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
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ki7(uhlVar, (byte) 23);
                wceVar.R0(objO1);
            }
            vlfVar.r(fx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) objO1, wceVar, 100859904, 216);
            wceVar = wceVar;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new ki7(uhlVar, (byte) 24);
                wceVar.R0(objO2);
            }
            k71.a(zBooleanValue, (Function0) objO2, yg8.n(l7lVar, py8.d.d(wceVar), bb20.k), 0L, null, null, szr.K(-1810237496, wceVar, new ml((byte) 6, (b4e) function2, (Object) function3, (Object) uhlVar, z)), wceVar, 1572912, 56);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t6f(z, function0, function1, o7lVar2, i2, (byte) 0);
        }
    }

    public static final void k(String str, String str2, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1644654210);
        int i3 = (wceVar.h(str) ? 4 : 2) | i2 | (wceVar.h(str2) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.J(dpy.f(str), ut3.J0(l7lVar, 0.0f, 0.0f, 8.0f, 0.0f, 11), null, null, null, 0, 0, null, null, null, wceVar, 48, 1020);
            vlfVar.I(dpy.f(str2), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uoh((byte) 0, i2, str, str2);
        }
    }

    public static final void l(os1 os1Var, rk5 rk5Var, int i2) {
        os1Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(763511091);
        int i3 = (i2 & 6) == 0 ? (wceVar.h(os1Var) ? 4 : 2) | i2 : i2;
        if (!wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            wceVar.w0();
        } else if (os1Var.e()) {
            wceVar.F0(-387736632);
            j42 j42Var = new j42(8.0f, true, new b31((byte) 25));
            o7l o7lVarE = phw.e(ut3.F0(l7l.b, 16.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarE, vz4.c(py8.d.d(wceVar), 0.5f), bb20.k), 8.0f);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 6);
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
            wceVar.F0(1557666237);
            for (Pair pair : os1Var.getContent().b) {
                k((String) pair.b, (String) pair.c, wceVar, 0);
            }
            jwo.r(wceVar, false, true, false);
        } else {
            wceVar.F0(-387201169);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(os1Var, i2, (byte) 16);
        }
    }

    public static final void m(efi efiVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2010648098);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(efiVar) : wceVar.j(efiVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            o7lVar2 = l7l.b;
            o7l o7lVarW = phw.w(phw.n(o7lVar2, 96.0f), 1);
            mok mokVarC = rj3.c(jy9.h, false);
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
            p45.c(hj30.K(context, efiVar.b, efiVar.c), uq50.d0(wceVar, R.string.saved_list_completion_sheet_badge_content_description), hzg.i(phw.n(o7lVar2, 96.0f), pwt.b(y29.m)), null, ofj.g, wceVar, 1572864, 4024);
            m8g m8gVar = m8g.Large;
            o7l o7lVarN = phw.n(ln1.q0(o7lVar2, m8gVar.mo568getMeasurementD9Ej5fM() / 2.0f, 0.0f, 2), m8gVar.mo568getMeasurementD9Ej5fM());
            mok mokVarC2 = rj3.c(jy9.g, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            o7l o7lVarI = hzg.i(phw.n(o7lVar2, m8gVar.mo568getMeasurementD9Ej5fM() - 8.0f), pwt.a);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarI, py8.d.d(wceVar), bb20.k), wceVar, 0);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.h(bx8.t, uq50.d0(wceVar, R.string.saved_list_completion_sheet_badge_content_description), null, m8gVar, jz8.d, wceVar, 3072, 4);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(efiVar, o7lVar2, i2, (byte) 10);
        }
    }

    public static final void n(efi efiVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        efiVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1586336214);
        int i3 = i2 | (wceVar2.h(efiVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar2.t0(i4 & 1, (i4 & 147) != 146)) {
            egc egcVar = egc.w;
            f7w f7wVar = f7w.Expanded;
            Map mapE = sjk.e(new Pair(f7wVar, new l6w(516.0f)), new Pair(f7w.Hidden, m6w.b));
            o7lVar2 = l7l.b;
            wceVar = wceVar2;
            egcVar.j(o7lVar2, szr.K(3354738, wceVar2, new sbe(efiVar, function0, (byte) 10)), mapE, false, f7wVar, null, null, null, null, null, function0, null, null, wceVar, 24630, (i4 >> 3) & 14, 7144);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((Object) efiVar, (b4e) function0, o7lVar2, i2, (byte) 5);
        }
    }

    public static final void o(efi efiVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1044938977);
        int i3 = i2 | (wceVar.h(efiVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarE, f2, 0.0f, 2);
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
            e78.d(wceVar, phw.g(l7lVar, y29.E));
            m(efiVar, null, wceVar, i3 & 14);
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.saved_list_completion_sheet_title);
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar, null, new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.g(l7lVar, y29.D));
            vlfVar.I(dpy.e(R.string.saved_list_completion_sheet_body, efiVar.a), null, new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.g(l7lVar, f2));
            d3j.j(new iir(efiVar.d, efiVar.e, vhr.a, false), null, wceVar, 8, 2);
            e78.d(wceVar, phw.g(l7lVar, f2));
            jy9.r.E(new bpy(R.string.saved_list_completion_sheet_keep_exploring), new bpy(R.string.saved_list_completion_sheet_keep_exploring), function0, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i3 << 3) & 896) | 3072, 4080);
            wceVar = wceVar;
            jwo.t(l7lVar, f2, wceVar, true);
            obj = l7lVar;
        } else {
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(efiVar, function0, obj, i2, (byte) 21);
        }
    }

    public static final void p(i8e i8eVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(799371867);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i8eVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            int i4 = y9e.a[i8eVar.ordinal()];
            if (i4 == 1) {
                wceVar.F0(-602778289);
                a3j.e(mwr.L(wceVar), 0, 0, 2, wceVar);
                wceVar.w(false);
            } else {
                if (i4 != 2) {
                    throw yjx.p(wceVar, -602779601, false);
                }
                wceVar.F0(-602775480);
                x2j.h(4.0f, 2, 8, 54, wceVar);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v9e(i8eVar, i2, b2);
        }
    }

    public static final void q(x8g x8gVar, m8g m8gVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        m8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1244151859);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.f(m8gVar.ordinal()) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVarI = hzg.i(phw.n(o7lVar, m8gVar.mo568getMeasurementD9Ej5fM()), pwt.a);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI, vy8.d.d(wceVar), bb20.k);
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
            ofj.p.h(x8gVar, null, null, m8g.ExtraSmall, x09.d, wceVar, (i4 & 14) | 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 2, i2, i3, o7lVar2, (Object) x8gVar, (Object) m8gVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static final void r(long j2, final x8g x8gVar, final m8g m8gVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        final byte b2;
        final byte b3;
        boolean z;
        wce wceVar;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        Context context;
        int iO;
        boolean z2;
        boolean zF;
        Object objO0;
        m8gVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-80437861);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.g(j2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(x8gVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.f(m8gVar.ordinal()) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            b2 = 0;
            b3 = 1;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                iO = u84.O(m8gVar.mo568getMeasurementD9Ej5fM(), wceVar2);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zF = z2 | wceVar2.f(iO);
                objO0 = wceVar2.o0();
                if (zF || objO0 == qk5.a) {
                    objO0 = zti.I(context, j2, iO);
                    wceVar2.R0(objO0);
                }
                o7l o7lVarI = hzg.i(phw.n(o7lVar4, m8gVar.mo568getMeasurementD9Ej5fM()), pwt.a);
                pcg pcgVar = new pcg(context);
                pcgVar.c = (String) objO0;
                pcgVar.e(iO, iO);
                wceVar = wceVar2;
                thj.s(pcgVar.a(), uq50.d0(wceVar2, R.string.turn_by_turn_poi_content_description), o7lVarI, szr.K(-514340556, wceVar2, new a4e() { // from class: n17
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        f2s f2sVar = (f2s) obj;
                        switch (b2) {
                            case 0:
                                rk5 rk5Var2 = (rk5) obj3;
                                int iA = sh5.a((Integer) obj4, f2sVar, (j72) obj2);
                                wce wceVar3 = (wce) rk5Var2;
                                if (wceVar3.t0(iA & 1, (iA & 129) != 128)) {
                                    u8o.q(x8gVar, m8gVar, null, wceVar3, 0, 4);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            default:
                                rk5 rk5Var3 = (rk5) obj3;
                                int iD = cy3.d((Integer) obj4, f2sVar, (i72) obj2);
                                wce wceVar4 = (wce) rk5Var3;
                                if (wceVar4.t0(iD & 1, (iD & 129) != 128)) {
                                    u8o.q(x8gVar, m8gVar, null, wceVar4, 0, 4);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), null, szr.K(-2140190018, wceVar2, new a4e() { // from class: n17
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        f2s f2sVar = (f2s) obj;
                        switch (b3) {
                            case 0:
                                rk5 rk5Var2 = (rk5) obj3;
                                int iA = sh5.a((Integer) obj4, f2sVar, (j72) obj2);
                                wce wceVar3 = (wce) rk5Var2;
                                if (wceVar3.t0(iA & 1, (iA & 129) != 128)) {
                                    u8o.q(x8gVar, m8gVar, null, wceVar3, 0, 4);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                            default:
                                rk5 rk5Var3 = (rk5) obj3;
                                int iD = cy3.d((Integer) obj4, f2sVar, (i72) obj2);
                                wce wceVar4 = (wce) rk5Var3;
                                if (wceVar4.t0(iD & 1, (iD & 129) != 128)) {
                                    u8o.q(x8gVar, m8gVar, null, wceVar4, 0, 4);
                                } else {
                                    wceVar4.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), null, null, null, ofj.g, wceVar, 1597440, 48, 128936);
                o7lVar3 = o7lVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new sc1(j2, x8gVar, m8gVar, o7lVar3, i2, i3);
            }
        }
        i4 |= 3072;
        o7lVar2 = o7lVar;
        b2 = 0;
        b3 = 1;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            if (i5 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            iO = u84.O(m8gVar.mo568getMeasurementD9Ej5fM(), wceVar2);
            if ((i4 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zF = z2 | wceVar2.f(iO);
            objO0 = wceVar2.o0();
            if (zF) {
                objO0 = zti.I(context, j2, iO);
                wceVar2.R0(objO0);
            } else {
                objO0 = zti.I(context, j2, iO);
                wceVar2.R0(objO0);
            }
            o7l o7lVarI2 = hzg.i(phw.n(o7lVar4, m8gVar.mo568getMeasurementD9Ej5fM()), pwt.a);
            pcg pcgVar2 = new pcg(context);
            pcgVar2.c = (String) objO0;
            pcgVar2.e(iO, iO);
            wceVar = wceVar2;
            thj.s(pcgVar2.a(), uq50.d0(wceVar2, R.string.turn_by_turn_poi_content_description), o7lVarI2, szr.K(-514340556, wceVar2, new a4e() { // from class: n17
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    f2s f2sVar = (f2s) obj;
                    switch (b2) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj3;
                            int iA = sh5.a((Integer) obj4, f2sVar, (j72) obj2);
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iA & 1, (iA & 129) != 128)) {
                                u8o.q(x8gVar, m8gVar, null, wceVar3, 0, 4);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj3;
                            int iD = cy3.d((Integer) obj4, f2sVar, (i72) obj2);
                            wce wceVar4 = (wce) rk5Var3;
                            if (wceVar4.t0(iD & 1, (iD & 129) != 128)) {
                                u8o.q(x8gVar, m8gVar, null, wceVar4, 0, 4);
                            } else {
                                wceVar4.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), null, szr.K(-2140190018, wceVar2, new a4e() { // from class: n17
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    f2s f2sVar = (f2s) obj;
                    switch (b3) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj3;
                            int iA = sh5.a((Integer) obj4, f2sVar, (j72) obj2);
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iA & 1, (iA & 129) != 128)) {
                                u8o.q(x8gVar, m8gVar, null, wceVar3, 0, 4);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj3;
                            int iD = cy3.d((Integer) obj4, f2sVar, (i72) obj2);
                            wce wceVar4 = (wce) rk5Var3;
                            if (wceVar4.t0(iD & 1, (iD & 129) != 128)) {
                                u8o.q(x8gVar, m8gVar, null, wceVar4, 0, 4);
                            } else {
                                wceVar4.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), null, null, null, ofj.g, wceVar, 1597440, 48, 128936);
            o7lVar3 = o7lVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sc1(j2, x8gVar, m8gVar, o7lVar3, i2, i3);
        }
    }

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
    public static final void s(tfg tfgVar, Set set, Function1 function1, rk5 rk5Var, int i2) {
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-828583045);
        int i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2 | (wceVar.h(set) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = b.d(tfgVar, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            boolean z2 = (i4 == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = b.d(isg.d0(set), vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            e78.d(wceVar, phw.g(l7l.b, y29.k));
            egc egcVar = egc.j;
            tfg tfgVar2 = (tfg) uhlVar.getValue();
            bgg bggVar = (bgg) uhlVar2.getValue();
            boolean zH = wceVar.h(uhlVar2) | ((i3 & 896) == 256);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new ou(uhlVar2, function1, b2);
                wceVar.R0(objO2);
            }
            egcVar.r(tfgVar2, null, (Function1) objO2, bggVar, a9g.b, wceVar, 196608, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) tfgVar, (Object) set, (Object) function1, i2, (byte) 4);
        }
    }

    public static final void t(ke20 ke20Var, cjg cjgVar, lbo lboVar, bjg bjgVar, kz2 kz2Var, long j2) {
        float fIntBitsToFloat;
        ygl yglVar = (ygl) kz2Var.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cjgVar.c >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (cjgVar.c & 4294967295L));
        if (x(cjgVar)) {
            kz2Var.c = 0;
            yglVar.d();
        }
        if (!y(cjgVar) && !x(cjgVar)) {
            if (yglVar.b == 3) {
                int i2 = kz2Var.c;
                kz2Var.c = i2 + 1;
                yglVar.p(i2, cjgVar);
            } else {
                yglVar.a(cjgVar);
            }
            if (kz2Var.c == 3) {
                kz2Var.c = 0;
            }
            Object[] objArr = yglVar.a;
            int i3 = yglVar.b;
            float fIntBitsToFloat4 = 0.0f;
            for (int i4 = 0; i4 < i3; i4++) {
                fIntBitsToFloat4 += Float.intBitsToFloat((int) (((cjg) objArr[i4]).c >> 32));
            }
            int i5 = yglVar.b;
            fIntBitsToFloat2 = fIntBitsToFloat4 / i5;
            Object[] objArr2 = yglVar.a;
            float fIntBitsToFloat5 = 0.0f;
            for (int i6 = 0; i6 < i5; i6++) {
                fIntBitsToFloat5 += Float.intBitsToFloat((int) (((cjg) objArr2[i6]).c & 4294967295L));
            }
            fIntBitsToFloat3 = fIntBitsToFloat5 / yglVar.b;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        if (lboVar != null) {
            int i7 = bjgVar.a;
            if (i7 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            } else if (i7 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            jFloatToRawIntBits = lboVar == lbo.Horizontal ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) : (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        ke20Var.a.g(cjgVar.b, z1o.i(jFloatToRawIntBits, j2));
    }

    public static final o7l v(o7l o7lVar, fc3 fc3Var) {
        o7lVar.getClass();
        fc3Var.getClass();
        return o7lVar.d(yg8.y(o7lVar, new w1(fc3Var, (byte) 25)));
    }

    public static v8o w() {
        if (v8o.d) {
            return new v8o();
        }
        return null;
    }

    public static final boolean x(cjg cjgVar) {
        return !cjgVar.h && cjgVar.d;
    }

    public static final boolean y(cjg cjgVar) {
        return cjgVar.h && !cjgVar.d;
    }

    public static final mr4 z() {
        CoroutineContext coroutineContext;
        try {
            pi9 pi9Var = pi9.a;
            coroutineContext = boj.a.e;
        } catch (IllegalStateException unused) {
            coroutineContext = h.b;
        } catch (v6n unused2) {
            coroutineContext = h.b;
        }
        return new mr4(coroutineContext.plus(ln1.f()));
    }

    public String toString() {
        switch (this.a) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return u();
            default:
                return super.toString();
        }
    }

    public abstract String u();
}
