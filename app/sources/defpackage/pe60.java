package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.internal.measurement.zzkb;
import com.google.android.gms.measurement.internal.zzbe;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzno;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pe60 extends qw60 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pe60(ax60 ax60Var, byte b) {
        super(ax60Var);
        this.f = b;
    }

    public static boolean D2(pr60 pr60Var, int i) {
        if (i < (pr60Var.size() << 6)) {
            return ((1 << (i % 64)) & ((Long) pr60Var.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    public static byte[] E2(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.Bundle[], java.io.Serializable] */
    public static Serializable F2(c360 c360Var, String str) {
        f360 f360VarN2 = n2(c360Var, str);
        if (f360VarN2 == null) {
            return null;
        }
        if (f360VarN2.I()) {
            return f360VarN2.C();
        }
        if (f360VarN2.G()) {
            return Long.valueOf(f360VarN2.y());
        }
        if (f360VarN2.E()) {
            return Double.valueOf(f360VarN2.m());
        }
        if (f360VarN2.w() > 0) {
            return I2((ks60) f360VarN2.D());
        }
        return null;
    }

    public static boolean G2(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static Bundle[] I2(ks60 ks60Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ks60Var.iterator();
        while (it.hasNext()) {
            f360 f360Var = (f360) it.next();
            if (f360Var != null) {
                Bundle bundle = new Bundle();
                for (f360 f360Var2 : f360Var.D()) {
                    if (f360Var2.I()) {
                        bundle.putString(f360Var2.B(), f360Var2.C());
                    } else if (f360Var2.G()) {
                        bundle.putLong(f360Var2.B(), f360Var2.y());
                    } else if (f360Var2.E()) {
                        bundle.putDouble(f360Var2.B(), f360Var2.m());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static int a2(String str, j360 j360Var) {
        for (int i = 0; i < ((k360) j360Var.c).q1(); i++) {
            if (str.equals(((k360) j360Var.c).b0(i).z())) {
                return i;
            }
        }
        return -1;
    }

    public static Bundle c2(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f360 f360Var = (f360) it.next();
            String strB = f360Var.B();
            if (f360Var.E()) {
                bundle.putDouble(strB, f360Var.m());
            } else if (f360Var.F()) {
                bundle.putFloat(strB, f360Var.t());
            } else if (f360Var.I()) {
                bundle.putString(strB, f360Var.C());
            } else if (f360Var.G()) {
                bundle.putLong(strB, f360Var.y());
            }
        }
        return bundle;
    }

    public static Bundle d2(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(d2((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static zzbf f2(ms30 ms30Var) {
        Object obj;
        Bundle bundleD2 = d2(ms30Var.c, true);
        String string = (!bundleD2.containsKey("_o") || (obj = bundleD2.get("_o")) == null) ? "app" : obj.toString();
        String strB = d160.b(ms30Var.a, si3.k, si3.m);
        if (strB == null) {
            strB = ms30Var.a;
        }
        return new zzbf(strB, new zzbe(bundleD2), string, ms30Var.b);
    }

    public static String i2(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static ArrayList j2(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i << 6) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static HashMap k2(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(k2((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList2.get(i);
                            i++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(k2((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(k2((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static f360 n2(c360 c360Var, String str) {
        for (f360 f360Var : c360Var.B()) {
            if (f360Var.B().equals(str)) {
                return f360Var;
            }
        }
        return null;
    }

    public static cr60 o2(cr60 cr60Var, byte[] bArr) throws zzkb {
        cq60 cq60VarR;
        cq60 cq60Var = cq60.b;
        if (cq60Var == null) {
            synchronized (cq60.class) {
                try {
                    cq60VarR = cq60.b;
                    if (cq60VarR == null) {
                        cq60VarR = wq60.R();
                        cq60.b = cq60VarR;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            cq60Var = cq60VarR;
        }
        if (cq60Var != null) {
            cr60Var.getClass();
            cr60Var.f(bArr, bArr.length, cq60Var);
            return cr60Var;
        }
        cr60Var.getClass();
        cr60Var.f(bArr, bArr.length, cq60.c);
        return cr60Var;
    }

    public static void p2(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static void q2(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static void r2(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                q2(builder, str3, string, set);
            }
        }
    }

    public static void t2(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        p2(i + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static void u2(StringBuilder sb, int i, String str, zw50 zw50Var) {
        if (zw50Var == null) {
            return;
        }
        p2(i, sb);
        sb.append(str);
        sb.append(" {\n");
        if (zw50Var.s()) {
            t2(sb, i, "comparison_type", zw50Var.m().name());
        }
        if (zw50Var.u()) {
            t2(sb, i, "match_as_float", Boolean.valueOf(zw50Var.r()));
        }
        if (zw50Var.t()) {
            t2(sb, i, "comparison_value", zw50Var.o());
        }
        if (zw50Var.w()) {
            t2(sb, i, "min_comparison_value", zw50Var.q());
        }
        if (zw50Var.v()) {
            t2(sb, i, "max_comparison_value", zw50Var.p());
        }
        p2(i, sb);
        sb.append("}\n");
    }

    public static void x2(StringBuilder sb, String str, n360 n360Var) {
        if (n360Var == null) {
            return;
        }
        p2(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (n360Var.p() != 0) {
            p2(4, sb);
            sb.append("results: ");
            int i = 0;
            for (Long l : n360Var.B()) {
                int i2 = i + 1;
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i = i2;
            }
            sb.append('\n');
        }
        if (n360Var.v() != 0) {
            p2(4, sb);
            sb.append("status: ");
            int i3 = 0;
            for (Long l2 : n360Var.D()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (n360Var.m() != 0) {
            p2(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i5 = 0;
            for (a360 a360Var : n360Var.A()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(a360Var.s() ? Integer.valueOf(a360Var.m()) : null);
                sb.append(ServerSentEventKt.COLON);
                sb.append(a360Var.r() ? Long.valueOf(a360Var.p()) : null);
                i5 = i6;
            }
            sb.append("}\n");
        }
        if (n360Var.s() != 0) {
            p2(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i7 = 0;
            for (p360 p360Var : n360Var.C()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(p360Var.t() ? Integer.valueOf(p360Var.q()) : null);
                sb.append(": [");
                Iterator it = p360Var.s().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i10 = i9 + 1;
                    if (i9 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i9 = i10;
                }
                sb.append("]");
                i7 = i8;
            }
            sb.append("}\n");
        }
        p2(3, sb);
        sb.append("}\n");
    }

    public static void y2(b360 b360Var, String str, Long l) {
        List listM = b360Var.m();
        int i = 0;
        while (true) {
            if (i >= listM.size()) {
                i = -1;
                break;
            } else if (str.equals(((f360) listM.get(i)).B())) {
                break;
            } else {
                i++;
            }
        }
        e360 e360VarA = f360.A();
        e360VarA.h(str);
        if (l != null) {
            e360VarA.g(l.longValue());
        }
        if (i < 0) {
            b360Var.g(e360VarA);
        } else {
            b360Var.e();
            c360.r((c360) b360Var.c, i, (f360) e360VarA.d());
        }
    }

    public void A2(q360 q360Var, Object obj) {
        q360Var.e();
        r360.w((r360) q360Var.c);
        q360Var.e();
        r360.s((r360) q360Var.c);
        q360Var.e();
        r360.q((r360) q360Var.c);
        if (obj instanceof String) {
            q360Var.e();
            r360.u((r360) q360Var.c, (String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            q360Var.e();
            r360.o((r360) q360Var.c, jLongValue);
        } else {
            if (!(obj instanceof Double)) {
                j().h.a(obj, "Ignoring invalid (type) user attribute value");
                return;
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            q360Var.e();
            r360.n((r360) q360Var.c, dDoubleValue);
        }
    }

    public boolean B2(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        ((ln60) this.c).o.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    public byte[] H2(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            j().h.a(e, "Failed to gzip content");
            throw e;
        }
    }

    public byte[] J2(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i);
            }
        } catch (IOException e) {
            j().h.a(e, "Failed to ungzip content");
            throw e;
        }
    }

    public ArrayList K2() {
        Context context = this.d.m.b;
        List list = se40.a;
        mg60 mg60VarB = mg60.b(context.getContentResolver(), im60.a("com.google.android.gms.measurement"), new hl30((byte) 8));
        Map mapA = mg60VarB == null ? Collections.EMPTY_MAP : mg60VarB.a();
        if (mapA != null && !mapA.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int iIntValue = ((Integer) se40.R.a(null)).intValue();
            for (Map.Entry entry : mapA.entrySet()) {
                if (((String) entry.getKey()).startsWith("measurement.id.")) {
                    try {
                        int i = Integer.parseInt((String) entry.getValue());
                        if (i != 0) {
                            arrayList.add(Integer.valueOf(i));
                            if (arrayList.size() >= iIntValue) {
                                j().k.a(Integer.valueOf(arrayList.size()), "Too many experiment IDs. Number of IDs");
                                break;
                            }
                            continue;
                        } else {
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        j().k.a(e, "Experiment ID NumberFormatException");
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public boolean L2() {
        Y1();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((ln60) this.c).b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // defpackage.qw60
    public final boolean Z1() {
        switch (this.f) {
        }
        return false;
    }

    public long b2(byte[] bArr) {
        cn1.x(bArr);
        Q1().S1();
        MessageDigest messageDigestG3 = qy60.g3();
        if (messageDigestG3 != null) {
            return qy60.c2(messageDigestG3.digest(bArr));
        }
        j().h.b("Failed to get MD5");
        return 0L;
    }

    public Parcelable e2(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader$ParseException unused) {
            j().h.b("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public zzno g2(String str, j360 j360Var, b360 b360Var, String str2) {
        int iIndexOf;
        pz60.a();
        ln60 ln60Var = (ln60) this.c;
        wu30 wu30Var = ln60Var.h;
        wu30 wu30Var2 = ln60Var.h;
        if (!wu30Var.e2(str, se40.G0)) {
            return null;
        }
        ln60Var.o.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String[] strArrSplit = wu30Var2.c2(str, se40.g0).split(",");
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                i1f.i(str3, "duplicate element: ");
                return null;
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        yw60 yw60Var = this.d.k;
        mm60 mm60VarX1 = yw60Var.X1();
        ln60 ln60Var2 = (ln60) yw60Var.c;
        String strO2 = mm60VarX1.o2(str);
        Uri.Builder builder = new Uri.Builder();
        wu30 wu30Var3 = ln60Var2.h;
        wu30 wu30Var4 = ln60Var2.h;
        builder.scheme(wu30Var3.c2(str, se40.Z));
        if (TextUtils.isEmpty(strO2)) {
            builder.authority(wu30Var4.c2(str, se40.a0));
        } else {
            builder.authority(strO2 + "." + wu30Var4.c2(str, se40.a0));
        }
        builder.path(wu30Var4.c2(str, se40.b0));
        q2(builder, "gmp_app_id", ((k360) j360Var.c).J(), setUnmodifiableSet);
        q2(builder, "gmp_version", "106000", setUnmodifiableSet);
        String strA = ((k360) j360Var.c).A();
        i460 i460Var = se40.J0;
        if (wu30Var2.e2(str, i460Var) && X1().p2(str)) {
            strA = "";
        }
        q2(builder, "app_instance_id", strA, setUnmodifiableSet);
        q2(builder, "rdid", ((k360) j360Var.c).N(), setUnmodifiableSet);
        q2(builder, "bundle_id", j360Var.V(), setUnmodifiableSet);
        String strL = b360Var.l();
        String strV = si3.V(strL);
        if (!TextUtils.isEmpty(strV)) {
            strL = strV;
        }
        q2(builder, "app_event_name", strL, setUnmodifiableSet);
        q2(builder, "app_version", String.valueOf(((k360) j360Var.c).a0()), setUnmodifiableSet);
        String strL2 = ((k360) j360Var.c).L();
        if (wu30Var2.e2(str, i460Var) && X1().q2(str) && !TextUtils.isEmpty(strL2) && (iIndexOf = strL2.indexOf(".")) != -1) {
            strL2 = strL2.substring(0, iIndexOf);
        }
        q2(builder, "os_version", strL2, setUnmodifiableSet);
        q2(builder, "timestamp", String.valueOf(b360Var.k()), setUnmodifiableSet);
        if (((k360) j360Var.c).V()) {
            q2(builder, "lat", "1", setUnmodifiableSet);
        }
        q2(builder, "privacy_sandbox_version", String.valueOf(((k360) j360Var.c).m()), setUnmodifiableSet);
        q2(builder, "trigger_uri_source", "1", setUnmodifiableSet);
        q2(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
        q2(builder, "request_uuid", str2, setUnmodifiableSet);
        List<f360> listM = b360Var.m();
        Bundle bundle = new Bundle();
        for (f360 f360Var : listM) {
            String strB = f360Var.B();
            if (f360Var.E()) {
                bundle.putString(strB, String.valueOf(f360Var.m()));
            } else if (f360Var.F()) {
                bundle.putString(strB, String.valueOf(f360Var.t()));
            } else if (f360Var.I()) {
                bundle.putString(strB, f360Var.C());
            } else if (f360Var.G()) {
                bundle.putString(strB, String.valueOf(f360Var.y()));
            }
        }
        r2(builder, wu30Var2.c2(str, se40.f0).split("\\|"), bundle, setUnmodifiableSet);
        List<r360> listUnmodifiableList = Collections.unmodifiableList(((k360) j360Var.c).S());
        Bundle bundle2 = new Bundle();
        for (r360 r360Var : listUnmodifiableList) {
            String strZ = r360Var.z();
            if (r360Var.B()) {
                bundle2.putString(strZ, String.valueOf(r360Var.m()));
            } else if (r360Var.C()) {
                bundle2.putString(strZ, String.valueOf(r360Var.r()));
            } else if (r360Var.F()) {
                bundle2.putString(strZ, r360Var.A());
            } else if (r360Var.D()) {
                bundle2.putString(strZ, String.valueOf(r360Var.v()));
            }
        }
        r2(builder, wu30Var2.c2(str, se40.e0).split("\\|"), bundle2, setUnmodifiableSet);
        q2(builder, "dma", ((k360) j360Var.c).U() ? "1" : "0", setUnmodifiableSet);
        if (!((k360) j360Var.c).F().isEmpty()) {
            q2(builder, "dma_cps", ((k360) j360Var.c).F(), setUnmodifiableSet);
        }
        if (wu30Var2.e2(null, se40.L0) && ((k360) j360Var.c).X()) {
            t260 t260VarX1 = ((k360) j360Var.c).X1();
            if (!t260VarX1.G().isEmpty()) {
                q2(builder, "dl_gclid", t260VarX1.G(), setUnmodifiableSet);
            }
            if (!t260VarX1.F().isEmpty()) {
                q2(builder, "dl_gbraid", t260VarX1.F(), setUnmodifiableSet);
            }
            if (!t260VarX1.C().isEmpty()) {
                q2(builder, "dl_gs", t260VarX1.C(), setUnmodifiableSet);
            }
            if (t260VarX1.m() > 0) {
                q2(builder, "dl_ss_ts", String.valueOf(t260VarX1.m()), setUnmodifiableSet);
            }
            if (!t260VarX1.J().isEmpty()) {
                q2(builder, "mr_gclid", t260VarX1.J(), setUnmodifiableSet);
            }
            if (!t260VarX1.I().isEmpty()) {
                q2(builder, "mr_gbraid", t260VarX1.I(), setUnmodifiableSet);
            }
            if (!t260VarX1.H().isEmpty()) {
                q2(builder, "mr_gs", t260VarX1.H(), setUnmodifiableSet);
            }
            if (t260VarX1.q() > 0) {
                q2(builder, "mr_click_ts", String.valueOf(t260VarX1.q()), setUnmodifiableSet);
            }
        }
        return new zzno(1, jCurrentTimeMillis, builder.build().toString());
    }

    public String h2(i360 i360Var) {
        w260 w260VarY1;
        ln60 ln60Var = (ln60) this.c;
        if (i360Var == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        uz60.a();
        wu30 wu30Var = ln60Var.h;
        o960 o960Var = ln60Var.n;
        wu30 wu30Var2 = ln60Var.h;
        if (wu30Var.e2(null, se40.w0) && i360Var.m() > 0) {
            Q1();
            if (qy60.Z2(i360Var.o().b2())) {
                if (i360Var.z()) {
                    t2(sb, 0, "upload_subdomain", i360Var.w());
                }
                if (i360Var.y()) {
                    t2(sb, 0, "sgtm_join_id", i360Var.v());
                }
            }
        }
        for (k360 k360Var : i360Var.x()) {
            if (k360Var != null) {
                p2(1, sb);
                sb.append("bundle {\n");
                if (k360Var.x0()) {
                    t2(sb, 1, "protocol_version", Integer.valueOf(k360Var.b1()));
                }
                qz60.c.get();
                if (wu30Var2.e2(k360Var.b2(), se40.v0) && k360Var.A0()) {
                    t2(sb, 1, "session_stitching_token", k360Var.O());
                }
                t2(sb, 1, "platform", k360Var.M());
                if (k360Var.s0()) {
                    t2(sb, 1, "gmp_version", Long.valueOf(k360Var.K1()));
                }
                if (k360Var.F0()) {
                    t2(sb, 1, "uploading_gmp_version", Long.valueOf(k360Var.W1()));
                }
                if (k360Var.q0()) {
                    t2(sb, 1, "dynamite_version", Long.valueOf(k360Var.D1()));
                }
                if (k360Var.j0()) {
                    t2(sb, 1, "config_version", Long.valueOf(k360Var.v1()));
                }
                t2(sb, 1, "gmp_app_id", k360Var.J());
                t2(sb, 1, "admob_app_id", k360Var.a2());
                t2(sb, 1, "app_id", k360Var.b2());
                t2(sb, 1, "app_version", k360Var.C());
                if (k360Var.Y()) {
                    t2(sb, 1, "app_version_major", Integer.valueOf(k360Var.a0()));
                }
                t2(sb, 1, "firebase_instance_id", k360Var.I());
                if (k360Var.o0()) {
                    t2(sb, 1, "dev_cert_hash", Long.valueOf(k360Var.z1()));
                }
                t2(sb, 1, "app_store", k360Var.B());
                if (k360Var.E0()) {
                    t2(sb, 1, "upload_timestamp_millis", Long.valueOf(k360Var.U1()));
                }
                if (k360Var.B0()) {
                    t2(sb, 1, "start_timestamp_millis", Long.valueOf(k360Var.Q1()));
                }
                if (k360Var.r0()) {
                    t2(sb, 1, "end_timestamp_millis", Long.valueOf(k360Var.H1()));
                }
                if (k360Var.w0()) {
                    t2(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(k360Var.O1()));
                }
                if (k360Var.v0()) {
                    t2(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(k360Var.M1()));
                }
                t2(sb, 1, "app_instance_id", k360Var.A());
                t2(sb, 1, "resettable_device_id", k360Var.N());
                t2(sb, 1, "ds_id", k360Var.H());
                if (k360Var.u0()) {
                    t2(sb, 1, "limited_ad_tracking", Boolean.valueOf(k360Var.V()));
                }
                t2(sb, 1, "os_version", k360Var.L());
                t2(sb, 1, "device_model", k360Var.G());
                t2(sb, 1, "user_default_language", k360Var.P());
                if (k360Var.D0()) {
                    t2(sb, 1, "time_zone_offset_minutes", Integer.valueOf(k360Var.l1()));
                }
                if (k360Var.i0()) {
                    t2(sb, 1, "bundle_sequential_index", Integer.valueOf(k360Var.G0()));
                }
                uz60.a();
                Q1();
                if (qy60.Z2(k360Var.b2()) && wu30Var2.e2(null, se40.w0) && k360Var.n0()) {
                    t2(sb, 1, "delivery_index", Integer.valueOf(k360Var.P0()));
                }
                if (k360Var.z0()) {
                    t2(sb, 1, "service_upload", Boolean.valueOf(k360Var.W()));
                }
                t2(sb, 1, "health_monitor", k360Var.K());
                if (k360Var.y0()) {
                    t2(sb, 1, "retry_counter", Integer.valueOf(k360Var.g1()));
                }
                if (k360Var.l0()) {
                    t2(sb, 1, "consent_signals", k360Var.E());
                }
                if (k360Var.t0()) {
                    t2(sb, 1, "is_dma_region", Boolean.valueOf(k360Var.U()));
                }
                if (k360Var.m0()) {
                    t2(sb, 1, "core_platform_services", k360Var.F());
                }
                if (k360Var.k0()) {
                    t2(sb, 1, "consent_diagnostics", k360Var.D());
                }
                if (k360Var.C0()) {
                    t2(sb, 1, "target_os_version", Long.valueOf(k360Var.S1()));
                }
                pz60.a();
                if (wu30Var2.e2(k360Var.b2(), se40.G0)) {
                    t2(sb, 1, "ad_services_version", Integer.valueOf(k360Var.m()));
                    if (k360Var.Z() && (w260VarY1 = k360Var.Y1()) != null) {
                        p2(2, sb);
                        sb.append("attribution_eligibility_status {\n");
                        t2(sb, 2, "eligible", Boolean.valueOf(w260VarY1.w()));
                        t2(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(w260VarY1.z()));
                        t2(sb, 2, "pre_r", Boolean.valueOf(w260VarY1.A()));
                        t2(sb, 2, "r_extensions_too_old", Boolean.valueOf(w260VarY1.B()));
                        t2(sb, 2, "adservices_extension_too_old", Boolean.valueOf(w260VarY1.u()));
                        t2(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(w260VarY1.s()));
                        t2(sb, 2, "measurement_manager_disabled", Boolean.valueOf(w260VarY1.y()));
                        p2(2, sb);
                        sb.append("}\n");
                    }
                }
                ry60.a();
                if (wu30Var2.e2(null, se40.T0) && k360Var.X()) {
                    t260 t260VarX1 = k360Var.X1();
                    p2(2, sb);
                    sb.append("ad_campaign_info {\n");
                    if (t260VarX1.M()) {
                        t2(sb, 2, "deep_link_gclid", t260VarX1.G());
                    }
                    if (t260VarX1.L()) {
                        t2(sb, 2, "deep_link_gbraid", t260VarX1.F());
                    }
                    if (t260VarX1.K()) {
                        t2(sb, 2, "deep_link_gad_source", t260VarX1.C());
                    }
                    if (t260VarX1.N()) {
                        t2(sb, 2, "deep_link_session_millis", Long.valueOf(t260VarX1.m()));
                    }
                    if (t260VarX1.R()) {
                        t2(sb, 2, "market_referrer_gclid", t260VarX1.J());
                    }
                    if (t260VarX1.Q()) {
                        t2(sb, 2, "market_referrer_gbraid", t260VarX1.I());
                    }
                    if (t260VarX1.P()) {
                        t2(sb, 2, "market_referrer_gad_source", t260VarX1.H());
                    }
                    if (t260VarX1.O()) {
                        t2(sb, 2, "market_referrer_click_millis", Long.valueOf(t260VarX1.q()));
                    }
                    p2(2, sb);
                    sb.append("}\n");
                }
                ks60<r360> ks60VarS = k360Var.S();
                if (ks60VarS != null) {
                    for (r360 r360Var : ks60VarS) {
                        if (r360Var != null) {
                            p2(2, sb);
                            sb.append("user_property {\n");
                            t2(sb, 2, "set_timestamp_millis", r360Var.E() ? Long.valueOf(r360Var.x()) : null);
                            t2(sb, 2, "name", o960Var.g(r360Var.z()));
                            t2(sb, 2, "string_value", r360Var.A());
                            t2(sb, 2, "int_value", r360Var.D() ? Long.valueOf(r360Var.v()) : null);
                            t2(sb, 2, "double_value", r360Var.B() ? Double.valueOf(r360Var.m()) : null);
                            p2(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                ks60<y260> ks60VarQ = k360Var.Q();
                if (ks60VarQ != null) {
                    for (y260 y260Var : ks60VarQ) {
                        if (y260Var != null) {
                            p2(2, sb);
                            sb.append("audience_membership {\n");
                            if (y260Var.v()) {
                                t2(sb, 2, "audience_id", Integer.valueOf(y260Var.m()));
                            }
                            if (y260Var.w()) {
                                t2(sb, 2, "new_audience", Boolean.valueOf(y260Var.u()));
                            }
                            x2(sb, "current_data", y260Var.s());
                            if (y260Var.x()) {
                                x2(sb, "previous_data", y260Var.t());
                            }
                            p2(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                ks60<c360> ks60VarR = k360Var.R();
                if (ks60VarR != null) {
                    for (c360 c360Var : ks60VarR) {
                        if (c360Var != null) {
                            p2(2, sb);
                            sb.append("event {\n");
                            t2(sb, 2, "name", o960Var.c(c360Var.A()));
                            if (c360Var.E()) {
                                t2(sb, 2, "timestamp_millis", Long.valueOf(c360Var.y()));
                            }
                            if (c360Var.D()) {
                                t2(sb, 2, "previous_timestamp_millis", Long.valueOf(c360Var.x()));
                            }
                            if (c360Var.C()) {
                                t2(sb, 2, "count", Integer.valueOf(c360Var.m()));
                            }
                            if (c360Var.v() != 0) {
                                w2(sb, 2, c360Var.B());
                            }
                            p2(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                p2(1, sb);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }

    public List l2(pr60 pr60Var, List list) {
        int i;
        ArrayList arrayList = new ArrayList(pr60Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                j().k.a(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    j().k.c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    public c360 m2(ab40 ab40Var) {
        b360 b360VarZ = c360.z();
        long j = ab40Var.e;
        String str = ab40Var.c;
        b360VarZ.e();
        c360.p(j, (c360) b360VarZ.c);
        Bundle bundle = ab40Var.f.b;
        for (String str2 : bundle.keySet()) {
            e360 e360VarA = f360.A();
            e360VarA.h(str2);
            Object obj = bundle.get(str2);
            cn1.x(obj);
            z2(e360VarA, obj);
            b360VarZ.g(e360VarA);
        }
        if (((ln60) this.c).h.e2(null, se40.h1) && !TextUtils.isEmpty(str) && bundle.get("_o") == null) {
            e360 e360VarA2 = f360.A();
            e360VarA2.h("_o");
            e360VarA2.i(str);
            b360VarZ.h((f360) e360VarA2.d());
        }
        return (c360) b360VarZ.d();
    }

    public void s2(String str, cx60 cx60Var, i360 i360Var, lg60 lg60Var) {
        pe60 pe60Var;
        String str2;
        String str3 = cx60Var.a;
        S1();
        Y1();
        try {
            URL url = new URI(str3).toURL();
            V1();
            byte[] bArrB = i360Var.b();
            dn60 dn60VarM = m();
            Map map = cx60Var.b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            pe60Var = this;
            str2 = str;
            try {
                dn60VarM.b2(new dm50(pe60Var, str2, url, bArrB, map, lg60Var));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                pe60Var.j().h.c("Failed to parse URL. Not uploading MeasurementBatch. appId", qc60.a2(str2), str3);
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            pe60Var = this;
            str2 = str;
        }
    }

    public void v2(StringBuilder sb, int i, ww50 ww50Var) {
        if (ww50Var == null) {
            return;
        }
        p2(i, sb);
        sb.append("filter {\n");
        if (ww50Var.s()) {
            t2(sb, i, "complement", Boolean.valueOf(ww50Var.r()));
        }
        if (ww50Var.u()) {
            t2(sb, i, "param_name", ((ln60) this.c).n.f(ww50Var.q()));
        }
        if (ww50Var.v()) {
            int i2 = i + 1;
            dx50 dx50VarP = ww50Var.p();
            if (dx50VarP != null) {
                p2(i2, sb);
                sb.append("string_filter");
                sb.append(" {\n");
                if (dx50VarP.u()) {
                    t2(sb, i2, "match_type", dx50VarP.n().name());
                }
                if (dx50VarP.t()) {
                    t2(sb, i2, "expression", dx50VarP.p());
                }
                if (dx50VarP.s()) {
                    t2(sb, i2, "case_sensitive", Boolean.valueOf(dx50VarP.r()));
                }
                if (dx50VarP.m() > 0) {
                    p2(i + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str : dx50VarP.q()) {
                        p2(i + 3, sb);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                p2(i2, sb);
                sb.append("}\n");
            }
        }
        if (ww50Var.t()) {
            u2(sb, i + 1, "number_filter", ww50Var.o());
        }
        p2(i, sb);
        sb.append("}\n");
    }

    public void w2(StringBuilder sb, int i, ks60 ks60Var) {
        if (ks60Var == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = ks60Var.iterator();
        while (it.hasNext()) {
            f360 f360Var = (f360) it.next();
            if (f360Var != null) {
                p2(i2, sb);
                sb.append("param {\n");
                t2(sb, i2, "name", f360Var.H() ? ((ln60) this.c).n.f(f360Var.B()) : null);
                t2(sb, i2, "string_value", f360Var.I() ? f360Var.C() : null);
                t2(sb, i2, "int_value", f360Var.G() ? Long.valueOf(f360Var.y()) : null);
                t2(sb, i2, "double_value", f360Var.E() ? Double.valueOf(f360Var.m()) : null);
                if (f360Var.w() > 0) {
                    w2(sb, i2, (ks60) f360Var.D());
                }
                p2(i2, sb);
                sb.append("}\n");
            }
        }
    }

    public void z2(e360 e360Var, Object obj) {
        e360Var.e();
        f360.z((f360) e360Var.c);
        e360Var.e();
        f360.u((f360) e360Var.c);
        e360Var.e();
        f360.s((f360) e360Var.c);
        e360Var.e();
        f360.x((f360) e360Var.c);
        if (obj instanceof String) {
            e360Var.i((String) obj);
            return;
        }
        if (obj instanceof Long) {
            e360Var.g(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            e360Var.e();
            f360.n((f360) e360Var.c, dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            j().h.a(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                e360 e360VarA = f360.A();
                for (String str : bundle.keySet()) {
                    e360 e360VarA2 = f360.A();
                    e360VarA2.h(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        e360VarA2.g(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        e360VarA2.i((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        e360VarA2.e();
                        f360.n((f360) e360VarA2.c, dDoubleValue2);
                    }
                    e360VarA.e();
                    f360.r((f360) e360VarA.c, (f360) e360VarA2.d());
                }
                if (((f360) e360VarA.c).w() > 0) {
                    arrayList.add((f360) e360VarA.d());
                }
            }
        }
        e360Var.e();
        f360.q((f360) e360Var.c, arrayList);
    }
}
