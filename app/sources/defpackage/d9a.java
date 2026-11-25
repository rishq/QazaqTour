package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d9a implements c9a {
    public final int b;
    public int c = -1;
    public int d = -1;

    public d9a(int i) {
        this.b = i;
    }

    @Override // defpackage.c9a
    public final boolean b(CharSequence charSequence, int i, int i2, h510 h510Var) {
        int i3 = this.b;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.c = i;
        this.d = i2;
        return false;
    }

    @Override // defpackage.c9a
    public final Object a() {
        return this;
    }
}
