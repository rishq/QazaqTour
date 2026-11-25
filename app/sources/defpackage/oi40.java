package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oi40 extends l540 implements ui40 {
    public oi40() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static ui40 b4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof ui40 ? (ui40) iInterfaceQueryLocalInterface : new ti40(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator", (byte) 3);
    }

    @Override // defpackage.ui40
    public final boolean G(String str) {
        try {
            return yp.class.isAssignableFrom(Class.forName(str, false, oi40.class.getClassLoader()));
        } catch (Throwable unused) {
            zvz.W("Could not load custom event implementation class as Adapter: " + str + ", assuming old custom event implementation.");
            return false;
        }
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i == 1) {
            String string = parcel.readString();
            m540.b(parcel);
            wi40 wi40VarZ = z(string);
            parcel2.writeNoException();
            m540.e(parcel2, wi40VarZ);
            return true;
        }
        if (i == 2) {
            String string2 = parcel.readString();
            m540.b(parcel);
            boolean zB0 = b0(string2);
            parcel2.writeNoException();
            parcel2.writeInt(zB0 ? 1 : 0);
            return true;
        }
        if (i == 3) {
            String string3 = parcel.readString();
            m540.b(parcel);
            ck40 ck40VarT = t(string3);
            parcel2.writeNoException();
            m540.e(parcel2, ck40VarT);
            return true;
        }
        if (i != 4) {
            return false;
        }
        String string4 = parcel.readString();
        m540.b(parcel);
        boolean zG = G(string4);
        parcel2.writeNoException();
        parcel2.writeInt(zG ? 1 : 0);
        return true;
    }

    @Override // defpackage.ui40
    public final boolean b0(String str) {
        try {
            return u47.class.isAssignableFrom(Class.forName(str, false, oi40.class.getClassLoader()));
        } catch (Throwable unused) {
            zvz.W("Could not load custom event implementation class: " + str + ", trying Adapter implementation class.");
            return false;
        }
    }

    @Override // defpackage.ui40
    public final ck40 t(String str) throws RemoteException {
        try {
            return new fk40((RtbAdapter) Class.forName(str, false, eg4.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
        } catch (Throwable unused) {
            k530.k();
            return null;
        }
    }

    @Override // defpackage.ui40
    public final wi40 z(String str) throws RemoteException {
        try {
            try {
                Class<?> cls = Class.forName(str, false, oi40.class.getClassLoader());
                if (btk.class.isAssignableFrom(cls)) {
                    return new lj40((btk) cls.getDeclaredConstructor(null).newInstance(null));
                }
                if (yp.class.isAssignableFrom(cls)) {
                    return new lj40((yp) cls.getDeclaredConstructor(null).newInstance(null));
                }
                zvz.W("Could not instantiate mediation adapter: " + str + " (not a valid adapter).");
                throw new RemoteException();
            } catch (Throwable th) {
                zvz.X("Could not instantiate mediation adapter: " + str + ". ", th);
                k530.k();
                return null;
            }
        } catch (Throwable unused) {
            zvz.R("Reflection failed, retrying using direct instantiation");
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                return new lj40(new AdMobAdapter());
            }
            if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                return new lj40(new CustomEventAdapter());
            }
            k530.k();
            return null;
        }
    }
}
