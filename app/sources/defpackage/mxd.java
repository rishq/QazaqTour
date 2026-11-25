package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mxd implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public tb60 c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                tb60 tb60Var = this.c;
                tb60Var.getClass();
                view.getClass();
                ivv ivvVar = (ivv) tb60Var.c;
                hpr hprVar = ivvVar.g;
                ivvVar.d.getClass();
                hprVar.g(new l4o((byte) 1));
                break;
            default:
                tb60 tb60Var2 = this.c;
                tb60Var2.getClass();
                view.getClass();
                ivv ivvVar2 = (ivv) tb60Var2.c;
                hpr hprVar2 = ivvVar2.g;
                ivvVar2.d.getClass();
                hprVar2.g(new l4o((byte) 0));
                break;
        }
    }
}
