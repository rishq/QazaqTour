package defpackage;

import android.content.Context;
import com.google.android.gms.internal.ads.zzfcj;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mo50 implements sl60 {
    public final /* synthetic */ byte a;
    public final tl60 b;
    public final wl60 c;
    public final wl60 d;

    public /* synthetic */ mo50(tl60 tl60Var, rl60 rl60Var, rl60 rl60Var2, byte b) {
        this.a = b;
        this.b = tl60Var;
        this.c = rl60Var;
        this.d = rl60Var2;
    }

    public final lo50 a() {
        gp40 gp40VarN;
        gp40 gp40VarN2;
        byte b = 24;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b.a;
                sq50 sq50Var = (sq50) this.c.g();
                gr50 gr50Var = (gr50) this.d.g();
                qa40 qa40Var = xa40.V5;
                qb40 qb40Var = qb40.d;
                if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    mp60 mp60VarD = g470.A.g.d();
                    synchronized (mp60VarD.a) {
                        gp40VarN = mp60VarD.n;
                        break;
                    }
                } else {
                    gp40VarN = g470.A.g.d().n();
                }
                boolean z = gp40VarN.j;
                if (((Integer) qb40Var.c.a(xa40.l6)).intValue() > 0) {
                    if (!((Boolean) qb40Var.c.a(xa40.U5)).booleanValue() || z) {
                        fr50 fr50VarA = gr50Var.a(zq50.zzc, context, sq50Var, new vp40(new m330((byte) 20), (byte) 9));
                        xq50 xq50Var = fr50VarA.a;
                        g620 g620Var = new g620(new w030((byte) 18), b);
                        pp40 pp40Var = qp40.a;
                        return new k3l(g620Var, new tnt(xq50Var, pp40Var), fr50VarA.b, ((zzfcj) xq50Var.d).h, pp40Var);
                    }
                }
                return new w030((byte) 18);
            default:
                Context context2 = (Context) this.b.a;
                sq50 sq50Var2 = (sq50) this.c.g();
                gr50 gr50Var2 = (gr50) this.d.g();
                qa40 qa40Var2 = xa40.V5;
                qb40 qb40Var2 = qb40.d;
                if (!((Boolean) qb40Var2.c.a(qa40Var2)).booleanValue()) {
                    mp60 mp60VarD2 = g470.A.g.d();
                    synchronized (mp60VarD2.a) {
                        gp40VarN2 = mp60VarD2.n;
                        break;
                    }
                } else {
                    gp40VarN2 = g470.A.g.d().n();
                }
                boolean z2 = gp40VarN2.j;
                if (((Integer) qb40Var2.c.a(xa40.X5)).intValue() > 0) {
                    if (!((Boolean) qb40Var2.c.a(xa40.U5)).booleanValue() || z2) {
                        fr50 fr50VarA2 = gr50Var2.a(zq50.zza, context2, sq50Var2, new vp40(new m330((byte) 20), (byte) 9));
                        xq50 xq50Var2 = fr50VarA2.a;
                        g620 g620Var2 = new g620(new w030((byte) 18), b);
                        pp40 pp40Var2 = qp40.a;
                        return new k3l(g620Var2, new tnt(xq50Var2, pp40Var2), fr50VarA2.b, ((zzfcj) xq50Var2.d).h, pp40Var2);
                    }
                }
                return new w030((byte) 18);
        }
    }

    @Override // defpackage.wl60
    public final /* bridge */ /* synthetic */ Object g() {
        switch (this.a) {
            case 0:
                break;
        }
        return a();
    }
}
