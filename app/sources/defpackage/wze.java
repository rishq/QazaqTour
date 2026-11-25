package defpackage;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wze {
    public ByteBuffer b;
    public vze c;
    public final byte[] a = new byte[256];
    public int d = 0;

    public final boolean a() {
        return this.c.b;
    }

    public final vze b() {
        byte[] bArr;
        if (this.b == null) {
            k530.f("You must call setData() before parseHeader()");
            return null;
        }
        if (a()) {
            return this.c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) c());
        }
        boolean zStartsWith = sb.toString().startsWith("GIF");
        vze vzeVar = this.c;
        if (zStartsWith) {
            vzeVar.f = this.b.getShort();
            this.c.g = this.b.getShort();
            int iC = c();
            vze vzeVar2 = this.c;
            vzeVar2.h = (iC & 128) != 0;
            vzeVar2.i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.c.j = c();
            vze vzeVar3 = this.c;
            c();
            vzeVar3.getClass();
            if (this.c.h && !a()) {
                vze vzeVar4 = this.c;
                vzeVar4.a = e(vzeVar4.i);
                vze vzeVar5 = this.c;
                vzeVar5.k = vzeVar5.a[vzeVar5.j];
            }
        } else {
            vzeVar.b = true;
        }
        if (!a()) {
            boolean z = false;
            while (!z && !a() && this.c.c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.c.d = new rze();
                        c();
                        int iC4 = c();
                        rze rzeVar = this.c.d;
                        int i2 = (iC4 & 28) >> 2;
                        rzeVar.g = i2;
                        if (i2 == 0) {
                            rzeVar.g = 1;
                        }
                        rzeVar.f = (iC4 & 1) != 0;
                        short s = this.b.getShort();
                        if (s < 2) {
                            s = 10;
                        }
                        rze rzeVar2 = this.c.d;
                        rzeVar2.i = s * 10;
                        rzeVar2.h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb2 = new StringBuilder();
                        int i3 = 0;
                        while (true) {
                            bArr = this.a;
                            if (i3 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i3]);
                            i3++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.c.getClass();
                                }
                                if (this.d <= 0) {
                                    break;
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    vze vzeVar6 = this.c;
                    rze rzeVar3 = vzeVar6.d;
                    if (rzeVar3 == null) {
                        rzeVar3 = new rze();
                        vzeVar6.d = rzeVar3;
                    }
                    rzeVar3.a = this.b.getShort();
                    this.c.d.b = this.b.getShort();
                    this.c.d.c = this.b.getShort();
                    this.c.d.d = this.b.getShort();
                    int iC5 = c();
                    boolean z2 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    rze rzeVar4 = this.c.d;
                    rzeVar4.e = (iC5 & 64) != 0;
                    if (z2) {
                        rzeVar4.k = e(iPow);
                    } else {
                        rzeVar4.k = null;
                    }
                    this.c.d.j = this.b.position();
                    c();
                    f();
                    if (!a()) {
                        vze vzeVar7 = this.c;
                        vzeVar7.c++;
                        vzeVar7.e.add(vzeVar7.d);
                    }
                } else if (iC2 != 59) {
                    this.c.b = true;
                } else {
                    z = true;
                }
            }
            vze vzeVar8 = this.c;
            if (vzeVar8.c < 0) {
                vzeVar8.b = true;
            }
        }
        return this.c;
    }

    public final int c() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.c.b = true;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.d = iC;
        if (iC <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int i3 = this.d;
                if (i >= i3) {
                    return;
                }
                i2 = i3 - i;
                this.b.get(this.a, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbS = d6e.s(i, i2, "Error Reading Block n: ", " count: ", " blockSize: ");
                    sbS.append(this.d);
                    Log.d("GifHeaderParser", sbS.toString(), e);
                }
                this.c.b = true;
                return;
            }
        }
    }

    public final int[] e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | (-16777216) | (bArr[i5] & 255);
                i2 = i7;
            }
            return iArr;
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.c.b = true;
            return iArr;
        }
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.b.position(Math.min(this.b.position() + iC, this.b.limit()));
        } while (iC > 0);
    }
}
