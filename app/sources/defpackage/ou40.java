package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ou40 implements sl60 {
    public final /* synthetic */ byte a;
    public final rl60 b;

    public /* synthetic */ ou40(gi40 gi40Var, rl60 rl60Var, byte b) {
        this.a = b;
        this.b = rl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        rl60 rl60Var = this.b;
        switch (b) {
            case 0:
                return new x340((es60) rl60Var.g());
            case 1:
                qb50 qb50Var = (qb50) rl60Var.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                Set setSingleton = ((Boolean) qb40.d.c.a(xa40.C1)).booleanValue() ? Collections.singleton(new i450(qb50Var, pp40Var)) : Collections.EMPTY_SET;
                av50.b(setSingleton);
                return setSingleton;
            case 2:
                return new nh50((o950) rl60Var.g());
            case 3:
                return new ji50((o950) rl60Var.g());
            case 4:
                r850 r850Var = (r850) rl60Var.g();
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new pq50(r850Var, pp40Var2);
            case 5:
                return new g370((String) rl60Var.g());
            case 6:
                return new pw40((Context) rl60Var.g());
            case 7:
                Set setSingleton2 = Collections.singleton(new i450((wy40) rl60Var.g(), qp40.g));
                av50.b(setSingleton2);
                return setSingleton2;
            case 8:
                return new i450((sy40) rl60Var.g(), qp40.f);
            case 9:
                return new i450((sy40) rl60Var.g(), qp40.f);
            case 10:
                Set setSingleton3 = Collections.singleton(new i450((wy40) rl60Var.g(), qp40.g));
                av50.b(setSingleton3);
                return setSingleton3;
            case 11:
                az40 az40Var = (az40) rl60Var.g();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new i450(az40Var, pp40Var3);
            case 12:
                return new mz40((n150) rl60Var.g());
            case 13:
                z150 z150Var = (z150) rl60Var.g();
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new i450(z150Var, pp40Var4);
            case 14:
                z150 z150Var2 = (z150) rl60Var.g();
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new i450(z150Var2, pp40Var5);
            case 15:
                return new i450((sz40) rl60Var.g(), qp40.g);
            case 16:
                return new i450((sz40) rl60Var.g(), qp40.g);
            case 17:
                return new i450((sz40) rl60Var.g(), qp40.g);
            case 18:
                return new i450((sz40) rl60Var.g(), qp40.g);
            case 19:
                return new i450((sz40) rl60Var.g(), qp40.g);
            case 20:
                i450 i450Var = new i450((uz40) rl60Var.g(), qp40.g);
                int i = t160.d;
                return new r260(i450Var);
            case 21:
                q450 q450Var = (q450) rl60Var.g();
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                return new i450(q450Var, pp40Var6);
            case 22:
                fx40 fx40Var = (fx40) rl60Var.g();
                pp40 pp40Var7 = qp40.a;
                av50.b(pp40Var7);
                return new i450(fx40Var, pp40Var7);
            case 23:
                fx40 fx40Var2 = (fx40) rl60Var.g();
                pp40 pp40Var8 = qp40.a;
                av50.b(pp40Var8);
                return new i450(fx40Var2, pp40Var8);
            case 24:
                fx40 fx40Var3 = (fx40) rl60Var.g();
                pp40 pp40Var9 = qp40.a;
                av50.b(pp40Var9);
                return new i450(fx40Var3, pp40Var9);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                fx40 fx40Var4 = (fx40) rl60Var.g();
                pp40 pp40Var10 = qp40.a;
                av50.b(pp40Var10);
                return new i450(fx40Var4, pp40Var10);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                fx40 fx40Var5 = (fx40) rl60Var.g();
                pp40 pp40Var11 = qp40.a;
                av50.b(pp40Var11);
                return new i450(fx40Var5, pp40Var11);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                fx40 fx40Var6 = (fx40) rl60Var.g();
                pp40 pp40Var12 = qp40.a;
                av50.b(pp40Var12);
                return new i450(fx40Var6, pp40Var12);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ca50 ca50Var = (ca50) rl60Var.g();
                pp40 pp40Var13 = qp40.a;
                av50.b(pp40Var13);
                return new i450(ca50Var, pp40Var13);
            default:
                return new i450((mz40) rl60Var.g(), qp40.g);
        }
    }

    public /* synthetic */ ou40(rl60 rl60Var, byte b) {
        this.a = b;
        this.b = rl60Var;
    }
}
