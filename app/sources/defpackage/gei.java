package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.ui.contentlist.components.alertdialog.ListActionModalDialogConfig;
import com.alltrails.alltrails.ui.contentlist.components.alertdialog.ListActionModalDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gei implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ListActionModalDialogFragment c;

    public /* synthetic */ gei(ListActionModalDialogFragment listActionModalDialogFragment, byte b) {
        this.b = b;
        this.c = listActionModalDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ListActionModalDialogFragment listActionModalDialogFragment = this.c;
        switch (b) {
            case 0:
                listActionModalDialogFragment.s.invoke();
                listActionModalDialogFragment.V(false, false);
                return Unit.a;
            case 1:
                listActionModalDialogFragment.V(false, false);
                return Unit.a;
            case 2:
                listActionModalDialogFragment.V(false, false);
                return Unit.a;
            default:
                Bundle bundleRequireArguments = listActionModalDialogFragment.requireArguments();
                bundleRequireArguments.getClass();
                ListActionModalDialogConfig listActionModalDialogConfig = (ListActionModalDialogConfig) w7.l(bundleRequireArguments, "ListActionModalDialog.ArgKeys.Config", ListActionModalDialogConfig.class);
                if (listActionModalDialogConfig != null) {
                    return listActionModalDialogConfig;
                }
                k530.f("Must provide a config to display dialog");
                return null;
        }
    }
}
