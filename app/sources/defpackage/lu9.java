package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lu9 implements View.OnTouchListener {
    public final /* synthetic */ AutoCompleteTextView b;
    public final /* synthetic */ mu9 c;

    public lu9(mu9 mu9Var, AutoCompleteTextView autoCompleteTextView) {
        this.c = mu9Var;
        this.b = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            mu9 mu9Var = this.c;
            long j = jCurrentTimeMillis - mu9Var.n;
            if (j < 0 || j > 300) {
                mu9Var.l = false;
            }
            mu9Var.h(this.b);
            mu9Var.l = true;
            mu9Var.n = System.currentTimeMillis();
        }
        return false;
    }
}
