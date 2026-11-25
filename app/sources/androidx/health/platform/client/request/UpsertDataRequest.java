package androidx.health.platform.client.request;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.platform.client.impl.data.ProtoParcelable;
import androidx.health.platform.client.proto.r;
import defpackage.fbu;
import defpackage.k530;
import defpackage.o4w;
import defpackage.u7t;
import defpackage.vxr;
import defpackage.zvg;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/health/platform/client/request/UpsertDataRequest;", "Landroidx/health/platform/client/impl/data/ProtoParcelable;", "Landroidx/health/platform/client/proto/r;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UpsertDataRequest extends ProtoParcelable<r> {
    public static final Parcelable.Creator<UpsertDataRequest> CREATOR = new a();
    public final List c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/health/platform/client/request/UpsertDataRequest$a", "Landroid/os/Parcelable$Creator;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<UpsertDataRequest> {
        /* JADX WARN: Type inference failed for: r2v8, types: [androidx.health.platform.client.impl.data.ProtoParcelable, androidx.health.platform.client.request.UpsertDataRequest] */
        @Override // android.os.Parcelable.Creator
        public final UpsertDataRequest createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            if (i != 0) {
                int i2 = 1;
                if (i == 1) {
                    return (ProtoParcelable) o4w.a.a(parcel, new vxr(i2, (byte) 28));
                }
                k530.l(fbu.f(i, "Unknown storage: "));
                return null;
            }
            byte[] bArrCreateByteArray = parcel.createByteArray();
            if (bArrCreateByteArray == null) {
                return null;
            }
            zvg zvgVarQ = r.s(bArrCreateByteArray).q();
            zvgVarQ.getClass();
            return new UpsertDataRequest(zvgVarQ);
        }

        @Override // android.os.Parcelable.Creator
        public final UpsertDataRequest[] newArray(int i) {
            return new UpsertDataRequest[i];
        }
    }

    public UpsertDataRequest(List list) {
        list.getClass();
        this.c = list;
    }

    @Override // androidx.health.platform.client.impl.data.ProtoParcelable
    public final androidx.health.platform.client.proto.a a() {
        u7t u7tVarR = r.r();
        List list = this.c;
        u7tVarR.c();
        ((r) u7tVarR.c).p(list);
        return (r) u7tVarR.b();
    }
}
