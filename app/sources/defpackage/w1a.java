package defpackage;

import com.qazaqtour.model.rpc.response.UserListItemResponse;
import com.qazaqtour.model.rpc.response.conversions.UserListItemResponseConversions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w1a implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ w1a(Object obj, long j, Object obj2, long j2, Object obj3, byte b) {
        this.b = b;
        this.e = obj;
        this.c = j;
        this.f = obj2;
        this.d = j2;
        this.g = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01bc A[Catch: Exception -> 0x01ae, TryCatch #1 {Exception -> 0x01ae, blocks: (B:46:0x0168, B:53:0x018b, B:55:0x0191, B:58:0x01b1, B:59:0x01b6, B:61:0x01bc, B:62:0x01dd, B:63:0x01fb, B:65:0x0201, B:67:0x020e, B:69:0x0214, B:70:0x0218, B:76:0x0278, B:78:0x027e, B:79:0x029a, B:75:0x0270, B:52:0x0183, B:49:0x0171, B:72:0x025e), top: B:88:0x0168, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0201 A[Catch: Exception -> 0x01ae, TryCatch #1 {Exception -> 0x01ae, blocks: (B:46:0x0168, B:53:0x018b, B:55:0x0191, B:58:0x01b1, B:59:0x01b6, B:61:0x01bc, B:62:0x01dd, B:63:0x01fb, B:65:0x0201, B:67:0x020e, B:69:0x0214, B:70:0x0218, B:76:0x0278, B:78:0x027e, B:79:0x029a, B:75:0x0270, B:52:0x0183, B:49:0x0171, B:72:0x025e), top: B:88:0x0168, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x027e A[Catch: Exception -> 0x01ae, TryCatch #1 {Exception -> 0x01ae, blocks: (B:46:0x0168, B:53:0x018b, B:55:0x0191, B:58:0x01b1, B:59:0x01b6, B:61:0x01bc, B:62:0x01dd, B:63:0x01fb, B:65:0x0201, B:67:0x020e, B:69:0x0214, B:70:0x0218, B:76:0x0278, B:78:0x027e, B:79:0x029a, B:75:0x0270, B:52:0x0183, B:49:0x0171, B:72:0x025e), top: B:88:0x0168, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x025e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x01bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x027e, please report this as an issue */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object fctVar;
        byte b;
        Object fctVar2;
        Throwable thB;
        r020 r020Var;
        byte b2 = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                v71 v71Var = (v71) obj4;
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.L(yr9Var, v71Var, this.c, 0.0f, (tdx) obj3, 52);
                yr9.L(yr9Var, v71Var, this.d, 0.0f, (tdx) obj2, 52);
                break;
            default:
                hvp hvpVar = (hvp) obj4;
                jpi jpiVar = (jpi) obj3;
                ihn ihnVar = (ihn) obj2;
                List list = (List) obj;
                hvpVar.e("Network request complete");
                int size = list.size();
                StringBuilder sb = new StringBuilder("Processing ");
                sb.append(size);
                sb.append(" items for list ");
                long j = this.c;
                sb.append(j);
                y.a("ListWorker", sb.toString());
                v78 v78Var = jpiVar.s;
                StringBuilder sbP = fbu.p(j, "handleUserListItemsCollectionResponse - ", ", ");
                long j2 = this.d;
                sbP.append(j2);
                hvp hvpVar2 = new hvp("ListWorker", sbP.toString());
                List list2 = list;
                if (!list2.isEmpty()) {
                    hvpVar2.e(list.size() + " items to process");
                }
                fy10 fy10VarC = v78Var.m.c(j2, j);
                ArrayList arrayListO0 = fy10VarC != null ? CollectionsKt.O0(((a120) v78Var.d.U()).c(fy10VarC.getLocalId())) : new ArrayList();
                if (!list2.isEmpty()) {
                    List list3 = list;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(UserListItemResponseConversions.toUserListItem2((UserListItemResponse) it.next()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : arrayList) {
                        if (((r020) obj5).getType() == r020.b.Trail) {
                            arrayList2.add(obj5);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Long itemRemoteId = ((r020) it2.next()).getItemRemoteId();
                        v30 v30Var = itemRemoteId != null ? new v30(itemRemoteId.longValue()) : null;
                        if (v30Var != null) {
                            arrayList3.add(v30Var);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj6 : arrayList) {
                        r020 r020Var2 = (r020) obj6;
                        if (r020Var2.getType() == r020.b.Map || r020Var2.getType() == r020.b.Recording) {
                            arrayList4.add(obj6);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        Long itemRemoteId2 = ((r020) it3.next()).getItemRemoteId();
                        itemRemoteId2.getClass();
                        arrayList5.add(itemRemoteId2);
                    }
                    try {
                        byte b3 = 0;
                        if (arrayList3.isEmpty()) {
                            if (!arrayList5.isEmpty()) {
                                ln1.B0(jpiVar.v.h0(arrayList5, false), "ListWorker", "Error retrieving map ids " + arrayList5, null, 4);
                                hvpVar2.e("Map retrieval started");
                            }
                            cn1.k0(qgn.t(arrayList), new y5i((byte) 19), null, new voi(arrayListO0, fy10VarC, jpiVar, b3), 2);
                            ArrayList arrayList6 = new ArrayList();
                            while (r8.hasNext()) {
                                r020Var = (r020) obj;
                                if (r020Var.getMarkedForSync()) {
                                }
                            }
                            int size2 = arrayList6.size();
                            fy10VarC.getClass();
                            y.e("ListWorker", "Removing " + size2 + " items from list " + fy10VarC.getLocalId());
                            a120 a120Var = (a120) v78Var.d.U();
                            bvt bvtVar = a120Var.a;
                            x020 x020Var = new x020(a120Var, arrayList6, b3);
                            b = 1;
                            ((Number) khg.x0(bvtVar, false, true, x020Var)).intValue();
                            if (!arrayList3.isEmpty()) {
                                ect ectVar = gct.c;
                                fctVar2 = (List) gn1.U(h.b, new gpi(jpiVar, arrayList3, null, b));
                                thB = gct.b(fctVar2);
                                if (thB != null) {
                                    tfj.k(jpiVar.B, "ListWorker", "Error retrieving trail ids " + arrayList3, thB, null, null, 24);
                                }
                                hvpVar2.e("Follow up trail retrieval started");
                            }
                        } else {
                            try {
                                ect ectVar2 = gct.c;
                                fctVar = (List) gn1.U(h.b, new gpi(jpiVar, arrayList3, null, b3));
                            } catch (Throwable th) {
                                ect ectVar3 = gct.c;
                                fctVar = new fct(th);
                            }
                            Throwable thB2 = gct.b(fctVar);
                            if (thB2 != null) {
                                tfj.k(jpiVar.B, "ListWorker", "Error retrieving trail ids " + arrayList3, thB2, null, null, 24);
                            }
                            hvpVar2.e("Trail retrieval started");
                            if (!arrayList5.isEmpty()) {
                                ln1.B0(jpiVar.v.h0(arrayList5, false), "ListWorker", "Error retrieving map ids " + arrayList5, null, 4);
                                hvpVar2.e("Map retrieval started");
                            }
                            cn1.k0(qgn.t(arrayList), new y5i((byte) 19), null, new voi(arrayListO0, fy10VarC, jpiVar, b3), 2);
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj7 : arrayListO0) {
                                r020Var = (r020) obj7;
                                if (r020Var.getMarkedForSync() && !r020Var.getMarkedForDeletion()) {
                                    arrayList7.add(obj7);
                                }
                            }
                            int size3 = arrayList7.size();
                            fy10VarC.getClass();
                            y.e("ListWorker", "Removing " + size3 + " items from list " + fy10VarC.getLocalId());
                            a120 a120Var2 = (a120) v78Var.d.U();
                            bvt bvtVar2 = a120Var2.a;
                            x020 x020Var2 = new x020(a120Var2, arrayList7, b3);
                            b = 1;
                            ((Number) khg.x0(bvtVar2, false, true, x020Var2)).intValue();
                            if (!arrayList3.isEmpty()) {
                                try {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = (List) gn1.U(h.b, new gpi(jpiVar, arrayList3, null, b));
                                } catch (Throwable th2) {
                                    ect ectVar5 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                thB = gct.b(fctVar2);
                                if (thB != null) {
                                    tfj.k(jpiVar.B, "ListWorker", "Error retrieving trail ids " + arrayList3, thB, null, null, 24);
                                }
                                hvpVar2.e("Follow up trail retrieval started");
                            }
                        }
                    } catch (Exception e) {
                        y.b("ListWorker", "Error updating list items: " + arrayList3, e);
                    }
                }
                hvpVar2.b("");
                ihnVar.a();
                hvpVar.b("");
                break;
        }
        return Unit.a;
    }
}
