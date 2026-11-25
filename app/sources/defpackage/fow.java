package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fow implements View.OnClickListener {
    public final /* synthetic */ i6c b;
    public final /* synthetic */ gow c;

    public fow(gow gowVar, i6c i6cVar) {
        this.c = gowVar;
        this.b = i6cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        this.b.onClick(view);
        this.c.c(1);
    }
}
