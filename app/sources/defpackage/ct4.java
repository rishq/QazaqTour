package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ct4 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CollabListActionModalDialogFragment c;

    public /* synthetic */ ct4(CollabListActionModalDialogFragment collabListActionModalDialogFragment, byte b) {
        this.b = b;
        this.c = collabListActionModalDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CollabListActionModalDialogFragment collabListActionModalDialogFragment = this.c;
        switch (b) {
            case 0:
                Bundle bundleRequireArguments = collabListActionModalDialogFragment.requireArguments();
                bundleRequireArguments.getClass();
                CollabListActionModalDialogConfig collabListActionModalDialogConfig = (CollabListActionModalDialogConfig) w7.l(bundleRequireArguments, "CollabListActionModalDialog.ArgKeys.Config", CollabListActionModalDialogConfig.class);
                if (collabListActionModalDialogConfig != null) {
                    return collabListActionModalDialogConfig;
                }
                k530.f("Must provide a config to display dialog");
                return null;
            case 1:
                collabListActionModalDialogFragment.h0(dt4.Primary);
                collabListActionModalDialogFragment.u.invoke();
                collabListActionModalDialogFragment.V(false, false);
                return Unit.a;
            case 2:
                collabListActionModalDialogFragment.h0(dt4.Cancel);
                collabListActionModalDialogFragment.V(false, false);
                return Unit.a;
            default:
                collabListActionModalDialogFragment.V(false, false);
                return Unit.a;
        }
    }
}
