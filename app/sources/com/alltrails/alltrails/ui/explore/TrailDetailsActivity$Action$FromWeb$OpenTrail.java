package com.alltrails.alltrails.ui.explore;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.aw0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/alltrails/alltrails/ui/explore/TrailDetailsActivity$Action$FromWeb$OpenTrail", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class TrailDetailsActivity$Action$FromWeb$OpenTrail implements TrailDetailsActivity.Action {
    public static final Parcelable.Creator<TrailDetailsActivity$Action$FromWeb$OpenTrail> CREATOR = new a();
    public final boolean b;
    public final aw0 c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<TrailDetailsActivity$Action$FromWeb$OpenTrail> {
        @Override // android.os.Parcelable.Creator
        public final TrailDetailsActivity$Action$FromWeb$OpenTrail createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TrailDetailsActivity$Action$FromWeb$OpenTrail(parcel.readInt() != 0, parcel.readInt() == 0 ? null : aw0.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final TrailDetailsActivity$Action$FromWeb$OpenTrail[] newArray(int i) {
            return new TrailDetailsActivity$Action$FromWeb$OpenTrail[i];
        }
    }

    public TrailDetailsActivity$Action$FromWeb$OpenTrail(boolean z, aw0 aw0Var) {
        this.b = z;
        this.c = aw0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrailDetailsActivity$Action$FromWeb$OpenTrail)) {
            return false;
        }
        TrailDetailsActivity$Action$FromWeb$OpenTrail trailDetailsActivity$Action$FromWeb$OpenTrail = (TrailDetailsActivity$Action$FromWeb$OpenTrail) obj;
        return this.b == trailDetailsActivity$Action$FromWeb$OpenTrail.b && this.c == trailDetailsActivity$Action$FromWeb$OpenTrail.c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.b) * 31;
        aw0 aw0Var = this.c;
        return iHashCode + (aw0Var == null ? 0 : aw0Var.hashCode());
    }

    public final String toString() {
        return "OpenTrail(isOnFirstInstall=" + this.b + ", actionValue=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        aw0 aw0Var = this.c;
        if (aw0Var == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(aw0Var.name());
        }
    }
}
