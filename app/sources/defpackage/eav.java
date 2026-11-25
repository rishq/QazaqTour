package defpackage;

import io.ktor.util.cio.ByteBufferPoolKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eav implements b010 {
    public final s9v a;
    public final lop b = new lop(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public eav(s9v s9vVar) {
        this.a = s9vVar;
    }

    @Override // defpackage.b010
    public final void a(int i, lop lopVar) {
        int iZ;
        boolean z = (i & 1) != 0;
        if (z) {
            iZ = lopVar.b + lopVar.z();
        } else {
            iZ = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            lopVar.M(iZ);
            this.d = 0;
        }
        while (lopVar.a() > 0) {
            int i2 = this.d;
            lop lopVar2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iZ2 = lopVar.z();
                    lopVar.M(lopVar.b - 1);
                    if (iZ2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(lopVar.a(), 3 - this.d);
                lopVar.k(lopVar2.a, this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    lopVar2.M(0);
                    lopVar2.L(3);
                    lopVar2.N(1);
                    int iZ3 = lopVar2.z();
                    int iZ4 = lopVar2.z();
                    this.e = (iZ3 & 128) != 0;
                    int i4 = (((iZ3 & 15) << 8) | iZ4) + 3;
                    this.c = i4;
                    byte[] bArr = lopVar2.a;
                    if (bArr.length < i4) {
                        lopVar2.c(Math.min(ByteBufferPoolKt.DEFAULT_BUFFER_SIZE, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(lopVar.a(), this.c - this.d);
                lopVar.k(lopVar2.a, this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        lopVar2.L(i6);
                    } else {
                        if (va20.p(0, i6, -1, lopVar2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        lopVar2.L(this.c - 4);
                    }
                    lopVar2.M(0);
                    this.a.a(lopVar2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.b010
    public final void b(pvy pvyVar, e7c e7cVar, a010 a010Var) {
        this.a.b(pvyVar, e7cVar, a010Var);
        this.f = true;
    }

    @Override // defpackage.b010
    public final void e() {
        this.f = true;
    }
}
