package defpackage;

import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Invite;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Share;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iw4 {
    public final hm2 a;
    public final hz0 b;

    public iw4(hm2 hm2Var, hz0 hz0Var) {
        hm2Var.getClass();
        hz0Var.getClass();
        this.a = hm2Var;
        this.b = hz0Var;
    }

    public static me0 b(CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig) {
        if ((collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig.LeaveAsOwner) || (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig.LeaveAsCollaborator)) {
            return me0.LeaveList;
        }
        if ((collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Invite) || (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Share)) {
            return me0.UpdatePrivacyLevel;
        }
        if (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig.RemoveCollaborator) {
            return me0.RemoveCollaborator;
        }
        k530.a();
        return null;
    }

    public static boolean c(CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig) {
        if (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig.LeaveAsOwner) {
            return true;
        }
        return (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig.RemoveCollaborator) && ((CollaboratorActionModalDialogConfig.RemoveCollaborator) collaboratorActionModalDialogConfig).e;
    }

    public final long a(CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig) {
        if ((collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig.LeaveAsOwner) || (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig.LeaveAsCollaborator) || (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Invite) || (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Share)) {
            return this.a.k.p();
        }
        if (collaboratorActionModalDialogConfig instanceof CollaboratorActionModalDialogConfig.RemoveCollaborator) {
            return ((CollaboratorActionModalDialogConfig.RemoveCollaborator) collaboratorActionModalDialogConfig).c;
        }
        k530.a();
        return 0L;
    }
}
