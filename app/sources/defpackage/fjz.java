package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fjz implements dj20 {
    public final LinearLayout a;
    public final ViewPager2 b;

    public fjz(LinearLayout linearLayout, ViewPager2 viewPager2) {
        this.a = linearLayout;
        this.b = viewPager2;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
