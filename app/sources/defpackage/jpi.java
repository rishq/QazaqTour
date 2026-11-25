package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.model.MapIdentifier;
import com.alltrails.model.rpc.response.UserListCollectionResponse;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jpi extends jal implements jjc {
    public final io6 A;
    public final tfj B;
    public final s9 C;
    public final vyi D;
    public final v78 s;
    public final IAllTrailsService t;
    public final ti00 u;
    public final sfk v;
    public final hm2 w;
    public final q0b x;
    public final q0b y;
    public final q0b z;

    public jpi(v78 v78Var, IAllTrailsService iAllTrailsService, ti00 ti00Var, sfk sfkVar, hm2 hm2Var, q0b q0bVar, q0b q0bVar2, q0b q0bVar3, io6 io6Var, tfj tfjVar, s9 s9Var, vyi vyiVar) {
        iAllTrailsService.getClass();
        ti00Var.getClass();
        sfkVar.getClass();
        hm2Var.getClass();
        io6Var.getClass();
        tfjVar.getClass();
        s9Var.getClass();
        this.s = v78Var;
        this.t = iAllTrailsService;
        this.u = ti00Var;
        this.v = sfkVar;
        this.w = hm2Var;
        this.x = q0bVar;
        this.y = q0bVar2;
        this.z = q0bVar3;
        this.A = io6Var;
        this.B = tfjVar;
        this.C = s9Var;
        this.D = vyiVar;
    }

    public static /* synthetic */ dfw d0(jpi jpiVar, long j, mb20 mb20Var, int i) {
        boolean z = (i & 2) == 0;
        if ((i & 16) != 0) {
            mb20Var = null;
        }
        return jpiVar.c0(j, z, null, null, mb20Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    public final h220 a0(fy10 fy10Var, List list, boolean z, boolean z2) {
        ArrayList arrayList;
        Object fctVar;
        ?? arrayList2;
        ?? r4;
        ?? r5;
        ?? r6;
        list.getClass();
        hvp hvpVar = new hvp("ListWorker", d6e.i(fy10Var.getLocalId(), "constructUserListItemsWrapper - "));
        h220 h220Var = new h220(fy10Var);
        List list2 = list;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list2) {
            if (((r020) obj).getType() == r020.b.Trail) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (true) {
            r6 = 0;
            r5 = 0;
            r4 = 0;
            if (!it.hasNext()) {
                break;
            }
            Long itemRemoteId = ((r020) it.next()).getItemRemoteId();
            v30 v30VarA = itemRemoteId != null ? v30.a(itemRemoteId.longValue()) : null;
            if (v30VarA != null) {
                arrayList4.add(v30VarA);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : list2) {
            r020 r020Var = (r020) obj2;
            if (r020Var.getType() == r020.b.Map || r020Var.getType() == r020.b.Recording) {
                if (r020Var.getItemRemoteId() != null) {
                    arrayList5.add(obj2);
                }
            }
        }
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            Long itemRemoteId2 = ((r020) it2.next()).getItemRemoteId();
            itemRemoteId2.getClass();
            arrayList6.add(itemRemoteId2);
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : list2) {
            r020 r020Var2 = (r020) obj3;
            if (r020Var2.getType() == r020.b.Map || r020Var2.getType() == r020.b.Recording) {
                if (r020Var2.getItemLocalId() != null) {
                    arrayList7.add(obj3);
                }
            }
        }
        ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList7));
        Iterator it3 = arrayList7.iterator();
        while (it3.hasNext()) {
            Long itemLocalId = ((r020) it3.next()).getItemLocalId();
            itemLocalId.getClass();
            arrayList8.add(itemLocalId);
        }
        if (z) {
            hvpVar.e("Skipping retrieval of trails");
        } else {
            hvpVar.e(arrayList4.size() + " trails to retrieve " + arrayList6.size() + " maps to retrieve and " + arrayList8.size() + " local maps to retrieve");
            boolean zBooleanValue = ((Boolean) new gzh(fy10Var, HttpConstants.CR).invoke(this.C.a.k)).booleanValue();
            try {
                ect ectVar = gct.c;
                arrayList = arrayList4;
                try {
                    fctVar = (List) gn1.V(new q93((Object) this, (Serializable) arrayList, zBooleanValue, (Continuation) (r6 == true ? 1 : 0), (byte) 7));
                } catch (Throwable th) {
                    th = th;
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
            } catch (Throwable th2) {
                th = th2;
                arrayList = arrayList4;
            }
            Throwable thB = gct.b(fctVar);
            if (thB == null) {
                arrayList2 = new ArrayList();
                Iterator it4 = ((List) fctVar).iterator();
                while (it4.hasNext()) {
                    t60 t60VarO = aij.O((xkz) it4.next());
                    if (t60VarO != null) {
                        arrayList2.add(t60VarO);
                    }
                }
            } else {
                tfj.k(this.B, "ListWorker", "Unable to retrieve trails: " + arrayList, thB, null, null, 24);
                arrayList2 = y9a.b;
            }
            hvpVar.e(arrayList2.size() + " trails retrieved");
            h220Var.c = new ArrayList((Collection) arrayList2);
        }
        sfk sfkVar = this.v;
        byte b = 1;
        List list3 = (List) new xe5(sfkVar.h0(arrayList6, z2), new ktg((byte) 14), r4 == true ? 1 : 0, b).d();
        List list4 = (List) new xe5(new rew(new qbc(arrayList8, sfkVar, z2), (byte) 0), new ktg((byte) 15), r5 == true ? 1 : 0, b).d();
        list3.getClass();
        list4.getClass();
        ArrayList<b40> arrayListS0 = CollectionsKt.s0(list3, list4);
        ArrayList arrayList9 = new ArrayList();
        for (Object obj4 : list2) {
            r020 r020Var3 = (r020) obj4;
            if (r020Var3.getType() != r020.b.Trail) {
                if (!arrayListS0.isEmpty()) {
                    for (b40 b40Var : arrayListS0) {
                        if (!b40Var.getMarkedForDeletion()) {
                            long localId = b40Var.getLocalId();
                            Long itemLocalId2 = r020Var3.getItemLocalId();
                            if (itemLocalId2 == null || localId != itemLocalId2.longValue()) {
                                long remoteId = b40Var.getRemoteId();
                                Long itemRemoteId3 = r020Var3.getItemRemoteId();
                                if (itemRemoteId3 != null && remoteId == itemRemoteId3.longValue()) {
                                }
                            }
                        }
                    }
                }
            }
            arrayList9.add(obj4);
        }
        h220Var.b = arrayList9;
        hvpVar.e(list3.size() + " maps retrieved");
        h220Var.d = new ArrayList(arrayListS0);
        hvpVar.b("");
        return h220Var;
    }

    public final dfw c0(long j, boolean z, Integer num, String str, mb20 mb20Var) {
        return new dfw(new tew(oo3.S(this.A, new qb6(this, j, mb20Var, num, str, null, (byte) 2)), new moi(new y5i((byte) 24), (byte) 5), (byte) 1), new qni(new b91(this, j, z), (byte) 8));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e0(yk6 yk6Var) {
        fpi fpiVar;
        Object next;
        if (yk6Var instanceof fpi) {
            fpiVar = (fpi) yk6Var;
            int i = fpiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                fpiVar.j = i - Level.ALL_INT;
            } else {
                fpiVar = new fpi(this, yk6Var);
            }
        } else {
            fpiVar = new fpi(this, yk6Var);
        }
        Object objO = fpiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fpiVar.j;
        if (i2 == 0) {
            hzg.W(objO);
            long jP = this.w.k.p();
            fpiVar.j = 1;
            objO = p45.o(h0(jP, fy10.b.USER_BUILT_IN), k6l.FIRST, fpiVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        objO.getClass();
        Iterator it = ((Iterable) objO).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((fy10) next).getRemoteId() != 1000);
        fy10 fy10Var = (fy10) next;
        if (fy10Var != null) {
            return fy10Var.getPrivacyLevel();
        }
        return null;
    }

    public final qhn f0(long j) {
        return new vf3(new toi(this, j, (byte) 1), (byte) 2).E(this.z);
    }

    public final qhn g0(final long j, final long j2, final boolean z) {
        return new vf3(new uin() { // from class: bpi
            @Override // defpackage.uin
            public final void f(ihn ihnVar) {
                jpi jpiVar = this.b;
                ly10 ly10Var = jpiVar.s.m;
                long j3 = j2;
                long j4 = j;
                fy10 fy10VarC = ly10Var.c(j3, j4);
                if (fy10VarC != null) {
                    ihnVar.c(fy10VarC);
                }
                if (!z && fy10VarC != null) {
                    ihnVar.a();
                    return;
                }
                if (j4 <= 0 || j4 == 1001) {
                    ihnVar.a();
                    return;
                }
                qhn qhnVarM0 = jpiVar.m0(j4);
                sog sogVar = new sog(0, ihnVar, vhn.class, "onComplete", "onComplete()V", 0, (byte) 27);
                jq6.m0(qhnVarM0, cn1.h(new x32((Object) fy10VarC, j3, (Object) ihnVar, (byte) 11)), cn1.m(new pni(ihnVar, (byte) 7)), cn1.l(sogVar));
            }
        }, (byte) 2).E(this.z);
    }

    public final qhn h0(long j, fy10.b bVar) {
        return new vf3(new zq5(j, bVar, this), (byte) 2).E(this.z);
    }

    public final phn i0(fy10 fy10Var) {
        hvp hvpVar = new hvp("ListWorker", d6e.i(fy10Var.getLocalId(), "getUserListWithItemsForList - "));
        byte b = 5;
        return new phn(new qin(new vf3(lwi.R(((a120) this.s.d.U()).a, new String[]{r020.TABLE_NAME}, new ny10(fy10Var.getLocalId(), b)), b), new qni(new voi(hvpVar, this, fy10Var), (byte) 26), (byte) 0), new moi(new b30(hvpVar, (byte) 1), (byte) 2), cn1.f, cn1.e);
    }

    public final zd5 j0(long j, y60 y60Var) {
        y60Var.getClass();
        return new zd5(new rew(new z5e((Object) this, j, (Object) y60Var, (byte) 2), (byte) 0), new qni(new nwh(this, y60Var, HttpConstants.CR), (byte) 10), (byte) 2);
    }

    public final zd5 k0(long j, MapIdentifier mapIdentifier, r020.b bVar) {
        bVar.getClass();
        return new zd5(new rew(new fu8(this, j, bVar, mapIdentifier), (byte) 0), new qni(new nwh((Object) this, (Object) mapIdentifier, (byte) 14), (byte) 11), (byte) 2);
    }

    public final ehn l0(long j) {
        return new vf3(new toi(this, j, (byte) 8), (byte) 2).w(this.z);
    }

    public final qhn m0(long j) {
        return new vf3(new z5e(j, this, new IAllTrailsService.IdArrayRequest(j)), (byte) 2).E(this.z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        if (r13 == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n0(com.alltrails.invalid.localmunity.service.privacy.a r14, defpackage.yk6 r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.hpi
            if (r0 == 0) goto L13
            r0 = r15
            hpi r0 = (defpackage.hpi) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            hpi r0 = new hpi
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2c
            defpackage.hzg.W(r15)
            goto L9d
        L2c:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r5
        L32:
            com.alltrails.invalid.localmunity.service.privacy.a r14 = r0.h
            defpackage.hzg.W(r15)
        L37:
            r10 = r14
            goto L57
        L39:
            defpackage.hzg.W(r15)
            hm2 r15 = r13.w
            ws10 r15 = r15.k
            long r6 = r15.p()
            r0.h = r14
            r0.k = r4
            fy10$b r15 = fy10.b.USER_BUILT_IN
            qhn r15 = r13.h0(r6, r15)
            k6l r2 = defpackage.k6l.FIRST
            java.lang.Object r15 = defpackage.p45.o(r15, r2, r0)
            if (r15 != r1) goto L37
            goto L9c
        L57:
            r15.getClass()
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r14 = r15.iterator()
        L60:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L78
            java.lang.Object r15 = r14.next()
            r2 = r15
            fy10 r2 = (defpackage.fy10) r2
            long r6 = r2.getRemoteId()
            r8 = 1000(0x3e8, double:4.94E-321)
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 != 0) goto L60
            goto L79
        L78:
            r15 = r5
        L79:
            fy10 r15 = (defpackage.fy10) r15
            if (r15 == 0) goto L9d
            long r8 = r15.getLocalId()
            r0.h = r5
            r0.k = r3
            b22 r6 = new b22
            r11 = 0
            r12 = 5
            r7 = r13
            r6.<init>(r7, r8, r10, r11, r12)
            io6 r13 = r7.A
            java.lang.Object r13 = defpackage.ln1.K0(r13, r6, r0)
            vo6 r14 = defpackage.vo6.COROUTINE_SUSPENDED
            if (r13 != r14) goto L98
            goto L9a
        L98:
            kotlin.Unit r13 = kotlin.Unit.a
        L9a:
            if (r13 != r1) goto L9d
        L9c:
            return r1
        L9d:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jpi.n0(com.alltrails.invalid.localmunity.service.privacy.a, yk6):java.lang.Object");
    }

    public final qhn o0(fy10 fy10Var) {
        fy10Var.getClass();
        return new vf3(new ooi(fy10Var, this, (byte) 1), (byte) 2).E(this.z);
    }

    public final void p0(ihn ihnVar, UserListCollectionResponse userListCollectionResponse) {
        List<UserListCollectionResponse.NetworkUserList> userLists = userListCollectionResponse.getUserLists();
        if (userLists != null) {
            for (UserListCollectionResponse.NetworkUserList networkUserList : userLists) {
                if (networkUserList.getUserId() == 0) {
                    networkUserList.setUserId(networkUserList.user.getRemoteId());
                }
                fy10 fy10VarC = this.s.m.c(networkUserList.user.getRemoteId(), networkUserList.getRemoteId());
                if (fy10VarC != null) {
                    networkUserList.setLocalId(fy10VarC.getLocalId());
                    networkUserList.setNeedsReorder(fy10VarC.getNeedsReorder());
                }
                long remoteId = networkUserList.getRemoteId();
                if (remoteId == 1000 || remoteId == 1001 || remoteId == 1002 || remoteId == 1003) {
                    networkUserList.setType(fy10.b.USER_BUILT_IN);
                } else {
                    networkUserList.setType(fy10.b.USER_CUSTOM);
                }
                jq6.o0(o0(networkUserList), szr.w("ListWorker"));
                ihnVar.c(networkUserList);
            }
        }
    }
}
