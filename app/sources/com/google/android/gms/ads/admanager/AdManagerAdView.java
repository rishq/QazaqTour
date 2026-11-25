package com.google.android.gms.ads.admanager;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import com.google.android.gms.ads.internal.client.zzfx;
import defpackage.a6e;
import defpackage.ac40;
import defpackage.ai20;
import defpackage.cn1;
import defpackage.dn1;
import defpackage.i23;
import defpackage.ivf;
import defpackage.k530;
import defpackage.mo40;
import defpackage.oo;
import defpackage.qb40;
import defpackage.wo;
import defpackage.xa40;
import defpackage.xg20;
import defpackage.z740;
import defpackage.zvz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class AdManagerAdView extends i23 {
    public static final /* synthetic */ int c = 0;

    public AdManagerAdView(Context context) {
        super(context);
        cn1.y(context, "Context cannot be null");
    }

    public final void b(oo ooVar) {
        cn1.t("#008 Must be called on the main UI thread.");
        xa40.a(getContext());
        if (((Boolean) ac40.d.e()).booleanValue()) {
            if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                z740.b.execute(new a6e(this, ooVar, (byte) 18));
                return;
            }
        }
        this.b.p(ooVar.a);
    }

    public wo[] getAdSizes() {
        return (wo[]) this.b.j;
    }

    public dn1 getAppEventListener() {
        return (dn1) this.b.k;
    }

    public xg20 getVideoController() {
        return (xg20) this.b.f;
    }

    public ai20 getVideoOptions() {
        return (ai20) this.b.m;
    }

    public void setAdSizes(wo... woVarArr) {
        if (woVarArr == null || woVarArr.length <= 0) {
            k530.l("The supported ad sizes must contain at least one valid ad size.");
        } else {
            this.b.r(woVarArr);
        }
    }

    public void setAppEventListener(dn1 dn1Var) {
        this.b.s(dn1Var);
    }

    public void setManualImpressionsEnabled(boolean z) {
        ivf ivfVar = this.b;
        ivfVar.c = z;
        try {
            mo40 mo40Var = (mo40) ivfVar.l;
            if (mo40Var != null) {
                mo40Var.W3(z);
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public void setVideoOptions(ai20 ai20Var) {
        ivf ivfVar = this.b;
        ivfVar.m = ai20Var;
        try {
            mo40 mo40Var = (mo40) ivfVar.l;
            if (mo40Var != null) {
                mo40Var.p2(ai20Var == null ? null : new zzfx(ai20Var));
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public AdManagerAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        cn1.y(context, "Context cannot be null");
    }
}
