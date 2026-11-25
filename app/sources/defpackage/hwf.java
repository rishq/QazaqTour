package defpackage;

import androidx.media3.common.a;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hwf implements jbz {
    public static final a f;
    public static final a g;
    public final jbz a;
    public final a b;
    public a c;
    public byte[] d;
    public int e;

    static {
        nud nudVar = new nud();
        nudVar.o = b4l.n("application/id3");
        f = new a(nudVar);
        nud nudVar2 = new nud();
        nudVar2.o = b4l.n("application/x-emsg");
        g = new a(nudVar2);
    }

    public hwf(jbz jbzVar, int i) {
        this.a = jbzVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                k530.l(fbu.f(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // defpackage.jbz
    public final void a(long j, int i, int i2, int i3, ibz ibzVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        lop lopVar = new lop(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.p;
        a aVar = this.b;
        String str2 = aVar.p;
        String str3 = aVar.p;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.p)) {
                sm30.I("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.p);
                return;
            }
            aya ayaVarA0 = oo1.a0(lopVar);
            a aVarA = ayaVarA0.a();
            if (aVarA == null || !Objects.equals(str3, aVarA.p)) {
                sm30.I("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + ayaVarA0.a());
                return;
            }
            byte[] bArrC = ayaVarA0.c();
            bArrC.getClass();
            lopVar = new lop(bArrC);
        }
        int iA = lopVar.a();
        jbz jbzVar = this.a;
        jbzVar.g(iA, lopVar);
        jbzVar.a(j, i, iA, 0, ibzVar);
    }

    @Override // defpackage.jbz
    public final void b(lop lopVar, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArrCopyOf = this.d;
        if (bArrCopyOf.length < i3) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, (i3 / 2) + i3);
            this.d = bArrCopyOf;
        }
        lopVar.k(bArrCopyOf, this.e, i);
        this.e += i;
    }

    @Override // defpackage.jbz
    public final void d(a aVar) {
        this.c = aVar;
        this.a.d(this.b);
    }

    @Override // defpackage.jbz
    public final int e(s88 s88Var, int i, boolean z) throws EOFException {
        int i2 = this.e + i;
        byte[] bArrCopyOf = this.d;
        if (bArrCopyOf.length < i2) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, (i2 / 2) + i2);
            this.d = bArrCopyOf;
        }
        int i3 = s88Var.read(bArrCopyOf, this.e, i);
        if (i3 != -1) {
            this.e += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        k530.g();
        return 0;
    }
}
