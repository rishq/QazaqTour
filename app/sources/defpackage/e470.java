package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.blockstore.RetrieveBytesResponse;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e470 extends ri30 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ hey d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e470(hey heyVar, byte b) {
        super("com.google.android.gms.auth.blockstore.internal.IStoreBytesCallback", (byte) 2);
        this.c = b;
        switch (b) {
            case 1:
                this.d = heyVar;
                super("com.google.android.gms.auth.blockstore.internal.IRetrieveBytesCallback", (byte) 2);
                break;
            case 2:
                this.d = heyVar;
                super("com.google.android.gms.auth.blockstore.internal.IDeleteBytesCallback", (byte) 2);
                break;
            default:
                this.d = heyVar;
                break;
        }
    }

    @Override // defpackage.ri30
    public final boolean g0(int i, Parcel parcel) {
        byte b = this.c;
        hey heyVar = this.d;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) oq40.a(parcel, Status.CREATOR);
                int i2 = parcel.readInt();
                ri30.l0(parcel);
                e78.R(status, Integer.valueOf(i2), heyVar);
                return true;
            case 1:
                if (i == 1) {
                    parcel.createByteArray();
                    ri30.l0(parcel);
                    lr6.p();
                } else if (i == 2) {
                    Status status2 = (Status) oq40.a(parcel, Status.CREATOR);
                    RetrieveBytesResponse retrieveBytesResponse = (RetrieveBytesResponse) oq40.a(parcel, RetrieveBytesResponse.CREATOR);
                    ri30.l0(parcel);
                    e78.R(status2, retrieveBytesResponse, this.d);
                    return true;
                }
                return false;
            default:
                if (i != 1) {
                    return false;
                }
                Status status3 = (Status) oq40.a(parcel, Status.CREATOR);
                boolean z = parcel.readInt() != 0;
                ri30.l0(parcel);
                e78.R(status3, Boolean.valueOf(z), heyVar);
                return true;
        }
    }
}
