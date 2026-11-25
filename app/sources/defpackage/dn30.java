package defpackage;

import android.location.Location;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dn30 extends Binder implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dn30(String str, byte b) {
        this(str);
        this.b = b;
        switch (b) {
            case 1:
                attachInterface(this, str);
                break;
            case 2:
                attachInterface(this, str);
                break;
            case 3:
                attachInterface(this, str);
                break;
            case 4:
                attachInterface(this, str);
                break;
            default:
                break;
        }
    }

    public boolean C2(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean E1(int i, Parcel parcel, Parcel parcel2);

    public abstract boolean U2(int i, Parcel parcel, Parcel parcel2);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.b;
        return this;
    }

    public boolean d2(int i, Parcel parcel) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            ((ig50) this).E3();
            return true;
        }
        Location location = (Location) rq40.a(parcel, Location.CREATOR);
        rq40.c(parcel);
        ((ig50) this).n3(location);
        return true;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.b) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return E1(i, parcel, parcel2);
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return U2(i, parcel, parcel2);
            case 2:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return C2(i, parcel, parcel2);
            case 3:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d2(i, parcel);
            default:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return C2(i, parcel, parcel2);
        }
    }

    public dn30(String str) {
        attachInterface(this, str);
    }
}
