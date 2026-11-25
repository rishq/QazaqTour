package com.google.android.gms.ads.formats;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.oj60;
import defpackage.uw40;
import defpackage.w540;
import defpackage.zv40;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class PublisherAdViewOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublisherAdViewOptions> CREATOR = new oj60();
    public final boolean b;
    public final uw40 c;
    public final IBinder d;

    public PublisherAdViewOptions(boolean z, IBinder iBinder, IBinder iBinder2) {
        uw40 zv40Var;
        this.b = z;
        if (iBinder != null) {
            int i = w540.c;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            zv40Var = iInterfaceQueryLocalInterface instanceof uw40 ? (uw40) iInterfaceQueryLocalInterface : new zv40(iBinder);
        } else {
            zv40Var = null;
        }
        this.c = zv40Var;
        this.d = iBinder2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b ? 1 : 0);
        uw40 uw40Var = this.c;
        jq6.v0(parcel, 2, uw40Var == null ? null : uw40Var.asBinder());
        jq6.v0(parcel, 3, this.d);
        jq6.F0(iE0, parcel);
    }
}
