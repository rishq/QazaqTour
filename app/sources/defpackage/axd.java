package defpackage;

import android.view.View;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class axd implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public sb60 c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        OnClickBytecodeEntrypoint.onClick(view);
        switch (b) {
            case 0:
                sb60 sb60Var = this.c;
                sb60Var.getClass();
                view.getClass();
                ac10 ac10Var = (ac10) sb60Var.c;
                ac10Var.g.k(new an20(true, true != ac10Var.c.e()));
                break;
            case 1:
                sb60 sb60Var2 = this.c;
                sb60Var2.getClass();
                view.getClass();
                ac10 ac10Var2 = (ac10) sb60Var2.c;
                ac10Var2.g.k(new an20(false, ac10Var2.c.e()));
                break;
            default:
                sb60 sb60Var3 = this.c;
                sb60Var3.getClass();
                view.getClass();
                ac10 ac10Var3 = (ac10) sb60Var3.c;
                an20 an20Var = (an20) ac10Var3.g.d();
                if (an20Var != null) {
                    ln1.D0(ac10Var3.d.h0(an20Var.a).E(ac10Var3.e).w(ac10Var3.f), "UnitsFragmentViewModel", null, new h0x(ac10Var3, (byte) 29), new tc00(ac10Var3, (byte) 10), 2);
                }
                break;
        }
    }
}
