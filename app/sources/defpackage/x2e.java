package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x2e implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ View c;

    public /* synthetic */ x2e(View view, byte b) {
        this.b = b;
        this.c = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Window window;
        byte b = this.b;
        View view = this.c;
        switch (b) {
            case 0:
                return j61.g(view, (gj9) obj);
            case 1:
                ((gj9) obj).getClass();
                Context context = view.getContext();
                context.getClass();
                mk1 mk1VarA = p0n.a(context);
                n530 n530Var = (mk1VarA == null || (window = mk1VarA.getWindow()) == null) ? null : new n530(window, view);
                Boolean boolValueOf = n530Var != null ? Boolean.valueOf(n530Var.a.d()) : null;
                if (n530Var != null) {
                    n530Var.b(false);
                }
                return new wx2(boolValueOf, n530Var, (byte) 5);
            default:
                as9 as9Var = (as9) obj;
                as9Var.getClass();
                as9Var.b = view;
                return Unit.a;
        }
    }
}
