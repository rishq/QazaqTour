package defpackage;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ho40 implements sl60 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final wl60 c;

    public ho40(rl60 rl60Var, tl60 tl60Var) {
        this.a = (byte) 19;
        this.c = rl60Var;
        this.b = tl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        View view;
        byte b = 1;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                return new go40((Context) ((tl60) this.b).a, (mp60) ((tl60) this.c).a);
            case 1:
                Context context = (Context) ((tl60) this.b).a;
                jo40 jo40Var = (jo40) this.c;
                return new uo40(context, new m330((vl8) jo40Var.c.a, (io40) jo40Var.b.g(), (byte) 9));
            case 2:
                return new ym30(((ul60) this.b).g(), ((ul60) this.c).g());
            case 3:
                return ((gi40) this.b).B(((xl60) this.c).g());
            case 4:
                return new xl50(((bi40) this.b).b(), ((Integer) qb40.d.c.a(xa40.ac)).intValue(), (ScheduledExecutorService) this.c.g());
            case 5:
                return new xl50(new xj50(((q050) ((ya50) this.b).b).a(), (byte) 2), ((Integer) qb40.d.c.a(xa40.fc)).intValue(), (ScheduledExecutorService) this.c.g());
            case 6:
                return new xl50(((bi40) this.b).c(), ((Integer) qb40.d.c.a(xa40.bc)).intValue(), (ScheduledExecutorService) this.c.g());
            case 7:
                Boolean bool = (Boolean) qb40.a().a(xa40.o5);
                bool.booleanValue();
                return true == bool.booleanValue() ? ((dy40) this.b).b() : ((kb40) this.c).c();
            case 8:
                return new qy40((gt40) ((gy40) this.b).b.f, (Executor) this.c.g());
            case 9:
                return new z150(((xl60) this.b).g(), ((lz40) this.c).a());
            case 10:
                Set setG = ((xl60) this.c).g();
                b350 b350Var = (b350) this.b;
                z050 z050Var = (z050) b350Var.r;
                if (z050Var != null) {
                    return z050Var;
                }
                z050 z050Var2 = new z050(setG);
                b350Var.r = z050Var2;
                return z050Var2;
            case 11:
                Set setU = ((m330) this.b).u((i050) ((rl60) this.c).g());
                av50.b(setU);
                return setU;
            case 12:
                return new i450(new fy40((gt40) ((m330) this.b).d, b), (Executor) this.c.g());
            case 13:
                fp50 fp50VarA = ((lz40) this.b).a();
                JSONObject jSONObject = (JSONObject) ((p550) this.c).b.c;
                av50.b(jSONObject);
                return new c650(fp50VarA, jSONObject);
            case 14:
                return new i450(new z850(((t550) this.b).b.a()), (Executor) this.c.g());
            case 15:
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new mxt(pp40Var, ((r750) this.b).g(), new f000((Object) pp40Var, (Object) ((r750) ((sf40) this.c).b).g(), (byte) 18));
            case 16:
                x550 x550Var = (x550) ((bn50) this.b).g();
                b650 b650VarA = ((sf40) this.c).a();
                d850 d850Var = new d850("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
                synchronized (b650VarA) {
                    view = b650VarA.o;
                }
                d850Var.b = view;
                d850Var.c = b650VarA.i();
                d850Var.d = x550Var;
                d850Var.e = false;
                d850Var.f = false;
                if (b650VarA.m() != null) {
                    b650VarA.m().X0(d850Var);
                }
                return d850Var;
            case 17:
                return new a950((n150) ((rl60) this.b).g(), ((lz40) this.c).a());
            case 18:
                return new o950(mq50.G(((fs40) this.b).b.a()), (n950) ((rl60) this.c).g());
            case 19:
                return new v950((i840) this.c.g(), (no50) ((tl60) this.b).a);
            case 20:
                return new ba50((i840) ((wl60) this.b).g(), ((ul60) this.c).g());
            case 21:
                return new cb50((gv40) ((tl60) this.b).a, new qvy(((bb50) this.c).b.a, (byte) 22));
            case 22:
                pp40 pp40Var2 = qp40.b;
                av50.b(pp40Var2);
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new gi40(pp40Var2, pp40Var3, new ed50((Context) ((u950) this.b).b.g(), pp40Var3, (byte) 0), false, rl60.a((ar40) this.c), (byte) 9);
            case 23:
                Map map = ((vl60) this.b).a;
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new od50(map, pp40Var4, new j250(((x050) this.c).b.g()));
            case 24:
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new xd50(pp40Var5, ((ya50) this.b).a(), rl60.a((ar40) this.c), b2);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new se50(((ar40) this.b).b(), ((hu40) this.c).g());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ue50(((re50) this.b).g(), ((hu40) this.c).g());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                te50 te50Var = (te50) ((rl60) this.b).g();
                ho40 ho40Var = (ho40) this.c;
                return new ba50(te50Var, new ue50(((re50) ho40Var.b).g(), ((hu40) ho40Var.c).g()));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new xl50(((mb40) this.b).b(), ((Integer) qb40.d.c.a(xa40.Xb)).intValue(), (ScheduledExecutorService) this.c.g());
            default:
                return new xl50(((vz40) this.b).a(), ((Integer) qb40.d.c.a(xa40.Wb)).intValue(), (ScheduledExecutorService) this.c.g());
        }
    }

    public /* synthetic */ ho40(Object obj, wl60 wl60Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = wl60Var;
    }
}
