package defpackage;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class phh extends n7l implements ohh {
    public Function1 p;
    public Function1 q;

    @Override // defpackage.ohh
    public final boolean X(KeyEvent keyEvent) {
        Function1 function1 = this.q;
        if (function1 != null) {
            return ((Boolean) function1.invoke(ihh.a(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.ohh
    public final boolean i0(KeyEvent keyEvent) {
        Function1 function1 = this.p;
        if (function1 != null) {
            return ((Boolean) function1.invoke(ihh.a(keyEvent))).booleanValue();
        }
        return false;
    }
}
