package defpackage;

import com.qazaqtour.qazaqtour.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u9r extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ PrivateContentsInListModalDialog i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u9r(PrivateContentsInListModalDialog privateContentsInListModalDialog, byte b) {
        super(0);
        this.h = b;
        this.i = privateContentsInListModalDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        PrivateContentsInListModalDialog privateContentsInListModalDialog = this.i;
        switch (b) {
            case 0:
                return privateContentsInListModalDialog.requireActivity().getViewModelStore();
            default:
                return privateContentsInListModalDialog.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
