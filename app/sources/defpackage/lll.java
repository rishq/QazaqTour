package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lll extends FrameLayout {
    public final FrameLayout b;
    public final qd40 c;

    public lll(Context context) {
        qd40 qd40Var;
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.b = frameLayout;
        if (isInEditMode()) {
            qd40Var = null;
        } else {
            n640 n640Var = ua40.f.b;
            Context context2 = frameLayout.getContext();
            n640Var.getClass();
            qd40Var = (qd40) new x440(n640Var, this, frameLayout, context2).d(context2, false);
        }
        this.c = qd40Var;
    }

    public final View a(String str) {
        qd40 qd40Var = this.c;
        if (qd40Var != null) {
            try {
                h7g h7gVarZ = qd40Var.z(str);
                if (h7gVarZ != null) {
                    return (View) ngn.E3(h7gVarZ);
                }
            } catch (RemoteException e) {
                zvz.U("Unable to call getAssetView on delegate", e);
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.b);
    }

    public final void b(View view, String str) {
        qd40 qd40Var = this.c;
        if (qd40Var == null) {
            return;
        }
        try {
            qd40Var.A1(str, new ngn(view));
        } catch (RemoteException e) {
            zvz.U("Unable to call setAssetView on delegate", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.b;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qd40 qd40Var = this.c;
        if (qd40Var != null) {
            if (((Boolean) qb40.d.c.a(xa40.gb)).booleanValue()) {
                try {
                    qd40Var.l2(new ngn(motionEvent));
                } catch (RemoteException e) {
                    zvz.U("Unable to call handleTouchEvent on delegate", e);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public zn getAdChoicesView() {
        a("3011");
        return null;
    }

    public final View getAdvertiserView() {
        return a("3005");
    }

    public final View getBodyView() {
        return a("3004");
    }

    public final View getCallToActionView() {
        return a("3002");
    }

    public final View getHeadlineView() {
        return a("3001");
    }

    public final View getIconView() {
        return a("3003");
    }

    public final View getImageView() {
        return a("3008");
    }

    public final vsk getMediaView() {
        View viewA = a("3010");
        if (viewA instanceof vsk) {
            return (vsk) viewA;
        }
        if (viewA == null) {
            return null;
        }
        zvz.R("View is not an instance of MediaView");
        return null;
    }

    public final View getPriceView() {
        return a("3007");
    }

    public final View getStarRatingView() {
        return a("3009");
    }

    public final View getStoreView() {
        return a("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        qd40 qd40Var = this.c;
        if (qd40Var == null) {
            return;
        }
        try {
            qd40Var.W2(new ngn(view), i);
        } catch (RemoteException e) {
            zvz.U("Unable to call onVisibilityChanged on delegate", e);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        addView(this.b);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.b == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(zn znVar) {
        b(znVar, "3011");
    }

    public final void setAdvertiserView(View view) {
        b(view, "3005");
    }

    public final void setBodyView(View view) {
        b(view, "3004");
    }

    public final void setCallToActionView(View view) {
        b(view, "3002");
    }

    public final void setClickConfirmingView(View view) {
        qd40 qd40Var = this.c;
        if (qd40Var == null) {
            return;
        }
        try {
            qd40Var.L0(new ngn(view));
        } catch (RemoteException e) {
            zvz.U("Unable to call setClickConfirmingView on delegate", e);
        }
    }

    public final void setHeadlineView(View view) {
        b(view, "3001");
    }

    public final void setIconView(View view) {
        b(view, "3003");
    }

    public final void setImageView(View view) {
        b(view, "3008");
    }

    public final void setMediaView(vsk vskVar) {
        qd40 qd40Var;
        b(vskVar, "3010");
        if (vskVar == null) {
            return;
        }
        j3h j3hVar = new j3h((Object) this, (byte) 29);
        synchronized (vskVar) {
            vskVar.e = j3hVar;
            if (vskVar.b && (qd40Var = this.c) != null) {
                try {
                    qd40Var.u0(null);
                } catch (RemoteException e) {
                    zvz.U("Unable to call setMediaContent on delegate", e);
                }
            }
        }
        sk40 sk40Var = new sk40(this);
        synchronized (vskVar) {
            vskVar.f = sk40Var;
            if (vskVar.d) {
                ImageView.ScaleType scaleType = vskVar.c;
                qd40 qd40Var2 = this.c;
                if (qd40Var2 != null && scaleType != null) {
                    try {
                        qd40Var2.w0(new ngn(scaleType));
                    } catch (RemoteException e2) {
                        zvz.U("Unable to call setMediaViewImageScaleType on delegate", e2);
                    }
                }
            }
        }
    }

    public void setNativeAd(NativeAd nativeAd) {
        qd40 qd40Var = this.c;
        if (qd40Var == null) {
            return;
        }
        try {
            qd40Var.Z1(nativeAd.d());
        } catch (RemoteException e) {
            zvz.U("Unable to call setNativeAd on delegate", e);
        }
    }

    public final void setPriceView(View view) {
        b(view, "3007");
    }

    public final void setStarRatingView(View view) {
        b(view, "3009");
    }

    public final void setStoreView(View view) {
        b(view, "3006");
    }
}
