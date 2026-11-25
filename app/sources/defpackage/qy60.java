package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import com.google.android.gms.common.a;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzbe;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzon;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qy60 extends vp60 {
    public static final String[] k = {"firebase_", "google_", "ga_"};
    public static final String[] l = {"_err"};
    public SecureRandom e;
    public final AtomicLong f;
    public int g;
    public uok h;
    public Boolean i;
    public Integer j;

    public qy60(ln60 ln60Var) {
        super(ln60Var);
        this.j = null;
        this.f = new AtomicLong(0L);
    }

    public static int D1() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    public static boolean D2(Context context) {
        ActivityInfo receiverInfo;
        cn1.x(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean E2(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static boolean F2(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean I2(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            cn1.x(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty || !zIsEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static boolean J2(String str, String[] strArr) {
        cn1.x(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] L2(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static boolean N2(Context context) {
        ServiceInfo serviceInfo;
        cn1.x(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static ArrayList Q2(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzae zzaeVar = (zzae) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", zzaeVar.b);
            bundle.putString("origin", zzaeVar.c);
            bundle.putLong("creation_timestamp", zzaeVar.e);
            bundle.putString("name", zzaeVar.d.c);
            Object objB = zzaeVar.d.b();
            cn1.x(objB);
            nz50.b(bundle, objB);
            bundle.putBoolean("active", zzaeVar.f);
            String str = zzaeVar.g;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzbf zzbfVar = zzaeVar.h;
            if (zzbfVar != null) {
                bundle.putString("timed_out_event_name", zzbfVar.b);
                zzbe zzbeVar = zzbfVar.c;
                if (zzbeVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbeVar.e0());
                }
            }
            bundle.putLong("trigger_timeout", zzaeVar.i);
            zzbf zzbfVar2 = zzaeVar.j;
            if (zzbfVar2 != null) {
                bundle.putString("triggered_event_name", zzbfVar2.b);
                zzbe zzbeVar2 = zzbfVar2.c;
                if (zzbeVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbeVar2.e0());
                }
            }
            bundle.putLong("triggered_timestamp", zzaeVar.d.d);
            bundle.putLong("time_to_live", zzaeVar.k);
            zzbf zzbfVar3 = zzaeVar.l;
            if (zzbfVar3 != null) {
                bundle.putString("expired_event_name", zzbfVar3.b);
                zzbe zzbeVar3 = zzbfVar3.c;
                if (zzbeVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbeVar3.e0());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean R2(int i, Bundle bundle) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    public static boolean Z2(String str) {
        String str2 = (String) se40.z0.a(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    public static boolean a3(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static long b2(zzbe zzbeVar) {
        long length = 0;
        if (zzbeVar == null) {
            return 0L;
        }
        Bundle bundle = zzbeVar.b;
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            Object obj = bundle.get(it.next());
            if (obj instanceof Parcelable[]) {
                length += (long) ((Parcelable[]) obj).length;
            }
        }
        return length;
    }

    public static boolean b3(String str) {
        cn1.u(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static long c2(byte[] bArr) {
        cn1.x(bArr);
        int i = 0;
        cn1.A(bArr.length > 0);
        long j = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j += (((long) bArr[length]) & 255) << i;
            i += 8;
        }
        return j;
    }

    public static int d3(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return "_lgclid".equals(str) ? 100 : 36;
    }

    public static Bundle f2(List list) {
        Bundle bundle = new Bundle();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzon zzonVar = (zzon) it.next();
                String str = zzonVar.f;
                String str2 = zzonVar.c;
                if (str != null) {
                    bundle.putString(str2, str);
                } else {
                    Long l2 = zzonVar.e;
                    if (l2 != null) {
                        bundle.putLong(str2, l2.longValue());
                    } else {
                        Double d = zzonVar.h;
                        if (d != null) {
                            bundle.putDouble(str2, d.doubleValue());
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static MessageDigest g3() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static String j2(int i, String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return str.substring(0, str.offsetByCodePoints(0, i)).concat("...");
        }
        return null;
    }

    public static void l2(Bundle bundle, int i, String str, Object obj) {
        if (R2(i, bundle)) {
            bundle.putString("_ev", j2(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static void x2(du60 du60Var, Bundle bundle, boolean z) {
        if (bundle == null || du60Var == null || (bundle.containsKey("_sc") && !z)) {
            if (bundle != null && du60Var == null && z) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = du60Var.a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = du60Var.b;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", du60Var.c);
    }

    public static void y2(oy60 oy60Var, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        R2(i, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        oy60Var.g(str, "_err", bundle);
    }

    public final boolean A2(double d, String str) {
        try {
            SharedPreferences.Editor editorEdit = ((ln60) this.c).b.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            editorEdit.putString("deeplink", str);
            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(d));
            return editorEdit.commit();
        } catch (RuntimeException e) {
            j().h.a(e, "Failed to persist Deferred Deep Link. exception");
            return false;
        }
    }

    public final boolean B2(int i, String str, String str2) {
        if (str2 == null) {
            j().j.a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        j().j.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    public final boolean G2(String str, String str2) {
        ln60 ln60Var = (ln60) this.c;
        if (!TextUtils.isEmpty(str)) {
            cn1.x(str);
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (TextUtils.isEmpty(ln60Var.c)) {
                j().j.a(qc60.a2(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
                return false;
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                cn1.x(str2);
                if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                    return true;
                }
                j().j.a(qc60.a2(str2), "Invalid admob_app_id. Analytics disabled.");
                return false;
            }
            if (TextUtils.isEmpty(ln60Var.c)) {
                j().j.b("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
        }
        return false;
    }

    public final boolean H2(String str, String str2, int i, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        if (strValueOf.codePointCount(0, strValueOf.length()) <= i) {
            return true;
        }
        j().m.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
        return false;
    }

    public final boolean K2(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            j().j.a(str, "Name is required and can't be null. Type");
            return false;
        }
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(k[i])) {
                j().j.c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !J2(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && J2(str2, strArr2)) {
            return true;
        }
        j().j.c("Name is reserved. Type, name", str, str2);
        return false;
    }

    @Override // defpackage.x0
    public final long M1() {
        long andIncrement;
        long j;
        long j2 = this.f.get();
        AtomicLong atomicLong = this.f;
        if (j2 != 0) {
            synchronized (atomicLong) {
                this.f.compareAndSet(-1L, 1L);
                andIncrement = this.f.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNanoTime = System.nanoTime();
            ((ln60) this.c).o.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i = this.g + 1;
            this.g = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    public final boolean M2(int i) {
        Boolean bool = ((ln60) this.c).q().g;
        if (f() < i / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int O2(String str) {
        if (!T2("user property", str)) {
            return 6;
        }
        if (K2("user property", u84.r, null, str)) {
            return !B2(24, "user property", str) ? 6 : 0;
        }
        return 15;
    }

    public final Object P2(Object obj, String str) {
        ln60 ln60Var = (ln60) this.c;
        int iMax = 500;
        if ("_ev".equals(str)) {
            ln60Var.h.getClass();
            return i2(Math.max(500, 256), obj, true, true);
        }
        if (a3(str)) {
            ln60Var.h.getClass();
            iMax = Math.max(500, 256);
        } else {
            ln60Var.h.getClass();
        }
        return i2(iMax, obj, false, true);
    }

    public final boolean S2(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoC = va30.a(context).c(64, str);
            if (packageInfoC == null || (signatureArr = packageInfoC.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            j().h.a(e, "Package name not found");
            return true;
        } catch (CertificateException e2) {
            j().h.a(e2, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean T2(String str, String str2) {
        if (str2 == null) {
            j().j.a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            j().j.a(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            j().j.c("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                j().j.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final Object V2(Object obj, String str) {
        return "_ldl".equals(str) ? i2(d3(str), obj, true, false) : i2(d3(str), obj, false, false);
    }

    public final boolean W2(String str, String str2) {
        if (str2 == null) {
            j().j.a(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            j().j.a(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            j().j.c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                j().j.c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    @Override // defpackage.vp60
    public final boolean X1() {
        return true;
    }

    public final boolean X2(String str, String str2) {
        uz60.a();
        ln60 ln60Var = (ln60) this.c;
        if (ln60Var.h.e2(null, se40.x0) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ln60Var.h.W1("debug.firebase.analytics.app").equals(str);
    }

    public final int Y1(Object obj, String str) {
        return "_ldl".equals(str) ? H2("user property referrer", str, d3(str), obj) : H2("user property", str, d3(str), obj) ? 0 : 7;
    }

    public final boolean Y2(String str) {
        S1();
        if (va30.a(((ln60) this.c).b).a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        j().o.a(str, "Permission not granted");
        return false;
    }

    public final int Z1(String str) {
        if (!T2("event", str)) {
            return 2;
        }
        if (K2("event", si3.k, si3.l, str)) {
            return !B2(40, "event", str) ? 2 : 0;
        }
        return 13;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    public final int a2(String str, String str2, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i;
        int size;
        ln60 ln60Var = (ln60) this.c;
        S1();
        int i2 = 0;
        if (!F2(obj)) {
            i = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!J2(str2, nw4.r)) {
                return 20;
            }
            ou60 ou60VarQ = ln60Var.q();
            ou60VarQ.S1();
            ou60VarQ.Y1();
            if (ou60VarQ.k2() && ou60VarQ.Q1().f() < 200900) {
                return 25;
            }
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i = 0;
            }
            if (size > 200) {
                j().m.d("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i = 17;
            } else {
                i = 0;
            }
        }
        int iMax = 500;
        if (a3(str) || a3(str2)) {
            ln60Var.h.getClass();
            iMax = Math.max(500, 256);
        } else {
            ln60Var.h.getClass();
        }
        if (!H2("param", str2, iMax, obj)) {
            if (!z2) {
                return 4;
            }
            if (obj instanceof Bundle) {
                p2(str, str2, (Bundle) obj, list, z);
                return i;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        j().m.c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
                        return 4;
                    }
                    p2(str, str2, (Bundle) parcelable, list, z);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    int i3 = i2 + 1;
                    if (!(obj2 instanceof Bundle)) {
                        j().m.c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str2);
                        return 4;
                    }
                    p2(str, str2, (Bundle) obj2, list, z);
                    i2 = i3;
                }
            }
        }
        return i;
    }

    public final boolean c3(String str) {
        List<ResolveInfo> listQueryIntentActivities;
        return (TextUtils.isEmpty(str) || (listQueryIntentActivities = ((ln60) this.c).b.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }

    public final Bundle d2(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objP2 = P2(bundle.get(str), str);
                if (objP2 == null) {
                    j().m.a(((ln60) this.c).n.f(str), "Param value can't be null");
                } else {
                    o2(bundle2, str, objP2);
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    public final Bundle e2(String str, Bundle bundle, List list, boolean z) {
        int i;
        int i2;
        qy60 qy60Var = this;
        ln60 ln60Var = (ln60) qy60Var.c;
        boolean zJ2 = J2(str, si3.n);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        wu30 wu30Var = ln60Var.h;
        o960 o960Var = ln60Var.n;
        int i3 = wu30Var.Q1().M2(201500000) ? 100 : 25;
        int i4 = 0;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str2)) {
                int i5 = 14;
                if (z) {
                    i = 0;
                } else if (!qy60Var.W2("event param", str2)) {
                    i = 3;
                } else if (!qy60Var.K2("event param", null, null, str2)) {
                    i = 14;
                } else if (qy60Var.B2(40, "event param", str2)) {
                    i = 0;
                } else {
                    i = 3;
                }
                if (i == 0) {
                    if (!qy60Var.T2("event param", str2)) {
                        i5 = 3;
                    } else if (qy60Var.K2("event param", null, null, str2)) {
                        if (qy60Var.B2(40, "event param", str2)) {
                            i5 = 0;
                        } else {
                            i5 = 3;
                        }
                    }
                    i2 = i5;
                } else {
                    i2 = i;
                }
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                l2(bundle2, i2, str2, i2 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int iA2 = qy60Var.a2(str, str2, bundle.get(str2), bundle2, list, z, zJ2);
                if (iA2 == 17) {
                    l2(bundle2, iA2, str2, Boolean.FALSE);
                } else if (iA2 != 0 && !"_ev".equals(str2)) {
                    l2(bundle2, iA2, iA2 == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (b3(str2) && (i4 = i4 + 1) > i3) {
                    j().j.c(d6e.h(i3, "Event can't contain more than ", " params"), o960Var.c(str), o960Var.a(bundle));
                    R2(5, bundle2);
                    bundle2.remove(str2);
                }
            }
            qy60Var = this;
        }
        return bundle2;
    }

    public final long e3() {
        long j;
        boolean zBooleanValue;
        Integer num;
        S1();
        ln60 ln60Var = (ln60) this.c;
        String strB2 = ln60Var.o().b2();
        Integer num2 = null;
        String str = (String) se40.d0.a(null);
        if (!str.equals("*") && !Arrays.asList(str.split(",")).contains(strB2)) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j = 8;
        } else {
            j = D1() < ((Integer) se40.X.a(null)).intValue() ? 16L : 0L;
        }
        if (!Y2("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j |= 2;
        }
        if (j == 0) {
            if (this.i != null) {
                zBooleanValue = this.i.booleanValue();
            } else {
                uok uokVarA = this.h;
                if (uokVarA == null) {
                    uokVarA = uok.a(ln60Var.b);
                    this.h = uokVarA;
                }
                zBooleanValue = false;
                if (uokVarA != null) {
                    try {
                        num = (Integer) uokVarA.b().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() == 1) {
                                    zBooleanValue = true;
                                }
                            } catch (InterruptedException e) {
                                e = e;
                                num2 = num;
                                j().k.a(e, "Measurement manager api exception");
                                this.i = Boolean.FALSE;
                                num = num2;
                            } catch (CancellationException e2) {
                                e = e2;
                                num2 = num;
                                j().k.a(e, "Measurement manager api exception");
                                this.i = Boolean.FALSE;
                                num = num2;
                            } catch (ExecutionException e3) {
                                e = e3;
                                num2 = num;
                                j().k.a(e, "Measurement manager api exception");
                                this.i = Boolean.FALSE;
                                num = num2;
                            } catch (TimeoutException e4) {
                                e = e4;
                                num2 = num;
                                j().k.a(e, "Measurement manager api exception");
                                this.i = Boolean.FALSE;
                                num = num2;
                            }
                        }
                        this.i = Boolean.valueOf(zBooleanValue);
                    } catch (InterruptedException e5) {
                        e = e5;
                    } catch (CancellationException e6) {
                        e = e6;
                    } catch (ExecutionException e7) {
                        e = e7;
                    } catch (TimeoutException e8) {
                        e = e8;
                    }
                    j().p.a(num, "Measurement manager api status result");
                    zBooleanValue = this.i.booleanValue();
                }
            }
            if (!zBooleanValue) {
                j |= 64;
            }
        }
        if (j == 0) {
            return 1L;
        }
        return j;
    }

    @Override // defpackage.x0
    public final int f() {
        Integer numValueOf = this.j;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(a.getInstance().getApkVersion(((ln60) this.c).b) / 1000);
            this.j = numValueOf;
        }
        return numValueOf.intValue();
    }

    public final String f3() {
        byte[] bArr = new byte[16];
        h3().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final Bundle g2(boolean z, Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                    queryParameter5 = z ? uri.getQueryParameter("gbraid") : null;
                    queryParameter6 = uri.getQueryParameter("utm_id");
                    queryParameter7 = uri.getQueryParameter("dclid");
                    queryParameter8 = uri.getQueryParameter("srsltid");
                    queryParameter9 = uri.getQueryParameter("sfmc_id");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                    queryParameter8 = null;
                    queryParameter9 = null;
                }
                if (!TextUtils.isEmpty(queryParameter) || !TextUtils.isEmpty(queryParameter2) || !TextUtils.isEmpty(queryParameter3) || !TextUtils.isEmpty(queryParameter4) || ((z && !TextUtils.isEmpty(queryParameter5)) || !TextUtils.isEmpty(queryParameter6) || !TextUtils.isEmpty(queryParameter7) || !TextUtils.isEmpty(queryParameter8) || !TextUtils.isEmpty(queryParameter9))) {
                    Bundle bundle = new Bundle();
                    if (!TextUtils.isEmpty(queryParameter)) {
                        bundle.putString("campaign", queryParameter);
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        bundle.putString("source", queryParameter2);
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        bundle.putString("medium", queryParameter3);
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        bundle.putString("gclid", queryParameter4);
                    }
                    if (z && !TextUtils.isEmpty(queryParameter5)) {
                        bundle.putString("gbraid", queryParameter5);
                    }
                    String queryParameter10 = uri.getQueryParameter("gad_source");
                    if (z && !TextUtils.isEmpty(queryParameter10)) {
                        bundle.putString("gad_source", queryParameter10);
                    }
                    String queryParameter11 = uri.getQueryParameter("utm_term");
                    if (!TextUtils.isEmpty(queryParameter11)) {
                        bundle.putString("term", queryParameter11);
                    }
                    String queryParameter12 = uri.getQueryParameter("utm_content");
                    if (!TextUtils.isEmpty(queryParameter12)) {
                        bundle.putString("content", queryParameter12);
                    }
                    String queryParameter13 = uri.getQueryParameter("aclid");
                    if (!TextUtils.isEmpty(queryParameter13)) {
                        bundle.putString("aclid", queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("cp1");
                    if (!TextUtils.isEmpty(queryParameter14)) {
                        bundle.putString("cp1", queryParameter14);
                    }
                    String queryParameter15 = uri.getQueryParameter("anid");
                    if (!TextUtils.isEmpty(queryParameter15)) {
                        bundle.putString("anid", queryParameter15);
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("campaign_id", queryParameter6);
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString("dclid", queryParameter7);
                    }
                    String queryParameter16 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter16)) {
                        bundle.putString("source_platform", queryParameter16);
                    }
                    String queryParameter17 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter17)) {
                        bundle.putString("creative_format", queryParameter17);
                    }
                    String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter18)) {
                        bundle.putString("marketing_tactic", queryParameter18);
                    }
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        bundle.putString("srsltid", queryParameter8);
                    }
                    if (!TextUtils.isEmpty(queryParameter9)) {
                        bundle.putString("sfmc_id", queryParameter9);
                    }
                    return bundle;
                }
            } catch (UnsupportedOperationException e) {
                j().k.a(e, "Install referrer url isn't a hierarchical URI");
                return null;
            }
        }
        return null;
    }

    public final zzbf h2(String str, Bundle bundle, String str2, long j, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (Z1(str) != 0) {
            j().h.a(((ln60) this.c).n.g(str), "Invalid conditional property event name");
            qfu.e();
            return null;
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleE2 = e2(str, bundle2, Collections.singletonList("_o"), true);
        if (z) {
            bundleE2 = d2(bundleE2);
        }
        cn1.x(bundleE2);
        return new zzbf(str, new zzbe(bundleE2), str2, j);
    }

    public final SecureRandom h3() {
        S1();
        SecureRandom secureRandom = this.e;
        if (secureRandom != null) {
            return secureRandom;
        }
        SecureRandom secureRandom2 = new SecureRandom();
        this.e = secureRandom2;
        return secureRandom2;
    }

    public final Object i2(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return j2(i, String.valueOf(obj), z);
        }
        if (!z2) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleD2 = d2((Bundle) parcelable);
                if (!bundleD2.isEmpty()) {
                    arrayList.add(bundleD2);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final void k2(ci ciVar, int i) {
        ln60 ln60Var = (ln60) this.c;
        Bundle bundle = (Bundle) ciVar.f;
        int i2 = 0;
        for (String str : new TreeSet(bundle.keySet())) {
            if (b3(str) && (i2 = i2 + 1) > i) {
                j().j.c(d6e.h(i, "Event can't contain more than ", " params"), ln60Var.n.c((String) ciVar.d), ln60Var.n.a(bundle));
                R2(5, bundle);
                bundle.remove(str);
            }
        }
    }

    public final void m2(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            j().k.a(Long.valueOf(j2), "Params already contained engagement");
        }
        bundle.putLong("_et", j + j2);
    }

    public final void n2(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                Q1().o2(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void o2(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            j().m.c("Not putting event parameter. Invalid value type. name, type", ((ln60) this.c).n.f(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    public final void p2(String str, String str2, Bundle bundle, List list, boolean z) {
        int i;
        int i2;
        int iA2;
        ln60 ln60Var = (ln60) this.c;
        wu30 wu30Var = ln60Var.h;
        o960 o960Var = ln60Var.n;
        int i3 = wu30Var.Q1().M2(231100000) ? 35 : 0;
        int i4 = 0;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str3)) {
                i = 14;
                if (z) {
                    i2 = 0;
                } else if (!W2("event param", str3)) {
                    i2 = 3;
                } else if (!K2("event param", null, null, str3)) {
                    i2 = 14;
                } else if (B2(40, "event param", str3)) {
                    i2 = 0;
                } else {
                    i2 = 3;
                }
                if (i2 != 0) {
                    i = i2;
                } else if (!T2("event param", str3)) {
                    i = 3;
                } else if (K2("event param", null, null, str3)) {
                    if (B2(40, "event param", str3)) {
                        i = 0;
                    } else {
                        i = 3;
                    }
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                l2(bundle, i, str3, i == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (F2(bundle.get(str3))) {
                    j().m.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    iA2 = 22;
                } else {
                    iA2 = a2(str, str3, bundle.get(str3), bundle, list, z, false);
                }
                if (iA2 != 0 && !"_ev".equals(str3)) {
                    l2(bundle, iA2, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (b3(str3) && !J2(str3, nw4.s)) {
                    i4++;
                    if (!M2(231100000)) {
                        j().j.c("Item array not supported on client's version of Google Play Services (Android Only)", o960Var.c(str), o960Var.a(bundle));
                        R2(23, bundle);
                        bundle.remove(str3);
                    } else if (i4 > i3) {
                        j().j.c(d6e.h(i3, "Item can't contain more than ", " item-scoped custom params"), o960Var.c(str), o960Var.a(bundle));
                        R2(28, bundle);
                        bundle.remove(str3);
                    }
                }
            }
        }
    }

    public final void q2(String str, q950 q950Var) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            q950Var.j0(bundle);
        } catch (RemoteException e) {
            qc60 qc60Var = ((ln60) this.c).j;
            ln60.e(qc60Var);
            qc60Var.k.a(e, "Error returning string value to wrapper");
        }
    }

    public final void r2(q950 q950Var, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            q950Var.j0(bundle);
        } catch (RemoteException e) {
            qc60 qc60Var = ((ln60) this.c).j;
            ln60.e(qc60Var);
            qc60Var.k.a(e, "Error returning int value to wrapper");
        }
    }

    public final void s2(q950 q950Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            q950Var.j0(bundle);
        } catch (RemoteException e) {
            qc60 qc60Var = ((ln60) this.c).j;
            ln60.e(qc60Var);
            qc60Var.k.a(e, "Error returning long value to wrapper");
        }
    }

    public final void t2(q950 q950Var, Bundle bundle) {
        try {
            q950Var.j0(bundle);
        } catch (RemoteException e) {
            qc60 qc60Var = ((ln60) this.c).j;
            ln60.e(qc60Var);
            qc60Var.k.a(e, "Error returning bundle value to wrapper");
        }
    }

    public final void u2(q950 q950Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            q950Var.j0(bundle);
        } catch (RemoteException e) {
            qc60 qc60Var = ((ln60) this.c).j;
            ln60.e(qc60Var);
            qc60Var.k.a(e, "Error returning bundle list to wrapper");
        }
    }

    public final void v2(q950 q950Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            q950Var.j0(bundle);
        } catch (RemoteException e) {
            qc60 qc60Var = ((ln60) this.c).j;
            ln60.e(qc60Var);
            qc60Var.k.a(e, "Error returning boolean value to wrapper");
        }
    }

    public final void w2(q950 q950Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            q950Var.j0(bundle);
        } catch (RemoteException e) {
            qc60 qc60Var = ((ln60) this.c).j;
            ln60.e(qc60Var);
            qc60Var.k.a(e, "Error returning byte array to wrapper");
        }
    }

    public final void z2(Parcelable[] parcelableArr, int i) {
        ln60 ln60Var = (ln60) this.c;
        cn1.x(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i2 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (b3(str) && !J2(str, nw4.s) && (i2 = i2 + 1) > i) {
                    j().j.c(d6e.h(i, "Param can't contain more than ", " item-scoped custom parameters"), ln60Var.n.f(str), ln60Var.n.a(bundle));
                    R2(28, bundle);
                    bundle.remove(str);
                }
            }
        }
    }
}
