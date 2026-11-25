package com.qazaqtour.review.flow.ui.review;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.coi;
import defpackage.d6e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/review/flow/ui/review/ReviewDataSourceId;", "Landroid/os/Parcelable;", "Trail", "Map", "Lcom/qazaqtour/review/flow/ui/review/ReviewDataSourceId$Map;", "Lcom/qazaqtour/review/flow/ui/review/ReviewDataSourceId$Trail;", "review-flow-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class ReviewDataSourceId implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/review/flow/ui/review/ReviewDataSourceId$Map;", "Lcom/qazaqtour/review/flow/ui/review/ReviewDataSourceId;", "review-flow-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Map extends ReviewDataSourceId {
        public static final Parcelable.Creator<Map> CREATOR = new a();
        public final Long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Map> {
            @Override // android.os.Parcelable.Creator
            public final Map createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Map(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
            }

            @Override // android.os.Parcelable.Creator
            public final Map[] newArray(int i) {
                return new Map[i];
            }
        }

        public Map(Long l) {
            this.b = l;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Map) && Intrinsics.f(this.b, ((Map) obj).b);
        }

        public final int hashCode() {
            Long l = this.b;
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        public final String toString() {
            return coi.f(this.b, "Map(mapLocalId=", ")");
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
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/review/flow/ui/review/ReviewDataSourceId$Trail;", "Lcom/qazaqtour/review/flow/ui/review/ReviewDataSourceId;", "review-flow-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Trail extends ReviewDataSourceId {
        public static final Parcelable.Creator<Trail> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Trail> {
            @Override // android.os.Parcelable.Creator
            public final Trail createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Trail(parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final Trail[] newArray(int i) {
                return new Trail[i];
            }
        }

        public Trail(long j) {
            this.b = j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Trail) && this.b == ((Trail) obj).b;
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        public final String toString() {
            return d6e.j(this.b, "Trail(trailRemoteId=", ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeLong(this.b);
        }
    }
}
