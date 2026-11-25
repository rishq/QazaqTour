package defpackage;

import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import com.alltrails.infra.permissions.android.PermissionDialog;
import com.alltrails.infra.permissions.android.PermissionPrePromptDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gsn implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ gsn(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                j61.D((rk5) obj, p45.i0(7));
                return Unit.a;
            case 1:
                ((Long) obj2).getClass();
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                chj.q((rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                j61.E((rk5) obj, p45.i0(7));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                j61.m((rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                j61.z((rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                oqp oqpVar = (oqp) obj;
                oqpVar.getClass();
                ((mxc) obj2).getClass();
                return new rfw(pk5.E(oqpVar.b.r(), true).b.r());
            case 7:
                emt emtVar = (emt) obj;
                dgh[] dghVarArr = OtherUserReviewsFragment.u;
                emtVar.getClass();
                ((emt) obj2).getClass();
                return Long.valueOf(emtVar.a.a);
            case 8:
                return Integer.valueOf(((znk) obj).B(((Integer) obj2).intValue()));
            case 9:
                return Integer.valueOf(((znk) obj).M(((Integer) obj2).intValue()));
            case 10:
                return Integer.valueOf(((znk) obj).G(((Integer) obj2).intValue()));
            case 11:
                return Integer.valueOf(((znk) obj).c(((Integer) obj2).intValue()));
            case 12:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    float f = y29.G;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarE = phw.e(ut3.F0(l7lVar2, f), 1.0f);
                    idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar, iduVarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, l7lVar2);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    bx9 bx9Var = biw.a;
                    jy9 jy9Var = jy9.G;
                    jy9Var.F(ut3.J0(phw.r(phw.g(l7lVar2, 12.0f), 24.0f), 0.0f, 0.0f, 0.0f, y29.A, 7), 0.0f, false, wceVar, 0, 6);
                    jy9Var.F(phw.r(phw.g(l7lVar2, 12.0f), 37.0f), 0.0f, false, wceVar, 6, 6);
                    wceVar.w(true);
                    jy9Var.F(phw.e(phw.g(ut3.J0(l7lVar2, f, 0.0f, y29.H, 0.0f, 10), 13.0f).d(new uvh(1.0f, true)), 1.0f), 0.0f, false, wceVar, 0, 6);
                    jy9Var.F(phw.n(l7lVar2, 24.0f), 0.0f, false, wceVar, 6, 6);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 13:
                return Boolean.FALSE;
            case 14:
                gh5 gh5Var = nie.f;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gh5Var.invoke(wceVar2, 6);
                    jy9.t.C(ut3.H0(l7lVar, 0.0f, yg8.w(wceVar2, R.dimen.space_48), 1), null, 0.0f, wceVar2, 0, 6);
                    gh5Var.invoke(wceVar2, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                p2j.t((rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    bx9 bx9Var2 = biw.a;
                    jy9.G.F(phw.d(l7lVar, 1.0f), 16.0f, false, wceVar3, 48, 4);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                s2j.b((rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                d3j.e((rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                l8p.a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj).getClass();
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                baj.D((rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                qej.j((rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                al6.P((rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                thj.q((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                bti.z((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((String) obj).getClass();
                ((Throwable) obj2).getClass();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                PermissionDialog permissionDialog = (PermissionDialog) obj;
                y yVar = (y) obj2;
                permissionDialog.getClass();
                yVar.getClass();
                if (!yVar.T()) {
                    try {
                        permissionDialog.b0(yVar, "PermissionDialog");
                    } catch (IllegalStateException e) {
                        y.i("PermissionDialog", "Unable to show permissions error dialog", e);
                    }
                    break;
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                PermissionDialog permissionDialog2 = (PermissionDialog) obj;
                y yVar2 = (y) obj2;
                permissionDialog2.getClass();
                yVar2.getClass();
                if (!yVar2.T()) {
                    try {
                        permissionDialog2.b0(yVar2, "PermissionDialog");
                    } catch (IllegalStateException e2) {
                        y.i("PermissionDialog", "Unable to show permissions error dialog", e2);
                    }
                    break;
                }
                return Unit.a;
            default:
                PermissionPrePromptDialog permissionPrePromptDialog = (PermissionPrePromptDialog) obj;
                y yVar3 = (y) obj2;
                permissionPrePromptDialog.getClass();
                yVar3.getClass();
                if (!yVar3.T()) {
                    permissionPrePromptDialog.b0(yVar3, "PermissionPrePromptDialog");
                }
                return Unit.a;
        }
    }

    public /* synthetic */ gsn(int i, byte b) {
        this.b = b;
    }
}
