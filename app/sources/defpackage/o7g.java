package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.signin.internal.zak;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class o7g extends dn30 {
    public final /* synthetic */ byte c = 0;

    public o7g() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", (byte) 0);
    }

    @Override // defpackage.dn30
    public final boolean E1(int i, Parcel parcel, Parcel parcel2) {
        switch (this.c) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) rn30.a(parcel, Status.CREATOR);
                rn30.b(parcel);
                n3(status);
                return true;
            default:
                switch (i) {
                    case 3:
                        rn30.b(parcel);
                        break;
                    case 4:
                        rn30.b(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        rn30.b(parcel);
                        break;
                    case 7:
                        rn30.b(parcel);
                        break;
                    case 8:
                        zak zakVar = (zak) rn30.a(parcel, zak.CREATOR);
                        rn30.b(parcel);
                        ((xn30) this).E3(zakVar);
                        break;
                    case 9:
                        rn30.b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public abstract void n3(Status status);

    public /* synthetic */ o7g(String str) {
        super(str, (byte) 0);
    }
}
