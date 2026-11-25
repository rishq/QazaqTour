package androidx.media3.ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import defpackage.hqh;
import defpackage.nox;
import defpackage.p74;
import defpackage.q130;
import defpackage.qfu;
import defpackage.szi;
import defpackage.v74;
import defpackage.wz6;
import defpackage.yz6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class SubtitleView extends FrameLayout {
    public List b;
    public v74 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g;
    public int h;
    public nox i;
    public View j;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = Collections.EMPTY_LIST;
        this.c = v74.g;
        this.d = 0.0533f;
        this.e = 0.08f;
        this.f = true;
        this.g = true;
        p74 p74Var = new p74(context, 0);
        this.i = p74Var;
        this.j = p74Var;
        addView(p74Var);
        this.h = 1;
    }

    private List<yz6> getCuesWithStylingPreferencesApplied() {
        if (this.f && this.g) {
            return this.b;
        }
        ArrayList arrayList = new ArrayList(this.b.size());
        for (int i = 0; i < this.b.size(); i++) {
            wz6 wz6VarA = ((yz6) this.b.get(i)).a();
            if (!this.f) {
                wz6VarA.n = false;
                CharSequence charSequenceValueOf = wz6VarA.a;
                if (charSequenceValueOf instanceof Spanned) {
                    if (!(charSequenceValueOf instanceof Spannable)) {
                        charSequenceValueOf = SpannableString.valueOf(charSequenceValueOf);
                        wz6VarA.a = charSequenceValueOf;
                        wz6VarA.b = null;
                    }
                    charSequenceValueOf.getClass();
                    Spannable spannable = (Spannable) charSequenceValueOf;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof hqh)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                szi.V(wz6VarA);
            } else if (!this.g) {
                szi.V(wz6VarA);
            }
            arrayList.add(wz6VarA.a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private v74 getUserCaptionStyle() {
        CaptioningManager captioningManager;
        boolean zIsInEditMode = isInEditMode();
        v74 v74Var = v74.g;
        if (zIsInEditMode || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return v74Var;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        return new v74(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
    }

    private <T extends View & nox> void setView(T t) {
        removeView(this.j);
        View view = this.j;
        if (view instanceof q130) {
            ((q130) view).c.destroy();
        }
        this.j = t;
        this.i = t;
        addView(t);
    }

    public final void a() {
        setStyle(getUserCaptionStyle());
    }

    public final void b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public final void c() {
        this.i.a(getCuesWithStylingPreferencesApplied(), this.c, this.d, this.e);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.g = z;
        c();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f = z;
        c();
    }

    public void setBottomPaddingFraction(float f) {
        this.e = f;
        c();
    }

    public void setCues(List<yz6> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.b = list;
        c();
    }

    public void setFractionalTextSize(float f) {
        this.d = f;
        c();
    }

    public void setStyle(v74 v74Var) {
        this.c = v74Var;
        c();
    }

    public void setViewType(int i) {
        if (this.h == i) {
            return;
        }
        if (i == 1) {
            setView(new p74(getContext(), 0));
        } else {
            if (i != 2) {
                qfu.e();
                return;
            }
            setView(new q130(getContext()));
        }
        this.h = i;
    }

    public SubtitleView(Context context) {
        this(context, null);
    }
}
