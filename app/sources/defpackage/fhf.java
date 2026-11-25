package defpackage;

import android.os.Build;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fhf {
    public final swp a;
    public Function0 b;

    public fhf(swp swpVar, vo5 vo5Var) {
        this.a = swpVar;
    }

    public final void a(Function0 function0) {
        this.b = function0;
        if (Build.VERSION.SDK_INT >= 29) {
            swp swpVar = this.a;
            String str = swpVar.e;
            jwp jwpVar = swpVar.b;
            boolean z = false;
            if (!jwpVar.a() && szr.n(swpVar.j, str) == -1) {
                z = true;
            }
            szr.S(swp.e(swpVar.a), str);
            tyr tyrVar = tyr.a;
            jwpVar.a();
            if (z) {
                swpVar.j(tyrVar, tyrVar, (8 & 4) == 0, zwp.Unknown);
                return;
            }
        }
        Function0 function1 = this.b;
        if (function1 != null) {
            function1.invoke();
        }
        this.b = null;
    }

    public final void b(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        this.a.h(strArr, iArr);
        Function0 function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
        this.b = null;
    }
}
