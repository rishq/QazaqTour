package com.alltrails.cmty.saving.ui;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.b120;
import defpackage.j120;
import defpackage.u;
import defpackage.x120;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/cmty/saving/ui/SaveToListItem;", "Landroid/os/Parcelable;", "shared-save-to-list-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class SaveToListItem implements Parcelable {
    public static final Parcelable.Creator<SaveToListItem> CREATOR = new a();
    public final long b;
    public final x120 c;
    public final long d;
    public final boolean e;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<SaveToListItem> {
        @Override // android.os.Parcelable.Creator
        public final SaveToListItem createFromParcel(Parcel parcel) {
            parcel.getClass();
            Parcelable.Creator<SaveToListItem> creator = SaveToListItem.CREATOR;
            return new SaveToListItem(parcel.readLong(), x120.values()[parcel.readInt()], parcel.readLong(), parcel.readInt() == 1);
        }

        @Override // android.os.Parcelable.Creator
        public final SaveToListItem[] newArray(int i) {
            return new SaveToListItem[i];
        }
    }

    public /* synthetic */ SaveToListItem(long j, x120 x120Var, long j2, int i) {
        this(j, x120Var, (i & 4) != 0 ? 0L : j2, (i & 8) == 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final x120 getC() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SaveToListItem)) {
            return false;
        }
        SaveToListItem saveToListItem = (SaveToListItem) obj;
        return b120.a(this.b, saveToListItem.b) && this.c == saveToListItem.c && j120.a(this.d, saveToListItem.d) && this.e == saveToListItem.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + u.b((this.c.hashCode() + (Long.hashCode(this.b) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "SaveToListItem(remoteId=" + b120.b(this.b) + ", type=" + this.c + ", localId=" + j120.b(this.d) + ", savedFromTrailDetails=" + this.e + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.getClass();
        parcel.writeLong(this.d);
        parcel.writeLong(this.b);
        parcel.writeInt(this.c.ordinal());
        parcel.writeInt(this.e ? 1 : 0);
    }

    public SaveToListItem(long j, x120 x120Var, long j2, boolean z) {
        x120Var.getClass();
        this.b = j;
        this.c = x120Var;
        this.d = j2;
        this.e = z;
    }
}
