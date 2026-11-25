package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y8c;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/GraphRequest$ParcelableResourceWithMimeType", "Landroid/os/Parcelable;", "RESOURCE", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GraphRequest$ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<GraphRequest$ParcelableResourceWithMimeType<?>> CREATOR = new a();
    public final String b;
    public final Parcelable c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/GraphRequest$ParcelableResourceWithMimeType$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/GraphRequest$ParcelableResourceWithMimeType;", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<GraphRequest$ParcelableResourceWithMimeType<?>> {
        @Override // android.os.Parcelable.Creator
        public final GraphRequest$ParcelableResourceWithMimeType<?> createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GraphRequest$ParcelableResourceWithMimeType<>(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final GraphRequest$ParcelableResourceWithMimeType<?>[] newArray(int i) {
            return new GraphRequest$ParcelableResourceWithMimeType[i];
        }
    }

    public GraphRequest$ParcelableResourceWithMimeType(Parcel parcel) {
        this.b = parcel.readString();
        this.c = parcel.readParcelable(y8c.a().getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
    }

    public GraphRequest$ParcelableResourceWithMimeType(Parcelable parcelable) {
        this.b = "image/png";
        this.c = parcelable;
    }
}
