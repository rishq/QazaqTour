package defpackage;

import androidx.media3.common.a;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t5d extends fcx {
    public u5d n;
    public kl8 o;

    @Override // defpackage.fcx
    public final boolean c(lop lopVar, long j, dgn dgnVar) {
        byte[] bArr = lopVar.a;
        u5d u5dVar = this.n;
        if (u5dVar == null) {
            u5d u5dVar2 = new u5d(bArr, 17, (byte) 0);
            this.n = u5dVar2;
            nud nudVarA = u5dVar2.c(Arrays.copyOfRange(bArr, 9, lopVar.c), null).a();
            nudVarA.n = b4l.n("audio/ogg");
            dgnVar.c = new a(nudVarA);
            return true;
        }
        byte b = bArr[0];
        if ((b & 127) != 3) {
            if (b != -1) {
                return true;
            }
            kl8 kl8Var = this.o;
            if (kl8Var != null) {
                kl8Var.b = j;
                dgnVar.d = kl8Var;
            }
            ((a) dgnVar.c).getClass();
            return false;
        }
        p9b p9bVarH = uwm.H(lopVar);
        u5d u5dVar3 = new u5d(u5dVar.a, u5dVar.b, u5dVar.c, u5dVar.d, u5dVar.e, u5dVar.g, u5dVar.h, u5dVar.j, p9bVarH, (f2l) u5dVar.l);
        this.n = u5dVar3;
        kl8 kl8Var2 = new kl8();
        kl8Var2.d = u5dVar3;
        kl8Var2.e = p9bVarH;
        kl8Var2.b = -1L;
        kl8Var2.c = -1L;
        this.o = kl8Var2;
        return true;
    }

    @Override // defpackage.fcx
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
