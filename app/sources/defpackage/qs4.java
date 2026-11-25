package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.lang.ref.WeakReference;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qs4 implements View.OnClickListener {
    public axa b;
    public WeakReference c;
    public WeakReference d;
    public View.OnClickListener e;
    public boolean f;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (set.contains(this)) {
                return;
            }
            try {
                view.getClass();
                View.OnClickListener onClickListener = this.e;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                View view2 = (View) this.d.get();
                View view3 = (View) this.c.get();
                if (view2 == null || view3 == null) {
                    return;
                }
                ss4.L(this.b, view2, view3);
                return;
            } catch (Throwable th) {
                qp6.a(this, th);
                return;
            }
            qp6.a(this, th);
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }
}
