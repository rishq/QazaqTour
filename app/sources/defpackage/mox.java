package defpackage;

import androidx.media3.common.a;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mox implements jbz {
    public final jbz a;
    public final iox b;
    public kox g;
    public a h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = va20.b;
    public final lop c = new lop();

    public mox(jbz jbzVar, iox ioxVar) {
        this.a = jbzVar;
        this.b = ioxVar;
    }

    @Override // defpackage.jbz
    public final void a(long j, int i, int i2, int i3, ibz ibzVar) {
        int i4;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, ibzVar);
            return;
        }
        ln1.v("DRM on subtitles is not supported", ibzVar == null);
        int i5 = (this.e - i3) - i2;
        try {
            i4 = i5;
            try {
                this.g.o(this.f, i4, i2, jox.c, new al8(this, j, i));
            } catch (RuntimeException e) {
                e = e;
                RuntimeException runtimeException = e;
                if (!this.i) {
                    throw runtimeException;
                }
                sm30.J("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            }
        } catch (RuntimeException e2) {
            e = e2;
            i4 = i5;
        }
        int i6 = i4 + i2;
        this.d = i6;
        if (i6 == this.e) {
            this.d = 0;
            this.e = 0;
        }
    }

    @Override // defpackage.jbz
    public final void b(lop lopVar, int i, int i2) {
        if (this.g == null) {
            this.a.b(lopVar, i, i2);
            return;
        }
        h(i);
        lopVar.k(this.f, this.e, i);
        this.e += i;
    }

    @Override // defpackage.jbz
    public final void d(a aVar) {
        aVar.p.getClass();
        String str = aVar.p;
        ln1.w(b4l.h(str) == 3);
        boolean zEquals = aVar.equals(this.h);
        iox ioxVar = this.b;
        if (!zEquals) {
            this.h = aVar;
            this.g = ioxVar.i(aVar) ? ioxVar.h(aVar) : null;
        }
        kox koxVar = this.g;
        jbz jbzVar = this.a;
        if (koxVar == null) {
            jbzVar.d(aVar);
            return;
        }
        nud nudVarA = aVar.a();
        nudVarA.o = b4l.n("application/x-media3-cues");
        nudVarA.k = str;
        nudVarA.t = Long.MAX_VALUE;
        nudVarA.P = ioxVar.c(aVar);
        yjx.s(nudVarA, jbzVar);
    }

    @Override // defpackage.jbz
    public final int e(s88 s88Var, int i, boolean z) throws EOFException {
        if (this.g == null) {
            return this.a.e(s88Var, i, z);
        }
        h(i);
        int i2 = s88Var.read(this.f, this.e, i);
        if (i2 != -1) {
            this.e += i2;
            return i2;
        }
        if (z) {
            return -1;
        }
        k530.g();
        return 0;
    }

    public final void h(int i) {
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.d, bArr2, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr2;
    }
}
