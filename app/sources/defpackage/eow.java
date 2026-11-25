package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.alltrails.alltrails.R;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eow extends m73 {
    public static final /* synthetic */ int u = 0;
    public final i94 t;

    public eow(ViewGroup viewGroup, View view, swf swfVar) {
        super(viewGroup.getContext(), viewGroup, view, swfVar);
        int i = R.id.guideline;
        if (((Guideline) h7z.a(view, R.id.guideline)) != null) {
            i = R.id.saveIcon;
            if (((ImageView) h7z.a(view, R.id.saveIcon)) != null) {
                i = R.id.snackBarAction;
                TextView textView = (TextView) h7z.a(view, R.id.snackBarAction);
                if (textView != null) {
                    i = R.id.snackBarText;
                    TextView textView2 = (TextView) h7z.a(view, R.id.snackBarText);
                    if (textView2 != null) {
                        this.t = new i94((MaterialCardView) view, textView, textView2, (byte) 10);
                        return;
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        throw null;
    }

    public final void n(View.OnClickListener onClickListener) {
        ((TextView) this.t.d).setOnClickListener(onClickListener);
    }

    public final void o(String str) {
        str.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        UnderlineSpan underlineSpan = new UnderlineSpan();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(underlineSpan, length, spannableStringBuilder.length(), 17);
        ((TextView) this.t.d).setText(spannableStringBuilder);
    }

    public final void p(eu euVar) {
        ((TextView) this.t.c).setOnClickListener(euVar);
    }

    public final void q(SpannableStringBuilder spannableStringBuilder) {
        ((TextView) this.t.c).setText(spannableStringBuilder);
    }
}
