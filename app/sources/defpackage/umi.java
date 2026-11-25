package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.webkit.JsPromptResult;
import androidx.preference.ListPreferenceDialogFragmentCompat;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class umi implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ umi(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ListPreferenceDialogFragmentCompat listPreferenceDialogFragmentCompat = (ListPreferenceDialogFragmentCompat) obj;
                listPreferenceDialogFragmentCompat.z = i;
                listPreferenceDialogFragmentCompat.y = -1;
                dialogInterface.dismiss();
                break;
            case 1:
                ((AtomicInteger) obj).set(i);
                break;
            case 2:
                ((v340) obj).b();
                break;
            case 3:
                m170 m170Var = g470.A.c;
                m170.q((Context) obj, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
                break;
            case 4:
                ((qk40) obj).O("User canceled the download.");
                break;
            default:
                ((JsPromptResult) obj).cancel();
                break;
        }
    }
}
