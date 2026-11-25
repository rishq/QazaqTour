package defpackage;

import android.view.View;
import com.alltrails.alltrails.ui.explore.TrailDetailsActivity;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListFragment;
import com.alltrails.alltrails.ui.user.reviews.ThirdPartyReviewsFragment;
import com.google.android.material.textfield.TextInputEditText;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fmy implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ fmy(wd5 wd5Var) {
        this.b = (byte) 16;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        jny jnyVarB;
        nvw nvwVar;
        byte b;
        boolean z = true;
        byte b2 = 24;
        switch (this.b) {
            case 0:
                View view = (View) obj;
                view.getClass();
                return Boolean.valueOf(view instanceof TextInputEditText);
            case 1:
                return Unit.a;
            case 2:
                uf1 uf1Var = (uf1) obj;
                Object obj2 = uf1Var.a;
                if (!(obj2 instanceof idi) || (jnyVarB = ((idi) obj2).b()) == null || (jnyVarB.a == null && jnyVarB.b == null && jnyVarB.c == null && jnyVarB.d == null)) {
                    return iz4.f(uf1Var);
                }
                Object obj3 = uf1Var.a;
                obj3.getClass();
                jny jnyVarB2 = ((idi) obj3).b();
                if (jnyVarB2 == null || (nvwVar = jnyVarB2.a) == null) {
                    nvwVar = new nvw(0L, 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65535);
                }
                return iz4.f(uf1Var, new uf1(uf1Var.b, uf1Var.c, nvwVar));
            case 3:
                liv livVar = hiv.B;
                Unit unit = Unit.a;
                ((miv) obj).d(livVar, unit);
                return unit;
            case 4:
                return Boolean.TRUE;
            case 5:
                long jLongValue = ((Long) obj).longValue();
                w5u w5uVar = ThirdPartyReviewsFragment.t;
                return new qmt(jLongValue);
            case 6:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b3}, 1));
            case 7:
                return new File((File) obj, ".mapbox/tile_store/maps");
            case 8:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return bool.booleanValue() ? ddw.f(Unit.a) : ddw.e(new q2((byte) 10));
            case 9:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.i(mivVar);
                return Unit.a;
            case 10:
                j3z j3zVar = (j3z) obj;
                j3zVar.getClass();
                return j3zVar.getName();
            case 11:
                return ((j3z) obj).getName();
            case 12:
                ((u3z) obj).getClass();
                return Unit.a;
            case 13:
                ((ijz) obj).getClass();
                return Unit.a;
            case 14:
                ((vuw) obj).getClass();
                return Unit.a;
            case 15:
                ((waz) obj).getClass();
                return new ftg(new evg(), new evg(), new chg(b2), new evg(), new chg(b2));
            case 16:
                ((puw) obj).getClass();
                return new ftg(new evg(), new evg(), new chg(b2), new evg(), new chg(b2));
            case 17:
                List list = (List) obj;
                list.getClass();
                return Boolean.valueOf(!list.isEmpty());
            case 18:
                Pair pair = (Pair) obj;
                pair.getClass();
                Boolean bool2 = (Boolean) pair.c;
                bool2.getClass();
                return bool2;
            case 19:
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                return (d7s) pair2.b;
            case 20:
                Throwable th = (Throwable) obj;
                kdw kdwVar = TrackingSaveTrailSelectionListFragment.t;
                th.getClass();
                y.b("TrackingSaveTrailSelectionListFragment", "Error being handled by logging handler", th);
                return Unit.a;
            case 21:
                Throwable th2 = (Throwable) obj;
                kdw kdwVar2 = TrackingSaveTrailSelectionListFragment.t;
                th2.getClass();
                y.b("TrackingSaveTrailSelectionListFragment", "Error being handled by logging handler", th2);
                return Unit.a;
            case 22:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.p(mivVar2, 2.0f);
                return Unit.a;
            case 23:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.p(mivVar3, 1.0f);
                return Unit.a;
            case 24:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.p(mivVar4, 1.0f);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                jiv.p(mivVar5, 3.0f);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                miv mivVar6 = (miv) obj;
                mivVar6.getClass();
                jiv.p(mivVar6, 3.0f);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                zs00 zs00Var = (zs00) obj;
                int i = TrailDetailsActivity.I;
                zs00Var.getClass();
                v810 v810Var = zs00Var.a;
                if (v810Var == null) {
                    b = -1;
                } else if (v810Var instanceof ucp) {
                    b = 0;
                } else {
                    b = v810Var instanceof x02 ? (byte) 1 : (byte) -2;
                }
                if (b != 0 && b != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                y20 y20Var = (y20) obj;
                y20Var.getClass();
                return y20Var instanceof x20 ? wmz.b : wmz.c;
            default:
                miv mivVar7 = (miv) obj;
                mivVar7.getClass();
                kiv.a(mivVar7);
                return Unit.a;
        }
    }

    public /* synthetic */ fmy(byte b) {
        this.b = b;
    }
}
