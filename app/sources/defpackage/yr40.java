package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yr40 implements jf40 {
    public boolean b;

    public static int a(Context context, Map map, String str, int i) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                sp50 sp50Var = ua40.f.a;
                i = sp50.n(Integer.parseInt(str2), context);
            } catch (NumberFormatException unused) {
                zvz.W("Could not parse " + str + " in a video GMSG: " + str2);
            }
        }
        if (zvz.P()) {
            StringBuilder sbW = rr4.w("Parse pixels for ", str, ", got string ", str2, ", int ");
            sbW.append(i);
            sbW.append(".");
            zvz.N(sbW.toString());
        }
        return i;
    }

    public static void b(iq40 iq40Var, Map map) {
        fq40 fq40Var = iq40Var.h;
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                int i = Integer.parseInt(str);
                if (fq40Var != null) {
                    fq40Var.a(i);
                }
            } catch (NumberFormatException unused) {
                zvz.W("Could not parse buffer parameters in loadControl video GMSG: (" + str + ", " + str2 + ")");
                return;
            }
        }
        if (str2 != null) {
            int i2 = Integer.parseInt(str2);
            if (fq40Var != null) {
                fq40Var.C(i2);
            }
        }
        if (str3 != null) {
            int i3 = Integer.parseInt(str3);
            if (fq40Var != null) {
                fq40Var.A(i3);
            }
        }
        if (str4 != null) {
            int i4 = Integer.parseInt(str4);
            if (fq40Var != null) {
                fq40Var.B(i4);
            }
        }
        if (str5 != null) {
            int i5 = Integer.parseInt(str5);
            if (fq40Var == null) {
                return;
            }
            fq40Var.b(i5);
        }
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        int iMin;
        int iMin2;
        int i;
        boolean z;
        int i2;
        iq40 iq40Var;
        fq40 fq40Var;
        gt40 gt40Var = (gt40) obj;
        String str = (String) map.get("action");
        if (str == null) {
            zvz.W("Action missing from video GMSG.");
            return;
        }
        Integer numValueOf = null;
        Integer numValueOf2 = map.containsKey("playerId") ? Integer.valueOf(Integer.parseInt((String) map.get("playerId"))) : null;
        Integer numZ = (gt40Var.r() == null || (iq40Var = (iq40) gt40Var.r().f) == null || (fq40Var = iq40Var.h) == null) ? null : fq40Var.z();
        if (numValueOf2 != null && numZ != null && !numValueOf2.equals(numZ) && !str.equals("load")) {
            Locale locale = Locale.US;
            zvz.V("Event intended for player " + numValueOf2 + ", but sent to player " + numZ + " - event ignored");
            return;
        }
        Integer num = numValueOf2;
        int i3 = 3;
        if (zvz.Z(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            zvz.R("Video GMSG: " + str + ServerSentEventKt.SPACE + jSONObject.toString());
        }
        if (str.equals("background")) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                zvz.W("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                gt40Var.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException unused) {
                zvz.W("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if (str.equals("playerBackground")) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                zvz.W("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                gt40Var.v(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused2) {
                zvz.W("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        if (str.equals("decoderProps")) {
            String str4 = (String) map.get("mimeTypes");
            if (str4 == null) {
                zvz.W("No MIME types specified for decoder properties inspection.");
                HashMap map2 = new HashMap();
                map2.put("event", "decoderProps");
                map2.put("error", "missingMimeTypes");
                gt40Var.c("onVideoEvent", map2);
                return;
            }
            HashMap map3 = new HashMap();
            for (String str5 : str4.split(",")) {
                map3.put(str5, aw40.a(str5.trim()));
            }
            HashMap map4 = new HashMap();
            map4.put("event", "decoderProps");
            map4.put("mimeTypes", map3);
            gt40Var.c("onVideoEvent", map4);
            return;
        }
        gi40 gi40VarR = gt40Var.r();
        if (gi40VarR == null) {
            zvz.W("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = str.equals("new");
        boolean zEquals2 = str.equals("position");
        if (zEquals || zEquals2) {
            Context context = gt40Var.getContext();
            int iA = a(context, map, "x", 0);
            int iA2 = a(context, map, "y", 0);
            int iA3 = a(context, map, "w", -1);
            qa40 qa40Var = xa40.O3;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                iMin = iA3 == -1 ? gt40Var.h() : Math.min(iA3, gt40Var.h());
            } else {
                if (zvz.P()) {
                    StringBuilder sbS = d6e.s(iA3, gt40Var.h(), "Calculate width with original width ", ", videoHost.getVideoBoundingWidth() ", ", x ");
                    sbS.append(iA);
                    sbS.append(".");
                    zvz.N(sbS.toString());
                }
                iMin = Math.min(iA3, gt40Var.h() - iA);
            }
            int iA4 = a(context, map, "h", -1);
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                iMin2 = iA4 == -1 ? gt40Var.f() : Math.min(iA4, gt40Var.f());
            } else {
                if (zvz.P()) {
                    StringBuilder sbS2 = d6e.s(iA4, gt40Var.f(), "Calculate height with original height ", ", videoHost.getVideoBoundingHeight() ", ", y ");
                    sbS2.append(iA2);
                    sbS2.append(".");
                    zvz.N(sbS2.toString());
                }
                iMin2 = Math.min(iA4, gt40Var.f() - iA2);
            }
            try {
                i = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused3) {
                i = 0;
            }
            boolean z2 = Boolean.parseBoolean((String) map.get("spherical"));
            if (!zEquals || ((iq40) gi40VarR.f) != null) {
                cn1.t("The underlay may only be modified from the UI thread.");
                iq40 iq40Var2 = (iq40) gi40VarR.f;
                if (iq40Var2 != null) {
                    iq40Var2.a(iA, iA2, iMin, iMin2);
                    return;
                }
                return;
            }
            lr40 lr40Var = new lr40((String) map.get("flags"));
            pt40 pt40Var = (pt40) gi40VarR.d;
            if (((iq40) gi40VarR.f) == null) {
                st40 st40Var = pt40Var.b;
                shj.b0((cb40) st40Var.M.d, st40Var.K, "vpr2");
                iq40 iq40Var3 = new iq40((Context) gi40VarR.c, pt40Var, i, z2, (cb40) pt40Var.b.M.d, lr40Var);
                gi40VarR.f = iq40Var3;
                ((pt40) gi40VarR.e).addView(iq40Var3, 0, new ViewGroup.LayoutParams(-1, -1));
                ((iq40) gi40VarR.f).a(iA, iA2, iMin, iMin2);
                pt40Var.b.o.m = false;
            }
            iq40 iq40Var4 = (iq40) gi40VarR.f;
            if (iq40Var4 != null) {
                b(iq40Var4, map);
                return;
            }
            return;
        }
        ut40 ut40VarQ = gt40Var.q();
        if (ut40VarQ != null) {
            if (str.equals("timeupdate")) {
                String str6 = (String) map.get("currentTime");
                if (str6 == null) {
                    zvz.W("currentTime parameter missing from timeupdate video GMSG.");
                    return;
                }
                try {
                    float f = Float.parseFloat(str6);
                    synchronized (ut40VarQ.c) {
                        ut40VarQ.k = f;
                    }
                    return;
                } catch (NumberFormatException unused4) {
                    zvz.W("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str6));
                    return;
                }
            }
            if (str.equals("skip")) {
                synchronized (ut40VarQ.c) {
                    z = ut40VarQ.i;
                    i2 = ut40VarQ.f;
                    ut40VarQ.f = 3;
                }
                qp40.f.execute(new tt40(ut40VarQ, i2, i3, z, z));
                return;
            }
        }
        iq40 iq40Var5 = (iq40) gi40VarR.f;
        if (iq40Var5 == null) {
            HashMap map5 = new HashMap();
            map5.put("event", "no_video_view");
            gt40Var.c("onVideoEvent", map5);
            return;
        }
        if (str.equals("click")) {
            Context context2 = gt40Var.getContext();
            int iA5 = a(context2, map, "x", 0);
            float fA = a(context2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iA5, fA, 0);
            fq40 fq40Var2 = iq40Var5.h;
            if (fq40Var2 != null) {
                fq40Var2.dispatchTouchEvent(motionEventObtain);
            }
            motionEventObtain.recycle();
            return;
        }
        if (str.equals("currentTime")) {
            String str7 = (String) map.get(RtspHeaders.Values.TIME);
            if (str7 == null) {
                zvz.W("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                int i4 = (int) (Float.parseFloat(str7) * 1000.0f);
                fq40 fq40Var3 = iq40Var5.h;
                if (fq40Var3 == null) {
                    return;
                }
                fq40Var3.u(i4);
                return;
            } catch (NumberFormatException unused5) {
                zvz.W("Could not parse time parameter from currentTime video GMSG: ".concat(str7));
                return;
            }
        }
        if (str.equals("hide")) {
            iq40Var5.setVisibility(4);
            return;
        }
        if (str.equals("remove")) {
            iq40Var5.setVisibility(8);
            return;
        }
        if (str.equals("load")) {
            fq40 fq40Var4 = iq40Var5.h;
            if (fq40Var4 == null) {
                return;
            }
            if (TextUtils.isEmpty(iq40Var5.o)) {
                iq40Var5.c("no_src", new String[0]);
                return;
            } else {
                fq40Var4.h(iq40Var5.o, iq40Var5.p, num);
                return;
            }
        }
        if (str.equals("loadControl")) {
            b(iq40Var5, map);
            return;
        }
        if (str.equals("muted")) {
            boolean z3 = Boolean.parseBoolean((String) map.get("muted"));
            fq40 fq40Var5 = iq40Var5.h;
            if (z3) {
                if (fq40Var5 == null) {
                    return;
                }
                nr40 nr40Var = fq40Var5.c;
                nr40Var.e = true;
                nr40Var.a();
                fq40Var5.r();
                return;
            }
            if (fq40Var5 == null) {
                return;
            }
            nr40 nr40Var2 = fq40Var5.c;
            nr40Var2.e = false;
            nr40Var2.a();
            fq40Var5.r();
            return;
        }
        if (str.equals("pause")) {
            fq40 fq40Var6 = iq40Var5.h;
            if (fq40Var6 == null) {
                return;
            }
            fq40Var6.s();
            return;
        }
        if (str.equals("play")) {
            fq40 fq40Var7 = iq40Var5.h;
            if (fq40Var7 == null) {
                return;
            }
            fq40Var7.t();
            return;
        }
        if (str.equals("show")) {
            iq40Var5.setVisibility(0);
            return;
        }
        if (str.equals("src")) {
            String str8 = (String) map.get("src");
            if (map.containsKey("periodicReportIntervalMs")) {
                try {
                    numValueOf = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
                } catch (NumberFormatException unused6) {
                    zvz.W("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) map.get("periodicReportIntervalMs"))));
                }
            }
            String[] strArr = {str8};
            String str9 = (String) map.get("demuxed");
            if (str9 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str9);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                        strArr2[i5] = jSONArray.getString(i5);
                    }
                    strArr = strArr2;
                } catch (JSONException unused7) {
                    zvz.W("Malformed demuxed URL list for playback: ".concat(str9));
                    strArr = new String[]{str8};
                }
            }
            if (numValueOf != null) {
                gt40Var.Z(numValueOf.intValue());
            }
            iq40Var5.o = str8;
            iq40Var5.p = strArr;
            return;
        }
        if (str.equals("touchMove")) {
            Context context3 = gt40Var.getContext();
            int iA6 = a(context3, map, "dx", 0);
            int iA7 = a(context3, map, "dy", 0);
            float f2 = iA6;
            float f3 = iA7;
            fq40 fq40Var8 = iq40Var5.h;
            if (fq40Var8 != null) {
                fq40Var8.y(f2, f3);
            }
            if (this.b) {
                return;
            }
            gt40Var.P0();
            this.b = true;
            return;
        }
        if (!str.equals("volume")) {
            if (str.equals("watermark")) {
                iq40Var5.k();
                return;
            } else {
                zvz.W("Unknown video action: ".concat(str));
                return;
            }
        }
        String str10 = (String) map.get("volume");
        if (str10 == null) {
            zvz.W("Level parameter missing from volume video GMSG.");
            return;
        }
        try {
            float f4 = Float.parseFloat(str10);
            fq40 fq40Var9 = iq40Var5.h;
            if (fq40Var9 == null) {
                return;
            }
            nr40 nr40Var3 = fq40Var9.c;
            nr40Var3.f = f4;
            nr40Var3.a();
            fq40Var9.r();
        } catch (NumberFormatException unused8) {
            zvz.W("Could not parse volume parameter from volume video GMSG: ".concat(str10));
        }
    }
}
