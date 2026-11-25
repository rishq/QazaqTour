package androidx.health.platform.client.permission;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.platform.client.impl.data.ProtoParcelable;
import androidx.health.platform.client.proto.p;
import defpackage.fbu;
import defpackage.k530;
import defpackage.o4w;
import defpackage.vxr;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/health/platform/client/permission/Permission;", "Landroidx/health/platform/client/impl/data/ProtoParcelable;", "Landroidx/health/platform/client/proto/p;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Permission extends ProtoParcelable<p> {
    public static final Parcelable.Creator<Permission> CREATOR = new a();
    public final p c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/health/platform/client/permission/Permission$a", "Landroid/os/Parcelable$Creator;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<Permission> {
        /* JADX WARN: Type inference failed for: r2v7, types: [androidx.health.platform.client.impl.data.ProtoParcelable, androidx.health.platform.client.permission.Permission] */
        @Override // android.os.Parcelable.Creator
        public final Permission createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            if (i == 0) {
                byte[] bArrCreateByteArray = parcel.createByteArray();
                if (bArrCreateByteArray == null) {
                    return null;
                }
                return new Permission(p.r(bArrCreateByteArray));
            }
            if (i == 1) {
                return (ProtoParcelable) o4w.a.a(parcel, new vxr(1, (byte) 26));
            }
            k530.l(fbu.f(i, "Unknown storage: "));
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final Permission[] newArray(int i) {
            return new Permission[i];
        }
    }

    public Permission(p pVar) {
        pVar.getClass();
        this.c = pVar;
    }

    @Override // androidx.health.platform.client.impl.data.ProtoParcelable
    public final androidx.health.platform.client.proto.a a() {
        return this.c;
    }
}
