package androidx.health.platform.client.request;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.platform.client.impl.data.ProtoParcelable;
import androidx.health.platform.client.proto.q;
import defpackage.dcs;
import defpackage.fbu;
import defpackage.k530;
import defpackage.myh;
import defpackage.o4w;
import defpackage.v2y;
import defpackage.vxr;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/health/platform/client/request/RequestContext;", "Landroidx/health/platform/client/impl/data/ProtoParcelable;", "Landroidx/health/platform/client/proto/q;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RequestContext extends ProtoParcelable<q> {
    public static final Parcelable.Creator<RequestContext> CREATOR = new a();
    public final String c;
    public final int d;
    public final String e;
    public final boolean f;
    public final v2y g;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"androidx/health/platform/client/request/RequestContext$a", "Landroid/os/Parcelable$Creator;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<RequestContext> {
        /* JADX WARN: Type inference failed for: r3v8, types: [androidx.health.platform.client.impl.data.ProtoParcelable, androidx.health.platform.client.request.RequestContext] */
        @Override // android.os.Parcelable.Creator
        public final RequestContext createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            if (i != 0) {
                if (i == 1) {
                    return (ProtoParcelable) o4w.a.a(parcel, new vxr(1, (byte) 27));
                }
                k530.l(fbu.f(i, "Unknown storage: "));
                return null;
            }
            byte[] bArrCreateByteArray = parcel.createByteArray();
            if (bArrCreateByteArray == null) {
                return null;
            }
            q qVarU = q.u(bArrCreateByteArray);
            String strP = qVarU.p();
            strP.getClass();
            return new RequestContext(strP, qVarU.s(), qVarU.r(), qVarU.q());
        }

        @Override // android.os.Parcelable.Creator
        public final RequestContext[] newArray(int i) {
            return new RequestContext[i];
        }
    }

    public RequestContext(String str, int i, String str2, boolean z) {
        str.getClass();
        this.c = str;
        this.d = i;
        this.e = str2;
        this.f = z;
        this.g = myh.b(new dcs(this, (byte) 7));
    }

    @Override // androidx.health.platform.client.impl.data.ProtoParcelable
    public final androidx.health.platform.client.proto.a a() {
        Object value = this.g.getValue();
        value.getClass();
        return (q) value;
    }
}
