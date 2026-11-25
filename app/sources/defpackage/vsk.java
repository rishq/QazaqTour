package defpackage;

import android.os.RemoteException;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vsk extends FrameLayout {
    public boolean b;
    public ImageView.ScaleType c;
    public boolean d;
    public j3h e;
    public sk40 f;

    public xpk getMediaContent() {
        return null;
    }

    public void setImageScaleType(ImageView.ScaleType scaleType) {
        qd40 qd40Var;
        this.d = true;
        this.c = scaleType;
        sk40 sk40Var = this.f;
        if (sk40Var == null || (qd40Var = ((lll) sk40Var.b).c) == null || scaleType == null) {
            return;
        }
        try {
            qd40Var.w0(new ngn(scaleType));
        } catch (RemoteException e) {
            zvz.U("Unable to call setMediaViewImageScaleType on delegate", e);
        }
    }

    public void setMediaContent(xpk xpkVar) {
        boolean zS;
        qd40 qd40Var;
        this.b = true;
        j3h j3hVar = this.e;
        if (j3hVar != null && (qd40Var = ((lll) j3hVar.c).c) != null) {
            try {
                qd40Var.u0(null);
            } catch (RemoteException e) {
                zvz.U("Unable to call setMediaContent on delegate", e);
            }
        }
        if (xpkVar == null) {
            return;
        }
        try {
            vd40 vd40VarB = xpkVar.b();
            if (vd40VarB != null) {
                if (!xpkVar.h()) {
                    if (xpkVar.g()) {
                        zS = vd40VarB.S(new ngn(this));
                    }
                    removeAllViews();
                }
                zS = vd40VarB.c0(new ngn(this));
                if (zS) {
                    return;
                }
                removeAllViews();
            }
        } catch (RemoteException e2) {
            removeAllViews();
            zvz.U("", e2);
        }
    }
}
