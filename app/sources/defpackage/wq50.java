package defpackage;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wq50 {
    public final int b;
    public final int c;
    public final LinkedList a = new LinkedList();
    public final mr50 d = new mr50();

    public wq50(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public final void a() {
        while (true) {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                return;
            }
            br50 br50Var = (br50) linkedList.getFirst();
            g470.A.getClass();
            if (System.currentTimeMillis() - br50Var.d < this.c) {
                return;
            }
            mr50 mr50Var = this.d;
            mr50Var.f++;
            mr50Var.b.c++;
            linkedList.remove();
        }
    }
}
