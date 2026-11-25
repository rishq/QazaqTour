package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sq30 extends x470 {
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sq30(n1f n1fVar, byte b) {
        super(n1fVar);
        this.l = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ ict b(Status status) {
        switch (this.l) {
            case 0:
                return new vv30(status, null);
            case 1:
                return new bg60(status, new ArrayList());
            default:
                return new lw30(status, null);
        }
    }

    @Override // defpackage.n33
    public final void h(mh1 mh1Var) {
        switch (this.l) {
            case 0:
                tz50 tz50Var = (tz50) ((jq60) mh1Var).getService();
                qo60 qo60Var = new qo60(this, (byte) 1);
                Parcel parcelE1 = tz50Var.E1();
                int i = vq40.a;
                parcelE1.writeStrongBinder(qo60Var);
                parcelE1.writeInt(1);
                tz50Var.i1(43, parcelE1);
                break;
            case 1:
                tz50 tz50Var2 = (tz50) ((jq60) mh1Var).getService();
                qo60 qo60Var2 = new qo60(this, (byte) 4);
                Parcel parcelE2 = tz50Var2.E1();
                int i2 = vq40.a;
                parcelE2.writeStrongBinder(qo60Var2);
                tz50Var2.i1(15, parcelE2);
                break;
            default:
                tz50 tz50Var3 = (tz50) ((jq60) mh1Var).getService();
                qo60 qo60Var3 = new qo60(this, (byte) 2);
                Parcel parcelE3 = tz50Var3.E1();
                int i3 = vq40.a;
                parcelE3.writeStrongBinder(qo60Var3);
                parcelE3.writeString("wear");
                parcelE3.writeInt(1);
                tz50Var3.i1(42, parcelE3);
                break;
        }
    }
}
