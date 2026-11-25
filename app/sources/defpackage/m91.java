package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m91 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ r91 c;

    public /* synthetic */ m91(r91 r91Var, byte b) {
        this.b = b;
        this.c = r91Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        r91 r91Var = this.c;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj;
                View view = r91Var.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new k31(function0, (byte) 1));
                    }
                }
                return Unit.a;
            case 1:
                ActionMode actionMode = r91Var.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return Unit.a;
            case 2:
                ActionMode actionMode2 = r91Var.h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return Unit.a;
            default:
                r91Var.e.e();
                return new ik(r91Var, (byte) 4);
        }
    }
}
