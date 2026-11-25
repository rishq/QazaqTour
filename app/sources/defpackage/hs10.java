package defpackage;

import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.cmty.collab.lists.ui.ListLeaveArguments;
import com.qazaqtour.cmty.collab.lists.ui.a;
import com.qazaqtour.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hs10 extends lwx implements Function2 {
    public final /* synthetic */ UserContentListActivity h;
    public final /* synthetic */ sji i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs10(UserContentListActivity userContentListActivity, sji sjiVar, Continuation continuation) {
        super(2, continuation);
        this.h = userContentListActivity;
        this.i = sjiVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new hs10(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hs10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ListLeaveArguments listLeaveArgumentsA;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        sji sjiVar = this.i;
        l220 l220Var = sjiVar.e;
        int i = UserContentListActivity.Q;
        h0t h0tVarA = sjiVar.a();
        UserContentListActivity userContentListActivity = this.h;
        if (h0tVarA != null) {
            long j = h0tVarA.a;
            a aVar = userContentListActivity.F;
            if (aVar == null) {
                Intrinsics.l("createLeaveListFromEditDetailsArguments");
                throw null;
            }
            listLeaveArgumentsA = aVar.a(j);
        } else {
            userContentListActivity.getClass();
            listLeaveArgumentsA = ListLeaveArguments.DeleteList.b;
        }
        if (listLeaveArgumentsA.equals(ListLeaveArguments.DeleteList.b)) {
            if (l220Var != null) {
                long j2 = l220Var.a;
                xh xhVar = userContentListActivity.L;
                if (xhVar == null) {
                    Intrinsics.l("deleteListDialogConnection");
                    throw null;
                }
                xhVar.I(new CollabListActionModalDialogConfig.Delete(j2));
            }
        } else if (listLeaveArgumentsA.equals(ListLeaveArguments.LeaveListAsCollaborator.b)) {
            if (l220Var != null) {
                long j3 = l220Var.a;
                xh xhVar2 = userContentListActivity.O;
                if (xhVar2 == null) {
                    Intrinsics.l("collaboratorActionDialogConnection");
                    throw null;
                }
                xhVar2.I(new CollaboratorActionModalDialogConfig.LeaveAsCollaborator(j3));
            }
        } else if (listLeaveArgumentsA instanceof ListLeaveArguments.LeaveAsOwnerWithInstantTransfer) {
            if (l220Var != null) {
                long j4 = l220Var.a;
                xh xhVar3 = userContentListActivity.O;
                if (xhVar3 == null) {
                    Intrinsics.l("collaboratorActionDialogConnection");
                    throw null;
                }
                xhVar3.I(new CollaboratorActionModalDialogConfig.LeaveAsOwner(((ListLeaveArguments.LeaveAsOwnerWithInstantTransfer) listLeaveArgumentsA).b, j4));
            }
        } else {
            if (!listLeaveArgumentsA.equals(ListLeaveArguments.LeaveListAsOwnerRequiringTransferSelection.b)) {
                k530.a();
                return null;
            }
            y supportFragmentManager = userContentListActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            if (!userContentListActivity.isFinishing() && !userContentListActivity.isDestroyed() && supportFragmentManager.F("TransferDrawerFragment") == null) {
                androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(supportFragmentManager);
                int i2 = UserContentListActivity.Q;
                int i3 = CollaboratorsDrawerFragment.v;
                aVar2.j(0, fos.J(pw4.TransferOwnership), "TransferDrawerFragment", 1);
                aVar2.h(true, true);
            }
        }
        return Unit.a;
    }
}
