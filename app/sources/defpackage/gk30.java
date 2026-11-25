package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import com.mapbox.maps.MapboxMap;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import com.userleap.internal.data.ReplayRequest;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class gk30 implements ti30, pg30 {
    public final ArrayList A;
    public final Object B;
    public final cl30 C;
    public final ReplayRequest a;
    public long b;
    public final io6 c;
    public final ej30 d;
    public final mj6 e;
    public y1x f;
    public final List g;
    public final AtomicInteger h;
    public final AtomicLong i;
    public final qk30 j;
    public vg30 k;
    public final LinkedHashMap l;
    public final ArrayList m;
    public final ArrayList n;
    public final Object o;
    public volatile boolean p;
    public volatile int q;
    public volatile int r;
    public final Object s;
    public volatile int t;
    public volatile File u;
    public volatile JSONObject v;
    public volatile JSONObject w;
    public volatile boolean x;
    public final long y;
    public final int z;

    public gk30(ReplayRequest replayRequest, ej30 ej30Var) {
        pi9 pi9Var = pi9.a;
        yn8 yn8Var = yn8.b;
        yn8Var.getClass();
        this.a = replayRequest;
        this.b = 60L;
        this.c = yn8Var;
        this.d = ej30Var;
        this.e = al6.J(yn8Var.plus(ln1.f()));
        this.g = Collections.synchronizedList(new ArrayList());
        this.h = new AtomicInteger(0);
        this.i = new AtomicLong(0L);
        this.j = new qk30(yn8Var);
        this.l = new LinkedHashMap();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new Object();
        this.s = new Object();
        this.t = -1;
        this.x = true;
        this.y = 500L;
        this.z = 10;
        this.A = new ArrayList();
        this.B = new Object();
        new dl30();
        this.C = new cl30("wireframe", new zb10(this, (byte) 12), new f820(1, this, gk30.class, "onMainThreadThresholdExceeded", "onMainThreadThresholdExceeded(Ljava/lang/String;)V", 0, HttpConstants.CR));
    }

    public static int i(JSONObject jSONObject) {
        if (jSONObject == null) {
            return 0;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MapboxMap.QFE_CHILDREN);
        int i = 1;
        if (jSONArrayOptJSONArray == null) {
            return 1;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            i += i(jSONArrayOptJSONArray.optJSONObject(i2));
        }
        return i;
    }

    @Override // defpackage.pg30
    public final void a(Activity activity) {
        if (q()) {
            return;
        }
        this.x = true;
        si30 si30Var = si30.a;
        Continuation continuation = null;
        String simpleName = activity != null ? activity.getClass().getSimpleName() : null;
        if (simpleName == null) {
            simpleName = "null";
        }
        si30.c("[WireframeRecorder] Activity changed: ".concat(simpleName), ezw.DEBUG, 0, 4);
        vg30 vg30Var = this.k;
        if (vg30Var != null) {
            vg30Var.b();
        }
        this.k = null;
        Iterator it = this.l.values().iterator();
        while (it.hasNext()) {
            ((vg30) it.next()).b();
        }
        this.l.clear();
        if (activity != null) {
            vg30 vg30Var2 = new vg30(activity, new zj30(this, (byte) 0), new ak30(this, (byte) 0));
            activity.runOnUiThread(new tj30(vg30Var2, (byte) 1));
            this.k = vg30Var2;
            int i = activity.getResources().getConfiguration().orientation;
            if (this.t != -1 && this.t != i) {
                si30 si30Var2 = si30.a;
                si30.c(d6e.l("[WireframeRecorder] Orientation changed: ", this.t, i, " -> "), ezw.INFO, 0, 4);
            }
            this.t = i;
        }
        k(new qm7(this, continuation, (byte) 3));
    }

    @Override // defpackage.ti30
    public final void b(Function1 function1) {
        ln1.f0(this.e, null, null, new ck30(this, function1, null, (byte) 0), 3);
    }

    @Override // defpackage.ti30
    public final void c(vh30 vh30Var) {
        synchronized (this.B) {
            this.A.add(vh30Var);
        }
    }

    @Override // defpackage.ti30
    public final void d(long j) {
        this.b = j;
    }

    @Override // defpackage.ti30
    public final void e() {
        l();
        this.j.getClass();
        qk30.p();
        this.i.set(System.currentTimeMillis());
        synchronized (this.s) {
            this.q = 0;
            this.r = 0;
            Unit unit = Unit.a;
        }
        this.t = -1;
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        if (activityM != null) {
            vg30 vg30Var = new vg30(activityM, new zj30(this, (byte) 1), new ak30(this, (byte) 1));
            activityM.runOnUiThread(new tj30(vg30Var, (byte) 0));
            this.k = vg30Var;
        }
        pi30.e(this);
        this.f = ln1.f0(this.e, null, null, new moq(this, null, (byte) 29), 3);
    }

    @Override // defpackage.ti30
    public final void f(ji30 ji30Var) {
        si30 si30Var = si30.a;
        Point point = ji30Var.a;
        int i = point.x;
        int i2 = point.y;
        Point point2 = ji30Var.b;
        String strG = rr4.g(point2.x, point2.y, ", ", ")", d6e.s(i, i2, "[WireframeRecorder] Drag from (", ", ", ") to ("));
        Continuation continuation = null;
        byte b = 0;
        si30.c(strG, null, 0, 6);
        synchronized (this.o) {
            this.n.add(ji30Var);
        }
        c(new vh30(System.currentTimeMillis(), hi30.SWIPE, null, null, 12));
        k(new bk30(this, continuation, b));
    }

    @Override // defpackage.ti30
    public final void g(Point point) {
        si30 si30Var = si30.a;
        Continuation continuation = null;
        si30.c(fbu.e(point.x, point.y, "[WireframeRecorder] Touch at (", ", ", ")"), null, 0, 6);
        synchronized (this.o) {
            this.m.add(point);
        }
        c(new vh30(System.currentTimeMillis(), hi30.TOUCH, null, null, 12));
        k(new bk30(this, continuation, (byte) 1));
    }

    @Override // defpackage.ti30
    public final void h(ni30 ni30Var) {
        ni30Var.getClass();
        si30 si30Var = si30.a;
        si30.c("[WireframeRecorder] Stopping recording - reason: " + ni30Var, ezw.WARNING, 0, 4);
        m();
        y1x y1xVar = this.f;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        pi30 pi30Var = pi30.b;
        pi30.p(this);
        al6.Z(this.e, null);
        l();
        this.j.getClass();
        qk30.p();
        synchronized (this.B) {
            this.A.clear();
            Unit unit = Unit.a;
        }
        this.v = null;
        this.w = null;
        this.u = null;
        this.x = true;
        si30Var.a(new SprigEvent(uj30.a[ni30Var.ordinal()] == 1 ? EventName.REPLAY_CAPTURE_COMPLETED : EventName.REPLAY_CAPTURE_STOPPED, new JSONObject(d6e.w("reason", ni30Var.name()))));
        si30.c("[WireframeRecorder] Recording stopped and cleaned up", ezw.INFO, 0, 4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f8, code lost:
    
        if (defpackage.ln1.K0(r10, r2, r0) == r1) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.yk6 r10) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk30.j(yk6):java.lang.Object");
    }

    public final void k(Function1 function1) {
        y1x y1xVarF0 = ln1.f0(this.e, null, null, new neb((byte) 7, null, function1), 3);
        this.g.add(y1xVarF0);
        y1xVarF0.m(new d81(this, y1xVarF0, (byte) 22));
    }

    public final void l() {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        File fileP = p();
        int length = (fileP == null || (fileArrListFiles2 = fileP.listFiles()) == null) ? 0 : fileArrListFiles2.length;
        if (length > 0) {
            File fileP2 = p();
            if (fileP2 != null && (fileArrListFiles = fileP2.listFiles()) != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            this.h.set(0);
            si30 si30Var = si30.a;
            si30.c(d6e.h(length, "[WireframeRecorder] Cleared session directory - deleted ", " file(s)"), null, 0, 6);
        }
    }

    public final void m() {
        vg30 vg30Var = this.k;
        if (vg30Var != null) {
            vg30Var.b();
        }
        this.k = null;
        LinkedHashMap linkedHashMap = this.l;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((vg30) it.next()).b();
        }
        linkedHashMap.clear();
    }

    public final void n(JSONObject jSONObject) throws JSONException {
        List listM0;
        List listM1;
        synchronized (this.o) {
            try {
                listM0 = this.m.isEmpty() ? y9a.b : CollectionsKt.M0(this.m);
                listM1 = this.n.isEmpty() ? y9a.b : CollectionsKt.M0(this.n);
                this.m.clear();
                this.n.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        List<Point> list = listM0;
        List<ji30> list2 = listM1;
        if (!list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (Point point : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", point.x);
                jSONObject2.put("y", point.y);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("touches", jSONArray);
        }
        if (list2.isEmpty()) {
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (ji30 ji30Var : list2) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("startX", ji30Var.a.x);
            jSONObject3.put("startY", ji30Var.a.y);
            jSONObject3.put("endX", ji30Var.b.x);
            jSONObject3.put("endY", ji30Var.b.y);
            jSONArray2.put(jSONObject3);
        }
        jSONObject.put("drags", jSONArray2);
    }

    public final void o(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("rootView");
        if (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("frame")) == null) {
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("width", 0);
        int iOptInt2 = jSONObjectOptJSONObject.optInt("height", 0);
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("systemBars");
        int iOptInt3 = (jSONObjectOptJSONObject5 == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject5.optJSONObject("statusBar")) == null) ? 0 : jSONObjectOptJSONObject3.optInt("height", 0);
        int iOptInt4 = (jSONObjectOptJSONObject5 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject("navigationBar")) == null) ? 0 : jSONObjectOptJSONObject2.optInt("height", 0);
        int i = iOptInt2 + iOptInt3 + iOptInt4;
        if (iOptInt <= 0 || i <= 0) {
            return;
        }
        synchronized (this.s) {
            try {
                String str = this.q + "x" + this.r;
                this.q = Math.max(this.q, iOptInt);
                this.r = Math.max(this.r, i);
                String str2 = this.q + "x" + this.r;
                if (!str.equals(str2)) {
                    si30 si30Var = si30.a;
                    si30.c("[WireframeRecorder] Recorded area set to: " + str2 + " (frame: " + iOptInt + "x" + iOptInt2 + ", statusBar: " + iOptInt3 + "px, navBar: " + iOptInt4 + "px) (previous: " + str + ")", null, 0, 6);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final File p() {
        File file = this.u;
        if (file != null && file.exists()) {
            return file;
        }
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        Context applicationContext = activityM != null ? activityM.getApplicationContext() : null;
        if (applicationContext == null) {
            return null;
        }
        File file2 = new File(applicationContext.getFilesDir(), "sprig/session/wireframes");
        file2.mkdirs();
        this.u = file2;
        return file2;
    }

    public final boolean q() {
        return (this.a.getSeconds() * 1000 > 0 && System.currentTimeMillis() - this.i.get() >= this.a.getSeconds() * 1000) || this.C.i;
    }
}
