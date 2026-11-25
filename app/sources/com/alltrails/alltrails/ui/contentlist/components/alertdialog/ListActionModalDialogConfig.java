package com.alltrails.alltrails.ui.contentlist.components.alertdialog;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d6e;
import defpackage.r30;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/ui/contentlist/components/alertdialog/ListActionModalDialogConfig;", "Landroid/os/Parcelable;", "DeleteMapListItem", "Lcom/alltrails/alltrails/ui/contentlist/components/alertdialog/ListActionModalDialogConfig$DeleteMapListItem;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ListActionModalDialogConfig extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/contentlist/components/alertdialog/ListActionModalDialogConfig$DeleteMapListItem;", "Lcom/alltrails/alltrails/ui/contentlist/components/alertdialog/ListActionModalDialogConfig;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class DeleteMapListItem implements ListActionModalDialogConfig {
        public static final Parcelable.Creator<DeleteMapListItem> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<DeleteMapListItem> {
            @Override // android.os.Parcelable.Creator
            public final DeleteMapListItem createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new DeleteMapListItem(parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final DeleteMapListItem[] newArray(int i) {
                return new DeleteMapListItem[i];
            }
        }

        public DeleteMapListItem(long j) {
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
            return (obj instanceof DeleteMapListItem) && r30.b(this.b, ((DeleteMapListItem) obj).b);
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        public final String toString() {
            return d6e.B("DeleteMapListItem(mapId=", r30.c(this.b), ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.getClass();
            parcel.writeLong(this.b);
        }
    }
}
