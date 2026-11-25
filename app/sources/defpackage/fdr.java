package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.multiuseravatar.HorizontalMultiUserAvatar;
import com.google.android.flexbox.FlexboxLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fdr implements dj20 {
    public final ConstraintLayout a;
    public final ComposeView b;
    public final FlexboxLayout c;
    public final ConstraintLayout d;
    public final TextView e;
    public final ConstraintLayout f;
    public final TextView g;
    public final qcr h;
    public final View i;
    public final ConstraintLayout j;
    public final TextView k;
    public final TextView l;
    public final ImageView m;
    public final HorizontalMultiUserAvatar n;

    public fdr(ConstraintLayout constraintLayout, ComposeView composeView, FlexboxLayout flexboxLayout, ConstraintLayout constraintLayout2, TextView textView, ConstraintLayout constraintLayout3, TextView textView2, qcr qcrVar, View view, ConstraintLayout constraintLayout4, TextView textView3, TextView textView4, ImageView imageView, HorizontalMultiUserAvatar horizontalMultiUserAvatar) {
        this.a = constraintLayout;
        this.b = composeView;
        this.c = flexboxLayout;
        this.d = constraintLayout2;
        this.e = textView;
        this.f = constraintLayout3;
        this.g = textView2;
        this.h = qcrVar;
        this.i = view;
        this.j = constraintLayout4;
        this.k = textView3;
        this.l = textView4;
        this.m = imageView;
        this.n = horizontalMultiUserAvatar;
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.a;
    }
}
