package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ws4 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
    public final WeakReference b;
    public ArrayList c;
    public final HashSet d;
    public final String e;

    public ws4(View view, Handler handler, HashSet hashSet, String str) {
        hashSet.getClass();
        this.b = new WeakReference(view);
        this.d = hashSet;
        this.e = str;
        handler.postDelayed(this, 200L);
    }

    public final void a(vs4 vs4Var, View view, axa axaVar) {
        View viewA = vs4Var.a();
        if (viewA == null) {
            return;
        }
        String str = vs4Var.b;
        View.OnClickListener onClickListenerF = nk20.f(viewA);
        boolean z = (onClickListenerF instanceof qs4) && ((qs4) onClickListenerF).f;
        HashSet hashSet = this.d;
        if (hashSet.contains(str) || z) {
            return;
        }
        qs4 qs4Var = null;
        if (!qp6.a.contains(ss4.class)) {
            try {
                qs4 qs4Var2 = new qs4();
                qs4Var2.b = axaVar;
                qs4Var2.c = new WeakReference(viewA);
                qs4Var2.d = new WeakReference(view);
                qs4Var2.e = nk20.f(viewA);
                qs4Var2.f = true;
                qs4Var = qs4Var2;
            } catch (Throwable th) {
                qp6.a(ss4.class, th);
            }
        }
        viewA.setOnClickListener(qs4Var);
        hashSet.add(str);
    }

    public final void b(vs4 vs4Var, View view, axa axaVar) {
        AdapterView adapterView = (AdapterView) vs4Var.a();
        if (adapterView == null) {
            return;
        }
        String str = vs4Var.b;
        AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
        boolean z = (onItemClickListener instanceof rs4) && ((rs4) onItemClickListener).f;
        HashSet hashSet = this.d;
        if (hashSet.contains(str) || z) {
            return;
        }
        rs4 rs4Var = null;
        if (!qp6.a.contains(ss4.class)) {
            try {
                rs4 rs4Var2 = new rs4();
                rs4Var2.b = axaVar;
                rs4Var2.c = new WeakReference(adapterView);
                rs4Var2.d = new WeakReference(view);
                rs4Var2.e = adapterView.getOnItemClickListener();
                rs4Var2.f = true;
                rs4Var = rs4Var2;
            } catch (Throwable th) {
                qp6.a(ss4.class, th);
            }
        }
        adapterView.setOnItemClickListener(rs4Var);
        hashSet.add(str);
    }

    public final void c() {
        int size;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            return;
        }
        WeakReference weakReference = this.b;
        if (weakReference.get() == null || (size = arrayList.size() - 1) < 0) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            axa axaVar = (axa) arrayList.get(i);
            View view = (View) weakReference.get();
            if (axaVar != null) {
                String str = axaVar.d;
                if (view != null) {
                    String str2 = this.e;
                    if (str == null || str.length() == 0 || str.equals(str2)) {
                        List listUnmodifiableList = Collections.unmodifiableList(axaVar.b);
                        listUnmodifiableList.getClass();
                        if (listUnmodifiableList.size() <= 25) {
                            for (vs4 vs4Var : hvo.z(view, listUnmodifiableList, 0, -1, str2)) {
                                try {
                                    View viewA = vs4Var.a();
                                    if (viewA != null) {
                                        View viewA2 = nk20.a(viewA);
                                        if (viewA2 != null && nk20.a.m(viewA, viewA2)) {
                                            HashSet hashSet = this.d;
                                            View viewA3 = vs4Var.a();
                                            if (viewA3 != null) {
                                                String str3 = vs4Var.b;
                                                boolean z = nk20.g(viewA3) instanceof lwr;
                                                if (!hashSet.contains(str3) && !z) {
                                                    lwr lwrVar = null;
                                                    if (!qp6.a.contains(mwr.class)) {
                                                        try {
                                                            lwrVar = new lwr(axaVar, view, viewA3);
                                                        } catch (Throwable th) {
                                                            qp6.a(mwr.class, th);
                                                        }
                                                    }
                                                    viewA3.setOnTouchListener(lwrVar);
                                                    hashSet.add(str3);
                                                }
                                            }
                                        } else if (!c.t(viewA.getClass().getName(), "com.facebook.react", false)) {
                                            if (!(viewA instanceof AdapterView)) {
                                                a(vs4Var, view, axaVar);
                                            } else if (viewA instanceof ListView) {
                                                b(vs4Var, view, axaVar);
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                    qp6.a.contains(xs4.class);
                                    y8c y8cVar = y8c.a;
                                }
                            }
                        }
                    }
                }
            }
            if (i2 > size) {
                return;
            } else {
                i = i2;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        c();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        c();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (set.contains(this)) {
                return;
            }
            try {
                xuc xucVarB = avc.b(y8c.b());
                if (xucVarB != null && xucVarB.g) {
                    JSONArray jSONArray = xucVarB.h;
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray != null) {
                        try {
                            int length = jSONArray.length();
                            if (length > 0) {
                                int i = 0;
                                while (true) {
                                    int i2 = i + 1;
                                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                                    jSONObject.getClass();
                                    arrayList.add(uwm.x(jSONObject));
                                    if (i2 >= length) {
                                        break;
                                    } else {
                                        i = i2;
                                    }
                                }
                            }
                        } catch (IllegalArgumentException | JSONException unused) {
                        }
                    }
                    this.c = arrayList;
                    View view = (View) this.b.get();
                    if (view == null) {
                        return;
                    }
                    ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(this);
                        viewTreeObserver.addOnScrollChangedListener(this);
                    }
                    c();
                    return;
                    qp6.a(this, th);
                }
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }
}
