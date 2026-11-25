package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Invite;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig$PrivacyCheck$Share;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.model.MapIdentifier;
import com.alltrails.model.rpc.response.EmailValidationResponse;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import io.netty.handler.codec.http.HttpConstants;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nu00 extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu00(UserContentListActivity userContentListActivity, byte b) {
        super(1, userContentListActivity, UserContentListActivity.class, "newCollaboratorActionDialog", "newCollaboratorActionDialog(Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig;)Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogFragment;", 0);
        this.b = b;
        switch (b) {
            case 12:
                super(1, userContentListActivity, UserContentListActivity.class, "connectCollaboratorActionDialog", "connectCollaboratorActionDialog(Lcom/alltrails/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogFragment;)V", 0);
                break;
            case 13:
                super(1, userContentListActivity, UserContentListActivity.class, "newInviteInformationDialog", "newInviteInformationDialog-10hbPXQ(J)Lcom/alltrails/alltrails/ui/contentlist/collablists/invite/InviteInformationModalDialog;", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object value;
        byte b;
        c220 c220Var;
        Object value2;
        e020 e020VarE6;
        ArrayList arrayList;
        List list;
        Object next;
        j120 j120VarA;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object objC;
        gz10 gz10Var;
        tgr tgrVarA;
        agr agrVar;
        int i;
        int i2;
        Object objA;
        wg0 wg0Var;
        ot0 ot0Var;
        byte b2 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.b) {
            case 0:
                tfg tfgVar = (tfg) obj;
                tfgVar.getClass();
                ((iu00) this.receiver).s(tfgVar);
                return Unit.a;
            case 1:
                tfg tfgVar2 = (tfg) obj;
                tfgVar2.getClass();
                ((iu00) this.receiver).E1(tfgVar2);
                return Unit.a;
            case 2:
                String str = (String) obj;
                str.getClass();
                ((iu00) this.receiver).M3(str);
                return Unit.a;
            case 3:
                cu00 cu00Var = (cu00) obj;
                cu00Var.getClass();
                uw00 uw00Var = (uw00) this.receiver;
                uw00Var.getClass();
                uw00Var.B6(cu00Var.a, Boolean.TRUE, null, new f4k((Object) uw00Var, (Object) cu00Var, (Continuation) (objArr == true ? 1 : 0), (byte) 22));
                return Unit.a;
            case 4:
                x8k x8kVar = (x8k) obj;
                x8kVar.getClass();
                uw00 uw00Var2 = (uw00) this.receiver;
                uw00Var2.getClass();
                if (x8kVar.g() == c9k.TrailRoutePin) {
                    dl dlVar = uw00Var2.m;
                    long jC = x8kVar.c();
                    mr4 mr4VarG = a930.G(uw00Var2);
                    dlVar.getClass();
                    e6x e6xVar = (e6x) dlVar.h;
                    su00 su00Var = (su00) e6xVar.getValue();
                    v30 v30Var = su00Var.c;
                    if (v30Var != null && jC == v30Var.a) {
                        dlVar.b();
                    } else {
                        tfg tfgVar3 = su00Var.a;
                        if (tfgVar3 == null || !tfgVar3.b.isEmpty()) {
                            Iterator it = tfgVar3.b.iterator();
                            while (it.hasNext()) {
                                if (((gf00) it.next()).c() == jC) {
                                    y1x y1xVar = (y1x) dlVar.j;
                                    Continuation continuation = null;
                                    if (y1xVar != null) {
                                        y1xVar.a(null);
                                    }
                                    do {
                                        value = e6xVar.getValue();
                                    } while (!e6xVar.k(value, dl.C((su00) value, new v30(jC))));
                                    dlVar.j = ln1.f0(mr4VarG, null, null, new uds(dlVar, jC, continuation, HttpConstants.CR), 3);
                                }
                            }
                        }
                    }
                }
                return Unit.a;
            case 5:
                long j = ((v30) obj).a;
                uw00 uw00Var3 = (uw00) this.receiver;
                uw00Var3.getClass();
                ln1.f0(a930.G(uw00Var3), null, null, new rw00(uw00Var3, j, null, (byte) 1), 3);
                return Unit.a;
            case 6:
                long j2 = ((v30) obj).a;
                uw00 uw00Var4 = (uw00) this.receiver;
                uw00Var4.getClass();
                e6x e6xVar2 = uw00Var4.r;
                Object value7 = e6xVar2.getValue();
                sv00 sv00Var = value7 instanceof sv00 ? (sv00) value7 : null;
                if (sv00Var != null) {
                    Set set = sv00Var.d;
                    e6xVar2.m(null, sv00.a(sv00Var, null, false, set.contains(new v30(j2)) ? nuv.e(new v30(j2), set) : nuv.g(new v30(j2), set), 7));
                }
                return Unit.a;
            case 7:
                String str2 = (String) obj;
                str2.getClass();
                ((qt00) this.receiver).Z2(str2);
                return Unit.a;
            case 8:
                ((qt00) this.receiver).m3(((Boolean) obj).booleanValue());
                return Unit.a;
            case 9:
                UiAlert$Parameters uiAlert$Parameters = (UiAlert$Parameters) obj;
                d810 d810Var = (d810) this.receiver;
                ofy ofyVar = d810Var.b;
                if (uiAlert$Parameters != null) {
                    Iterator it2 = d810Var.c.iterator();
                    while (it2.hasNext()) {
                        if (((e810) it2.next()).b(uiAlert$Parameters)) {
                        }
                    }
                    tfj.i(ofyVar.a(), "CollabListUiAlertConnection", "Couldn't handle UI alert parameters for alerts of type " + uiAlert$Parameters, null, 12);
                } else {
                    tfj.i(ofyVar.a(), "CollabListUiAlertConnection", "Null UI Alert parameters received, can't handle primary button click", null, 12);
                }
                return Unit.a;
            case 10:
                UiAlert$Parameters uiAlert$Parameters2 = (UiAlert$Parameters) obj;
                d810 d810Var2 = (d810) this.receiver;
                ofy ofyVar2 = d810Var2.b;
                if (uiAlert$Parameters2 != null) {
                    Iterator it3 = d810Var2.c.iterator();
                    while (it3.hasNext()) {
                        if (((e810) it3.next()).a(uiAlert$Parameters2)) {
                        }
                    }
                    tfj.i(ofyVar2.a(), "CollabListUiAlertConnection", "Couldn't handle UI alert parameters for alerts of type " + uiAlert$Parameters2, null, 12);
                } else {
                    tfj.i(ofyVar2.a(), "CollabListUiAlertConnection", "Null UI Alert parameters received, can't handle dialog click", null, 12);
                }
                return Unit.a;
            case 11:
                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig = (CollaboratorActionModalDialogConfig) obj;
                collaboratorActionModalDialogConfig.getClass();
                UserContentListActivity userContentListActivity = (UserContentListActivity) this.receiver;
                int i3 = UserContentListActivity.Q;
                userContentListActivity.getClass();
                CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment = new CollaboratorActionModalDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("CollaboratorActionModalDialogFragment.ArgKeys.Config", collaboratorActionModalDialogConfig);
                collaboratorActionModalDialogFragment.setArguments(bundle);
                return collaboratorActionModalDialogFragment;
            case 12:
                CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment2 = (CollaboratorActionModalDialogFragment) obj;
                collaboratorActionModalDialogFragment2.getClass();
                final UserContentListActivity userContentListActivity2 = (UserContentListActivity) this.receiver;
                int i4 = UserContentListActivity.Q;
                userContentListActivity2.getClass();
                Bundle arguments = collaboratorActionModalDialogFragment2.getArguments();
                final CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig2 = arguments != null ? (CollaboratorActionModalDialogConfig) w7.l(arguments, "CollaboratorActionModalDialogFragment.ArgKeys.Config", CollaboratorActionModalDialogConfig.class) : null;
                if (collaboratorActionModalDialogConfig2 == null) {
                    b = -1;
                } else if (collaboratorActionModalDialogConfig2 instanceof CollaboratorActionModalDialogConfig.LeaveAsCollaborator) {
                    b = 0;
                } else if (collaboratorActionModalDialogConfig2 instanceof CollaboratorActionModalDialogConfig.LeaveAsOwner) {
                    b = 1;
                } else if (collaboratorActionModalDialogConfig2 instanceof CollaboratorActionModalDialogConfig.RemoveCollaborator) {
                    b = 2;
                } else if (collaboratorActionModalDialogConfig2 instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Invite) {
                    b = 3;
                } else {
                    b = collaboratorActionModalDialogConfig2 instanceof CollaboratorActionModalDialogConfig$PrivacyCheck$Share ? (byte) 4 : (byte) -2;
                }
                if (b != -1) {
                    if (b == 0) {
                        collaboratorActionModalDialogFragment2.u = new ou00(0, userContentListActivity2.J(), bw4.class, "leaveListAsCollaborator", "leaveListAsCollaborator()V", 0, (byte) 16);
                    } else if (b == 1) {
                        final byte b3 = 0;
                        collaboratorActionModalDialogFragment2.u = new Function0() { // from class: zr10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig3 = collaboratorActionModalDialogConfig2;
                                UserContentListActivity userContentListActivity3 = userContentListActivity2;
                                switch (b4) {
                                    case 0:
                                        int i5 = UserContentListActivity.Q;
                                        userContentListActivity3.J().M6(((CollaboratorActionModalDialogConfig.LeaveAsOwner) collaboratorActionModalDialogConfig3).b);
                                        break;
                                    default:
                                        int i6 = UserContentListActivity.Q;
                                        CollaboratorActionModalDialogConfig.RemoveCollaborator removeCollaborator = (CollaboratorActionModalDialogConfig.RemoveCollaborator) collaboratorActionModalDialogConfig3;
                                        userContentListActivity3.J().J6(removeCollaborator.c, removeCollaborator.d);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    } else if (b == 2) {
                        final byte b4 = 1;
                        collaboratorActionModalDialogFragment2.u = new Function0() { // from class: zr10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b4;
                                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig3 = collaboratorActionModalDialogConfig2;
                                UserContentListActivity userContentListActivity3 = userContentListActivity2;
                                switch (b5) {
                                    case 0:
                                        int i5 = UserContentListActivity.Q;
                                        userContentListActivity3.J().M6(((CollaboratorActionModalDialogConfig.LeaveAsOwner) collaboratorActionModalDialogConfig3).b);
                                        break;
                                    default:
                                        int i6 = UserContentListActivity.Q;
                                        CollaboratorActionModalDialogConfig.RemoveCollaborator removeCollaborator = (CollaboratorActionModalDialogConfig.RemoveCollaborator) collaboratorActionModalDialogConfig3;
                                        userContentListActivity3.J().J6(removeCollaborator.c, removeCollaborator.d);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    } else {
                        if (b != 3 && b != 4) {
                            k530.a();
                            return null;
                        }
                        collaboratorActionModalDialogFragment2.u = new ou00(0, userContentListActivity2.J(), bw4.class, "updateListPrivacy", "updateListPrivacy()V", 0, (byte) 17);
                    }
                }
                return Unit.a;
            case 13:
                long j3 = ((l220) obj).a;
                UserContentListActivity userContentListActivity3 = (UserContentListActivity) this.receiver;
                int i5 = UserContentListActivity.Q;
                userContentListActivity3.getClass();
                InviteInformationModalDialog inviteInformationModalDialog = new InviteInformationModalDialog();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("InviteInformationModalDialog.ArgKeys.RemoteListIdLong", j3);
                inviteInformationModalDialog.setArguments(bundle2);
                return inviteInformationModalDialog;
            case 14:
                t9r t9rVar = (t9r) obj;
                t9rVar.getClass();
                ((s9r) this.receiver).getClass();
                return s9r.a(t9rVar);
            case 15:
                long j4 = ((j120) obj).a;
                b020 b020Var = (b020) this.receiver;
                e020 e020VarE7 = b020.E6((f020) b020Var.s.b.getValue());
                if (e020VarE7 == null || (list = e020VarE7.e) == null) {
                    c220Var = null;
                } else {
                    Iterator it4 = list.iterator();
                    do {
                        if (it4.hasNext()) {
                            next = it4.next();
                            j120VarA = ((c220) next).a();
                        } else {
                            next = null;
                        }
                        c220Var = (c220) next;
                    } while (!(j120VarA == null ? false : j120.a(j120VarA.a, j4)));
                    c220Var = (c220) next;
                }
                e6x e6xVar3 = b020Var.r;
                do {
                    value2 = e6xVar3.getValue();
                    e020VarE6 = b020.E6((f020) value2);
                    if (e020VarE6 != null) {
                        List list2 = e020VarE6.e;
                        arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            j120 j120VarA2 = ((c220) obj2).a();
                            if (!(j120VarA2 == null ? false : j120.a(j120VarA2.a, j4))) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                    return Unit.a;
                } while (!e6xVar3.k(value2, e020.c(e020VarE6, null, null, null, arrayList, null, false, null, false, null, false, 4079)));
                if (c220Var != null) {
                    ln1.f0(a930.G(b020Var), null, null, new ji1((Object) b020Var, j4, (Object) c220Var, (Continuation) null, (byte) 29), 3);
                }
                return Unit.a;
            case 16:
                b220 b220Var = (b220) obj;
                b220Var.getClass();
                b020 b020Var2 = (b020) this.receiver;
                e6x e6xVar4 = b020Var2.r;
                b020Var2.B6();
                nf5 nf5Var = b220Var.f;
                long j5 = b220Var.d.a;
                if (nf5Var instanceof kf5) {
                    do {
                        value5 = e6xVar4.getValue();
                    } while (!e6xVar4.k(value5, d8j.E((f020) value5, true)));
                } else {
                    boolean z = nf5Var instanceof lf5;
                    boolean z2 = !z;
                    b020Var2.O6(j5, z2);
                    ofy ofyVar3 = b020Var2.o.b;
                    caz cazVar = ry10.c;
                    ofyVar3.f(cazVar);
                    try {
                        new laz(ofyVar3, cazVar).a(new tz0(new bmz(Boolean.valueOf(z), ae0.SavedTabListsView, j5)));
                        ofyVar3.c(cazVar);
                        do {
                            value3 = e6xVar4.getValue();
                        } while (!e6xVar4.k(value3, d8j.C((f020) value3, new tf5(j5, z2))));
                        b120 b120Var = !z ? new b120(j5) : null;
                        y1x y1xVar2 = b020Var2.y;
                        if (y1xVar2 != null) {
                            y1xVar2.a(null);
                        }
                        do {
                            value4 = e6xVar4.getValue();
                        } while (!e6xVar4.k(value4, d8j.B((f020) value4, b120Var, b120Var != null)));
                        if (b120Var != null) {
                            b020Var2.y = ln1.f0(a930.G(b020Var2), null, null, new mf10(b020Var2, objArr2 == true ? 1 : 0, b2), 3);
                        }
                    } catch (Exception e) {
                        ofyVar3.e(cazVar);
                        throw e;
                    }
                }
                return Unit.a;
            case 17:
                gz10 gz10Var2 = (gz10) obj;
                gz10Var2.getClass();
                b020 b020Var3 = (b020) this.receiver;
                b020Var3.getClass();
                e020 e020VarE8 = b020.E6((f020) b020Var3.s.b.getValue());
                if (e020VarE8 != null && (gz10Var = e020VarE8.d) != gz10Var2) {
                    ry10 ry10Var = b020Var3.o;
                    ry10Var.getClass();
                    gz10Var.getClass();
                    ofy ofyVar4 = ry10Var.b;
                    caz cazVar2 = ry10.c;
                    ofyVar4.f(cazVar2);
                    try {
                        laz lazVar = new laz(ofyVar4, cazVar2);
                        List list3 = e020VarE8.e;
                        sji sjiVar = e020VarE8.a;
                        lazVar.a(new tz0(new kni(Long.valueOf(list3.size()), ry10.a(sjiVar), ry10.c(sjiVar), Boolean.valueOf(ry10Var.d(sjiVar)), ry10Var.e(sjiVar), ry10.b(gz10Var), ry10.b(gz10Var2))));
                        ofyVar4.c(cazVar2);
                    } catch (Exception e2) {
                        ofyVar4.e(cazVar2);
                        throw e2;
                    }
                    break;
                }
                e6x e6xVar5 = b020Var3.r;
                do {
                    value6 = e6xVar5.getValue();
                    objC = (f020) value6;
                    if (objC instanceof e020) {
                        e020 e020Var = (e020) objC;
                        objC = e020.c(e020Var, null, null, gz10Var2, b020Var3.P6(e020Var.e, gz10Var2), null, false, null, false, null, false, 4071);
                    }
                } while (!e6xVar5.k(value6, objC));
                b020Var3.R6();
                return Unit.a;
            case 18:
                z120 z120Var = (z120) obj;
                z120Var.getClass();
                UserContentListActivity userContentListActivity4 = (UserContentListActivity) this.receiver;
                int i6 = UserContentListActivity.Q;
                userContentListActivity4.getClass();
                long j6 = z120Var.a;
                long j7 = z120Var.d;
                Long lValueOf = Long.valueOf(j6);
                Long lValueOf2 = Long.valueOf(j7);
                Continuation continuation2 = null;
                MapIdentifier mapIdentifier = new MapIdentifier(lValueOf, lValueOf2, null, null);
                if (z120Var.e) {
                    int i7 = CustomRouteDetailsActivity.z;
                    userContentListActivity4.startActivity(sx5.q(userContentListActivity4, mapIdentifier.getMapLocalId(), mapIdentifier.getMapRemoteId(), qd0.SavedTab, v77.Default));
                } else {
                    Long mapRemoteId = mapIdentifier.getMapRemoteId();
                    if (mapRemoteId != null) {
                        ln1.f0(vbh.B(userContentListActivity4.getLifecycle()), null, null, new uds(userContentListActivity4, mapRemoteId.longValue(), continuation2, (byte) 14), 3);
                    }
                }
                return Unit.a;
            case 19:
                a220 a220Var = (a220) obj;
                a220Var.getClass();
                UserContentListActivity userContentListActivity5 = (UserContentListActivity) this.receiver;
                int i8 = UserContentListActivity.Q;
                userContentListActivity5.getClass();
                int i9 = RecordingDetailActivity.B1;
                userContentListActivity5.startActivity(us5.d(userContentListActivity5, jcs.a(tcs.Companion, a220Var.a, a220Var.d), (1952 & 4) != 0 ? false : false, (1952 & 8) != 0 ? null : null, (1952 & 16) != 0 ? null : null, (1952 & 32) != 0 ? false : false, false, false, null, null, null));
                return Unit.a;
            case 20:
                utk utkVar = (utk) obj;
                utkVar.getClass();
                ((jx10) this.receiver).G6(utkVar);
                return Unit.a;
            case 21:
                utk utkVar2 = (utk) obj;
                utkVar2.getClass();
                ((jx10) this.receiver).G6(utkVar2);
                return Unit.a;
            case 22:
                ComponentName componentName = (ComponentName) obj;
                hz0 hz0Var = ((pv10) this.receiver).c;
                String packageName = componentName != null ? componentName.getPackageName() : null;
                if (packageName == null) {
                    packageName = "";
                }
                hz0Var.b(new lyv(packageName, null, null, null, ys0.Profile, 478));
                return Unit.a;
            case 23:
                Throwable th = (Throwable) obj;
                th.getClass();
                ((qew) ((vew) this.receiver)).a(th);
                return Unit.a;
            case 24:
                EmailValidationResponse emailValidationResponse = (EmailValidationResponse) obj;
                emailValidationResponse.getClass();
                ((qew) ((vew) this.receiver)).b(emailValidationResponse);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((v820) this.receiver).E6(((Number) obj).intValue());
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                int iIntValue = ((Number) obj).intValue();
                v820 v820Var = (v820) this.receiver;
                long j8 = v820Var.o;
                if (!((Boolean) v820Var.t.b.getValue()).booleanValue()) {
                    bgr bgrVar = (bgr) v820Var.x.b.getValue();
                    if (bgrVar != null) {
                        e6x e6xVar6 = v820Var.w;
                        tgr tgrVar = (tgr) e6xVar6.getValue();
                        be8.Companion.getClass();
                        be8[] be8VarArrValues = be8.values();
                        be8 be8Var = (iIntValue < 0 || iIntValue >= be8VarArrValues.length) ? be8.All : be8VarArrValues[iIntValue];
                        tgrVar.getClass();
                        int i10 = tgrVar.c;
                        int i11 = tgrVar.b;
                        be8Var.getClass();
                        be8 be8Var2 = be8.Month;
                        if (be8Var == be8Var2) {
                            agr agrVar2 = bgrVar.a;
                            if (i11 == agrVar2.a && i10 < (i2 = agrVar2.b)) {
                                tgrVarA = tgr.a(tgrVar, be8Var, 0, i2, null, 10);
                            } else if (be8Var == be8Var2) {
                                agrVar = bgrVar.b;
                                if (i11 == agrVar.a || i10 <= (i = agrVar.b)) {
                                    tgrVarA = tgr.a(tgrVar, be8Var, 0, 0, null, 14);
                                } else {
                                    tgrVarA = tgr.a(tgrVar, be8Var, 0, i, null, 10);
                                }
                            } else {
                                tgrVarA = tgr.a(tgrVar, be8Var, 0, 0, null, 14);
                            }
                        } else if (be8Var == be8Var2) {
                            agrVar = bgrVar.b;
                            if (i11 == agrVar.a) {
                                tgrVarA = tgr.a(tgrVar, be8Var, 0, 0, null, 14);
                            } else {
                                tgrVarA = tgr.a(tgrVar, be8Var, 0, 0, null, 14);
                            }
                        } else {
                            tgrVarA = tgr.a(tgrVar, be8Var, 0, 0, null, 14);
                        }
                        e6xVar6.m(null, tgrVarA);
                    }
                    hz0 hz0Var2 = v820Var.l;
                    qt0 qt0Var = qt0.Tapped;
                    String strValueOf = String.valueOf(j8);
                    boolean zR = v820Var.m.a.k.r(j8);
                    vg0 vg0Var = wg0.Companion;
                    hz0Var2.b(new b8x(iIntValue != 0 ? iIntValue != 1 ? wg0.All : wg0.Year : wg0.Month, Boolean.valueOf(zR), strValueOf, qt0Var));
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                int iIntValue2 = ((Number) obj).intValue();
                v820 v820Var2 = (v820) this.receiver;
                long j9 = v820Var2.o;
                e6x e6xVar7 = v820Var2.w;
                if (!((Boolean) v820Var2.t.b.getValue()).booleanValue()) {
                    tgr tgrVar2 = (tgr) e6xVar7.getValue();
                    be8 be8Var3 = tgrVar2.a;
                    int i12 = tgrVar2.b;
                    int[] iArr = l820.a;
                    int i13 = iArr[be8Var3.ordinal()];
                    if (i13 == 1) {
                        LocalDate localDatePlusMonths = LocalDate.of(i12, tgrVar2.c, 1).plusMonths(iIntValue2);
                        objA = tgr.a(tgrVar2, null, localDatePlusMonths.getYear(), localDatePlusMonths.getMonthValue(), null, 9);
                    } else if (i13 == 2) {
                        objA = tgr.a(tgrVar2, null, i12 + iIntValue2, 0, null, 13);
                    } else {
                        if (i13 != 3) {
                            k530.a();
                            return null;
                        }
                        objA = tgrVar2;
                    }
                    e6xVar7.m(null, objA);
                    hz0 hz0Var3 = v820Var2.l;
                    qt0 qt0Var2 = qt0.Swiped;
                    String strValueOf2 = String.valueOf(j9);
                    boolean zR2 = v820Var2.m.a.k.r(j9);
                    vg0 vg0Var2 = wg0.Companion;
                    int i14 = iArr[tgrVar2.a.ordinal()];
                    if (i14 == 1) {
                        wg0Var = wg0.Month;
                    } else if (i14 == 2) {
                        wg0Var = wg0.Year;
                    } else {
                        if (i14 != 3) {
                            k530.a();
                            return null;
                        }
                        wg0Var = wg0.All;
                    }
                    hz0Var3.b(new b8x(wg0Var, Boolean.valueOf(zR2), strValueOf2, qt0Var2));
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vgr vgrVar = (vgr) obj;
                vgrVar.getClass();
                v820 v820Var3 = (v820) this.receiver;
                v820Var3.getClass();
                e6x e6xVar8 = v820Var3.w;
                e6xVar8.m(null, tgr.a((tgr) e6xVar8.getValue(), null, 0, 0, vgrVar, 7));
                hz0 hz0Var4 = v820Var3.l;
                long j10 = v820Var3.o;
                String strValueOf3 = String.valueOf(j10);
                boolean zR3 = v820Var3.m.a.k.r(j10);
                nt0 nt0Var = ot0.Companion;
                int i15 = l820.b[vgrVar.ordinal()];
                if (i15 == 1) {
                    ot0Var = ot0.Distance;
                } else if (i15 == 2) {
                    ot0Var = ot0.Elevation;
                } else if (i15 == 3) {
                    ot0Var = ot0.ActivitiesCompleted;
                } else {
                    if (i15 != 4) {
                        k530.a();
                        return null;
                    }
                    ot0Var = ot0.MovingTime;
                }
                hz0Var4.b(new u7x(ot0Var, Boolean.valueOf(zR3), strValueOf3));
                return Unit.a;
            default:
                ((v820) this.receiver).C6(((Number) obj).longValue());
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu00() {
        super(1, PrivateContentsInListModalDialog.x, s9r.class, "newInstance", "newInstance(Lcom/alltrails/alltrails/ui/contentlist/collablists/privacy/PrivateContentsInListModalDialog$Parameters;)Lcom/alltrails/alltrails/ui/contentlist/collablists/privacy/PrivateContentsInListModalDialog;", 0);
        this.b = (byte) 14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nu00(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
