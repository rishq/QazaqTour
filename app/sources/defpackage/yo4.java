package defpackage;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yo4 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final Object b;

    public yo4(d5o d5oVar, int i) {
        this.a = (byte) 2;
        this.b = d5oVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dp4 dp4Var = (dp4) obj;
                dp4Var.d(dp4Var.e());
                break;
            case 1:
                mu9 mu9Var = (mu9) obj;
                mu9Var.a.setEndIconActivated(z);
                if (!z) {
                    mu9Var.g(false);
                    mu9Var.l = false;
                }
                break;
            case 2:
                ((d5o) obj).b(z);
                break;
            case 3:
                ihs ihsVar = ((gyd) obj).v;
                if (ihsVar != null && z) {
                    ihsVar.c.b(ihsVar.e);
                    break;
                }
                break;
            default:
                SearchView searchView = (SearchView) obj;
                View.OnFocusChangeListener onFocusChangeListener = searchView.M;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                }
                break;
        }
    }

    public /* synthetic */ yo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
