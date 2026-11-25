package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.list.bottomsheet.ListItemIncompatiblePrivacyLevelDialog;
import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.ParkDetailsActivity;
import com.alltrails.alltrails.ui.passport.StampBookActivity;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import com.alltrails.alltrails.ui.user.reviews.selfreviews.SelfReviewsFragment;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.memories.ui.interop.ShareMemoriesFragment;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import com.alltrails.saved.area.ui.SavedAreasFragment;
import com.alltrails.saved.parks.ui.SavedParksFragment;
import com.alltrails.saved.parks.ui.sort.SavedParksSortFragment;
import com.google.android.filament.gltfio.FilamentAsset;
import com.google.android.filament.gltfio.FilamentInstance;
import com.google.android.filament.gltfio.ResourceLoader;
import com.google.android.material.textfield.TextInputEditText;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jit extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jit(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new jit((wbq) this.i, (Function1) obj2, continuation, (byte) 0);
            case 1:
                return new jit((ReviewFlowConfig) this.i, (nrt) obj2, continuation, (byte) 1);
            case 2:
                return new jit((nrt) this.i, (uhl) obj2, continuation, (byte) 2);
            case 3:
                return new jit((tmt) this.i, (s0o) obj2, continuation, (byte) 3);
            case 4:
                jit jitVar = new jit(obj2, continuation, (byte) 4);
                jitVar.i = obj;
                return jitVar;
            case 5:
                return new jit((e000) this.i, (w5x) obj2, continuation, (byte) 5);
            case 6:
                jit jitVar2 = new jit(obj2, continuation, (byte) 6);
                jitVar2.i = obj;
                return jitVar2;
            case 7:
                return new jit((b1u) this.i, (uhl) obj2, continuation, (byte) 7);
            case 8:
                jit jitVar3 = new jit(obj2, continuation, (byte) 8);
                jitVar3.i = obj;
                return jitVar3;
            case 9:
                jit jitVar4 = new jit(obj2, continuation, (byte) 9);
                jitVar4.i = obj;
                return jitVar4;
            case 10:
                return new jit((hys) this.i, (List) obj2, continuation, (byte) 10);
            case 11:
                jit jitVar5 = new jit(continuation, obj2, (byte) 11);
                jitVar5.i = obj;
                return jitVar5;
            case 12:
                jit jitVar6 = new jit(obj2, continuation, (byte) 12);
                jitVar6.i = obj;
                return jitVar6;
            case 13:
                jit jitVar7 = new jit((SavedAreasFragment) obj2, continuation, HttpConstants.CR);
                jitVar7.i = obj;
                return jitVar7;
            case 14:
                jit jitVar8 = new jit(obj2, continuation, (byte) 14);
                jitVar8.i = obj;
                return jitVar8;
            case 15:
                jit jitVar9 = new jit(obj2, continuation, (byte) 15);
                jitVar9.i = obj;
                return jitVar9;
            case 16:
                jit jitVar10 = new jit(obj2, continuation, (byte) 16);
                jitVar10.i = obj;
                return jitVar10;
            case 17:
                return new jit((zjo) this.i, (fqw) obj2, continuation, (byte) 17);
            case 18:
                jit jitVar11 = new jit(continuation, obj2, (byte) 18);
                jitVar11.i = obj;
                return jitVar11;
            case 19:
                jit jitVar12 = new jit(continuation, obj2, (byte) 19);
                jitVar12.i = obj;
                return jitVar12;
            case 20:
                jit jitVar13 = new jit(obj2, continuation, (byte) 20);
                jitVar13.i = obj;
                return jitVar13;
            case 21:
                return new jit((f7w) this.i, (s6w) obj2, continuation, (byte) 21);
            case 22:
                return new jit((aaw) this.i, (String) obj2, continuation, (byte) 22);
            case 23:
                return new jit((SingleCommunityFeedPostFragment) this.i, (List) obj2, continuation, (byte) 23);
            case 24:
                return new jit((SingleCommunityFeedPostFragment) this.i, (p0p) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                jit jitVar14 = new jit(continuation, obj2, (byte) 25);
                jitVar14.i = obj;
                return jitVar14;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                jit jitVar15 = new jit(obj2, continuation, (byte) 26);
                jitVar15.i = obj;
                return jitVar15;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                jit jitVar16 = new jit(continuation, obj2, (byte) 27);
                jitVar16.i = obj;
                return jitVar16;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                jit jitVar17 = new jit(obj2, continuation, (byte) 28);
                jitVar17.i = obj;
                return jitVar17;
            default:
                jit jitVar18 = new jit(obj2, continuation, (byte) 29);
                jitVar18.i = obj;
                return jitVar18;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((jit) create((vlt) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((jit) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((jit) create((eyt) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((jit) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((jit) create((hiu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((jit) create((sku) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((jit) create((enu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((jit) create((nnu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((jit) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((jit) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((jit) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((jit) create((jyk) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((jit) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((jit) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((jit) create((umw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((jit) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((jit) create((n0x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((jit) create((f3x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x046d  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws IOException {
        Object value;
        Object l0dVar;
        Object value2;
        Object value3;
        q0e q0eVar;
        Object obj2;
        Object obj3;
        ubd ubdVar;
        dew dewVarE0;
        Object value4;
        Object value5;
        Object value6;
        r0x r0xVar;
        byte b = this.h;
        Object obj4 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!((wbq) this.i).e) {
                    ((Function1) obj4).invoke(g7q.a);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((ReviewFlowConfig) this.i).e) {
                    ((nrt) obj4).F6(dft.a);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uhl uhlVar = (uhl) obj4;
                ((nrt) this.i).G6(new ikt(((wbq) uhlVar.getValue()).b, ((wbq) uhlVar.getValue()).f, ((wbq) uhlVar.getValue()).d));
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((tmt) this.i).v = !((s0o) obj4).isConnected();
                return Unit.a;
            case 4:
                vlt vltVar = (vlt) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (vltVar instanceof qlt) {
                    ((m1i) obj4).c.e();
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e000 e000Var = (e000) this.i;
                Boolean bool = (Boolean) ((w5x) obj4).getValue();
                bool.booleanValue();
                e000Var.b.setValue(bool);
                return Unit.a;
            case 6:
                Pair pair = (Pair) this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list = (List) pair.b;
                ist istVar = (ist) obj4;
                e6x e6xVar = istVar.i;
                do {
                    value = e6xVar.getValue();
                    n0d n0dVar = (n0d) value;
                    n0dVar.getClass();
                    list.getClass();
                    ArrayList arrayListJ = fv5.j(list);
                    if (n0dVar instanceof m0d) {
                        l0dVar = new m0d(((m0d) n0dVar).b, arrayListJ);
                    } else if (n0dVar instanceof k0d) {
                        l0dVar = new k0d(arrayListJ);
                    } else {
                        if (!(n0dVar instanceof l0d)) {
                            k530.a();
                            return null;
                        }
                        l0dVar = new l0d(arrayListJ);
                    }
                } while (!e6xVar.k(value, l0dVar));
                e6x e6xVar2 = istVar.l;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, new jst(istVar.c, s9j.K(list), s9j.N(list), s9j.Q(list), (String) ((g1s) istVar.d.d).b.getValue())));
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((uhl) obj4).setValue(((b1u) this.i).c());
                return Unit.a;
            case 8:
                eyt eytVar = (eyt) this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (eytVar instanceof dyt) {
                    uy2 uy2Var = (uy2) ((o38) obj4).d;
                    dyt dytVar = (dyt) eytVar;
                    byt bytVar = dytVar.a;
                    b3n b3nVar = dytVar.b;
                    bytVar.getClass();
                    b3nVar.getClass();
                    if (bytVar != ((byt) uy2Var.f)) {
                        uy2Var.f = bytVar;
                        uy2Var.a = 0;
                    }
                    List list2 = b3nVar.c;
                    int size = list2.size();
                    int i = uy2Var.a;
                    if (size > i) {
                        List listQ = CollectionsKt.Q(i, list2);
                        uy2Var.a = list2.size();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : listQ) {
                            if (!StringsKt.T((String) obj5)) {
                                arrayList.add(obj5);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(dpy.f((String) it.next()));
                        }
                        if (!arrayList2.isEmpty()) {
                            e6x e6xVar3 = (e6x) uy2Var.b;
                            do {
                                value3 = e6xVar3.getValue();
                            } while (!e6xVar3.k(value3, CollectionsKt.s0((List) value3, arrayList2)));
                        }
                    }
                }
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                CoroutineContext.Element element = ((to6) this.i).getCoroutineContext().get(e.m1);
                element.getClass();
                e eVar = (e) element;
                ge5 ge5VarD = cn3.d();
                Continuation continuation = null;
                ln1.e0(z0f.b, eVar, yo6.UNDISPATCHED, new gmq((Object) ge5VarD, false, obj4, continuation, (byte) 23));
                while (!ge5VarD.isCompleted()) {
                    try {
                        return gn1.U(eVar, new egt(ge5VarD, continuation, (byte) 6));
                    } catch (InterruptedException unused) {
                    }
                }
                return ge5VarD.G();
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hys hysVar = (hys) this.i;
                xhu xhuVar = (xhu) hysVar.c;
                List<hpc> list3 = (List) obj4;
                ArrayList arrayList3 = new ArrayList();
                try {
                    try {
                        ((v78) xhuVar).e.a();
                        for (hpc hpcVar : list3) {
                            pd00 pd00Var = new pd00(hpcVar.a, hpcVar.b, hpcVar.getCreatedAt(), hpcVar.d);
                            hys.A(xhuVar, pd00Var);
                            arrayList3.add(pd00Var);
                        }
                        ((v78) xhuVar).e.w();
                        q0eVar = ((v78) xhuVar).e;
                        obj2 = arrayList3;
                    } catch (Exception e) {
                        tfj.k(((ofy) hysVar.e).a(), "SavePhotosToLocalDbUseCase", "Problem storing trail photos", e, null, null, 24);
                        y9a y9aVar = y9a.b;
                        q0eVar = ((v78) xhuVar).e;
                        obj2 = y9aVar;
                    }
                    q0eVar.f();
                    return obj2;
                } catch (Throwable th) {
                    ((v78) xhuVar).e.f();
                    throw th;
                }
            case 11:
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = (SaveToListBottomSheetFragment) obj4;
                v2y v2yVar = saveToListBottomSheetFragment.u;
                Object obj6 = this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uiu uiuVar = (uiu) obj6;
                if (uiuVar != null) {
                    if (uiuVar instanceof qiu) {
                        qs6 qs6Var = saveToListBottomSheetFragment.A;
                        if (qs6Var == null) {
                            Intrinsics.l("createListActivityLauncher");
                            throw null;
                        }
                        Context contextRequireContext = saveToListBottomSheetFragment.requireContext();
                        contextRequireContext.getClass();
                        ck0 ck0Var = ck0.SavedItemFlow;
                        ck0Var.getClass();
                        ek ekVar = qs6Var.c;
                        if (ekVar == null) {
                            Intrinsics.l("activityLauncher");
                            throw null;
                        }
                        int i2 = CreateListActivity.q;
                        ListLeaveArguments.DeleteList deleteList = ListLeaveArguments.DeleteList.b;
                        ekVar.a(cv5.f(contextRequireContext, null, rt6.b, fu6.None, ck0Var, ListLeaveArguments.DeleteList.b), null);
                    } else if (uiuVar instanceof tiu) {
                        saveToListBottomSheetFragment.T();
                    } else if (uiuVar instanceof piu) {
                        SaveToListItem saveToListItem = (SaveToListItem) v2yVar.getValue();
                        if (saveToListItem != null && saveToListItem.c == x120.Trail) {
                            ys00 ys00Var = saveToListBottomSheetFragment.y;
                            if (ys00Var == null) {
                                Intrinsics.l("triggerSmartDownloadIfEligibleUseCase");
                                throw null;
                            }
                            long j = saveToListItem.b;
                            q qVarRequireActivity = saveToListBottomSheetFragment.requireActivity();
                            qVarRequireActivity.getClass();
                            q qVarRequireActivity2 = saveToListBottomSheetFragment.requireActivity();
                            qVarRequireActivity2.getClass();
                            ys00Var.a(j, qVarRequireActivity, qVarRequireActivity2, new olw(mnw.SavedTrail));
                        }
                        SaveToListItem saveToListItem2 = (SaveToListItem) v2yVar.getValue();
                        if (saveToListItem2 != null) {
                            iu iuVar = saveToListBottomSheetFragment.v;
                            if (iuVar == null) {
                                Intrinsics.l("toastDelegate");
                                throw null;
                            }
                            iuVar.j(saveToListItem2, ((piu) uiuVar).a);
                        }
                    } else if (uiuVar instanceof siu) {
                        SaveToListItem saveToListItem3 = (SaveToListItem) v2yVar.getValue();
                        if (saveToListItem3 != null) {
                            iu iuVar2 = saveToListBottomSheetFragment.v;
                            if (iuVar2 == null) {
                                Intrinsics.l("toastDelegate");
                                throw null;
                            }
                            iuVar2.k(saveToListItem3, ((siu) uiuVar).a);
                        }
                    } else if (uiuVar instanceof riu) {
                        xcj xcjVar = saveToListBottomSheetFragment.x;
                        if (xcjVar == null) {
                            Intrinsics.l("logCollabListModalAnalytics");
                            throw null;
                        }
                        riu riuVar = (riu) uiuVar;
                        long j2 = riuVar.a;
                        f6l f6lVar = f6l.AddingNonPublicContentToListModal;
                        f6lVar.getClass();
                        xcjVar.a.b(new su4((String) null, String.valueOf(j2), f6lVar.getModalType(), (Boolean) null, 25));
                        xh xhVar = saveToListBottomSheetFragment.z;
                        if (xhVar == null) {
                            Intrinsics.l("listItemIncompatiblePrivacyLevelDialogConnection");
                            throw null;
                        }
                        xhVar.I(new ListItemIncompatiblePrivacyLevelDialog.ParceledListInfo(j2, riuVar.b));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 12:
                hiu hiuVar = (hiu) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfg tfgVar = hiuVar.b;
                h020 h020Var = (h020) obj4;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, tfgVar));
                for (h020 h020Var2 : tfgVar.b) {
                    if (j220.b(h020Var2.b, h020Var.b)) {
                        h020Var2 = h020Var;
                    }
                    arrayList4.add(h020Var2);
                }
                return new hiu(hiuVar.a, isg.c0(arrayList4), hiuVar.c);
            case 13:
                SavedAreasFragment savedAreasFragment = (SavedAreasFragment) obj4;
                sku skuVar = (sku) this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (skuVar instanceof pku) {
                    gku gkuVar = savedAreasFragment.c;
                    if (gkuVar == null) {
                        Intrinsics.l("savedAreasNavigation");
                        throw null;
                    }
                    long j3 = ((pku) skuVar).a;
                    SavedActivity savedActivity = ((hku) gkuVar).a;
                    int i3 = AreaTrailListActivity.A;
                    savedActivity.startActivity(b0f.D(j3, savedActivity));
                } else if (Intrinsics.f(skuVar, qku.a)) {
                    gku gkuVar2 = savedAreasFragment.c;
                    if (gkuVar2 == null) {
                        Intrinsics.l("savedAreasNavigation");
                        throw null;
                    }
                    SavedActivity savedActivity2 = ((hku) gkuVar2).a;
                    int i4 = HomepageActivity.O1;
                    Intent intent = new Intent(savedActivity2, (Class<?>) HomepageActivity.class);
                    intent.putExtra("ExploreLandingMapKey", true);
                    intent.putExtra("RequestedSheetStateKey", f7w.Hidden);
                    intent.putExtra("TOOLTIP_ID", (String) null);
                    intent.setFlags(268468224);
                    intent.putExtra("StartInDownloadAreaModeKey", true);
                    savedActivity2.startActivity(intent);
                } else {
                    if (!Intrinsics.f(skuVar, rku.a)) {
                        k530.a();
                        return null;
                    }
                    gku gkuVar3 = savedAreasFragment.c;
                    if (gkuVar3 == null) {
                        Intrinsics.l("savedAreasNavigation");
                        throw null;
                    }
                    hku hkuVar = (hku) gkuVar3;
                    ((car) hkuVar.b).c(hkuVar.a, UpsellTrigger.Feature.Paywall.AreasSavedNullStateCta, null);
                }
                return Unit.a;
            case 14:
                SavedParksFragment savedParksFragment = (SavedParksFragment) obj4;
                enu enuVar = (enu) this.i;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (enuVar != null) {
                    if (enuVar instanceof bnu) {
                        qmu qmuVar = savedParksFragment.d;
                        if (qmuVar == null) {
                            Intrinsics.l("savedParksNavigation");
                            throw null;
                        }
                        long j4 = ((bnu) enuVar).a;
                        SavedActivity savedActivity3 = ((rmu) qmuVar).a;
                        int i5 = ParkDetailsActivity.A;
                        savedActivity3.startActivity(x2j.b0(j4, savedActivity3));
                    } else if (enuVar instanceof cnu) {
                        qmu qmuVar2 = savedParksFragment.d;
                        if (qmuVar2 == null) {
                            Intrinsics.l("savedParksNavigation");
                            throw null;
                        }
                        rmu rmuVar = (rmu) qmuVar2;
                        ((car) rmuVar.b).c(rmuVar.a, UpsellTrigger.Feature.Paywall.ParksSavedNullStateCta, null);
                    } else if (enuVar instanceof dnu) {
                        if (savedParksFragment.getParentFragmentManager().F("SavedParkSortFragment") == null) {
                            y parentFragmentManager = savedParksFragment.getParentFragmentManager();
                            a aVarD = rr4.d(parentFragmentManager, parentFragmentManager);
                            aVarD.j(0, new SavedParksSortFragment(), "SavedParkSortFragment", 1);
                            aVarD.g();
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 15:
                nnu nnuVar = (nnu) this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar4 = ((SavedParksSortFragment) obj4).u;
                umu umuVar = nnuVar.b;
                e6xVar4.getClass();
                e6xVar4.m(null, umuVar);
                return Unit.a;
            case 16:
                Pair pair2 = (Pair) this.i;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cw8 cw8Var = (cw8) pair2.b;
                bw8 bw8Var = (bw8) pair2.c;
                yuu yuuVar = (yuu) obj4;
                ofy ofyVar = yuuVar.f;
                SnapshotStateList snapshotStateList = yuuVar.a;
                ArrayList arrayListZ = lwi.Z(snapshotStateList);
                if (arrayListZ.size() > 1) {
                    tfj.h(ofyVar.a(), "ArFinder-SceneNodeManipulator", "More than 1 terrain node found", null, null, null, 28);
                }
                rgy rgyVar = (rgy) CollectionsKt.firstOrNull(arrayListZ);
                if (rgyVar == null) {
                    t6l t6lVar = yuuVar.c;
                    File file = cw8Var.a;
                    String str = cw8Var.c;
                    t6lVar.getClass();
                    ByteBuffer byteBufferC = oie.C(file);
                    byteBufferC.getClass();
                    FilamentAsset filamentAssetCreateAsset = t6lVar.c.createAsset(byteBufferC);
                    filamentAssetCreateAsset.getClass();
                    t6lVar.e.add(filamentAssetCreateAsset);
                    ResourceLoader resourceLoader = t6lVar.d;
                    for (String str2 : filamentAssetCreateAsset.getResourceUris()) {
                        str2.getClass();
                        ByteBuffer byteBufferC2 = oie.C(new File(file.getParent(), str2));
                        if (byteBufferC2 != null) {
                            resourceLoader.addResourceData(str2, byteBufferC2);
                        }
                    }
                    resourceLoader.loadResources(filamentAssetCreateAsset);
                    FilamentInstance filamentAsset = filamentAssetCreateAsset.getInstance();
                    filamentAsset.getClass();
                    rgyVar = new rgy(filamentAsset);
                    snapshotStateList.add(rgyVar);
                    tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "Created terrain node: ".concat(str), null, 12);
                }
                if (bw8Var != null) {
                    ubd ubdVar2 = new ubd((float) bw8Var.a, 0.0f, (float) bw8Var.b);
                    if (rgyVar.i().equals(ubdVar2)) {
                        obj3 = null;
                    } else {
                        l4n l4nVar = rgyVar.h;
                        if (l4nVar != null) {
                            vbd vbdVarA = l3j.I(l4nVar.j()).a(new vbd(ubdVar2, 1.0f));
                            ubdVar = new ubd(vbdVarA.a, vbdVarA.b, vbdVarA.c);
                        } else {
                            ubdVar = ubdVar2;
                        }
                        rgyVar.z(x2j.A(ubdVar, rgyVar.d(), rgyVar.f()));
                        obj3 = null;
                        tfj.i(ofyVar.a(), "ArFinder-SceneNodeManipulator", "updated terrain node position: " + ubdVar2, null, 12);
                    }
                } else {
                    obj3 = null;
                }
                e6x e6xVar5 = yuuVar.h;
                Boolean bool2 = Boolean.TRUE;
                e6xVar5.getClass();
                e6xVar5.m(obj3, bool2);
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zjo zjoVar = (zjo) this.i;
                if (zjoVar.e) {
                    ((fqw) obj4).h(zjoVar.d / zjoVar.c.b.size());
                }
                return Unit.a;
            case 18:
                Object obj7 = this.i;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj7).a((SelfReviewsFragment) obj4);
                return Unit.a;
            case 19:
                Object obj8 = this.i;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                sxk sxkVar = (sxk) obj8;
                ShareMemoriesFragment shareMemoriesFragment = (ShareMemoriesFragment) obj4;
                y.a("ShareMemoriesFragment", "onUiEvent(" + sxkVar + ")");
                if (sxkVar != null) {
                    if (sxkVar instanceof pxk) {
                        shareMemoriesFragment.requireActivity().finish();
                    } else if (sxkVar instanceof rxk) {
                        shareMemoriesFragment.T().G.l(null);
                        baw bawVar = shareMemoriesFragment.d;
                        if (bawVar == null) {
                            Intrinsics.l("showUpsellUseCase");
                            throw null;
                        }
                        q qVarRequireActivity3 = shareMemoriesFragment.requireActivity();
                        qVarRequireActivity3.getClass();
                        ((car) bawVar).c(qVarRequireActivity3, UpsellTrigger.Feature.Paywall.ShareElevationAssetUnlockCta, null);
                    } else if (sxkVar instanceof qxk) {
                        shareMemoriesFragment.T().G.l(null);
                        f2w f2wVar = shareMemoriesFragment.c;
                        if (f2wVar == null) {
                            Intrinsics.l("shareRepository");
                            throw null;
                        }
                        qxk qxkVar = (qxk) sxkVar;
                        m3w m3wVarT = f2wVar.t(qxkVar.c);
                        q activity = shareMemoriesFragment.getActivity();
                        if (activity != null) {
                            Uri uri = qxkVar.a;
                            hi6 hi6Var = qxkVar.b;
                            String str3 = qxkVar.d;
                            uri.getClass();
                            hi6Var.getClass();
                            m3wVarT.f(uri, hi6Var, activity, str3);
                        }
                    } else if (sxkVar instanceof oxk) {
                        shareMemoriesFragment.T().G.l(null);
                        ClipboardManager clipboardManager = (ClipboardManager) shareMemoriesFragment.requireContext().getSystemService(ClipboardManager.class);
                        if (clipboardManager != null) {
                            ContentResolver contentResolver = shareMemoriesFragment.requireContext().getContentResolver();
                            Uri uri2 = Uri.parse(null);
                            uri2.getClass();
                            clipboardManager.setPrimaryClip(ClipData.newUri(contentResolver, null, uri2));
                        }
                    } else if (sxkVar instanceof nxk) {
                        shareMemoriesFragment.T().G.l(null);
                        Context contextRequireContext2 = shareMemoriesFragment.requireContext();
                        contextRequireContext2.getClass();
                        nxk nxkVar = (nxk) sxkVar;
                        Object objC = tb20.C(contextRequireContext2, nxkVar.a, nxkVar.b);
                        ect ectVar = gct.c;
                        if (!(objC instanceof fct)) {
                            e6x e6xVar6 = shareMemoriesFragment.T().B;
                            qwy qwyVar = new qwy(new bpy(R.string.share_copied_to_clipboard), null);
                            e6xVar6.getClass();
                            e6xVar6.m(null, qwyVar);
                        }
                        Throwable thB = gct.b(objC);
                        if (thB != null) {
                            p1w p1wVarT = shareMemoriesFragment.T();
                            y.b("ShareMemoriesViewModel", "Error copying share asset to clipboard", thB);
                            e6x e6xVar7 = p1wVarT.z;
                            Boolean bool3 = Boolean.TRUE;
                            e6xVar7.getClass();
                            e6xVar7.m(null, bool3);
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 20:
                jyk jykVar = (jyk) this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((p1w) obj4).J6(new xxk(jykVar));
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                f7w f7wVar = (f7w) this.i;
                if (f7wVar != null) {
                    ((s6w) obj4).a(f7wVar);
                }
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Toast.makeText(((aaw) this.i).a, (String) obj4, 0).show();
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = (SingleCommunityFeedPostFragment) this.i;
                usu usuVar = SingleCommunityFeedPostFragment.D;
                jew jewVarB0 = singleCommunityFeedPostFragment.b0();
                List list4 = (List) obj4;
                list4.getClass();
                jewVarB0.e.k(list4, true);
                if (!singleCommunityFeedPostFragment.C && (dewVarE0 = singleCommunityFeedPostFragment.e0()) != null) {
                    jew jewVarB1 = singleCommunityFeedPostFragment.b0();
                    wyu wyuVarA = dewVarE0.a();
                    wyuVarA.getClass();
                    jewVarB1.c = wyuVarA;
                }
                singleCommunityFeedPostFragment.C = true;
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment2 = (SingleCommunityFeedPostFragment) this.i;
                usu usuVar2 = SingleCommunityFeedPostFragment.D;
                jew jewVarB2 = singleCommunityFeedPostFragment2.b0();
                p0p p0pVar = (p0p) obj4;
                p0pVar.getClass();
                oyo oyoVar = jewVarB2.d;
                oyoVar.getClass();
                oyoVar.g.z(p0pVar);
                jewVarB2.a(jewVarB2.c);
                jewVarB2.c = syu.INSTANCE;
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object obj9 = this.i;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                j95 j95Var = (j95) obj9;
                SingleCommunityFeedPostFragment singleCommunityFeedPostFragment3 = (SingleCommunityFeedPostFragment) obj4;
                v2y v2yVar2 = singleCommunityFeedPostFragment3.z;
                usu usuVar3 = SingleCommunityFeedPostFragment.D;
                if (j95Var == j95.Loading) {
                    TextInputEditText textInputEditText = singleCommunityFeedPostFragment3.c0().u;
                    textInputEditText.getClass();
                    c8j.f0(textInputEditText, false);
                    singleCommunityFeedPostFragment3.c0().v.setEndIconDrawable((ylj) v2yVar2.getValue());
                    ((ylj) v2yVar2.getValue()).start();
                } else {
                    ((ylj) v2yVar2.getValue()).stop();
                    TextInputEditText textInputEditText2 = singleCommunityFeedPostFragment3.c0().u;
                    textInputEditText2.getClass();
                    c8j.f0(textInputEditText2, true);
                    Context context = singleCommunityFeedPostFragment3.getContext();
                    if (context != null) {
                        Integer iconId = j95Var.getIconId();
                        singleCommunityFeedPostFragment3.c0().v.setEndIconDrawable(iconId != null ? context.getDrawable(iconId.intValue()) : null);
                    }
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                umw umwVar = (umw) this.i;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar8 = ((tmw) obj4).l;
                do {
                    value4 = e6xVar8.getValue();
                } while (!e6xVar8.k(value4, umwVar));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                StampBookActivity stampBookActivity = (StampBookActivity) obj4;
                Object obj10 = this.i;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v0x v0xVar = (v0x) obj10;
                if (v0xVar != null) {
                    if (v0xVar instanceof t0x) {
                        int i6 = ShareActivity.I;
                        Intent intent2 = new Intent(stampBookActivity, (Class<?>) ShareActivity.class);
                        intent2.putExtra("STAMP_BOOK_SHAREABLE_ASSET", true);
                        stampBookActivity.startActivity(intent2);
                    } else if (v0xVar instanceof u0x) {
                        int i7 = ShareActivity.I;
                        long j5 = ((u0x) v0xVar).a;
                        Intent intent3 = new Intent(stampBookActivity, (Class<?>) ShareActivity.class);
                        intent3.putExtra("STAMP_BOOK_SHAREABLE_ASSET", true);
                        intent3.putExtra("STAMP_BOOK_SHAREABLE_ASSET_PARK_ID", j5);
                        stampBookActivity.startActivity(intent3);
                    } else if (v0xVar instanceof s0x) {
                        int i8 = ParkActivity.L;
                        stampBookActivity.startActivity(com.alltrails.alltrails.ui.parks.a.a(stampBookActivity, ((s0x) v0xVar).a, null, null, 12));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                e6x e6xVar9 = ((y0x) obj4).e;
                n0x n0xVar = (n0x) this.i;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (n0xVar != null) {
                    if (n0xVar instanceof m0x) {
                        do {
                            value6 = e6xVar9.getValue();
                            r0xVar = (r0x) value6;
                        } while (!e6xVar9.k(value6, r0xVar instanceof q0x ? q0x.a((q0x) r0xVar, ((m0x) n0xVar).a, false, null, false, 14) : new q0x(((m0x) n0xVar).a, false, uyb.h, false)));
                    } else if (n0xVar instanceof l0x) {
                        do {
                            value5 = e6xVar9.getValue();
                        } while (!e6xVar9.k(value5, p0x.a));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                f3x f3xVar = (f3x) this.i;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj.i(((j3x) obj4).a.a(), "StartAreaTileDownloadUseCase", f3xVar.toString(), null, 12);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jit(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jit(Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
