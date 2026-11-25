package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d93 implements hoi {
    public final hoi b;
    public byte c = 0;
    public int d = -1;
    public int e = -1;
    public Object f = null;

    public d93(hoi hoiVar) {
        this.b = hoiVar;
    }

    public final void a() {
        byte b = this.c;
        if (b == 0) {
            return;
        }
        hoi hoiVar = this.b;
        if (b == 1) {
            hoiVar.l(this.d, this.e);
        } else if (b == 2) {
            hoiVar.m(this.d, this.e);
        } else if (b == 3) {
            hoiVar.o(this.d, this.e, this.f);
        }
        this.f = null;
        this.c = (byte) 0;
    }

    @Override // defpackage.hoi
    public final void l(int i, int i2) {
        int i3;
        if (this.c == 1 && i >= (i3 = this.d)) {
            int i4 = this.e;
            if (i <= i3 + i4) {
                this.e = i4 + i2;
                this.d = Math.min(i, i3);
                return;
            }
        }
        a();
        this.d = i;
        this.e = i2;
        this.c = (byte) 1;
    }

    @Override // defpackage.hoi
    public final void m(int i, int i2) {
        int i3;
        if (this.c == 2 && (i3 = this.d) >= i && i3 <= i + i2) {
            this.e += i2;
            this.d = i;
        } else {
            a();
            this.d = i;
            this.e = i2;
            this.c = (byte) 2;
        }
    }

    @Override // defpackage.hoi
    public final void o(int i, int i2, Object obj) {
        int i3;
        int i4;
        int i5;
        if (this.c == 3 && i <= (i4 = this.e + (i3 = this.d)) && (i5 = i + i2) >= i3 && this.f == obj) {
            this.d = Math.min(i, i3);
            this.e = Math.max(i4, i5) - this.d;
            return;
        }
        a();
        this.d = i;
        this.e = i2;
        this.f = obj;
        this.c = (byte) 3;
    }

    @Override // defpackage.hoi
    public final void q(int i, int i2) {
        a();
        this.b.q(i, i2);
    }
}
