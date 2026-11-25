package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.model.rpc.response.BaseResponse;
import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import com.qazaqtour.model.rpc.response.UserListDeleteResponse;
import com.qazaqtour.model.rpc.response.UserListItemCollectionResponse;
import com.qazaqtour.model.rpc.response.UserListItemDeleteResponse;
import com.qazaqtour.model.rpc.response.UserListItemResponse;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rni implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wni c;
    public final /* synthetic */ ihn d;

    public /* synthetic */ rni(wni wniVar, ihn ihnVar, byte b) {
        this.b = b;
        this.c = wniVar;
        this.d = ihnVar;
    }

    private final Object a(Object obj) {
        hyx hyxVar;
        lni lniVar;
        Iterator it;
        boolean z;
        char c;
        s0y s0yVarY;
        ihn ihnVar = this.d;
        lvw lvwVar = (lvw) obj;
        lvwVar.getClass();
        kvw kvwVar = lvwVar.d;
        wni wniVar = this.c;
        hyx hyxVar2 = wniVar.m;
        gzx gzxVar = wniVar.r;
        lni lniVar2 = wniVar.n;
        try {
            eqi.c.getClass();
            hvp hvpVar = new hvp(dqi.b, "syncListsDeviceToServer");
            long jP = wniVar.l.k.p();
            if (jP != -1) {
                ((nni) lniVar2).a(jP);
            }
            jpi jpiVar = ((nni) lniVar2).a;
            jpiVar.getClass();
            List list = (List) new vf3(new xoi(jpiVar, (byte) 2), (byte) 2).E(jpiVar.z).e(null);
            lvwVar.g(Integer.valueOf(list.size()), "lists_to_sync");
            hvpVar.e(String.format("%d lists to sync to server", Arrays.copyOf(new Object[]{Integer.valueOf(list.size())}, 1)));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                fy10 fy10Var = (fy10) it2.next();
                long remoteId = fy10Var.getRemoteId();
                syx syxVar = syx.a;
                if (remoteId > 0) {
                    if (fy10Var.getMarkedForDeletion()) {
                        long remoteId2 = fy10Var.getRemoteId();
                        long localId = fy10Var.getLocalId();
                        dqi dqiVar = eqi.c;
                        dqiVar.getClass();
                        String str = dqi.b;
                        hyxVar = hyxVar2;
                        lniVar = lniVar2;
                        tfj.i(kvwVar, str, "deleteList remote Id : " + remoteId2 + " local Id: " + localId, null, 12);
                        qgn<UserListDeleteResponse> qgnVarDeleteList = ((iyx) hyxVar).a.deleteList(fy10Var.getRemoteId(), syxVar);
                        qni qniVar = new qni(new oni(wniVar, (byte) 4), (byte) 6);
                        qgnVarDeleteList.getClass();
                        UserListDeleteResponse userListDeleteResponse = (UserListDeleteResponse) new qin(qgnVarDeleteList, qniVar, (byte) 1).e(null);
                        gzxVar.getClass();
                        if (cn3.Y(userListDeleteResponse)) {
                            v2y v2yVar = s0y.a;
                            s0y s0yVarY2 = s9j.y(userListDeleteResponse, gzxVar);
                            Iterator it3 = gzx.b(userListDeleteResponse.getErrors()).iterator();
                            while (it3.hasNext()) {
                                wniVar.B((String) it3.next());
                            }
                            if (r9j.M(s0yVarY2, new j0y[]{g0y.d}, true)) {
                                ((nni) lniVar).b(fy10Var.getLocalId());
                            } else {
                                long localId2 = fy10Var.getLocalId();
                                long remoteId3 = fy10Var.getRemoteId();
                                gzxVar.getClass();
                                eqi.c.getClass();
                                gzx.d(dqi.b, "Error deleting list local Id : " + localId2 + " remote Id: " + remoteId3, userListDeleteResponse);
                            }
                        } else {
                            Throwable thE = ((nni) lniVar).b(fy10Var.getLocalId()).e();
                            if (thE != null) {
                                dqiVar.getClass();
                                y.b(str, "Error deleting local list", thE);
                                wniVar.C(thE);
                            }
                        }
                    } else {
                        hyxVar = hyxVar2;
                        lniVar = lniVar2;
                        long remoteId4 = fy10Var.getRemoteId();
                        long localId3 = fy10Var.getLocalId();
                        eqi.c.getClass();
                        it = it2;
                        tfj.b(kvwVar, dqi.b, "updateList remote Id : " + remoteId4 + " local Id: " + localId3, null, 12);
                        long remoteId5 = fy10Var.getRemoteId();
                        String name = fy10Var.getName();
                        String description = fy10Var.getDescription();
                        ((nni) lniVar).getClass();
                        a privacyLevel = fy10Var.getPrivacyLevel();
                        String strA = privacyLevel != null ? l7r.a(privacyLevel) : null;
                        iyx iyxVar = (iyx) hyxVar;
                        iyxVar.getClass();
                        name.getClass();
                        qgn<UserListDeleteResponse> qgnVarUpdateList = iyxVar.a.updateList(remoteId5, name, description, strA, syxVar);
                        qni qniVar2 = new qni(new oni(wniVar, (byte) 5), (byte) 7);
                        qgnVarUpdateList.getClass();
                        Object objE = new qin(qgnVarUpdateList, qniVar2, (byte) 1).e(null);
                        objE.getClass();
                        BaseResponse baseResponse = (BaseResponse) objE;
                        gzxVar.getClass();
                        if (cn3.Y(baseResponse)) {
                            Iterator it4 = gzx.b(baseResponse.getErrors()).iterator();
                            while (it4.hasNext()) {
                                wniVar.B((String) it4.next());
                            }
                            long localId4 = fy10Var.getLocalId();
                            long remoteId6 = fy10Var.getRemoteId();
                            gzxVar.getClass();
                            eqi.c.getClass();
                            gzx.d(dqi.b, "Error updating list local Id : " + localId4 + " remote Id: " + remoteId6, baseResponse);
                        }
                    }
                    hyxVar2 = hyxVar;
                    lniVar2 = lniVar;
                } else {
                    hyxVar = hyxVar2;
                    lniVar = lniVar2;
                    it = it2;
                    byte b = 0;
                    if (fy10Var.getMarkedForDeletion()) {
                        hvpVar.e(String.format("Deleting list %d locally, no remote Id", Arrays.copyOf(new Object[]{Long.valueOf(fy10Var.getLocalId())}, 1)));
                        ((nni) lniVar).b(fy10Var.getLocalId()).i(new e74((byte) 1));
                    } else {
                        Long lValueOf = Long.valueOf(fy10Var.getLocalId());
                        ((nni) lniVar).getClass();
                        a privacyLevel2 = fy10Var.getPrivacyLevel();
                        hvpVar.e(String.format("createList : local Id: %d privacy: %s", Arrays.copyOf(new Object[]{lValueOf, privacyLevel2 != null ? l7r.a(privacyLevel2) : null}, 2)));
                        String strE = ((nni) lniVar).e(fy10Var);
                        String name2 = fy10Var.getName();
                        String description2 = fy10Var.getDescription();
                        iyx iyxVar2 = (iyx) hyxVar;
                        iyxVar2.getClass();
                        name2.getClass();
                        UserListCollectionResponse userListCollectionResponse = (UserListCollectionResponse) new qin(iyxVar2.a.createList(name2, description2, strE, syxVar).o(new m00(new nwh(wniVar, lvwVar, strE), (byte) 29)), new mqe(new oni(wniVar, b), (byte) 29), (byte) 1).e(null);
                        if (userListCollectionResponse.getUserLists() != null) {
                            z = true;
                            if (userListCollectionResponse.getUserLists().size() == 1) {
                                UserListCollectionResponse.NetworkUserList networkUserList = userListCollectionResponse.getUserLists().get(0);
                                networkUserList.getClass();
                                UserListCollectionResponse.NetworkUserList networkUserList2 = networkUserList;
                                fy10Var.setName(networkUserList2.getName());
                                fy10Var.setDescription(networkUserList2.getDescription());
                                fy10Var.setRemoteId(networkUserList2.getRemoteId());
                                fy10Var.setMarkedForSync(false);
                                fy10Var.setPrivacyLevel(networkUserList2.getPrivacyLevel());
                                qhn qhnVarO0 = ((nni) lniVar).a.o0(fy10Var);
                                eqi.c.getClass();
                                jq6.o0(qhnVarO0, szr.w(dqi.b));
                                c = 2;
                                hvpVar.e(String.format("List created on server: local Id: %d, remote Id %d", Arrays.copyOf(new Object[]{Long.valueOf(fy10Var.getLocalId()), Long.valueOf(fy10Var.getRemoteId())}, 2)));
                            }
                            it2 = it;
                            hyxVar2 = hyxVar;
                            lniVar2 = lniVar;
                        } else {
                            z = true;
                        }
                        c = 2;
                        gzxVar.getClass();
                        if (cn3.Y(userListCollectionResponse)) {
                            v2y v2yVar2 = s0y.a;
                            s0yVarY = s9j.y(userListCollectionResponse, gzxVar);
                        } else {
                            s0yVarY = null;
                        }
                        if (cn3.Y(userListCollectionResponse)) {
                            Iterator it5 = gzx.b(userListCollectionResponse.getErrors()).iterator();
                            while (it5.hasNext()) {
                                wniVar.B((String) it5.next());
                            }
                        }
                        eqi.l(lvwVar, fy10Var, s0yVarY);
                        it2 = it;
                        hyxVar2 = hyxVar;
                        lniVar2 = lniVar;
                    }
                }
                it2 = it;
                hyxVar2 = hyxVar;
                lniVar2 = lniVar;
            }
            hvpVar.b("");
            ihnVar.a();
        } catch (Exception e) {
            ihnVar.b(e);
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Long l;
        Long l2;
        wni wniVar;
        hyx hyxVar;
        gzx gzxVar;
        lni lniVar;
        List<UserListItemResponse> userListItems;
        byte b = this.b;
        ihn ihnVar = this.d;
        Object obj2 = null;
        switch (b) {
            case 0:
                final lvw lvwVar = (lvw) obj;
                lvwVar.getClass();
                kvw kvwVar = lvwVar.d;
                yni.b.getClass();
                tfj.i(kvwVar, xni.b, "performSyncObservable", null, 12);
                final wni wniVar2 = this.c;
                wniVar2.v();
                final byte b2 = 1;
                wniVar2.u = true;
                long jP = wniVar2.l.k.p();
                nvy nvyVarA = wniVar2.s.a(jP);
                ((nni) wniVar2.n).a.Z();
                final byte b3 = 0;
                qgn.k(qgn.k(qgn.k(new vf3(new uin() { // from class: uni
                    @Override // defpackage.uin
                    public final void f(ihn ihnVar2) {
                        eaz eazVar;
                        ruw ruwVar;
                        String str;
                        vfy vfyVarO;
                        byte b4 = b2;
                        lvw lvwVar2 = lvwVar;
                        wni wniVar3 = wniVar2;
                        switch (b4) {
                            case 0:
                                rni rniVar = new rni(wniVar3, ihnVar2, (byte) 2);
                                pji pjiVar = qji.a;
                                ofy ofyVar = lvwVar2.a;
                                eazVar = lvwVar2.b;
                                str = "syncListItemsDeviceToServer";
                                ruwVar = new ruw("syncListItemsDeviceToServer", lvwVar2.c);
                                lvw lvwVar3 = new lvw(ofyVar, eazVar, ruwVar);
                                phd.r("syncListItemsDeviceToServer", ofyVar.o(), eazVar, ruwVar);
                                try {
                                    rniVar.invoke(lvwVar3);
                                    vfyVarO = ofyVar.o();
                                } catch (Throwable th) {
                                    phd.k("syncListItemsDeviceToServer", ofyVar.o(), eazVar, lvwVar3.c);
                                    throw th;
                                }
                                break;
                            default:
                                rni rniVar2 = new rni(wniVar3, ihnVar2, (byte) 1);
                                dqi dqiVar = eqi.c;
                                ofy ofyVar2 = lvwVar2.a;
                                eazVar = lvwVar2.b;
                                str = "syncListsDeviceToServer";
                                ruwVar = new ruw("syncListsDeviceToServer", lvwVar2.c);
                                lvw lvwVar4 = new lvw(ofyVar2, eazVar, ruwVar);
                                phd.r("syncListsDeviceToServer", ofyVar2.o(), eazVar, ruwVar);
                                try {
                                    rniVar2.invoke(lvwVar4);
                                    vfyVarO = ofyVar2.o();
                                } catch (Throwable th2) {
                                    phd.k("syncListsDeviceToServer", ofyVar2.o(), eazVar, lvwVar4.c);
                                    throw th2;
                                }
                                break;
                        }
                        phd.k(str, vfyVarO, eazVar, ruwVar);
                    }
                }, (byte) 2), new vf3(new z5e(wniVar2, lvwVar, jP, (byte) 1), (byte) 2)), new vf3(new uin() { // from class: uni
                    @Override // defpackage.uin
                    public final void f(ihn ihnVar2) {
                        eaz eazVar;
                        ruw ruwVar;
                        String str;
                        vfy vfyVarO;
                        byte b4 = b3;
                        lvw lvwVar2 = lvwVar;
                        wni wniVar3 = wniVar2;
                        switch (b4) {
                            case 0:
                                rni rniVar = new rni(wniVar3, ihnVar2, (byte) 2);
                                pji pjiVar = qji.a;
                                ofy ofyVar = lvwVar2.a;
                                eazVar = lvwVar2.b;
                                str = "syncListItemsDeviceToServer";
                                ruwVar = new ruw("syncListItemsDeviceToServer", lvwVar2.c);
                                lvw lvwVar3 = new lvw(ofyVar, eazVar, ruwVar);
                                phd.r("syncListItemsDeviceToServer", ofyVar.o(), eazVar, ruwVar);
                                try {
                                    rniVar.invoke(lvwVar3);
                                    vfyVarO = ofyVar.o();
                                } catch (Throwable th) {
                                    phd.k("syncListItemsDeviceToServer", ofyVar.o(), eazVar, lvwVar3.c);
                                    throw th;
                                }
                                break;
                            default:
                                rni rniVar2 = new rni(wniVar3, ihnVar2, (byte) 1);
                                dqi dqiVar = eqi.c;
                                ofy ofyVar2 = lvwVar2.a;
                                eazVar = lvwVar2.b;
                                str = "syncListsDeviceToServer";
                                ruwVar = new ruw("syncListsDeviceToServer", lvwVar2.c);
                                lvw lvwVar4 = new lvw(ofyVar2, eazVar, ruwVar);
                                phd.r("syncListsDeviceToServer", ofyVar2.o(), eazVar, ruwVar);
                                try {
                                    rniVar2.invoke(lvwVar4);
                                    vfyVarO = ofyVar2.o();
                                } catch (Throwable th2) {
                                    phd.k("syncListsDeviceToServer", ofyVar2.o(), eazVar, lvwVar4.c);
                                    throw th2;
                                }
                                break;
                        }
                        phd.k(str, vfyVarO, eazVar, ruwVar);
                    }
                }, (byte) 2)), new vf3(new fu8((Object) wniVar2, (Object) lvwVar, (Object) nvyVarA.getValue(), jP, (byte) 2), (byte) 2)).b(new vnh(new sni(), new m00(new gd8((Object) wniVar2, (Object) lvwVar, (Object) ihnVar, (byte) 29), (byte) 28), new tni(wniVar2, lvwVar, jP)));
                ihnVar.a();
                return Unit.a;
            case 1:
                return a(obj);
            default:
                lvw lvwVar2 = (lvw) obj;
                lvwVar2.getClass();
                kvw kvwVar2 = lvwVar2.d;
                Long l3 = -1L;
                wni wniVar3 = this.c;
                hyx hyxVar2 = wniVar3.m;
                gzx gzxVar2 = wniVar3.r;
                lni lniVar2 = wniVar3.n;
                try {
                    jpi jpiVar = ((nni) lniVar2).a;
                    jpiVar.getClass();
                    Object objE = new vf3(new xoi(jpiVar, (byte) 3), (byte) 2).e(null);
                    objE.getClass();
                    List<r020> list = (List) objE;
                    int size = list.size();
                    lvwVar2.g(Integer.valueOf(size), "list_items_to_sync");
                    kvw kvwVar3 = lvwVar2.d;
                    qji.a.getClass();
                    tfj.c(kvwVar3, pji.b, d6e.h(size, "syncListItemsDeviceToServer - ", " list items to sync to server"), null, 12);
                    for (r020 r020Var : list) {
                        fy10 fy10Var = (fy10) ((nni) lniVar2).a.f0(r020Var.getListLocalId()).e(obj2);
                        if (fy10Var != null) {
                            boolean markedForDeletion = r020Var.getMarkedForDeletion();
                            syx syxVar = syx.a;
                            if (markedForDeletion) {
                                Long remoteId = r020Var.getRemoteId();
                                pji pjiVar = qji.a;
                                pjiVar.getClass();
                                String str = pji.b;
                                tfj.b(kvwVar2, str, "Attempting deletion of list item " + remoteId, null, 12);
                                Long remoteId2 = r020Var.getRemoteId();
                                if ((remoteId2 != null ? remoteId2.longValue() : 0L) > 0) {
                                    long remoteId3 = fy10Var.getRemoteId();
                                    Long remoteId4 = r020Var.getRemoteId();
                                    remoteId4.getClass();
                                    qgn<UserListItemDeleteResponse> qgnVarDeleteListItem = ((iyx) hyxVar2).a.deleteListItem(remoteId3, remoteId4.longValue(), syxVar);
                                    l2 = l3;
                                    qni qniVar = new qni(new oni(wniVar3, (byte) 1), (byte) 0);
                                    qgnVarDeleteListItem.getClass();
                                    UserListItemDeleteResponse userListItemDeleteResponse = (UserListItemDeleteResponse) new qin(qgnVarDeleteListItem, qniVar, (byte) 1).e(null);
                                    if (userListItemDeleteResponse == null) {
                                        qji.m(lvwVar2, r020Var.getRemoteId(), fy10Var.getRemoteId());
                                    } else {
                                        gzxVar2.getClass();
                                        if (cn3.Y(userListItemDeleteResponse)) {
                                            v2y v2yVar = s0y.a;
                                            s0y s0yVarY = s9j.y(userListItemDeleteResponse, gzxVar2);
                                            Iterator it = gzx.b(userListItemDeleteResponse.getErrors()).iterator();
                                            while (it.hasNext()) {
                                                wniVar3.B((String) it.next());
                                            }
                                            if (r9j.M(s0yVarY, new j0y[]{a0y.d, g0y.d}, false)) {
                                                qji.c(lvwVar2, r020Var.getRemoteId(), fy10Var.getRemoteId(), s0yVarY);
                                                try {
                                                    jq6.n0(((nni) lniVar2).c(r020Var.getId()));
                                                } catch (Throwable th) {
                                                    qji.o().accept(th);
                                                    wniVar3.C(th);
                                                }
                                            } else {
                                                qji.u(lvwVar2, r020Var.getItemRemoteId(), fy10Var.getRemoteId(), s0yVarY);
                                            }
                                        } else {
                                            Long itemRemoteId = r020Var.getItemRemoteId();
                                            pjiVar.getClass();
                                            tfj.b(kvwVar2, str, "Server reported item deleted " + itemRemoteId, null, 12);
                                            try {
                                                jq6.n0(((nni) lniVar2).c(r020Var.getId()));
                                            } catch (Throwable th2) {
                                                qji.o().accept(th2);
                                                wniVar3.C(th2);
                                            }
                                        }
                                    }
                                } else {
                                    l2 = l3;
                                    Long remoteId5 = r020Var.getRemoteId();
                                    pjiVar.getClass();
                                    tfj.b(kvwVar2, str, "Deleting local only list item " + remoteId5, null, 12);
                                    try {
                                        jq6.n0(((nni) lniVar2).c(r020Var.getId()));
                                    } catch (Throwable th3) {
                                        qji.o().accept(th3);
                                        wniVar3.C(th3);
                                    }
                                }
                                l3 = l2;
                                obj2 = null;
                                break;
                            } else {
                                l = l3;
                                Long itemRemoteId2 = r020Var.getItemRemoteId();
                                Long itemRemoteId3 = (itemRemoteId2 != null && itemRemoteId2.longValue() == 0) ? null : r020Var.getItemRemoteId();
                                if (itemRemoteId3 != null) {
                                    wniVar = wniVar3;
                                    hyxVar = hyxVar2;
                                    gzxVar = gzxVar2;
                                    lniVar = lniVar2;
                                } else if (vni.a[r020Var.getType().ordinal()] == 1) {
                                    qji.a.getClass();
                                    wniVar = wniVar3;
                                    hyxVar = hyxVar2;
                                    gzxVar = gzxVar2;
                                    lniVar = lniVar2;
                                    tfj.h(kvwVar2, pji.b, "trail_list_item_no_canonical_id_plat-6335", null, null, luv.b(pfj.a), 12);
                                    itemRemoteId3 = l;
                                } else {
                                    wniVar = wniVar3;
                                    hyxVar = hyxVar2;
                                    gzxVar = gzxVar2;
                                    lniVar = lniVar2;
                                    try {
                                        dck dckVar = wniVar.o;
                                        Long itemLocalId = r020Var.getItemLocalId();
                                        itemLocalId.getClass();
                                        Long l4 = (Long) new qin(dckVar.a.c0(itemLocalId.longValue()), new api(new r3j((byte) 28), (byte) 19), (byte) 0).d();
                                        long jLongValue = l4.longValue();
                                        Long itemLocalId2 = r020Var.getItemLocalId();
                                        qji.a.getClass();
                                        tfj.b(kvwVar2, pji.b, "Found remote id " + jLongValue + " for map local id " + itemLocalId2, null, 12);
                                        itemRemoteId3 = l4;
                                    } catch (Exception e) {
                                        Long itemLocalId3 = r020Var.getItemLocalId();
                                        qji.a.getClass();
                                        tfj.k(kvwVar2, pji.b, "Error retrieving map for local id " + itemLocalId3, e, null, null, 24);
                                        wniVar.C(e);
                                        itemRemoteId3 = l;
                                    }
                                }
                                if (itemRemoteId3.longValue() <= 0) {
                                    qji.j(lvwVar2, r020Var);
                                } else {
                                    qji.i(lvwVar2, r020Var, fy10Var.getRemoteId(), itemRemoteId3.longValue());
                                    long remoteId6 = fy10Var.getRemoteId();
                                    String serializedName = r020Var.getType().getSerializedName();
                                    long jLongValue2 = itemRemoteId3.longValue();
                                    iyx iyxVar = (iyx) hyxVar;
                                    iyxVar.getClass();
                                    serializedName.getClass();
                                    qgn<UserListItemCollectionResponse> qgnVarCreateListItem = iyxVar.a.createListItem(remoteId6, serializedName, jLongValue2, syxVar);
                                    qni qniVar2 = new qni(new oni(wniVar, (byte) 2), (byte) 1);
                                    qgnVarCreateListItem.getClass();
                                    UserListItemCollectionResponse userListItemCollectionResponse = (UserListItemCollectionResponse) new qin(qgnVarCreateListItem, qniVar2, (byte) 1).e(null);
                                    if (userListItemCollectionResponse == null || (userListItems = userListItemCollectionResponse.getUserListItems()) == null || !(!userListItems.isEmpty())) {
                                        gzxVar.getClass();
                                        if (cn3.Y(userListItemCollectionResponse)) {
                                            v2y v2yVar2 = s0y.a;
                                            s0y s0yVarY2 = s9j.y(userListItemCollectionResponse, gzxVar);
                                            Iterator it2 = gzx.b(userListItemCollectionResponse.getErrors()).iterator();
                                            while (it2.hasNext()) {
                                                wniVar.B((String) it2.next());
                                            }
                                            if (Intrinsics.f(s0yVarY2, p0y.d)) {
                                                qji.p(lvwVar2, r020Var, fy10Var.getRemoteId(), s0yVarY2);
                                                jq6.o0(((nni) lniVar).c(r020Var.getId()), qji.b());
                                            } else {
                                                qji.s(lvwVar2, r020Var.getRemoteId(), fy10Var.getRemoteId(), s0yVarY2);
                                            }
                                        } else {
                                            qji.s(lvwVar2, r020Var.getRemoteId(), fy10Var.getRemoteId(), null);
                                        }
                                    } else {
                                        r020 r020VarCopy = r020Var.copy((1791 & 1) != 0 ? r020Var.id : 0L, (1791 & 2) != 0 ? r020Var.remoteId : userListItemCollectionResponse.getUserListItems().get(0).getRemoteId(), (1791 & 4) != 0 ? r020Var.listLocalId : 0L, (1791 & 8) != 0 ? r020Var.type : null, (1791 & 16) != 0 ? r020Var.itemRemoteId : null, (1791 & 32) != 0 ? r020Var.itemLocalId : null, (1791 & 64) != 0 ? r020Var.sortOrder : 0L, (1791 & 128) != 0 ? r020Var.markedForSync : false, (1791 & 256) != 0 ? r020Var.markedForDeletion : false, (1791 & 512) != 0 ? r020Var.createdAt : null, (1791 & 1024) != 0 ? r020Var.updatedAt : null);
                                        long id = r020VarCopy.getId();
                                        Long remoteId7 = r020VarCopy.getRemoteId();
                                        qji.a.getClass();
                                        tfj.b(kvwVar2, pji.b, "Server created list item local id " + id + " remote id " + remoteId7, null, 12);
                                        jpi jpiVar2 = ((nni) lniVar).a;
                                        jpiVar2.getClass();
                                        jq6.o0(new vf3(new qoi(jpiVar2, r020VarCopy, (byte) 0), (byte) 2), qji.b());
                                    }
                                }
                                wniVar3 = wniVar;
                                hyxVar2 = hyxVar;
                                gzxVar2 = gzxVar;
                                lniVar2 = lniVar;
                                kvwVar2 = kvwVar2;
                            }
                            ihnVar.b(e);
                            return Unit.a;
                        }
                        l = l3;
                        wni wniVar4 = wniVar3;
                        long listLocalId = r020Var.getListLocalId();
                        qji.a.getClass();
                        kvwVar2 = kvwVar2;
                        tfj.k(kvwVar2, pji.b, "Unable to sync list item for listLocalId " + listLocalId + ": No list found", null, null, null, 28);
                        wniVar3 = wniVar4;
                        hyxVar2 = hyxVar2;
                        gzxVar2 = gzxVar2;
                        lniVar2 = lniVar2;
                        obj2 = null;
                        l3 = l;
                    }
                    ihnVar.a();
                    break;
                } catch (Exception e2) {
                    ihnVar.b(e2);
                }
                return Unit.a;
        }
    }
}
