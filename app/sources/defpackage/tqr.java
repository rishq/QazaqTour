package defpackage;

import android.os.Bundle;
import com.alltrails.growth.plus.upsell.ui.dialog.PurchaseErrorDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tqr implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PurchaseErrorDialogFragment c;

    public /* synthetic */ tqr(PurchaseErrorDialogFragment purchaseErrorDialogFragment, byte b) {
        this.b = b;
        this.c = purchaseErrorDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        PurchaseErrorDialogFragment purchaseErrorDialogFragment = this.c;
        switch (b) {
            case 0:
                Bundle arguments = purchaseErrorDialogFragment.getArguments();
                Object objB = null;
                if (arguments == null) {
                    return null;
                }
                t8h t8hVar = u8h.d;
                try {
                    String string = arguments.getString("purchase_error_dialog_state_key");
                    if (string == null) {
                        string = "";
                    }
                    t8hVar.getClass();
                    objB = t8hVar.b(cn3.V(yi10.Companion.serializer()), string);
                    break;
                } catch (Exception unused) {
                }
                return (yi10) objB;
            default:
                purchaseErrorDialogFragment.V(false, false);
                return Unit.a;
        }
    }
}
