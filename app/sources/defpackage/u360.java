package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u360 extends x470 {
    public final /* synthetic */ String l;
    public final /* synthetic */ String m;
    public final /* synthetic */ byte[] n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u360(n1f n1fVar, String str, String str2, byte[] bArr) {
        super(n1fVar);
        this.l = str;
        this.m = str2;
        this.n = bArr;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ict b(Status status) {
        return new t660(status, -1);
    }

    @Override // defpackage.n33
    public final void h(mh1 mh1Var) {
        tz50 tz50Var = (tz50) ((jq60) mh1Var).getService();
        qo60 qo60Var = new qo60(this, (byte) 5);
        Parcel parcelE1 = tz50Var.E1();
        int i = vq40.a;
        parcelE1.writeStrongBinder(qo60Var);
        parcelE1.writeString(this.l);
        parcelE1.writeString(this.m);
        parcelE1.writeByteArray(this.n);
        tz50Var.i1(12, parcelE1);
    }
}
