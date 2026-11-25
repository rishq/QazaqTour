package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kww {
    public static mww a(View view) {
        view.getClass();
        return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? mww.INVISIBLE : b(view.getVisibility());
    }

    public static mww b(int i) {
        if (i == 0) {
            return mww.VISIBLE;
        }
        if (i == 4) {
            return mww.INVISIBLE;
        }
        if (i == 8) {
            return mww.GONE;
        }
        k530.l(fbu.f(i, "Unknown visibility "));
        return null;
    }
}
