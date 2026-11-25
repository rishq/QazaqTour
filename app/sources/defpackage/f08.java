package defpackage;

import android.net.ConnectivityManager;
import com.qazaqtour.qazaqtour.ui.passport.StampBookActivity;
import com.qazaqtour.qazaqtour.ui.settings.contacts.remove.RemoveContactsFragment;
import com.qazaqtour.qazaqtour.util.debugdrawer.loglevel.LogLevelPickerFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f08 implements p61 {
    public final /* synthetic */ byte b;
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
    public final dor u;
    public final dor v;
    public final dor w;
    public final dor x;
    public final dor y;

    public f08(p28 p28Var, zx7 zx7Var, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = p28Var;
                this.d = gdw.a(new e08(p28Var, this, 1, (byte) 26));
                this.e = gdw.a(new e08(p28Var, this, 2, (byte) 26));
                this.f = gdw.a(new e08(p28Var, this, 3, (byte) 26));
                this.g = gdw.a(new e08(p28Var, this, 4, (byte) 26));
                this.h = gdw.a(new e08(p28Var, this, 5, (byte) 26));
                this.q = new e08(p28Var, this, 0, (byte) 26);
                this.i = gdw.a(new e08(p28Var, this, 7, (byte) 26));
                this.j = gdw.a(new e08(p28Var, this, 8, (byte) 26));
                this.r = new e08(p28Var, this, 6, (byte) 26);
                this.s = new e08(p28Var, this, 9, (byte) 26);
                this.t = new e08(p28Var, this, 10, (byte) 26);
                this.u = new e08(p28Var, this, 11, (byte) 26);
                this.k = gdw.a(new e08(p28Var, this, 13, (byte) 26));
                this.v = new e08(p28Var, this, 12, (byte) 26);
                this.w = new e08(p28Var, this, 14, (byte) 26);
                this.l = gdw.a(new e08(p28Var, this, 16, (byte) 26));
                this.m = gdw.a(new e08(p28Var, this, 17, (byte) 26));
                this.n = gdw.a(new e08(p28Var, this, 18, (byte) 26));
                this.o = gdw.a(new e08(p28Var, this, 19, (byte) 26));
                this.p = gdw.a(new e08(p28Var, this, 20, (byte) 26));
                this.x = new e08(p28Var, this, 15, (byte) 26);
                this.y = new e08(p28Var, this, 21, (byte) 26);
                break;
            default:
                this.c = p28Var;
                this.d = gdw.a(new e08(p28Var, this, 1, (byte) 0));
                this.e = gdw.a(new e08(p28Var, this, 2, (byte) 0));
                this.f = gdw.a(new e08(p28Var, this, 3, (byte) 0));
                this.g = gdw.a(new e08(p28Var, this, 4, (byte) 0));
                this.h = gdw.a(new e08(p28Var, this, 5, (byte) 0));
                this.q = new e08(p28Var, this, 0, (byte) 0);
                this.i = gdw.a(new e08(p28Var, this, 7, (byte) 0));
                this.j = gdw.a(new e08(p28Var, this, 8, (byte) 0));
                this.r = new e08(p28Var, this, 6, (byte) 0);
                this.s = new e08(p28Var, this, 9, (byte) 0);
                this.t = new e08(p28Var, this, 10, (byte) 0);
                this.u = new e08(p28Var, this, 11, (byte) 0);
                this.k = gdw.a(new e08(p28Var, this, 13, (byte) 0));
                this.v = new e08(p28Var, this, 12, (byte) 0);
                this.w = new e08(p28Var, this, 14, (byte) 0);
                this.l = gdw.a(new e08(p28Var, this, 16, (byte) 0));
                this.m = gdw.a(new e08(p28Var, this, 17, (byte) 0));
                this.n = gdw.a(new e08(p28Var, this, 18, (byte) 0));
                this.o = gdw.a(new e08(p28Var, this, 19, (byte) 0));
                this.p = gdw.a(new e08(p28Var, this, 20, (byte) 0));
                this.x = new e08(p28Var, this, 15, (byte) 0);
                this.y = new e08(p28Var, this, 21, (byte) 0);
                break;
        }
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        dor dorVar = this.y;
        dor dorVar2 = this.x;
        dor dorVar3 = this.w;
        dor dorVar4 = this.v;
        dor dorVar5 = this.u;
        dor dorVar6 = this.t;
        dor dorVar7 = this.s;
        dor dorVar8 = this.r;
        dor dorVar9 = this.q;
        switch (b) {
            case 0:
                pl1 pl1VarA = xfg.a(9);
                pl1VarA.g(g5q.class, (e08) dorVar9);
                pl1VarA.g(ihs.class, (e08) dorVar8);
                pl1VarA.g(iet.class, (e08) dorVar7);
                pl1VarA.g(mgt.class, (e08) dorVar6);
                pl1VarA.g(art.class, (e08) dorVar5);
                pl1VarA.g(net.class, (e08) dorVar4);
                pl1VarA.g(xcp.class, (e08) dorVar3);
                pl1VarA.g(b9y.class, (e08) dorVar2);
                pl1VarA.g(xdj.class, (e08) dorVar);
                ((LogLevelPickerFragment) obj).r = new el20(pl1VarA.d(true));
                break;
            case 1:
                pl1 pl1VarA2 = xfg.a(9);
                pl1VarA2.g(g5q.class, (e08) dorVar9);
                pl1VarA2.g(ihs.class, (e08) dorVar8);
                pl1VarA2.g(iet.class, (e08) dorVar7);
                pl1VarA2.g(mgt.class, (e08) dorVar6);
                pl1VarA2.g(art.class, (e08) dorVar5);
                pl1VarA2.g(net.class, (e08) dorVar4);
                pl1VarA2.g(xcp.class, (e08) dorVar3);
                pl1VarA2.g(b9y.class, (e08) dorVar2);
                pl1VarA2.g(c1t.class, (e08) dorVar);
                ((RemoveContactsFragment) obj).b = new el20(pl1VarA2.d(true));
                break;
            default:
                StampBookActivity stampBookActivity = (StampBookActivity) obj;
                p28 p28Var = this.c;
                stampBookActivity.h = (ast) p28Var.n6.get();
                stampBookActivity.k = (ofy) p28Var.c3.get();
                stampBookActivity.l = (ConnectivityManager) p28Var.W2.get();
                stampBookActivity.m = (s0o) p28Var.N3.get();
                stampBookActivity.n = p28Var.N();
                pl1 pl1VarA3 = xfg.a(9);
                pl1VarA3.g(g5q.class, (k28) dorVar9);
                pl1VarA3.g(ihs.class, (k28) dorVar8);
                pl1VarA3.g(iet.class, (k28) dorVar7);
                pl1VarA3.g(mgt.class, (k28) dorVar6);
                pl1VarA3.g(art.class, (k28) dorVar5);
                pl1VarA3.g(net.class, (k28) dorVar4);
                pl1VarA3.g(xcp.class, (k28) dorVar3);
                pl1VarA3.g(b9y.class, (k28) dorVar2);
                pl1VarA3.g(y0x.class, (k28) dorVar);
                stampBookActivity.q = new el20(pl1VarA3.d(true));
                break;
        }
    }

    public f08(p28 p28Var) {
        this.b = (byte) 2;
        this.c = p28Var;
        this.d = gdw.a(new k28(p28Var, this, 1, (byte) 3));
        this.e = gdw.a(new k28(p28Var, this, 2, (byte) 3));
        this.f = gdw.a(new k28(p28Var, this, 3, (byte) 3));
        this.g = gdw.a(new k28(p28Var, this, 4, (byte) 3));
        this.h = gdw.a(new k28(p28Var, this, 5, (byte) 3));
        this.q = new k28(p28Var, this, 0, (byte) 3);
        this.i = gdw.a(new k28(p28Var, this, 7, (byte) 3));
        this.j = gdw.a(new k28(p28Var, this, 8, (byte) 3));
        this.r = new k28(p28Var, this, 6, (byte) 3);
        this.s = new k28(p28Var, this, 9, (byte) 3);
        this.t = new k28(p28Var, this, 10, (byte) 3);
        this.u = new k28(p28Var, this, 11, (byte) 3);
        this.k = gdw.a(new k28(p28Var, this, 13, (byte) 3));
        this.v = new k28(p28Var, this, 12, (byte) 3);
        this.w = new k28(p28Var, this, 14, (byte) 3);
        this.l = gdw.a(new k28(p28Var, this, 16, (byte) 3));
        this.m = gdw.a(new k28(p28Var, this, 17, (byte) 3));
        this.n = gdw.a(new k28(p28Var, this, 18, (byte) 3));
        this.o = gdw.a(new k28(p28Var, this, 19, (byte) 3));
        this.p = gdw.a(new k28(p28Var, this, 20, (byte) 3));
        this.x = new k28(p28Var, this, 15, (byte) 3);
        this.y = new k28(p28Var, this, 21, (byte) 3);
    }
}
