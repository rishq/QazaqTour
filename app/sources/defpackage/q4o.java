package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q4o implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final byte c;
    public final Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q4o(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        byte b2 = this.c;
        Object obj = this.d;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                ((o4o) obj).a(b2);
                break;
            default:
                ((p4o) obj).a(b2);
                break;
        }
    }
}
