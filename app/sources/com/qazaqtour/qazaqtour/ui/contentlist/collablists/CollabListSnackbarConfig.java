package com.qazaqtour.qazaqtour.ui.contentlist.collablists;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.fbu;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/contentlist/collablists/CollabListSnackbarConfig;", "Landroid/os/Parcelable;", "Empty", "Lcom/qazaqtour/qazaqtour/ui/contentlist/collablists/CollabListSnackbarConfig$Empty;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface CollabListSnackbarConfig extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/contentlist/collablists/CollabListSnackbarConfig$Empty;", "Lcom/qazaqtour/qazaqtour/ui/contentlist/collablists/CollabListSnackbarConfig;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Empty implements CollabListSnackbarConfig {
        public static final Parcelable.Creator<Empty> CREATOR = new a();
        public final int b;
        public final int c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Empty> {
            @Override // android.os.Parcelable.Creator
            public final Empty createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Empty(parcel.readInt(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            public final Empty[] newArray(int i) {
                return new Empty[i];
            }
        }

        public Empty(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Empty)) {
                return false;
            }
            Empty empty = (Empty) obj;
            return this.b == empty.b && this.c == empty.c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + (Integer.hashCode(this.b) * 31);
        }

        public final String toString() {
            return fbu.e(this.b, this.c, "Empty(icon=", ", message=", ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
        }
    }
}
