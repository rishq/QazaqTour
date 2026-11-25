package defpackage;

import android.os.Bundle;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Invite;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Share;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jw4 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CollaboratorActionModalDialogFragment c;

    public /* synthetic */ jw4(CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment, byte b) {
        this.b = b;
        this.c = collaboratorActionModalDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ke0 ke0Var;
        byte b = this.b;
        CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment = this.c;
        switch (b) {
            case 0:
                Bundle bundleRequireArguments = collaboratorActionModalDialogFragment.requireArguments();
                bundleRequireArguments.getClass();
                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig = (CollaboratorActionModalDialogConfig) w7.l(bundleRequireArguments, "CollaboratorActionModalDialogFragment.ArgKeys.Config", CollaboratorActionModalDialogConfig.class);
                if (collaboratorActionModalDialogConfig != null) {
                    return collaboratorActionModalDialogConfig;
                }
                k530.f("Must provide a config argument");
                return null;
            case 1:
                iw4 iw4Var = collaboratorActionModalDialogFragment.s;
                if (iw4Var == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfigG0 = collaboratorActionModalDialogFragment.g0();
                collaboratorActionModalDialogConfigG0.getClass();
                hz0 hz0Var = iw4Var.b;
                String strValueOf = String.valueOf(collaboratorActionModalDialogConfigG0.getB());
                if ((collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig.LeaveAsOwner) || (collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig.LeaveAsCollaborator)) {
                    ke0Var = ke0.Leave;
                } else if ((collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Invite) || (collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Share)) {
                    ke0Var = ke0.ManagePrivacy;
                } else {
                    if (!(collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig.RemoveCollaborator)) {
                        k530.a();
                        return null;
                    }
                    ke0Var = ke0.Remove;
                }
                ke0 ke0Var2 = ke0Var;
                hz0Var.b(new pu4(String.valueOf(iw4Var.a(collaboratorActionModalDialogConfigG0)), strValueOf, ke0Var2, iw4.b(collaboratorActionModalDialogConfigG0), Boolean.valueOf(iw4.c(collaboratorActionModalDialogConfigG0)), 16));
                collaboratorActionModalDialogFragment.u.invoke();
                collaboratorActionModalDialogFragment.V(false, false);
                return Unit.a;
            case 2:
                iw4 iw4Var2 = collaboratorActionModalDialogFragment.s;
                if (iw4Var2 == null) {
                    Intrinsics.l("analyticsLogger");
                    throw null;
                }
                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfigG1 = collaboratorActionModalDialogFragment.g0();
                collaboratorActionModalDialogConfigG1.getClass();
                iw4Var2.b.b(new pu4(String.valueOf(iw4Var2.a(collaboratorActionModalDialogConfigG1)), String.valueOf(collaboratorActionModalDialogConfigG1.getB()), ke0.Cancel, iw4.b(collaboratorActionModalDialogConfigG1), Boolean.valueOf(iw4.c(collaboratorActionModalDialogConfigG1)), 16));
                collaboratorActionModalDialogFragment.V(false, false);
                return Unit.a;
            default:
                collaboratorActionModalDialogFragment.V(false, false);
                return Unit.a;
        }
    }
}
