package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.os.Message;
import android.os.Process;
import android.os.Trace;
import android.view.ActionMode;
import androidx.activity.ComponentActivity;
import androidx.core.app.NotificationManagerCompat;
import com.braze.ui.BrazeFeedFragment;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a7 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a7(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    private final void a() {
        ubr ubrVar = (ubr) ((sb60) ((g84) this.c).b).c;
        if (ubrVar != null) {
            ubrVar.g.b();
        }
    }

    private final void b() {
        o84 o84Var = (o84) this.c;
        synchronized (o84Var.b) {
            if (((ArrayList) o84Var.c).isEmpty()) {
                return;
            }
            try {
                o84Var.m((ArrayList) o84Var.c);
                ((ArrayList) o84Var.c).clear();
            } catch (Throwable th) {
                ((ArrayList) o84Var.c).clear();
                throw th;
            }
        }
    }

    private final void c() {
        for (u2y u2yVar : (LinkedHashSet) this.c) {
            u2yVar.getClass();
            u2yVar.c(u2yVar);
        }
    }

    private final void d() {
        xs4 xs4Var = (xs4) this.c;
        if (qp6.a.contains(xs4.class)) {
            return;
        }
        try {
            xs4Var.u();
        } catch (Throwable th) {
            qp6.a(xs4.class, th);
        }
    }

    private final void e() {
        Object fctVar;
        String str;
        n640 n640Var = (n640) this.c;
        v2y v2yVar = (v2y) n640Var.f;
        try {
            ect ectVar = gct.c;
            dbx dbxVar = (dbx) n640Var.d;
            if (dbxVar != null && (str = dbxVar.b) != null) {
                f3o f3oVar = (f3o) v2yVar.getValue();
                f3oVar.getClass();
                f3oVar.d = str;
            }
            f3o f3oVar2 = (f3o) v2yVar.getValue();
            f3oVar2.getClass();
            try {
                fctVar = f3oVar2.a();
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            gr5 gr5Var = (gr5) fctVar;
            if (gr5Var != null) {
                ((ftg) n640Var.c).p(gr5Var);
                Unit unit = Unit.a;
            }
        } catch (Throwable unused) {
            ect ectVar3 = gct.c;
        }
    }

    private final void f() {
        ((CountDownLatch) this.c).countDown();
    }

    /* JADX WARN: Code duplicated, block: B:294:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:296:0x060e  */
    /* JADX WARN: Code duplicated, block: B:299:0x0646  */
    /* JADX WARN: Code duplicated, block: B:300:0x0649  */
    /* JADX WARN: Code duplicated, block: B:303:0x0679  */
    /* JADX WARN: Code duplicated, block: B:306:0x06c3 A[Catch: IOException -> 0x06f0, UnknownHostException -> 0x06f3, TryCatch #17 {UnknownHostException -> 0x06f3, IOException -> 0x06f0, blocks: (B:304:0x06b2, B:306:0x06c3, B:320:0x06f6, B:322:0x0700, B:327:0x0710, B:329:0x074d, B:336:0x076a, B:340:0x0770, B:341:0x0773, B:342:0x0774, B:309:0x06cd, B:312:0x06d4, B:313:0x06da, B:315:0x06e0, B:343:0x079a, B:344:0x07a1), top: B:458:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:315:0x06e0 A[Catch: IOException -> 0x06f0, UnknownHostException -> 0x06f3, LOOP:3: B:313:0x06da->B:315:0x06e0, LOOP_END, TryCatch #17 {UnknownHostException -> 0x06f3, IOException -> 0x06f0, blocks: (B:304:0x06b2, B:306:0x06c3, B:320:0x06f6, B:322:0x0700, B:327:0x0710, B:329:0x074d, B:336:0x076a, B:340:0x0770, B:341:0x0773, B:342:0x0774, B:309:0x06cd, B:312:0x06d4, B:313:0x06da, B:315:0x06e0, B:343:0x079a, B:344:0x07a1), top: B:458:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:326:0x070f  */
    /* JADX WARN: Code duplicated, block: B:329:0x074d A[Catch: IOException -> 0x06f0, UnknownHostException -> 0x06f3, TRY_LEAVE, TryCatch #17 {UnknownHostException -> 0x06f3, IOException -> 0x06f0, blocks: (B:304:0x06b2, B:306:0x06c3, B:320:0x06f6, B:322:0x0700, B:327:0x0710, B:329:0x074d, B:336:0x076a, B:340:0x0770, B:341:0x0773, B:342:0x0774, B:309:0x06cd, B:312:0x06d4, B:313:0x06da, B:315:0x06e0, B:343:0x079a, B:344:0x07a1), top: B:458:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x0761 A[Catch: all -> 0x0765, LOOP:2: B:432:0x075b->B:332:0x0761, LOOP_END, TryCatch #0 {all -> 0x0765, blocks: (B:330:0x075b, B:332:0x0761, B:335:0x0768), top: B:432:0x075b }] */
    /* JADX WARN: Code duplicated, block: B:343:0x079a A[Catch: IOException -> 0x06f0, UnknownHostException -> 0x06f3, TryCatch #17 {UnknownHostException -> 0x06f3, IOException -> 0x06f0, blocks: (B:304:0x06b2, B:306:0x06c3, B:320:0x06f6, B:322:0x0700, B:327:0x0710, B:329:0x074d, B:336:0x076a, B:340:0x0770, B:341:0x0773, B:342:0x0774, B:309:0x06cd, B:312:0x06d4, B:313:0x06da, B:315:0x06e0, B:343:0x079a, B:344:0x07a1), top: B:458:0x06b2 }] */
    /* JADX WARN: Code duplicated, block: B:347:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:390:0x08ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:391:0x08af A[Catch: all -> 0x08df, LOOP:11: B:379:0x0856->B:391:0x08af, LOOP_END, TryCatch #16 {all -> 0x08df, blocks: (B:376:0x0845, B:379:0x0856, B:381:0x0866, B:383:0x0872, B:385:0x087b, B:387:0x088a, B:388:0x08a7, B:391:0x08af, B:392:0x08b2, B:394:0x08c6, B:398:0x08db, B:399:0x08de, B:393:0x08b7), top: B:457:0x0845, inners: #12 }] */
    /* JADX WARN: Code duplicated, block: B:461:0x0768 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x08b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:518:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v140, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v142, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.Map] */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z;
        obr obrVar;
        String str;
        e4f e4fVar;
        String str2;
        String str3;
        String str4;
        ?? C;
        int iMax;
        List listB;
        IntRange intRange;
        List listM0;
        LinkedHashMap linkedHashMap;
        wn1 wn1Var;
        String str5;
        String string;
        ?? W;
        xn1 xn1Var;
        URLConnection uRLConnection;
        HttpURLConnection httpURLConnection;
        String str6;
        Set<String> setKeySet;
        boolean z2;
        StringBuilder sb;
        BufferedReader bufferedReader;
        String line;
        kn1 kn1Var;
        e4f e4fVar2;
        pn1 pn1Var;
        ArrayList arrayList;
        x47 x47Var;
        LinkedHashMap linkedHashMap2;
        Object objA;
        switch (this.b) {
            case 0:
                ((g7) this.c).p();
                return;
            case 1:
                mj mjVar = (mj) this.c;
                synchronized (mjVar.d) {
                    z = mjVar.g && mjVar.e + (mjVar.f ? 1 : 0) == 0;
                    if (z) {
                        mjVar.g = false;
                    }
                    break;
                }
                if (!z || (obrVar = mjVar.h) == null) {
                    return;
                }
                obrVar.c();
                return;
            case 2:
                pw pwVar = (pw) this.c;
                try {
                    pwVar.h();
                    return;
                } catch (Throwable th) {
                    ((zxg) pwVar.e).c(ixg.d, th);
                    return;
                }
            case 3:
                x41 x41Var = (x41) this.c;
                boolean zE = x41Var.e();
                a41 a41Var = x41Var.b;
                if (zE) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        a41Var.t(true);
                        jgl jglVar = x41Var.k;
                        int[] iArr = jglVar.b;
                        long[] jArr = jglVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            int i4 = iArr[(i << 3) + i3];
                                            if (!x41Var.d().a(i4)) {
                                                x41Var.e.add(new ma6(i4, x41Var.j, na6.VIEW_DISAPPEAR, null));
                                                x41Var.h.mo44trySendJP2dKIU(Unit.a);
                                            }
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 == 8) {
                                        if (i != length) {
                                            i++;
                                        }
                                    }
                                } else if (i != length) {
                                    i++;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        try {
                            x41Var.k(a41Var.getSemanticsOwner().a(), x41Var.l);
                            Unit unit = Unit.a;
                            Trace.endSection();
                            x41Var.b(x41Var.d());
                            x41Var.o();
                            x41Var.m = false;
                            return;
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                return;
            case 4:
                ((xfi) this.c).invoke();
                return;
            case 5:
                ActionMode actionMode = ((r91) this.c).h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case 6:
                cb1 cb1Var = (cb1) this.c;
                try {
                    ect ectVar = gct.c;
                    cb1Var.b.getLifecycle().a(cb1Var);
                    Unit unit2 = Unit.a;
                    return;
                } catch (Throwable unused) {
                    ect ectVar2 = gct.c;
                    return;
                }
            case 7:
                String str7 = "credentials";
                e4f e4fVar3 = (e4f) this.c;
                String str8 = "POST";
                HashSet hashSet = yn1.a;
                String str9 = "CAPITransformerWebRequests";
                String str10 = e4fVar3.b;
                List listSplit$default = str10 == null ? null : StringsKt__StringsKt.split$default(str10, new String[]{"/"}, false, 0, 6, null);
                if (listSplit$default == null || listSplit$default.size() != 2) {
                    ug5 ug5Var = ahj.d;
                    ug5.q(ohj.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", e4fVar3);
                    return;
                }
                try {
                    wn1 wn1Var2 = yn1.c;
                    try {
                        if (wn1Var2 == null) {
                            Intrinsics.l("credentials");
                            throw null;
                        }
                        String str11 = wn1Var2.b;
                        if (wn1Var2 == null) {
                            Intrinsics.l("credentials");
                            throw null;
                        }
                        String str12 = str11 + "/capi/" + wn1Var2.a + "/events";
                        JSONObject jSONObject = e4fVar3.c;
                        if (jSONObject != null) {
                            ?? linkedHashMap3 = new LinkedHashMap(bb20.x(jSONObject));
                            String str13 = e4fVar3.e;
                            if (str13 == null) {
                                k530.j("null cannot be cast to non-null type kotlin.Any");
                                return;
                            }
                            linkedHashMap3.put("custom_events", str13);
                            StringBuilder sb2 = new StringBuilder();
                            for (String str14 : linkedHashMap3.keySet()) {
                                sb2.append(str14);
                                sb2.append(" : ");
                                sb2.append(linkedHashMap3.get(str14));
                                sb2.append(System.getProperty("line.separator"));
                            }
                            ug5 ug5Var2 = ahj.d;
                            ug5.q(ohj.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb2);
                            Map map = vn1.a;
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                            ArrayList<Map> arrayList2 = new ArrayList();
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                            Object obj = linkedHashMap3.get(mco.EVENT.getRawValue());
                            hn1 hn1Var = in1.Companion;
                            if (obj == null) {
                                k530.j("null cannot be cast to non-null type kotlin.String");
                                return;
                            }
                            String str15 = (String) obj;
                            hn1Var.getClass();
                            in1 in1Var = str15.equals("MOBILE_APP_INSTALL") ? in1.MOBILE_APP_INSTALL : str15.equals("CUSTOM_APP_EVENTS") ? in1.CUSTOM : in1.OTHER;
                            if (in1Var != in1.OTHER) {
                                for (Map.Entry entry : linkedHashMap3.entrySet()) {
                                    String str16 = (String) entry.getKey();
                                    String str17 = str7;
                                    Object value = entry.getValue();
                                    kn1.Companion.getClass();
                                    str16.getClass();
                                    String str18 = str8;
                                    kn1[] kn1VarArrValuesCustom = kn1.valuesCustom();
                                    String str19 = str9;
                                    int length2 = kn1VarArrValuesCustom.length;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < length2) {
                                            kn1 kn1Var2 = kn1VarArrValuesCustom[i5];
                                            int i6 = i5;
                                            if (Intrinsics.f(kn1Var2.getRawValue(), str16)) {
                                                kn1Var = kn1Var2;
                                            } else {
                                                i5 = i6 + 1;
                                            }
                                        } else {
                                            kn1Var = null;
                                        }
                                    }
                                    if (kn1Var != null) {
                                        value.getClass();
                                        Map map2 = vn1.a;
                                        rn1 rn1Var = (rn1) map2.get(kn1Var);
                                        if (rn1Var == null) {
                                            e4fVar2 = e4fVar3;
                                        } else {
                                            int i7 = un1.b[rn1Var.a.ordinal()];
                                            e4fVar2 = e4fVar3;
                                            if (i7 == 1) {
                                                rn1 rn1Var2 = (rn1) map2.get(kn1Var);
                                                jl6 jl6Var = rn1Var2 == null ? null : rn1Var2.b;
                                                if (jl6Var != null) {
                                                    linkedHashMap5.put(jl6Var.getRawValue(), value);
                                                }
                                            } else if (i7 == 2) {
                                                if (kn1Var == kn1.USER_DATA) {
                                                    try {
                                                        linkedHashMap4.putAll(bb20.x(new JSONObject((String) value)));
                                                    } catch (JSONException e) {
                                                        ug5 ug5Var3 = ahj.d;
                                                        ug5.q(ohj.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e);
                                                    }
                                                } else {
                                                    rn1 rn1Var3 = (rn1) map2.get(kn1Var);
                                                    jl6 jl6Var2 = rn1Var3 == null ? null : rn1Var3.b;
                                                    if (jl6Var2 != null) {
                                                        linkedHashMap4.put(jl6Var2.getRawValue(), value);
                                                    }
                                                }
                                            }
                                        }
                                        str12 = str12;
                                        linkedHashMap4 = linkedHashMap4;
                                        linkedHashMap5 = linkedHashMap5;
                                        break;
                                    } else {
                                        e4fVar2 = e4fVar3;
                                        boolean zEquals = str16.equals(il6.CUSTOM_EVENTS.getRawValue());
                                        boolean z3 = value instanceof String;
                                        if (in1Var == in1.CUSTOM && zEquals && z3) {
                                            String str20 = (String) value;
                                            ArrayList arrayList3 = new ArrayList();
                                            try {
                                                Iterator it = bb20.w(new JSONArray(str20)).iterator();
                                                while (it.hasNext()) {
                                                    arrayList3.add(bb20.x(new JSONObject((String) it.next())));
                                                }
                                                if (arrayList3.isEmpty()) {
                                                    arrayList = null;
                                                } else {
                                                    arrayList = new ArrayList();
                                                    Iterator it2 = arrayList3.iterator();
                                                    while (it2.hasNext()) {
                                                        ?? r7 = (Map) it2.next();
                                                        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                                        Iterator it3 = it2;
                                                        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                                        for (String str21 : r7.keySet()) {
                                                            x47.Companion.getClass();
                                                            str21.getClass();
                                                            String str22 = str12;
                                                            x47[] x47VarArrValuesCustom = x47.valuesCustom();
                                                            LinkedHashMap linkedHashMap9 = linkedHashMap5;
                                                            int length3 = x47VarArrValuesCustom.length;
                                                            int i8 = 0;
                                                            while (true) {
                                                                if (i8 < length3) {
                                                                    x47 x47Var2 = x47VarArrValuesCustom[i8];
                                                                    int i9 = i8;
                                                                    if (Intrinsics.f(x47Var2.getRawValue(), str21)) {
                                                                        x47Var = x47Var2;
                                                                    } else {
                                                                        i8 = i9 + 1;
                                                                    }
                                                                } else {
                                                                    x47Var = null;
                                                                }
                                                            }
                                                            qn1 qn1Var = (qn1) vn1.b.get(x47Var);
                                                            if (x47Var == null || qn1Var == null) {
                                                                linkedHashMap2 = linkedHashMap4;
                                                            } else {
                                                                linkedHashMap2 = linkedHashMap4;
                                                                gl6 gl6Var = qn1Var.b;
                                                                il6 il6Var = qn1Var.a;
                                                                if (il6Var == null) {
                                                                    try {
                                                                        String rawValue = gl6Var.getRawValue();
                                                                        if (x47Var == x47.EVENT_NAME && ((String) r7.get(str21)) != null) {
                                                                            Object obj2 = r7.get(str21);
                                                                            if (obj2 == null) {
                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                            }
                                                                            String rawValue2 = (String) obj2;
                                                                            Map map3 = vn1.c;
                                                                            if (map3.containsKey(rawValue2)) {
                                                                                hl6 hl6Var = (hl6) map3.get(rawValue2);
                                                                                rawValue2 = hl6Var == null ? "" : hl6Var.getRawValue();
                                                                            }
                                                                            linkedHashMap8.put(rawValue, rawValue2);
                                                                        } else if (x47Var == x47.EVENT_TIME && ((Integer) r7.get(str21)) != null) {
                                                                            Object obj3 = r7.get(str21);
                                                                            if (obj3 == null) {
                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                                                            }
                                                                            Object objA2 = vn1.a(obj3, str21);
                                                                            if (objA2 == null) {
                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                                                                            }
                                                                            linkedHashMap8.put(rawValue, objA2);
                                                                        }
                                                                    } catch (ClassCastException e2) {
                                                                        ug5 ug5Var4 = ahj.d;
                                                                        ug5.q(ohj.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", lza.b(e2));
                                                                    }
                                                                } else if (il6Var == il6.CUSTOM_DATA) {
                                                                    String rawValue3 = gl6Var.getRawValue();
                                                                    Object obj4 = r7.get(str21);
                                                                    if (obj4 == null || (objA = vn1.a(obj4, str21)) == null) {
                                                                        k530.j("null cannot be cast to non-null type kotlin.Any");
                                                                        return;
                                                                    }
                                                                    linkedHashMap7.put(rawValue3, objA);
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            str12 = str22;
                                                            linkedHashMap5 = linkedHashMap9;
                                                            linkedHashMap4 = linkedHashMap2;
                                                        }
                                                        String str23 = str12;
                                                        LinkedHashMap linkedHashMap10 = linkedHashMap4;
                                                        LinkedHashMap linkedHashMap11 = linkedHashMap5;
                                                        if (!linkedHashMap7.isEmpty()) {
                                                            linkedHashMap8.put(il6.CUSTOM_DATA.getRawValue(), linkedHashMap7);
                                                        }
                                                        arrayList.add(linkedHashMap8);
                                                        it2 = it3;
                                                        str12 = str23;
                                                        linkedHashMap5 = linkedHashMap11;
                                                        linkedHashMap4 = linkedHashMap10;
                                                    }
                                                    str12 = str12;
                                                    linkedHashMap4 = linkedHashMap4;
                                                    linkedHashMap5 = linkedHashMap5;
                                                }
                                            } catch (JSONException e3) {
                                                ug5 ug5Var5 = ahj.d;
                                                ug5.q(ohj.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", str20, e3);
                                            }
                                            if (arrayList != null) {
                                                arrayList2.addAll(arrayList);
                                            }
                                        } else {
                                            str12 = str12;
                                            linkedHashMap4 = linkedHashMap4;
                                            linkedHashMap5 = linkedHashMap5;
                                            pn1.Companion.getClass();
                                            pn1[] pn1VarArrValuesCustom = pn1.valuesCustom();
                                            int length4 = pn1VarArrValuesCustom.length;
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 < length4) {
                                                    pn1Var = pn1VarArrValuesCustom[i10];
                                                    if (!Intrinsics.f(pn1Var.getRawValue(), str16)) {
                                                        i10++;
                                                    }
                                                } else {
                                                    pn1Var = null;
                                                }
                                            }
                                            if (pn1Var != null) {
                                                linkedHashMap6.put(str16, value);
                                            }
                                        }
                                    }
                                    str8 = str18;
                                    str7 = str17;
                                    str9 = str19;
                                    e4fVar3 = e4fVar2;
                                    str12 = str12;
                                    linkedHashMap5 = linkedHashMap5;
                                    linkedHashMap4 = linkedHashMap4;
                                }
                            }
                            str = str7;
                            e4fVar = e4fVar3;
                            str2 = str8;
                            str3 = str9;
                            str4 = str12;
                            LinkedHashMap linkedHashMap12 = linkedHashMap4;
                            LinkedHashMap linkedHashMap13 = linkedHashMap5;
                            if (in1Var != in1.OTHER) {
                                Object obj5 = linkedHashMap3.get(mco.INSTALL_EVENT_TIME.getRawValue());
                                in1Var.getClass();
                                LinkedHashMap linkedHashMap14 = new LinkedHashMap();
                                linkedHashMap14.put(mco.ACTION_SOURCE.getRawValue(), mco.APP.getRawValue());
                                linkedHashMap14.put(il6.USER_DATA.getRawValue(), linkedHashMap12);
                                linkedHashMap14.put(il6.APP_DATA.getRawValue(), linkedHashMap13);
                                linkedHashMap14.putAll(linkedHashMap6);
                                int i11 = un1.c[in1Var.ordinal()];
                                if (i11 != 1) {
                                    if (i11 == 2 && !arrayList2.isEmpty()) {
                                        C = new ArrayList();
                                        for (Map map4 : arrayList2) {
                                            LinkedHashMap linkedHashMap15 = new LinkedHashMap();
                                            linkedHashMap15.putAll(linkedHashMap14);
                                            linkedHashMap15.putAll(map4);
                                            C.add(linkedHashMap15);
                                        }
                                    }
                                } else if (obj5 != null) {
                                    LinkedHashMap linkedHashMap16 = new LinkedHashMap();
                                    linkedHashMap16.putAll(linkedHashMap14);
                                    linkedHashMap16.put(gl6.EVENT_NAME.getRawValue(), mco.MOBILE_APP_INSTALL.getRawValue());
                                    linkedHashMap16.put(gl6.EVENT_TIME.getRawValue(), obj5);
                                    C = a.c(linkedHashMap16);
                                }
                            }
                            if (C == 0) {
                                return;
                            }
                            yn1.b().addAll((Collection) C);
                            iMax = Math.max(0, yn1.b().size() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
                            if (iMax > 0) {
                                List listB2 = p310.b(CollectionsKt.Q(iMax, yn1.b()));
                                listB2.getClass();
                                yn1.d = listB2;
                            }
                            int iMin = Math.min(yn1.b().size(), 10);
                            listB = yn1.b();
                            intRange = new IntRange(0, iMin - 1, 1);
                            if (intRange.isEmpty()) {
                                listM0 = y9a.b;
                            } else {
                                listM0 = CollectionsKt.M0(listB.subList(0, intRange.c + 1));
                            }
                            yn1.b().subList(0, iMin).clear();
                            JSONArray jSONArray = new JSONArray((Collection) listM0);
                            linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("data", jSONArray);
                            wn1Var = yn1.c;
                            if (wn1Var != null) {
                                Intrinsics.l(str);
                                throw null;
                            }
                            linkedHashMap.put("accessKey", wn1Var.c);
                            JSONObject jSONObject2 = new JSONObject(linkedHashMap);
                            ug5 ug5Var6 = ahj.d;
                            ohj ohjVar = ohj.APP_EVENTS;
                            String string2 = jSONObject2.toString(2);
                            string2.getClass();
                            String str24 = str4;
                            str5 = str3;
                            ug5.q(ohjVar, str5, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str24, e4fVar, string2);
                            string = jSONObject2.toString();
                            W = d6e.w("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                            xn1Var = new xn1(listM0, (byte) 0);
                            try {
                                uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str24).openConnection());
                                if (uRLConnection != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                                }
                                httpURLConnection = (HttpURLConnection) uRLConnection;
                                str6 = str2;
                                httpURLConnection.setRequestMethod(str6);
                                if (W != null && (setKeySet = W.keySet()) != null) {
                                    for (String str25 : setKeySet) {
                                        httpURLConnection.setRequestProperty(str25, (String) W.get(str25));
                                    }
                                }
                                if (!httpURLConnection.getRequestMethod().equals(str6) || httpURLConnection.getRequestMethod().equals("PUT")) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                httpURLConnection.setDoOutput(z2);
                                httpURLConnection.setConnectTimeout(60000);
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
                                bufferedWriter.write(string);
                                bufferedWriter.flush();
                                bufferedWriter.close();
                                bufferedOutputStream.close();
                                sb = new StringBuilder();
                                if (yn1.a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                    bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                                    while (true) {
                                        try {
                                            line = bufferedReader.readLine();
                                            if (line != null) {
                                                sb.append(line);
                                            } else {
                                                Unit unit3 = Unit.a;
                                                bufferedReader.close();
                                            }
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                vbh.o(bufferedReader, th3);
                                                throw th4;
                                            }
                                        }
                                    }
                                }
                                String string3 = sb.toString();
                                ug5 ug5Var7 = ahj.d;
                                ug5.q(ohj.APP_EVENTS, str5, "\nResponse Received: \n%s\n%s", string3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                xn1Var.invoke(string3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                return;
                            } catch (UnknownHostException e4) {
                                ug5 ug5Var8 = ahj.d;
                                ug5.q(ohj.APP_EVENTS, str5, "Connection failed, retrying: \n%s", e4.toString());
                                xn1Var.invoke(null, 503);
                                return;
                            } catch (IOException e5) {
                                ug5 ug5Var9 = ahj.d;
                                ug5.q(ohj.DEVELOPER_ERRORS, str5, "Send to server failed: \n%s", e5.toString());
                                return;
                            }
                        }
                        str = "credentials";
                        e4fVar = e4fVar3;
                        str2 = "POST";
                        str3 = "CAPITransformerWebRequests";
                        str4 = str12;
                        C = 0;
                        if (C == 0) {
                            return;
                        }
                        yn1.b().addAll((Collection) C);
                        iMax = Math.max(0, yn1.b().size() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
                        if (iMax > 0) {
                            List listB3 = p310.b(CollectionsKt.Q(iMax, yn1.b()));
                            listB3.getClass();
                            yn1.d = listB3;
                        }
                        int iMin2 = Math.min(yn1.b().size(), 10);
                        listB = yn1.b();
                        intRange = new IntRange(0, iMin2 - 1, 1);
                        if (intRange.isEmpty()) {
                            listM0 = y9a.b;
                        } else {
                            listM0 = CollectionsKt.M0(listB.subList(0, intRange.c + 1));
                        }
                        yn1.b().subList(0, iMin2).clear();
                        JSONArray jSONArray2 = new JSONArray((Collection) listM0);
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("data", jSONArray2);
                        wn1Var = yn1.c;
                        if (wn1Var != null) {
                            Intrinsics.l(str);
                            throw null;
                        }
                        linkedHashMap.put("accessKey", wn1Var.c);
                        JSONObject jSONObject3 = new JSONObject(linkedHashMap);
                        ug5 ug5Var10 = ahj.d;
                        ohj ohjVar2 = ohj.APP_EVENTS;
                        String string4 = jSONObject3.toString(2);
                        string4.getClass();
                        String str26 = str4;
                        str5 = str3;
                        ug5.q(ohjVar2, str5, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str26, e4fVar, string4);
                        string = jSONObject3.toString();
                        W = d6e.w("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                        xn1Var = new xn1(listM0, (byte) 0);
                        uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str26).openConnection());
                        if (uRLConnection != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                        }
                        httpURLConnection = (HttpURLConnection) uRLConnection;
                        str6 = str2;
                        httpURLConnection.setRequestMethod(str6);
                        if (W != null) {
                            while (r6.hasNext()) {
                                httpURLConnection.setRequestProperty(str25, (String) W.get(str25));
                            }
                        }
                        if (httpURLConnection.getRequestMethod().equals(str6)) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        httpURLConnection.setDoOutput(z2);
                        httpURLConnection.setConnectTimeout(60000);
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream2, "UTF-8"));
                        bufferedWriter2.write(string);
                        bufferedWriter2.flush();
                        bufferedWriter2.close();
                        bufferedOutputStream2.close();
                        sb = new StringBuilder();
                        if (yn1.a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                            bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                            while (true) {
                                line = bufferedReader.readLine();
                                if (line != null) {
                                    sb.append(line);
                                } else {
                                    Unit unit4 = Unit.a;
                                    bufferedReader.close();
                                }
                            }
                        }
                        String string5 = sb.toString();
                        ug5 ug5Var11 = ahj.d;
                        ug5.q(ohj.APP_EVENTS, str5, "\nResponse Received: \n%s\n%s", string5, Integer.valueOf(httpURLConnection.getResponseCode()));
                        xn1Var.invoke(string5, Integer.valueOf(httpURLConnection.getResponseCode()));
                        return;
                    } catch (UninitializedPropertyAccessException e6) {
                        e = e6;
                    }
                } catch (UninitializedPropertyAccessException e7) {
                    e = e7;
                    str8 = "CAPITransformerWebRequests";
                }
                ug5 ug5Var12 = ahj.d;
                ug5.q(ohj.DEVELOPER_ERRORS, str8, "\n Credentials not initialized Error when logging: \n%s", e);
                return;
            case 8:
                n82 n82Var = (n82) this.c;
                synchronized (n82Var.a) {
                    try {
                        if (n82Var.m) {
                            return;
                        }
                        long j2 = n82Var.l - 1;
                        n82Var.l = j2;
                        if (j2 > 0) {
                            return;
                        }
                        if (j2 >= 0) {
                            n82Var.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (n82Var.a) {
                            n82Var.n = illegalStateException;
                            break;
                        }
                        return;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 9:
                rc2 rc2Var = (rc2) this.c;
                ((Context) rc2Var.c).unregisterReceiver((qc2) rc2Var.d);
                return;
            case 10:
                qc2 qc2Var = (qc2) this.c;
                if (((rc2) qc2Var.d).b) {
                    ((g2b) qc2Var.b).b.U(3, false);
                    return;
                }
                return;
            case 11:
                ((ps00) this.c).z();
                return;
            case 12:
                q7c q7cVar = (q7c) this.c;
                q7cVar.getClass();
                if (Thread.currentThread() == ((Thread) q7cVar.c)) {
                    q7cVar.f(-1, new r82((byte) 11));
                    return;
                }
                return;
            case 13:
                te3 te3Var = (te3) this.c;
                se3 se3Var = te3Var.g;
                try {
                    long jD = te3Var.b.d();
                    if (!se3Var.hasMessages(34593)) {
                        se3Var.sendMessage(Message.obtain(se3Var, 34593));
                    }
                    te3Var.a(jD);
                    return;
                } catch (Exception e8) {
                    ((zxg) te3Var.c).c(oxg.d, e8);
                    return;
                }
            case 14:
                ((BrazeFeedFragment) this.c).lambda$onRefresh$5();
                return;
            case 15:
                ay3 ay3Var = (ay3) this.c;
                tw3 tw3Var = (tw3) ay3Var.g;
                if (tw3Var != null) {
                    tw3Var.a(null);
                    ay3Var.g = null;
                    return;
                }
                return;
            case 16:
                ((CameraDevice) this.c).close();
                return;
            case 17:
                zy3 zy3Var = (zy3) this.c;
                if (zy3Var.c) {
                    return;
                }
                oo3.D(null, ((az3) zy3Var.e).f.f == xy3.REOPENING || ((az3) zy3Var.e).f.f == xy3.REOPENING_QUIRK);
                boolean zC = ((az3) zy3Var.e).c();
                bz3 bz3Var = ((az3) zy3Var.e).f;
                if (zC) {
                    bz3Var.I(true);
                    return;
                } else {
                    bz3Var.J(true);
                    return;
                }
            case 18:
                ((lz3) ((nz3) this.c).i).c();
                return;
            case 19:
                ((cbg) this.c).clear();
                return;
            case 20:
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(-3);
                runnable.run();
                return;
            case 21:
                vy3 vy3Var = (vy3) this.c;
                if (vy3Var.c.f == xy3.PENDING_OPEN || vy3Var.c.f == xy3.OPENING_WITH_ERROR) {
                    vy3Var.c.J(false);
                    return;
                }
                return;
            case 22:
                n030 n030Var = (n030) this.c;
                if (((bz3) n030Var.b).f == xy3.OPENED) {
                    ((bz3) n030Var.b).C();
                    return;
                }
                return;
            case 23:
                a();
                return;
            case 24:
                b();
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                c();
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                d();
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                e();
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                f();
                return;
            default:
                ComponentActivity.p((ComponentActivity) this.c);
                return;
        }
    }
}
