package defpackage;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.agesignals.AgeSignalsException;
import com.google.android.play.core.integrity.IntegrityServiceException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ri30 extends Binder implements IInterface {
    public final /* synthetic */ byte b;

    public ri30(String str, byte b) {
        this.b = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    public static void l0(Parcel parcel) {
        int i = oq40.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(fbu.f(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.b;
        return this;
    }

    public abstract boolean g0(int i, Parcel parcel);

    public abstract boolean i1(int i, Parcel parcel, Parcel parcel2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        lp60 lp60Var;
        boolean zOnTransact = false;
        byte b = 1;
        switch (this.b) {
            case 0:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                dh30 dh30Var = (dh30) this;
                if (i != 2) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                int i3 = kj30.a;
                Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
                int iDataAvail = parcel.dataAvail();
                if (iDataAvail > 0) {
                    throw new BadParcelableException(fbu.f(iDataAvail, "Parcel data not fully consumed, unread size: "));
                }
                ah30 ah30Var = dh30Var.e.d;
                hey heyVar = dh30Var.d;
                synchronized (ah30Var.f) {
                    ah30Var.e.remove(heyVar);
                    break;
                }
                ah30Var.a().post(new zg30(ah30Var, b));
                dh30Var.c.a("onRequestIntegrityToken", new Object[0]);
                dh30Var.e.c.getClass();
                int i4 = bundle.getInt("error");
                IntegrityServiceException integrityServiceException = i4 == 0 ? null : new IntegrityServiceException(null, i4);
                if (integrityServiceException != null) {
                    dh30Var.d.c(integrityServiceException);
                } else {
                    String string = bundle.getString("token");
                    if (string == null) {
                        dh30Var.d.c(new IntegrityServiceException(null, -100));
                    } else {
                        bundle.getLong("request.token.sid");
                        String str = dh30Var.e.b;
                        fbu.e(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat("IntegrityDialogWrapper");
                        dh30Var.d.d(new jh30(string));
                    }
                }
                return true;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return i1(i, parcel, parcel2);
            case 2:
                if (i > 16777215) {
                    zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (zOnTransact) {
                    return true;
                }
                return g0(i, parcel);
            default:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                op50 op50Var = (op50) this;
                x860 x860Var = op50Var.c;
                hey heyVar2 = op50Var.d;
                q560 q560Var = op50Var.e;
                if (i == 1) {
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    int i5 = uq40.a;
                    Bundle bundle2 = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator2.createFromParcel(parcel));
                    int iDataAvail2 = parcel.dataAvail();
                    if (iDataAvail2 > 0) {
                        throw new BadParcelableException(fbu.f(iDataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    q560Var.b.c(heyVar2);
                    x860Var.d("onCompleteCheckAgeSignals", new Object[0]);
                    if (bundle2.containsKey("user.status")) {
                        lp60Var = new lp60(bundle2.containsKey("user.status") ? Integer.valueOf(bundle2.getInt("user.status")) : null, bundle2.containsKey("age.range.lower") ? Integer.valueOf(bundle2.getInt("age.range.lower")) : null, bundle2.containsKey("age.range.upper") ? Integer.valueOf(bundle2.getInt("age.range.upper")) : null, bundle2.containsKey("most.recent.approval.date") ? new Date(bundle2.getLong("most.recent.approval.date")) : null, bundle2.containsKey("install.id") ? bundle2.getString("install.id") : null);
                    } else {
                        lp60Var = new lp60(null, null, null, null, null);
                    }
                    heyVar2.d(lp60Var);
                } else {
                    if (i != 3) {
                        return false;
                    }
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    int i6 = uq40.a;
                    Bundle bundle3 = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator3.createFromParcel(parcel) : null);
                    int iDataAvail3 = parcel.dataAvail();
                    if (iDataAvail3 > 0) {
                        throw new BadParcelableException(fbu.f(iDataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    q560Var.b.c(heyVar2);
                    int i7 = bundle3.getInt("error.code");
                    Object[] objArr = {Integer.valueOf(i7)};
                    x860Var.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", x860.f(x860Var.c, "onError(%d)", objArr));
                    }
                    heyVar2.c(new AgeSignalsException(i7));
                }
                return true;
        }
    }
}
