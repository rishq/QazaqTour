package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g48 implements dor {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g48(p28 p28Var, p61 p61Var, int i, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = i;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        byte b2 = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                if (b2 == 0) {
                    return new nx7(this, (byte) 6);
                }
                if (b2 == 1) {
                    return new ox7(this, (byte) 6);
                }
                if (b2 == 2) {
                    return new px7(this, (byte) 6);
                }
                if (b2 == 3) {
                    return new sum(oo3.r(cn1.c(0, 0, null, 7)), p28Var.X(), (xak) p28Var.la.get(), (ti00) p28Var.r5.get());
                }
                r82.g(b2);
                return null;
            default:
                if (b2 == 0) {
                    return new nx7(this, (byte) 7);
                }
                if (b2 == 1) {
                    return new ox7(this, (byte) 7);
                }
                if (b2 == 2) {
                    return new px7(this, (byte) 7);
                }
                if (b2 == 3) {
                    return new sum(oo3.r(cn1.c(0, 0, null, 7)), p28Var.X(), (xak) p28Var.la.get(), (ti00) p28Var.r5.get());
                }
                r82.g(b2);
                return null;
        }
    }
}
