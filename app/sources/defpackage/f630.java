package defpackage;

import android.view.View;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class f630 {
    public static final nhl a;

    static {
        long[] jArr = juu.a;
        a = new nhl();
    }

    public static final wl5 a(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof wl5) {
            return (wl5) tag;
        }
        return null;
    }
}
