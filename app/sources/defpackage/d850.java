package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d850 extends l540 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, IInterface {
    public View b;
    public zf50 c;
    public x550 d;
    public boolean e;
    public boolean f;

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        z550 z550Var;
        zf50 zf50Var = null;
        fd40Var = null;
        fd40Var = null;
        fd40 fd40Var = null;
        yg40 xg40Var = null;
        if (i == 3) {
            cn1.t("#008 Must be called on the main UI thread.");
            if (this.e) {
                zvz.T("getVideoController: Instream ad should not be used after destroyed");
            } else {
                zf50Var = this.c;
            }
            parcel2.writeNoException();
            m540.e(parcel2, zf50Var);
        } else if (i == 4) {
            cn1.t("#008 Must be called on the main UI thread.");
            d4();
            x550 x550Var = this.d;
            if (x550Var != null) {
                x550Var.p();
            }
            this.d = null;
            this.b = null;
            this.c = null;
            this.e = true;
            parcel2.writeNoException();
        } else if (i == 5) {
            h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                xg40Var = iInterfaceQueryLocalInterface instanceof yg40 ? (yg40) iInterfaceQueryLocalInterface : new xg40(strongBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback", (byte) 3);
            }
            m540.b(parcel);
            b4(h7gVarN3, xg40Var);
            parcel2.writeNoException();
        } else if (i == 6) {
            h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
            m540.b(parcel);
            cn1.t("#008 Must be called on the main UI thread.");
            b4(h7gVarN4, new c850("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback"));
            parcel2.writeNoException();
        } else {
            if (i != 7) {
                return false;
            }
            cn1.t("#008 Must be called on the main UI thread.");
            if (this.e) {
                zvz.T("getVideoController: Instream ad should not be used after destroyed");
            } else {
                x550 x550Var2 = this.d;
                if (x550Var2 != null && (z550Var = x550Var2.C) != null) {
                    synchronized (z550Var) {
                        fd40Var = z550Var.a;
                    }
                }
            }
            parcel2.writeNoException();
            m540.e(parcel2, fd40Var);
        }
        return true;
    }

    public final void b4(h7g h7gVar, yg40 yg40Var) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        cn1.t("#008 Must be called on the main UI thread.");
        if (this.e) {
            zvz.T("Instream ad can not be shown after destroy().");
            try {
                yg40Var.v(2);
                return;
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
                return;
            }
        }
        View view = this.b;
        if (view == null || this.c == null) {
            zvz.T("Instream internal error: ".concat(view == null ? "can not get video view." : "can not get video controller."));
            try {
                yg40Var.v(0);
                return;
            } catch (RemoteException e2) {
                zvz.Y("#007 Could not call remote method.", e2);
                return;
            }
        }
        if (this.f) {
            zvz.T("Instream ad should not be used again.");
            try {
                yg40Var.v(1);
                return;
            } catch (RemoteException e3) {
                zvz.Y("#007 Could not call remote method.", e3);
                return;
            }
        }
        this.f = true;
        d4();
        ((ViewGroup) ngn.E3(h7gVar)).addView(this.b, new ViewGroup.LayoutParams(-1, -1));
        w5u w5uVar = g470.A.z;
        aq40 aq40Var = new aq40(this.b, this);
        View view2 = (View) ((WeakReference) aq40Var.c).get();
        ViewTreeObserver viewTreeObserver3 = null;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            aq40Var.V1(viewTreeObserver);
        }
        bq40 bq40Var = new bq40(this.b, this);
        View view3 = (View) ((WeakReference) bq40Var.c).get();
        if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
            viewTreeObserver3 = viewTreeObserver2;
        }
        if (viewTreeObserver3 != null) {
            bq40Var.V1(viewTreeObserver3);
        }
        c4();
        try {
            yg40Var.d();
        } catch (RemoteException e4) {
            zvz.Y("#007 Could not call remote method.", e4);
        }
    }

    public final void c4() {
        View view;
        x550 x550Var = this.d;
        if (x550Var == null || (view = this.b) == null) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        x550Var.b(view, map, map, x550.h(view));
    }

    public final void d4() {
        View view = this.b;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.b);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        c4();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        c4();
    }
}
