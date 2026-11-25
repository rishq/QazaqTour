package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzben;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n550 implements e650 {
    public v350 C;
    public final p650 D;
    public final Context a;
    public final h650 b;
    public final JSONObject c;
    public final t850 d;
    public final b650 e;
    public final x340 f;
    public final f150 g;
    public final w050 h;
    public final n450 i;
    public final fp50 j;
    public final VersionInfoParcel k;
    public final dq50 l;
    public final mx40 m;
    public final r650 n;
    public final vl8 o;
    public final j450 p;
    public final it50 q;
    public final l950 r;
    public final hs50 s;
    public final cg50 t;
    public boolean v;
    public boolean u = false;
    public boolean w = false;
    public boolean x = false;
    public Point y = new Point();
    public Point z = new Point();
    public long A = 0;
    public long B = 0;

    public n550(Context context, h650 h650Var, JSONObject jSONObject, t850 t850Var, b650 b650Var, x340 x340Var, f150 f150Var, w050 w050Var, n450 n450Var, fp50 fp50Var, VersionInfoParcel versionInfoParcel, dq50 dq50Var, mx40 mx40Var, r650 r650Var, vl8 vl8Var, j450 j450Var, it50 it50Var, hs50 hs50Var, cg50 cg50Var, l950 l950Var, p650 p650Var) {
        this.a = context;
        this.b = h650Var;
        this.c = jSONObject;
        this.d = t850Var;
        this.e = b650Var;
        this.f = x340Var;
        this.g = f150Var;
        this.h = w050Var;
        this.i = n450Var;
        this.j = fp50Var;
        this.k = versionInfoParcel;
        this.l = dq50Var;
        this.m = mx40Var;
        this.n = r650Var;
        this.o = vl8Var;
        this.p = j450Var;
        this.q = it50Var;
        this.s = hs50Var;
        this.t = cg50Var;
        this.r = l950Var;
        this.D = p650Var;
    }

    @Override // defpackage.e650
    public final void A() {
        y(null, null, null, null, null, null, false, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    public final void B(View view, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, JSONObject jSONObject6, boolean z, boolean z2) {
        List list;
        boolean z3;
        String strG;
        yn50 yn50Var;
        vl8 vl8Var = this.o;
        h650 h650Var = this.b;
        JSONObject jSONObject7 = this.c;
        b650 b650Var = this.e;
        try {
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("ad", jSONObject7);
            jSONObject8.put("asset_view_signal", jSONObject2);
            jSONObject8.put("ad_view_signal", jSONObject);
            jSONObject8.put("click_signal", jSONObject5);
            jSONObject8.put("scroll_view_signal", jSONObject3);
            jSONObject8.put("lock_screen_signal", jSONObject4);
            jSONObject8.put("has_custom_click_handler", ((ce40) h650Var.g.get(b650Var.a())) != null);
            jSONObject8.put("provided_signals", jSONObject6);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("asset_id", str);
            jSONObject9.put("template", b650Var.g());
            jSONObject9.put("view_aware_api_used", z);
            zzben zzbenVar = this.l.i;
            jSONObject9.put("custom_mute_requested", zzbenVar != null && zzbenVar.h);
            synchronized (b650Var) {
                list = b650Var.f;
            }
            if (list.isEmpty()) {
                z3 = false;
            } else {
                synchronized (b650Var) {
                    yn50Var = b650Var.g;
                }
                if (yn50Var != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            jSONObject9.put("custom_mute_enabled", z3);
            if (this.n.d != null && jSONObject7.optBoolean("custom_one_point_five_click_enabled", false)) {
                jSONObject9.put("custom_one_point_five_click_eligible", true);
            }
            vl8Var.getClass();
            jSONObject9.put("timestamp", System.currentTimeMillis());
            if (this.x && this.c.optBoolean("allow_custom_click_gesture", false)) {
                jSONObject9.put("custom_click_gesture_eligible", true);
            }
            if (z2) {
                jSONObject9.put("is_custom_click_gesture", true);
            }
            jSONObject9.put("has_custom_click_handler", ((ce40) h650Var.g.get(b650Var.a())) != null);
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject7.optJSONObject("tracking_urls_and_actions");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                strG = this.f.b.g(this.a, jSONObjectOptJSONObject.optString("click_string"), view);
            } catch (Exception e) {
                zvz.U("Exception obtaining click signals", e);
                strG = null;
            }
            jSONObject9.put("click_signals", strG);
            jSONObject9.put("open_chrome_custom_tab", true);
            qa40 qa40Var = xa40.q8;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && szr.B()) {
                jSONObject9.put("try_fallback_for_deep_link", true);
            }
            if (((Boolean) qb40Var.c.a(xa40.r8)).booleanValue() && szr.B()) {
                jSONObject9.put("in_app_link_handling_for_android_11_enabled", true);
            }
            jSONObject8.put("click", jSONObject9);
            JSONObject jSONObject10 = new JSONObject();
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject10.put("time_from_last_touch_down", jCurrentTimeMillis - this.A);
            jSONObject10.put("time_from_last_touch", jCurrentTimeMillis - this.B);
            jSONObject8.put("touch_signal", jSONObject10);
            if (this.j.b()) {
                JSONObject jSONObject11 = (JSONObject) jSONObject7.get("tracking_urls_and_actions");
                String string = jSONObject11 != null ? jSONObject11.getString("gws_query_id") : null;
                if (string != null) {
                    this.t.d4(string, b650Var);
                }
            }
            rp40.b(this.d.a("google.afma.nativeAds.handleClick", jSONObject8), "Error during performing handleClick");
        } catch (JSONException e2) {
            zvz.U("Unable to create click JSON.", e2);
        }
    }

    @Override // defpackage.e650
    public final void D() {
        this.x = true;
    }

    @Override // defpackage.e650
    public final boolean H() {
        if (b() == 0) {
            return true;
        }
        if (((Boolean) qb40.d.c.a(xa40.gb)).booleanValue()) {
            return this.l.i.k;
        }
        return true;
    }

    @Override // defpackage.e650
    public final void a(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.a;
        y(ym40.h(context, view), ym40.e(context, map, map2, view, scaleType), ym40.g(view), ym40.f(context, view), v(view), null, ym40.i(context, this.j), view);
    }

    @Override // defpackage.e650
    public final int b() {
        zzben zzbenVar = this.l.i;
        if (zzbenVar == null) {
            return 0;
        }
        if (((Boolean) qb40.d.c.a(xa40.gb)).booleanValue()) {
            return zzbenVar.j;
        }
        return 0;
    }

    @Override // defpackage.e650
    public final void c(je40 je40Var) {
        if (!this.c.optBoolean("custom_one_point_five_click_enabled", false)) {
            zvz.W("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        r650 r650Var = this.n;
        t850 t850Var = r650Var.b;
        r650Var.d = je40Var;
        bf40 bf40Var = r650Var.e;
        if (bf40Var != null) {
            t850Var.d("/unconfirmedClick", bf40Var);
        }
        bf40 bf40Var2 = new bf40(r650Var, je40Var, (byte) 2);
        r650Var.e = bf40Var2;
        t850Var.c("/unconfirmedClick", bf40Var2);
    }

    @Override // defpackage.e650
    public final void d(View view, View view2, Map map, Map map2, boolean z, ImageView.ScaleType scaleType) {
        Context context = this.a;
        JSONObject jSONObjectE = ym40.e(context, map, map2, view2, scaleType);
        JSONObject jSONObjectH = ym40.h(context, view2);
        JSONObject jSONObjectG = ym40.g(view2);
        JSONObject jSONObjectF = ym40.f(context, view2);
        String strW = w(view, map);
        B(true == ((Boolean) qb40.d.c.a(xa40.D3)).booleanValue() ? view2 : view, jSONObjectH, jSONObjectE, jSONObjectG, jSONObjectF, strW, ym40.d(strW, context, this.z, this.y), null, z, false);
    }

    @Override // defpackage.e650
    public final void e() {
        View view;
        if (this.c.optBoolean("custom_one_point_five_click_enabled", false)) {
            r650 r650Var = this.n;
            if (r650Var.d == null || r650Var.g == null) {
                return;
            }
            r650Var.f = null;
            r650Var.g = null;
            WeakReference weakReference = r650Var.h;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                view.setClickable(false);
                view.setOnClickListener(null);
                r650Var.h = null;
            }
            try {
                je40 je40Var = r650Var.d;
                je40Var.E1(2, je40Var.l0());
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // defpackage.e650
    public final void f(Bundle bundle) {
        if (bundle == null) {
            zvz.R("Click data is null. No click is reported.");
            return;
        }
        if (!x("click_reporting")) {
            zvz.T("The ad slot cannot handle external click events. You must be part of the allow list to be able to report your click events.");
            return;
        }
        Bundle bundle2 = bundle.getBundle("click_signal");
        JSONObject jSONObjectH = null;
        String string = bundle2 != null ? bundle2.getString("asset_id") : null;
        sp50 sp50Var = ua40.f.a;
        sp50Var.getClass();
        try {
            jSONObjectH = sp50Var.h(bundle);
        } catch (JSONException e) {
            zvz.U("Error converting Bundle to JSON", e);
        }
        B(null, null, null, null, null, string, null, jSONObjectH, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    @Override // defpackage.e650
    public final void g(View view, View view2, Map map, Map map2, boolean z, ImageView.ScaleType scaleType, int i) {
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.c;
        if (jSONObject2.optBoolean("allow_sdk_custom_click_gesture", false)) {
            if (((Boolean) qb40.d.c.a(xa40.gb)).booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (!z2) {
            if (!this.x) {
                zvz.R("Custom click reporting failed. enableCustomClickGesture is not set.");
                return;
            } else if (!jSONObject2.optBoolean("allow_custom_click_gesture", false)) {
                zvz.R("Custom click reporting failed. Ad unit id not in the allow list.");
                return;
            }
        }
        Context context = this.a;
        JSONObject jSONObjectE = ym40.e(context, map, map2, view2, scaleType);
        JSONObject jSONObjectH = ym40.h(context, view2);
        JSONObject jSONObjectG = ym40.g(view2);
        boolean z3 = z2;
        JSONObject jSONObjectF = ym40.f(context, view2);
        String strW = w(view, map);
        JSONObject jSONObjectD = ym40.d(strW, context, this.z, this.y);
        if (z3) {
            try {
                Point point = this.z;
                Point point2 = this.y;
                try {
                    jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject3.put("x", point.x);
                        jSONObject3.put("y", point.y);
                        jSONObject4.put("x", point2.x);
                        jSONObject4.put("y", point2.y);
                        jSONObject.put("start_point", jSONObject3);
                        jSONObject.put("end_point", jSONObject4);
                        jSONObject.put("duration_ms", i);
                    } catch (Exception e) {
                        e = e;
                        zvz.U("Error occurred while grabbing custom click gesture signals.", e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONObject = null;
                }
                jSONObject2.put("custom_click_gesture_signal", jSONObject);
            } catch (JSONException e3) {
                zvz.U("Error occurred while adding CustomClickGestureSignals to adJson.", e3);
                g470.A.g.h("FirstPartyNativeAdCore.performCustomClickGesture", e3);
            }
        }
        B(view2, jSONObjectH, jSONObjectE, jSONObjectG, jSONObjectF, strW, jSONObjectD, null, z, true);
    }

    @Override // defpackage.e650
    public final void h(String str) {
        B(null, null, null, null, null, str, null, null, false, false);
    }

    @Override // defpackage.e650
    public final void i(v350 v350Var) {
        this.C = v350Var;
    }

    @Override // defpackage.e650
    public final void j() {
        t850 t850Var = this.d;
        synchronized (t850Var) {
            z460 z460Var = t850Var.m;
            if (z460Var == null) {
                return;
            }
            igu iguVar = new igu((byte) 24);
            z460Var.k(new d660(z460Var, iguVar, (byte) 0), t850Var.e);
            t850Var.m = null;
        }
    }

    @Override // defpackage.e650
    public final void k(View view) {
        if (!this.c.optBoolean("custom_one_point_five_click_enabled", false)) {
            zvz.W("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        } else {
            if (view == null) {
                return;
            }
            r650 r650Var = this.n;
            view.setOnClickListener(r650Var);
            view.setClickable(true);
            r650Var.h = new WeakReference(view);
        }
    }

    @Override // defpackage.e650
    public final void l(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        this.y = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        this.o.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.B = jCurrentTimeMillis;
        if (motionEvent.getAction() == 0) {
            this.r.a = motionEvent;
            this.A = jCurrentTimeMillis;
            this.z = this.y;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        Point point = this.y;
        motionEventObtain.setLocation(point.x, point.y);
        this.f.b.e(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // defpackage.e650
    public final boolean m(Bundle bundle) throws JSONException {
        JSONObject jSONObjectH;
        if (!x("impression_reporting")) {
            zvz.T("The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events.");
            return false;
        }
        sp50 sp50Var = ua40.f.a;
        sp50Var.getClass();
        if (bundle != null) {
            try {
                jSONObjectH = sp50Var.h(bundle);
            } catch (JSONException e) {
                zvz.U("Error converting Bundle to JSON", e);
                jSONObjectH = null;
            }
        } else {
            jSONObjectH = null;
        }
        return y(null, null, null, null, ((Boolean) qb40.d.c.a(xa40.cb)).booleanValue() ? v(null) : null, jSONObjectH, false, null);
    }

    @Override // defpackage.e650
    public final void n(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        this.y = new Point();
        this.z = new Point();
        if (!this.v) {
            this.p.V1(view);
            this.v = true;
        }
        view.setOnTouchListener(onTouchListener);
        view.setClickable(true);
        view.setOnClickListener(onClickListener);
        mx40 mx40Var = this.m;
        mx40Var.getClass();
        mx40Var.k = new WeakReference(this);
        boolean zJ = ym40.j(this.k.d);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                View view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (view2 != null) {
                    if (zJ) {
                        view2.setOnTouchListener(onTouchListener);
                    }
                    view2.setClickable(true);
                    view2.setOnClickListener(onClickListener);
                }
            }
        }
        if (map2 != null) {
            Iterator it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                View view3 = (View) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
                if (view3 != null) {
                    if (zJ) {
                        view3.setOnTouchListener(onTouchListener);
                    }
                    view3.setClickable(false);
                }
            }
        }
    }

    @Override // defpackage.e650
    public final void o(View view) {
        this.y = new Point();
        this.z = new Point();
        if (view != null) {
            j450 j450Var = this.p;
            synchronized (j450Var) {
                if (j450Var.d.containsKey(view)) {
                    ((t540) j450Var.d.get(view)).m.remove(j450Var);
                    j450Var.d.remove(view);
                }
            }
        }
        this.v = false;
    }

    @Override // defpackage.e650
    public final void p(Bundle bundle) {
        if (bundle == null) {
            zvz.R("Touch event data is null. No touch event is reported.");
            return;
        }
        if (!x("touch_reporting")) {
            zvz.T("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
            return;
        }
        this.f.b.d((int) bundle.getFloat("x"), (int) bundle.getFloat("y"), bundle.getInt("duration_ms"));
    }

    @Override // defpackage.e650
    public final void q() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.c);
            rp40.b(this.d.a("google.afma.nativeAds.handleDownloadedImpression", jSONObject), "Error during performing handleDownloadedImpression");
        } catch (JSONException e) {
            zvz.U("", e);
        }
    }

    @Override // defpackage.e650
    public final JSONObject r(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.a;
        JSONObject jSONObjectE = ym40.e(context, map, map2, view, scaleType);
        JSONObject jSONObjectH = ym40.h(context, view);
        JSONObject jSONObjectG = ym40.g(view);
        JSONObject jSONObjectF = ym40.f(context, view);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("asset_view_signal", jSONObjectE);
            jSONObject.put("ad_view_signal", jSONObjectH);
            jSONObject.put("scroll_view_signal", jSONObjectG);
            jSONObject.put("lock_screen_signal", jSONObjectF);
            return jSONObject;
        } catch (JSONException e) {
            zvz.U("Unable to create native ad view signals JSON.", e);
            return null;
        }
    }

    @Override // defpackage.e650
    public final void s(s550 s550Var) {
        yn50 yn50Var;
        yn50 yn50Var2;
        hs50 hs50Var = this.s;
        fp50 fp50Var = this.j;
        it50 it50Var = this.q;
        try {
            if (this.w) {
                return;
            }
            if (s550Var == null) {
                b650 b650Var = this.e;
                synchronized (b650Var) {
                    yn50Var = b650Var.g;
                }
                if (yn50Var != null) {
                    this.w = true;
                    synchronized (b650Var) {
                        yn50Var2 = b650Var.g;
                    }
                    it50Var.a(yn50Var2.c, fp50Var.x0, hs50Var);
                    z();
                    return;
                }
            }
            this.w = true;
            it50Var.a(s550Var.d(), fp50Var.x0, hs50Var);
            z();
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // defpackage.e650
    public final boolean t() {
        return this.c.optBoolean("allow_custom_click_gesture", false);
    }

    @Override // defpackage.e650
    public final JSONObject u(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        JSONObject jSONObjectR = r(view, map, map2, scaleType);
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.x && this.c.optBoolean("allow_custom_click_gesture", false)) {
                jSONObject.put("custom_click_gesture_eligible", true);
            }
            if (jSONObjectR != null) {
                jSONObject.put("nas", jSONObjectR);
            }
            return jSONObject;
        } catch (JSONException e) {
            zvz.U("Unable to create native click meta data JSON.", e);
            return jSONObject;
        }
    }

    public final String v(View view) {
        if (!((Boolean) qb40.d.c.a(xa40.w3)).booleanValue()) {
            return null;
        }
        try {
            return this.f.b.i(this.a, view, null);
        } catch (Exception unused) {
            zvz.T("Exception getting data.");
            return null;
        }
    }

    public final String w(View view, Map map) {
        if (map != null && view != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (view.equals((View) ((WeakReference) entry.getValue()).get())) {
                    return (String) entry.getKey();
                }
            }
        }
        int iG = this.e.g();
        if (iG == 1) {
            return "1099";
        }
        if (iG == 2) {
            return "2099";
        }
        if (iG != 6) {
            return null;
        }
        return "3099";
    }

    public final boolean x(String str) {
        JSONObject jSONObjectOptJSONObject = this.c.optJSONObject("allow_pub_event_reporting");
        return jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean(str, false);
    }

    public final boolean y(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, boolean z, View view) {
        Context context = this.a;
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.c);
            jSONObject6.put("asset_view_signal", jSONObject2);
            jSONObject6.put("ad_view_signal", jSONObject);
            jSONObject6.put("scroll_view_signal", jSONObject3);
            jSONObject6.put("lock_screen_signal", jSONObject4);
            jSONObject6.put("provided_signals", jSONObject5);
            if (((Boolean) qb40.d.c.a(xa40.w3)).booleanValue()) {
                jSONObject6.put("view_signals", str);
            }
            jSONObject6.put("policy_validator_enabled", z);
            JSONObject jSONObject7 = new JSONObject();
            m170 m170Var = g470.A.c;
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            try {
                int i = displayMetrics.widthPixels;
                ua40 ua40Var = ua40.f;
                jSONObject7.put("width", ua40Var.a.f(i, context));
                jSONObject7.put("height", ua40Var.a.f(displayMetrics.heightPixels, context));
            } catch (JSONException unused) {
                jSONObject7 = null;
            }
            jSONObject6.put("screen", jSONObject7);
            boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.m8)).booleanValue();
            t850 t850Var = this.d;
            if (zBooleanValue) {
                t850Var.c("/clickRecorded", new m550(this, (byte) 1));
            } else {
                t850Var.c("/logScionEvent", new m550(this, (byte) 0));
            }
            t850Var.c("/nativeImpression", new bf40(this, view));
            rp40.b(t850Var.a("google.afma.nativeAds.handleImpression", jSONObject6), "Error during performing handleImpression");
            if (!this.u) {
                this.u = g470.A.m.i(context, this.k.b, this.j.C.toString(), this.l.f);
            }
            return true;
        } catch (JSONException e) {
            zvz.U("Unable to create impression JSON.", e);
            return false;
        }
    }

    public final void z() {
        try {
            v350 v350Var = this.C;
            if (v350Var != null) {
                v350Var.E1(1, v350Var.l0());
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }
}
