package com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.qazaqtour.R;
import defpackage.d6e;
import defpackage.l220;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig;", "Landroid/os/Parcelable;", "LeaveAsCollaborator", "TransferOwnershipInstantly", "Delete", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig$Delete;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig$LeaveAsCollaborator;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig$TransferOwnershipInstantly;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface CollabListActionModalDialogConfig extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig$Delete;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Delete implements CollabListActionModalDialogConfig {
        public static final Parcelable.Creator<Delete> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Delete> {
            @Override // android.os.Parcelable.Creator
            public final Delete createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Delete(parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final Delete[] newArray(int i) {
                return new Delete[i];
            }
        }

        public Delete(long j) {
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
            return (obj instanceof Delete) && l220.b(this.b, ((Delete) obj).b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int getDescription() {
            return R.string.collab_list_delete_list_alert_modal_message;
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int getTitle() {
            return R.string.collab_list_delete_list_alert_modal_title;
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int q() {
            return R.string.delete;
        }

        public final String toString() {
            return d6e.B("Delete(listId=", l220.d(this.b), ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.getClass();
            parcel.writeLong(this.b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        /* JADX INFO: renamed from: y, reason: from getter */
        public final long getB() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig$LeaveAsCollaborator;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class LeaveAsCollaborator implements CollabListActionModalDialogConfig {
        public static final Parcelable.Creator<LeaveAsCollaborator> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<LeaveAsCollaborator> {
            @Override // android.os.Parcelable.Creator
            public final LeaveAsCollaborator createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new LeaveAsCollaborator(parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final LeaveAsCollaborator[] newArray(int i) {
                return new LeaveAsCollaborator[i];
            }
        }

        public LeaveAsCollaborator(long j) {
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
            return (obj instanceof LeaveAsCollaborator) && l220.b(this.b, ((LeaveAsCollaborator) obj).b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int getDescription() {
            return R.string.collab_list_leave_list_alert_modal_message;
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int getTitle() {
            return R.string.collab_list_leave_list_alert_modal_title;
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int q() {
            return R.string.collab_list_leave_list_alert_modal_accept_action;
        }

        public final String toString() {
            return d6e.B("LeaveAsCollaborator(listId=", l220.d(this.b), ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.getClass();
            parcel.writeLong(this.b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        /* JADX INFO: renamed from: y, reason: from getter */
        public final long getB() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig$TransferOwnershipInstantly;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class TransferOwnershipInstantly implements CollabListActionModalDialogConfig {
        public static final Parcelable.Creator<TransferOwnershipInstantly> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<TransferOwnershipInstantly> {
            @Override // android.os.Parcelable.Creator
            public final TransferOwnershipInstantly createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new TransferOwnershipInstantly(parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final TransferOwnershipInstantly[] newArray(int i) {
                return new TransferOwnershipInstantly[i];
            }
        }

        public TransferOwnershipInstantly(long j) {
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
            return (obj instanceof TransferOwnershipInstantly) && l220.b(this.b, ((TransferOwnershipInstantly) obj).b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int getDescription() {
            return R.string.leave_list_as_owner_description;
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int getTitle() {
            return R.string.leave_list_as_owner_title;
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        public final int q() {
            return R.string.collab_list_leave_list_alert_modal_accept_action;
        }

        public final String toString() {
            return d6e.B("TransferOwnershipInstantly(listId=", l220.d(this.b), ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.getClass();
            parcel.writeLong(this.b);
        }

        @Override // com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig
        /* JADX INFO: renamed from: y, reason: from getter */
        public final long getB() {
            return this.b;
        }
    }

    int getDescription();

    int getTitle();

    int q();

    /* JADX INFO: renamed from: y */
    long getB();
}
