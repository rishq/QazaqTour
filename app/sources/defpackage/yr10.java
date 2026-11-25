package defpackage;

import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yr10 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserContentListActivity c;

    public /* synthetic */ yr10(UserContentListActivity userContentListActivity, byte b) {
        this.b = b;
        this.c = userContentListActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        ba4 ba4Var;
        byte b = this.b;
        Continuation continuation = null;
        UserContentListActivity userContentListActivity = this.c;
        switch (b) {
            case 0:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj;
                int i = UserContentListActivity.Q;
                inviteInformationModalDialog.getClass();
                inviteInformationModalDialog.w = new ou00(0, userContentListActivity.J(), bw4.class, "onAddCollaboratorsClicked", "onAddCollaboratorsClicked()V", 0, (byte) 19);
                return Unit.a;
            case 1:
                c220 c220Var = (c220) obj;
                int i2 = UserContentListActivity.Q;
                c220Var.getClass();
                ry10 ry10Var = userContentListActivity.K().o;
                ry10Var.getClass();
                if (c220Var instanceof b220) {
                    ae0 ae0Var = ae0.SavedTabListsView;
                    ol0 ol0Var = ol0.Trail;
                    b220 b220Var = (b220) c220Var;
                    Long trailRemoteId = b220Var.e.getTrailRemoteId();
                    ba4Var = new ba4(trailRemoteId != null ? trailRemoteId.longValue() : b220Var.a, ae0Var, ol0Var, null, null, 16);
                } else if (c220Var instanceof z120) {
                    ae0 ae0Var2 = ae0.SavedTabListsView;
                    ol0 ol0Var2 = ol0.Custom;
                    z120 z120Var = (z120) c220Var;
                    MapIdentifier mapIdentifier = z120Var.h;
                    Long mapRemoteId = mapIdentifier.getMapRemoteId();
                    long jLongValue = mapRemoteId != null ? mapRemoteId.longValue() : z120Var.a;
                    Long mapRemoteId2 = mapIdentifier.getMapRemoteId();
                    ba4Var = new ba4(jLongValue, ae0Var2, ol0Var2, (mapRemoteId2 == null || !z120Var.e) ? null : mapRemoteId2, null, 16);
                } else if (c220Var instanceof a220) {
                    ae0 ae0Var3 = ae0.SavedTabListsView;
                    ol0 ol0Var3 = ol0.Activity;
                    a220 a220Var = (a220) c220Var;
                    Long mapRemoteId3 = a220Var.g.getMapRemoteId();
                    ba4Var = new ba4(mapRemoteId3 != null ? mapRemoteId3.longValue() : a220Var.a, ae0Var3, ol0Var3, null, null, 16);
                } else {
                    if (!c220Var.equals(y120.a)) {
                        k530.a();
                        return null;
                    }
                    ba4Var = null;
                }
                if (ba4Var != null) {
                    ofy ofyVar = ry10Var.b;
                    caz cazVar = ry10.c;
                    ofyVar.f(cazVar);
                    try {
                        new laz(ofyVar, cazVar).a(new tz0(ba4Var));
                        ofyVar.c(cazVar);
                    } catch (Exception e) {
                        ofyVar.e(cazVar);
                        throw e;
                    }
                    break;
                }
                MapIdentifier mapIdentifierB = c220Var.b();
                if (mapIdentifierB != null) {
                    ln1.f0(vbh.B(userContentListActivity.getLifecycle()), null, null, new ds10(userContentListActivity, mapIdentifierB, null), 3);
                }
                return Unit.a;
            case 2:
                c4o c4oVar = (c4o) obj;
                int i3 = UserContentListActivity.Q;
                c4oVar.getClass();
                if (userContentListActivity.getSupportFragmentManager().F("UserContentListActivity") != null) {
                    userContentListActivity.getSupportFragmentManager().Y();
                }
                q6c.a(c4oVar, userContentListActivity.getOnBackPressedDispatcher());
                return Unit.a;
            case 3:
                b220 b220Var2 = (b220) obj;
                int i4 = UserContentListActivity.Q;
                b220Var2.getClass();
                yhz yhzVar = b220Var2.d;
                ry10 ry10Var2 = userContentListActivity.K().o;
                ry10Var2.getClass();
                ofy ofyVar2 = ry10Var2.b;
                caz cazVar2 = ry10.c;
                ofyVar2.f(cazVar2);
                try {
                    new laz(ofyVar2, cazVar2).a(new tz0(new chz(null, ae0.SavedTabListsView, null, null, null, null, null, null, null, cv0.Card, String.valueOf(yhzVar.a), 1703931)));
                    ofyVar2.c(cazVar2);
                    gn.n(userContentListActivity, yhzVar.a);
                    return Unit.a;
                } catch (Exception e2) {
                    ofyVar2.e(cazVar2);
                    throw e2;
                }
            case 4:
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj;
                int i5 = UserContentListActivity.Q;
                privateContentsInListModalDialog.getClass();
                privateContentsInListModalDialog.w = new ou00(0, userContentListActivity.J(), bw4.class, "onAddCollaboratorsClicked", "onAddCollaboratorsClicked()V", 0, (byte) 20);
                return Unit.a;
            default:
                ln1.f0(szr.x(userContentListActivity), null, null, new qs00((Object) userContentListActivity, obj, continuation, (byte) 14), 3);
                return Unit.a;
        }
    }
}
