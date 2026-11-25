package defpackage;

import android.net.Uri;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class es10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ UserContentListActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ es10(Continuation continuation, UserContentListActivity userContentListActivity, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = userContentListActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        UserContentListActivity userContentListActivity = this.j;
        switch (b) {
            case 0:
                es10 es10Var = new es10(continuation, userContentListActivity, (byte) 0);
                es10Var.i = obj;
                return es10Var;
            case 1:
                es10 es10Var2 = new es10(continuation, userContentListActivity, (byte) 1);
                es10Var2.i = obj;
                return es10Var2;
            default:
                es10 es10Var3 = new es10(continuation, userContentListActivity, (byte) 2);
                es10Var3.i = obj;
                return es10Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((es10) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b;
        byte b2 = this.h;
        UserContentListActivity userContentListActivity = this.j;
        byte b3 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.i;
        switch (b2) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ew4 ew4Var = (ew4) obj2;
                int i = UserContentListActivity.Q;
                if (ew4Var == null) {
                    b = -1;
                } else if (ew4Var instanceof cw4) {
                    b = 0;
                } else {
                    b = ew4Var instanceof dw4 ? (byte) 1 : (byte) -2;
                }
                if (b == 0) {
                    cw4 cw4Var = (cw4) ew4Var;
                    ln1.f0(vbh.B(userContentListActivity.getLifecycle()), null, null, new qs00((Object) userContentListActivity, (Object) new kzi(cw4Var.b, false, 0L, cw4Var.a, 48), (Continuation) (objArr == true ? 1 : 0), (byte) 15), 3);
                } else {
                    if (b != 1) {
                        k530.a();
                        return null;
                    }
                    rs00 rs00Var = userContentListActivity.q;
                    if (rs00Var == null) {
                        Intrinsics.l("triggerCollabListAlert");
                        throw null;
                    }
                    dw4 dw4Var = (dw4) ew4Var;
                    String str = dw4Var.a;
                    str.getClass();
                    ln1.f0(rs00Var.a, null, null, new qs00((Object) rs00Var, (Object) str, (Continuation) (objArr2 == true ? 1 : 0), b3), 3);
                    y.c("UserContentListActivity", "Problem joining list with slug " + dw4Var.a, true);
                    userContentListActivity.finish();
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lz10 lz10Var = (lz10) obj2;
                int i2 = UserContentListActivity.Q;
                if (lz10Var instanceof hz10) {
                    if (((hz10) lz10Var).a) {
                        us00 us00Var = userContentListActivity.z;
                        if (us00Var == null) {
                            Intrinsics.l("triggerCollabListSnackbarUseCase");
                            throw null;
                        }
                        us00Var.a(ss00.ListDeleted);
                    }
                    userContentListActivity.finish();
                } else if (Intrinsics.f(lz10Var, iz10.a)) {
                    userContentListActivity.finish();
                } else if (Intrinsics.f(lz10Var, kz10.a)) {
                    baw bawVar = userContentListActivity.y;
                    if (bawVar == null) {
                        Intrinsics.l("showUpsell");
                        throw null;
                    }
                    ((car) bawVar).c(userContentListActivity, UpsellTrigger.Feature.Paywall.SavedTabTrailCardDownload, null);
                } else {
                    if (!(lz10Var instanceof jz10)) {
                        k530.a();
                        return null;
                    }
                    l3j.M(userContentListActivity, Uri.parse(((jz10) lz10Var).a), 60);
                }
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lv4 lv4Var = (lv4) obj2;
                int i3 = UserContentListActivity.Q;
                if (lv4Var instanceof hv4) {
                    d4w d4wVar = userContentListActivity.P;
                    if (d4wVar == null) {
                        Intrinsics.l("shareableTextHandler");
                        throw null;
                    }
                    hv4 hv4Var = (hv4) lv4Var;
                    d4wVar.a(hv4Var.a, hv4Var.b);
                } else if (lv4Var instanceof gv4) {
                    xh xhVar = userContentListActivity.M;
                    if (xhVar == null) {
                        Intrinsics.l("inviteInformationDialogConnection");
                        throw null;
                    }
                    xhVar.I(new l220(((gv4) lv4Var).a));
                } else if (lv4Var instanceof cv4) {
                    xh xhVar2 = userContentListActivity.N;
                    if (xhVar2 == null) {
                        Intrinsics.l("privateContentsDialogConnection");
                        throw null;
                    }
                    cv4 cv4Var = (cv4) lv4Var;
                    xhVar2.I(new t9r(cv4Var.a, cv4Var.b));
                } else if (lv4Var instanceof ev4) {
                    xh xhVar3 = userContentListActivity.O;
                    if (xhVar3 == null) {
                        Intrinsics.l("collaboratorActionDialogConnection");
                        throw null;
                    }
                    xhVar3.I(((ev4) lv4Var).a);
                } else if (lv4Var instanceof dv4) {
                    userContentListActivity.getSupportFragmentManager().k0(userContentListActivity, new ozz(userContentListActivity, (byte) 23));
                    y supportFragmentManager = userContentListActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    hj30.T(userContentListActivity, supportFragmentManager, new gc10(userContentListActivity, (dv4) lv4Var), "PrivacyPreferenceChooserBottomSheetFragment");
                } else if (lv4Var instanceof iv4) {
                    us00 us00Var2 = userContentListActivity.z;
                    if (us00Var2 == null) {
                        Intrinsics.l("triggerCollabListSnackbarUseCase");
                        throw null;
                    }
                    us00Var2.a(((iv4) lv4Var).a);
                } else if (lv4Var instanceof bv4) {
                    bv4 bv4Var = (bv4) lv4Var;
                    long j = bv4Var.a;
                    mb20 mb20Var = bv4Var.b;
                    userContentListActivity.D(j, mb20Var != null ? mb20Var : null);
                } else if (Intrinsics.f(lv4Var, fv4.a)) {
                    y supportFragmentManager2 = userContentListActivity.getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    if (!userContentListActivity.isFinishing() && !userContentListActivity.isDestroyed() && supportFragmentManager2.F("CollaboratorsDrawerFragment") == null) {
                        a aVar = new a(supportFragmentManager2);
                        int i4 = CollaboratorsDrawerFragment.v;
                        aVar.j(0, fos.J(pw4.ViewCollaborators), "CollaboratorsDrawerFragment", 1);
                        aVar.h(true, true);
                    }
                } else if (Intrinsics.f(lv4Var, jv4.a)) {
                    y supportFragmentManager3 = userContentListActivity.getSupportFragmentManager();
                    supportFragmentManager3.getClass();
                    if (!userContentListActivity.isFinishing() && !userContentListActivity.isDestroyed() && supportFragmentManager3.F("TransferDrawerFragment") == null) {
                        a aVar2 = new a(supportFragmentManager3);
                        int i5 = UserContentListActivity.Q;
                        int i6 = CollaboratorsDrawerFragment.v;
                        aVar2.j(0, fos.J(pw4.TransferOwnership), "TransferDrawerFragment", 1);
                        aVar2.h(true, true);
                    }
                } else if (lv4Var instanceof av4) {
                    b020 b020VarK = userContentListActivity.K();
                    av4 av4Var = (av4) lv4Var;
                    ln1.f0(a930.G(b020VarK), null, null, new oz10(b020VarK, av4Var.a, av4Var.b, av4Var.c, null), 3);
                } else {
                    if (!(lv4Var instanceof kv4)) {
                        k530.a();
                        return null;
                    }
                    userContentListActivity.J().M6(((kv4) lv4Var).a);
                }
                return Unit.a;
        }
    }
}
