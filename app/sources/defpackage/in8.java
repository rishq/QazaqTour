package defpackage;

import androidx.appcompat.widget.ActionBarContextView;
import androidx.media3.common.a;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class in8 implements qm20 {
    public static final int[] d = {8, 13, 11, 2, 0, 1, 7};
    public boolean a;
    public byte b;
    public Object c;

    public static void d(int i, ArrayList arrayList) {
        int i2 = 0;
        while (true) {
            if (i2 >= 7) {
                i2 = -1;
                break;
            } else if (d[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    @Override // defpackage.qm20
    public void a() {
        this.a = true;
    }

    @Override // defpackage.qm20
    public void b() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    @Override // defpackage.qm20
    public void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.g = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    public a e(a aVar) {
        if (!this.a || !((ir5) this.c).i(aVar)) {
            return aVar;
        }
        nud nudVarA = aVar.a();
        String str = aVar.l;
        nudVarA.o = b4l.n("application/x-media3-cues");
        nudVarA.P = ((ir5) this.c).c(aVar);
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.p);
        sb.append(str != null ? ServerSentEventKt.SPACE.concat(str) : "");
        nudVarA.k = sb.toString();
        nudVarA.t = Long.MAX_VALUE;
        return new a(nudVarA);
    }
}
