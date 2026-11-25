package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tlf extends Binder implements IInterface {
    public final Context b;
    public final Executor c;

    public tlf(Context context, ExecutorService executorService) {
        attachInterface(this, "androidx.health.platform.client.impl.sdkservice.IHealthDataSdkService");
        this.b = context;
        this.c = executorService;
    }

    public final void g0(String str) {
        String[] packagesForUid = this.b.getPackageManager().getPackagesForUid(Binder.getCallingUid());
        if (str == null || packagesForUid == null || Arrays.stream(packagesForUid).noneMatch(new ft5(str, (byte) 2))) {
            throw new SecurityException("Invalid package name!");
        }
        if (!"com.google.android.apps.healthdata".equals(str)) {
            throw new SecurityException("Not allowed!");
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.health.platform.client.impl.sdkservice.IHealthDataSdkService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.health.platform.client.impl.sdkservice.IHealthDataSdkService");
            return true;
        }
        Executor executor = this.c;
        n7g n7gVar = null;
        r6g r6gVar = null;
        s6g s6gVar = null;
        if (i == 1) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("androidx.health.platform.client.impl.sdkservice.ISetPermissionTokenCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof n7g)) {
                    n7gVar = new n7g();
                    n7gVar.b = strongBinder;
                } else {
                    n7gVar = (n7g) iInterfaceQueryLocalInterface;
                }
            }
            g0(string);
            executor.execute(new h1(this, string2, n7gVar, (byte) 20));
            return true;
        }
        byte b = 2;
        if (i == 2) {
            String string3 = parcel.readString();
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("androidx.health.platform.client.impl.sdkservice.IGetPermissionTokenCallback");
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof s6g)) {
                    s6gVar = new s6g();
                    s6gVar.b = strongBinder2;
                } else {
                    s6gVar = (s6g) iInterfaceQueryLocalInterface2;
                }
            }
            g0(string3);
            executor.execute(new om8(this, s6gVar, (byte) 22));
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        String string4 = parcel.readString();
        IBinder strongBinder3 = parcel.readStrongBinder();
        if (strongBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("androidx.health.platform.client.impl.sdkservice.IGetIsInForegroundCallback");
            if (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof r6g)) {
                r6gVar = new r6g();
                r6gVar.b = strongBinder3;
            } else {
                r6gVar = (r6g) iInterfaceQueryLocalInterface3;
            }
        }
        g0(string4);
        executor.execute(new vke(r6gVar, b));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
