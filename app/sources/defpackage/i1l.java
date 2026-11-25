package defpackage;

import android.util.LongSparseArray;
import androidx.media3.common.a;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i1l implements rgu {
    public final rir a;
    public final rir b;
    public final anc c = new anc((byte) 4);
    public final ai8 d = new ai8(1);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] g;
    public long h;
    public boolean i;
    public boolean j;

    public i1l(rir rirVar, rir rirVar2, a aVar) {
        this.a = rirVar;
        this.b = rirVar2;
        int i = aVar.r;
        this.f = i != -1 ? i + 2 : 18;
        this.h = -9223372036854775807L;
    }

    @Override // defpackage.rgu
    public final int a() {
        return this.a.a();
    }

    @Override // defpackage.rgu
    public final void b() {
        this.a.b();
        if (this.i) {
            return;
        }
        this.b.b();
    }

    @Override // defpackage.rgu
    public final int c(anc ancVar, ai8 ai8Var, int i) {
        byte[] bArr;
        boolean z;
        int length;
        int length2;
        int iC = this.a.c(ancVar, ai8Var, i);
        if (iC == -4) {
            int i2 = 4;
            if (!ai8Var.e(4) && (i & 4) == 0) {
                boolean z2 = true;
                if ((i & 1) == 0 && !this.i) {
                    long j = ai8Var.h;
                    boolean z3 = this.j;
                    byte[] bArr2 = null;
                    LongSparseArray longSparseArray = this.e;
                    if (z3) {
                        break;
                    }
                    while (true) {
                        ai8 ai8Var2 = this.d;
                        ai8Var2.g();
                        rir rirVar = this.b;
                        anc ancVar2 = this.c;
                        int iC2 = rirVar.c(ancVar2, ai8Var2, 0);
                        if (iC2 != -3) {
                            if (iC2 != -5) {
                                if (ai8Var2.e(i2)) {
                                    this.j = z2;
                                } else {
                                    long j2 = ai8Var2.h;
                                    long j3 = this.h;
                                    if (j3 != -9223372036854775807L && j2 < j3) {
                                        this.i = z2;
                                        longSparseArray.clear();
                                        this.g = bArr2;
                                    }
                                    this.h = j2;
                                    ByteBuffer byteBuffer = ai8Var2.f;
                                    if (this.i || byteBuffer == null) {
                                        z = z2;
                                    } else {
                                        ai8Var2.l();
                                        a aVar = (a) ancVar2.d;
                                        if (aVar != null) {
                                            List list = aVar.s;
                                            length = 0;
                                            for (int i3 = 0; i3 < list.size(); i3++) {
                                                length += ((byte[]) list.get(i3)).length;
                                            }
                                        } else {
                                            length = 0;
                                        }
                                        byte[] bArr3 = new byte[byteBuffer.remaining() + length];
                                        if (aVar != null) {
                                            List list2 = aVar.s;
                                            int i4 = 0;
                                            length2 = 0;
                                            while (i4 < list2.size()) {
                                                byte[] bArr4 = (byte[]) list2.get(i4);
                                                System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                                                length2 += bArr4.length;
                                                i4++;
                                                z2 = z2;
                                            }
                                        } else {
                                            length2 = 0;
                                        }
                                        z = z2;
                                        byteBuffer.get(bArr3, length2, byteBuffer.remaining());
                                        longSparseArray.put(j2, bArr3);
                                        while (longSparseArray.size() > this.f) {
                                            longSparseArray.removeAt(0);
                                        }
                                    }
                                    if (j2 > j) {
                                        break;
                                    }
                                    z2 = z;
                                    i2 = 4;
                                    bArr2 = null;
                                }
                            }
                        }
                        break;
                        break;
                    }
                    long j4 = ai8Var.h;
                    int size = longSparseArray.size() - 1;
                    while (true) {
                        if (size < 0) {
                            bArr = null;
                            break;
                        }
                        if (longSparseArray.keyAt(size) <= j4) {
                            bArr = (byte[]) longSparseArray.valueAt(size);
                            break;
                        }
                        size--;
                    }
                    if (bArr != null) {
                        this.g = bArr;
                    }
                    byte[] bArr5 = this.g;
                    if (bArr5 != null) {
                        int length3 = bArr5.length;
                        ByteBuffer byteBuffer2 = ai8Var.i;
                        if (byteBuffer2 == null || byteBuffer2.capacity() < length3) {
                            ai8Var.i = ByteBuffer.allocate(length3);
                        } else {
                            ai8Var.i.clear();
                        }
                        ai8Var.i.put(bArr5);
                        ai8Var.b(268435456);
                        return iC;
                    }
                }
            }
        }
        return iC;
    }

    @Override // defpackage.rgu
    public final boolean d() {
        return this.a.d();
    }

    @Override // defpackage.rgu
    public final int e(long j) {
        return this.a.e(j);
    }
}
