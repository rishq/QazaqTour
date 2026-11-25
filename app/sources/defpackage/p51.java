package defpackage;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p51 implements View.OnDragListener, np9 {
    public final pp9 a;
    public final o52 b;
    public final o51 c;

    public p51() {
        pp9 pp9Var = new pp9();
        pp9Var.r = 0L;
        this.a = pp9Var;
        this.b = new o52(0);
        this.c = new o51(this);
    }

    public final o51 a() {
        return this.c;
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        mpd mpdVar = new mpd((Object) dragEvent, (byte) 15);
        int action = dragEvent.getAction();
        o52 o52Var = this.b;
        pp9 pp9Var = this.a;
        switch (action) {
            case 1:
                zks zksVar = new zks();
                d0f.r(pp9Var, new op9(mpdVar, pp9Var, zksVar));
                boolean z = zksVar.b;
                h52 h52Var = new h52(o52Var);
                while (h52Var.hasNext()) {
                    ((pp9) h52Var.next()).g1();
                }
                return z;
            case 2:
                pp9Var.f1(mpdVar);
                return false;
            case 3:
                return pp9Var.c1();
            case 4:
                d0f.r(pp9Var, new gp(mpdVar, (byte) 18));
                o52Var.clear();
                return false;
            case 5:
                pp9Var.d1();
                return false;
            case 6:
                pp9Var.e1();
                return false;
            default:
                return false;
        }
    }
}
