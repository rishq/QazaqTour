package defpackage;

import android.view.View;
import com.qazaqtour.qazaqtour.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class czd implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ czd(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = tj20.a;
                view2.requestApplyInsets();
                break;
            case 2:
                view.getClass();
                ((al20) obj).a(view);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                b2 b2Var = (b2) obj;
                for (Object obj2 : vlv.e(b2Var.getParent(), vk20.b)) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        view2.getClass();
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                b2Var.e();
                break;
            case 2:
                view.getClass();
                al20 al20Var = (al20) obj;
                if (al20Var.d) {
                    al20Var.d = false;
                    l8i l8iVar = al20Var.e;
                    if (l8iVar != null) {
                        k7i k7iVarB = l8iVar.getLifecycle().b();
                        k7i k7iVar = k7i.CREATED;
                        if (k7iVarB.isAtLeast(k7iVar)) {
                            al20Var.c.h(k7iVar);
                        }
                    } else {
                        k530.f("Required value was null.");
                    }
                    break;
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((y1x) obj).a(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
