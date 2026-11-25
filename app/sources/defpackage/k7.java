package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k7 extends ClickableSpan {
    public final int b;
    public final b8 c;
    public final int d;

    public k7(int i, b8 b8Var, int i2) {
        this.b = i;
        this.c = b8Var;
        this.d = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.b);
        this.c.a.performAction(this.d, bundle);
    }
}
