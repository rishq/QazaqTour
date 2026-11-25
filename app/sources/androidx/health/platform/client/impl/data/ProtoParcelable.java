package androidx.health.platform.client.impl.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.system.ErrnoException;
import androidx.health.platform.client.proto.a;
import defpackage.dni;
import defpackage.myh;
import defpackage.o4w;
import defpackage.v2y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/health/platform/client/impl/data/ProtoParcelable;", "Landroidx/health/platform/client/proto/a;", "T", "Landroid/os/Parcelable;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ProtoParcelable<T extends a> implements Parcelable {
    public final v2y b = myh.b(new dni(this, (byte) 27));

    public abstract a a();

    @Override // android.os.Parcelable
    public final int describeContents() {
        Object value = this.b.getValue();
        value.getClass();
        return (((byte[]) value).length <= 16384 ? 1 : 0) ^ 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        return Intrinsics.f(a(), ((ProtoParcelable) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) throws ErrnoException {
        parcel.getClass();
        v2y v2yVar = this.b;
        Object value = v2yVar.getValue();
        value.getClass();
        if (((byte[]) value).length <= 16384) {
            parcel.writeInt(0);
            Object value2 = v2yVar.getValue();
            value2.getClass();
            parcel.writeByteArray((byte[]) value2);
            return;
        }
        parcel.writeInt(1);
        Object value3 = v2yVar.getValue();
        value3.getClass();
        o4w.a.b("ProtoParcelable", (byte[]) value3, parcel, i);
    }
}
