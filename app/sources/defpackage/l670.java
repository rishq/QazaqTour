package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l670 implements cm9 {
    public final Object b;

    public l670() {
        this.b = new CopyOnWriteArrayList();
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        GuideActivity guideActivity = (GuideActivity) this.b;
        int i = GuideActivity.C;
        q06.a((q06) guideActivity.B.getValue(), "GuideActivity", str, str2);
    }

    @Override // defpackage.cm9
    public void i(String str) {
        try {
            ErrorDialog errorDialog = new ErrorDialog();
            Bundle bundle = new Bundle();
            bundle.putString("ERROR_MESSAGE", str);
            errorDialog.setArguments(bundle);
            errorDialog.b0(((GuideActivity) this.b).getSupportFragmentManager(), "ErrorDialog");
        } catch (IllegalStateException e) {
            y.i("MapLayerMenuSheetFragment", "Unable to display error: " + str, e);
        }
    }

    public l670(GuideActivity guideActivity) {
        this.b = guideActivity;
    }
}
