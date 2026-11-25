package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fm20 implements wjs {
    @Override // defpackage.wjs
    public final void b(View view) {
        vjs vjsVar = (vjs) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) vjsVar).width == -1 && ((ViewGroup.MarginLayoutParams) vjsVar).height == -1) {
            return;
        }
        k530.f("Pages must fill the whole ViewPager2 (use match_parent)");
    }

    @Override // defpackage.wjs
    public final void a(View view) {
    }
}
