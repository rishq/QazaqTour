package defpackage;

import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.alltrails.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p18 implements p61 {
    public Object A;
    public Object B;
    public final /* synthetic */ byte b = 3;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;
    public Object q;
    public Object r;
    public Object s;
    public Object t;
    public Object u;
    public Object v;
    public Object w;
    public Object x;
    public Object y;
    public Object z;

    public p18(p28 p28Var, zx7 zx7Var) {
        this.c = p28Var;
        this.r = zx7Var;
        byte b = 15;
        this.d = gdw.a(new e08(p28Var, this, 1, b));
        this.e = gdw.a(new e08(p28Var, this, 2, b));
        this.f = gdw.a(new e08(p28Var, this, 3, b));
        this.g = gdw.a(new e08(p28Var, this, 4, b));
        this.h = gdw.a(new e08(p28Var, this, 5, b));
        this.t = new e08(p28Var, this, 0, b);
        this.i = gdw.a(new e08(p28Var, this, 7, b));
        this.j = gdw.a(new e08(p28Var, this, 8, b));
        this.u = new e08(p28Var, this, 6, b);
        this.v = new e08(p28Var, this, 9, b);
        this.w = new e08(p28Var, this, 10, b);
        this.x = new e08(p28Var, this, 11, b);
        this.k = gdw.a(new e08(p28Var, this, 13, b));
        this.y = new e08(p28Var, this, 12, b);
        this.z = new e08(p28Var, this, 14, b);
        this.l = gdw.a(new e08(p28Var, this, 16, b));
        this.m = gdw.a(new e08(p28Var, this, 17, b));
        this.n = gdw.a(new e08(p28Var, this, 18, b));
        this.o = gdw.a(new e08(p28Var, this, 19, b));
        this.p = gdw.a(new e08(p28Var, this, 20, b));
        this.A = new e08(p28Var, this, 15, b);
        this.q = gdw.a(new e08(p28Var, this, 22, b));
        this.s = gdw.a(new e08(p28Var, this, 23, b));
        this.B = new e08(p28Var, this, 21, b);
    }

    public void a(int i, byte[] bArr) {
        if (((byte[]) this.g) != null) {
            Integer numValueOf = Integer.valueOf(i);
            int i2 = vi50.a;
            if (!numValueOf.equals(3) && Objects.equals((Integer) this.h, 3)) {
                return;
            }
        }
        this.g = (byte[]) bArr.clone();
        this.h = Integer.valueOf(i);
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 0:
                PrivacySettingsFragment privacySettingsFragment = (PrivacySettingsFragment) obj;
                pl1 pl1VarA = xfg.a(9);
                pl1VarA.g(g5q.class, (e08) this.t);
                pl1VarA.g(ihs.class, (e08) this.u);
                pl1VarA.g(iet.class, (e08) this.v);
                pl1VarA.g(mgt.class, (e08) this.w);
                pl1VarA.g(art.class, (e08) this.x);
                pl1VarA.g(net.class, (e08) this.y);
                pl1VarA.g(xcp.class, (e08) this.z);
                pl1VarA.g(b9y.class, (e08) this.A);
                pl1VarA.g(m9r.class, (e08) this.B);
                privacySettingsFragment.b = new el20(pl1VarA.d(true));
                privacySettingsFragment.c = (hz0) ((p28) this.c).T2.get();
                privacySettingsFragment.d = (mvv) ((zx7) this.r).p.get();
                break;
            case 1:
                pl1 pl1VarA2 = xfg.a(9);
                pl1VarA2.g(g5q.class, (k28) this.t);
                pl1VarA2.g(ihs.class, (k28) this.u);
                pl1VarA2.g(iet.class, (k28) this.v);
                pl1VarA2.g(mgt.class, (k28) this.w);
                pl1VarA2.g(art.class, (k28) this.x);
                pl1VarA2.g(net.class, (k28) this.y);
                pl1VarA2.g(xcp.class, (k28) this.z);
                pl1VarA2.g(b9y.class, (k28) this.A);
                pl1VarA2.g(tmw.class, (k28) this.B);
                ((SmartDownloadActivity) obj).c = new el20(pl1VarA2.d(true));
                break;
            default:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = (SaveToListBottomSheetFragment) obj;
                pl1 pl1VarA3 = xfg.a(9);
                pl1VarA3.g(g5q.class, (e48) this.t);
                pl1VarA3.g(ihs.class, (e48) this.u);
                pl1VarA3.g(iet.class, (e48) this.v);
                pl1VarA3.g(mgt.class, (e48) this.w);
                pl1VarA3.g(art.class, (e48) this.x);
                pl1VarA3.g(net.class, (e48) this.y);
                pl1VarA3.g(xcp.class, (e48) this.z);
                pl1VarA3.g(b9y.class, (e48) this.A);
                pl1VarA3.g(bju.class, (e48) this.B);
                saveToListBottomSheetFragment.s = new el20(pl1VarA3.d(true));
                p28 p28Var = (p28) this.c;
                p28Var.o2();
                pk5 pk5Var = (pk5) this.r;
                d28 d28Var = (d28) this.s;
                saveToListBottomSheetFragment.v = gzs.b(pk5Var, (mk1) d28Var.r.get(), gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) d28Var.r.get(), (u8h) p28Var.p4.get()), new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get()), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
                saveToListBottomSheetFragment.w = (tfj) p28Var.D2.get();
                saveToListBottomSheetFragment.x = new xcj((hz0) p28Var.T2.get(), (byte) 0);
                saveToListBottomSheetFragment.y = (ys00) ((dor) this.q).get();
                break;
        }
    }

    public /* synthetic */ p18() {
    }

    public p18(p28 p28Var, d28 d28Var, pk5 pk5Var) {
        this.c = p28Var;
        this.s = d28Var;
        this.r = pk5Var;
        byte b = 1;
        this.d = gdw.a(new e48(p28Var, this, b, b));
        this.e = gdw.a(new e48(p28Var, this, 2, b));
        this.f = gdw.a(new e48(p28Var, this, 3, b));
        this.g = gdw.a(new e48(p28Var, this, 4, b));
        this.h = gdw.a(new e48(p28Var, this, 5, b));
        this.t = new e48(p28Var, this, 0, b);
        this.i = gdw.a(new e48(p28Var, this, 7, b));
        this.j = gdw.a(new e48(p28Var, this, 8, b));
        this.u = new e48(p28Var, this, 6, b);
        this.v = new e48(p28Var, this, 9, b);
        this.w = new e48(p28Var, this, 10, b);
        this.x = new e48(p28Var, this, 11, b);
        this.k = gdw.a(new e48(p28Var, this, 13, b));
        this.y = new e48(p28Var, this, 12, b);
        this.z = new e48(p28Var, this, 14, b);
        this.l = gdw.a(new e48(p28Var, this, 16, b));
        this.m = gdw.a(new e48(p28Var, this, 17, b));
        this.n = gdw.a(new e48(p28Var, this, 18, b));
        this.o = gdw.a(new e48(p28Var, this, 19, b));
        this.p = gdw.a(new e48(p28Var, this, 20, b));
        this.A = new e48(p28Var, this, 15, b);
        this.B = new e48(p28Var, this, 21, b);
        this.q = gdw.a(new e48(p28Var, this, 22, b));
    }

    public p18(p28 p28Var, iyu iyuVar, SmartDownloadActivity smartDownloadActivity) {
        this.c = p28Var;
        this.r = iyuVar;
        this.s = smartDownloadActivity;
        byte b = 2;
        this.d = gdw.a(new k28(p28Var, this, 1, b));
        this.e = gdw.a(new k28(p28Var, this, b, b));
        this.f = gdw.a(new k28(p28Var, this, 3, b));
        this.g = gdw.a(new k28(p28Var, this, 4, b));
        this.h = gdw.a(new k28(p28Var, this, 5, b));
        this.t = new k28(p28Var, this, 0, b);
        this.i = gdw.a(new k28(p28Var, this, 7, b));
        this.j = gdw.a(new k28(p28Var, this, 8, b));
        this.u = new k28(p28Var, this, 6, b);
        this.v = new k28(p28Var, this, 9, b);
        this.w = new k28(p28Var, this, 10, b);
        this.x = new k28(p28Var, this, 11, b);
        this.k = gdw.a(new k28(p28Var, this, 13, b));
        this.y = new k28(p28Var, this, 12, b);
        this.z = new k28(p28Var, this, 14, b);
        this.l = gdw.a(new k28(p28Var, this, 16, b));
        this.m = gdw.a(new k28(p28Var, this, 17, b));
        this.n = gdw.a(new k28(p28Var, this, 18, b));
        this.o = gdw.a(new k28(p28Var, this, 19, b));
        this.p = gdw.a(new k28(p28Var, this, 20, b));
        this.A = new k28(p28Var, this, 15, b);
        this.B = new k28(p28Var, this, 21, b);
        this.q = il9.b(new k28(p28Var, this, 22, b));
    }
}
