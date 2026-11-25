package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.health.platform.client.error.ErrorStatus;
import androidx.health.platform.client.permission.Permission;
import androidx.health.platform.client.response.InsertDataResponse;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a0d extends Binder implements IInterface {
    public final /* synthetic */ byte b;
    public final ouv c;

    public a0d(ouv ouvVar, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                attachInterface(this, "androidx.health.platform.client.service.IInsertDataCallback");
                this.c = ouvVar;
                break;
            default:
                attachInterface(this, "androidx.health.platform.client.service.IFilterGrantedPermissionsCallback");
                this.c = ouvVar;
                break;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.b;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        byte b = this.b;
        ouv ouvVar = this.c;
        switch (b) {
            case 0:
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface("androidx.health.platform.client.service.IFilterGrantedPermissionsCallback");
                }
                if (i == 1598968902) {
                    parcel2.writeString("androidx.health.platform.client.service.IFilterGrantedPermissionsCallback");
                    return true;
                }
                if (i != 1) {
                    if (i != 2) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    ErrorStatus errorStatus = (ErrorStatus) (parcel.readInt() != 0 ? ErrorStatus.CREATOR.createFromParcel(parcel) : null);
                    errorStatus.getClass();
                    ouvVar.j(iua.a(errorStatus));
                    return true;
                }
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Permission.CREATOR);
                arrayListCreateTypedArrayList.getClass();
                ArrayList arrayList = new ArrayList(jz4.q(10, arrayListCreateTypedArrayList));
                Iterator it = arrayListCreateTypedArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Permission) it.next()).c);
                }
                ouvVar.m(CollectionsKt.Q0(arrayList));
                return true;
            default:
                if (i >= 1 && i <= 16777215) {
                    parcel.enforceInterface("androidx.health.platform.client.service.IInsertDataCallback");
                }
                if (i == 1598968902) {
                    parcel2.writeString("androidx.health.platform.client.service.IInsertDataCallback");
                    return true;
                }
                if (i == 1) {
                    InsertDataResponse insertDataResponse = (InsertDataResponse) (parcel.readInt() != 0 ? InsertDataResponse.CREATOR.createFromParcel(parcel) : null);
                    insertDataResponse.getClass();
                    ouvVar.m(insertDataResponse.c);
                    return true;
                }
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                ErrorStatus errorStatus2 = (ErrorStatus) (parcel.readInt() != 0 ? ErrorStatus.CREATOR.createFromParcel(parcel) : null);
                errorStatus2.getClass();
                ouvVar.j(iua.a(errorStatus2));
                return true;
        }
    }
}
