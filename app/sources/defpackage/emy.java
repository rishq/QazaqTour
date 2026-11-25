package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class emy implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ emy(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        art artVar;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yuf yufVar = (yuf) obj;
                if (i != 6) {
                    return false;
                }
                if (yufVar != null && (artVar = ((phs) yufVar.c).s) != null) {
                    artVar.d.k(Boolean.TRUE);
                }
                return true;
            default:
                xs6 xs6Var = (xs6) obj;
                if (i != 6) {
                    return false;
                }
                xs6Var.invoke();
                return true;
        }
    }
}
