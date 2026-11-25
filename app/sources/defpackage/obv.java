package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class obv {
    public final byte[] a;
    public int b;
    public int c;
    public fls d;
    public boolean e;
    public obv f;
    public obv g;

    public obv() {
        this.a = new byte[8192];
        this.e = true;
        this.d = null;
    }

    public final int a() {
        return this.a.length - this.c;
    }

    public final int b() {
        return this.c - this.b;
    }

    public final byte c(int i) {
        return this.a[this.b + i];
    }

    public final obv d() {
        obv obvVar = this.f;
        obv obvVar2 = this.g;
        if (obvVar2 != null) {
            obvVar2.getClass();
            obvVar2.f = this.f;
        }
        obv obvVar3 = this.f;
        if (obvVar3 != null) {
            obvVar3.getClass();
            obvVar3.g = this.g;
        }
        this.f = null;
        this.g = null;
        return obvVar;
    }

    public final void e(obv obvVar) {
        obvVar.getClass();
        obvVar.g = this;
        obvVar.f = this.f;
        obv obvVar2 = this.f;
        if (obvVar2 != null) {
            obvVar2.g = obvVar;
        }
        this.f = obvVar;
    }

    public final obv f() {
        fls flsVar = this.d;
        if (flsVar == null) {
            obv obvVar = wcv.a;
            flsVar = new fls();
            this.d = flsVar;
        }
        int i = this.b;
        int i2 = this.c;
        fls.b.incrementAndGet(flsVar);
        Unit unit = Unit.a;
        return new obv(this.a, i, i2, flsVar);
    }

    public final void g(obv obvVar, int i) {
        obvVar.getClass();
        if (!obvVar.e) {
            k530.f("only owner can write");
            return;
        }
        int i2 = obvVar.c;
        if (i2 + i > 8192) {
            fls flsVar = obvVar.d;
            if (flsVar != null && flsVar.a > 0) {
                qfu.e();
                return;
            }
            int i3 = obvVar.c;
            int i4 = obvVar.b;
            if ((i3 + i) - i4 > 8192) {
                qfu.e();
                return;
            }
            byte[] bArr = obvVar.a;
            t52.e(bArr, 0, i4, i3, bArr);
            i2 = obvVar.c - obvVar.b;
            obvVar.c = i2;
            obvVar.b = 0;
        }
        byte[] bArr2 = this.a;
        byte[] bArr3 = obvVar.a;
        int i5 = this.b;
        t52.e(bArr2, i2, i5, i5 + i, bArr3);
        obvVar.c += i;
        this.b += i;
    }

    public obv(byte[] bArr, int i, int i2, fls flsVar) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = flsVar;
        this.e = false;
    }
}
