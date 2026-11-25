package defpackage;

import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q9r implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PrivateContentsInListModalDialog c;

    public /* synthetic */ q9r(PrivateContentsInListModalDialog privateContentsInListModalDialog, byte b) {
        this.b = b;
        this.c = privateContentsInListModalDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        PrivateContentsInListModalDialog privateContentsInListModalDialog = this.c;
        switch (b) {
            case 0:
                el20 el20Var = privateContentsInListModalDialog.s;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                return new t9r(privateContentsInListModalDialog.requireArguments().getLong("PrivateContentsInListModalDialog.ArgKeys.RemoteListIdLong", 0L), privateContentsInListModalDialog.requireArguments().getInt("PrivateContentsInListModalDialog.ArgKeys.NumberNonPublicItems", 0));
            default:
                privateContentsInListModalDialog.V(false, false);
                return Unit.a;
        }
    }
}
