package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uvw extends ClickableSpan {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uvw(byte b, Object obj, Function1 function1) {
        this.b = b;
        this.c = function1;
        this.d = obj;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        byte b = this.b;
        Object obj = this.d;
        Function1 function1 = this.c;
        OnClickBytecodeEntrypoint.onClick(view);
        view.getClass();
        switch (b) {
            case 0:
                String url = ((URLSpan) obj).getURL();
                url.getClass();
                ((lqw) function1).invoke(url);
                break;
            case 1:
                if (function1 != null) {
                    function1.invoke(Long.valueOf(((aox) obj).b));
                }
                break;
            default:
                if (function1 != null) {
                    function1.invoke(new v30(((box) obj).b));
                }
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.b) {
            case 1:
                textPaint.getClass();
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            default:
                super.updateDrawState(textPaint);
                break;
        }
    }
}
