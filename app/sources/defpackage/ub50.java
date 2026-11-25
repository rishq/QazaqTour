package defpackage;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbkm;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ub50 extends l540 implements pg40 {
    public final /* synthetic */ wb50 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub50(wb50 wb50Var) {
        super("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
        this.b = wb50Var;
    }

    @Override // defpackage.pg40
    public final void H0(ArrayList arrayList) {
        this.b.b(arrayList);
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzbkm.CREATOR);
        m540.b(parcel);
        H0(arrayListCreateTypedArrayList);
        parcel2.writeNoException();
        return true;
    }
}
