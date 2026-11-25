package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i93 implements sy0, xa0 {
    public final /* synthetic */ byte a = 1;
    public final Map b;

    public i93(long j, double d, double d2) {
        Pair pair = new Pair("battery level start", new wc0(d));
        Pair pair2 = new Pair("battery level end", new wc0(d2));
        vu9 vu9Var = wu9.c;
        this.b = sjk.e(pair, pair2, new Pair("session duration seconds", new jz0(wu9.q(j, cv9.SECONDS))));
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        byte b = this.a;
        Map map = this.b;
        gb0Var.getClass();
        switch (b) {
            case 0:
                gb0Var.b("android session battery level", map);
                break;
            default:
                gb0Var.b("user missing referral link", map);
                break;
        }
    }

    @Override // defpackage.sy0
    public final String c() {
        switch (this.a) {
            case 0:
                return fbu.l("android session battery level : ", this.b);
            default:
                return fbu.l("user missing referral link : ", this.b);
        }
    }

    public i93(long j) {
        this.b = sjk.e(new Pair("user remote id", new jz0(j)), new Pair("banner location", new sz0("unknown")));
    }
}
