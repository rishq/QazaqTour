package com.qazaqtour.custom.route.details.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.fbu;
import defpackage.qd0;
import defpackage.u;
import defpackage.v77;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/custom/route/details/ui/model/CustomRouteDetailsArgs;", "Landroid/os/Parcelable;", "custom-route-details-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class CustomRouteDetailsArgs implements Parcelable {
    public static final Parcelable.Creator<CustomRouteDetailsArgs> CREATOR = new a();
    public final long b;
    public final long c;
    public final qd0 d;
    public final v77 e;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<CustomRouteDetailsArgs> {
        @Override // android.os.Parcelable.Creator
        public final CustomRouteDetailsArgs createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CustomRouteDetailsArgs(parcel.readLong(), parcel.readLong(), qd0.valueOf(parcel.readString()), v77.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final CustomRouteDetailsArgs[] newArray(int i) {
            return new CustomRouteDetailsArgs[i];
        }
    }

    public CustomRouteDetailsArgs(long j, long j2, qd0 qd0Var, v77 v77Var) {
        qd0Var.getClass();
        v77Var.getClass();
        this.b = j;
        this.c = j2;
        this.d = qd0Var;
        this.e = v77Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomRouteDetailsArgs)) {
            return false;
        }
        CustomRouteDetailsArgs customRouteDetailsArgs = (CustomRouteDetailsArgs) obj;
        return this.b == customRouteDetailsArgs.b && this.c == customRouteDetailsArgs.c && this.d == customRouteDetailsArgs.d && this.e == customRouteDetailsArgs.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + u.b(Long.hashCode(this.b) * 31, 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.b, "CustomRouteDetailsArgs(mapLocalId=", ", mapRemoteId=");
        sbP.append(this.c);
        sbP.append(", entryPoint=");
        sbP.append(this.d);
        sbP.append(", loadConfig=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeString(this.d.name());
        parcel.writeString(this.e.name());
    }
}
