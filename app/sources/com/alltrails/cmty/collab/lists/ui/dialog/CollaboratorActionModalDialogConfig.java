package com.alltrails.cmty.collab.lists.ui.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.alltrails.alltrails.R;
import defpackage.apy;
import defpackage.bpy;
import defpackage.cpy;
import defpackage.cq10;
import defpackage.cvt;
import defpackage.d6e;
import defpackage.dpy;
import defpackage.h0t;
import defpackage.hza;
import defpackage.jg3;
import defpackage.l220;
import defpackage.rr4;
import defpackage.u;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0005\u0005\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig;", "Landroid/os/Parcelable;", "LeaveAsCollaborator", "LeaveAsOwner", "RemoveCollaborator", "Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$LeaveAsCollaborator;", "Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$LeaveAsOwner;", "Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$PrivacyCheck$Invite;", "Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$PrivacyCheck$Share;", "Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$RemoveCollaborator;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface CollaboratorActionModalDialogConfig extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$LeaveAsCollaborator;", "Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class LeaveAsCollaborator implements CollaboratorActionModalDialogConfig {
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

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final bpy getDescription() {
            return new bpy(R.string.leave_list_no_owner_description);
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final cpy getTitle() {
            return new bpy(R.string.leave_list_no_owner_title);
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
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

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        /* JADX INFO: renamed from: y, reason: from getter */
        public final long getF() {
            return this.b;
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final bpy y0() {
            return new bpy(R.string.collaborators_drawer_action_leave);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$LeaveAsOwner;", "Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class LeaveAsOwner implements CollaboratorActionModalDialogConfig {
        public static final Parcelable.Creator<LeaveAsOwner> CREATOR = new a();
        public final long b;
        public final long c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<LeaveAsOwner> {
            @Override // android.os.Parcelable.Creator
            public final LeaveAsOwner createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new LeaveAsOwner(parcel.readLong(), parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final LeaveAsOwner[] newArray(int i) {
                return new LeaveAsOwner[i];
            }
        }

        public LeaveAsOwner(long j, long j2) {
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
            if (!(obj instanceof LeaveAsOwner)) {
                return false;
            }
            LeaveAsOwner leaveAsOwner = (LeaveAsOwner) obj;
            return h0t.a(this.b, leaveAsOwner.b) && l220.b(this.c, leaveAsOwner.c);
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final bpy getDescription() {
            return new bpy(R.string.leave_list_as_owner_description);
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final cpy getTitle() {
            return new bpy(R.string.leave_list_as_owner_title);
        }

        public final int hashCode() {
            return Long.hashCode(this.c) + (Long.hashCode(this.b) * 31);
        }

        public final String toString() {
            return u.k("LeaveAsOwner(userRemoteIdToTransferTo=", String.valueOf(this.b), ", listId=", l220.d(this.c), ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.getClass();
            parcel.writeLong(this.b);
            parcel.writeLong(this.c);
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        /* JADX INFO: renamed from: y, reason: from getter */
        public final long getF() {
            return this.c;
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final bpy y0() {
            return new bpy(R.string.collaborators_drawer_action_leave);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$RemoveCollaborator;", "Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class RemoveCollaborator implements CollaboratorActionModalDialogConfig {
        public static final Parcelable.Creator<RemoveCollaborator> CREATOR = new a();
        public final String b;
        public final long c;
        public final String d;
        public final boolean e;
        public final long f;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<RemoveCollaborator> {
            @Override // android.os.Parcelable.Creator
            public final RemoveCollaborator createFromParcel(Parcel parcel) {
                String str;
                String str2;
                parcel.getClass();
                String string = parcel.readString();
                if (string == null) {
                    str2 = "";
                    str = str2;
                } else {
                    str = string;
                    str2 = "";
                }
                long j = parcel.readLong();
                String string2 = parcel.readString();
                if (string2 != null) {
                    str2 = string2;
                }
                return new RemoveCollaborator(j, parcel.readLong(), str, cq10.m390constructorimpl(str2), cvt.C(parcel));
            }

            @Override // android.os.Parcelable.Creator
            public final RemoveCollaborator[] newArray(int i) {
                return new RemoveCollaborator[i];
            }
        }

        public RemoveCollaborator(long j, long j2, String str, String str2, boolean z) {
            str2.getClass();
            this.b = str;
            this.c = j;
            this.d = str2;
            this.e = z;
            this.f = j2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoveCollaborator)) {
                return false;
            }
            RemoveCollaborator removeCollaborator = (RemoveCollaborator) obj;
            return this.b.equals(removeCollaborator.b) && h0t.a(this.c, removeCollaborator.c) && cq10.m392equalsimpl0(this.d, removeCollaborator.d) && this.e == removeCollaborator.e && l220.b(this.f, removeCollaborator.f);
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final bpy getDescription() {
            return new bpy(R.string.remove_collaborator_from_list_modal_description);
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final cpy getTitle() {
            return dpy.e(R.string.remove_collaborator_from_list_modal_formatted_title, new apy(this.b));
        }

        public final int hashCode() {
            return Long.hashCode(this.f) + jg3.b((cq10.m393hashCodeimpl(this.d) + u.b(this.b.hashCode() * 31, 31, this.c)) * 31, 31, this.e);
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.c);
            String strM394toStringimpl = cq10.m394toStringimpl(this.d);
            String strD = l220.d(this.f);
            StringBuilder sbW = rr4.w("RemoveCollaborator(fullUserName=", this.b, ", collaboratorId=", strValueOf, ", removeUrl=");
            hza.j(strM394toStringimpl, ", isSelfUserOwnerOfList=", ", listId=", sbW, this.e);
            return u.p(sbW, strD, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b);
            parcel.writeLong(this.c);
            parcel.writeString(this.d);
            parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f);
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        /* JADX INFO: renamed from: y, reason: from getter */
        public final long getF() {
            return this.f;
        }

        @Override // com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
        public final bpy y0() {
            return new bpy(R.string.collaborators_drawer_action_remove);
        }
    }

    bpy getDescription();

    cpy getTitle();

    /* JADX INFO: renamed from: y */
    long getF();

    bpy y0();
}
