package defpackage;

import android.content.ContentResolver;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.alltrails.growth.plus.upsell.ui.dialog.PurchaseErrorDialogFragment;
import com.alltrails.infra.permissions.android.PermissionPrePromptDialog;
import io.ktor.server.http.content.PreCompressedResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wwp implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ wwp(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                PermissionPrePromptDialog permissionPrePromptDialog = (PermissionPrePromptDialog) obj;
                y yVar = (y) obj2;
                permissionPrePromptDialog.getClass();
                yVar.getClass();
                if (!yVar.T()) {
                    permissionPrePromptDialog.b0(yVar, "PermissionPrePromptDialog");
                }
                return Unit.a;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    float f = y29.G;
                    o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarE, f, 0.0f, 2), 0.0f, 0.0f, 0.0f, f, 7);
                    x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
                    s9j.p(null, wceVar, 0);
                    s9j.o(0, 0, wceVar, ut3.J0(l7lVar, 0.0f, y29.D, 0.0f, 0.0f, 13));
                    s9j.o(0, 1, wceVar, null);
                    s9j.r(null, wceVar, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    bx9 bx9Var = biw.a;
                    jy9 jy9Var = jy9.G;
                    o7l o7lVarG = phw.g(phw.e(l7l.b, 1.0f), h1q.b);
                    zfx.b.getClass();
                    jy9Var.F(o7lVarG, y29.p, false, wceVar2, 0, 4);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                o7l o7lVar = (o7l) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                o7lVar.getClass();
                return jq6.n(fFloatValue, o7lVar, false);
            case 4:
                o7l o7lVar2 = (o7l) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                o7lVar2.getClass();
                return jq6.n(fFloatValue2, o7lVar2, false);
            case 5:
                return new d7q((w9w) obj, (ContentResolver) obj2);
            case 6:
                return new h7q((w9w) obj, (ContentResolver) obj2);
            case 7:
                return new i7q((w9w) obj);
            case 8:
                lbq lbqVar = (lbq) obj;
                lbqVar.getClass();
                ((lbq) obj2).getClass();
                return Long.valueOf(lbqVar.b);
            case 9:
                ((Integer) obj2).getClass();
                a3j.a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                s7j.f((rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                z7j.k((rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Long) obj2).longValue();
                return Unit.a;
            case 13:
                return Boolean.valueOf(PreCompressedResponse.headers_delegate$lambda$2$lambda$1$lambda$0((String) obj, (String) obj2));
            case 14:
                ((Integer) obj2).getClass();
                shj.p((rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj;
                y yVar2 = (y) obj2;
                privateContentsInListModalDialog.getClass();
                yVar2.getClass();
                privateContentsInListModalDialog.b0(yVar2, "PrivateContentsInListModalDialog");
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                t2j.q((rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                t2j.t((rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                t2j.r((rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                t2j.p((rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                PurchaseErrorDialogFragment purchaseErrorDialogFragment = (PurchaseErrorDialogFragment) obj;
                y yVar3 = (y) obj2;
                purchaseErrorDialogFragment.getClass();
                yVar3.getClass();
                purchaseErrorDialogFragment.b0(yVar3, "PurchaseErrorDialogFragment");
                return Unit.a;
            case 21:
                pur purVar = (pur) obj2;
                ((dju) obj).getClass();
                purVar.getClass();
                return Float.valueOf(purVar.a());
            case 22:
                ((Integer) obj2).getClass();
                ghj.b((rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                ghj.x((rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                Map map = (Map) obj;
                nlc nlcVar = (nlc) obj2;
                map.getClass();
                nlcVar.getClass();
                map.put(nlcVar.getFeedItemId(), nlcVar.getFeedItemReactionLoad());
                return map;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                bti.d((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj).intValue();
                yhz yhzVar = (yhz) obj2;
                yhzVar.getClass();
                return Long.valueOf(yhzVar.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                p2j.k((rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                qyi qyiVar = (qyi) obj;
                kk00 kk00Var = (kk00) obj2;
                qyiVar.getClass();
                kk00Var.getClass();
                return Boolean.valueOf(((qyiVar instanceof nyi) && (kk00Var instanceof ik00)) ? false : true);
            default:
                ((Integer) obj2).getClass();
                baj.u((rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ wwp(int i, byte b) {
        this.b = b;
    }
}
