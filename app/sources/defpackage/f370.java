package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f370 extends FrameLayout implements View.OnClickListener {
    public final ImageButton b;
    public final eu30 c;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f370(android.content.Context r7, defpackage.g270 r8, defpackage.eu30 r9) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f370.<init>(android.content.Context, g270, eu30):void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        eu30 eu30Var = this.c;
        if (eu30Var != null) {
            eu30Var.x = (byte) 2;
            eu30Var.c.finish();
        }
    }
}
