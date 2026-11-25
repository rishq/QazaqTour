package com.qazaqtour.cmty.collab.lists.ui;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d6e;
import defpackage.h0t;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\tÊ\u0001\u0002\b\u000b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments;", "Landroid/os/Parcelable;", "LeaveAsOwnerWithInstantTransfer", "LeaveListAsOwnerRequiringTransferSelection", "LeaveListAsCollaborator", "DeleteList", "Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments$DeleteList;", "Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments$LeaveAsOwnerWithInstantTransfer;", "Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments$LeaveListAsCollaborator;", "Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments$LeaveListAsOwnerRequiringTransferSelection;", "cmty-collab-lists-ui", "Lkotlinx/parcelize/Parcelize;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ListLeaveArguments extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments$DeleteList;", "Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class DeleteList implements ListLeaveArguments {
        public static final DeleteList b = new DeleteList();
        public static final Parcelable.Creator<DeleteList> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<DeleteList> {
            @Override // android.os.Parcelable.Creator
            public final DeleteList createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return DeleteList.b;
            }

            @Override // android.os.Parcelable.Creator
            public final DeleteList[] newArray(int i) {
                return new DeleteList[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DeleteList);
        }

        public final int hashCode() {
            return -1171018456;
        }

        public final String toString() {
            return "DeleteList";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments$LeaveAsOwnerWithInstantTransfer;", "Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class LeaveAsOwnerWithInstantTransfer implements ListLeaveArguments {
        public static final Parcelable.Creator<LeaveAsOwnerWithInstantTransfer> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<LeaveAsOwnerWithInstantTransfer> {
            @Override // android.os.Parcelable.Creator
            public final LeaveAsOwnerWithInstantTransfer createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new LeaveAsOwnerWithInstantTransfer(parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final LeaveAsOwnerWithInstantTransfer[] newArray(int i) {
                return new LeaveAsOwnerWithInstantTransfer[i];
            }
        }

        public LeaveAsOwnerWithInstantTransfer(long j) {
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
            return (obj instanceof LeaveAsOwnerWithInstantTransfer) && h0t.a(this.b, ((LeaveAsOwnerWithInstantTransfer) obj).b);
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        public final String toString() {
            return d6e.B("LeaveAsOwnerWithInstantTransfer(userRemoteIdToTransferTo=", String.valueOf(this.b), ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.getClass();
            parcel.writeLong(this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments$LeaveListAsCollaborator;", "Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class LeaveListAsCollaborator implements ListLeaveArguments {
        public static final LeaveListAsCollaborator b = new LeaveListAsCollaborator();
        public static final Parcelable.Creator<LeaveListAsCollaborator> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<LeaveListAsCollaborator> {
            @Override // android.os.Parcelable.Creator
            public final LeaveListAsCollaborator createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return LeaveListAsCollaborator.b;
            }

            @Override // android.os.Parcelable.Creator
            public final LeaveListAsCollaborator[] newArray(int i) {
                return new LeaveListAsCollaborator[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LeaveListAsCollaborator);
        }

        public final int hashCode() {
            return -949887282;
        }

        public final String toString() {
            return "LeaveListAsCollaborator";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments$LeaveListAsOwnerRequiringTransferSelection;", "Lcom/qazaqtour/cmty/collab/lists/ui/ListLeaveArguments;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class LeaveListAsOwnerRequiringTransferSelection implements ListLeaveArguments {
        public static final LeaveListAsOwnerRequiringTransferSelection b = new LeaveListAsOwnerRequiringTransferSelection();
        public static final Parcelable.Creator<LeaveListAsOwnerRequiringTransferSelection> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<LeaveListAsOwnerRequiringTransferSelection> {
            @Override // android.os.Parcelable.Creator
            public final LeaveListAsOwnerRequiringTransferSelection createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return LeaveListAsOwnerRequiringTransferSelection.b;
            }

            @Override // android.os.Parcelable.Creator
            public final LeaveListAsOwnerRequiringTransferSelection[] newArray(int i) {
                return new LeaveListAsOwnerRequiringTransferSelection[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LeaveListAsOwnerRequiringTransferSelection);
        }

        public final int hashCode() {
            return 1682025066;
        }

        public final String toString() {
            return "LeaveListAsOwnerRequiringTransferSelection";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }
}
