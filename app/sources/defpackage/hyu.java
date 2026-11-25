package defpackage;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hyu implements jyu {
    public final ScrollFeedbackProvider b;

    public hyu(NestedScrollView nestedScrollView) {
        this.b = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // defpackage.jyu
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.b.onScrollLimit(i, i2, i3, z);
    }

    @Override // defpackage.jyu
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.b.onScrollProgress(i, i2, i3, i4);
    }
}
