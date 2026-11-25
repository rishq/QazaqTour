package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uzn {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public uzn(tzn tznVar) {
        boolean zF;
        boolean zF2;
        byte bG;
        byte bG2;
        byte bG3;
        int i = tznVar.a;
        ByteBuffer byteBuffer = tznVar.b;
        boolean z = false;
        boolean zF3 = true;
        ln1.w(i == 1);
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        xb4 xb4Var = new xb4(bArr, iRemaining, (byte) 1);
        this.g = xb4Var.g(3);
        xb4Var.n();
        boolean zF4 = xb4Var.f();
        this.a = zF4;
        if (zF4) {
            xb4Var.g(5);
            this.b = false;
            this.h = false;
        } else {
            if (xb4Var.f()) {
                xb4Var.o(64);
                if (xb4Var.f()) {
                    int i2 = 0;
                    while (!xb4Var.f()) {
                        i2++;
                    }
                    if (i2 < 32) {
                        xb4Var.o(i2);
                    }
                }
                boolean zF5 = xb4Var.f();
                this.b = zF5;
                if (zF5) {
                    xb4Var.o(47);
                }
            } else {
                this.b = false;
            }
            this.h = xb4Var.f();
            int iG = xb4Var.g(5);
            for (int i3 = 0; i3 <= iG; i3++) {
                xb4Var.o(12);
                if (i3 == 0) {
                    if (xb4Var.g(5) > 7) {
                        xb4Var.f();
                    }
                } else if (xb4Var.g(5) > 7) {
                    xb4Var.n();
                }
                if (this.b) {
                    xb4Var.n();
                }
                if (this.h && xb4Var.f()) {
                    if (i3 == 0) {
                        xb4Var.g(4);
                    } else {
                        xb4Var.o(4);
                    }
                }
            }
        }
        int iG2 = xb4Var.g(4);
        int iG3 = xb4Var.g(4);
        xb4Var.o(iG2 + 1);
        xb4Var.o(iG3 + 1);
        if (this.a) {
            this.c = false;
            zF = false;
        } else {
            zF = xb4Var.f();
            this.c = zF;
        }
        if (zF) {
            xb4Var.o(4);
            xb4Var.o(3);
        }
        xb4Var.o(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            xb4Var.o(4);
            boolean zF6 = xb4Var.f();
            if (zF6) {
                xb4Var.o(2);
            }
            if (xb4Var.f()) {
                this.d = true;
                zF2 = true;
            } else {
                zF2 = xb4Var.f();
                this.d = zF2;
            }
            if (!zF2 || xb4Var.f()) {
                this.e = true;
            } else {
                this.e = xb4Var.f();
            }
            if (zF6) {
                this.f = xb4Var.g(3) + 1;
            } else {
                this.f = 0;
            }
        }
        xb4Var.o(3);
        boolean zF7 = (this.g == 2 && xb4Var.f()) ? xb4Var.f() : false;
        boolean zF8 = this.g != 1 ? xb4Var.f() : false;
        if (xb4Var.f()) {
            bG2 = (byte) xb4Var.g(8);
            bG3 = (byte) xb4Var.g(8);
            bG = (byte) xb4Var.g(8);
        } else {
            bG = 0;
            bG2 = 0;
            bG3 = 0;
        }
        if (zF8) {
            xb4Var.n();
        } else if (bG2 != 1 || bG3 != 13 || bG != 0) {
            xb4Var.n();
            int i4 = this.g;
            if (i4 == 0) {
                z = true;
            } else if (i4 == 1) {
                zF3 = false;
            } else if (zF7) {
                boolean zF9 = xb4Var.f();
                zF3 = zF9 ? xb4Var.f() : false;
                z = zF9;
            } else {
                zF3 = false;
                z = true;
            }
            if (z && zF3) {
                xb4Var.g(2);
            }
        }
        xb4Var.n();
    }
}
