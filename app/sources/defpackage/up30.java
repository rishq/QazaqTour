package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class up30 extends ri30 implements IInterface {
    public final /* synthetic */ byte c;
    public final /* synthetic */ vp30 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up30(vp30 vp30Var, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 1);
        this.c = b;
        this.d = vp30Var;
    }

    @Override // defpackage.ri30
    public final boolean i1(int i, Parcel parcel, Parcel parcel2) {
        vp30 vp30Var = this.d;
        byte b = this.c;
        switch (i) {
            case 101:
                pp30.b(parcel);
                lr6.p();
                return false;
            case 102:
                Status status = (Status) pp30.a(parcel, Status.CREATOR);
                pp30.b(parcel);
                switch (b) {
                    case 0:
                        vp30Var.j(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case 103:
                Status status2 = (Status) pp30.a(parcel, Status.CREATOR);
                pp30.b(parcel);
                switch (b) {
                    case 1:
                        vp30Var.j(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
