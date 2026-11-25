package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e750 implements e650 {
    public final ej40 a;
    public final f150 b;
    public final w050 c;
    public final n450 d;
    public final Context e;
    public final fp50 f;
    public final VersionInfoParcel g;
    public final dq50 h;
    public boolean i = false;
    public boolean j = false;
    public boolean k = true;
    public final bj40 l;
    public final cj40 m;

    public e750(bj40 bj40Var, cj40 cj40Var, ej40 ej40Var, f150 f150Var, w050 w050Var, n450 n450Var, Context context, fp50 fp50Var, VersionInfoParcel versionInfoParcel, dq50 dq50Var) {
        this.l = bj40Var;
        this.m = cj40Var;
        this.a = ej40Var;
        this.b = f150Var;
        this.c = w050Var;
        this.d = n450Var;
        this.e = context;
        this.f = fp50Var;
        this.g = versionInfoParcel;
        this.h = dq50Var;
    }

    public static final HashMap w(Map map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        map2.put((String) entry.getKey(), view);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map2;
    }

    @Override // defpackage.e650
    public final void D() {
        this.j = true;
    }

    @Override // defpackage.e650
    public final boolean H() {
        return true;
    }

    @Override // defpackage.e650
    public final void a(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        try {
            if (!this.i) {
                this.i = g470.A.m.i(this.e, this.g.b, this.f.C.toString(), this.h.f);
            }
            if (this.k) {
                ej40 ej40Var = this.a;
                f150 f150Var = this.b;
                if (ej40Var != null && !ej40Var.H()) {
                    ej40Var.x();
                    f150Var.i();
                    return;
                }
                bj40 bj40Var = this.l;
                if (bj40Var != null) {
                    Parcel parcelI1 = bj40Var.i1(13, bj40Var.l0());
                    ClassLoader classLoader = m540.a;
                    boolean z = parcelI1.readInt() != 0;
                    parcelI1.recycle();
                    if (!z) {
                        bj40Var.E1(10, bj40Var.l0());
                        f150Var.i();
                        return;
                    }
                }
                cj40 cj40Var = this.m;
                if (cj40Var != null) {
                    Parcel parcelI2 = cj40Var.i1(11, cj40Var.l0());
                    ClassLoader classLoader2 = m540.a;
                    boolean z2 = parcelI2.readInt() != 0;
                    parcelI2.recycle();
                    if (z2) {
                        return;
                    }
                    cj40Var.E1(8, cj40Var.l0());
                    f150Var.i();
                }
            }
        } catch (RemoteException e) {
            zvz.X("Failed to call recordImpression", e);
        }
    }

    @Override // defpackage.e650
    public final int b() {
        return 0;
    }

    @Override // defpackage.e650
    public final void d(View view, View view2, Map map, Map map2, boolean z, ImageView.ScaleType scaleType) {
        if (this.j && this.f.L) {
            return;
        }
        v(view);
    }

    @Override // defpackage.e650
    public final void g(View view, View view2, Map map, Map map2, boolean z, ImageView.ScaleType scaleType, int i) {
        if (!this.j) {
            zvz.W("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.f.L) {
            v(view2);
        } else {
            zvz.W("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // defpackage.e650
    public final void i(v350 v350Var) {
        zvz.W("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // defpackage.e650
    public final boolean m(Bundle bundle) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d0 A[Catch: JSONException -> 0x004d, RemoteException -> 0x0150, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x0150, blocks: (B:2:0x0000, B:5:0x0022, B:9:0x002c, B:12:0x0036, B:14:0x003e, B:15:0x004d, B:17:0x0053, B:19:0x005f, B:22:0x006b, B:25:0x0072, B:27:0x0088, B:39:0x00a9, B:42:0x00b0, B:43:0x00b4, B:44:0x00ca, B:46:0x00d0, B:50:0x00e2, B:52:0x00ee, B:55:0x0100, B:57:0x0129), top: B:65:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ca A[SYNTHETIC] */
    @Override // defpackage.e650
    public final void n(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        ClassLoader classLoader;
        Iterator it;
        h7g h7gVarR;
        try {
            ngn ngnVar = new ngn(view);
            JSONObject jSONObject = this.f.j0;
            boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.w1)).booleanValue();
            ej40 ej40Var = this.a;
            cj40 cj40Var = this.m;
            bj40 bj40Var = this.l;
            boolean z = true;
            if (zBooleanValue && jSONObject.length() != 0) {
                Map map3 = map == null ? new HashMap() : map;
                Map map4 = map2 == null ? new HashMap() : map2;
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) qb40.d.c.a(xa40.x1)).booleanValue() && next.equals("3010")) {
                                Object objE3 = null;
                                if (ej40Var != null) {
                                    try {
                                        h7gVarR = ej40Var.r();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else if (bj40Var != null) {
                                    h7gVarR = bj40Var.E3();
                                } else {
                                    h7gVarR = cj40Var != null ? cj40Var.E3() : null;
                                }
                                if (h7gVarR != null) {
                                    objE3 = ngn.E3(h7gVarR);
                                }
                                if (objE3 != null) {
                                    cls = objE3.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    al40.d(jSONArrayOptJSONArray, arrayList);
                                    m170 m170Var = g470.A.c;
                                    classLoader = this.e.getClassLoader();
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                try {
                                    ArrayList arrayList2 = new ArrayList();
                                    al40.d(jSONArrayOptJSONArray, arrayList2);
                                    m170 m170Var2 = g470.A.c;
                                    classLoader = this.e.getClassLoader();
                                    it = arrayList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                } catch (JSONException unused2) {
                                    continue;
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                }
            }
            this.k = z;
            HashMap mapW = w(map);
            HashMap mapW2 = w(map2);
            if (ej40Var != null) {
                ej40Var.i2(ngnVar, new ngn(mapW), new ngn(mapW2));
                return;
            }
            if (bj40Var != null) {
                ngn ngnVar2 = new ngn(mapW);
                ngn ngnVar3 = new ngn(mapW2);
                Parcel parcelL0 = bj40Var.l0();
                m540.e(parcelL0, ngnVar);
                m540.e(parcelL0, ngnVar2);
                m540.e(parcelL0, ngnVar3);
                bj40Var.E1(22, parcelL0);
                Parcel parcelL1 = bj40Var.l0();
                m540.e(parcelL1, ngnVar);
                bj40Var.E1(12, parcelL1);
                return;
            }
            if (cj40Var != null) {
                ngn ngnVar4 = new ngn(mapW);
                ngn ngnVar5 = new ngn(mapW2);
                Parcel parcelL2 = cj40Var.l0();
                m540.e(parcelL2, ngnVar);
                m540.e(parcelL2, ngnVar4);
                m540.e(parcelL2, ngnVar5);
                cj40Var.E1(22, parcelL2);
                Parcel parcelL3 = cj40Var.l0();
                m540.e(parcelL3, ngnVar);
                cj40Var.E1(10, parcelL3);
            }
        } catch (RemoteException e) {
            zvz.X("Failed to call trackView", e);
        }
    }

    @Override // defpackage.e650
    public final void o(View view) {
        try {
            ngn ngnVar = new ngn(view);
            ej40 ej40Var = this.a;
            if (ej40Var != null) {
                ej40Var.Z2(ngnVar);
                return;
            }
            bj40 bj40Var = this.l;
            if (bj40Var != null) {
                Parcel parcelL0 = bj40Var.l0();
                m540.e(parcelL0, ngnVar);
                bj40Var.E1(16, parcelL0);
            } else {
                cj40 cj40Var = this.m;
                if (cj40Var != null) {
                    Parcel parcelL1 = cj40Var.l0();
                    m540.e(parcelL1, ngnVar);
                    cj40Var.E1(14, parcelL1);
                }
            }
        } catch (RemoteException e) {
            zvz.X("Failed to call untrackView", e);
        }
    }

    @Override // defpackage.e650
    public final JSONObject r(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // defpackage.e650
    public final void s(s550 s550Var) {
        zvz.W("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // defpackage.e650
    public final boolean t() {
        return this.f.L;
    }

    @Override // defpackage.e650
    public final JSONObject u(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    public final void v(View view) {
        ej40 ej40Var = this.a;
        n450 n450Var = this.d;
        w050 w050Var = this.c;
        if (ej40Var != null) {
            try {
                if (!ej40Var.o0()) {
                    ej40Var.M3(new ngn(view));
                    w050Var.f0();
                    if (((Boolean) qb40.d.c.a(xa40.sa)).booleanValue()) {
                        n450Var.p0();
                        return;
                    }
                    return;
                }
            } catch (RemoteException e) {
                zvz.X("Failed to call handleClick", e);
                return;
            }
        }
        bj40 bj40Var = this.l;
        if (bj40Var != null) {
            Parcel parcelI1 = bj40Var.i1(14, bj40Var.l0());
            ClassLoader classLoader = m540.a;
            boolean z = parcelI1.readInt() != 0;
            parcelI1.recycle();
            if (!z) {
                ngn ngnVar = new ngn(view);
                Parcel parcelL0 = bj40Var.l0();
                m540.e(parcelL0, ngnVar);
                bj40Var.E1(11, parcelL0);
                w050Var.f0();
                if (((Boolean) qb40.d.c.a(xa40.sa)).booleanValue()) {
                    n450Var.p0();
                    return;
                }
                return;
            }
        }
        cj40 cj40Var = this.m;
        if (cj40Var != null) {
            Parcel parcelI2 = cj40Var.i1(12, cj40Var.l0());
            ClassLoader classLoader2 = m540.a;
            boolean z2 = parcelI2.readInt() != 0;
            parcelI2.recycle();
            if (z2) {
                return;
            }
            ngn ngnVar2 = new ngn(view);
            Parcel parcelL1 = cj40Var.l0();
            m540.e(parcelL1, ngnVar2);
            cj40Var.E1(9, parcelL1);
            w050Var.f0();
            if (((Boolean) qb40.d.c.a(xa40.sa)).booleanValue()) {
                n450Var.p0();
            }
        }
    }

    @Override // defpackage.e650
    public final void A() {
    }

    @Override // defpackage.e650
    public final void e() {
    }

    @Override // defpackage.e650
    public final void j() {
    }

    @Override // defpackage.e650
    public final void q() {
    }

    @Override // defpackage.e650
    public final void c(je40 je40Var) {
    }

    @Override // defpackage.e650
    public final void f(Bundle bundle) {
    }

    @Override // defpackage.e650
    public final void h(String str) {
    }

    @Override // defpackage.e650
    public final void k(View view) {
    }

    @Override // defpackage.e650
    public final void p(Bundle bundle) {
    }

    @Override // defpackage.e650
    public final void l(View view, MotionEvent motionEvent) {
    }
}
