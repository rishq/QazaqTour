package defpackage;

import android.os.Parcelable;
import android.util.JsonReader;
import com.appsflyer.AdRevenueScheme;
import com.google.android.gms.ads.internal.client.zzt;
import com.google.android.gms.internal.ads.zzbvb;
import com.google.android.gms.internal.ads.zzbwk;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fp50 {
    public final zzbwk A;
    public final String B;
    public final JSONObject C;
    public final JSONObject D;
    public final String E;
    public final String F;
    public final String G;
    public final String H;
    public final String I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final int Q;
    public final int R;
    public final boolean S;
    public final boolean T;
    public final String U;
    public final sk40 V;
    public final boolean W;
    public final boolean X;
    public final int Y;
    public final String Z;
    public final List a;
    public final int a0;
    public final int b;
    public final String b0;
    public final List c;
    public final boolean c0;
    public final List d;
    public final kl40 d0;
    public final int e;
    public final zzt e0;
    public final List f;
    public final String f0;
    public final List g;
    public final boolean g0;
    public final List h;
    public final JSONObject h0;
    public final List i;
    public final boolean i0;
    public final String j;
    public final JSONObject j0;
    public final String k;
    public final boolean k0;
    public final zzbvb l;
    public final String l0;
    public final List m;
    public final boolean m0;
    public final List n;
    public final String n0;
    public final List o;
    public final String o0;
    public final List p;
    public final String p0;
    public final int q;
    public final boolean q0;
    public final List r;
    public final boolean r0;
    public final ip50 s;
    public final int s0;
    public final List t;
    public final String t0;
    public final List u;
    public final List u0;
    public final JSONObject v;
    public final boolean v0;
    public final String w;
    public final HashMap w0;
    public final String x;
    public final sk40 x0;
    public final String y;
    public final vu60 y0;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:12:0x00e7 A[PHI: r81 r82 r83 r85
  0x00e7: PHI (r81v76 java.util.List) = 
  (r81v7 java.util.List)
  (r81v8 java.util.List)
  (r81v9 java.util.List)
  (r81v10 java.util.List)
  (r81v66 java.util.List)
  (r81v77 java.util.List)
 binds: [B:301:0x096b, B:298:0x0953, B:295:0x093b, B:284:0x08c9, B:81:0x0283, B:11:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00e7: PHI (r82v77 java.util.List) = 
  (r82v6 java.util.List)
  (r82v7 java.util.List)
  (r82v8 java.util.List)
  (r82v9 java.util.List)
  (r82v66 java.util.List)
  (r82v78 java.util.List)
 binds: [B:301:0x096b, B:298:0x0953, B:295:0x093b, B:284:0x08c9, B:81:0x0283, B:11:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00e7: PHI (r83v15 java.lang.String) = 
  (r83v4 java.lang.String)
  (r83v5 java.lang.String)
  (r83v6 java.lang.String)
  (r83v7 java.lang.String)
  (r83v9 java.lang.String)
  (r83v16 java.lang.String)
 binds: [B:301:0x096b, B:298:0x0953, B:295:0x093b, B:284:0x08c9, B:81:0x0283, B:11:0x00df] A[DONT_GENERATE, DONT_INLINE]
  0x00e7: PHI (r85v76 java.util.List) = 
  (r85v4 java.util.List)
  (r85v5 java.util.List)
  (r85v6 java.util.List)
  (r85v7 java.util.List)
  (r85v64 java.util.List)
  (r85v77 java.util.List)
 binds: [B:301:0x096b, B:298:0x0953, B:295:0x093b, B:284:0x08c9, B:81:0x0283, B:11:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:315:0x09f3 A[PHI: r81 r82 r83 r85
  0x09f3: PHI (r81v75 java.util.List) = (r81v4 java.util.List), (r81v5 java.util.List), (r81v6 java.util.List), (r81v76 java.util.List) binds: [B:313:0x09eb, B:310:0x09d2, B:307:0x09b9, B:12:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x09f3: PHI (r82v76 java.util.List) = (r82v3 java.util.List), (r82v4 java.util.List), (r82v5 java.util.List), (r82v77 java.util.List) binds: [B:313:0x09eb, B:310:0x09d2, B:307:0x09b9, B:12:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x09f3: PHI (r83v14 java.lang.String) = (r83v1 java.lang.String), (r83v2 java.lang.String), (r83v3 java.lang.String), (r83v15 java.lang.String) binds: [B:313:0x09eb, B:310:0x09d2, B:307:0x09b9, B:12:0x00e7] A[DONT_GENERATE, DONT_INLINE]
  0x09f3: PHI (r85v75 java.util.List) = (r85v1 java.util.List), (r85v2 java.util.List), (r85v3 java.util.List), (r85v76 java.util.List) binds: [B:313:0x09eb, B:310:0x09d2, B:307:0x09b9, B:12:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    public fp50(JsonReader jsonReader) throws IOException {
        String str;
        List list;
        List list2;
        List list3;
        int i;
        List listF = Collections.EMPTY_LIST;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        HashMap map = new HashMap();
        jsonReader.beginObject();
        String str2 = "";
        List listA = listF;
        List listF2 = listA;
        List listF3 = listF2;
        List listF4 = listF3;
        List listA2 = listF4;
        JSONObject jSONObjectI = jSONObject;
        JSONObject jSONObjectI2 = jSONObject2;
        JSONObject jSONObjectI3 = jSONObject3;
        JSONObject jSONObjectI4 = jSONObject4;
        JSONObject jSONObjectI5 = jSONObject5;
        JSONObject jSONObjectI6 = jSONObject6;
        List listF5 = g260Var;
        HashMap map2 = map;
        String strNextString = "";
        String strNextString2 = strNextString;
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String strNextString5 = strNextString4;
        String string = strNextString5;
        String strNextString6 = string;
        String strNextString7 = strNextString6;
        String strNextString8 = strNextString7;
        String strNextString9 = strNextString8;
        String strNextString10 = strNextString9;
        String strNextString11 = strNextString10;
        String strNextString12 = strNextString11;
        String strNextString13 = strNextString12;
        String strNextString14 = strNextString13;
        String strNextString15 = strNextString14;
        String strNextString16 = strNextString15;
        String strNextString17 = strNextString16;
        String strNextString18 = strNextString17;
        String strNextString19 = strNextString18;
        int i2 = 0;
        int i3 = 0;
        zzbvb zzbvbVarZ = null;
        int iNextInt = 0;
        ip50 ip50Var = null;
        zzbwk zzbwkVar = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        boolean zNextBoolean3 = false;
        boolean zNextBoolean4 = false;
        boolean zNextBoolean5 = false;
        boolean zNextBoolean6 = false;
        boolean zNextBoolean7 = false;
        int i4 = -1;
        int iNextInt2 = 0;
        boolean zNextBoolean8 = false;
        boolean zNextBoolean9 = false;
        boolean zNextBoolean10 = false;
        int iNextInt3 = 0;
        int iNextInt4 = -1;
        boolean zNextBoolean11 = false;
        kl40 kl40Var = null;
        zzt zztVar = null;
        boolean zNextBoolean12 = false;
        boolean zNextBoolean13 = false;
        boolean zNextBoolean14 = false;
        String strNextString20 = null;
        boolean zNextBoolean15 = false;
        boolean zNextBoolean16 = false;
        boolean zNextBoolean17 = false;
        boolean zNextBoolean18 = false;
        int iNextInt5 = 0;
        boolean zNextBoolean19 = false;
        sk40 sk40Var = null;
        vu60 vu60Var = null;
        List listF6 = listA2;
        List listF7 = listF6;
        List listF8 = listF7;
        List listF9 = listF8;
        List listF10 = listF9;
        List listF11 = listF10;
        List listF12 = listF11;
        List listF13 = listF12;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            String str3 = strNextName == null ? str2 : strNextName;
            switch (str3.hashCode()) {
                case -2138196627:
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    String str4 = str3;
                    list3 = listF3;
                    if (str4.equals("ad_source_instance_name")) {
                        strNextString14 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1980587809:
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    String str5 = str3;
                    list3 = listF3;
                    if (str5.equals("debug_signals")) {
                        jSONObjectI2 = al40.i(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1965512151:
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    String str6 = str3;
                    list3 = listF3;
                    if (str6.equals("omid_settings")) {
                        jSONObjectI4 = al40.i(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1964744830:
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    String str7 = str3;
                    list3 = listF3;
                    if (str7.equals("offline_ad_config")) {
                        qa40 qa40Var = xa40.l8;
                        qa40Var.getClass();
                        if (((Boolean) qb40.d.c.a(qa40Var)).booleanValue()) {
                            JSONObject jSONObjectI7 = al40.i(jsonReader);
                            vu60Var = new vu60(jSONObjectI7.optInt("impression_prerequisite", 0), jSONObjectI7.optInt("click_prerequisite", 0), jSONObjectI7.optBoolean("notification_flow_enabled", false));
                        } else {
                            jsonReader.skipValue();
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1871425831:
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    String str8 = str3;
                    list3 = listF3;
                    if (str8.equals("recursive_server_response_data")) {
                        strNextString17 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1843156475:
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    String str9 = str3;
                    list3 = listF3;
                    if (str9.equals("is_consent")) {
                        zNextBoolean18 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1828733410:
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    String str10 = str3;
                    list3 = listF3;
                    if (str10.equals("network_ping_config")) {
                        qa40 qa40Var2 = xa40.j8;
                        qa40Var2.getClass();
                        if (((Boolean) qb40.d.c.a(qa40Var2)).booleanValue()) {
                            JSONObject jSONObjectOptJSONObject = al40.i(jsonReader).optJSONObject("ping_strategy");
                            sk40Var = new sk40(jSONObjectOptJSONObject == null ? new pv60(1, 0, 1.0d, false) : new pv60(jSONObjectOptJSONObject.optInt("max_attempts", 1), jSONObjectOptJSONObject.optInt("initial_backoff_ms", 0), jSONObjectOptJSONObject.optDouble("backoff_multiplier", 1.0d), jSONObjectOptJSONObject.optBoolean("buffer_after_max_attempts", false)));
                        } else {
                            jsonReader.skipValue();
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1812055556:
                    list = listA;
                    list2 = listF2;
                    String str11 = str3;
                    list3 = listF3;
                    if (str11.equals("play_prewarm_options")) {
                        JSONObject jSONObjectI8 = al40.i(jsonReader);
                        str = str2;
                        kl40Var = new kl40(jSONObjectI8.optBoolean("enable_prewarming", false), jSONObjectI8.optString("prefetch_url", str2), jSONObjectI8.optBoolean("skip_offline_notification_flow", false));
                    } else {
                        str = str2;
                        jsonReader.skipValue();
                    }
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1785028569:
                    list = listA;
                    list2 = listF2;
                    String str12 = str3;
                    list3 = listF3;
                    if (str12.equals("parallel_key")) {
                        strNextString19 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1776946669:
                    list = listA;
                    list2 = listF2;
                    String str13 = str3;
                    list3 = listF3;
                    if (str13.equals("ad_source_name")) {
                        strNextString12 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1662989631:
                    list = listA;
                    list2 = listF2;
                    String str14 = str3;
                    list3 = listF3;
                    if (str14.equals("is_interscroller")) {
                        zNextBoolean12 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1620470467:
                    list = listA;
                    list2 = listF2;
                    String str15 = str3;
                    list3 = listF3;
                    if (str15.equals("backend_query_id")) {
                        strNextString9 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1550155393:
                    list = listA;
                    list2 = listF2;
                    String str16 = str3;
                    list3 = listF3;
                    if (str16.equals("nofill_urls")) {
                        listF13 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1440104884:
                    list = listA;
                    list2 = listF2;
                    String str17 = str3;
                    list3 = listF3;
                    if (str17.equals("is_custom_close_blocked")) {
                        zNextBoolean6 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1439500848:
                    list = listA;
                    list2 = listF2;
                    String str18 = str3;
                    list3 = listF3;
                    if (str18.equals("orientation")) {
                        String strNextString21 = jsonReader.nextString();
                        i4 = "landscape".equalsIgnoreCase(strNextString21) ? 6 : "portrait".equalsIgnoreCase(strNextString21) ? 7 : -1;
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1428969291:
                    list = listA;
                    list2 = listF2;
                    String str19 = str3;
                    list3 = listF3;
                    if (str19.equals("enable_omid")) {
                        zNextBoolean8 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1406227629:
                    list = listA;
                    list2 = listF2;
                    String str20 = str3;
                    list3 = listF3;
                    if (str20.equals("buffer_click_url_as_ready_to_ping")) {
                        zNextBoolean16 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1403779768:
                    list = listA;
                    list2 = listF2;
                    String str21 = str3;
                    list3 = listF3;
                    if (str21.equals("showable_impression_type")) {
                        iNextInt3 = jsonReader.nextInt();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1375413093:
                    list = listA;
                    list2 = listF2;
                    String str22 = str3;
                    list3 = listF3;
                    if (str22.equals("ad_cover")) {
                        jSONObjectI5 = al40.i(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1360811658:
                    list = listA;
                    list2 = listF2;
                    String str23 = str3;
                    list3 = listF3;
                    if (str23.equals("ad_sizes")) {
                        listA2 = gp50.a(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1306015996:
                    list = listA;
                    list2 = listF2;
                    String str24 = str3;
                    list3 = listF3;
                    if (str24.equals("adapters")) {
                        listF4 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1303332046:
                    list = listA;
                    list2 = listF2;
                    String str25 = str3;
                    list3 = listF3;
                    if (str25.equals("test_mode_enabled")) {
                        zNextBoolean5 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1289032093:
                    list = listA;
                    list2 = listF2;
                    String str26 = str3;
                    list3 = listF3;
                    if (str26.equals("extras")) {
                        jSONObjectI3 = al40.i(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1240082064:
                    list = listA;
                    list2 = listF2;
                    String str27 = str3;
                    list3 = listF3;
                    if (!str27.equals("ad_event_value")) {
                        str = str2;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        JSONObject jSONObjectI9 = al40.i(jsonReader);
                        Parcelable.Creator<zzt> creator = zzt.CREATOR;
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                        zztVar = new zzt(jSONObjectI9.getLong("value"), jSONObjectI9.getString("currency"), jSONObjectI9.getInt("type_num"), jSONObjectI9.getInt("precision_num"));
                    }
                    break;
                case -1234181075:
                    list = listA;
                    list2 = listF2;
                    String str28 = str3;
                    list3 = listF3;
                    if (str28.equals("allow_pub_rendered_attribution")) {
                        zNextBoolean = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1168140544:
                    list = listA;
                    list2 = listF2;
                    String str29 = str3;
                    list3 = listF3;
                    if (!str29.equals("presentation_error_urls")) {
                        str = str2;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        listF2 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                    }
                    break;
                case -1152230954:
                    list = listA;
                    list2 = listF2;
                    String str30 = str3;
                    list3 = listF3;
                    if (str30.equals(AdRevenueScheme.AD_TYPE)) {
                        String strNextString22 = jsonReader.nextString();
                        if ("banner".equals(strNextString22)) {
                            i2 = 1;
                        } else {
                            if ("interstitial".equals(strNextString22)) {
                                i = 2;
                            } else if ("native_express".equals(strNextString22)) {
                                i2 = 3;
                            } else if ("native".equals(strNextString22)) {
                                i = 4;
                            } else if ("rewarded".equals(strNextString22)) {
                                i = 5;
                            } else {
                                i2 = "app_open_ad".equals(strNextString22) ? 6 : "rewarded_interstitial".equals(strNextString22) ? 7 : 0;
                            }
                            i2 = i;
                        }
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1146534047:
                    list = listA;
                    list2 = listF2;
                    String str31 = str3;
                    list3 = listF3;
                    if (str31.equals("is_scroll_aware")) {
                        zNextBoolean10 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1115838944:
                    list = listA;
                    list2 = listF2;
                    String str32 = str3;
                    list3 = listF3;
                    if (str32.equals("fill_urls")) {
                        listF12 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1081936678:
                    list = listA;
                    list2 = listF2;
                    String str33 = str3;
                    list3 = listF3;
                    if (str33.equals("allocation_id")) {
                        strNextString3 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1078050970:
                    list = listA;
                    list2 = listF2;
                    String str34 = str3;
                    list3 = listF3;
                    if (str34.equals("video_complete_urls")) {
                        listF11 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -1051269058:
                    list = listA;
                    list2 = listF2;
                    String str35 = str3;
                    list3 = listF3;
                    if (str35.equals("active_view")) {
                        string = al40.i(jsonReader).toString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -982608540:
                    list = listA;
                    list2 = listF2;
                    String str36 = str3;
                    list3 = listF3;
                    if (str36.equals("valid_from_timestamp")) {
                        strNextString2 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -972056451:
                    list = listA;
                    list2 = listF2;
                    String str37 = str3;
                    list3 = listF3;
                    if (str37.equals("ad_source_instance_id")) {
                        strNextString15 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -776859333:
                    list = listA;
                    list2 = listF2;
                    String str38 = str3;
                    list3 = listF3;
                    if (str38.equals("click_urls")) {
                        listF6 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -570101180:
                    list = listA;
                    list2 = listF2;
                    String str39 = str3;
                    list3 = listF3;
                    if (str39.equals("late_load_urls")) {
                        listF5 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -544216775:
                    list = listA;
                    list2 = listF2;
                    String str40 = str3;
                    list3 = listF3;
                    if (!str40.equals("safe_browsing")) {
                        str = str2;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        JSONObject jSONObjectI10 = al40.i(jsonReader);
                        Parcelable.Creator<zzbwk> creator2 = zzbwk.CREATOR;
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                        zzbwkVar = new zzbwk(jSONObjectI10.optString("click_string", str2), jSONObjectI10.optString("report_url", str2), jSONObjectI10.optBoolean("rendered_ad_enabled", false), jSONObjectI10.optBoolean("non_malicious_reporting_enabled", false), al40.d(jSONObjectI10.optJSONArray("allowed_headers"), null), jSONObjectI10.optBoolean("protection_enabled", false), jSONObjectI10.optBoolean("malicious_reporting_enabled", false), al40.d(jSONObjectI10.optJSONArray("webview_permissions"), null));
                    }
                    break;
                case -437057161:
                    list = listA;
                    list2 = listF2;
                    String str41 = str3;
                    list3 = listF3;
                    if (str41.equals("imp_urls")) {
                        listF7 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -404433734:
                    list = listA;
                    list2 = listF2;
                    String str42 = str3;
                    list3 = listF3;
                    if (str42.equals("rtb_native_required_assets")) {
                        jSONObjectI6 = al40.i(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -404326515:
                    list = listA;
                    list2 = listF2;
                    String str43 = str3;
                    list3 = listF3;
                    if (str43.equals("render_timeout_ms")) {
                        iNextInt2 = jsonReader.nextInt();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -397704715:
                    list = listA;
                    list2 = listF2;
                    String str44 = str3;
                    list3 = listF3;
                    if (str44.equals("ad_close_time_ms")) {
                        iNextInt4 = jsonReader.nextInt();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -388807511:
                    list = listA;
                    list2 = listF2;
                    String str45 = str3;
                    list3 = listF3;
                    if (str45.equals("content_url")) {
                        strNextString20 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -369773488:
                    list = listA;
                    list2 = listF2;
                    String str46 = str3;
                    list3 = listF3;
                    if (str46.equals("is_close_button_enabled")) {
                        jsonReader.nextBoolean();
                        str = str2;
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -213449460:
                    list = listA;
                    list2 = listF2;
                    String str47 = str3;
                    list3 = listF3;
                    if (str47.equals("force_disable_hardware_acceleration")) {
                        zNextBoolean15 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -213424028:
                    list = listA;
                    list2 = listF2;
                    String str48 = str3;
                    list3 = listF3;
                    if (str48.equals("watermark")) {
                        strNextString8 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -180214626:
                    list = listA;
                    list2 = listF2;
                    String str49 = str3;
                    list3 = listF3;
                    if (str49.equals("native_required_asset_viewability")) {
                        zNextBoolean14 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -154616268:
                    list = listA;
                    list2 = listF2;
                    String str50 = str3;
                    list3 = listF3;
                    if (str50.equals("is_offline_ad")) {
                        zNextBoolean13 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case -29338502:
                    list = listA;
                    list2 = listF2;
                    String str51 = str3;
                    list3 = listF3;
                    if (str51.equals("allow_custom_click_gesture")) {
                        zNextBoolean3 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 3107:
                    list = listA;
                    list2 = listF2;
                    String str52 = str3;
                    list3 = listF3;
                    if (!str52.equals("ad")) {
                        str = str2;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        ip50Var = new ip50(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    break;
                case 3355:
                    list = listA;
                    list2 = listF2;
                    String str53 = str3;
                    list3 = listF3;
                    if (str53.equals("id")) {
                        strNextString4 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 3076010:
                    list = listA;
                    list2 = listF2;
                    String str54 = str3;
                    list3 = listF3;
                    if (str54.equals("data")) {
                        jSONObjectI = al40.i(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 37109963:
                    list = listA;
                    list2 = listF2;
                    String str55 = str3;
                    list3 = listF3;
                    if (str55.equals("request_id")) {
                        strNextString16 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 63195984:
                    list = listA;
                    list2 = listF2;
                    String str56 = str3;
                    list3 = listF3;
                    if (str56.equals("render_test_label")) {
                        zNextBoolean4 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 107433883:
                    list = listA;
                    list2 = listF2;
                    String str57 = str3;
                    list3 = listF3;
                    if (str57.equals("qdata")) {
                        strNextString5 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 230323073:
                    list = listA;
                    list2 = listF2;
                    String str58 = str3;
                    list3 = listF3;
                    if (str58.equals("ad_load_urls")) {
                        listF8 = al40.f(jsonReader);
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 418392395:
                    list = listA;
                    list2 = listF2;
                    String str59 = str3;
                    list3 = listF3;
                    if (str59.equals("is_closable_area_disabled")) {
                        zNextBoolean7 = jsonReader.nextBoolean();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 542250332:
                    list = listA;
                    list2 = listF2;
                    String str60 = str3;
                    list3 = listF3;
                    if (str60.equals("consent_form_action_identifier")) {
                        iNextInt5 = jsonReader.nextInt();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 549176928:
                    list = listA;
                    list2 = listF2;
                    String str61 = str3;
                    list3 = listF3;
                    if (str61.equals("presentation_error_timeout_ms")) {
                        iNextInt = jsonReader.nextInt();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 597473788:
                    list = listA;
                    list2 = listF2;
                    String str62 = str3;
                    list3 = listF3;
                    if (str62.equals("debug_dialog_string")) {
                        strNextString6 = jsonReader.nextString();
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 754887508:
                    list = listA;
                    list2 = listF2;
                    String str63 = str3;
                    list3 = listF3;
                    if (str63.equals("container_sizes")) {
                        listA = gp50.a(jsonReader);
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 791122864:
                    list = listA;
                    list2 = listF2;
                    String str64 = str3;
                    list3 = listF3;
                    if (str64.equals("impression_type")) {
                        int iNextInt6 = jsonReader.nextInt();
                        i3 = (iNextInt6 == 0 || iNextInt6 == 1 || iNextInt6 == 3) ? iNextInt6 : 0;
                        listA = list;
                        listF3 = list3;
                        listF2 = list2;
                    }
                    str = str2;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 805095541:
                    if (!str3.equals("analytics_event_name_to_parameters_map")) {
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        str = str2;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        qa40 qa40Var3 = xa40.d0;
                        qa40Var3.getClass();
                        if (!((Boolean) qb40.d.c.a(qa40Var3)).booleanValue()) {
                            list = listA;
                            list2 = listF2;
                            list3 = listF3;
                            jsonReader.skipValue();
                            str = str2;
                            listA = list;
                            listF3 = list3;
                            str2 = str;
                            listF2 = list2;
                        } else {
                            HashMap map3 = new HashMap();
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                String strNextName2 = jsonReader.nextName();
                                List list4 = listA;
                                HashMap map4 = new HashMap();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    map4.put(jsonReader.nextName(), jsonReader.nextString());
                                    listF3 = listF3;
                                    listF2 = listF2;
                                }
                                jsonReader.endObject();
                                map3.put(strNextName2, map4);
                                listA = list4;
                            }
                            jsonReader.endObject();
                            map2 = map3;
                        }
                    }
                    break;
                case 1010584092:
                    if (!str3.equals("transaction_id")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        strNextString = jsonReader.nextString();
                    }
                    break;
                case 1100650276:
                    if (!str3.equals("rewards")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        zzbvbVarZ = zzbvb.Z(al40.g(jsonReader));
                    }
                    break;
                case 1141602460:
                    if (!str3.equals("adapter_response_info_key")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        strNextString18 = jsonReader.nextString();
                    }
                    break;
                case 1186014765:
                    if (str3.equals("cache_hit_urls")) {
                        al40.f(jsonReader);
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    }
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    list3 = listF3;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
                case 1321720943:
                    if (!str3.equals("allow_pub_owned_ad_view")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        zNextBoolean2 = jsonReader.nextBoolean();
                    }
                    break;
                case 1422388341:
                    if (!str3.equals("is_collapsible")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        zNextBoolean17 = jsonReader.nextBoolean();
                    }
                    break;
                case 1437255331:
                    if (!str3.equals("ad_source_id")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        strNextString13 = jsonReader.nextString();
                    }
                    break;
                case 1637553475:
                    if (!str3.equals("bid_response")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        strNextString7 = jsonReader.nextString();
                    }
                    break;
                case 1638957285:
                    if (!str3.equals("video_start_urls")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        listF9 = al40.f(jsonReader);
                    }
                    break;
                case 1686319423:
                    if (!str3.equals("ad_network_class_name")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        strNextString11 = jsonReader.nextString();
                    }
                    break;
                case 1688341040:
                    if (!str3.equals("video_reward_urls")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        listF10 = al40.f(jsonReader);
                    }
                    break;
                case 1799285870:
                    if (!str3.equals("use_third_party_container_height")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        zNextBoolean11 = jsonReader.nextBoolean();
                    }
                    break;
                case 1839650832:
                    if (!str3.equals("renderers")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        listF = al40.f(jsonReader);
                    }
                    break;
                case 1875425491:
                    if (!str3.equals("is_analytics_logging_enabled")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        zNextBoolean9 = jsonReader.nextBoolean();
                    }
                    break;
                case 2068142375:
                    if (!str3.equals("rule_line_external_id")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        strNextString10 = jsonReader.nextString();
                    }
                    break;
                case 2072888499:
                    if (!str3.equals("manual_tracking_urls")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        listF3 = al40.f(jsonReader);
                    }
                    break;
                case 2075506442:
                    if (!str3.equals("render_serially")) {
                        str = str2;
                        list = listA;
                        list2 = listF2;
                        list3 = listF3;
                        jsonReader.skipValue();
                        listA = list;
                        listF3 = list3;
                        str2 = str;
                        listF2 = list2;
                    } else {
                        zNextBoolean19 = jsonReader.nextBoolean();
                    }
                    break;
                default:
                    str = str2;
                    list = listA;
                    list2 = listF2;
                    list3 = listF3;
                    jsonReader.skipValue();
                    listA = list;
                    listF3 = list3;
                    str2 = str;
                    listF2 = list2;
                    break;
            }
        }
        jsonReader.endObject();
        this.a = listF;
        this.b = i2;
        this.c = listF6;
        this.d = listF7;
        this.f = listF8;
        this.e = i3;
        this.g = listF9;
        this.h = listF10;
        this.i = listF11;
        this.j = strNextString;
        this.k = strNextString2;
        this.l = zzbvbVarZ;
        this.m = listF12;
        this.n = listF13;
        this.o = listF2;
        this.p = listF3;
        this.q = iNextInt;
        this.r = listA;
        this.s = ip50Var;
        this.t = listF4;
        this.u = listA2;
        this.w = strNextString3;
        this.v = jSONObjectI;
        this.x = strNextString4;
        this.y = strNextString5;
        this.z = string;
        this.A = zzbwkVar;
        this.B = strNextString6;
        this.C = jSONObjectI2;
        this.D = jSONObjectI3;
        this.J = zNextBoolean;
        this.K = zNextBoolean2;
        this.L = zNextBoolean3;
        this.M = zNextBoolean4;
        this.N = zNextBoolean5;
        this.O = zNextBoolean6;
        this.P = zNextBoolean7;
        this.Q = i4;
        this.R = iNextInt2;
        this.T = zNextBoolean8;
        this.U = strNextString7;
        this.V = new sk40(jSONObjectI4);
        this.W = zNextBoolean9;
        this.X = zNextBoolean10;
        this.Y = iNextInt3;
        this.Z = strNextString8;
        this.a0 = iNextInt4;
        this.b0 = strNextString9;
        this.c0 = zNextBoolean11;
        this.d0 = kl40Var;
        this.e0 = zztVar;
        this.f0 = strNextString10;
        this.g0 = zNextBoolean12;
        this.h0 = jSONObjectI5;
        this.E = strNextString11;
        this.F = strNextString12;
        this.G = strNextString13;
        this.H = strNextString14;
        this.I = strNextString15;
        this.i0 = zNextBoolean13;
        this.j0 = jSONObjectI6;
        this.k0 = zNextBoolean14;
        this.l0 = strNextString20;
        this.m0 = zNextBoolean15;
        this.S = zNextBoolean16;
        this.n0 = strNextString16;
        this.o0 = strNextString17;
        this.p0 = strNextString18;
        this.q0 = zNextBoolean17;
        this.r0 = zNextBoolean18;
        this.s0 = iNextInt5;
        this.u0 = listF5;
        this.t0 = strNextString19;
        this.v0 = zNextBoolean19;
        this.w0 = map2;
        this.x0 = sk40Var;
        this.y0 = vu60Var;
    }

    public static String a(int i) {
        switch (i) {
            case 1:
                return "BANNER";
            case 2:
                return "INTERSTITIAL";
            case 3:
                return "NATIVE_EXPRESS";
            case 4:
                return "NATIVE";
            case 5:
                return "REWARDED";
            case 6:
                return "APP_OPEN_AD";
            case 7:
                return "REWARDED_INTERSTITIAL";
            default:
                return "UNKNOWN";
        }
    }

    public final boolean b() {
        return this.i0 || this.y0 != null;
    }
}
