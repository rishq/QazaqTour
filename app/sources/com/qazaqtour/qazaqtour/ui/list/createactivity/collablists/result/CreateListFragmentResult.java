package com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.cmty.collab.lists.ui.ListLeaveArguments;
import defpackage.d6e;
import defpackage.j220;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult;", "Landroid/os/Parcelable;", "LeaveCollaborativeList", "DeleteList", "ShowOwnershipTransfer", "NoActionRequired", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult$DeleteList;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult$LeaveCollaborativeList;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult$NoActionRequired;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult$ShowOwnershipTransfer;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface CreateListFragmentResult extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult$DeleteList;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class DeleteList implements CreateListFragmentResult {
        public static final Parcelable.Creator<DeleteList> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<DeleteList> {
            @Override // android.os.Parcelable.Creator
            public final DeleteList createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new DeleteList(((j220) parcel.readValue(DeleteList.class.getClassLoader())).a);
            }

            @Override // android.os.Parcelable.Creator
            public final DeleteList[] newArray(int i) {
                return new DeleteList[i];
            }
        }

        public DeleteList(long j) {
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
            return (obj instanceof DeleteList) && j220.b(this.b, ((DeleteList) obj).b);
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        public final String toString() {
            return d6e.B("DeleteList(localListId=", j220.c(this.b), ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeValue(new j220(this.b));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult$LeaveCollaborativeList;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class LeaveCollaborativeList implements CreateListFragmentResult {
        public static final Parcelable.Creator<LeaveCollaborativeList> CREATOR = new a();
        public final ListLeaveArguments b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<LeaveCollaborativeList> {
            @Override // android.os.Parcelable.Creator
            public final LeaveCollaborativeList createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new LeaveCollaborativeList((ListLeaveArguments) parcel.readParcelable(LeaveCollaborativeList.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            public final LeaveCollaborativeList[] newArray(int i) {
                return new LeaveCollaborativeList[i];
            }
        }

        public LeaveCollaborativeList(ListLeaveArguments listLeaveArguments) {
            listLeaveArguments.getClass();
            this.b = listLeaveArguments;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LeaveCollaborativeList) && Intrinsics.f(this.b, ((LeaveCollaborativeList) obj).b);
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return "LeaveCollaborativeList(listLeaveArguments=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeParcelable(this.b, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult$NoActionRequired;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class NoActionRequired implements CreateListFragmentResult {
        public static final NoActionRequired b = new NoActionRequired();
        public static final Parcelable.Creator<NoActionRequired> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<NoActionRequired> {
            @Override // android.os.Parcelable.Creator
            public final NoActionRequired createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return NoActionRequired.b;
            }

            @Override // android.os.Parcelable.Creator
            public final NoActionRequired[] newArray(int i) {
                return new NoActionRequired[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoActionRequired);
        }

        public final int hashCode() {
            return 2011062738;
        }

        public final String toString() {
            return "NoActionRequired";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult$ShowOwnershipTransfer;", "Lcom/qazaqtour/qazaqtour/ui/list/createactivity/collablists/result/CreateListFragmentResult;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ShowOwnershipTransfer implements CreateListFragmentResult {
        public static final ShowOwnershipTransfer b = new ShowOwnershipTransfer();
        public static final Parcelable.Creator<ShowOwnershipTransfer> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<ShowOwnershipTransfer> {
            @Override // android.os.Parcelable.Creator
            public final ShowOwnershipTransfer createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return ShowOwnershipTransfer.b;
            }

            @Override // android.os.Parcelable.Creator
            public final ShowOwnershipTransfer[] newArray(int i) {
                return new ShowOwnershipTransfer[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ShowOwnershipTransfer);
        }

        public final int hashCode() {
            return 1788286657;
        }

        public final String toString() {
            return "ShowOwnershipTransfer";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }
}
