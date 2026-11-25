package com.qazaqtour.cmty.collab.lists.ui.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.qazaqtour.R;
import defpackage.bpy;
import defpackage.cpy;
import defpackage.d6e;
import defpackage.l220;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/qazaqtour/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig$PrivacyCheck$Invite", "Lcom/qazaqtour/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig;", "cmty-collab-lists-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class CollaboratorActionModalDialogConfig$PrivacyCheck$Invite implements CollaboratorActionModalDialogConfig {
    public static final Parcelable.Creator<CollaboratorActionModalDialogConfig$PrivacyCheck$Invite> CREATOR = new a();
    public final long b;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<CollaboratorActionModalDialogConfig$PrivacyCheck$Invite> {
        @Override // android.os.Parcelable.Creator
        public final CollaboratorActionModalDialogConfig$PrivacyCheck$Invite createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CollaboratorActionModalDialogConfig$PrivacyCheck$Invite(parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final CollaboratorActionModalDialogConfig$PrivacyCheck$Invite[] newArray(int i) {
            return new CollaboratorActionModalDialogConfig$PrivacyCheck$Invite[i];
        }
    }

    public CollaboratorActionModalDialogConfig$PrivacyCheck$Invite(long j) {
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
        return (obj instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Invite) && l220.b(this.b, ((CollaboratorActionModalDialogConfig$PrivacyCheck$Invite) obj).b);
    }

    @Override // com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
    public final bpy getDescription() {
        return new bpy(R.string.collab_list_invite_update_privacy_level_dialog_description);
    }

    @Override // com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
    public final cpy getTitle() {
        return new bpy(R.string.collab_list_invite_update_privacy_level_dialog_title);
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return d6e.B("Invite(listId=", l220.d(this.b), ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.getClass();
        parcel.writeLong(this.b);
    }

    @Override // com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
    /* JADX INFO: renamed from: y, reason: from getter */
    public final long getB() {
        return this.b;
    }

    @Override // com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig
    public final bpy y0() {
        return new bpy(R.string.collab_list_invite_update_privacy_level_dialog_confirm);
    }
}
