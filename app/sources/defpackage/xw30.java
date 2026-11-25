package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xw30 extends fcx {
    public u5d n;
    public kl8 o;

    @Override // defpackage.fcx
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }

    @Override // defpackage.fcx
    public final boolean g(rd50 rd50Var, long j, m330 m330Var) {
        byte[] bArr = rd50Var.a;
        u5d u5dVar = this.n;
        if (u5dVar == null) {
            u5d u5dVar2 = new u5d(bArr, 17, (byte) 1);
            this.n = u5dVar2;
            r570 r570Var = new r570(u5dVar2.f(Arrays.copyOfRange(bArr, 9, rd50Var.c), null));
            r570Var.a("audio/ogg");
            m330Var.c = new r670(r570Var);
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
                m330Var.d = kl8Var;
            }
            ((r670) m330Var.c).getClass();
            return false;
        }
        g620 g620VarU = u2j.U(rd50Var);
        u5d u5dVar3 = new u5d(u5dVar.a, u5dVar.b, u5dVar.c, u5dVar.d, u5dVar.e, u5dVar.g, u5dVar.h, u5dVar.j, g620VarU, (f440) u5dVar.l);
        this.n = u5dVar3;
        kl8 kl8Var2 = new kl8();
        kl8Var2.d = u5dVar3;
        kl8Var2.e = g620VarU;
        kl8Var2.b = -1L;
        kl8Var2.c = -1L;
        this.o = kl8Var2;
        return true;
    }
}
