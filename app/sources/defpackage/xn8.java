package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xn8 implements znk {
    public final /* synthetic */ byte b;
    public final znk c;
    public final Enum d;
    public final Enum e;

    public /* synthetic */ xn8(znk znkVar, Enum r2, Enum r3, byte b) {
        this.b = b;
        this.c = znkVar;
        this.d = r2;
        this.e = r3;
    }

    @Override // defpackage.znk
    public final int B(int i) {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.B(i);
    }

    @Override // defpackage.znk
    public final int G(int i) {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.G(i);
    }

    @Override // defpackage.znk
    public final int M(int i) {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.M(i);
    }

    @Override // defpackage.znk
    public final jdq S(long j) {
        switch (this.b) {
            case 0:
                fzg fzgVar = (fzg) this.e;
                fzg fzgVar2 = fzg.Width;
                bzg bzgVar = (bzg) this.d;
                znk znkVar = this.c;
                if (fzgVar == fzgVar2) {
                    return new m5d(bzgVar == bzg.Max ? znkVar.M(b96.g(j)) : znkVar.G(b96.g(j)), b96.c(j) ? b96.g(j) : 32767, (byte) 0);
                }
                return new m5d(b96.d(j) ? b96.h(j) : 32767, bzgVar == bzg.Max ? znkVar.c(b96.h(j)) : znkVar.B(b96.h(j)), (byte) 0);
            case 1:
                zok zokVar = (zok) this.e;
                zok zokVar2 = zok.Width;
                yok yokVar = (yok) this.d;
                znk znkVar2 = this.c;
                if (zokVar == zokVar2) {
                    return new m5d(yokVar == yok.Max ? znkVar2.M(b96.g(j)) : znkVar2.G(b96.g(j)), b96.c(j) ? b96.g(j) : 32767, (byte) 1);
                }
                return new m5d(b96.d(j) ? b96.h(j) : 32767, yokVar == yok.Max ? znkVar2.c(b96.h(j)) : znkVar2.B(b96.h(j)), (byte) 1);
            default:
                b5n b5nVar = (b5n) this.e;
                b5n b5nVar2 = b5n.Width;
                a5n a5nVar = (a5n) this.d;
                znk znkVar3 = this.c;
                if (b5nVar == b5nVar2) {
                    return new m5d(a5nVar == a5n.Max ? znkVar3.M(b96.g(j)) : znkVar3.G(b96.g(j)), b96.c(j) ? b96.g(j) : 32767, (byte) 2);
                }
                return new m5d(b96.d(j) ? b96.h(j) : 32767, a5nVar == a5n.Max ? znkVar3.c(b96.h(j)) : znkVar3.B(b96.h(j)), (byte) 2);
        }
    }

    @Override // defpackage.znk
    public final int c(int i) {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.c(i);
    }

    @Override // defpackage.znk
    public final Object r() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.r();
    }
}
