package defpackage;

import android.content.Context;
import android.text.Html;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import com.qazaqtour.infra.ui.utilities.SpannableExtensionsKt$handleUrlClicks$1$2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class khx extends vb3 {
    public final spc e;
    public final mnc f;
    public final a g;
    public final int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public khx(spc spcVar, mnc mncVar, a aVar, int i, long j) {
        super(j);
        mncVar.getClass();
        this.e = spcVar;
        this.f = mncVar;
        this.g = aVar;
        this.h = i;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ioc iocVar = (ioc) dj20Var;
        iocVar.getClass();
        View view = iocVar.d;
        view.getContext();
        TextView textView = iocVar.s;
        Spanned spannedFromHtml = Html.fromHtml(this.e.c, 0);
        spannedFromHtml.getClass();
        Spannable spannable = (Spannable) spannedFromHtml;
        Context context = view.getContext();
        context.getClass();
        lqw lqwVar = new lqw(this, (byte) 7);
        Object[] spans = spannable.getSpans(0, spannable.length(), URLSpan.class);
        spans.getClass();
        for (Object obj : spans) {
            URLSpan uRLSpan = (URLSpan) obj;
            spannable.setSpan(new uvw((byte) 0, uRLSpan, lqwVar), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 17);
            spannable.setSpan(new SpannableExtensionsKt$handleUrlClicks$1$2(context, R.style.DenaliText_Heading300), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 17);
            spannable.removeSpan(uRLSpan);
        }
        textView.setText(spannable);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_subheader;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        khx khxVar = ub3Var instanceof khx ? (khx) ub3Var : null;
        return Intrinsics.f(khxVar != null ? khxVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = ioc.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        ioc iocVar = (ioc) ek20.c(null, view, R.layout.feed_subheader);
        iocVar.getClass();
        return iocVar;
    }
}
