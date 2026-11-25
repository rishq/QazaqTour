package defpackage;

import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Invite;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Share;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kw4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bw4 c;

    public /* synthetic */ kw4(bw4 bw4Var, byte b) {
        this.b = b;
        this.c = bw4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment = (CollaboratorActionModalDialogFragment) obj;
                collaboratorActionModalDialogFragment.getClass();
                final CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfigG0 = collaboratorActionModalDialogFragment.g0();
                if (collaboratorActionModalDialogConfigG0 != null) {
                    boolean z = collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig.LeaveAsCollaborator;
                    final bw4 bw4Var = this.c;
                    if (z) {
                        collaboratorActionModalDialogFragment.u = new jg2(0, bw4Var, bw4.class, "leaveListAsCollaborator", "leaveListAsCollaborator()V", 0, (byte) 11);
                    } else if (collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig.LeaveAsOwner) {
                        final byte b = 0;
                        collaboratorActionModalDialogFragment.u = new Function0() { // from class: lw4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b2 = b;
                                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig = collaboratorActionModalDialogConfigG0;
                                bw4 bw4Var2 = bw4Var;
                                switch (b2) {
                                    case 0:
                                        bw4Var2.M6(((CollaboratorActionModalDialogConfig.LeaveAsOwner) collaboratorActionModalDialogConfig).b);
                                        break;
                                    default:
                                        CollaboratorActionModalDialogConfig.RemoveCollaborator removeCollaborator = (CollaboratorActionModalDialogConfig.RemoveCollaborator) collaboratorActionModalDialogConfig;
                                        bw4Var2.J6(removeCollaborator.c, removeCollaborator.d);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    } else if (collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig.RemoveCollaborator) {
                        final byte b2 = 1;
                        collaboratorActionModalDialogFragment.u = new Function0() { // from class: lw4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b3 = b2;
                                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig = collaboratorActionModalDialogConfigG0;
                                bw4 bw4Var2 = bw4Var;
                                switch (b3) {
                                    case 0:
                                        bw4Var2.M6(((CollaboratorActionModalDialogConfig.LeaveAsOwner) collaboratorActionModalDialogConfig).b);
                                        break;
                                    default:
                                        CollaboratorActionModalDialogConfig.RemoveCollaborator removeCollaborator = (CollaboratorActionModalDialogConfig.RemoveCollaborator) collaboratorActionModalDialogConfig;
                                        bw4Var2.J6(removeCollaborator.c, removeCollaborator.d);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    } else if ((collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Invite) || (collaboratorActionModalDialogConfigG0 instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Share)) {
                        collaboratorActionModalDialogFragment.u = new jg2(0, bw4Var, bw4.class, "updateListPrivacy", "updateListPrivacy()V", 0, (byte) 12);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                ex4 ex4Var = (ex4) obj;
                ex4Var.getClass();
                long j = ex4Var.d;
                mb20 mb20Var = ex4Var.g;
                bw4 bw4Var2 = this.c;
                bw4Var2.q.b(new na5(0L, null, null, null, null, null, sf0.ListCollaborators, j));
                dl20 dl20Var = bw4Var2.c;
                dl20Var.getClass();
                bv4 bv4Var = new bv4(j, mb20Var);
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(bv4Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, bv4Var, (Continuation) null, (byte) 29), 3);
                return Unit.a;
        }
    }
}
