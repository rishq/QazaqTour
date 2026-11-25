package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hjz implements dj20 {
    public final CardView a;
    public final FrameLayout b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;

    public hjz(CardView cardView, FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.a = cardView;
        this.b = frameLayout;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
