package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cbn extends vb3 {
    public final Context e;
    public final uan f;
    public final l8i g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbn(Context context, uan uanVar, l8i l8iVar) {
        super(uanVar.b);
        context.getClass();
        l8iVar.getClass();
        this.e = context;
        this.f = uanVar;
        this.g = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        abn abnVar = (abn) dj20Var;
        abnVar.getClass();
        bbn bbnVar = (bbn) abnVar;
        bbnVar.u = this.f;
        synchronized (bbnVar) {
            bbnVar.w |= 1;
        }
        bbnVar.m(21);
        bbnVar.p();
        TextView textView = abnVar.s;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        uan uanVar = this.f;
        String str = uanVar.d;
        String str2 = uanVar.e;
        Context context = this.e;
        int iY = j740.y(R.attr.denaliColorTextPrimary, context);
        int iY2 = j740.y(R.attr.denaliColorTextLinkPrimary, context);
        spannableStringBuilder.append((CharSequence) CollectionsKt.b0(iz4.j(str, str2), ServerSentEventKt.SPACE, null, null, null, 62));
        waj.L(spannableStringBuilder, StringsKt.R(spannableStringBuilder, str, 0, false, 6), str.length() + StringsKt.R(spannableStringBuilder, str, 0, false, 6), new TextAppearanceSpan(context, R.attr.denaliParagraph100), new ForegroundColorSpan(iY));
        tck tckVar = new tck(this, (byte) 24);
        str2.getClass();
        String string = spannableStringBuilder.toString();
        string.getClass();
        if (StringsKt.L(string, str2, false)) {
            z15 z15Var = new z15(tckVar, (byte) 3);
            int iR = StringsKt.R(spannableStringBuilder, str2, 0, false, 6);
            spannableStringBuilder.setSpan(z15Var, iR, str2.length() + iR, 33);
        }
        waj.L(spannableStringBuilder, StringsKt.R(spannableStringBuilder, str2, 0, false, 6), str2.length() + StringsKt.R(spannableStringBuilder, str2, 0, false, 6), new TextAppearanceSpan(context, R.attr.denaliLinkPrimarySmall), new StyleSpan(1), new ForegroundColorSpan(iY2));
        textView.setText(spannableStringBuilder);
        abnVar.s.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_settings_disabled;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        cbn cbnVar = ub3Var instanceof cbn ? (cbn) ub3Var : null;
        return Intrinsics.f(cbnVar != null ? cbnVar.f : null, this.f);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = abn.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        abn abnVar = (abn) ek20.c(null, view, R.layout.notification_settings_disabled);
        s7j.U(abnVar, this.g);
        return abnVar;
    }
}
