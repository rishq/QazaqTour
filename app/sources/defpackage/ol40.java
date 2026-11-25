package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ol40 extends l540 implements wo40 {
    public final /* synthetic */ ktr b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol40(ktr ktrVar) {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
        this.b = ktrVar;
    }

    @Override // defpackage.wo40
    public final void M0(String str, String str2, Bundle bundle) {
        this.b.b(new kvf(new i960(str, (byte) 3)));
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            parcel.readString();
            parcel.readString();
            m540.b(parcel);
        } else if (i == 2) {
            String string = parcel.readString();
            m540.b(parcel);
            z(string);
        } else {
            if (i != 3) {
                return false;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Bundle bundle = (Bundle) m540.a(parcel, Bundle.CREATOR);
            m540.b(parcel);
            M0(string2, string3, bundle);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.wo40
    public final void z(String str) {
        this.b.a(str);
    }
}
