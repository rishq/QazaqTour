package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d840 {
    public static final my40 a;

    static {
        my40 nx40Var = null;
        try {
            Object objNewInstance = n640.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                nx40Var = iInterfaceQueryLocalInterface instanceof my40 ? (my40) iInterfaceQueryLocalInterface : new nx40(iBinder, "com.google.android.gms.ads.internal.client.IClientApi", (byte) 3);
            } else {
                zvz.W("ClientApi class is not an instance of IBinder.");
            }
        } catch (Exception unused) {
            zvz.W("Failed to instantiate ClientApi class.");
        }
        a = nx40Var;
    }

    public /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    public abstract Object b(my40 my40Var);

    public abstract Object c();

    public final Object d(Context context, boolean z) {
        boolean z2;
        Object objC;
        Object objB;
        if (!z) {
            sp50 sp50Var = ua40.f.a;
            if (a.getInstance().isGooglePlayServicesAvailable(context, 12451000) != 0) {
                zvz.R("Google Play Services is not available.");
                z = true;
            }
        }
        boolean z3 = false;
        boolean z4 = !(nx9.a(context, ModuleDescriptor.MODULE_ID) <= nx9.d(context, ModuleDescriptor.MODULE_ID, false));
        xa40.a(context);
        if (((Boolean) yb40.a.e()).booleanValue()) {
            z2 = false;
        } else if (((Boolean) yb40.b.e()).booleanValue()) {
            z2 = true;
            z3 = true;
        } else {
            z3 = z | z4;
            z2 = false;
        }
        my40 my40Var = a;
        Object objB2 = null;
        if (z3) {
            if (my40Var != null) {
                try {
                    objB = b(my40Var);
                } catch (RemoteException e) {
                    zvz.X("Cannot invoke local loader using ClientApi class.", e);
                    objB = null;
                }
                if (objB == null && !z2) {
                    try {
                        objB2 = c();
                    } catch (RemoteException e2) {
                        zvz.X("Cannot invoke remote loader.", e2);
                    }
                    objB = objB2;
                }
            } else {
                zvz.W("ClientApi class cannot be loaded.");
            }
            objB = null;
            if (objB == null) {
                objB2 = c();
                objB = objB2;
            }
        } else {
            try {
                objC = c();
            } catch (RemoteException e3) {
                zvz.X("Cannot invoke remote loader.", e3);
                objC = null;
            }
            if (objC == null) {
                int iIntValue = ((Long) lc40.a.e()).intValue();
                ua40 ua40Var = ua40.f;
                if (ua40Var.e.nextInt(iIntValue) == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", "dynamite_load");
                    bundle.putInt("is_missing", 1);
                    sp50 sp50Var2 = ua40Var.a;
                    String str = ua40Var.d.b;
                    sp50Var2.getClass();
                    sp50.m(context, str, bundle, new dbu(sp50Var2, (byte) 17));
                }
            }
            if (objC == null) {
                if (my40Var != null) {
                    try {
                        objB2 = b(my40Var);
                    } catch (RemoteException e4) {
                        zvz.X("Cannot invoke local loader using ClientApi class.", e4);
                    }
                } else {
                    zvz.W("ClientApi class cannot be loaded.");
                }
                objB = objB2;
            } else {
                objB = objC;
            }
        }
        return objB == null ? a() : objB;
    }
}
