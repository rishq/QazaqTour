package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzaud;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzeez;
import com.google.android.gms.measurement.internal.zzno;
import com.google.android.gms.measurement.internal.zzo;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yq30 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public yq30(zn60 zn60Var, zzo zzoVar, Bundle bundle) {
        this.b = (byte) 7;
        this.c = zzoVar;
        this.d = bundle;
        this.e = zn60Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v25 */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        gz30 gz30Var;
        eq50 eq50Var;
        t040 t040Var;
        gz30 gz30Var2;
        zzbud zzbudVar;
        Bundle bundle;
        Cursor cursorQuery;
        Bundle bundleC;
        gz30 gz30Var3;
        boolean z = false;
        boolean z2 = true;
        switch (this.b) {
            case 0:
                ua3 ua3Var = (ua3) this.c;
                kx50 kx50Var = (kx50) this.d;
                m860 m860Var = (m860) this.e;
                try {
                    if (!ua3Var.q()) {
                        do60 do60Var = do60.SERVICE_CONNECTION_NOT_READY;
                        db3 db3Var = cw40.j;
                        ua3Var.z(do60Var, 3, db3Var);
                        kx50Var.o(db3Var);
                    } else if (TextUtils.isEmpty(m860Var.c)) {
                        tq40.h("BillingClient", "Please provide a valid purchase token.");
                        do60 do60Var2 = do60.EMPTY_PURCHASE_TOKEN;
                        db3 db3Var2 = cw40.g;
                        ua3Var.z(do60Var2, 3, db3Var2);
                        kx50Var.o(db3Var2);
                    } else if (ua3Var.n) {
                        synchronized (ua3Var.a) {
                            gz30Var = ua3Var.i;
                            break;
                        }
                        if (gz30Var == null) {
                            ua3Var.h(kx50Var, cw40.j, do60.SERVICE_RESET_TO_NULL, null);
                        } else {
                            String packageName = ua3Var.g.getPackageName();
                            String str = m860Var.c;
                            String str2 = ua3Var.c;
                            String str3 = ua3Var.d;
                            long jLongValue = ua3Var.B.longValue();
                            int i = tq40.a;
                            Bundle bundle2 = new Bundle();
                            tq40.b(jLongValue, bundle2, str2, str3);
                            Bundle bundleE3 = ((yx30) gz30Var).E3(packageName, str, bundle2);
                            ((ge5) kx50Var.c).S(cw40.a(tq40.a(bundleE3, "BillingClient"), tq40.f(bundleE3, "BillingClient")));
                        }
                    } else {
                        do60 do60Var3 = do60.API_VERSION_NOT_V9;
                        db3 db3Var3 = cw40.a;
                        ua3Var.z(do60Var3, 3, db3Var3);
                        kx50Var.o(db3Var3);
                    }
                } catch (DeadObjectException e) {
                    ua3Var.h(kx50Var, cw40.j, do60.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e);
                } catch (Exception e2) {
                    ua3Var.h(kx50Var, cw40.h, do60.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e2);
                }
                return null;
            case 1:
                r340 r340Var = (r340) this.c;
                Uri uriA = (Uri) this.d;
                h7g h7gVar = (h7g) this.e;
                try {
                    uriA = (!((Boolean) qb40.d.c.a(xa40.Eb)).booleanValue() || (eq50Var = r340Var.f) == null) ? r340Var.e.a(uriA, r340Var.d, (View) ngn.E3(h7gVar), null) : eq50Var.a(uriA, r340Var.d, (View) ngn.E3(h7gVar), null);
                    break;
                } catch (zzaud e3) {
                    zvz.X("", e3);
                }
                if (uriA.getQueryParameter("ms") != null) {
                    return uriA;
                }
                throw new Exception("Failed to append spam signals to click url.");
            case 2:
                ua3 ua3Var2 = (ua3) this.c;
                xi50 xi50Var = (xi50) this.d;
                ecf ecfVar = (ecf) this.e;
                if (!ua3Var2.q()) {
                    do60 do60Var4 = do60.SERVICE_CONNECTION_NOT_READY;
                    db3 db3Var4 = cw40.j;
                    ua3Var2.z(do60Var4, 7, db3Var4);
                    ok40 ok40Var = tl40.c;
                    fr40 fr40Var = fr40.f;
                    ge5 ge5Var = (ge5) xi50Var.c;
                    db3Var4.getClass();
                    ge5Var.S(new hcr(db3Var4, fr40Var));
                    return null;
                }
                if (!ua3Var2.r) {
                    tq40.h("BillingClient", "Querying product details is not supported.");
                    do60 do60Var5 = do60.PRODUCT_DETAILS_NOT_SUPPORTED;
                    db3 db3Var5 = cw40.o;
                    ua3Var2.z(do60Var5, 7, db3Var5);
                    ok40 ok40Var2 = tl40.c;
                    fr40 fr40Var2 = fr40.f;
                    ge5 ge5Var2 = (ge5) xi50Var.c;
                    db3Var5.getClass();
                    ge5Var2.S(new hcr(db3Var5, fr40Var2));
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ((otr) ((tl40) ecfVar.c).get(0)).getClass();
                tl40 tl40Var = (tl40) ecfVar.c;
                int size = tl40Var.size();
                int i2 = 0;
                while (i2 < size) {
                    int i3 = i2 + 20;
                    ?? arrayList3 = new ArrayList(tl40Var.subList(i2, i3 > size ? size : i3));
                    ArrayList<String> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (?? r12 = z; r12 < size2; r12++) {
                        arrayList4.add(((otr) arrayList3.get(r12)).a);
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putStringArrayList("ITEM_ID_LIST", arrayList4);
                    String str4 = ua3Var2.c;
                    bundle3.putString("playBillingLibraryVersion", str4);
                    try {
                        synchronized (ua3Var2.a) {
                            gz30Var2 = ua3Var2.i;
                            break;
                        }
                        if (gz30Var2 == null) {
                            t040Var = ua3Var2.t(cw40.j, do60.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                        } else {
                            if (ua3Var2.t) {
                                ua3Var2.y.getClass();
                            }
                            ua3Var2.w();
                            ua3Var2.w();
                            ua3Var2.w();
                            ua3Var2.w();
                            gc2 gc2Var = new gc2();
                            gc2Var.a = z;
                            tl40 tl40Var2 = tl40Var;
                            Bundle bundleE4 = ((yx30) gz30Var2).e4(z2 != ua3Var2.u ? 17 : 20, ua3Var2.g.getPackageName(), "subs", bundle3, tq40.d(str4, ua3Var2.d, arrayList3, gc2Var, ua3Var2.B.longValue()));
                            if (bundleE4 == null) {
                                t040Var = ua3Var2.t(cw40.q, do60.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                            } else if (bundleE4.containsKey("DETAILS_LIST")) {
                                ArrayList<String> stringArrayList = bundleE4.getStringArrayList("DETAILS_LIST");
                                if (stringArrayList == null) {
                                    t040Var = ua3Var2.t(cw40.q, do60.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    int size3 = stringArrayList.size();
                                    for (int i4 = 0; i4 < size3; i4++) {
                                        try {
                                            gcr gcrVar = new gcr(stringArrayList.get(i4));
                                            tq40.g("BillingClient", "Got product details: ".concat(gcrVar.toString()));
                                            arrayList5.add(gcrVar);
                                        } catch (JSONException e4) {
                                            t040Var = ua3Var2.t(cw40.a(6, "Error trying to decode SkuDetails."), do60.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e4);
                                        }
                                    }
                                    ArrayList<String> stringArrayList2 = bundleE4.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                    new ArrayList();
                                    try {
                                        ArrayList arrayList6 = new ArrayList();
                                        if (stringArrayList2 == null) {
                                            for (otr otrVar : arrayList3) {
                                                Iterator it = arrayList5.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        arrayList6.add(new gb10(new JSONObject().put("productId", otrVar.a).put(LinkHeader.Parameters.Type, "subs").put("statusCode", 0).toString()));
                                                    }
                                                    gcr gcrVar2 = (gcr) it.next();
                                                    if (otrVar.a.equals(gcrVar2.c) && "subs".equals(gcrVar2.d)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            Iterator<String> it2 = stringArrayList2.iterator();
                                            while (it2.hasNext()) {
                                                gb10 gb10Var = new gb10(it2.next());
                                                tq40.g("BillingClient", "Got unfetchedProduct: ".concat(gb10Var.toString()));
                                                arrayList6.add(gb10Var);
                                            }
                                        }
                                        arrayList.addAll(arrayList5);
                                        arrayList2.addAll(arrayList6);
                                        tl40Var = tl40Var2;
                                        i2 = i3;
                                        z = false;
                                        z2 = true;
                                    } catch (JSONException e5) {
                                        t040Var = ua3Var2.t(cw40.a(6, "Error trying to decode SkuDetails."), do60.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e5);
                                    }
                                }
                            } else {
                                int iA = tq40.a(bundleE4, "BillingClient");
                                String strF = tq40.f(bundleE4, "BillingClient");
                                t040Var = iA != 0 ? ua3Var2.t(cw40.a(iA, strF), do60.BILLING_RESULT_RECEIVED_FROM_PHONESKY, fbu.f(iA, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : ua3Var2.t(cw40.a(6, strF), do60.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                            }
                        }
                        break;
                    } catch (DeadObjectException e6) {
                        t040Var = ua3Var2.t(cw40.j, do60.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e6);
                    } catch (Exception e7) {
                        t040Var = ua3Var2.t(cw40.h, do60.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e7);
                    }
                    ((ge5) xi50Var.c).S(new hcr(cw40.a(t040Var.d, (String) t040Var.e), (ArrayList) t040Var.c));
                    return null;
                }
                t040Var = new t040(0, "", arrayList, arrayList2);
                ((ge5) xi50Var.c).S(new hcr(cw40.a(t040Var.d, (String) t040Var.e), (ArrayList) t040Var.c));
                return null;
            case 3:
                r340 r340Var2 = (r340) this.c;
                List<Uri> list = (List) this.d;
                h7g h7gVar2 = (h7g) this.e;
                q340 q340Var = r340Var2.e.b;
                String strI = q340Var != null ? q340Var.i(r340Var2.d, (View) ngn.E3(h7gVar2), null) : "";
                if (TextUtils.isEmpty(strI)) {
                    throw new Exception("Failed to get view signals.");
                }
                ArrayList arrayList7 = new ArrayList();
                for (Uri uri : list) {
                    if (r340.h4(uri, r340Var2.A, r340Var2.B)) {
                        arrayList7.add(r340.j4(uri, "ms", strI));
                    } else {
                        zvz.W("Not a Google URL: ".concat(String.valueOf(uri)));
                        arrayList7.add(uri);
                    }
                }
                if (arrayList7.isEmpty()) {
                    throw new Exception("Empty impression URLs result.");
                }
                return arrayList7;
            case 4:
                gbl gblVar = (gbl) this.c;
                qr50 qr50Var = (qr50) this.d;
                Bundle bundle4 = (Bundle) this.e;
                k050 k050Var = (k050) qr50Var.d.get();
                Bundle bundle5 = k050Var.a;
                String str5 = (String) ((lpi) ((pl60) gblVar.h).g()).get();
                boolean z3 = ((Boolean) qb40.d.c.a(xa40.F6)).booleanValue() && ((mp60) gblVar.k).k();
                String str6 = (String) gblVar.i;
                return new zzbud(bundle5, (VersionInfoParcel) gblVar.d, (ApplicationInfo) gblVar.e, (String) gblVar.a, (ArrayList) gblVar.f, (PackageInfo) gblVar.g, str5, str6, null, null, z3, ((dq50) gblVar.l).a(), bundle4, k050Var.b);
            case 5:
                b650 b650Var = new b650();
                JSONObject jSONObject = (JSONObject) this.e;
                int iOptInt = jSONObject.optInt("template_id", -1);
                synchronized (b650Var) {
                    b650Var.a = iOptInt;
                }
                String strOptString = jSONObject.optString("custom_template_id");
                synchronized (b650Var) {
                    b650Var.u = strOptString;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
                String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("omid_partner_name") : null;
                zp50 zp50Var = (zp50) this.c;
                synchronized (b650Var) {
                    b650Var.y = strOptString2;
                }
                dq50 dq50Var = (dq50) zp50Var.a.c;
                if (!dq50Var.g.contains(Integer.toString(b650Var.g()))) {
                    throw new zzeez(1, fbu.f(b650Var.g(), "Invalid template ID: "));
                }
                if (b650Var.g() == 3) {
                    if (b650Var.a() == null) {
                        throw new zzeez(1, "No custom template id for custom template ad response.");
                    }
                    if (!dq50Var.h.contains(b650Var.a())) {
                        throw new zzeez(1, "Unexpected custom template id in the response.");
                    }
                }
                fp50 fp50Var = (fp50) this.d;
                double dOptDouble = jSONObject.optDouble("rating", -1.0d);
                synchronized (b650Var) {
                    b650Var.r = dOptDouble;
                }
                String strOptString3 = jSONObject.optString("headline", null);
                if (fp50Var.M) {
                    g470 g470Var = g470.A;
                    m170 m170Var = g470Var.c;
                    Resources resourcesB = g470Var.g.b();
                    strOptString3 = d6e.o(resourcesB != null ? resourcesB.getString(R.string.s7) : "Test Ad", " : ", strOptString3);
                }
                b650Var.d("headline", strOptString3);
                b650Var.d("body", jSONObject.optString("body", null));
                b650Var.d("call_to_action", jSONObject.optString("call_to_action", null));
                b650Var.d("store", jSONObject.optString("store", null));
                b650Var.d("price", jSONObject.optString("price", null));
                b650Var.d("advertiser", jSONObject.optString("advertiser", null));
                return b650Var;
            case 6:
                mm40 mm40Var = (mm40) ((qr50) this.c).d.get();
                if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue() && (bundle = (zzbudVar = (zzbud) this.d).n) != null) {
                    bundle.putLong(fa50.GET_AD_DICTIONARY_SDKCORE_START.zza(), mm40Var.j);
                    zzbudVar.n.putLong(fa50.GET_AD_DICTIONARY_SDKCORE_END.zza(), mm40Var.k);
                }
                return new oe50((JSONObject) ((qr50) this.e).d.get(), mm40Var);
            case 7:
                ax60 ax60Var = ((zn60) this.e).b;
                ax60Var.e0();
                zzo zzoVar = (zzo) this.c;
                Bundle bundle6 = (Bundle) this.d;
                ax60Var.m().S1();
                pz60.a();
                wu30 wu30VarT = ax60Var.T();
                String str7 = zzoVar.b;
                if (!wu30VarT.e2(str7, se40.G0) || str7 == null) {
                    return new ArrayList();
                }
                if (bundle6 != null) {
                    int[] intArray = bundle6.getIntArray("uriSources");
                    long[] longArray = bundle6.getLongArray("uriTimestamps");
                    if (intArray != null) {
                        if (longArray == null || longArray.length != intArray.length) {
                            ax60Var.j().h.b("Uri sources and timestamps do not match");
                        } else {
                            for (int i5 = 0; i5 < intArray.length; i5++) {
                                vy30 vy30Var = ax60Var.d;
                                ax60.A(vy30Var);
                                int i6 = intArray[i5];
                                long j = longArray[i5];
                                cn1.u(str7);
                                vy30Var.S1();
                                vy30Var.Y1();
                                try {
                                    int iDelete = vy30Var.a2().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str7, String.valueOf(i6), String.valueOf(j)});
                                    vy30Var.j().p.d("Pruned " + iDelete + " trigger URIs. appId, source, timestamp", str7, Integer.valueOf(i6), Long.valueOf(j));
                                } catch (SQLiteException e8) {
                                    vy30Var.j().h.c("Error pruning trigger URIs. appId", qc60.a2(str7), e8);
                                }
                            }
                        }
                    }
                }
                vy30 vy30Var2 = ax60Var.d;
                ax60.A(vy30Var2);
                cn1.u(str7);
                vy30Var2.S1();
                vy30Var2.Y1();
                ArrayList arrayList8 = new ArrayList();
                try {
                    cursorQuery = vy30Var2.a2().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str7}, null, null, "rowid", null);
                    try {
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                cursorQuery.close();
                                return arrayList8;
                            }
                            do {
                                String string = cursorQuery.getString(0);
                                if (string == null) {
                                    string = "";
                                }
                                arrayList8.add(new zzno(cursorQuery.getInt(2), cursorQuery.getLong(1), string));
                                break;
                            } while (cursorQuery.moveToNext());
                            cursorQuery.close();
                            return arrayList8;
                        } catch (SQLiteException e9) {
                            e = e9;
                            vy30Var2.j().h.c("Error querying trigger uris. appId", qc60.a2(str7), e);
                            List list2 = Collections.EMPTY_LIST;
                            if (cursorQuery == null) {
                                return list2;
                            }
                            cursorQuery.close();
                            return list2;
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    cursorQuery = null;
                }
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            case 8:
                kvf.q(((rx60) this.c).c, jo.BANNER, (to) this.d, (zy60) this.e);
                return Boolean.TRUE;
            default:
                ua3 ua3Var3 = (ua3) this.c;
                String str8 = (String) this.d;
                String str9 = (String) this.e;
                try {
                    synchronized (ua3Var3.a) {
                        gz30Var3 = ua3Var3.i;
                        break;
                    }
                    return gz30Var3 == null ? tq40.c(cw40.j, do60.SERVICE_RESET_TO_NULL) : ((yx30) gz30Var3).a4(ua3Var3.g.getPackageName(), str8, str9);
                } catch (DeadObjectException e11) {
                    db3 db3Var6 = cw40.j;
                    do60 do60Var6 = do60.LAUNCH_BILLING_FLOW_EXCEPTION;
                    String strA = nu40.a(e11);
                    bundleC = tq40.c(db3Var6, do60Var6);
                    if (strA != null) {
                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                    }
                    return bundleC;
                } catch (Exception e12) {
                    db3 db3Var7 = cw40.h;
                    do60 do60Var7 = do60.LAUNCH_BILLING_FLOW_EXCEPTION;
                    String strA2 = nu40.a(e12);
                    bundleC = tq40.c(db3Var7, do60Var7);
                    if (strA2 != null) {
                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                    }
                    return bundleC;
                }
        }
    }

    public /* synthetic */ yq30(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
