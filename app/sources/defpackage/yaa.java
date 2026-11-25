package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yaa {
    public final ArrayList a = new ArrayList();

    public yaa(dd40 dd40Var) {
        hd40 gd40Var;
        try {
            dd40Var.f();
        } catch (RemoteException e) {
            zvz.U("", e);
        }
        try {
            for (Object obj : dd40Var.h()) {
                if (obj instanceof IBinder) {
                    IBinder iBinder = (IBinder) obj;
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    gd40Var = iInterfaceQueryLocalInterface instanceof hd40 ? (hd40) iInterfaceQueryLocalInterface : new gd40(iBinder);
                } else {
                    gd40Var = null;
                }
                if (gd40Var != null) {
                    this.a.add(new id40(gd40Var));
                }
            }
        } catch (RemoteException e2) {
            zvz.U("", e2);
        }
    }

    public yaa() {
    }
}
