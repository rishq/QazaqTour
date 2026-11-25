package com.alltrails.trails.ui.playpause;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import defpackage.edq;
import defpackage.f04;
import defpackage.h7z;
import defpackage.hjz;
import defpackage.k530;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.o0o;
import defpackage.ryp;
import defpackage.v2y;
import defpackage.var;
import defpackage.vbh;
import defpackage.ygq;
import defpackage.zgq;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class PlayPauseComponent extends FrameLayout {
    public static final /* synthetic */ int c = 0;
    public final v2y b;

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayPauseComponent(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        context.getClass();
        super(context, attributeSet, 0);
        this.b = myh.b(new o0o(context, this, (byte) 21));
    }

    public static final hjz a(Context context, PlayPauseComponent playPauseComponent) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.trail_component_play_pause, (ViewGroup) playPauseComponent, false);
        playPauseComponent.addView(viewInflate);
        int i = R.id.icon_play_pause;
        FrameLayout frameLayout = (FrameLayout) h7z.a(viewInflate, R.id.icon_play_pause);
        if (frameLayout != null) {
            i = R.id.icon_play_pause_inner;
            ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.icon_play_pause_inner);
            if (imageView != null) {
                CardView cardView = (CardView) viewInflate;
                i = R.id.play_pause_wrapper;
                if (((ConstraintLayout) h7z.a(viewInflate, R.id.play_pause_wrapper)) != null) {
                    i = R.id.text_subtitle;
                    TextView textView = (TextView) h7z.a(viewInflate, R.id.text_subtitle);
                    if (textView != null) {
                        i = R.id.text_title;
                        TextView textView2 = (TextView) h7z.a(viewInflate, R.id.text_title);
                        if (textView2 != null) {
                            hjz hjzVar = new hjz(cardView, frameLayout, imageView, textView, textView2);
                            if (playPauseComponent.isInEditMode()) {
                                playPauseComponent.setupForPreview(hjzVar);
                            }
                            return hjzVar;
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static void b(l8i l8iVar, f04 f04Var, hjz hjzVar) {
        l8iVar.getClass();
        hjzVar.getClass();
        TextView textView = hjzVar.e;
        TextView textView2 = hjzVar.d;
        Continuation continuation = null;
        textView.setText(f04Var != null ? (String) f04Var.c : null);
        textView2.setText(f04Var != null ? (String) f04Var.d : null);
        String str = f04Var != null ? (String) f04Var.d : null;
        textView2.setVisibility((str == null || StringsKt.T(str)) ? 8 : 0);
        hjzVar.b.setOnClickListener(f04Var != null ? (edq) f04Var.i : null);
        if (f04Var != null) {
            ln1.f0(vbh.B(l8iVar.getLifecycle()), null, null, new ygq(l8iVar, f04Var, hjzVar, continuation, (byte) 0), 3);
            ln1.f0(vbh.B(l8iVar.getLifecycle()), null, null, new ygq(l8iVar, f04Var, hjzVar, continuation, (byte) 1), 3);
        }
    }

    public static /* synthetic */ void c(PlayPauseComponent playPauseComponent, l8i l8iVar, f04 f04Var) {
        hjz binding = playPauseComponent.getBinding();
        playPauseComponent.getClass();
        b(l8iVar, f04Var, binding);
    }

    private final hjz getBinding() {
        Object value = this.b.getValue();
        value.getClass();
        return (hjz) value;
    }

    private final void setupForPreview(hjz hjzVar) {
        f04 f04Var = new f04("Title", "Subtitle", new zgq("ContentDescription Play", R.drawable.ic_denali_play, new ryp((byte) 10)), new zgq("ContentDescription Pause", R.drawable.ic_denali_pause, new ryp((byte) 11)));
        f04Var.e(true);
        b(var.j, f04Var, hjzVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayPauseComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayPauseComponent(Context context) {
        this(context, null, 6);
        context.getClass();
    }
}
