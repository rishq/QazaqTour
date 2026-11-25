package defpackage;

import com.qazaqtour.qazaqtour.ui.reviews.RecentReviewsDialogFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s18 implements p61 {
    public Object A;
    public Object B;
    public Object C;
    public final /* synthetic */ byte b;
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

    public s18(p28 p28Var, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = p28Var;
                byte b2 = 2;
                this.d = gdw.a(new e48(p28Var, this, 1, b2));
                this.e = gdw.a(new e48(p28Var, this, 2, b2));
                this.f = gdw.a(new e48(p28Var, this, 3, b2));
                this.g = gdw.a(new e48(p28Var, this, 4, b2));
                this.h = gdw.a(new e48(p28Var, this, 5, b2));
                this.i = gdw.a(new e48(p28Var, this, 6, b2));
                this.j = gdw.a(new e48(p28Var, this, 7, b2));
                this.k = gdw.a(new e48(p28Var, this, 8, b2));
                this.u = new e48(p28Var, this, 0, b2);
                this.l = gdw.a(new e48(p28Var, this, 10, b2));
                this.m = gdw.a(new e48(p28Var, this, 11, b2));
                this.v = new e48(p28Var, this, 9, b2);
                this.w = new e48(p28Var, this, 12, b2);
                this.x = new e48(p28Var, this, 13, b2);
                this.y = new e48(p28Var, this, 14, b2);
                this.n = gdw.a(new e48(p28Var, this, 16, b2));
                this.z = new e48(p28Var, this, 15, b2);
                this.A = new e48(p28Var, this, 17, b2);
                this.o = gdw.a(new e48(p28Var, this, 19, b2));
                this.p = gdw.a(new e48(p28Var, this, 20, b2));
                this.q = gdw.a(new e48(p28Var, this, 21, b2));
                this.r = gdw.a(new e48(p28Var, this, 22, b2));
                this.s = gdw.a(new e48(p28Var, this, 23, b2));
                this.B = new e48(p28Var, this, 18, b2);
                this.t = gdw.a(new e48(p28Var, this, 25, b2));
                this.C = new e48(p28Var, this, 24, b2);
                break;
            default:
                this.c = p28Var;
                byte b3 = 17;
                this.d = gdw.a(new e08(p28Var, this, 1, b3));
                this.e = gdw.a(new e08(p28Var, this, 2, b3));
                this.f = gdw.a(new e08(p28Var, this, 3, b3));
                this.g = gdw.a(new e08(p28Var, this, 4, b3));
                this.h = gdw.a(new e08(p28Var, this, 5, b3));
                this.i = gdw.a(new e08(p28Var, this, 6, b3));
                this.j = gdw.a(new e08(p28Var, this, 7, b3));
                this.k = gdw.a(new e08(p28Var, this, 8, b3));
                this.v = new e08(p28Var, this, 0, b3);
                this.l = gdw.a(new e08(p28Var, this, 10, b3));
                this.m = gdw.a(new e08(p28Var, this, 11, b3));
                this.w = new e08(p28Var, this, 9, b3);
                this.x = new e08(p28Var, this, 12, b3);
                this.y = new e08(p28Var, this, 13, b3);
                this.z = new e08(p28Var, this, 14, b3);
                this.n = gdw.a(new e08(p28Var, this, 16, b3));
                this.A = new e08(p28Var, this, 15, b3);
                this.B = new e08(p28Var, this, 17, b3);
                this.o = gdw.a(new e08(p28Var, this, 19, b3));
                this.p = gdw.a(new e08(p28Var, this, 20, b3));
                this.q = gdw.a(new e08(p28Var, this, 21, b3));
                this.r = gdw.a(new e08(p28Var, this, 22, b3));
                this.s = gdw.a(new e08(p28Var, this, 23, b3));
                this.C = new e08(p28Var, this, 18, b3);
                this.t = gdw.a(new e08(p28Var, this, 25, b3));
                this.u = gdw.a(new e08(p28Var, this, 24, b3));
                break;
        }
    }

    public void a(int i, byte[] bArr) {
        if (((byte[]) this.h) == null || i == 3 || !Objects.equals((Integer) this.i, 3)) {
            this.h = (byte[]) bArr.clone();
            this.i = Integer.valueOf(i);
        }
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 0:
                pl1 pl1VarA = xfg.a(8);
                pl1VarA.g(g5q.class, (e08) this.v);
                pl1VarA.g(ihs.class, (e08) this.w);
                pl1VarA.g(iet.class, (e08) this.x);
                pl1VarA.g(mgt.class, (e08) this.y);
                pl1VarA.g(art.class, (e08) this.z);
                pl1VarA.g(net.class, (e08) this.A);
                pl1VarA.g(xcp.class, (e08) this.B);
                pl1VarA.g(b9y.class, (e08) this.C);
                pl1VarA.d(true);
                ((RecentReviewsDialogFragment) obj).r = (r18) ((dor) this.u).get();
                break;
            default:
                pl1 pl1VarA2 = xfg.a(9);
                pl1VarA2.g(g5q.class, (e48) this.u);
                pl1VarA2.g(ihs.class, (e48) this.v);
                pl1VarA2.g(iet.class, (e48) this.w);
                pl1VarA2.g(mgt.class, (e48) this.x);
                pl1VarA2.g(art.class, (e48) this.y);
                pl1VarA2.g(net.class, (e48) this.z);
                pl1VarA2.g(xcp.class, (e48) this.A);
                pl1VarA2.g(b9y.class, (e48) this.B);
                pl1VarA2.g(z6r.class, (e48) this.C);
                ((PrivacyPreferenceChooserBottomSheetFragment) obj).r = new el20(pl1VarA2.d(true));
                break;
        }
    }

    public /* synthetic */ s18() {
        this.b = (byte) 2;
    }
}
