package defpackage;

import android.content.Intent;
import androidx.fragment.app.q;
import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;
import com.alltrails.alltrails.ui.sharing.BaseShareFragment;
import com.alltrails.denali.compose.dialog.ComposeToastHost;
import com.alltrails.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jg2 extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jg2(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        Object value3;
        oz5 oz5VarA;
        Object value4;
        oz5 oz5VarA2;
        Object value5;
        oz5 oz5VarA3;
        Object value6;
        oz5 oz5VarA4;
        Object value7;
        oz5 oz5VarA5;
        byte b = 7;
        byte b2 = 1;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                dm2 dm2Var = (dm2) this.receiver;
                tfj.h(dm2Var.e, "AuthViewModel", "Authentication dismissed -- bye", null, null, null, 28);
                dl20 dl20Var = dm2Var.d;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                vl2 vl2Var = vl2.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(vl2Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) vl2Var, continuation, (byte) 29), 3);
                return Unit.a;
            case 1:
                ((dm2) this.receiver).E6();
                return Unit.a;
            case 2:
                ((dm2) this.receiver).E6();
                return Unit.a;
            case 3:
                dm2 dm2Var2 = (dm2) this.receiver;
                b6x b6xVar = dm2Var2.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((zl2) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value, zl2.c(dm2Var2.U4(), null, false, false, null, null, 15)));
                return Unit.a;
            case 4:
                BaseShareFragment baseShareFragment = (BaseShareFragment) this.receiver;
                dgh[] dghVarArr = BaseShareFragment.r;
                baseShareFragment.e0().b(new iyv(null, 3));
                return Unit.a;
            case 5:
                return Integer.valueOf(((al3) this.receiver).a());
            case 6:
                return Boolean.valueOf(((String) this.receiver).length() > 0);
            case 7:
                ((mf4) this.receiver).A2();
                return Unit.a;
            case 8:
                ((CreateListFragment) this.receiver).d0();
                return Unit.a;
            case 9:
                ((bw4) this.receiver).H6();
                return Unit.a;
            case 10:
                bw4 bw4Var = (bw4) this.receiver;
                bw4Var.getClass();
                ln1.f0(a930.G(bw4Var), null, null, new pv4(bw4Var, continuation, bw4Var, (byte) 4), 3);
                return Unit.a;
            case 11:
                bw4 bw4Var2 = (bw4) this.receiver;
                bw4Var2.getClass();
                ln1.f0(a930.G(bw4Var2), null, null, new pv4(bw4Var2, continuation, bw4Var2, b2), 3);
                return Unit.a;
            case 12:
                bw4 bw4Var3 = (bw4) this.receiver;
                bw4Var3.getClass();
                ln1.f0(a930.G(bw4Var3), null, null, new pv4(bw4Var3, continuation, bw4Var3, b), 3);
                return Unit.a;
            case 13:
                ((bw4) this.receiver).H6();
                return Unit.a;
            case 14:
                CommunityFeedPagesFragment communityFeedPagesFragment = (CommunityFeedPagesFragment) this.receiver;
                s2l s2lVar = CommunityFeedPagesFragment.B;
                communityFeedPagesFragment.getClass();
                y.a("CommunityFeedPagesFragment", "notifications clicked");
                Object value8 = communityFeedPagesFragment.k.getValue();
                value8.getClass();
                ((rcn) value8).a.b(new v85(((j75) communityFeedPagesFragment.c0().k.getValue()).a));
                Object value9 = communityFeedPagesFragment.i.getValue();
                value9.getClass();
                ((b55) ((lnc) value9)).g();
                return Unit.a;
            case 15:
                CommunityFeedPagesFragment communityFeedPagesFragment2 = (CommunityFeedPagesFragment) this.receiver;
                s2l s2lVar2 = CommunityFeedPagesFragment.B;
                q activity = communityFeedPagesFragment2.getActivity();
                if (activity != null) {
                    ((q5z) communityFeedPagesFragment2.A.getValue()).E6(a.c(Tooltip.Activity.ProfileMoved.INSTANCE));
                    if (communityFeedPagesFragment2.y == null) {
                        Intrinsics.l("activityUtilWrapper");
                        throw null;
                    }
                    wd0 wd0Var = wd0.Activity;
                    wd0Var.getClass();
                    Intent intentA = gn.a(activity, null, false, wd0Var);
                    intentA.setFlags(196608);
                    activity.startActivity(intentA);
                }
                return Unit.a;
            case 16:
                i75 i75Var = (i75) this.receiver;
                i75Var.getClass();
                ln1.f0(a930.G(i75Var), null, null, new e75(i75Var, continuation, b2), 3);
                return Unit.a;
            case 17:
                ((ComposeToastHost) this.receiver).U();
                return Unit.a;
            case 18:
                ((j16) this.receiver).a.X();
                return Unit.a;
            case 19:
                ((fy5) this.receiver).C6();
                return Unit.a;
            case 20:
                e6x e6xVar2 = ((nz5) this.receiver).t;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, oz5.a((oz5) value2, null, null, null, null, 7)));
                return Unit.a;
            case 21:
                nz5 nz5Var = (nz5) this.receiver;
                nz5Var.E6();
                ln1.f0(a930.G(nz5Var), null, null, new ia(nz5Var, continuation, b), 3);
                return Unit.a;
            case 22:
                e6x e6xVar3 = ((nz5) this.receiver).t;
                do {
                    value3 = e6xVar3.getValue();
                    oz5VarA = (oz5) value3;
                    ea9 ea9Var = oz5VarA.b;
                    ba9 ba9Var = ea9Var instanceof ba9 ? (ba9) ea9Var : null;
                    if (ba9Var != null) {
                        oz5VarA = oz5.a(oz5VarA, null, ba9.b(ba9Var, false, false, true, false, 383), null, null, 13);
                    }
                } while (!e6xVar3.k(value3, oz5VarA));
                return Unit.a;
            case 23:
                e6x e6xVar4 = ((nz5) this.receiver).t;
                do {
                    value4 = e6xVar4.getValue();
                    oz5VarA2 = (oz5) value4;
                    ea9 ea9Var2 = oz5VarA2.b;
                    ba9 ba9Var2 = ea9Var2 instanceof ba9 ? (ba9) ea9Var2 : null;
                    if (ba9Var2 != null) {
                        oz5VarA2 = oz5.a(oz5VarA2, null, ba9.b(ba9Var2, false, false, false, false, 383), null, null, 13);
                    }
                } while (!e6xVar4.k(value4, oz5VarA2));
                return Unit.a;
            case 24:
                nz5 nz5Var2 = (nz5) this.receiver;
                nz5Var2.getClass();
                ln1.f0(a930.G(nz5Var2), null, null, new jz5(nz5Var2, null), 3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                nz5 nz5Var3 = (nz5) this.receiver;
                iee ieeVar = nz5Var3.e;
                v0s v0sVar = ieeVar.a;
                dgh[] dghVarArr2 = iee.b;
                boolean zBooleanValue = ((Boolean) v0sVar.getValue(ieeVar, dghVarArr2[0])).booleanValue();
                boolean z = !zBooleanValue;
                if (zBooleanValue) {
                    v0sVar.setValue(ieeVar, dghVarArr2[0], Boolean.FALSE);
                } else {
                    v0sVar.setValue(ieeVar, dghVarArr2[0], Boolean.TRUE);
                }
                vi viVar = nz5Var3.i;
                iy5 iy5Var = iy5.Garmin;
                iy5Var.getClass();
                viVar.a.b(new pqy(u8o.P(iy5Var), z));
                e6x e6xVar5 = nz5Var3.t;
                do {
                    value5 = e6xVar5.getValue();
                    oz5VarA3 = (oz5) value5;
                    ea9 ea9Var3 = oz5VarA3.b;
                    ba9 ba9Var3 = ea9Var3 instanceof ba9 ? (ba9) ea9Var3 : null;
                    if (ba9Var3 != null) {
                        oz5VarA3 = oz5.a(oz5VarA3, null, ba9.b(ba9Var3, z, false, false, false, 503), null, null, 13);
                    }
                } while (!e6xVar5.k(value5, oz5VarA3));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                nz5 nz5Var4 = (nz5) this.receiver;
                nz5Var4.E6();
                ln1.f0(a930.G(nz5Var4), null, null, new dz5(nz5Var4, continuation, (byte) 6), 3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                nz5 nz5Var5 = (nz5) this.receiver;
                fo6 fo6Var = nz5Var5.f;
                boolean zBooleanValue2 = ((Boolean) fo6Var.a.getValue(fo6Var, fo6.b[0])).booleanValue();
                boolean z2 = !zBooleanValue2;
                if (zBooleanValue2) {
                    fo6Var.a(false);
                } else {
                    fo6Var.a(true);
                }
                vi viVar2 = nz5Var5.i;
                iy5 iy5Var2 = iy5.Coros;
                iy5Var2.getClass();
                viVar2.a.b(new pqy(u8o.P(iy5Var2), z2));
                e6x e6xVar6 = nz5Var5.t;
                do {
                    value6 = e6xVar6.getValue();
                    oz5VarA4 = (oz5) value6;
                    ea9 ea9Var4 = oz5VarA4.b;
                    ba9 ba9Var4 = ea9Var4 instanceof ba9 ? (ba9) ea9Var4 : null;
                    if (ba9Var4 != null) {
                        oz5VarA4 = oz5.a(oz5VarA4, null, ba9.b(ba9Var4, z2, false, false, false, 503), null, null, 13);
                    }
                } while (!e6xVar6.k(value6, oz5VarA4));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                nz5 nz5Var6 = (nz5) this.receiver;
                nz5Var6.getClass();
                ln1.f0(a930.G(nz5Var6), null, null, new hz5(nz5Var6, continuation, b2), 3);
                return Unit.a;
            default:
                e6x e6xVar7 = ((nz5) this.receiver).t;
                do {
                    value7 = e6xVar7.getValue();
                    oz5VarA5 = (oz5) value7;
                    ea9 ea9Var5 = oz5VarA5.b;
                    ba9 ba9Var5 = ea9Var5 instanceof ba9 ? (ba9) ea9Var5 : null;
                    if (ba9Var5 != null) {
                        oz5VarA5 = oz5.a(oz5VarA5, null, ba9.b(ba9Var5, false, true, false, false, 447), null, null, 13);
                    }
                } while (!e6xVar7.k(value7, oz5VarA5));
                return Unit.a;
        }
    }
}
