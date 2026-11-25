package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnLongClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n8f implements View.OnLongClickListener {
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        OnLongClickBytecodeEntrypoint.onLongClick(view);
        return false;
    }
}
