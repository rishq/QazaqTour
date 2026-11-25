package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ffo implements hoi {
    public final lwo b;
    public final hoi c;
    public int d;
    public int e;
    public int f;
    public byte g;
    public byte h;

    public ffo(lwo lwoVar, lwo lwoVar2, hoi hoiVar) {
        lwoVar.getClass();
        this.b = lwoVar2;
        this.c = hoiVar;
        this.d = lwoVar.c;
        this.e = lwoVar.d;
        this.f = lwoVar.b;
        this.g = (byte) 1;
        this.h = (byte) 1;
    }

    @Override // defpackage.hoi
    public final void l(int i, int i2) {
        int i3 = this.f;
        hoi hoiVar = this.c;
        if (i >= i3 && this.h != 2) {
            int iMin = Math.min(i2, this.e);
            if (iMin > 0) {
                this.h = (byte) 3;
                hoiVar.o(this.d + i, iMin, bg9.PLACEHOLDER_TO_ITEM);
                this.e -= iMin;
            }
            int i4 = i2 - iMin;
            if (i4 > 0) {
                hoiVar.l(i + iMin + this.d, i4);
            }
        } else if (i <= 0 && this.g != 2) {
            int iMin2 = Math.min(i2, this.d);
            if (iMin2 > 0) {
                this.g = (byte) 3;
                hoiVar.o((0 - iMin2) + this.d, iMin2, bg9.PLACEHOLDER_TO_ITEM);
                this.d -= iMin2;
            }
            int i5 = i2 - iMin2;
            if (i5 > 0) {
                hoiVar.l(this.d, i5);
            }
        } else {
            hoiVar.l(i + this.d, i2);
        }
        this.f += i2;
    }

    @Override // defpackage.hoi
    public final void m(int i, int i2) {
        int i3;
        int i4 = i + i2;
        int i5 = this.f;
        lwo lwoVar = this.b;
        hoi hoiVar = this.c;
        if (i4 >= i5 && this.h != 3) {
            int iMin = Math.min(lwoVar.d - this.e, i2);
            i3 = iMin >= 0 ? iMin : 0;
            int i6 = i2 - i3;
            if (i3 > 0) {
                this.h = (byte) 2;
                hoiVar.o(this.d + i, i3, bg9.ITEM_TO_PLACEHOLDER);
                this.e += i3;
            }
            if (i6 > 0) {
                hoiVar.m(i + i3 + this.d, i6);
            }
        } else if (i <= 0 && this.g != 3) {
            int iMin2 = Math.min(lwoVar.c - this.d, i2);
            i3 = iMin2 >= 0 ? iMin2 : 0;
            int i7 = i2 - i3;
            if (i7 > 0) {
                hoiVar.m(this.d, i7);
            }
            if (i3 > 0) {
                this.g = (byte) 2;
                hoiVar.o(this.d, i3, bg9.ITEM_TO_PLACEHOLDER);
                this.d += i3;
            }
        } else {
            hoiVar.m(i + this.d, i2);
        }
        this.f -= i2;
    }

    @Override // defpackage.hoi
    public final void o(int i, int i2, Object obj) {
        this.c.o(i + this.d, i2, obj);
    }

    @Override // defpackage.hoi
    public final void q(int i, int i2) {
        int i3 = this.d;
        this.c.q(i + i3, i2 + i3);
    }
}
