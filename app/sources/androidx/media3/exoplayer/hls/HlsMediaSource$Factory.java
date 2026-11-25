package androidx.media3.exoplayer.hls;

import defpackage.a98;
import defpackage.bwf;
import defpackage.d53;
import defpackage.hqk;
import defpackage.ijc;
import defpackage.in8;
import defpackage.ir5;
import defpackage.kx50;
import defpackage.mn8;
import defpackage.nt9;
import defpackage.nv5;
import defpackage.pv5;
import defpackage.vs5;
import defpackage.vvf;
import defpackage.xk8;
import defpackage.xp30;
import defpackage.zqk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class HlsMediaSource$Factory implements zqk {
    public final kx50 a;
    public in8 b;
    public ir5 c;
    public final xp30 i = new xp30((byte) 18);
    public final nv5 f = new nv5();
    public final xk8 g = mn8.x;
    public final pv5 j = new pv5();
    public final vs5 h = new vs5();
    public final boolean l = true;
    public final long m = -9223372036854775807L;
    public final boolean k = true;
    public byte e = 3;
    public boolean d = true;

    public HlsMediaSource$Factory(a98 a98Var) {
        this.a = new kx50(a98Var, (byte) 14);
    }

    @Override // defpackage.zqk
    public final void a() {
        this.d = true;
    }

    @Override // defpackage.zqk
    public final void b(ir5 ir5Var) {
        this.c = ir5Var;
    }

    @Override // defpackage.zqk
    public final d53 c(hqk hqkVar) {
        hqkVar.b.getClass();
        in8 in8Var = this.b;
        if (in8Var == null) {
            in8Var = new in8();
            in8Var.c = new ir5();
            in8Var.b = (byte) 3;
            this.b = in8Var;
        }
        in8 in8Var2 = in8Var;
        ir5 ir5Var = this.c;
        if (ir5Var != null) {
            in8Var2.c = ir5Var;
        }
        in8Var2.a = this.d;
        in8Var2.b = this.e;
        List list = hqkVar.b.c;
        boolean zIsEmpty = list.isEmpty();
        bwf ijcVar = this.f;
        if (!zIsEmpty) {
            ijcVar = new ijc(ijcVar, list);
        }
        nt9 nt9VarP = this.i.p(hqkVar);
        this.g.getClass();
        kx50 kx50Var = this.a;
        pv5 pv5Var = this.j;
        return new vvf(hqkVar, kx50Var, in8Var2, this.h, nt9VarP, pv5Var, new mn8(kx50Var, pv5Var, ijcVar), this.m, this.k, this.l ? 1 : 0);
    }

    @Override // defpackage.zqk
    public final void d() {
        this.e = (byte) 3;
    }
}
