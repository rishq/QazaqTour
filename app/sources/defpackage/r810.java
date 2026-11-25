package defpackage;

import android.os.Bundle;
import com.qazaqtour.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r810 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UiAlertParkDownloadStartedSnackbarFragment c;

    public /* synthetic */ r810(UiAlertParkDownloadStartedSnackbarFragment uiAlertParkDownloadStartedSnackbarFragment, byte b) {
        this.b = b;
        this.c = uiAlertParkDownloadStartedSnackbarFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        UiAlertParkDownloadStartedSnackbarFragment uiAlertParkDownloadStartedSnackbarFragment = this.c;
        switch (b) {
            case 0:
                el20 el20Var = uiAlertParkDownloadStartedSnackbarFragment.t;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                Bundle arguments = uiAlertParkDownloadStartedSnackbarFragment.getArguments();
                if (arguments != null) {
                    return new q6p(arguments.getLong("ParkDownloadStartedUiAlertSnackbarFragment:park_id"));
                }
                return null;
            default:
                uiAlertParkDownloadStartedSnackbarFragment.U();
                return Unit.a;
        }
    }
}
