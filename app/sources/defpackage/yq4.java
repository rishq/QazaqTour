package defpackage;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yq4 implements rgu {
    public final rgu a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ zq4 d;

    public yq4(zq4 zq4Var, rgu rguVar, boolean z) {
        this.d = zq4Var;
        this.a = rguVar;
        this.b = z;
    }

    @Override // defpackage.rgu
    public final int a() {
        int iA = this.a.a();
        if (this.d.j != Long.MIN_VALUE) {
            iA |= 1;
        }
        return this.b ? (iA & (-3)) | 4 : iA;
    }

    @Override // defpackage.rgu
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.rgu
    public final int c(anc ancVar, ai8 ai8Var, int i) {
        zq4 zq4Var = this.d;
        if (zq4Var.g()) {
            return -3;
        }
        if (this.c) {
            ai8Var.c = 4;
            return -4;
        }
        long jR = zq4Var.r();
        int iC = this.a.c(ancVar, ai8Var, i);
        if (zq4Var.h != -9223372036854775807L && iC != -3) {
            zq4Var.h = -9223372036854775807L;
        }
        if (iC != -5) {
            long j = zq4Var.j;
            if (j == Long.MIN_VALUE || ((iC != -4 || ai8Var.h < j) && !(iC == -3 && jR == Long.MIN_VALUE && !ai8Var.g))) {
                return iC;
            }
            ai8Var.g();
            ai8Var.c = 4;
            this.c = true;
            return -4;
        }
        long j2 = zq4Var.i;
        long j3 = zq4Var.j;
        a aVar = (a) ancVar.d;
        aVar.getClass();
        int i2 = aVar.O;
        int i3 = aVar.N;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            nud nudVarA = aVar.a();
            nudVarA.M = i3;
            nudVarA.N = i2;
            ancVar.d = new a(nudVarA);
        }
        return -5;
    }

    @Override // defpackage.rgu
    public final boolean d() {
        return !this.d.g() && this.a.d();
    }

    @Override // defpackage.rgu
    public final int e(long j) {
        if (this.d.g()) {
            return -3;
        }
        return this.a.e(j);
    }
}
