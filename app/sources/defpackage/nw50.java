package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzfms;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nw50 {
    public final pw50 a;
    public final boolean b = true;

    public nw50(pw50 pw50Var) {
        this.a = pw50Var;
    }

    public static nw50 a(Context context, String str) {
        pw50 ow50Var;
        try {
            try {
                try {
                    IBinder iBinderB = nx9.c(context, nx9.b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderB == null) {
                        ow50Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        ow50Var = iInterfaceQueryLocalInterface instanceof pw50 ? (pw50) iInterfaceQueryLocalInterface : new ow50(iBinderB, "com.google.android.gms.gass.internal.clearcut.IGassClearcut", (byte) 3);
                    }
                    ow50Var.z1(new ngn(context), str);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new nw50(ow50Var);
                } catch (Exception e) {
                    throw new zzfms(e);
                }
            } catch (RemoteException | zzfms | NullPointerException | SecurityException unused) {
                Log.d("GASS", "Cannot dynamite load clearcut");
                return new nw50(new qw50());
            }
        } catch (Exception e2) {
            throw new zzfms(e2);
        }
    }
}
