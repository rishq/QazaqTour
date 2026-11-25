package defpackage;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qz40 extends x470 {
    public final /* synthetic */ Uri l;
    public final /* synthetic */ boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public qz40(n1f n1fVar, Uri uri, int i) {
        super(n1fVar);
        this.l = uri;
        this.m = i;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ict b(Status status) {
        return new h250(status, 0);
    }

    @Override // defpackage.n33
    public final void h(mh1 mh1Var) {
        tz50 tz50Var = (tz50) ((jq60) mh1Var).getService();
        so60 so60Var = new so60(this);
        Parcel parcelE1 = tz50Var.E1();
        int i = vq40.a;
        parcelE1.writeStrongBinder(so60Var);
        vq40.c(parcelE1, this.l);
        parcelE1.writeInt(this.m ? 1 : 0);
        tz50Var.i1(41, parcelE1);
    }
}
