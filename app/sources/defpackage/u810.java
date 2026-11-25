package defpackage;

import android.os.Bundle;
import com.alltrails.ui.alerts.compose.UiAlertSnackbarDialogFragment;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u810 {
    public static UiAlertSnackbarDialogFragment a(b810 b810Var) {
        d39 d39Var;
        UiAlertSnackbarDialogFragment uiAlertSnackbarDialogFragment = new UiAlertSnackbarDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("toasthost.text", b810Var.c);
        bundle.putSerializable("toasthost.infoIcon", b810Var.a);
        bundle.putSerializable("toasthost.infoIconStyle", b810Var.b);
        int i = t810.a[b810Var.d.ordinal()];
        if (i == 1) {
            d39Var = d39.INFO;
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            d39Var = d39.ERROR;
        }
        bundle.putSerializable("toasthost.style", d39Var);
        bundle.putSerializable("is_full_screen", b810Var.h);
        Boolean bool = b810Var.g;
        if (bool != null) {
            bundle.putSerializable("toasthost.showIcon", bool);
        }
        String str = b810Var.e;
        if (str != null) {
            bundle.putString("toasthost.actionText", str);
        }
        UiAlert$Parameters uiAlert$Parameters = b810Var.f;
        if (uiAlert$Parameters != null) {
            bundle.putParcelable("UiAlertSnackbarDialogFragment:parameters", uiAlert$Parameters);
        }
        uiAlertSnackbarDialogFragment.setArguments(bundle);
        return uiAlertSnackbarDialogFragment;
    }
}
