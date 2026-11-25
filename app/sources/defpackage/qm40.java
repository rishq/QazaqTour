package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qm40 extends l540 {
    public final String b;
    public final int c;

    public qm40(String str, int i) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
        this.b = str;
        this.c = i;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.b);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.c);
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof qm40)) {
            qm40 qm40Var = (qm40) obj;
            if (al6.o0(this.b, qm40Var.b)) {
                if (al6.o0(Integer.valueOf(this.c), Integer.valueOf(qm40Var.c))) {
                    return true;
                }
            }
        }
        return false;
    }
}
