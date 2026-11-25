package defpackage;

import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ys6 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ys6(yq7 yq7Var) {
        this.b = (byte) 27;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 6;
        switch (this.b) {
            case 0:
                gu6 gu6Var = (gu6) obj;
                fv5 fv5Var = CreateListFragment.k;
                gu6Var.getClass();
                return new Pair(gu6Var.b, Integer.valueOf(gu6Var.f));
            case 1:
                s0k s0kVar = (s0k) obj;
                s0kVar.getClass();
                y.a("CreateNewMapDownload", "did save: " + s0kVar);
                return new ju6(false, s0kVar);
            case 2:
                ((vie) obj).getClass();
                return Unit.a;
            case 3:
                zs00 zs00Var = (zs00) obj;
                int i = CustomRouteDetailsActivity.z;
                zs00Var.getClass();
                return Boolean.valueOf(zs00Var.a instanceof s4c);
            case 4:
                ((qc1) obj).getClass();
                return new ei6(bpa.f(null, 3), bpa.g(null, 3));
            case 5:
                ((h40) obj).getClass();
                return Unit.a;
            case 6:
                ((h40) obj).getClass();
                return Unit.a;
            case 7:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.o(mivVar);
                return Unit.a;
            case 8:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.p(mivVar2, -1.0f);
                return Unit.a;
            case 9:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.p(mivVar3, -1.0f);
                return Unit.a;
            case 10:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.o(mivVar4);
                return Unit.a;
            case 11:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                jiv.p(mivVar5, 0.0f);
                return Unit.a;
            case 12:
                miv mivVar6 = (miv) obj;
                mivVar6.getClass();
                jiv.p(mivVar6, 1.0f);
                return Unit.a;
            case 13:
                miv mivVar7 = (miv) obj;
                mivVar7.getClass();
                jiv.p(mivVar7, 2.0f);
                return Unit.a;
            case 14:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                return Unit.a;
            case 15:
                int i2 = CustomRouteEditorActivity.z;
                return Unit.a;
            case 16:
                ((qc1) obj).getClass();
                return ipa.b;
            case 17:
                ((qc1) obj).getClass();
                return w1b.b;
            case 18:
                ((qc1) obj).getClass();
                return ipa.b;
            case 19:
                ((qc1) obj).getClass();
                return w1b.b;
            case 20:
                ((miv) obj).getClass();
                return Unit.a;
            case 21:
                di7 di7Var = (di7) obj;
                di7Var.getClass();
                return di7Var.a();
            case 22:
                ((qc1) obj).getClass();
                return new ei6(bpa.f(null, 3), bpa.g(null, 3));
            case 23:
                ((bfi) obj).getClass();
                return Unit.a;
            case 24:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                qj7 qj7Var = (qj7) qc1Var.a();
                if (Intrinsics.f(qj7Var, ij7.a) || (qj7Var instanceof jj7) || (qj7Var instanceof kj7) || (qj7Var instanceof oj7) || (qj7Var instanceof nj7) || (qj7Var instanceof pj7) || (qj7Var instanceof hj7) || (qj7Var instanceof mj7) || (qj7Var instanceof lj7)) {
                    return new ei6(bpa.f(uq50.o0(150, 150, null, 4), 2), bpa.g(uq50.o0(150, 0, null, 6), 2));
                }
                k530.a();
                return null;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((qc1) obj).getClass();
                return new ei6(bpa.p(1, new ys6((byte) 26)).a(bpa.f(null, 3)), bpa.t(1, new z9(b)).a(bpa.g(null, 3)));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Integer.valueOf(-((Integer) obj).intValue());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                kf7 kf7Var = (kf7) obj;
                kf7Var.getClass();
                return kf7Var instanceof gf7 ? gf7.d((gf7) kf7Var, 0L) : kf7Var;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                zi8 zi8Var = (zi8) obj;
                zi8Var.getClass();
                zi8Var.b(vt7.f);
                zi8Var.b(vt7.g);
                zi8Var.b(vt7.h);
                zi8Var.b(vt7.i);
                zi8Var.b(vt7.j);
                zi8Var.b(vt7.k);
                zi8Var.b(vt7.l);
                zi8Var.b(vt7.m);
                zi8Var.b(vt7.n);
                zi8Var.b(vt7.o);
                zi8Var.b(vt7.p);
                zi8Var.b(vt7.q);
                zi8Var.b(vt7.r);
                zi8Var.b(vt7.s);
                zi8Var.b(vt7.t);
                zi8Var.b(vt7.u);
                zi8Var.b(vt7.v);
                return Unit.a;
            default:
                ((aj8) obj).getClass();
                List listX = w52.X(new mj8[]{gj8.a, new cj8("explore"), new cj8("custom-routes"), new cj8("new")});
                listX.getClass();
                return new wi8(listX);
        }
    }

    public /* synthetic */ ys6(byte b) {
        this.b = b;
    }
}
