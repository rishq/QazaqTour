package defpackage;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dw7 extends Binder implements j6g {
    public final Handler b;
    public final /* synthetic */ xv7 c;

    public dw7(xv7 xv7Var) {
        this.c = xv7Var;
        attachInterface(this, j6g.s0);
        this.b = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = j6g.s0;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        byte b = 3;
        boolean z = false;
        Handler handler = this.b;
        xv7 xv7Var = this.c;
        switch (i) {
            case 2:
                int i3 = parcel.readInt();
                Bundle bundle = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new hm1((Object) this, i3, (Object) bundle, (byte) 2));
                    return true;
                }
                return true;
            case 3:
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new aw7(this, string, bundle2, (byte) 0));
                    return true;
                }
                return true;
            case 4:
                Bundle bundle3 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new b6e(this, bundle3, z, b));
                }
                parcel2.writeNoException();
                return true;
            case 5:
                String string2 = parcel.readString();
                Bundle bundle4 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new aw7(this, string2, bundle4, (byte) 1));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                int i4 = parcel.readInt();
                Uri uri = (Uri) sm30.A(parcel, Uri.CREATOR);
                boolean z2 = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new bw7(this, i4, uri, z2, bundle5));
                    return true;
                }
                return true;
            case 7:
                Bundle bundleB = xv7Var == null ? null : xv7Var.b((Bundle) sm30.A(parcel, Bundle.CREATOR), parcel.readString());
                parcel2.writeNoException();
                if (bundleB == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundleB.writeToParcel(parcel2, 1);
                return true;
            case 8:
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                Bundle bundle6 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new cw7(this, i5, i6, bundle6));
                    return true;
                }
                return true;
            case 9:
                Bundle bundle7 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new zv7(this, bundle7, (byte) 1));
                    return true;
                }
                return true;
            case 10:
                int i7 = parcel.readInt();
                int i8 = parcel.readInt();
                int i9 = parcel.readInt();
                int i10 = parcel.readInt();
                int i11 = parcel.readInt();
                Bundle bundle8 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new zv7(this, i7, i8, i9, i10, i11, bundle8));
                    return true;
                }
                return true;
            case 11:
                Bundle bundle9 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new zv7(this, bundle9, (byte) 3));
                    return true;
                }
                return true;
            case 12:
                Bundle bundle10 = (Bundle) sm30.A(parcel, Bundle.CREATOR);
                if (xv7Var != null) {
                    handler.post(new zv7(this, bundle10, (byte) 0));
                    return true;
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
