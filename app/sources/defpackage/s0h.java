package defpackage;

import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s0h implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ InviteInformationModalDialog c;

    public /* synthetic */ s0h(InviteInformationModalDialog inviteInformationModalDialog, byte b) {
        this.b = b;
        this.c = inviteInformationModalDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        InviteInformationModalDialog inviteInformationModalDialog = this.c;
        switch (b) {
            case 0:
                el20 el20Var = inviteInformationModalDialog.s;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                return new l220(inviteInformationModalDialog.requireArguments().getLong("InviteInformationModalDialog.ArgKeys.RemoteListIdLong", 0L));
            default:
                inviteInformationModalDialog.V(false, false);
                return Unit.a;
        }
    }
}
