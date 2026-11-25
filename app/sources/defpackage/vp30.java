package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vp30 extends n33 {
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp30(n1f n1fVar, byte b) {
        super(nw4.a, n1fVar);
        this.l = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ict b(Status status) {
        byte b = this.l;
        return status;
    }

    @Override // defpackage.n33
    public final void h(mh1 mh1Var) {
        switch (this.l) {
            case 0:
                tp30 tp30Var = (tp30) mh1Var;
                yp30 yp30Var = (yp30) tp30Var.getService();
                up30 up30Var = new up30(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = tp30Var.a;
                yp30Var.getClass();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(yp30Var.d);
                int i = pp30.a;
                parcelObtain.writeStrongBinder(up30Var);
                if (googleSignInOptions == null) {
                    parcelObtain.writeInt(0);
                } else {
                    parcelObtain.writeInt(1);
                    googleSignInOptions.writeToParcel(parcelObtain, 0);
                }
                yp30Var.g0(102, parcelObtain);
                break;
            default:
                tp30 tp30Var2 = (tp30) mh1Var;
                yp30 yp30Var2 = (yp30) tp30Var2.getService();
                up30 up30Var2 = new up30(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = tp30Var2.a;
                yp30Var2.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(yp30Var2.d);
                int i2 = pp30.a;
                parcelObtain2.writeStrongBinder(up30Var2);
                if (googleSignInOptions2 == null) {
                    parcelObtain2.writeInt(0);
                } else {
                    parcelObtain2.writeInt(1);
                    googleSignInOptions2.writeToParcel(parcelObtain2, 0);
                }
                yp30Var2.g0(103, parcelObtain2);
                break;
        }
    }
}
