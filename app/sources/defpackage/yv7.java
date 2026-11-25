package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yv7 extends fw7 {
    public final /* synthetic */ byte c = 0;
    public final Object d;

    public yv7(hb40 hb40Var) {
        this.d = new WeakReference(hb40Var);
    }

    @Override // defpackage.fw7
    public final void a(ComponentName componentName, ew7 ew7Var) {
        gw7 gw7VarC;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                try {
                    ((k6g) ew7Var.a).C2();
                    break;
                } catch (RemoteException unused) {
                }
                ((Context) obj).unbindService(this);
                break;
            default:
                hb40 hb40Var = (hb40) ((WeakReference) obj).get();
                if (hb40Var != null) {
                    hb40Var.b = ew7Var;
                    try {
                        ((k6g) ew7Var.a).C2();
                        break;
                    } catch (RemoteException unused2) {
                    }
                    xd50 xd50Var = hb40Var.d;
                    if (xd50Var != null) {
                        Context context = (Context) xd50Var.d;
                        hb40 hb40Var2 = (hb40) xd50Var.c;
                        ew7 ew7Var2 = hb40Var2.b;
                        if (ew7Var2 == null) {
                            hb40Var2.a = null;
                            gw7VarC = null;
                        } else {
                            gw7VarC = hb40Var2.a;
                            if (gw7VarC == null) {
                                gw7VarC = ew7Var2.c(null);
                                hb40Var2.a = gw7VarC;
                            }
                        }
                        lng lngVarA = new o0n(gw7VarC).a();
                        ((Intent) lngVarA.c).setPackage(bv50.a(context));
                        lngVarA.w(context, (Uri) xd50Var.e);
                        Activity activity = (Activity) context;
                        yv7 yv7Var = hb40Var2.c;
                        if (yv7Var != null) {
                            activity.unbindService(yv7Var);
                            hb40Var2.b = null;
                            hb40Var2.a = null;
                            hb40Var2.c = null;
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.c) {
            case 0:
                break;
            default:
                hb40 hb40Var = (hb40) ((WeakReference) this.d).get();
                if (hb40Var != null) {
                    hb40Var.b = null;
                    hb40Var.a = null;
                }
                break;
        }
    }

    public yv7(Context context) {
        this.d = context;
    }

    private final void b(ComponentName componentName) {
    }
}
