package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.IBinder;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ze40 implements jf40 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ze40(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01b0  */
    private final void a(Object obj, Map map) {
        ds40 ds40Var;
        zr40 zr40Var;
        ds40 ls40Var;
        gt40 gt40Var = (gt40) obj;
        if (zvz.Z(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            zvz.R("Precache GMSG: ".concat(jSONObject.toString()));
        }
        joa joaVar = g470.A.y;
        ArrayList<zr40> arrayList = joaVar.c;
        if (map.containsKey("abort")) {
            if (joaVar.d(gt40Var)) {
                return;
            }
            zvz.W("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numB = b("periodicReportIntervalMs", map);
        b("exoPlayerRenderingIntervalMs", map);
        b("exoPlayerIdleIntervalMs", map);
        lr40 lr40Var = new lr40((String) map.get("flags"));
        zr40 zr40Var2 = null;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i = 0; i < jSONArray.length(); i++) {
                        strArr2[i] = jSONArray.getString(i);
                    }
                    strArr = strArr2;
                } catch (JSONException unused) {
                    zvz.W("Malformed demuxed URL list for precache: ".concat(str2));
                    strArr = null;
                }
            }
            if (strArr == null) {
                strArr = new String[]{str};
            }
            if (lr40Var.k) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zr40Var = null;
                        break;
                    }
                    zr40Var = (zr40) it.next();
                    if (zr40Var.d == gt40Var && str.equals(zr40Var.f)) {
                        break;
                    }
                }
            } else {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        zr40Var = null;
                        break;
                    }
                    zr40Var = (zr40) it2.next();
                } while (zr40Var.d != gt40Var);
            }
            if (zr40Var != null) {
                zvz.W("Precache task is already running.");
                return;
            }
            if (gt40Var.j() == null) {
                zvz.W("Precache requires a dependency provider.");
                return;
            }
            Integer numB2 = b("player", map);
            if (numB2 == null) {
                numB2 = 0;
            }
            if (numB != null) {
                gt40Var.Z(numB.intValue());
            }
            int iIntValue = numB2.intValue();
            Object obj2 = gt40Var.j().d;
            if (iIntValue > 0) {
                int i2 = ts40.w.get();
                if (i2 < lr40Var.g) {
                    ms40 ms40Var = new ms40(gt40Var);
                    ts40 ts40Var = new ts40(gt40Var.getContext(), lr40Var, (gt40) ms40Var.d.get(), null);
                    zvz.V("ExoPlayerAdapter initialized.");
                    ms40Var.e = ts40Var;
                    ts40Var.k = ms40Var;
                    ls40Var = ms40Var;
                } else {
                    if (((Boolean) qb40.d.c.a(xa40.n)).booleanValue()) {
                        i2 = ls40.p.get();
                    }
                    ls40Var = i2 < lr40Var.b ? new ls40(gt40Var, lr40Var) : new ks40(gt40Var);
                }
            } else {
                js40 js40Var = new js40(gt40Var);
                File cacheDir = js40Var.b.getCacheDir();
                if (cacheDir == null) {
                    zvz.W("Context.getCacheDir() returned null");
                    ls40Var = js40Var;
                } else {
                    File file = new File(new File(cacheDir, "admobVideoStreams").getPath());
                    js40Var.e = file;
                    if (!file.isDirectory() && !file.mkdirs()) {
                        zvz.W("Could not create preload cache directory at ".concat(String.valueOf(file.getAbsolutePath())));
                        js40Var.e = null;
                        ls40Var = js40Var;
                    } else if (file.setReadable(true, false)) {
                        ls40Var = js40Var;
                        if (!file.setExecutable(true, false)) {
                            zvz.W("Could not set cache file permissions at ".concat(String.valueOf(file.getAbsolutePath())));
                            js40Var.e = null;
                            ls40Var = js40Var;
                        }
                    } else {
                        zvz.W("Could not set cache file permissions at ".concat(String.valueOf(file.getAbsolutePath())));
                        js40Var.e = null;
                        ls40Var = js40Var;
                    }
                }
            }
            new zr40(gt40Var, ls40Var, str, strArr).B1();
            ds40Var = ls40Var;
        } else {
            for (zr40 zr40Var3 : arrayList) {
                if (zr40Var3.d == gt40Var) {
                    zr40Var2 = zr40Var3;
                    break;
                }
            }
            if (zr40Var2 == null) {
                zvz.W("Precache must specify a source.");
                return;
            }
            ds40Var = zr40Var2.e;
        }
        Integer numB3 = b("minBufferMs", map);
        if (numB3 != null) {
            ds40Var.o(numB3.intValue());
        }
        Integer numB4 = b("maxBufferMs", map);
        if (numB4 != null) {
            ds40Var.n(numB4.intValue());
        }
        Integer numB5 = b("bufferForPlaybackMs", map);
        if (numB5 != null) {
            ds40Var.l(numB5.intValue());
        }
        Integer numB6 = b("bufferForPlaybackAfterRebufferMs", map);
        if (numB6 != null) {
            ds40Var.m(numB6.intValue());
        }
    }

    public static final Integer b(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            zvz.W("Precache invalid numeric parameter '" + str + "': " + ((String) map.get(str)));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:166:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:169:0x03de  */
    /* JADX WARN: Code duplicated, block: B:267:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:269:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:272:0x06de  */
    /* JADX WARN: Code duplicated, block: B:275:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:278:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:281:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:283:0x0702  */
    /* JADX WARN: Code duplicated, block: B:290:0x0725  */
    /* JADX WARN: Code duplicated, block: B:291:0x0728  */
    /* JADX WARN: Code duplicated, block: B:450:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        char c;
        Intent uri;
        Intent intent;
        ResolveInfo resolveInfoResolveActivity;
        boolean z;
        String[] strArrSplit;
        JSONObject jSONObjectB;
        JSONObject jSONObjectG;
        yg20 yg20Var;
        yg20 yg20Var2;
        yg20 yg20Var3;
        String str;
        String str2;
        xx50 xx50Var;
        iq60 iq60Var;
        az50 az50Var;
        cf7 cf7Var;
        int i = 0;
        char c2 = 1;
        switch (this.b) {
            case 0:
                gt40 gt40Var = (gt40) obj;
                String str3 = (String) map.get("action");
                if (!"tick".equals(str3)) {
                    if ("experiment".equals(str3)) {
                        String str4 = (String) map.get("value");
                        if (TextUtils.isEmpty(str4)) {
                            zvz.W("No value given for CSI experiment.");
                            return;
                        } else {
                            ((cb40) gt40Var.m().d).b("e", str4);
                            return;
                        }
                    }
                    if ("extra".equals(str3)) {
                        String str5 = (String) map.get("name");
                        String str6 = (String) map.get("value");
                        if (TextUtils.isEmpty(str6)) {
                            zvz.W("No value given for CSI extra.");
                            return;
                        } else if (TextUtils.isEmpty(str5)) {
                            zvz.W("No name given for CSI extra.");
                            return;
                        } else {
                            ((cb40) gt40Var.m().d).b(str5, str6);
                            return;
                        }
                    }
                    return;
                }
                String str7 = (String) map.get(onh.MAP_MARKER_TYPE);
                String str8 = (String) map.get("start_label");
                String str9 = (String) map.get("timestamp");
                if (TextUtils.isEmpty(str7)) {
                    zvz.W("No label given for CSI tick.");
                    return;
                }
                if (TextUtils.isEmpty(str9)) {
                    zvz.W("No timestamp given for CSI tick.");
                    return;
                }
                try {
                    long j = Long.parseLong(str9);
                    g470.A.getClass();
                    long jCurrentTimeMillis = (j - System.currentTimeMillis()) + SystemClock.elapsedRealtime();
                    if (true == TextUtils.isEmpty(str8)) {
                        str8 = "native:view_load";
                    }
                    f000 f000VarM = gt40Var.m();
                    HashMap map2 = (HashMap) f000VarM.c;
                    za40 za40Var = (za40) map2.get(str8);
                    String[] strArr = {str7};
                    if (za40Var != null) {
                        ((cb40) f000VarM.d).c(za40Var, jCurrentTimeMillis, strArr);
                    }
                    map2.put(str7, new za40(jCurrentTimeMillis, null, null));
                    return;
                } catch (NumberFormatException e) {
                    zvz.X("Malformed timestamp for CSI tick.", e);
                    return;
                }
            case 1:
                int i2 = 1;
                gt40 gt40Var2 = (gt40) obj;
                ze40 ze40Var = if40.a;
                String str10 = (String) map.get("urls");
                if (TextUtils.isEmpty(str10)) {
                    zvz.W("URLs missing in canOpenURLs GMSG.");
                    return;
                }
                String[] strArrSplit2 = str10.split(",");
                HashMap map3 = new HashMap();
                PackageManager packageManager = gt40Var2.getContext().getPackageManager();
                int length = strArrSplit2.length;
                int i3 = 0;
                while (i3 < length) {
                    String str11 = strArrSplit2[i3];
                    String[] strArrSplit3 = str11.split(";", 2);
                    int i4 = i2;
                    Boolean boolValueOf = Boolean.valueOf(packageManager.resolveActivity(new Intent(strArrSplit3.length > i4 ? strArrSplit3[i4].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit3[0].trim())), AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != null);
                    map3.put(str11, boolValueOf);
                    zvz.N("/canOpenURLs;" + str11 + ";" + boolValueOf);
                    i3++;
                    i2 = 1;
                }
                gt40Var2.c("openableURLs", map3);
                return;
            case 2:
                gt40 gt40Var3 = (gt40) obj;
                ze40 ze40Var2 = if40.a;
                if (!((Boolean) qb40.d.c.a(xa40.S7)).booleanValue()) {
                    zvz.W("canOpenAppGmsgHandler disabled.");
                    return;
                }
                String str12 = (String) map.get("package_name");
                if (TextUtils.isEmpty(str12)) {
                    zvz.W("Package name missing in canOpenApp GMSG.");
                    return;
                }
                HashMap map4 = new HashMap();
                Boolean boolValueOf2 = Boolean.valueOf(gt40Var3.getContext().getPackageManager().getLaunchIntentForPackage(str12) != null);
                map4.put(str12, boolValueOf2);
                zvz.N("/canOpenApp;" + str12 + ";" + boolValueOf2);
                gt40Var3.c("openableApp", map4);
                return;
            case 3:
                gt40 gt40Var4 = (gt40) obj;
                ze40 ze40Var3 = if40.a;
                String str13 = (String) map.get("tx");
                String str14 = (String) map.get("ty");
                String str15 = (String) map.get("td");
                try {
                    int i5 = Integer.parseInt(str13);
                    int i6 = Integer.parseInt(str14);
                    int i7 = Integer.parseInt(str15);
                    x340 x340VarU = gt40Var4.U();
                    if (x340VarU != null) {
                        x340VarU.b.d(i5, i6, i7);
                        return;
                    }
                    return;
                } catch (NumberFormatException unused) {
                    zvz.W("Could not parse touch parameters from gmsg.");
                    return;
                }
            case 4:
                gt40 gt40Var5 = (gt40) obj;
                PackageManager packageManager2 = gt40Var5.getContext().getPackageManager();
                try {
                    try {
                        JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                        JSONObject jSONObject = new JSONObject();
                        int i8 = 0;
                        while (i8 < jSONArray.length()) {
                            try {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i8);
                                String strOptString = jSONObject2.optString("id");
                                String strOptString2 = jSONObject2.optString("u");
                                String strOptString3 = jSONObject2.optString(IntegerTokenConverter.CONVERTER_KEY);
                                String strOptString4 = jSONObject2.optString("m");
                                String strOptString5 = jSONObject2.optString("p");
                                c = c2;
                                String strOptString6 = jSONObject2.optString("c");
                                String strOptString7 = jSONObject2.optString("intent_url");
                                try {
                                    try {
                                        if (!TextUtils.isEmpty(strOptString7)) {
                                            try {
                                                uri = Intent.parseUri(strOptString7, i);
                                                i = i;
                                            } catch (URISyntaxException e2) {
                                                zvz.U("Error parsing the url: ".concat(String.valueOf(strOptString7)), e2);
                                                uri = null;
                                            }
                                            if (uri == null) {
                                                uri = new Intent();
                                                if (!TextUtils.isEmpty(strOptString2)) {
                                                    uri.setData(Uri.parse(strOptString2));
                                                }
                                                if (!TextUtils.isEmpty(strOptString3)) {
                                                    uri.setAction(strOptString3);
                                                }
                                                if (!TextUtils.isEmpty(strOptString4)) {
                                                    uri.setType(strOptString4);
                                                }
                                                if (!TextUtils.isEmpty(strOptString5)) {
                                                    uri.setPackage(strOptString5);
                                                }
                                                if (!TextUtils.isEmpty(strOptString6)) {
                                                    strArrSplit = strOptString6.split("/", 2);
                                                    if (strArrSplit.length == 2) {
                                                        uri.setComponent(new ComponentName(strArrSplit[i], strArrSplit[c]));
                                                    }
                                                }
                                            }
                                            intent = uri;
                                            resolveInfoResolveActivity = packageManager2.resolveActivity(intent, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                                            if (resolveInfoResolveActivity != null) {
                                                z = c;
                                            } else {
                                                z = i;
                                            }
                                            jSONObject.put(strOptString, z);
                                            i8++;
                                            c2 = c;
                                            i = i;
                                        }
                                        jSONObject.put(strOptString, z);
                                    } catch (JSONException e3) {
                                        zvz.U("Error constructing openable urls response.", e3);
                                    }
                                    resolveInfoResolveActivity = packageManager2.resolveActivity(intent, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                                } catch (NullPointerException e4) {
                                    g470.A.g.h(intent.toString(), e4);
                                    resolveInfoResolveActivity = null;
                                }
                                uri = null;
                                if (uri == null) {
                                    uri = new Intent();
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        uri.setData(Uri.parse(strOptString2));
                                    }
                                    if (!TextUtils.isEmpty(strOptString3)) {
                                        uri.setAction(strOptString3);
                                    }
                                    if (!TextUtils.isEmpty(strOptString4)) {
                                        uri.setType(strOptString4);
                                    }
                                    if (!TextUtils.isEmpty(strOptString5)) {
                                        uri.setPackage(strOptString5);
                                    }
                                    if (!TextUtils.isEmpty(strOptString6)) {
                                        strArrSplit = strOptString6.split("/", 2);
                                        if (strArrSplit.length == 2) {
                                            uri.setComponent(new ComponentName(strArrSplit[i], strArrSplit[c]));
                                        }
                                    }
                                }
                                intent = uri;
                                if (resolveInfoResolveActivity != null) {
                                    z = c;
                                } else {
                                    z = i;
                                }
                            } catch (JSONException e5) {
                                i = i;
                                c = c2;
                                zvz.U("Error parsing the intent data.", e5);
                            }
                            i8++;
                            c2 = c;
                            i = i;
                            break;
                        }
                        gt40Var5.b("openableIntents", jSONObject);
                        return;
                    } catch (JSONException unused2) {
                        gt40Var5.b("openableIntents", new JSONObject());
                        return;
                    }
                } catch (JSONException unused3) {
                    gt40Var5.b("openableIntents", new JSONObject());
                    return;
                }
            case 5:
                gt40 gt40Var6 = (gt40) obj;
                ze40 ze40Var4 = if40.a;
                String str16 = (String) map.get("u");
                if (str16 == null) {
                    zvz.W("URL missing from httpTrack GMSG.");
                    return;
                } else {
                    new xn40(gt40Var6.getContext(), gt40Var6.o().b, str16, gt40Var6.V() != null ? gt40Var6.V().x0 : null).B1();
                    return;
                }
            case 6:
                gt40 gt40Var7 = (gt40) obj;
                WindowManager windowManager = (WindowManager) gt40Var7.getContext().getSystemService("window");
                m170 m170Var = g470.A.c;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                int i9 = displayMetrics.widthPixels;
                int i10 = displayMetrics.heightPixels;
                int[] iArr = new int[2];
                HashMap map5 = new HashMap();
                ((View) gt40Var7).getLocationInWindow(iArr);
                map5.put("xInPixels", Integer.valueOf(iArr[0]));
                rr4.z(iArr[1], map5, "yInPixels", i9, "windowWidthInPixels");
                map5.put("windowHeightInPixels", Integer.valueOf(i10));
                gt40Var7.c("locationReady", map5);
                zvz.W("GET LOCATION COMPILED");
                return;
            case 7:
                gt40 gt40Var8 = (gt40) obj;
                zc40 zc40VarR = gt40Var8.R();
                if (zc40VarR == null || (jSONObjectB = zc40VarR.b()) == null) {
                    gt40Var8.b("nativeAdViewSignalsReady", new JSONObject());
                    return;
                } else {
                    gt40Var8.b("nativeAdViewSignalsReady", jSONObjectB);
                    return;
                }
            case 8:
                gt40 gt40Var9 = (gt40) obj;
                zc40 zc40VarR2 = gt40Var9.R();
                if (zc40VarR2 == null || (jSONObjectG = zc40VarR2.g()) == null) {
                    gt40Var9.b("nativeClickMetaReady", new JSONObject());
                    return;
                } else {
                    gt40Var9.b("nativeClickMetaReady", jSONObjectG);
                    return;
                }
            case 9:
                gt40 gt40Var10 = (gt40) obj;
                d9b d9bVar = g470.A.q;
                Context context = gt40Var10.getContext();
                synchronized (d9bVar) {
                    d9bVar.e = gt40Var10;
                    if (!d9bVar.w(context)) {
                        d9bVar.t("Unable to bind", "on_play_store_bind");
                        return;
                    }
                    HashMap map6 = new HashMap();
                    map6.put("action", "fetch_completed");
                    d9bVar.s("on_play_store_bind", map6);
                    return;
                }
            case 10:
                gt40 gt40Var11 = (gt40) obj;
                if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
                    zvz.N("Missing App Id, cannot show LMD Overlay without it");
                    return;
                }
                yx50 yx50Var = new yx50();
                yx50Var.c = 8388691;
                byte b = (byte) (yx50Var.g | 1);
                yx50Var.d = -1.0f;
                yx50Var.g = (byte) (((byte) (((byte) (b | 2)) | 4)) | 8);
                yx50Var.b = (String) map.get("appId");
                yx50Var.e = gt40Var11.getWidth();
                yx50Var.g = (byte) (yx50Var.g | 16);
                IBinder windowToken = gt40Var11.K().getWindowToken();
                if (windowToken == null) {
                    k530.j("Null windowToken");
                    return;
                }
                yx50Var.a = windowToken;
                if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
                    yx50Var.c = Integer.parseInt((String) map.get("gravityY")) | Integer.parseInt((String) map.get("gravityX"));
                    yx50Var.g = (byte) (yx50Var.g | 1);
                } else {
                    yx50Var.c = 81;
                    yx50Var.g = (byte) (yx50Var.g | 1);
                }
                if (map.containsKey("verticalMargin")) {
                    yx50Var.d = Float.parseFloat((String) map.get("verticalMargin"));
                    yx50Var.g = (byte) (yx50Var.g | 2);
                } else {
                    yx50Var.d = 0.02f;
                    yx50Var.g = (byte) (yx50Var.g | 2);
                }
                if (map.containsKey("enifd")) {
                    yx50Var.f = (String) map.get("enifd");
                }
                try {
                    g470.A.q.v(gt40Var11, yx50Var.a());
                    return;
                } catch (NullPointerException e6) {
                    g470.A.g.h("DefaultGmsgHandlers.ShowLMDOverlay", e6);
                    zvz.N("Missing parameters for LMD Overlay show request");
                    return;
                }
            case 11:
                d9b d9bVar2 = g470.A.q;
                if (!d9bVar2.b || (yg20Var = (yg20) d9bVar2.f) == null) {
                    zvz.N("LastMileDelivery not connected");
                    return;
                } else {
                    ((az50) yg20Var.c).a(d9bVar2.x(), (iq60) d9bVar2.g, 1);
                    d9bVar2.s("onLMDOverlayExpand", new HashMap());
                    return;
                }
            case 12:
                d9b d9bVar3 = g470.A.q;
                if (!d9bVar3.b || (yg20Var2 = (yg20) d9bVar3.f) == null) {
                    zvz.N("LastMileDelivery not connected");
                    return;
                } else {
                    ((az50) yg20Var2.c).a(d9bVar3.x(), (iq60) d9bVar3.g, 2);
                    d9bVar3.s("onLMDOverlayCollapse", new HashMap());
                    return;
                }
            case 13:
                d9b d9bVar4 = g470.A.q;
                if (!d9bVar4.b || (yg20Var3 = (yg20) d9bVar4.f) == null) {
                    zvz.N("LastMileDelivery not connected");
                    return;
                }
                if (!((Boolean) qb40.d.c.a(xa40.eb)).booleanValue() || TextUtils.isEmpty((String) d9bVar4.d)) {
                    String str17 = (String) d9bVar4.c;
                    if (str17 != null) {
                        str2 = str17;
                        str = null;
                    } else {
                        d9bVar4.t("Missing session token and/or appId", "onLMDupdate");
                        str = null;
                    }
                    xx50Var = new xx50(str2, str);
                    iq60Var = (iq60) d9bVar4.g;
                    az50Var = (az50) yg20Var3.c;
                    cf7Var = az50Var.a;
                    if (cf7Var == null) {
                        az50.c.a("error: %s", "Play Store not found.");
                        return;
                    } else {
                        if (az50.c(iq60Var, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(str2, str))) {
                            cf7Var.q(new z250(cf7Var, new c86((Object) az50Var, (Object) xx50Var, (Object) iq60Var, (byte) 18), (byte) 11));
                            return;
                        }
                        return;
                    }
                }
                str = (String) d9bVar4.d;
                str2 = null;
                xx50Var = new xx50(str2, str);
                iq60Var = (iq60) d9bVar4.g;
                az50Var = (az50) yg20Var3.c;
                cf7Var = az50Var.a;
                if (cf7Var == null) {
                    az50.c.a("error: %s", "Play Store not found.");
                    return;
                } else {
                    if (az50.c(iq60Var, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(str2, str))) {
                        return;
                    }
                    cf7Var.q(new z250(cf7Var, new c86((Object) az50Var, (Object) xx50Var, (Object) iq60Var, (byte) 18), (byte) 11));
                    return;
                }
            case 14:
                gt40 gt40Var12 = (gt40) obj;
                try {
                    mx50 mx50VarF = mx50.f(gt40Var12.getContext());
                    mx50VarF.getClass();
                    synchronized (mx50.class) {
                        mx50VarF.d(false);
                        break;
                    }
                    nx50.g(gt40Var12.getContext()).h();
                    ox50.n(gt40Var12.getContext()).o();
                    return;
                } catch (IOException e7) {
                    g470.A.g.h("DefaultGmsgHandlers.ResetPaid", e7);
                    return;
                }
            case 15:
                gt40 gt40Var13 = (gt40) obj;
                try {
                    String str18 = (String) map.get("enabled");
                    ze40 ze40Var5 = if40.a;
                    if (gz50.e("true", str18) || gz50.e("false", str18)) {
                        kx50 kx50VarO = kx50.O(gt40Var13.getContext());
                        boolean z2 = Boolean.parseBoolean(str18);
                        synchronized (kx50.class) {
                            ((f000) kx50VarO.c).J(Boolean.valueOf(z2), "paidv2_user_option");
                            break;
                        }
                        return;
                    }
                    return;
                } catch (IOException e8) {
                    g470.A.g.h("DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled", e8);
                    return;
                }
            case 16:
                gt40 gt40Var14 = (gt40) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject((String) map.get("args"));
                    Iterator<String> itKeys = jSONObject3.keys();
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(gt40Var14.getContext()).edit();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj2 = jSONObject3.get(next);
                        if (obj2 instanceof Integer) {
                            editorEdit.putInt(next, ((Integer) obj2).intValue());
                        } else if (obj2 instanceof Long) {
                            editorEdit.putLong(next, ((Long) obj2).longValue());
                        } else if (obj2 instanceof Double) {
                            editorEdit.putFloat(next, ((Double) obj2).floatValue());
                        } else if (obj2 instanceof Float) {
                            editorEdit.putFloat(next, ((Float) obj2).floatValue());
                        } else if (obj2 instanceof Boolean) {
                            editorEdit.putBoolean(next, ((Boolean) obj2).booleanValue());
                        } else if (obj2 instanceof String) {
                            editorEdit.putString(next, (String) obj2);
                        }
                    }
                    editorEdit.apply();
                    return;
                } catch (JSONException e9) {
                    g470.A.g.h("GMSG write local storage KV pairs handler", e9);
                    return;
                }
            case 17:
                gt40 gt40Var15 = (gt40) obj;
                try {
                    JSONArray jSONArray2 = new JSONArray((String) map.get("args"));
                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(gt40Var15.getContext()).edit();
                    while (i < jSONArray2.length()) {
                        editorEdit2.remove(jSONArray2.getString(i));
                        i++;
                    }
                    editorEdit2.apply();
                    return;
                } catch (JSONException e10) {
                    g470.A.g.h("GMSG clear local storage keys handler", e10);
                    return;
                }
            case 18:
                gt40 gt40Var16 = (gt40) obj;
                if (gt40Var16.o0() != null) {
                    gt40Var16.o0().b4(3);
                }
                eu30 eu30VarA0 = gt40Var16.a0();
                if (eu30VarA0 != null) {
                    eu30VarA0.n();
                    return;
                }
                eu30 eu30VarF = gt40Var16.F();
                if (eu30VarF != null) {
                    eu30VarF.n();
                    return;
                } else {
                    zvz.W("A GMSG tried to close something that wasn't an overlay.");
                    return;
                }
            case 19:
                ((gt40) obj).a1("1".equals(map.get("custom_close")));
                return;
            case 20:
                zvz.V("Received log message: ".concat(String.valueOf((String) map.get("string"))));
                return;
            case 21:
                zc40 zc40VarR3 = ((gt40) obj).R();
                if (zc40VarR3 != null) {
                    zc40VarR3.i();
                    return;
                }
                return;
            case 22:
                ((gt40) obj).F0(!Boolean.parseBoolean((String) map.get("disabled")));
                return;
            case 23:
                gt40 gt40Var17 = (gt40) obj;
                String str19 = (String) map.get("action");
                if ("pause".equals(str19)) {
                    gt40Var17.g();
                    return;
                } else {
                    if ("resume".equals(str19)) {
                        gt40Var17.p();
                        return;
                    }
                    return;
                }
            case 24:
                gt40 gt40Var18 = (gt40) obj;
                if (map.keySet().contains("start")) {
                    wt40 wt40VarW = gt40Var18.W();
                    synchronized (wt40VarW.e) {
                        break;
                    }
                    wt40VarW.D++;
                    wt40VarW.L();
                    return;
                }
                if (map.keySet().contains("stop")) {
                    wt40 wt40VarW2 = gt40Var18.W();
                    wt40VarW2.D--;
                    wt40VarW2.L();
                    return;
                } else {
                    if (map.keySet().contains("cancel")) {
                        wt40 wt40VarW3 = gt40Var18.W();
                        i840 i840Var = wt40VarW3.c;
                        if (i840Var != null) {
                            i840Var.b(fta.INVALID_UID);
                        }
                        wt40VarW3.C = true;
                        wt40VarW3.o = fta.INVALID_PERMISSION_RATIONALE_DECLARATION;
                        wt40VarW3.p = "Page loaded delay cancel.";
                        wt40VarW3.L();
                        wt40VarW3.b.destroy();
                        return;
                    }
                    return;
                }
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                gt40 gt40Var19 = (gt40) obj;
                if (map.keySet().contains("start")) {
                    gt40Var19.x0(true);
                }
                if (map.keySet().contains("stop")) {
                    gt40Var19.x0(false);
                    return;
                }
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                gt40 gt40Var20 = (gt40) obj;
                ut40 ut40VarQ = gt40Var20.q();
                if (ut40VarQ == null) {
                    try {
                        ut40 ut40Var = new ut40(gt40Var20, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                        gt40Var20.d0(ut40Var);
                        ut40VarQ = ut40Var;
                    } catch (NullPointerException | NumberFormatException e11) {
                        zvz.U("Unable to parse videoMeta message.", e11);
                        g470.A.g.h("VideoMetaGmsgHandler.onGmsg", e11);
                        return;
                    }
                }
                float f = Float.parseFloat((String) map.get("duration"));
                boolean zEquals = "1".equals(map.get("muted"));
                float f2 = Float.parseFloat((String) map.get("currentTime"));
                int i11 = Integer.parseInt((String) map.get("playbackState"));
                if (i11 >= 0 && i11 <= 3) {
                    i = i11;
                }
                String str20 = (String) map.get("aspectRatio");
                float f3 = TextUtils.isEmpty(str20) ? 0.0f : Float.parseFloat(str20);
                if (zvz.Z(3)) {
                    zvz.R("Video Meta GMSG: currentTime : " + f2 + " , duration : " + f + " , isMuted : " + zEquals + " , playbackState : " + i + " , aspectRatio : " + str20);
                }
                ut40VarQ.c4(f2, f, i, zEquals, f3);
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                a(obj, map);
                return;
            default:
                zvz.R("Show native ad policy validator overlay.");
                ((gt40) obj).K().setVisibility(0);
                return;
        }
    }
}
