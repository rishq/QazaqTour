package defpackage;

import android.view.View;
import com.alltrails.alltrails.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ak20 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte b;

    public /* synthetic */ ak20(byte b) {
        this.b = b;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.b) {
            case 0:
                (view != null ? (ek20) view.getTag(R.id.dataBinding) : null).a.run();
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = tj20.a;
                view.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.b;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
