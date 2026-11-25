package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class muu {
    public final ViewGroup a;
    public final View b;

    public muu(View view, ViewGroup viewGroup) {
        this.a = viewGroup;
        this.b = view;
    }

    public static muu c(ViewGroup viewGroup) {
        return (muu) viewGroup.getTag(R.id.transition_current_scene);
    }

    public static void e(ViewGroup viewGroup) {
        viewGroup.setTag(R.id.transition_current_scene, null);
    }

    public final void a() {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        if (view != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        }
        viewGroup.setTag(R.id.transition_current_scene, this);
    }

    public final void b() {
        c(this.a);
    }

    public final ViewGroup d() {
        return this.a;
    }
}
