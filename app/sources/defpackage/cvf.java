package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cvf extends nl4 {
    public byte[] j;
    public volatile boolean k;
    public byte[] l;

    @Override // defpackage.x1j
    public final void a() {
        try {
            this.i.e(this.b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.k) {
                byte[] bArrCopyOf = this.j;
                if (bArrCopyOf.length < i2 + 16384) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + 16384);
                    this.j = bArrCopyOf;
                }
                i = this.i.read(bArrCopyOf, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.k) {
                this.l = Arrays.copyOf(this.j, i2);
            }
        } finally {
            k4q.C(this.i);
        }
    }

    @Override // defpackage.x1j
    public final void b() {
        this.k = true;
    }
}
