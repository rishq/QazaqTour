package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ev50 {
    public static final ev50 f = new ev50();
    public static final Handler g = new Handler(Looper.getMainLooper());
    public static Handler h = null;
    public static final hl30 i = new hl30(14);
    public static final hl30 j = new hl30(15);
    public final ne20 e;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final vl40 d = new vl40();
    public final g620 c = new g620((byte) 26);

    public ev50() {
        gv50 gv50Var = new gv50();
        gv50Var.c = new ArrayDeque();
        gv50Var.d = null;
        gv50Var.b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.e = new ne20(gv50Var);
    }

    public static void b() {
        if (h == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            h = handler;
            handler.post(i);
            h.postDelayed(j, 200L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view, qvy qvyVar, JSONObject jSONObject, boolean z) {
        Object obj;
        Object[] objArr;
        int i2;
        if (bv50.b(view) == null) {
            vl40 vl40Var = this.d;
            char c = ((HashSet) vl40Var.g).contains(view) ? (char) 1 : vl40Var.b ? (char) 2 : (char) 3;
            if (c == 3) {
                return;
            }
            JSONObject jSONObjectQ = qvyVar.q(view);
            yu50.b(jSONObject, jSONObjectQ);
            HashMap map = (HashMap) vl40Var.c;
            if (map.size() == 0) {
                obj = null;
            } else {
                Object obj2 = (String) map.get(view);
                if (obj2 != null) {
                    map.remove(view);
                }
                obj = obj2;
            }
            boolean z2 = false;
            if (obj != null) {
                try {
                    jSONObjectQ.put("adSessionId", obj);
                } catch (JSONException e) {
                    zu50.a("Error with setting ad session id", e);
                }
                WeakHashMap weakHashMap = (WeakHashMap) vl40Var.e;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z2 = true;
                }
                try {
                    jSONObjectQ.put("hasWindowFocus", Boolean.valueOf(z2));
                } catch (JSONException e2) {
                    zu50.a("Error with setting has window focus", e2);
                }
                boolean zContains = ((HashSet) vl40Var.k).contains(obj);
                Object objValueOf = Boolean.valueOf(zContains);
                if (zContains) {
                    try {
                        jSONObjectQ.put("isPipActive", objValueOf);
                    } catch (JSONException e3) {
                        zu50.a("Error with setting is picture-in-picture active", e3);
                    }
                }
                vl40Var.b = true;
                return;
            }
            HashMap map2 = (HashMap) vl40Var.d;
            cv50 cv50Var = (cv50) map2.get(view);
            if (cv50Var != null) {
                map2.remove(view);
            }
            if (cv50Var != null) {
                lu50 lu50Var = cv50Var.a;
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList = cv50Var.b;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    jSONArray.put((String) arrayList.get(i3));
                }
                try {
                    jSONObjectQ.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectQ.put("friendlyObstructionClass", lu50Var.b);
                    jSONObjectQ.put("friendlyObstructionPurpose", lu50Var.c);
                    jSONObjectQ.put("friendlyObstructionReason", "Ad overlay");
                } catch (JSONException e4) {
                    zu50.a("Error with setting friendly obstruction", e4);
                }
                objArr = true;
            } else {
                objArr = false;
            }
            boolean z3 = z || objArr == true;
            boolean z4 = c == 1;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (!z4) {
                    for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                        a(viewGroup.getChildAt(i4), qvyVar, jSONObjectQ, z3);
                    }
                    return;
                }
                HashMap map3 = new HashMap();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    ArrayList arrayList2 = (ArrayList) map3.get(Float.valueOf(childAt.getZ()));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        map3.put(Float.valueOf(childAt.getZ()), arrayList2);
                    }
                    arrayList2.add(childAt);
                }
                ArrayList arrayList3 = new ArrayList(map3.keySet());
                Collections.sort(arrayList3);
                int size2 = arrayList3.size();
                int i6 = 0;
                while (i6 < size2) {
                    ArrayList arrayList4 = (ArrayList) map3.get((Float) arrayList3.get(i6));
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (true) {
                        i2 = i6 + 1;
                        if (i7 < size3) {
                            a((View) arrayList4.get(i7), qvyVar, jSONObjectQ, z3);
                            i7++;
                        }
                    }
                    i6 = i2;
                }
            }
        }
    }
}
