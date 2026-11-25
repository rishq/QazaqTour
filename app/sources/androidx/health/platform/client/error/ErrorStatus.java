package androidx.health.platform.client.error;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.platform.client.impl.data.ProtoParcelable;
import androidx.health.platform.client.proto.k;
import defpackage.ca6;
import defpackage.doj;
import defpackage.fbu;
import defpackage.k530;
import defpackage.myh;
import defpackage.o4w;
import defpackage.v2y;
import defpackage.vxr;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/health/platform/client/error/ErrorStatus;", "Landroidx/health/platform/client/impl/data/ProtoParcelable;", "Landroidx/health/platform/client/proto/k;", "doj", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ErrorStatus extends ProtoParcelable<k> {
    public static final Parcelable.Creator<ErrorStatus> CREATOR = new a();
    public final int c;
    public final String d;
    public final v2y e = myh.b(new ca6(this, (byte) 9));

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/health/platform/client/error/ErrorStatus$a", "Landroid/os/Parcelable$Creator;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<ErrorStatus> {
        /* JADX WARN: Type inference failed for: r2v8, types: [androidx.health.platform.client.error.ErrorStatus, androidx.health.platform.client.impl.data.ProtoParcelable] */
        @Override // android.os.Parcelable.Creator
        public final ErrorStatus createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            if (i != 0) {
                int i2 = 1;
                if (i == 1) {
                    return (ProtoParcelable) o4w.a.a(parcel, new vxr(i2, (byte) 22));
                }
                k530.l(fbu.f(i, "Unknown storage: "));
                return null;
            }
            byte[] bArrCreateByteArray = parcel.createByteArray();
            if (bArrCreateByteArray == null) {
                return null;
            }
            k kVarT = k.t(bArrCreateByteArray);
            Parcelable.Creator<ErrorStatus> creator = ErrorStatus.CREATOR;
            return doj.z(kVarT.p(), kVarT.r() ? kVarT.q() : null);
        }

        @Override // android.os.Parcelable.Creator
        public final ErrorStatus[] newArray(int i) {
            return new ErrorStatus[i];
        }
    }

    public ErrorStatus(int i, String str) {
        this.c = i;
        this.d = str;
    }

    @Override // androidx.health.platform.client.impl.data.ProtoParcelable
    public final androidx.health.platform.client.proto.a a() {
        Object value = this.e.getValue();
        value.getClass();
        return (k) value;
    }
}
