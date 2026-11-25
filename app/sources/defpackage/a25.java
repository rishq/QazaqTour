package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a25 extends vb3 {
    public final d25 e;
    public final Context f;
    public final qdw g;

    public a25(d25 d25Var, Context context, qdw qdwVar) {
        super(jys.m555hashCodeimpl(d25Var.a.m626getIdDKY8Xjw()));
        this.e = d25Var;
        this.f = context;
        this.g = qdwVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        m7 m7Var;
        b25 b25Var = (b25) dj20Var;
        b25Var.getClass();
        c25 c25Var = (c25) b25Var;
        c25Var.v = this.e;
        synchronized (c25Var) {
            c25Var.A |= 1;
        }
        c25Var.m(3);
        c25Var.p();
        ri1 ri1Var = ri1.a;
        Context context = this.f;
        ri1Var.getClass();
        String str = new oeg(ri1.a(context), d6e.j(this.e.a.getAuthor().getRemoteId(), "v3/profile_photos/", "/image"), heg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
        ImageView imageView = b25Var.s;
        imageView.getClass();
        oy2.y(imageView, str, lv3.b);
        TextView textView = b25Var.t;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        d25 d25Var = this.e;
        String fullName = rx10.getFullName(d25Var.a.getAuthor());
        String text = d25Var.a.getText();
        String timestampMessage = d25Var.a.getTimestampMessage();
        spannableStringBuilder.append((CharSequence) CollectionsKt.b0(iz4.j(fullName, text, timestampMessage), ServerSentEventKt.SPACE, null, null, null, 62));
        int length = fullName.length();
        z15 z15Var = new z15(this, (byte) 0);
        Context context2 = this.f;
        waj.L(spannableStringBuilder, 0, length, z15Var, new TextAppearanceSpan(context2, R.style.DenaliText_TextBold200));
        waj.L(spannableStringBuilder, StringsKt.R(spannableStringBuilder, text, 0, false, 6), text.length() + StringsKt.R(spannableStringBuilder, text, 0, false, 6), new TextAppearanceSpan(context2, R.style.DenaliText_Text200));
        if (timestampMessage != null) {
            waj.L(spannableStringBuilder, StringsKt.V(spannableStringBuilder, timestampMessage, 0, 6), timestampMessage.length() + StringsKt.V(spannableStringBuilder, timestampMessage, 0, 6), new TextAppearanceSpan(context2, R.style.DenaliText_Text200_Secondary));
        }
        textView.setText(spannableStringBuilder);
        b25Var.t.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView2 = b25Var.t;
        View.AccessibilityDelegate accessibilityDelegateD = tj20.d(textView2);
        if (accessibilityDelegateD == null) {
            m7Var = null;
        } else {
            m7Var = accessibilityDelegateD instanceof l7 ? ((l7) accessibilityDelegateD).a : new m7(accessibilityDelegateD);
        }
        if (m7Var == null) {
            m7Var = new m7();
        }
        tj20.o(textView2, m7Var);
        TextView textView3 = b25Var.u;
        Context context3 = this.f;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (this.e.a.getCanDelete()) {
            String string = context3.getString(R.string.delete);
            string.getClass();
            spannableStringBuilder2.append((CharSequence) string);
            waj.L(spannableStringBuilder2, 0, string.length(), new TextAppearanceSpan(context3, R.style.DenaliText_Text100), new UnderlineSpan());
        }
        textView3.setText(spannableStringBuilder2);
        final in3 in3Var = new in3(this, (byte) 7);
        boolean z = this.e.f;
        View view = b25Var.d;
        if (!z) {
            view.setForeground(null);
        } else {
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: x15
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    view2.getClass();
                    evg.U(view2, 8388613, in3Var);
                    return true;
                }
            });
            b25Var.t.setOnLongClickListener(new y15());
        }
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.comment_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return (ub3Var instanceof a25) && Intrinsics.f(((a25) ub3Var).e.a, this.e.a);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = b25.w;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        b25 b25Var = (b25) ek20.c(null, view, R.layout.comment_item);
        b25Var.getClass();
        return b25Var;
    }
}
