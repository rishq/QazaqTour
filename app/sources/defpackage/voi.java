package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.content.FileProvider;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareFragment;
import com.alltrails.alltrails.worker.exception.MapNotAvailableException;
import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import com.alltrails.model.rpc.response.SyncStatusResponse;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class voi implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ voi(hym hymVar, w4g w4gVar, String str, String str2) {
        this.b = (byte) 15;
        this.e = w4gVar;
        this.d = str;
        this.c = str2;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [tnt] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Intent[]] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    private final Object a(Object obj) {
        Object next;
        Intent intent;
        Object next2;
        ?? tntVar;
        RecordingShareFragment recordingShareFragment = (RecordingShareFragment) this.e;
        String str = (String) this.d;
        ubx ubxVar = (ubx) this.c;
        Pair pair = (Pair) obj;
        Object obj2 = pair.b;
        obj2.getClass();
        w3w w3wVar = (w3w) obj2;
        Object obj3 = pair.c;
        obj3.getClass();
        File file = (File) obj3;
        String strO = d6e.o(w3wVar.getDisplayText(), ServerSentEventKt.SPACE, w3wVar.getPageUrl());
        ?? B = 0;
        B = 0;
        B = 0;
        if (!str.equals("copy_link")) {
            if (str.equals("native")) {
                lie lieVar = (lie) recordingShareFragment.r.getValue();
                Uri uriC = FileProvider.c(recordingShareFragment.requireContext(), "com.alltrails.alltrails.provider", file);
                uriC.getClass();
                String str2 = (String) recordingShareFragment.c0().g.d();
                if (str2 == null) {
                    str2 = "";
                }
                B = lieVar.b(uriC, strO, str2);
            } else {
                Uri uriC2 = FileProvider.c(recordingShareFragment.requireContext(), "com.alltrails.alltrails.provider", file);
                uriC2.getClass();
                if (str.equals("sms")) {
                    recordingShareFragment.c0().h.k(Boolean.TRUE);
                }
                String pageUrl = w3wVar.getPageUrl();
                pageUrl.getClass();
                Iterator it = ubxVar.a().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((u0r) next).a.equals(str));
                u0r u0rVar = (u0r) next;
                if (u0rVar == null) {
                    intent = null;
                } else if (u0rVar instanceof t0r) {
                    intent = (Intent) ((t0r) u0rVar).d.invoke(strO);
                } else {
                    if (!(u0rVar instanceof s0r)) {
                        k530.a();
                        return null;
                    }
                    intent = (Intent) ((s0r) u0rVar).d.invoke(uriC2, pageUrl, strO);
                }
                Iterator it2 = ubxVar.a().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!((u0r) next2).a.equals(str));
                u0r u0rVar2 = (u0r) next2;
                if (u0rVar2 != null) {
                    s0r s0rVar = u0rVar2 instanceof s0r ? (s0r) u0rVar2 : null;
                    if (s0rVar != null) {
                        s0rVar.e.invoke(uriC2);
                    }
                }
                tntVar = new tnt(intent, (Intent[]) B, 4);
            }
            if (tntVar != 0) {
                q qVarRequireActivity = recordingShareFragment.requireActivity();
                qVarRequireActivity.getClass();
                int i = 0;
                Class<RecordingShareFragment> cls = RecordingShareFragment.class;
                d0f.V0(qVarRequireActivity, recordingShareFragment.requireContext().getString(R.string.share_via), null, null, tntVar, new sfs(1, recordingShareFragment, cls, "onShareChannelSelected", "onShareChannelSelected(Landroid/content/ComponentName;)V", i, (byte) 2), new pbs(0, recordingShareFragment, cls, "onShareCanceled", "onShareCanceled()V", i, (byte) 4), 12);
            }
            return Unit.a;
        }
        Context context = recordingShareFragment.getContext();
        if (context != null) {
            String string = context.getString(R.string.share_recording_title);
            string.getClass();
            Object objD = tb20.D(context, strO, string);
            Throwable thB = gct.b(objD);
            if (thB == null) {
                Toast.makeText(context, context.getString(R.string.copied), 0).show();
            } else {
                y.b("RecordingShareFragment", "Error copying text to clipboard", thB);
            }
        }
        tntVar = B;
        if (tntVar != 0) {
            q qVarRequireActivity2 = recordingShareFragment.requireActivity();
            qVarRequireActivity2.getClass();
            int i2 = 0;
            Class<RecordingShareFragment> cls2 = RecordingShareFragment.class;
            d0f.V0(qVarRequireActivity2, recordingShareFragment.requireContext().getString(R.string.share_via), null, null, tntVar, new sfs(1, recordingShareFragment, cls2, "onShareChannelSelected", "onShareChannelSelected(Landroid/content/ComponentName;)V", i2, (byte) 2), new pbs(0, recordingShareFragment, cls2, "onShareCanceled", "onShareCanceled()V", i2, (byte) 4), 12);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:261:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:262:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:265:0x09e0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v12, types: [uhl, w5x] */
    /* JADX WARN: Type inference failed for: r15v3, types: [ihn] */
    /* JADX WARN: Type inference failed for: r22v3, types: [hta] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.ArrayList, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        r020 r020Var;
        long id;
        SyncStatusResponse syncStatusResponse;
        ImageView imageView;
        zd5 zd5Var;
        byte b = this.b;
        byte b2 = HttpConstants.CR;
        byte b3 = 12;
        byte b4 = 2;
        Object cjqVar = null;
        final byte b5 = 0;
        int i = 0;
        i = 0;
        int i2 = 0;
        final byte b6 = 1;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ?? r2 = (ArrayList) obj4;
                fy10 fy10Var = (fy10) obj3;
                jpi jpiVar = (jpi) obj2;
                r020 r020Var2 = (r020) obj;
                for (Object obj5 : r2) {
                    if (Intrinsics.f(((r020) obj5).getRemoteId(), r020Var2.getRemoteId())) {
                        cjqVar = obj5;
                        r020Var = (r020) cjqVar;
                        r020Var2.getClass();
                        if (r020Var != null) {
                            id = r020Var.getId();
                        } else {
                            id = 0;
                        }
                        fy10Var.getClass();
                        r020 r020VarCopy = r020Var2.copy((1791 & 1) != 0 ? r020Var2.id : id, (1791 & 2) != 0 ? r020Var2.remoteId : null, (1791 & 4) != 0 ? r020Var2.listLocalId : fy10Var.getLocalId(), (1791 & 8) != 0 ? r020Var2.type : null, (1791 & 16) != 0 ? r020Var2.itemRemoteId : null, (1791 & 32) != 0 ? r020Var2.itemLocalId : null, (1791 & 64) != 0 ? r020Var2.sortOrder : 0L, (1791 & 128) != 0 ? r020Var2.markedForSync : false, (1791 & 256) != 0 ? r020Var2.markedForDeletion : false, (1791 & 512) != 0 ? r020Var2.createdAt : null, (1791 & 1024) != 0 ? r020Var2.updatedAt : null);
                        if (r020Var != null) {
                            r2.remove(r020Var);
                        }
                        r020VarCopy.getClass();
                        new vf3(new qoi(jpiVar, r020VarCopy, b5), b4).b(szr.w("ListWorker"));
                        return Unit.a;
                    }
                }
                r020Var = (r020) cjqVar;
                r020Var2.getClass();
                if (r020Var != null) {
                    id = r020Var.getId();
                } else {
                    id = 0;
                }
                fy10Var.getClass();
                r020 r020VarCopy2 = r020Var2.copy((1791 & 1) != 0 ? r020Var2.id : id, (1791 & 2) != 0 ? r020Var2.remoteId : null, (1791 & 4) != 0 ? r020Var2.listLocalId : fy10Var.getLocalId(), (1791 & 8) != 0 ? r020Var2.type : null, (1791 & 16) != 0 ? r020Var2.itemRemoteId : null, (1791 & 32) != 0 ? r020Var2.itemLocalId : null, (1791 & 64) != 0 ? r020Var2.sortOrder : 0L, (1791 & 128) != 0 ? r020Var2.markedForSync : false, (1791 & 256) != 0 ? r020Var2.markedForDeletion : false, (1791 & 512) != 0 ? r020Var2.createdAt : null, (1791 & 1024) != 0 ? r020Var2.updatedAt : null);
                if (r020Var != null) {
                    r2.remove(r020Var);
                }
                r020VarCopy2.getClass();
                new vf3(new qoi(jpiVar, r020VarCopy2, b5), b4).b(szr.w("ListWorker"));
                return Unit.a;
            case 1:
                List list = (List) obj;
                list.getClass();
                ((hvp) obj4).e("items retrieved");
                return ((jpi) obj2).a0((fy10) obj3, list, false, false);
            case 2:
                jpi jpiVar2 = (jpi) obj2;
                hvp hvpVar = (hvp) obj4;
                ?? r15 = (ihn) obj3;
                ArrayList arrayList = new ArrayList();
                for (fy10 fy10Var2 : (List) obj) {
                    h220 h220VarA0 = jpiVar2.a0(fy10Var2, ((a120) jpiVar2.s.d.U()).c(fy10Var2.getLocalId()), true, false);
                    h220VarA0.a.getItemCountBreakdown().putAll(i220.b(h220VarA0));
                    arrayList.add(h220VarA0);
                }
                hvpVar.e("List items retrieved");
                r15.c(arrayList);
                r15.a();
                hvpVar.b("");
                return Unit.a;
            case 3:
                xh xhVar = (xh) obj4;
                xh xhVar2 = (xh) obj3;
                q qVar = (q) obj2;
                zs00 zs00Var = (zs00) obj;
                zs00Var.getClass();
                c810 c810Var = zs00Var.b;
                b5 = c810Var instanceof z710 ? (byte) 0 : c810Var instanceof b810 ? (byte) 1 : c810Var instanceof jcp ? (byte) 2 : (byte) -2;
                if (b5 == 0) {
                    xhVar.I((z710) c810Var);
                } else if (b5 == 1) {
                    xhVar2.I((b810) c810Var);
                } else {
                    if (b5 != 2) {
                        k530.a();
                        return null;
                    }
                    ((jcp) c810Var).a().b0(qVar.getSupportFragmentManager(), "ParkDownloadStartedUiAlertSnackbarFragment");
                }
                return Unit.a;
            case 4:
                final ock ockVar = (ock) obj4;
                ihn ihnVar = (ihn) obj3;
                SyncStatusResponse syncStatusResponse2 = (SyncStatusResponse) obj2;
                final lvw lvwVar = (lvw) obj;
                try {
                    if (syncStatusResponse2 != SyncStatusResponse.NONE) {
                        String str = pck.a;
                        final hvp hvpVar2 = new hvp(str, "handleSyncStatusResponse");
                        ockVar.t = true;
                        if (syncStatusResponse2.getDeletedIds() != null) {
                            int size = syncStatusResponse2.getDeletedIds().size();
                            lvwVar.getClass();
                            tfj.b(lvwVar.d, str, "handleSyncStatusResponse - " + size + " to delete", null, 12);
                            Iterator<Long> it = syncStatusResponse2.getDeletedIds().iterator();
                            while (it.hasNext()) {
                                long jLongValue = it.next().longValue();
                                try {
                                    syncStatusResponse = syncStatusResponse2;
                                    try {
                                        long jN = ockVar.n.N(jLongValue);
                                        if (jN != 0) {
                                            ockVar.D(lvwVar, jN);
                                        }
                                        i2++;
                                    } catch (Exception unused) {
                                        tfj.k(lvwVar.d, pck.a, "Error processing deleted map Id " + jLongValue, null, null, null, 28);
                                    }
                                } catch (Exception unused2) {
                                    syncStatusResponse = syncStatusResponse2;
                                }
                                syncStatusResponse2 = syncStatusResponse;
                            }
                        }
                        SyncStatusResponse syncStatusResponse3 = syncStatusResponse2;
                        HashSet hashSet = new HashSet();
                        if (syncStatusResponse3.getNewIds() != null) {
                            int size2 = syncStatusResponse3.getNewIds().size();
                            lvwVar.getClass();
                            tfj.b(lvwVar.d, pck.a, "handleSyncStatusResponse - " + size2 + " new", null, 12);
                            hashSet.addAll(syncStatusResponse3.getNewIds());
                        }
                        if (syncStatusResponse3.getUpdatedIds() != null) {
                            int size3 = syncStatusResponse3.getUpdatedIds().size();
                            lvwVar.getClass();
                            tfj.b(lvwVar.d, pck.a, "handleSyncStatusResponse - " + size3 + " updated", null, 12);
                            hashSet.addAll(syncStatusResponse3.getUpdatedIds());
                        }
                        final ArrayList arrayList2 = new ArrayList();
                        qgn.t(hashSet).h(25, 25).b(new vnh(new r96() { // from class: fck
                            @Override // defpackage.r96
                            public final void accept(Object obj6) {
                                List list2 = (List) obj6;
                                ock ockVar2 = ockVar;
                                dck dckVar = ockVar2.o;
                                list2.getClass();
                                arrayList2.addAll((Collection) new qin(dckVar.a.l0(list2, true), new gck(ockVar2, lvwVar), (byte) 1).I().d());
                                hvpVar2.e("Map batch retrieved");
                            }
                        }, new pnk(pck.a, "Error iterating ids to retrieve", (byte) 1), cn1.e));
                        mbj.i0(lvwVar, i2, hashSet.size(), arrayList2.size(), ockVar.t);
                        hvpVar2.a();
                        if (ockVar.t && syncStatusResponse3.getMeta() != null && !TextUtils.isEmpty(syncStatusResponse3.getMeta().getTimestamp())) {
                            ihnVar.c(Long.valueOf(hyg.e(syncStatusResponse3.getMeta().getTimestamp()).b.getTimeInMillis()));
                        }
                    }
                    ihnVar.a();
                    break;
                } catch (Exception e) {
                    lvwVar.getClass();
                    tfj.k(lvwVar.d, pck.a, "Error processing sync status response", e, null, null, 24);
                    ihnVar.b(e);
                }
                return Unit.a;
            case 5:
                adk adkVar = (adk) obj4;
                els elsVar = (els) obj3;
                gjz gjzVar = (gjz) obj;
                gjzVar.getClass();
                ImageView imageView2 = gjzVar.d;
                final fsf fsfVar = new fsf((Function1) obj2, (byte) 22);
                if (adkVar != null) {
                    if (adkVar instanceof yck) {
                        gjzVar.c.d();
                        imageView = imageView2;
                    } else if (adkVar instanceof zck) {
                        imageView2.setOnClickListener(new View.OnClickListener() { // from class: sck
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                fsf fsfVar2 = fsfVar;
                                switch (b7) {
                                    case 0:
                                        fsfVar2.invoke();
                                        break;
                                    default:
                                        fsfVar2.invoke();
                                        break;
                                }
                            }
                        });
                        gjzVar.b.setOnClickListener(new View.OnClickListener() { // from class: sck
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                fsf fsfVar2 = fsfVar;
                                switch (b7) {
                                    case 0:
                                        fsfVar2.invoke();
                                        break;
                                    default:
                                        fsfVar2.invoke();
                                        break;
                                }
                            }
                        });
                        oy2.R(imageView2, new String[]{((zck) adkVar).a}, null, null, new tck(gjzVar, b5), null, null, null, null, null, null, 4078);
                        imageView = imageView2;
                    }
                    elsVar.b = imageView;
                    return Unit.a;
                }
                k530.a();
                return null;
            case 6:
                sfk sfkVar = (sfk) obj4;
                ihn ihnVar2 = (ihn) obj3;
                b40 b40Var = (b40) obj2;
                MapCollectionResponse mapCollectionResponse = (MapCollectionResponse) obj;
                if (cn3.Y(mapCollectionResponse)) {
                    tfj.k(sfkVar.F, "MapWorker", "Error deleting map", new RuntimeException(cn3.T(mapCollectionResponse.getErrors())), null, null, 24);
                    ihnVar2.a();
                } else {
                    ((v78) sfkVar.s).h(b40Var.getLocalId());
                    ihnVar2.a();
                }
                return Unit.a;
            case 7:
                sfk sfkVar2 = (sfk) obj4;
                els elsVar2 = (els) obj3;
                List list2 = (List) obj2;
                MapCollectionResponse mapCollectionResponse2 = (MapCollectionResponse) obj;
                mapCollectionResponse2.getClass();
                if (mapCollectionResponse2 == MapCollectionResponse.NONE || mapCollectionResponse2.getMaps() == null || mapCollectionResponse2.getMaps().size() <= 0) {
                    Object obj6 = elsVar2.b;
                    if (obj6 == null) {
                        Intrinsics.l("performanceMonitor");
                        throw null;
                    }
                    ((hvp) obj6).b("");
                    throw new MapNotAvailableException();
                }
                sfkVar2.s0(new w94(list2, (byte) 5), mapCollectionResponse2, true, 100);
                Object obj7 = elsVar2.b;
                if (obj7 != null) {
                    ((hvp) obj7).b("");
                    return list2;
                }
                Intrinsics.l("performanceMonitor");
                throw null;
            case 8:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return new tmk(new s82(obj4, (String) obj3, (Serializable) bool, obj2, (byte) 4));
            case 9:
                jdq jdqVar = (jdq) obj4;
                jdq jdqVar2 = (jdq) obj3;
                ?? r14 = (uhl) obj2;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                dok dokVar = new dok(jdqVar.c, jdqVar.b);
                if (!dokVar.equals((dok) r14.getValue())) {
                    r14.setValue(dokVar);
                }
                idqVar.h(jdqVar2, 0, 0, 0.0f);
                return Unit.a;
            case 10:
                ((gj9) obj).getClass();
                return new exk((Function1) obj4, (s1w) obj3, (ejd) obj2, System.currentTimeMillis());
            case 11:
                uug uugVar = (uug) obj;
                float fX0 = ((j39) obj4).x0((int) (uugVar.a & 4294967295L));
                ir9 ir9Var = new ir9();
                ir9Var.a(mp9.Expanded, 0.0f);
                ir9Var.a(mp9.Collapsed, fX0);
                Unit unit = Unit.a;
                float[] fArr = ir9Var.b;
                ArrayList arrayList3 = ir9Var.a;
                int size4 = arrayList3.size();
                q52.a(size4, fArr.length);
                float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, 0, size4);
                fArrCopyOfRange.getClass();
                e21.k((e21) obj3, new hm8(arrayList3, fArrCopyOfRange));
                ((hqw) obj2).h((int) (uugVar.a & 4294967295L));
                return Unit.a;
            case 12:
                final ModularUpsellFragment modularUpsellFragment = (ModularUpsellFragment) obj4;
                final w5x w5xVar = (w5x) obj3;
                final w5x w5xVar2 = (w5x) obj2;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                gh5 gh5Var = new gh5(true, -1811860019, new a4e() { // from class: s8l
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj8, Object obj9, Object obj10, Object obj11) {
                        byte b7 = b5;
                        pk5 pk5Var = qk5.a;
                        w5x w5xVar3 = w5xVar;
                        ModularUpsellFragment modularUpsellFragment2 = modularUpsellFragment;
                        ic1 ic1Var = (ic1) obj8;
                        nml nmlVar = (nml) obj9;
                        rk5 rk5Var = (rk5) obj10;
                        ((Integer) obj11).getClass();
                        switch (b7) {
                            case 0:
                                ic1Var.getClass();
                                nmlVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                boolean zJ = wceVar.j(modularUpsellFragment2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new r8l(modularUpsellFragment2, (byte) 2);
                                    wceVar.R0(objO0);
                                }
                                yg8.b(0, 1, wceVar, (Function0) objO0, false);
                                tp10 tp10Var = (tp10) w5xVar3.getValue();
                                s9l s9lVarT = modularUpsellFragment2.T();
                                boolean zJ2 = wceVar.j(s9lVarT);
                                Object objO1 = wceVar.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    hsk hskVar = new hsk(1, s9lVarT, s9l.class, "onAction", "onAction(Lcom/alltrails/growth/plus/upsell/ui/modular/presentation/ModularUpsellAction;)V", 0, (byte) 2);
                                    wceVar.R0(hskVar);
                                    objO1 = hskVar;
                                }
                                szi.w(tp10Var, (Function1) ((dfh) objO1), wceVar, 0);
                                break;
                            default:
                                ic1Var.getClass();
                                nmlVar.getClass();
                                d030 d030Var = (d030) w5xVar3.getValue();
                                wce wceVar2 = (wce) rk5Var;
                                boolean zJ3 = wceVar2.j(modularUpsellFragment2);
                                Object objO2 = wceVar2.o0();
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new qyj(modularUpsellFragment2, (byte) 12);
                                    wceVar2.R0(objO2);
                                }
                                x2j.C(d030Var, (Function1) objO2, wceVar2, 0);
                                break;
                        }
                        return Unit.a;
                    }
                });
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                y9a y9aVar = y9a.b;
                uos uosVar = tos.a;
                uq50.s(vnlVar, uosVar.b(t8l.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                uq50.s(vnlVar, uosVar.b(u8l.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 672789572, new a4e() { // from class: s8l
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj8, Object obj9, Object obj10, Object obj11) {
                        byte b7 = b6;
                        pk5 pk5Var = qk5.a;
                        w5x w5xVar3 = w5xVar2;
                        ModularUpsellFragment modularUpsellFragment2 = modularUpsellFragment;
                        ic1 ic1Var = (ic1) obj8;
                        nml nmlVar = (nml) obj9;
                        rk5 rk5Var = (rk5) obj10;
                        ((Integer) obj11).getClass();
                        switch (b7) {
                            case 0:
                                ic1Var.getClass();
                                nmlVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                boolean zJ = wceVar.j(modularUpsellFragment2);
                                Object objO0 = wceVar.o0();
                                if (zJ || objO0 == pk5Var) {
                                    objO0 = new r8l(modularUpsellFragment2, (byte) 2);
                                    wceVar.R0(objO0);
                                }
                                yg8.b(0, 1, wceVar, (Function0) objO0, false);
                                tp10 tp10Var = (tp10) w5xVar3.getValue();
                                s9l s9lVarT = modularUpsellFragment2.T();
                                boolean zJ2 = wceVar.j(s9lVarT);
                                Object objO1 = wceVar.o0();
                                if (zJ2 || objO1 == pk5Var) {
                                    hsk hskVar = new hsk(1, s9lVarT, s9l.class, "onAction", "onAction(Lcom/alltrails/growth/plus/upsell/ui/modular/presentation/ModularUpsellAction;)V", 0, (byte) 2);
                                    wceVar.R0(hskVar);
                                    objO1 = hskVar;
                                }
                                szi.w(tp10Var, (Function1) ((dfh) objO1), wceVar, 0);
                                break;
                            default:
                                ic1Var.getClass();
                                nmlVar.getClass();
                                d030 d030Var = (d030) w5xVar3.getValue();
                                wce wceVar2 = (wce) rk5Var;
                                boolean zJ3 = wceVar2.j(modularUpsellFragment2);
                                Object objO2 = wceVar2.o0();
                                if (zJ3 || objO2 == pk5Var) {
                                    objO2 = new qyj(modularUpsellFragment2, (byte) 12);
                                    wceVar2.R0(objO2);
                                }
                                x2j.C(d030Var, (Function1) objO2, wceVar2, 0);
                                break;
                        }
                        return Unit.a;
                    }
                }));
                return Unit.a;
            case 13:
                gvl gvlVar = (gvl) obj4;
                oj5 oj5Var = (oj5) obj3;
                xul xulVar = (xul) obj2;
                if (gvlVar.e == null) {
                    gvlVar.e = oj5Var;
                    xul.a(xulVar, oj5Var);
                    return new wx2(oj5Var, gvlVar, b2);
                }
                throw new IllegalArgumentException(("NavigationEventState '" + gvlVar + "' is already registered with a NavigationEventHandler '" + oj5Var + "'.").toString());
            case 14:
                swq swqVar = (swq) obj;
                swqVar.getClass();
                ((Function0) obj4).invoke();
                ((s6m) ((t6m) obj3)).c();
                ((aum) obj2).R(new c4m(swqVar));
                return Unit.a;
            case 15:
                w4g w4gVar = (w4g) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                bqj bqjVar = new bqj();
                bqjVar.put("url.full", q0n.c(str2));
                bqjVar.put("http.request.method", str3);
                Integer num = (Integer) w4gVar.k;
                String strL = num != null ? a3j.L(num.intValue()) : null;
                if (strL != null) {
                    bqjVar.put("http.response.status_code", strL);
                }
                Long l = (Long) w4gVar.i;
                String strValueOf = l != null ? String.valueOf(l.longValue()) : null;
                if (strValueOf != null) {
                    bqjVar.put("http.request.body.size", strValueOf);
                }
                Long l2 = (Long) w4gVar.j;
                String strValueOf2 = l2 != null ? String.valueOf(l2.longValue()) : null;
                if (strValueOf2 != null) {
                    bqjVar.put("http.response.body.size", strValueOf2);
                }
                String str4 = (String) w4gVar.e;
                if (str4 != null) {
                    bqjVar.put("error.type", str4);
                }
                String str5 = (String) w4gVar.f;
                if (str5 != null) {
                    bqjVar.put("exception.message", str5);
                }
                String str6 = (String) w4gVar.h;
                if (str6 != null) {
                    bqjVar.put("emb.w3c_traceparent", str6);
                }
                String strB = q0n.b((String) w4gVar.g);
                if (strB != null) {
                    bqjVar.put("emb.trace_id", strB);
                }
                Map mapB = bqjVar.b();
                e4a e4aVar = e4a.c;
                ?? r22 = (num == null || num.intValue() <= 0 || num.intValue() >= 400) ? gta.c : null;
                String strH = hym.h(str3, str2);
                long j = w4gVar.a;
                long j2 = w4gVar.b;
                ajv ajvVar = e4aVar.b;
                if (ajvVar != ajv.DEFAULT) {
                    mapB = sjk.i(mapB, new Pair("emb.private.send_mode", ajvVar.name()));
                }
                zti.K(ufyVar, strH, j, j2, r22, null, e4aVar, mapB, null, 720);
                return Unit.a;
            case 16:
                List list3 = (List) obj4;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.g(m0iVar, list3.size() * 100000, null, new gh5(true, 61699088, new nb((Object) list3, (Function1) obj3, obj2, b3)), 6);
                return Unit.a;
            case 17:
                final y8p y8pVar = (y8p) obj4;
                final p7p p7pVar = (p7p) obj3;
                final ahz ahzVar = (ahz) obj2;
                vnl vnlVar2 = (vnl) obj;
                vnlVar2.getClass();
                y8pVar.getClass();
                p7pVar.getClass();
                ahzVar.getClass();
                uq50.t(vnlVar2, "park_details", null, null, null, null, null, new gh5(true, -470720758, new a4e() { // from class: e8p
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj8, Object obj9, Object obj10, Object obj11) {
                        byte b7 = b6;
                        ic1 ic1Var = (ic1) obj8;
                        nml nmlVar = (nml) obj9;
                        rk5 rk5Var = (rk5) obj10;
                        ((Integer) obj11).intValue();
                        switch (b7) {
                            case 0:
                                ic1Var.getClass();
                                nmlVar.getClass();
                                l8p.c(y8pVar, p7pVar, ahzVar, rk5Var, 0);
                                break;
                            default:
                                ic1Var.getClass();
                                nmlVar.getClass();
                                d3j.g(y8pVar, p7pVar, ahzVar, rk5Var, 0);
                                break;
                        }
                        return Unit.a;
                    }
                }), 254);
                uq50.t(vnlVar2, "park_details_search", null, null, null, null, null, new gh5(true, 1364516306, new a4e() { // from class: e8p
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj8, Object obj9, Object obj10, Object obj11) {
                        byte b7 = b5;
                        ic1 ic1Var = (ic1) obj8;
                        nml nmlVar = (nml) obj9;
                        rk5 rk5Var = (rk5) obj10;
                        ((Integer) obj11).intValue();
                        switch (b7) {
                            case 0:
                                ic1Var.getClass();
                                nmlVar.getClass();
                                l8p.c(y8pVar, p7pVar, ahzVar, rk5Var, 0);
                                break;
                            default:
                                ic1Var.getClass();
                                nmlVar.getClass();
                                d3j.g(y8pVar, p7pVar, ahzVar, rk5Var, 0);
                                break;
                        }
                        return Unit.a;
                    }
                }), 254);
                return Unit.a;
            case 18:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                Context context = (Context) obj;
                context.getClass();
                as9 as9Var = new as9(context, (View) obj4, new vqp(snapshotStateList, (byte) 0), new qyn(snapshotStateList, b2), (Function1) obj3);
                mx8 mx8Var = zfx.a;
                as9Var.setBackgroundColor(d19.d.b.a(context));
                return as9Var;
            case 19:
                LocalDate localDate = (LocalDate) obj;
                localDate.getClass();
                ((uhl) obj2).setValue(Boolean.FALSE);
                ((dzp) obj4).I6(localDate);
                ((Function1) obj3).invoke(localDate);
                return Unit.a;
            case 20:
                dzp dzpVar = (dzp) obj4;
                LocalDate localDate2 = (LocalDate) obj;
                localDate2.getClass();
                ((uhl) obj3).setValue(Boolean.FALSE);
                ((uhl) obj2).setValue(Boolean.TRUE);
                dzpVar.I6(localDate2);
                dzpVar.F6(localDate2);
                return Unit.a;
            case 21:
                a8q a8qVar = (a8q) obj3;
                ((wbq) obj).getClass();
                us5 us5Var = a8qVar.j;
                Set setQ0 = CollectionsKt.Q0((ArrayList) obj4);
                wbq wbqVarU4 = a8qVar.U4();
                us5Var.getClass();
                wbq wbqVarO = us5.o(setQ0, wbqVarU4);
                us5Var.getClass();
                return wbq.c(wbqVarO, null, false, 0L, nuv.g((qt) obj2, wbqVarO.f), false, 95);
            case 22:
                jbq jbqVar = (jbq) obj4;
                Activity activity = (Activity) obj3;
                zdk zdkVar = (zdk) obj2;
                jaq jaqVar = (jaq) obj;
                jaqVar.getClass();
                hz0 hz0Var = jbqVar.e;
                long j3 = jaqVar.a;
                long j4 = jaqVar.e.a;
                hz0Var.getClass();
                hz0Var.b(new chz(ov0.PhotoStory, ae0.PhotoStory, null, null, null, null, jbqVar.h, null, Long.valueOf(j3), cv0.Card, String.valueOf(j4), 1702649));
                if (activity != null) {
                    ((juo) zdkVar.d).getClass();
                    gn.n(activity, j4);
                }
                return Unit.a;
            case 23:
                zhq zhqVar = (zhq) obj4;
                Function1 function1 = (Function1) obj3;
                View view = (View) obj2;
                ((gj9) obj).getClass();
                if (zhqVar != null) {
                    cjqVar = new cjq(view, function1);
                    ((m2b) zhqVar).m.a(cjqVar);
                }
                return new wx2(cjqVar, zhqVar, (byte) 15);
            case 24:
                Set set = (Set) obj4;
                Function0 function0 = (Function0) obj2;
                String str7 = (String) obj;
                str7.getClass();
                set.add(str7);
                if (Intrinsics.f(CollectionsKt.Q0((tfg) obj3), set)) {
                    function0.invoke();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                final w7r w7rVar = (w7r) obj4;
                uhl uhlVar = (uhl) obj3;
                Function1 function2 = (Function1) obj2;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0i.e(m0iVar2, null, null, new gh5(true, 1216758646, new y3e() { // from class: g6r
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj8, Object obj9, Object obj10) {
                        byte b7 = b5;
                        w7r w7rVar2 = w7rVar;
                        switch (b7) {
                            case 0:
                                rk5 rk5Var = (rk5) obj9;
                                int iIntValue = ((Integer) obj10).intValue();
                                ((exh) obj8).getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                                    int iHashCode = Long.hashCode(wceVar.T);
                                    q2q q2qVarP = wceVar.p();
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarF = e78.F(wceVar, l7lVar);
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
                                    vlf vlfVar = vlf.u;
                                    vlfVar.y(new bpy(w7rVar2.a.b), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                                    zfx.b.getClass();
                                    e78.d(wceVar, phw.g(l7lVar, y29.C));
                                    vlfVar.C(new bpy(w7rVar2.a.c), tiy.Size200, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
                                    wceVar.w(true);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                rk5 rk5Var2 = (rk5) obj9;
                                int iIntValue2 = ((Integer) obj10).intValue();
                                ((exh) obj8).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    zfx.b.getClass();
                                    j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
                                    o7l o7lVarF0 = ut3.F0(yg8.n(hzg.i(ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.G, 7), pwt.b(y29.m)), ry8.d.d(wceVar2), bb20.k), y29.E);
                                    x05 x05VarA2 = v05.a(j42Var, jy9.o, wceVar2, 0);
                                    int iHashCode2 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP2 = wceVar2.p();
                                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarF0);
                                    jk5.j0.getClass();
                                    vuh vuhVar2 = ik5.b;
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    h7z.f(wceVar2, x05VarA2, ik5.g);
                                    h7z.f(wceVar2, q2qVarP2, ik5.f);
                                    h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                                    h7z.e(wceVar2, ik5.k);
                                    h7z.f(wceVar2, o7lVarF2, ik5.d);
                                    vlf vlfVar2 = vlf.u;
                                    vlfVar2.J(new bpy(w7rVar2.d.b), null, null, null, viy.Size100, 0, 0, null, null, null, wceVar2, 24576, 1006);
                                    vlfVar2.C(new bpy(w7rVar2.d.c), tiy.Size100, null, null, null, o29.d, 0, 0, null, wceVar2, 48, 0, 988);
                                    wceVar2.w(true);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                for (Object obj8 : w7rVar.b) {
                    int i3 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    m0i.e(m0iVar2, null, null, new gh5(true, -1559972599, new h6r((b7r) obj8, i, w7rVar, uhlVar)), 3);
                    i = i3;
                }
                oao oaoVar = w7rVar.d;
                if (oaoVar != null) {
                    if (!(oaoVar instanceof a7r)) {
                        if (oaoVar instanceof ko8) {
                            m0i.e(m0iVar2, null, null, new gh5(true, -945132939, new y3e() { // from class: g6r
                                @Override // defpackage.y3e
                                public final Object invoke(Object obj9, Object obj10, Object obj11) {
                                    byte b7 = b6;
                                    w7r w7rVar2 = w7rVar;
                                    switch (b7) {
                                        case 0:
                                            rk5 rk5Var = (rk5) obj10;
                                            int iIntValue = ((Integer) obj11).intValue();
                                            ((exh) obj9).getClass();
                                            wce wceVar = (wce) rk5Var;
                                            if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                                                int iHashCode = Long.hashCode(wceVar.T);
                                                q2q q2qVarP = wceVar.p();
                                                l7l l7lVar = l7l.b;
                                                o7l o7lVarF = e78.F(wceVar, l7lVar);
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
                                                vlf vlfVar = vlf.u;
                                                vlfVar.y(new bpy(w7rVar2.a.b), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                                                zfx.b.getClass();
                                                e78.d(wceVar, phw.g(l7lVar, y29.C));
                                                vlfVar.C(new bpy(w7rVar2.a.c), tiy.Size200, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
                                                wceVar.w(true);
                                            } else {
                                                wceVar.w0();
                                            }
                                            break;
                                        default:
                                            rk5 rk5Var2 = (rk5) obj10;
                                            int iIntValue2 = ((Integer) obj11).intValue();
                                            ((exh) obj9).getClass();
                                            wce wceVar2 = (wce) rk5Var2;
                                            if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                zfx.b.getClass();
                                                j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
                                                o7l o7lVarF0 = ut3.F0(yg8.n(hzg.i(ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.G, 7), pwt.b(y29.m)), ry8.d.d(wceVar2), bb20.k), y29.E);
                                                x05 x05VarA2 = v05.a(j42Var, jy9.o, wceVar2, 0);
                                                int iHashCode2 = Long.hashCode(wceVar2.T);
                                                q2q q2qVarP2 = wceVar2.p();
                                                o7l o7lVarF2 = e78.F(wceVar2, o7lVarF0);
                                                jk5.j0.getClass();
                                                vuh vuhVar2 = ik5.b;
                                                wceVar2.J0();
                                                if (wceVar2.S) {
                                                    wceVar2.o(vuhVar2);
                                                } else {
                                                    wceVar2.U0();
                                                }
                                                h7z.f(wceVar2, x05VarA2, ik5.g);
                                                h7z.f(wceVar2, q2qVarP2, ik5.f);
                                                h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                                                h7z.e(wceVar2, ik5.k);
                                                h7z.f(wceVar2, o7lVarF2, ik5.d);
                                                vlf vlfVar2 = vlf.u;
                                                vlfVar2.J(new bpy(w7rVar2.d.b), null, null, null, viy.Size100, 0, 0, null, null, null, wceVar2, 24576, 1006);
                                                vlfVar2.C(new bpy(w7rVar2.d.c), tiy.Size100, null, null, null, o29.d, 0, 0, null, wceVar2, 48, 0, 988);
                                                wceVar2.w(true);
                                            } else {
                                                wceVar2.w0();
                                            }
                                            break;
                                    }
                                    return Unit.a;
                                }
                            }), 3);
                        }
                    }
                    m0i.e(m0iVar2, null, null, new gh5(true, -2124965153, new ggm(w7rVar, function2, uhlVar, b3)), 3);
                    m0i.e(m0iVar2, null, null, ii5.a, 3);
                    return Unit.a;
                }
                k530.a();
                return null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                List list4 = (List) obj4;
                q6s q6sVar = (q6s) obj3;
                Map map = (Map) obj2;
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                y.a("ReconcilePendingOfflineMapDownloads", "isReconciliationActive: " + bool2);
                if (!bool2.booleanValue()) {
                    return new zd5(new zd5(((qty) ((ya30) q6sVar.b)).h(list4), cn1.h, b6), new de5(new o63(list4, q6sVar, (byte) 6), (byte) 2), b5);
                }
                ArrayList<s0k> arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj9 : list4) {
                    if (((s0k) obj9).k < 2) {
                        arrayList4.add(obj9);
                    } else {
                        arrayList5.add(obj9);
                    }
                }
                q6sVar.getClass();
                ArrayList arrayList6 = new ArrayList();
                for (s0k s0kVar : arrayList4) {
                    long j5 = s0kVar.b;
                    long j6 = s0kVar.b;
                    b40 b40Var2 = (b40) map.get(Long.valueOf(j5));
                    if (b40Var2 != null) {
                        zd5Var = new zd5(new de5(new rw7(q6sVar, s0kVar, b4), (byte) 2), new zd5(oo3.S((io6) q6sVar.l, new p6s(q6sVar, b40Var2, null)), new e42(new geb(q6sVar, s0kVar, b40Var2, b6), (byte) 27), b4), b5);
                    } else {
                        ((qdf) q6sVar.g).d(s0kVar, "failed to find map for reconciliation", d6e.i(j6, "unexpected missing local ID: "), "ReconcilePendingOfflineMapDownloads", null);
                        y.c("ReconcilePendingOfflineMapDownloads", "unexpected missing local ID: " + j6, true);
                        zd5Var = null;
                    }
                    if (zd5Var != null) {
                        arrayList6.add(zd5Var);
                    }
                }
                return new zd5(new de5(arrayList6, (byte) 0), new zd5(new rew(new pq5(arrayList5, (byte) 6), b6), new o6s(new um2(arrayList5, (opv) q6sVar.h, (byte) 17), (byte) 5), b4), b5);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj4;
                w5x w5xVar3 = (w5x) obj3;
                m0i m0iVar3 = (m0i) obj;
                cv5 cv5Var = RecordingDetailFragment.P;
                m0iVar3.getClass();
                List list5 = ((h5q) w5xVar3.getValue()).b;
                Set set2 = ((h5q) w5xVar3.getValue()).c;
                boolean z = ((b7y) ((w5x) obj2).getValue()).d;
                Class<g5q> cls = g5q.class;
                wyp wypVar = new wyp(1, recordingDetailFragment.c0(), cls, "editPet", "editPet(J)V", 0, (byte) 24);
                wyp wypVar2 = new wyp(1, recordingDetailFragment.c0(), cls, "confirmRemovePet", "confirmRemovePet(J)V", 0, (byte) 25);
                list5.getClass();
                set2.getClass();
                m0iVar3.f(list5.size(), new z5(new c4p((byte) 29), list5, (byte) 24), new dlp(list5, (byte) 1), new gh5(true, 802480018, new q3q(list5, set2, wypVar, z, wypVar2)));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return a(obj);
            default:
                RecyclerView recyclerView = (RecyclerView) obj4;
                RecordingShareFragment recordingShareFragment = (RecordingShareFragment) obj3;
                ubx ubxVar = (ubx) obj2;
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                recyclerView.setAlpha(bool3.booleanValue() ? 1.0f : 0.0f);
                ijc ijcVar = recordingShareFragment.l;
                if (ijcVar != null) {
                    return ijcVar.t(ubxVar, true, bool3.booleanValue());
                }
                Intrinsics.l("getShareTargetDataItems");
                throw null;
        }
    }

    public /* synthetic */ voi(jpi jpiVar, hvp hvpVar, ihn ihnVar) {
        this.b = (byte) 2;
        this.c = jpiVar;
        this.e = hvpVar;
        this.d = ihnVar;
    }

    public /* synthetic */ voi(hvp hvpVar, jpi jpiVar, fy10 fy10Var) {
        this.b = (byte) 1;
        this.e = hvpVar;
        this.c = jpiVar;
        this.d = fy10Var;
    }

    public /* synthetic */ voi(a8q a8qVar, ArrayList arrayList, qt qtVar) {
        this.b = (byte) 21;
        this.d = a8qVar;
        this.e = arrayList;
        this.c = qtVar;
    }

    public /* synthetic */ voi(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.e = obj;
        this.d = obj2;
        this.c = obj3;
    }
}
