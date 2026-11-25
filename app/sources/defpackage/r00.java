package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r00 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ View c;
    public final /* synthetic */ QazaqTourSettingsFragment d;

    public /* synthetic */ r00(View view, QazaqTourSettingsFragment qazaqtourSettingsFragment, byte b) {
        this.b = b;
        this.c = view;
        this.d = qazaqtourSettingsFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        QazaqTourSettingsFragment qazaqtourSettingsFragment = this.d;
        View view = this.c;
        switch (b) {
            case 0:
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                qazaqtourSettingsFragment.G = null;
                break;
            default:
                ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                ViewParent parent2 = view.getParent();
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(view);
                }
                qazaqtourSettingsFragment.H = null;
                break;
        }
    }
}
