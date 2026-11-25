package defpackage;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class z040 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z040(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((v340) obj).b();
                break;
            case 1:
                ((JsResult) obj).cancel();
                break;
            case 2:
                ((JsPromptResult) obj).cancel();
                break;
            default:
                eu30 eu30Var = (eu30) obj;
                if (eu30Var != null) {
                    eu30Var.n();
                }
                break;
        }
    }
}
