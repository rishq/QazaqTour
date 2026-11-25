package defpackage;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hl30 implements Runnable {
    public static final /* synthetic */ hl30 c = new hl30(1);
    public static final /* synthetic */ hl30 d = new hl30(2);
    public final /* synthetic */ byte b;

    public /* synthetic */ hl30(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:200:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x014b  */
    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0196  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        HashMap map;
        HashMap map2;
        KeyguardManager keyguardManager;
        HashMap map3;
        WeakHashMap weakHashMap;
        ev50 ev50Var;
        HashSet hashSet;
        Activity activity;
        Boolean bool;
        String str;
        View view;
        cv50 cv50Var;
        switch (this.b) {
            case 0:
                if (ml30.d.get()) {
                    AtomicBoolean atomicBoolean = ml30.d;
                    return;
                }
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return;
            case 7:
                try {
                    h340.b = MessageDigest.getInstance("MD5");
                    countDownLatch = h340.e;
                } catch (NoSuchAlgorithmException unused) {
                    countDownLatch = h340.e;
                } catch (Throwable th) {
                    h340.e.countDown();
                    throw th;
                }
                countDownLatch.countDown();
                return;
            case 8:
                qm60.i.incrementAndGet();
                return;
            case 9:
                List list = do40.l;
                fo40.a("Pinged SB successfully.");
                return;
            case 10:
                Looper.myLooper().quit();
                return;
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                ev50 ev50Var2 = ev50.f;
                ev50Var2.getClass();
                ArrayList arrayList = ev50Var2.a;
                g620 g620Var = ev50Var2.c;
                ne20 ne20Var = ev50Var2.e;
                gv50 gv50Var = (gv50) ne20Var.d;
                vl40 vl40Var = ev50Var2.d;
                ev50Var2.b.clear();
                for (xt50 xt50Var : Collections.unmodifiableCollection(iu50.c.b)) {
                }
                System.nanoTime();
                HashMap map4 = (HashMap) vl40Var.j;
                HashMap map5 = (HashMap) vl40Var.c;
                HashSet hashSet2 = (HashSet) vl40Var.g;
                HashSet hashSet3 = (HashSet) vl40Var.k;
                HashMap map6 = (HashMap) vl40Var.d;
                HashMap map7 = (HashMap) vl40Var.f;
                HashSet hashSet4 = (HashSet) vl40Var.h;
                HashSet hashSet5 = (HashSet) vl40Var.i;
                WeakHashMap weakHashMap2 = (WeakHashMap) vl40Var.e;
                iu50 iu50Var = iu50.c;
                if (iu50Var != null) {
                    Iterator it = Collections.unmodifiableCollection(iu50Var.b).iterator();
                    while (it.hasNext()) {
                        xt50 xt50Var2 = (xt50) it.next();
                        ne20Var = ne20Var;
                        View view2 = (View) xt50Var2.c.get();
                        it = it;
                        String str2 = xt50Var2.g;
                        vl40Var = vl40Var;
                        if (!xt50Var2.e || xt50Var2.f) {
                            weakHashMap = weakHashMap2;
                            ev50Var = ev50Var2;
                            hashSet = hashSet3;
                            ev50Var2 = ev50Var;
                            weakHashMap2 = weakHashMap;
                            hashSet3 = hashSet;
                        } else if (view2 != null) {
                            Context context = view2.getContext();
                            ev50Var = ev50Var2;
                            while (true) {
                                if (!(context instanceof ContextWrapper)) {
                                    activity = null;
                                } else if (context instanceof Activity) {
                                    activity = (Activity) context;
                                } else {
                                    context = ((ContextWrapper) context).getBaseContext();
                                }
                            }
                            boolean zIsInPictureInPictureMode = activity != null ? activity.isInPictureInPictureMode() : false;
                            if (zIsInPictureInPictureMode) {
                                hashSet3.add(str2);
                            }
                            boolean z = zIsInPictureInPictureMode;
                            if (view2.isAttachedToWindow()) {
                                if (view2.hasWindowFocus()) {
                                    weakHashMap2.remove(view2);
                                    bool = Boolean.FALSE;
                                } else if (weakHashMap2.containsKey(view2)) {
                                    bool = (Boolean) weakHashMap2.get(view2);
                                } else {
                                    bool = Boolean.FALSE;
                                    weakHashMap2.put(view2, bool);
                                }
                                if (!bool.booleanValue() || z) {
                                    HashSet hashSet6 = new HashSet();
                                    weakHashMap = weakHashMap2;
                                    View view3 = view2;
                                    while (true) {
                                        if (view3 == null) {
                                            hashSet = hashSet3;
                                            hashSet2.addAll(hashSet6);
                                            str = null;
                                        } else {
                                            String strB = bv50.b(view3);
                                            if (strB != null) {
                                                str = strB;
                                            } else {
                                                hashSet6.add(view3);
                                                Object parent = view3.getParent();
                                                hashSet3 = hashSet3;
                                                view3 = parent instanceof View ? (View) parent : null;
                                            }
                                        }
                                    }
                                    if (str == null) {
                                        hashSet4.add(str2);
                                        map5.put(view2, str2);
                                        for (lu50 lu50Var : xt50Var2.b.a) {
                                            view = (View) lu50Var.a.get();
                                            if (view == null) {
                                                cv50Var = (cv50) map6.get(view);
                                                if (cv50Var != null) {
                                                    cv50Var.b.add(str2);
                                                } else {
                                                    map6.put(view, new cv50(lu50Var, str2));
                                                }
                                            }
                                        }
                                    } else if (str != "noWindowFocus") {
                                        hashSet5.add(str2);
                                        map7.put(str2, view2);
                                        map4.put(str2, str);
                                    }
                                    ev50Var2 = ev50Var;
                                    weakHashMap2 = weakHashMap;
                                    hashSet3 = hashSet;
                                } else {
                                    weakHashMap = weakHashMap2;
                                    str = "noWindowFocus";
                                }
                            } else {
                                str = "notAttached";
                                weakHashMap = weakHashMap2;
                            }
                            hashSet = hashSet3;
                            if (str == null) {
                                hashSet4.add(str2);
                                map5.put(view2, str2);
                                while (r0.hasNext()) {
                                    view = (View) lu50Var.a.get();
                                    if (view == null) {
                                        cv50Var = (cv50) map6.get(view);
                                        if (cv50Var != null) {
                                            cv50Var.b.add(str2);
                                        } else {
                                            map6.put(view, new cv50(lu50Var, str2));
                                        }
                                    }
                                }
                            } else if (str != "noWindowFocus") {
                                hashSet5.add(str2);
                                map7.put(str2, view2);
                                map4.put(str2, str);
                            }
                            ev50Var2 = ev50Var;
                            weakHashMap2 = weakHashMap;
                            hashSet3 = hashSet;
                        } else {
                            hashSet5.add(str2);
                            map4.put(str2, "noAdView");
                            weakHashMap2 = weakHashMap2;
                        }
                    }
                }
                ev50 ev50Var3 = ev50Var2;
                HashSet hashSet7 = hashSet3;
                ne20 ne20Var2 = ne20Var;
                vl40 vl40Var2 = vl40Var;
                HashSet hashSet8 = hashSet4;
                HashSet<String> hashSet9 = hashSet5;
                long jNanoTime = System.nanoTime();
                w030 w030Var = (w030) g620Var.d;
                if (hashSet9.size() > 0) {
                    for (String str3 : hashSet9) {
                        JSONObject jSONObjectT = w030Var.t(null);
                        View view4 = (View) map7.get(str3);
                        qvy qvyVar = (qvy) g620Var.c;
                        HashSet hashSet10 = hashSet8;
                        String str4 = (String) map4.get(str3);
                        if (str4 != null) {
                            JSONObject jSONObjectQ = qvyVar.q(view4);
                            try {
                                jSONObjectQ.put("adSessionId", str3);
                            } catch (JSONException e) {
                                zu50.a("Error with setting ad session id", e);
                            }
                            try {
                                jSONObjectQ.put("notVisibleReason", str4);
                            } catch (JSONException e2) {
                                zu50.a("Error with setting not visible reason", e2);
                            }
                            yu50.b(jSONObjectT, jSONObjectQ);
                        } else {
                            hashSet9 = hashSet9;
                        }
                        yu50.d(jSONObjectT);
                        HashMap map8 = map6;
                        HashSet hashSet11 = new HashSet();
                        hashSet11.add(str3);
                        HashMap map9 = map7;
                        ne20 ne20Var3 = ne20Var2;
                        iv50 iv50Var = new iv50(ne20Var3, hashSet11, jSONObjectT, jNanoTime, (byte) 0);
                        iv50Var.a = gv50Var;
                        ArrayDeque arrayDeque = (ArrayDeque) gv50Var.c;
                        arrayDeque.add(iv50Var);
                        if (((fv50) gv50Var.d) == null) {
                            fv50 fv50Var = (fv50) arrayDeque.poll();
                            gv50Var.d = fv50Var;
                            if (fv50Var != null) {
                                fv50Var.executeOnExecutor((ThreadPoolExecutor) gv50Var.b, new Object[0]);
                            }
                        }
                        map6 = map8;
                        map7 = map9;
                        ne20Var2 = ne20Var3;
                        hashSet9 = hashSet9;
                        hashSet8 = hashSet10;
                        break;
                    }
                }
                HashSet hashSet12 = hashSet8;
                HashSet hashSet13 = hashSet9;
                HashMap map10 = map6;
                HashMap map11 = map7;
                ne20 ne20Var4 = ne20Var2;
                if (hashSet12.size() > 0) {
                    JSONObject jSONObjectT2 = w030Var.t(null);
                    ArrayList arrayList2 = new ArrayList();
                    iu50 iu50Var2 = iu50.c;
                    if (iu50Var2 != null) {
                        Collection collectionUnmodifiableCollection = Collections.unmodifiableCollection(iu50Var2.b);
                        int size = collectionUnmodifiableCollection.size();
                        IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
                        Iterator it2 = collectionUnmodifiableCollection.iterator();
                        while (it2.hasNext()) {
                            View view5 = (View) ((xt50) it2.next()).c.get();
                            if (view5 != null && view5.isAttachedToWindow() && view5.isShown()) {
                                View view6 = view5;
                                while (true) {
                                    if (view6 == null) {
                                        map10 = map10;
                                        View rootView = view5.getRootView();
                                        if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                            identityHashMap.put(rootView, rootView);
                                            float z2 = rootView.getZ();
                                            int size2 = arrayList2.size();
                                            while (true) {
                                                if (size2 > 0) {
                                                    map3 = map11;
                                                    int i = size2 - 1;
                                                    if (((View) arrayList2.get(i)).getZ() > z2) {
                                                        size2 = i;
                                                        map11 = map3;
                                                    }
                                                } else {
                                                    map3 = map11;
                                                }
                                            }
                                            arrayList2.add(size2, rootView);
                                            map11 = map3;
                                        }
                                    }
                                    if (view6.getAlpha() == 0.0f) {
                                    }
                                    Object parent2 = view6.getParent();
                                    HashMap map12 = map10;
                                    if (parent2 instanceof View) {
                                        view6 = (View) parent2;
                                        map10 = map12;
                                    } else {
                                        map10 = map12;
                                        view6 = null;
                                    }
                                    break;
                                    break;
                                }
                            }
                        }
                    }
                    map = map10;
                    map2 = map11;
                    int size3 = arrayList2.size();
                    for (int i2 = 0; i2 < size3; i2++) {
                        ev50Var3.a((View) arrayList2.get(i2), (qvy) w030Var.c, jSONObjectT2, false);
                    }
                    yu50.d(jSONObjectT2);
                    iv50 iv50Var2 = new iv50(ne20Var4, hashSet12, jSONObjectT2, jNanoTime, (byte) 1);
                    iv50Var2.a = gv50Var;
                    ArrayDeque arrayDeque2 = (ArrayDeque) gv50Var.c;
                    arrayDeque2.add(iv50Var2);
                    if (((fv50) gv50Var.d) == null) {
                        fv50 fv50Var2 = (fv50) arrayDeque2.poll();
                        gv50Var.d = fv50Var2;
                        if (fv50Var2 != null) {
                            fv50Var2.executeOnExecutor((ThreadPoolExecutor) gv50Var.b, new Object[0]);
                        }
                    }
                } else {
                    map = map10;
                    map2 = map11;
                    hv50 hv50Var = new hv50(ne20Var4);
                    hv50Var.a = gv50Var;
                    ArrayDeque arrayDeque3 = (ArrayDeque) gv50Var.c;
                    arrayDeque3.add(hv50Var);
                    if (((fv50) gv50Var.d) == null) {
                        fv50 fv50Var3 = (fv50) arrayDeque3.poll();
                        gv50Var.d = fv50Var3;
                        if (fv50Var3 != null) {
                            fv50Var3.executeOnExecutor((ThreadPoolExecutor) gv50Var.b, new Object[0]);
                        }
                    }
                }
                map5.clear();
                map.clear();
                map2.clear();
                hashSet2.clear();
                hashSet12.clear();
                hashSet13.clear();
                map4.clear();
                vl40Var2.b = false;
                hashSet7.clear();
                System.nanoTime();
                if (arrayList.size() > 0) {
                    Iterator it3 = arrayList.iterator();
                    if (it3.hasNext()) {
                        throw u.e(it3);
                    }
                }
                uu50 uu50Var = uu50.d;
                Context context2 = (Context) uu50Var.a.get();
                if (context2 == null || (keyguardManager = (KeyguardManager) context2.getSystemService("keyguard")) == null) {
                    return;
                }
                boolean zIsDeviceLocked = keyguardManager.isDeviceLocked();
                uu50Var.a(uu50Var.b, zIsDeviceLocked);
                uu50Var.c = zIsDeviceLocked;
                return;
            case 15:
                Handler handler = ev50.h;
                if (handler != null) {
                    handler.post(ev50.i);
                    ev50.h.postDelayed(ev50.j, 200L);
                    return;
                }
                return;
            case 16:
                return;
            case 17:
                qm60.i.incrementAndGet();
                return;
            case 18:
            case 19:
            default:
                return;
        }
    }

    private final /* synthetic */ void a() {
    }

    private final /* synthetic */ void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }
}
