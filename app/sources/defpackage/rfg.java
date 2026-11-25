package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rfg extends v3 {
    public final d5 c;
    public final int d;
    public final int e;

    public rfg(d5 d5Var, int i, int i2) {
        this.c = d5Var;
        this.d = i;
        j740.s(i, i2, d5Var.size());
        this.e = i2 - i;
    }

    @Override // defpackage.x1
    public final int d() {
        return this.e;
    }

    @Override // java.util.List
    public final Object get(int i) {
        j740.q(i, this.e);
        return this.c.get(this.d + i);
    }

    @Override // defpackage.v3, java.util.List
    public final List subList(int i, int i2) {
        j740.s(i, i2, this.e);
        int i3 = this.d;
        return new rfg(this.c, i + i3, i3 + i2);
    }
}
