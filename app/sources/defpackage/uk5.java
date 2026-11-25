package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uk5 extends uf3 {
    public final boolean d;

    public uk5(vxg vxgVar, boolean z) {
        super(vxgVar);
        this.d = z;
    }

    @Override // defpackage.uf3
    public final void i(byte b) {
        if (this.d) {
            u510 u510Var = v510.c;
            p(String.valueOf(b & 255));
        } else {
            u510 u510Var2 = v510.c;
            n(String.valueOf(b & 255));
        }
    }

    @Override // defpackage.uf3
    public final void k(int i) {
        if (this.d) {
            e610 e610Var = f610.c;
            p(Integer.toUnsignedString(i));
        } else {
            e610 e610Var2 = f610.c;
            n(Integer.toUnsignedString(i));
        }
    }

    @Override // defpackage.uf3
    public final void m(long j) {
        if (this.d) {
            k610 k610Var = l610.c;
            p(Long.toUnsignedString(j));
        } else {
            k610 k610Var2 = l610.c;
            n(Long.toUnsignedString(j));
        }
    }

    @Override // defpackage.uf3
    public final void o(short s) {
        if (this.d) {
            t610 t610Var = u610.c;
            p(String.valueOf(s & 65535));
        } else {
            t610 t610Var2 = u610.c;
            n(String.valueOf(s & 65535));
        }
    }
}
