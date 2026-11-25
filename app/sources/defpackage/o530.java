package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o530 implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o530(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                p530 p530Var = (p530) obj2;
                View view = (View) obj;
                int i = p530Var.v - 1;
                p530Var.v = i;
                if (i == 0) {
                    WeakHashMap weakHashMap = tj20.a;
                    lj20.c(view, null);
                    o430.a(view, null);
                    view.removeOnAttachStateChangeListener(p530Var.w);
                }
                break;
            default:
                ((pp00) obj2).i.remove((ip00) obj);
                break;
        }
    }
}
