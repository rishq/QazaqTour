package androidx.compose.foundation;

import android.view.KeyEvent;
import defpackage.e78;
import defpackage.l7l;
import defpackage.lgl;
import defpackage.o7l;
import defpackage.put;
import defpackage.sig;
import defpackage.ta20;
import defpackage.tig;
import defpackage.wq60;
import defpackage.xgh;
import defpackage.xig;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final o7l a(o7l o7lVar, lgl lglVar, sig sigVar, boolean z, String str, put putVar, Function0 function0) {
        o7l o7lVarD;
        if (sigVar instanceof xig) {
            o7lVarD = new ClickableElement(lglVar, (xig) sigVar, false, z, str, putVar, function0);
        } else if (sigVar == null) {
            o7lVarD = new ClickableElement(lglVar, null, false, z, str, putVar, function0);
        } else {
            l7l l7lVar = l7l.b;
            o7lVarD = lglVar != null ? tig.a(l7lVar, lglVar, sigVar).d(new ClickableElement(lglVar, null, false, z, str, putVar, function0)) : e78.p(l7lVar, new a(sigVar, z, str, putVar, function0));
        }
        return o7lVar.d(o7lVarD);
    }

    public static /* synthetic */ o7l b(o7l o7lVar, lgl lglVar, sig sigVar, boolean z, String str, put putVar, Function0 function0, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        return a(o7lVar, lglVar, sigVar, z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : putVar, function0);
    }

    public static o7l c(o7l o7lVar, boolean z, String str, put putVar, Function0 function0, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return o7lVar.d(new ClickableElement(null, null, true, z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : putVar, function0));
    }

    public static o7l d(o7l o7lVar, lgl lglVar, Function0 function0) {
        return o7lVar.d(new CombinedClickableElement(lglVar, null, null, function0, null, false));
    }

    public static o7l e(o7l o7lVar, String str, String str2, Function0 function0, Function0 function1) {
        return o7lVar.d(new CombinedClickableElement(null, str, str2, function1, function0, true));
    }

    public static final boolean f(KeyEvent keyEvent) {
        long jG = ta20.G(keyEvent);
        int i = xgh.S;
        return xgh.a(jG, wq60.u()) || xgh.a(jG, wq60.A()) || xgh.a(jG, wq60.B()) || xgh.a(jG, wq60.I());
    }
}
