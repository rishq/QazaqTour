package defpackage;

import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v0h extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ InviteInformationModalDialog i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0h(InviteInformationModalDialog inviteInformationModalDialog, byte b) {
        super(0);
        this.h = b;
        this.i = inviteInformationModalDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        InviteInformationModalDialog inviteInformationModalDialog = this.i;
        switch (b) {
            case 0:
                return inviteInformationModalDialog.requireActivity().getViewModelStore();
            default:
                return inviteInformationModalDialog.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
