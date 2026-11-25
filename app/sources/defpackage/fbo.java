package defpackage;

import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fbo extends fcx {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean i(lop lopVar, byte[] bArr) {
        if (lopVar.a() < bArr.length) {
            return false;
        }
        int i = lopVar.b;
        byte[] bArr2 = new byte[bArr.length];
        lopVar.k(bArr2, 0, bArr.length);
        lopVar.M(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.fcx
    public final long b(lop lopVar) {
        byte[] bArr = lopVar.a;
        return (((long) this.e) * b3j.C(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // defpackage.fcx
    public final boolean c(lop lopVar, long j, dgn dgnVar) {
        if (i(lopVar, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(lopVar.a, lopVar.c);
            int i = bArrCopyOf[9] & 255;
            ArrayList arrayListP = b3j.p(bArrCopyOf);
            if (((a) dgnVar.c) == null) {
                nud nudVar = new nud();
                nudVar.n = b4l.n("audio/ogg");
                nudVar.o = b4l.n("audio/opus");
                nudVar.I = i;
                nudVar.K = 48000;
                nudVar.r = arrayListP;
                dgnVar.c = new a(nudVar);
                return true;
            }
        } else {
            boolean zI = i(lopVar, p);
            a aVar = (a) dgnVar.c;
            if (!zI) {
                aVar.getClass();
                return false;
            }
            aVar.getClass();
            if (!this.n) {
                this.n = true;
                lopVar.N(8);
                f2l f2lVarA = fq20.a(sfg.v((String[]) uhj.G(lopVar, false, false).c));
                if (f2lVarA != null) {
                    nud nudVarA = ((a) dgnVar.c).a();
                    nudVarA.l = f2lVarA.b(((a) dgnVar.c).m);
                    dgnVar.c = new a(nudVarA);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // defpackage.fcx
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
