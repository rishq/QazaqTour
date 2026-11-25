package defpackage;

import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListOverflowFragment;
import com.qazaqtour.qazaqtour.ui.settings.contacts.sync.ContactSettingsFragment;
import com.qazaqtour.qazaqtour.ui.settings.notifications.NotificationSettingsFragment;
import com.qazaqtour.qazaqtour.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uy7 implements p61 {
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
    public final Object q;
    public final dor r;
    public final dor s;
    public final dor t;
    public final dor u;
    public final dor v;
    public final dor w;
    public final dor x;
    public final dor y;
    public final dor z;

    public uy7(p28 p28Var, zx7 zx7Var, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = p28Var;
                this.d = gdw.a(new e08(p28Var, this, 1, (byte) 4));
                this.e = gdw.a(new e08(p28Var, this, 2, (byte) 4));
                this.f = gdw.a(new e08(p28Var, this, 3, (byte) 4));
                this.g = gdw.a(new e08(p28Var, this, 4, (byte) 4));
                this.h = gdw.a(new e08(p28Var, this, 5, (byte) 4));
                this.q = new e08(p28Var, this, 0, (byte) 4);
                this.i = gdw.a(new e08(p28Var, this, 7, (byte) 4));
                this.j = gdw.a(new e08(p28Var, this, 8, (byte) 4));
                this.r = new e08(p28Var, this, 6, (byte) 4);
                this.s = new e08(p28Var, this, 9, (byte) 4);
                this.t = new e08(p28Var, this, 10, (byte) 4);
                this.u = new e08(p28Var, this, 11, (byte) 4);
                this.k = gdw.a(new e08(p28Var, this, 13, (byte) 4));
                this.v = new e08(p28Var, this, 12, (byte) 4);
                this.w = new e08(p28Var, this, 14, (byte) 4);
                this.l = gdw.a(new e08(p28Var, this, 16, (byte) 4));
                this.m = gdw.a(new e08(p28Var, this, 17, (byte) 4));
                this.n = gdw.a(new e08(p28Var, this, 18, (byte) 4));
                this.o = gdw.a(new e08(p28Var, this, 19, (byte) 4));
                this.p = gdw.a(new e08(p28Var, this, 20, (byte) 4));
                this.x = new e08(p28Var, this, 15, (byte) 4);
                this.y = gdw.a(new e08(p28Var, this, 22, (byte) 4));
                this.z = new e08(p28Var, this, 21, (byte) 4);
                break;
            default:
                this.c = p28Var;
                this.q = zx7Var;
                this.d = gdw.a(new rx7(p28Var, this, 1, (byte) 10));
                this.e = gdw.a(new rx7(p28Var, this, 2, (byte) 10));
                this.f = gdw.a(new rx7(p28Var, this, 3, (byte) 10));
                this.g = gdw.a(new rx7(p28Var, this, 4, (byte) 10));
                this.h = gdw.a(new rx7(p28Var, this, 5, (byte) 10));
                this.r = new rx7(p28Var, this, 0, (byte) 10);
                this.i = gdw.a(new rx7(p28Var, this, 7, (byte) 10));
                this.j = gdw.a(new rx7(p28Var, this, 8, (byte) 10));
                this.s = new rx7(p28Var, this, 6, (byte) 10);
                this.t = new rx7(p28Var, this, 9, (byte) 10);
                this.u = new rx7(p28Var, this, 10, (byte) 10);
                this.v = new rx7(p28Var, this, 11, (byte) 10);
                this.k = gdw.a(new rx7(p28Var, this, 13, (byte) 10));
                this.w = new rx7(p28Var, this, 12, (byte) 10);
                this.x = new rx7(p28Var, this, 14, (byte) 10);
                this.l = gdw.a(new rx7(p28Var, this, 16, (byte) 10));
                this.m = gdw.a(new rx7(p28Var, this, 17, (byte) 10));
                this.n = gdw.a(new rx7(p28Var, this, 18, (byte) 10));
                this.o = gdw.a(new rx7(p28Var, this, 19, (byte) 10));
                this.p = gdw.a(new rx7(p28Var, this, 20, (byte) 10));
                this.y = new rx7(p28Var, this, 15, (byte) 10);
                this.z = new rx7(p28Var, this, 21, (byte) 10);
                break;
        }
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        dor dorVar = this.y;
        p28 p28Var = this.c;
        dor dorVar2 = this.z;
        dor dorVar3 = this.x;
        dor dorVar4 = this.w;
        dor dorVar5 = this.v;
        dor dorVar6 = this.u;
        dor dorVar7 = this.t;
        dor dorVar8 = this.s;
        dor dorVar9 = this.r;
        Object obj2 = this.q;
        switch (b) {
            case 0:
                ContactSettingsFragment contactSettingsFragment = (ContactSettingsFragment) obj;
                pl1 pl1VarA = xfg.a(9);
                pl1VarA.g(g5q.class, (rx7) dorVar9);
                pl1VarA.g(ihs.class, (rx7) dorVar8);
                pl1VarA.g(iet.class, (rx7) dorVar7);
                pl1VarA.g(mgt.class, (rx7) dorVar6);
                pl1VarA.g(art.class, (rx7) dorVar5);
                pl1VarA.g(net.class, (rx7) dorVar4);
                pl1VarA.g(xcp.class, (rx7) dorVar3);
                pl1VarA.g(b9y.class, (rx7) dorVar);
                pl1VarA.g(ea6.class, (rx7) dorVar2);
                contactSettingsFragment.b = new el20(pl1VarA.d(true));
                contactSettingsFragment.e = (mvv) ((zx7) obj2).p.get();
                break;
            case 1:
                pl1 pl1VarA2 = xfg.a(9);
                pl1VarA2.g(g5q.class, (e08) obj2);
                pl1VarA2.g(ihs.class, (e08) dorVar9);
                pl1VarA2.g(iet.class, (e08) dorVar8);
                pl1VarA2.g(mgt.class, (e08) dorVar7);
                pl1VarA2.g(art.class, (e08) dorVar6);
                pl1VarA2.g(net.class, (e08) dorVar5);
                pl1VarA2.g(xcp.class, (e08) dorVar4);
                pl1VarA2.g(b9y.class, (e08) dorVar3);
                pl1VarA2.g(dcn.class, (e08) dorVar2);
                ((NotificationSettingsFragment) obj).b = new el20(pl1VarA2.d(true));
                p28Var.v1();
                break;
            case 2:
                pl1 pl1VarA3 = xfg.a(9);
                pl1VarA3.g(g5q.class, (k28) obj2);
                pl1VarA3.g(ihs.class, (k28) dorVar9);
                pl1VarA3.g(iet.class, (k28) dorVar8);
                pl1VarA3.g(mgt.class, (k28) dorVar7);
                pl1VarA3.g(art.class, (k28) dorVar6);
                pl1VarA3.g(net.class, (k28) dorVar5);
                pl1VarA3.g(xcp.class, (k28) dorVar4);
                pl1VarA3.g(b9y.class, (k28) dorVar3);
                pl1VarA3.g(gt20.class, (k28) dorVar2);
                ((WaypointListBottomSheetFragment) obj).r = new el20(pl1VarA3.d(true));
                break;
            default:
                ConnectionsListOverflowFragment connectionsListOverflowFragment = (ConnectionsListOverflowFragment) obj;
                connectionsListOverflowFragment.b = ((d28) obj2).b();
                pl1 pl1VarA4 = xfg.a(9);
                pl1VarA4.g(g5q.class, (k28) dorVar9);
                pl1VarA4.g(ihs.class, (k28) dorVar8);
                pl1VarA4.g(iet.class, (k28) dorVar7);
                pl1VarA4.g(mgt.class, (k28) dorVar6);
                pl1VarA4.g(art.class, (k28) dorVar5);
                pl1VarA4.g(net.class, (k28) dorVar4);
                pl1VarA4.g(xcp.class, (k28) dorVar3);
                pl1VarA4.g(b9y.class, (k28) dorVar);
                pl1VarA4.g(o46.class, (k28) dorVar2);
                connectionsListOverflowFragment.f = new el20(pl1VarA4.d(true));
                break;
        }
    }

    public uy7(p28 p28Var, d28 d28Var) {
        this.b = (byte) 3;
        this.c = p28Var;
        this.q = d28Var;
        this.d = gdw.a(new k28(p28Var, this, 1, (byte) 28));
        this.e = gdw.a(new k28(p28Var, this, 2, (byte) 28));
        this.f = gdw.a(new k28(p28Var, this, 3, (byte) 28));
        this.g = gdw.a(new k28(p28Var, this, 4, (byte) 28));
        this.h = gdw.a(new k28(p28Var, this, 5, (byte) 28));
        this.r = new k28(p28Var, this, 0, (byte) 28);
        this.i = gdw.a(new k28(p28Var, this, 7, (byte) 28));
        this.j = gdw.a(new k28(p28Var, this, 8, (byte) 28));
        this.s = new k28(p28Var, this, 6, (byte) 28);
        this.t = new k28(p28Var, this, 9, (byte) 28);
        this.u = new k28(p28Var, this, 10, (byte) 28);
        this.v = new k28(p28Var, this, 11, (byte) 28);
        this.k = gdw.a(new k28(p28Var, this, 13, (byte) 28));
        this.w = new k28(p28Var, this, 12, (byte) 28);
        this.x = new k28(p28Var, this, 14, (byte) 28);
        this.l = gdw.a(new k28(p28Var, this, 16, (byte) 28));
        this.m = gdw.a(new k28(p28Var, this, 17, (byte) 28));
        this.n = gdw.a(new k28(p28Var, this, 18, (byte) 28));
        this.o = gdw.a(new k28(p28Var, this, 19, (byte) 28));
        this.p = gdw.a(new k28(p28Var, this, 20, (byte) 28));
        this.y = new k28(p28Var, this, 15, (byte) 28);
        this.z = new k28(p28Var, this, 21, (byte) 28);
    }

    public uy7(p28 p28Var) {
        this.b = (byte) 2;
        this.c = p28Var;
        this.d = gdw.a(new k28(p28Var, this, 1, (byte) 17));
        this.e = gdw.a(new k28(p28Var, this, 2, (byte) 17));
        this.f = gdw.a(new k28(p28Var, this, 3, (byte) 17));
        this.g = gdw.a(new k28(p28Var, this, 4, (byte) 17));
        this.h = gdw.a(new k28(p28Var, this, 5, (byte) 17));
        this.q = new k28(p28Var, this, 0, (byte) 17);
        this.i = gdw.a(new k28(p28Var, this, 7, (byte) 17));
        this.j = gdw.a(new k28(p28Var, this, 8, (byte) 17));
        this.r = new k28(p28Var, this, 6, (byte) 17);
        this.s = new k28(p28Var, this, 9, (byte) 17);
        this.t = new k28(p28Var, this, 10, (byte) 17);
        this.u = new k28(p28Var, this, 11, (byte) 17);
        this.k = gdw.a(new k28(p28Var, this, 13, (byte) 17));
        this.v = new k28(p28Var, this, 12, (byte) 17);
        this.w = new k28(p28Var, this, 14, (byte) 17);
        this.l = gdw.a(new k28(p28Var, this, 16, (byte) 17));
        this.m = gdw.a(new k28(p28Var, this, 17, (byte) 17));
        this.n = gdw.a(new k28(p28Var, this, 18, (byte) 17));
        this.o = gdw.a(new k28(p28Var, this, 19, (byte) 17));
        this.p = gdw.a(new k28(p28Var, this, 20, (byte) 17));
        this.x = new k28(p28Var, this, 15, (byte) 17);
        this.y = gdw.a(new k28(p28Var, this, 22, (byte) 17));
        this.z = new k28(p28Var, this, 21, (byte) 17);
    }
}
