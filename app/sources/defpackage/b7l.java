package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b7l {
    public static final b7l a = new b7l();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final List c = iz4.j("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");
    public static final List d = iz4.j("none", "address", "health");

    public static final void b() {
        if (qp6.a.contains(b7l.class)) {
            return;
        }
        try {
            try {
                y8c.c().execute(new n((byte) 15));
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            qp6.a(b7l.class, th);
        }
    }

    public static final File e(y6l y6lVar) {
        if (!qp6.a.contains(b7l.class)) {
            try {
                y6lVar.getClass();
                z6l z6lVar = (z6l) b.get(y6lVar.toUseCase());
                if (z6lVar != null) {
                    return z6lVar.f;
                }
            } catch (Throwable th) {
                qp6.a(b7l.class, th);
                return null;
            }
        }
        return null;
    }

    public static final String[] g(y6l y6lVar, float[][] fArr, String[] strArr) {
        if (!qp6.a.contains(b7l.class)) {
            try {
                y6lVar.getClass();
                z6l z6lVar = (z6l) b.get(y6lVar.toUseCase());
                m6l m6lVar = z6lVar == null ? null : z6lVar.g;
                if (m6lVar != null) {
                    float[] fArr2 = z6lVar.e;
                    int length = strArr.length;
                    int length2 = fArr[0].length;
                    snj snjVar = new snj(new int[]{length, length2});
                    if (length > 0) {
                        int i = 0;
                        while (true) {
                            int i2 = i + 1;
                            System.arraycopy(fArr[i], 0, snjVar.c, i * length2, length2);
                            if (i2 >= length) {
                                break;
                            }
                            i = i2;
                        }
                    }
                    snj snjVarA = m6lVar.a(snjVar, strArr, y6lVar.toKey());
                    if (snjVarA != null && fArr2 != null && snjVarA.c.length != 0 && fArr2.length != 0) {
                        int i3 = a7l.a[y6lVar.ordinal()];
                        b7l b7lVar = a;
                        if (i3 == 1) {
                            return b7lVar.i(snjVarA, fArr2);
                        }
                        if (i3 == 2) {
                            return b7lVar.h(snjVarA, fArr2);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } catch (Throwable th) {
                qp6.a(b7l.class, th);
                return null;
            }
        }
        return null;
    }

    public final void a(JSONObject jSONObject) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    z6l z6lVarL = x2j.L(jSONObject.getJSONObject(itKeys.next()));
                    if (z6lVarL != null) {
                        b.put(z6lVarL.a, z6lVarL);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0084 A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:5:0x000a, B:6:0x001d, B:8:0x0023, B:10:0x0042, B:12:0x0054, B:24:0x0084, B:23:0x0080, B:27:0x0093, B:29:0x009f, B:31:0x00b1, B:34:0x00c3, B:36:0x00c9, B:15:0x005d, B:19:0x006f), top: B:40:0x000a, inners: #2 }] */
    public final void c() {
        Locale locale;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int iMax = 0;
            String str = null;
            for (Map.Entry entry : b.entrySet()) {
                String str2 = (String) entry.getKey();
                z6l z6lVar = (z6l) entry.getValue();
                if (Intrinsics.f(str2, y6l.MTML_APP_EVENT_PREDICTION.toUseCase())) {
                    str = z6lVar.b;
                    iMax = Math.max(iMax, z6lVar.d);
                    ehc ehcVar = ehc.a;
                    if (ehc.b(bhc.SuggestedEvents) && !qp6.a.contains(this)) {
                        try {
                            try {
                                locale = y8c.a().getResources().getConfiguration().locale;
                            } catch (Exception unused) {
                                locale = null;
                            }
                            if (locale != null) {
                                String language = locale.getLanguage();
                                language.getClass();
                                if (StringsKt.L(language, "en", false)) {
                                    z6lVar.h = new n((byte) 16);
                                    arrayList.add(z6lVar);
                                }
                            } else {
                                z6lVar.h = new n((byte) 16);
                                arrayList.add(z6lVar);
                            }
                        } catch (Throwable th) {
                            qp6.a(this, th);
                        }
                    }
                }
                if (Intrinsics.f(str2, y6l.MTML_INTEGRITY_DETECT.toUseCase())) {
                    str = z6lVar.b;
                    iMax = Math.max(iMax, z6lVar.d);
                    ehc ehcVar2 = ehc.a;
                    if (ehc.b(bhc.IntelligentIntegrity)) {
                        z6lVar.h = new n((byte) 17);
                        arrayList.add(z6lVar);
                    }
                }
            }
            if (str == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            x2j.Q(new z6l("MTML", str, null, iMax, null), arrayList);
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }

    public final JSONObject d() {
        if (!qp6.a.contains(this)) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
                String str = e4f.j;
                e4f e4fVarN = jq6.N(null, "app/model_asset", null);
                e4fVarN.d = bundle;
                JSONObject jSONObject = e4fVarN.c().b;
                if (jSONObject != null) {
                    return f(jSONObject);
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final JSONObject f(JSONObject jSONObject) {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                if (length > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                        jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                        jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                        jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                        if (jSONObject3.has("rules_uri")) {
                            jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                        }
                        jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                        if (i2 >= length) {
                            break;
                        }
                        i = i2;
                    }
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public final String[] h(snj snjVar, float[] fArr) {
        if (!qp6.a.contains(this)) {
            try {
                int[] iArr = snjVar.a;
                int i = iArr[0];
                int i2 = iArr[1];
                float[] fArr2 = snjVar.c;
                if (i2 == fArr.length) {
                    IntRange intRangeL = ixr.l(0, i);
                    ArrayList arrayList = new ArrayList(jz4.q(10, intRangeL));
                    Iterator it = intRangeL.iterator();
                    while (((oug) it).d) {
                        int iNextInt = ((hug) it).nextInt();
                        Object obj = "none";
                        int length = fArr.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            int i5 = i4 + 1;
                            if (fArr2[(iNextInt * i2) + i4] >= fArr[i3]) {
                                obj = d.get(i4);
                            }
                            i3++;
                            i4 = i5;
                        }
                        arrayList.add((String) obj);
                    }
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array != null) {
                        return (String[]) array;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final String[] i(snj snjVar, float[] fArr) {
        if (!qp6.a.contains(this)) {
            try {
                int[] iArr = snjVar.a;
                int i = iArr[0];
                int i2 = iArr[1];
                float[] fArr2 = snjVar.c;
                if (i2 == fArr.length) {
                    IntRange intRangeL = ixr.l(0, i);
                    ArrayList arrayList = new ArrayList(jz4.q(10, intRangeL));
                    Iterator it = intRangeL.iterator();
                    while (((oug) it).d) {
                        int iNextInt = ((hug) it).nextInt();
                        Object obj = "other";
                        int length = fArr.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            int i5 = i4 + 1;
                            if (fArr2[(iNextInt * i2) + i4] >= fArr[i3]) {
                                obj = c.get(i4);
                            }
                            i3++;
                            i4 = i5;
                        }
                        arrayList.add((String) obj);
                    }
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array != null) {
                        return (String[]) array;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return null;
            }
        }
        return null;
    }
}
