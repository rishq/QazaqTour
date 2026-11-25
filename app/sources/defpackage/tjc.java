package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tjc implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public xjc c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                this.c.h(view);
                break;
            default:
                this.c.i(view);
                break;
        }
    }
}
