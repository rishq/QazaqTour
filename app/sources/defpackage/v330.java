package defpackage;

import android.view.View;
import android.view.Window;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v330 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f04 c;

    public /* synthetic */ v330(f04 f04Var, byte b) {
        this.b = b;
        this.c = f04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        f04 f04Var = this.c;
        switch (b) {
            case 0:
                f04Var.b = false;
                ((awt) p47.a.getValue()).a.remove((w330) f04Var.i);
                Iterator it = CollectionsKt.M0(((LinkedHashMap) f04Var.g).keySet()).iterator();
                while (it.hasNext()) {
                    f04Var.j((Window) it.next());
                }
                break;
            default:
                f04Var.b = true;
                xvh xvhVar = p47.a;
                ((awt) xvhVar.getValue()).a.add((w330) f04Var.i);
                Iterator it2 = CollectionsKt.M0(((awt) xvhVar.getValue()).b).iterator();
                while (it2.hasNext()) {
                    f04Var.c((View) it2.next());
                }
                break;
        }
    }
}
