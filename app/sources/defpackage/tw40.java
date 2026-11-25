package defpackage;

import android.content.Context;
import com.google.android.gms.internal.ads.zzfaw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tw40 implements l150 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ tw40(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.l150
    public final void C(Context context) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                wi40 wi40Var = ((oq50) obj).a;
                try {
                    try {
                        wi40Var.K();
                        if (context != null) {
                            try {
                                wi40Var.C3(new ngn(context));
                                return;
                            } catch (Throwable th) {
                                throw new zzfaw(th);
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        throw new zzfaw(th2);
                    }
                } catch (zzfaw e) {
                    zvz.X("Cannot invoke onResume for the mediation adapter.", e);
                    return;
                }
            default:
                gt40 gt40Var = (gt40) obj;
                if (gt40Var != null) {
                    gt40Var.onResume();
                    return;
                }
                return;
        }
    }

    @Override // defpackage.l150
    public final void s(Context context) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        ((oq50) obj).a.B();
                    } catch (Throwable th) {
                        throw new zzfaw(th);
                    }
                } catch (zzfaw e) {
                    zvz.X("Cannot invoke onDestroy for the mediation adapter.", e);
                    return;
                }
                break;
            default:
                gt40 gt40Var = (gt40) obj;
                if (gt40Var != null) {
                    gt40Var.destroy();
                }
                break;
        }
    }

    @Override // defpackage.l150
    public final void t(Context context) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                try {
                    try {
                        ((oq50) obj).a.v2();
                    } catch (Throwable th) {
                        throw new zzfaw(th);
                    }
                } catch (zzfaw e) {
                    zvz.X("Cannot invoke onPause for the mediation adapter.", e);
                    return;
                }
                break;
            default:
                gt40 gt40Var = (gt40) obj;
                if (gt40Var != null) {
                    gt40Var.onPause();
                }
                break;
        }
    }
}
