package defpackage;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wr8 implements Comparable {
    public final boolean b;
    public final boolean c;

    public wr8(a aVar, int i) {
        this.b = (aVar.e & 1) != 0;
        this.c = f63.n(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        wr8 wr8Var = (wr8) obj;
        return cd5.a.c(this.c, wr8Var.c).c(this.b, wr8Var.b).e();
    }
}
