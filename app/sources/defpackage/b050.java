package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b050 implements sl60 {
    public final /* synthetic */ byte a;
    public final rl60 b;

    public /* synthetic */ b050(rl60 rl60Var, byte b) {
        this.a = b;
        this.b = rl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        rl60 rl60Var = this.b;
        switch (b) {
            case 0:
                tz40 tz40Var = (tz40) rl60Var.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                i450 i450Var = new i450(tz40Var, pp40Var);
                int i = t160.d;
                return new r260(i450Var);
            case 1:
                ca50 ca50Var = (ca50) rl60Var.g();
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new i450(ca50Var, pp40Var2);
            case 2:
                ca50 ca50Var2 = (ca50) rl60Var.g();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new i450(ca50Var2, pp40Var3);
            case 3:
                ca50 ca50Var3 = (ca50) rl60Var.g();
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new i450(ca50Var3, pp40Var4);
            case 4:
                return new i450((j050) rl60Var.g(), qp40.g);
            case 5:
                return new i450((j050) rl60Var.g(), qp40.g);
            case 6:
                return new i450((c050) rl60Var.g(), qp40.g);
            case 7:
                return new i450((c050) rl60Var.g(), qp40.g);
            case 8:
                ax40 ax40Var = (ax40) rl60Var.g();
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new i450(ax40Var, pp40Var5);
            case 9:
                String str = ((sz40) rl60Var.g()).c.e;
                av50.b(str);
                return str;
            case 10:
                Set setSingleton = Collections.singleton(new i450((i050) rl60Var.g(), qp40.g));
                av50.b(setSingleton);
                return setSingleton;
            case 11:
                return new i450((yr50) rl60Var.g(), qp40.g);
            case 12:
                return new i450((yr50) rl60Var.g(), qp40.g);
            case 13:
                Set setSingleton2 = Collections.singleton(new i450((i050) rl60Var.g(), qp40.g));
                av50.b(setSingleton2);
                return setSingleton2;
            case 14:
                return new i450((e550) rl60Var.g(), qp40.f);
            case 15:
                return new i450((e550) rl60Var.g(), qp40.f);
            case 16:
                return new i450((e550) rl60Var.g(), qp40.f);
            case 17:
                return new i450((a950) rl60Var.g(), qp40.g);
            case 18:
                Set setSingleton3 = Collections.singleton(new i450((i050) rl60Var.g(), qp40.g));
                av50.b(setSingleton3);
                return setSingleton3;
            case 19:
                g550 g550Var = (g550) rl60Var.g();
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                return new i450(g550Var, pp40Var6);
            case 20:
                Set setSingleton4 = Collections.singleton(new i450((f550) rl60Var.g(), qp40.g));
                av50.b(setSingleton4);
                return setSingleton4;
            case 21:
                return new i450((d450) rl60Var.g(), qp40.g);
            case 22:
                return new f550((m150) rl60Var.g());
            case 23:
                c650 c650Var = (c650) rl60Var.g();
                av50.b(c650Var);
                return c650Var;
            case 24:
                n550 n550Var = (n550) rl60Var.g();
                av50.b(n550Var);
                return n550Var;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new i450((d750) rl60Var.g(), qp40.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                nj50 nj50Var = (nj50) rl60Var.g();
                pp40 pp40Var7 = qp40.a;
                av50.b(pp40Var7);
                return new i450(nj50Var, pp40Var7);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new p650((pa50) rl60Var.g());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                e750 e750Var = (e750) rl60Var.g();
                av50.b(e750Var);
                return e750Var;
            default:
                return new i450((d450) rl60Var.g(), qp40.g);
        }
    }
}
