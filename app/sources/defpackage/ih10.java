package defpackage;

import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ih10 implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ih10(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zti.x((rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                zti.c((rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj;
                y yVar = (y) obj2;
                int i = UserContentListActivity.Q;
                inviteInformationModalDialog.getClass();
                yVar.getClass();
                inviteInformationModalDialog.b0(yVar, "InviteInformationModalDialog");
                return Unit.a;
            case 3:
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj;
                y yVar2 = (y) obj2;
                int i2 = UserContentListActivity.Q;
                privateContentsInListModalDialog.getClass();
                yVar2.getClass();
                privateContentsInListModalDialog.b0(yVar2, "PrivateContentsInListModalDialog");
                return Unit.a;
            case 4:
                CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment = (CollaboratorActionModalDialogFragment) obj;
                y yVar3 = (y) obj2;
                int i3 = UserContentListActivity.Q;
                collaboratorActionModalDialogFragment.getClass();
                yVar3.getClass();
                collaboratorActionModalDialogFragment.b0(yVar3, "CollaboratorActionModalDialogFragment");
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                c8j.w((rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                c8j.x((rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                c220 c220Var = (c220) obj2;
                c220Var.getClass();
                if (c220Var instanceof b220) {
                    b220 b220Var = (b220) c220Var;
                    long j = b220Var.c;
                    long j2 = b220Var.a;
                    if (j != 0) {
                        StringBuilder sbP = fbu.p(j2, "trail-", "-localid");
                        sbP.append(j);
                        return sbP.toString();
                    }
                    return "trail-" + j2 + "-index" + iIntValue;
                }
                if (c220Var instanceof z120) {
                    z120 z120Var = (z120) c220Var;
                    long j3 = z120Var.a;
                    long j4 = z120Var.d;
                    StringBuilder sbP2 = fbu.p(j3, "map-", "-");
                    sbP2.append(j4);
                    sbP2.append("-");
                    sbP2.append(iIntValue);
                    return sbP2.toString();
                }
                if (!(c220Var instanceof a220)) {
                    if (Intrinsics.f(c220Var, y120.a)) {
                        return fbu.f(iIntValue, "loading-");
                    }
                    k530.a();
                    return null;
                }
                a220 a220Var = (a220) c220Var;
                long j5 = a220Var.a;
                long j6 = a220Var.d;
                StringBuilder sbP3 = fbu.p(j5, "recording-", "-");
                sbP3.append(j6);
                sbP3.append("-");
                sbP3.append(iIntValue);
                return sbP3.toString();
            case 8:
                ((Integer) obj).getClass();
                nhi nhiVar = (nhi) obj2;
                nhiVar.getClass();
                return rr4.l("user-list-highlight-", tos.a.b(nhiVar.getClass()).A());
            case 9:
                ((Integer) obj2).getClass();
                mcj.C((rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                u2j.k((rk5) obj, p45.i0(7));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                a3j.s((rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                zti.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                rk5 rk5Var = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarH0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    bx9 bx9Var = biw.a;
                    jy9.G.F(phw.o(l7lVar, 342.0f, 156.0f), y29.E, false, wceVar, 6, 4);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 14:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    zfx.b.getClass();
                    j42 j42Var = new j42(y29.H, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar2, 0);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar2, x05VarA2, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar2, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar2, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    o7l o7lVarH1 = ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2);
                    x05 x05VarA3 = v05.a(new j42(y29.E, true, new b31((byte) 25)), ia3Var, wceVar2, 0);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, o7lVarH1);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA3, wa1Var);
                    h7z.f(wceVar2, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF3, wa1Var4);
                    wceVar2.F0(1288344183);
                    for (int i4 = 0; i4 < 5; i4++) {
                        q2j.a(null, wceVar2, 0);
                    }
                    wceVar2.w(false);
                    wceVar2.w(true);
                    jy9.t.D(null, null, 0.0f, wceVar2, 0, 7);
                    zfx.b.getClass();
                    q2j.C(ut3.H0(l7lVar, y29.G, 0.0f, 2), wceVar2, 0);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 15:
                ((Integer) obj).intValue();
                ((rnh) obj2).getClass();
                return Boolean.TRUE;
            case 16:
                ((Integer) obj).intValue();
                ((rnh) obj2).getClass();
                return Boolean.TRUE;
            default:
                qc1 qc1Var = (qc1) obj;
                ((Integer) obj2).intValue();
                qc1Var.getClass();
                return (ei6) new t9l((byte) 14).invoke(qc1Var);
        }
    }

    public /* synthetic */ ih10(int i, byte b) {
        this.b = b;
    }
}
