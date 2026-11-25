package defpackage;

import android.content.DialogInterface;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.qazaqtour.ui.user.CalorieInfoFragment;
import java.text.DateFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n00 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte b;

    public /* synthetic */ n00(byte b) {
        this.b = b;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.b) {
            case 0:
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                break;
            case 1:
                DateFormat dateFormat = CalorieInfoFragment.q;
                break;
            default:
                dialogInterface.dismiss();
                break;
        }
    }
}
