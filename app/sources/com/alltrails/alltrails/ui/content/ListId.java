package com.alltrails.alltrails.ui.content;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d6e;
import defpackage.fbu;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/content/ListId;", "Landroid/os/Parcelable;", "infra-ui-contentlist"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ListId implements Parcelable {
    public static final Parcelable.Creator<ListId> CREATOR = new a();
    public final long b;
    public final long c;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<ListId> {
        @Override // android.os.Parcelable.Creator
        public final ListId createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ListId(parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final ListId[] newArray(int i) {
            return new ListId[i];
        }
    }

    public ListId(long j, long j2) {
        this.b = j;
        this.c = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListId)) {
            return false;
        }
        ListId listId = (ListId) obj;
        return this.b == listId.b && this.c == listId.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.b, "ListId(remoteId=", ", localId="), ")", this.c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
    }
}
