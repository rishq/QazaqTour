package com.qazaqtour.review.flow.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.review.flow.ui.review.ReviewDataSourceId;
import defpackage.hza;
import defpackage.jg3;
import defpackage.mr0;
import defpackage.qr0;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/review/flow/ui/ReviewFlowConfig;", "Landroid/os/Parcelable;", "review-flow-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ReviewFlowConfig implements Parcelable {
    public static final Parcelable.Creator<ReviewFlowConfig> CREATOR = new a();
    public static final ReviewFlowConfig j = new ReviewFlowConfig(null, 0, true, false, qr0.Unknown, mr0.Unknown, null, false);
    public final Long b;
    public final long c;
    public final boolean d;
    public final boolean e;
    public final qr0 f;
    public final mr0 g;
    public final Integer h;
    public final boolean i;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<ReviewFlowConfig> {
        @Override // android.os.Parcelable.Creator
        public final ReviewFlowConfig createFromParcel(Parcel parcel) {
            boolean z;
            mr0 mr0Var;
            parcel.getClass();
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            long j = parcel.readLong();
            boolean z2 = false;
            boolean z3 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            qr0 qr0VarValueOf = qr0.valueOf(parcel.readString());
            mr0 mr0VarValueOf = parcel.readInt() == 0 ? null : mr0.valueOf(parcel.readString());
            Integer numValueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            if (parcel.readInt() != 0) {
                mr0Var = mr0VarValueOf;
                z = true;
            } else {
                mr0 mr0Var2 = mr0VarValueOf;
                z = false;
                mr0Var = mr0Var2;
            }
            return new ReviewFlowConfig(lValueOf, j, z3, z2, qr0VarValueOf, mr0Var, numValueOf, z);
        }

        @Override // android.os.Parcelable.Creator
        public final ReviewFlowConfig[] newArray(int i) {
            return new ReviewFlowConfig[i];
        }
    }

    public ReviewFlowConfig(Long l, long j2, boolean z, boolean z2, qr0 qr0Var, mr0 mr0Var, Integer num, boolean z3) {
        qr0Var.getClass();
        this.b = l;
        this.c = j2;
        this.d = z;
        this.e = z2;
        this.f = qr0Var;
        this.g = mr0Var;
        this.h = num;
        this.i = z3;
    }

    public final ReviewDataSourceId a() {
        return this.d ? new ReviewDataSourceId.Trail(this.c) : new ReviewDataSourceId.Map(this.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewFlowConfig)) {
            return false;
        }
        ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) obj;
        return Intrinsics.f(this.b, reviewFlowConfig.b) && this.c == reviewFlowConfig.c && this.d == reviewFlowConfig.d && this.e == reviewFlowConfig.e && this.f == reviewFlowConfig.f && this.g == reviewFlowConfig.g && Intrinsics.f(this.h, reviewFlowConfig.h) && this.i == reviewFlowConfig.i;
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (this.f.hashCode() + jg3.b(jg3.b(u.b((l == null ? 0 : l.hashCode()) * 31, 31, this.c), 31, this.d), 31, this.e)) * 31;
        mr0 mr0Var = this.g;
        int iHashCode2 = (iHashCode + (mr0Var == null ? 0 : mr0Var.hashCode())) * 31;
        Integer num = this.h;
        return Boolean.hashCode(this.i) + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewFlowConfig(mapLocalId=");
        sb.append(this.b);
        sb.append(", trailRemoteId=");
        sb.append(this.c);
        hza.k(", fromTrailDetails=", ", isActivityEdit=", sb, this.d, this.e);
        sb.append(", reviewSource=");
        sb.append(this.f);
        sb.append(", editReviewSource=");
        sb.append(this.g);
        sb.append(", rating=");
        sb.append(this.h);
        sb.append(", isEndingRecording=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Long l = this.b;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        parcel.writeLong(this.c);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeString(this.f.name());
        mr0 mr0Var = this.g;
        if (mr0Var == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(mr0Var.name());
        }
        Integer num = this.h;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeInt(this.i ? 1 : 0);
    }
}
