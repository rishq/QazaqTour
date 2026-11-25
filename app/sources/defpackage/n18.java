package defpackage;

import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import dagger.android.support.a;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n18 implements p61 {
    public final dor A;
    public final dor B;
    public final dor C;
    public final dor D;
    public final dor E;
    public final /* synthetic */ byte b = 0;
    public final p28 c;
    public final dor d;
    public final dor e;
    public final dor f;
    public final dor g;
    public final dor h;
    public final dor i;
    public final dor j;
    public final dor k;
    public final dor l;
    public final dor m;
    public final dor n;
    public final dor o;
    public final dor p;
    public final dor q;
    public final dor r;
    public final dor s;
    public final dor t;
    public final Object u;
    public final Object v;
    public final dor w;
    public final dor x;
    public final dor y;
    public final dor z;

    public n18(p28 p28Var, cv5 cv5Var) {
        this.c = p28Var;
        this.u = cv5Var;
        this.d = gdw.a(new e08(p28Var, this, 1, HttpConstants.CR));
        this.e = gdw.a(new e08(p28Var, this, 2, HttpConstants.CR));
        this.f = gdw.a(new e08(p28Var, this, 3, HttpConstants.CR));
        this.g = gdw.a(new e08(p28Var, this, 4, HttpConstants.CR));
        this.h = gdw.a(new e08(p28Var, this, 5, HttpConstants.CR));
        this.i = gdw.a(new e08(p28Var, this, 6, HttpConstants.CR));
        this.j = gdw.a(new e08(p28Var, this, 7, HttpConstants.CR));
        this.k = gdw.a(new e08(p28Var, this, 8, HttpConstants.CR));
        this.w = new e08(p28Var, this, 0, HttpConstants.CR);
        this.l = gdw.a(new e08(p28Var, this, 10, HttpConstants.CR));
        this.m = gdw.a(new e08(p28Var, this, 11, HttpConstants.CR));
        this.x = new e08(p28Var, this, 9, HttpConstants.CR);
        this.y = new e08(p28Var, this, 12, HttpConstants.CR);
        this.z = new e08(p28Var, this, 13, HttpConstants.CR);
        this.A = new e08(p28Var, this, 14, HttpConstants.CR);
        this.n = gdw.a(new e08(p28Var, this, 16, HttpConstants.CR));
        this.B = new e08(p28Var, this, 15, HttpConstants.CR);
        this.C = new e08(p28Var, this, 17, HttpConstants.CR);
        this.o = gdw.a(new e08(p28Var, this, 19, HttpConstants.CR));
        this.p = gdw.a(new e08(p28Var, this, 20, HttpConstants.CR));
        this.q = gdw.a(new e08(p28Var, this, 21, HttpConstants.CR));
        this.r = gdw.a(new e08(p28Var, this, 22, HttpConstants.CR));
        this.s = gdw.a(new e08(p28Var, this, 23, HttpConstants.CR));
        this.D = new e08(p28Var, this, 18, HttpConstants.CR);
        this.t = il9.b(new e08(p28Var, this, 25, HttpConstants.CR));
        this.v = il9.b(new e08(p28Var, this, 26, HttpConstants.CR));
        this.E = new e08(p28Var, this, 24, HttpConstants.CR);
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        dor dorVar = this.E;
        dor dorVar2 = this.D;
        dor dorVar3 = this.C;
        dor dorVar4 = this.B;
        dor dorVar5 = this.A;
        dor dorVar6 = this.z;
        dor dorVar7 = this.y;
        dor dorVar8 = this.x;
        dor dorVar9 = this.w;
        switch (b) {
            case 0:
                PlusEducationHubActivity plusEducationHubActivity = (PlusEducationHubActivity) obj;
                plusEducationHubActivity.c = p28Var.N();
                pl1 pl1VarA = xfg.a(9);
                pl1VarA.g(g5q.class, (e08) dorVar9);
                pl1VarA.g(ihs.class, (e08) dorVar8);
                pl1VarA.g(iet.class, (e08) dorVar7);
                pl1VarA.g(mgt.class, (e08) dorVar6);
                pl1VarA.g(art.class, (e08) dorVar5);
                pl1VarA.g(net.class, (e08) dorVar4);
                pl1VarA.g(xcp.class, (e08) dorVar3);
                pl1VarA.g(b9y.class, (e08) dorVar2);
                pl1VarA.g(skq.class, (e08) dorVar);
                plusEducationHubActivity.d = new el20(pl1VarA.d(true));
                break;
            case 1:
                PlusWelcomeFragment plusWelcomeFragment = (PlusWelcomeFragment) obj;
                a.a(plusWelcomeFragment, p28Var.N());
                pl1 pl1VarA2 = xfg.a(9);
                pl1VarA2.g(g5q.class, (e08) dorVar9);
                pl1VarA2.g(ihs.class, (e08) dorVar8);
                pl1VarA2.g(iet.class, (e08) dorVar7);
                pl1VarA2.g(mgt.class, (e08) dorVar6);
                pl1VarA2.g(art.class, (e08) dorVar5);
                pl1VarA2.g(net.class, (e08) dorVar4);
                pl1VarA2.g(xcp.class, (e08) dorVar3);
                pl1VarA2.g(b9y.class, (e08) dorVar2);
                pl1VarA2.g(hlq.class, (e08) dorVar);
                plusWelcomeFragment.viewModelFactory = new el20(pl1VarA2.d(true));
                plusWelcomeFragment.telemetry = (ofy) p28Var.c3.get();
                break;
            default:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA3 = xfg.a(9);
                pl1VarA3.g(g5q.class, (e48) dorVar9);
                pl1VarA3.g(ihs.class, (e48) dorVar8);
                pl1VarA3.g(iet.class, (e48) dorVar7);
                pl1VarA3.g(mgt.class, (e48) dorVar6);
                pl1VarA3.g(art.class, (e48) dorVar5);
                pl1VarA3.g(net.class, (e48) dorVar4);
                pl1VarA3.g(xcp.class, (e48) dorVar3);
                pl1VarA3.g(b9y.class, (e48) dorVar2);
                pl1VarA3.g(bju.class, (e48) dorVar);
                saveToListBottomSheetFragment.s = new el20(pl1VarA3.d(true));
                p28Var.o2();
                pk5 pk5Var = (pk5) this.u;
                xs4 xs4Var = (xs4) this.v;
                saveToListBottomSheetFragment.v = gzs.b(pk5Var, (mk1) ((dor) xs4Var.c).get(), gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) ((dor) xs4Var.c).get(), (u8h) p28Var.p4.get()), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get()), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
                saveToListBottomSheetFragment.w = (tfj) p28Var.D2.get();
                saveToListBottomSheetFragment.x = new xcj((hz0) p28Var.T2.get(), (byte) 0);
                saveToListBottomSheetFragment.y = (ys00) this.t.get();
                break;
        }
    }

    public n18(p28 p28Var, pv5 pv5Var, PlusWelcomeFragment plusWelcomeFragment) {
        this.c = p28Var;
        this.u = plusWelcomeFragment;
        this.v = pv5Var;
        this.d = gdw.a(new e08(p28Var, this, 1, (byte) 14));
        this.e = gdw.a(new e08(p28Var, this, 2, (byte) 14));
        this.f = gdw.a(new e08(p28Var, this, 3, (byte) 14));
        this.g = gdw.a(new e08(p28Var, this, 4, (byte) 14));
        this.h = gdw.a(new e08(p28Var, this, 5, (byte) 14));
        this.i = gdw.a(new e08(p28Var, this, 6, (byte) 14));
        this.j = gdw.a(new e08(p28Var, this, 7, (byte) 14));
        this.k = gdw.a(new e08(p28Var, this, 8, (byte) 14));
        this.w = new e08(p28Var, this, 0, (byte) 14);
        this.l = gdw.a(new e08(p28Var, this, 10, (byte) 14));
        this.m = gdw.a(new e08(p28Var, this, 11, (byte) 14));
        this.x = new e08(p28Var, this, 9, (byte) 14);
        this.y = new e08(p28Var, this, 12, (byte) 14);
        this.z = new e08(p28Var, this, 13, (byte) 14);
        this.A = new e08(p28Var, this, 14, (byte) 14);
        this.n = gdw.a(new e08(p28Var, this, 16, (byte) 14));
        this.B = new e08(p28Var, this, 15, (byte) 14);
        this.C = new e08(p28Var, this, 17, (byte) 14);
        this.o = gdw.a(new e08(p28Var, this, 19, (byte) 14));
        this.p = gdw.a(new e08(p28Var, this, 20, (byte) 14));
        this.q = gdw.a(new e08(p28Var, this, 21, (byte) 14));
        this.r = gdw.a(new e08(p28Var, this, 22, (byte) 14));
        this.s = gdw.a(new e08(p28Var, this, 23, (byte) 14));
        this.D = new e08(p28Var, this, 18, (byte) 14);
        this.t = il9.b(new e08(p28Var, this, 25, (byte) 14));
        this.E = new e08(p28Var, this, 24, (byte) 14);
    }

    public n18(p28 p28Var, xs4 xs4Var, pk5 pk5Var) {
        this.c = p28Var;
        this.v = xs4Var;
        this.u = pk5Var;
        byte b = 0;
        this.d = gdw.a(new e48(p28Var, this, 1, b));
        this.e = gdw.a(new e48(p28Var, this, 2, b));
        this.f = gdw.a(new e48(p28Var, this, 3, b));
        this.g = gdw.a(new e48(p28Var, this, 4, b));
        this.h = gdw.a(new e48(p28Var, this, 5, b));
        this.i = gdw.a(new e48(p28Var, this, 6, b));
        this.j = gdw.a(new e48(p28Var, this, 7, b));
        this.k = gdw.a(new e48(p28Var, this, 8, b));
        this.w = new e48(p28Var, this, b, b);
        this.l = gdw.a(new e48(p28Var, this, 10, b));
        this.m = gdw.a(new e48(p28Var, this, 11, b));
        this.x = new e48(p28Var, this, 9, b);
        this.y = new e48(p28Var, this, 12, b);
        this.z = new e48(p28Var, this, 13, b);
        this.A = new e48(p28Var, this, 14, b);
        this.n = gdw.a(new e48(p28Var, this, 16, b));
        this.B = new e48(p28Var, this, 15, b);
        this.C = new e48(p28Var, this, 17, b);
        this.o = gdw.a(new e48(p28Var, this, 19, b));
        this.p = gdw.a(new e48(p28Var, this, 20, b));
        this.q = gdw.a(new e48(p28Var, this, 21, b));
        this.r = gdw.a(new e48(p28Var, this, 22, b));
        this.s = gdw.a(new e48(p28Var, this, 23, b));
        this.D = new e48(p28Var, this, 18, b);
        this.E = new e48(p28Var, this, 24, b);
        this.t = gdw.a(new e48(p28Var, this, 25, b));
    }
}
