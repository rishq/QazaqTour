package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.qazaqtour.qazaqtour.ui.navigator.listdetails.ListDetailsFragment;
import com.qazaqtour.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import com.qazaqtour.infra.oauth2.OAuth2Activity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q65 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
        this.l = obj4;
        this.m = obj5;
        this.n = obj6;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        switch (b) {
            case 0:
                q65 q65Var = new q65((r65) obj6, (y75) obj5, (jmc) obj4, (o920) obj3, (ft4) obj2, continuation, (byte) 0);
                q65Var.i = obj;
                return q65Var;
            case 1:
                return new q65((da2) this.i, (MapIdentifier) obj6, (ListDetailsFragment) obj5, (UpsellTrigger) obj4, (vl40) obj3, (har) obj2, continuation, (byte) 1);
            case 2:
                return new q65((pp00) this.i, (dol) obj6, (nml) obj5, (tgl) obj4, (w5x) obj3, (qj5) obj2, continuation, (byte) 2);
            case 3:
                q65 q65Var2 = new q65((Context) obj6, (foj) obj5, (Function0) obj4, (Function0) obj3, (Function1) obj2, continuation, (byte) 3);
                q65Var2.i = obj;
                return q65Var2;
            default:
                return new q65((qvv) this.i, (ContentListFragment) obj6, (bw4) obj5, (w7i) obj4, (re6) obj3, (kzi) obj2, continuation, (byte) 4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((q65) create((kig) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((q65) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((q65) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((q65) create((sjv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((q65) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x01e3 A[LOOP:1: B:36:0x0195->B:48:0x01e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e6 A[SYNTHETIC] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 21;
        byte b3 = 0;
        Continuation continuation = null;
        byte b4 = 1;
        Object obj2 = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        switch (b) {
            case 0:
                kig kigVar = (kig) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                r65 r65Var = (r65) obj6;
                a aVar = kigVar.b;
                xr10 xr10Var = ((y75) obj5).b;
                boolean z = aVar instanceof a.b;
                a aVar2 = aVar;
                if (z) {
                    a.b bVar = (a.b) aVar;
                    uz5 connection = bVar.getFeedItemData().getConnection();
                    aVar2 = bVar;
                    if (connection != null) {
                        uz5 uz5Var = (uz5) xr10Var.get(Long.valueOf(connection.getUser().getRemoteId()));
                        if (uz5Var != null) {
                            connection = uz5Var;
                        }
                        a.b bVarCopy$default = a.b.copy$default(bVar, null, clc.replaceConnection(bVar.getFeedItemData(), connection), 1, null);
                        aVar2 = bVar;
                        if (bVarCopy$default != null) {
                            aVar2 = bVarCopy$default;
                        }
                    }
                }
                return new bnc(nnc.a(aVar2, (jmc) obj4, (o920) obj3, (ft4) obj2, r65Var.c), kigVar.a, aVar2);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ListDetailsFragment listDetailsFragment = (ListDetailsFragment) obj5;
                q qVarRequireActivity = listDetailsFragment.requireActivity();
                qVarRequireActivity.getClass();
                y supportFragmentManager = listDetailsFragment.requireActivity().getSupportFragmentManager();
                supportFragmentManager.getClass();
                ((da2) this.i).a((MapIdentifier) obj6, qVarRequireActivity, supportFragmentManager, listDetailsFragment, new anc(listDetailsFragment, (vl40) obj3, b2), (UpsellTrigger) obj4, new au1((byte) 5), (320 & 128) != 0 ? new y92((byte) 1) : new nwh((Object) listDetailsFragment, obj2, (byte) 5));
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pp00 pp00Var = (pp00) this.i;
                Object objJ0 = pp00Var.a.j0();
                uhl uhlVar = pp00Var.d;
                if (Intrinsics.f(objJ0, ((nqw) uhlVar).getValue()) && (((dol) obj6).b.j() == null || Intrinsics.f(((nqw) uhlVar).getValue(), (nml) obj5))) {
                    qj5 qj5Var = (qj5) obj2;
                    Iterator it = ((List) ((w5x) obj3).getValue()).iterator();
                    while (it.hasNext()) {
                        qj5Var.b().b((nml) it.next());
                    }
                    tgl tglVar = (tgl) obj4;
                    long[] jArr = tglVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((255 & j) < 128) {
                                        int i4 = (i << 3) + i3;
                                        Object obj7 = tglVar.b[i4];
                                        float f = tglVar.c[i4];
                                        if (!Intrinsics.f((String) obj7, ((nml) ((nqw) uhlVar).getValue()).g)) {
                                            tglVar.e(i4);
                                        }
                                    }
                                    j >>= 8;
                                }
                                if (i2 == 8) {
                                    if (i != length) {
                                        i++;
                                    }
                                }
                            } else if (i != length) {
                                i++;
                            }
                        }
                    }
                }
                return Unit.a;
            case 3:
                sjv sjvVar = (sjv) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (sjvVar != null) {
                    if (sjvVar instanceof pjv) {
                        int i5 = OAuth2Activity.f;
                        pjv pjvVar = (pjv) sjvVar;
                        ((foj) obj5).a(vzd.t((Context) obj6, pjvVar.a, pjvVar.b), null);
                    } else if (sjvVar instanceof ojv) {
                        ((Function0) obj4).invoke();
                    } else if (sjvVar instanceof qjv) {
                        ((Function0) obj3).invoke();
                    } else if (sjvVar instanceof rjv) {
                        ((Function1) obj2).invoke(iy5.Coros);
                    }
                }
                return Unit.a;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                qvv qvvVar = (qvv) this.i;
                ox50 ox50Var = qvvVar.a;
                ContentListFragment contentListFragment = (ContentListFragment) obj6;
                int i6 = 0;
                byte b5 = 14;
                xh xhVar = new xh("InviteInformationModalDialog", contentListFragment, new hpg(b4), new xef(1, InviteInformationModalDialog.x, u0h.class, "newInstance", "newInstance-10hbPXQ(J)Lcom/qazaqtour/qazaqtour/ui/contentlist/collablists/invite/InviteInformationModalDialog;", i6, b5), new rc6(contentListFragment, (byte) 4));
                xh xhVar2 = new xh("PrivateContentsInListModalDialog", contentListFragment, new wwp((byte) 15), new wyp(1, PrivateContentsInListModalDialog.x, s9r.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/ui/contentlist/collablists/privacy/PrivateContentsInListModalDialog$Parameters;)Lcom/qazaqtour/qazaqtour/ui/contentlist/collablists/privacy/PrivateContentsInListModalDialog;", i6, b5), new rc6(contentListFragment, (byte) 6));
                bw4 bw4Var = (bw4) obj5;
                lf10 lf10Var = new lf10(contentListFragment, bw4Var);
                us00 us00Var = qvvVar.c;
                xh xhVar3 = new xh("CollaboratorActionModalDialogFragment", contentListFragment, new kb((byte) 27), new ft4(1, CollaboratorActionModalDialogFragment.v, com.qazaqtour.cmty.collab.lists.ui.dialog.a.class, "newInstance", "newInstance(Lcom/qazaqtour/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogConfig;)Lcom/qazaqtour/cmty/collab/lists/ui/dialog/CollaboratorActionModalDialogFragment;", 0, (byte) 2), new kw4(bw4Var, b3));
                us00Var.getClass();
                m45 m45Var = new m45();
                m45Var.b = bw4Var;
                m45Var.c = ox50Var;
                m45Var.d = (re6) obj3;
                m45Var.e = xhVar;
                m45Var.f = xhVar2;
                m45Var.g = lf10Var;
                m45Var.h = us00Var;
                m45Var.i = xhVar3;
                uq50.O(new ced(bw4Var.c.e, new fl(m45Var, continuation, b2), (byte) 2), (w7i) obj4);
                long j2 = ((kzi) obj2).g;
                bw4Var.C6(j2);
                qvvVar.b.b(j2);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q65(Object obj, Object obj2, Object obj3, Object obj4, Function1 function1, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
        this.n = function1;
    }
}
