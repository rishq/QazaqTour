package defpackage;

import android.os.Parcel;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j650 extends l540 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, c750 {
    public final WeakReference b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public x550 f;
    public final t540 g;

    public j650(View view, HashMap map, HashMap map2) {
        ViewTreeObserver viewTreeObserver;
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        w5u w5uVar = g470.A.z;
        aq40 aq40Var = new aq40(view, this);
        View view2 = (View) ((WeakReference) aq40Var.c).get();
        ViewTreeObserver viewTreeObserver2 = null;
        ViewTreeObserver viewTreeObserver3 = (view2 == null || (viewTreeObserver3 = view2.getViewTreeObserver()) == null || !viewTreeObserver3.isAlive()) ? null : viewTreeObserver3;
        if (viewTreeObserver3 != null) {
            aq40Var.V1(viewTreeObserver3);
        }
        bq40 bq40Var = new bq40(view, this);
        View view3 = (View) ((WeakReference) bq40Var.c).get();
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            bq40Var.V1(viewTreeObserver2);
        }
        this.b = new WeakReference(view);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            View view4 = (View) entry.getValue();
            if (view4 != null) {
                this.c.put(str, new WeakReference(view4));
                if (!"1098".equals(str) && !"3011".equals(str)) {
                    view4.setOnTouchListener(this);
                    view4.setClickable(true);
                    view4.setOnClickListener(this);
                }
            }
        }
        this.e.putAll(this.c);
        for (Map.Entry entry2 : map2.entrySet()) {
            View view5 = (View) entry2.getValue();
            if (view5 != null) {
                this.d.put((String) entry2.getKey(), new WeakReference(view5));
                view5.setOnTouchListener(this);
                view5.setClickable(false);
            }
        }
        this.e.putAll(this.d);
        this.g = new t540(view.getContext(), view);
    }

    @Override // defpackage.c750
    public final synchronized void E3(View view, String str) {
        this.e.put(str, new WeakReference(view));
        if (!"1098".equals(str) && !"3011".equals(str)) {
            this.c.put(str, new WeakReference(view));
            view.setClickable(true);
            view.setOnClickListener(this);
            view.setOnTouchListener(this);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // defpackage.c750
    public final synchronized String a() {
        return "1007";
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
            m540.b(parcel);
            synchronized (this) {
                Object objE3 = ngn.E3(h7gVarN3);
                if (objE3 instanceof x550) {
                    x550 x550Var = this.f;
                    if (x550Var != null) {
                        x550Var.g(this);
                    }
                    x550 x550Var2 = (x550) objE3;
                    if (x550Var2.n.d()) {
                        this.f = x550Var2;
                        x550Var2.f(this);
                        this.f.e(d());
                    } else {
                        zvz.T("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
                    }
                } else {
                    zvz.W("Not an instance of InternalNativeAd. This is most likely a transient error");
                }
            }
        } else if (i == 2) {
            synchronized (this) {
                x550 x550Var3 = this.f;
                if (x550Var3 != null) {
                    x550Var3.g(this);
                    this.f = null;
                }
            }
        } else {
            if (i != 3) {
                return false;
            }
            h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
            m540.b(parcel);
            synchronized (this) {
                try {
                    if (this.f != null) {
                        Object objE4 = ngn.E3(h7gVarN4);
                        if (!(objE4 instanceof View)) {
                            zvz.W("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                        }
                        x550 x550Var4 = this.f;
                        View view = (View) objE4;
                        synchronized (x550Var4) {
                            x550Var4.l.k(view);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.c750
    public final View d() {
        return (View) this.b.get();
    }

    @Override // defpackage.c750
    public final t540 e() {
        return this.g;
    }

    @Override // defpackage.c750
    public final FrameLayout h() {
        return null;
    }

    @Override // defpackage.c750
    public final synchronized h7g j() {
        return null;
    }

    @Override // defpackage.c750
    public final synchronized Map m() {
        return this.e;
    }

    @Override // defpackage.c750
    public final synchronized View n3(String str) {
        WeakReference weakReference = (WeakReference) this.e.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    @Override // defpackage.c750
    public final synchronized Map o() {
        return this.c;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        x550 x550Var = this.f;
        if (x550Var != null) {
            x550Var.c(view, d(), m(), o(), true);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        x550 x550Var = this.f;
        if (x550Var != null) {
            x550Var.b(d(), m(), o(), x550.h(d()));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        x550 x550Var = this.f;
        if (x550Var != null) {
            x550Var.b(d(), m(), o(), x550.h(d()));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        x550 x550Var = this.f;
        if (x550Var != null) {
            View viewD = d();
            synchronized (x550Var) {
                x550Var.l.l(viewD, motionEvent);
            }
        }
        return false;
    }

    @Override // defpackage.c750
    public final synchronized Map r() {
        return this.d;
    }

    @Override // defpackage.c750
    public final synchronized JSONObject s() {
        JSONObject jSONObjectU;
        x550 x550Var = this.f;
        if (x550Var == null) {
            return null;
        }
        View viewD = d();
        Map mapM = m();
        Map mapO = o();
        synchronized (x550Var) {
            jSONObjectU = x550Var.l.u(viewD, mapM, mapO, x550Var.j());
        }
        return jSONObjectU;
    }

    @Override // defpackage.c750
    public final synchronized JSONObject u() {
        return null;
    }
}
