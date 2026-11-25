package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lb3 extends mxy {
    public final short c;
    public final short d;

    public lb3(mxy mxyVar, int i, int i2) {
        super(mxyVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // defpackage.mxy
    public final void a(ac3 ac3Var, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.d;
            if (i >= s) {
                return;
            }
            if (i == 0 || (i == 31 && s <= 62)) {
                ac3Var.b(31, 5);
                if (s > 62) {
                    ac3Var.b(s - 31, 16);
                } else if (i == 0) {
                    ac3Var.b(Math.min((int) s, 31), 5);
                } else {
                    ac3Var.b(s - 31, 5);
                }
            }
            ac3Var.b(bArr[this.c + i], 8);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        short s = this.c;
        sb.append((int) s);
        sb.append("::");
        sb.append((s + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
