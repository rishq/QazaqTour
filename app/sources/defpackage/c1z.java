package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c1z implements View.OnClickListener {
    public final gc b;
    public final /* synthetic */ e1z c;

    public c1z(e1z e1zVar) {
        this.c = e1zVar;
        Context context = e1zVar.a.getContext();
        CharSequence charSequence = e1zVar.h;
        gc gcVar = new gc();
        gcVar.e = 4096;
        gcVar.g = 4096;
        gcVar.l = null;
        gcVar.m = null;
        gcVar.n = false;
        gcVar.o = false;
        gcVar.p = 16;
        gcVar.i = context;
        gcVar.a = charSequence;
        this.b = gcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        e1z e1zVar = this.c;
        Window.Callback callback = e1zVar.k;
        if (callback == null || !e1zVar.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.b);
    }
}
