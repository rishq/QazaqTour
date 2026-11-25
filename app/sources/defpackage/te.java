package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class te extends w1p {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final Object d;
    public final Object e;

    public te(sfk sfkVar, hm2 hm2Var, yyi yyiVar) {
        sfkVar.getClass();
        hm2Var.getClass();
        yyiVar.getClass();
        this.d = sfkVar;
        this.c = hm2Var;
        this.e = yyiVar;
    }

    @Override // defpackage.w1p
    public final Object a(x1p x1pVar) {
        u1p u1pVar;
        String str;
        switch (this.b) {
            case 0:
                x1pVar.getClass();
                return null;
            case 1:
                x1pVar.getClass();
                Integer num = x1pVar.b;
                List list = x1pVar.a;
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    u1pVar = null;
                } else {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            u1pVar = null;
                        } else if (!((u1p) it.next()).b.isEmpty()) {
                            int size = iIntValue - x1pVar.d;
                            int i = 0;
                            while (i < iz4.i(list) && size > iz4.i(((u1p) list.get(i)).b)) {
                                size -= ((u1p) list.get(i)).b.size();
                                i++;
                            }
                            u1pVar = size < 0 ? (u1p) CollectionsKt.U(list) : (u1p) list.get(i);
                        }
                    }
                }
                list.getClass();
                int iIndexOf = list.indexOf(u1pVar);
                u1p u1pVar2 = (u1p) CollectionsKt.W(iIndexOf + 1, list);
                if (u1pVar2 != null && (str = (String) u1pVar2.c) != null) {
                    return str;
                }
                u1p u1pVar3 = (u1p) CollectionsKt.W(iIndexOf - 1, list);
                if (u1pVar3 != null) {
                    return (String) u1pVar3.d;
                }
                return null;
            default:
                x1pVar.getClass();
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x023f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ac A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:15:0x0044, B:42:0x00a3, B:60:0x00e3, B:45:0x00a8, B:47:0x00ac, B:51:0x00b2, B:52:0x00b7, B:54:0x00bf, B:55:0x00ca, B:57:0x00d2, B:58:0x00dd, B:59:0x00e2, B:21:0x005a, B:34:0x0085, B:24:0x0067, B:26:0x006f, B:31:0x0078, B:35:0x0088, B:37:0x0090, B:39:0x0094), top: B:180:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7 A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:15:0x0044, B:42:0x00a3, B:60:0x00e3, B:45:0x00a8, B:47:0x00ac, B:51:0x00b2, B:52:0x00b7, B:54:0x00bf, B:55:0x00ca, B:57:0x00d2, B:58:0x00dd, B:59:0x00e2, B:21:0x005a, B:34:0x0085, B:24:0x0067, B:26:0x006f, B:31:0x0078, B:35:0x0088, B:37:0x0090, B:39:0x0094), top: B:180:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:15:0x0044, B:42:0x00a3, B:60:0x00e3, B:45:0x00a8, B:47:0x00ac, B:51:0x00b2, B:52:0x00b7, B:54:0x00bf, B:55:0x00ca, B:57:0x00d2, B:58:0x00dd, B:59:0x00e2, B:21:0x005a, B:34:0x0085, B:24:0x0067, B:26:0x006f, B:31:0x0078, B:35:0x0088, B:37:0x0090, B:39:0x0094), top: B:180:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:15:0x0044, B:42:0x00a3, B:60:0x00e3, B:45:0x00a8, B:47:0x00ac, B:51:0x00b2, B:52:0x00b7, B:54:0x00bf, B:55:0x00ca, B:57:0x00d2, B:58:0x00dd, B:59:0x00e2, B:21:0x005a, B:34:0x0085, B:24:0x0067, B:26:0x006f, B:31:0x0078, B:35:0x0088, B:37:0x0090, B:39:0x0094), top: B:180:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d2 A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:15:0x0044, B:42:0x00a3, B:60:0x00e3, B:45:0x00a8, B:47:0x00ac, B:51:0x00b2, B:52:0x00b7, B:54:0x00bf, B:55:0x00ca, B:57:0x00d2, B:58:0x00dd, B:59:0x00e2, B:21:0x005a, B:34:0x0085, B:24:0x0067, B:26:0x006f, B:31:0x0078, B:35:0x0088, B:37:0x0090, B:39:0x0094), top: B:180:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd A[Catch: all -> 0x004e, TryCatch #2 {all -> 0x004e, blocks: (B:15:0x0044, B:42:0x00a3, B:60:0x00e3, B:45:0x00a8, B:47:0x00ac, B:51:0x00b2, B:52:0x00b7, B:54:0x00bf, B:55:0x00ca, B:57:0x00d2, B:58:0x00dd, B:59:0x00e2, B:21:0x005a, B:34:0x0085, B:24:0x0067, B:26:0x006f, B:31:0x0078, B:35:0x0088, B:37:0x0090, B:39:0x0094), top: B:180:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009e, code lost:
    
        if (r3 == r4) goto L41;
     */
    @Override // defpackage.w1p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.r1p r23, defpackage.yk6 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te.c(r1p, yk6):java.lang.Object");
    }

    public v1p e(r1p r1pVar, wdn wdnVar, boolean z) {
        Object next;
        Object next2;
        boolean z2;
        int i;
        Object next3;
        String str;
        rcn rcnVar = (rcn) this.e;
        u9n u9nVar = (u9n) r1pVar.a();
        yto ytoVar = u9nVar != null ? u9nVar.b : new yto(0);
        ndn ndnVar = wdnVar.a;
        ArrayList arrayList = ndnVar.a;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            u9n u9nVar2 = null;
            if (!it.hasNext()) {
                rcnVar.getClass();
                ArrayList<t7n> arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((qig) it2.next()).b);
                }
                Iterator it3 = arrayList3.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!(((t7n) next) instanceof l7n));
                t7n t7nVar = (t7n) next;
                l7n l7nVar = t7nVar instanceof l7n ? (l7n) t7nVar : null;
                boolean z3 = (l7nVar == null || l7nVar.b) ? false : true;
                Iterator it4 = arrayList3.iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!(((t7n) next2) instanceof n7n));
                t7n t7nVar2 = (t7n) next2;
                n7n n7nVar = t7nVar2 instanceof n7n ? (n7n) t7nVar2 : null;
                boolean z4 = (n7nVar == null || n7nVar.b) ? false : true;
                if (arrayList3.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it5 = arrayList3.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            t7n t7nVar3 = (t7n) it5.next();
                            if (!(t7nVar3 instanceof d7n) && !Intrinsics.f(t7nVar3, e7n.a) && !(t7nVar3 instanceof l7n) && !(t7nVar3 instanceof n7n) && !(t7nVar3 instanceof k7n) && !(t7nVar3 instanceof o7n) && !(t7nVar3 instanceof s7n)) {
                                if (!(t7nVar3 instanceof g7n)) {
                                    if (!(t7nVar3 instanceof h7n)) {
                                        k530.a();
                                        return null;
                                    }
                                    if (!((h7n) t7nVar3).f) {
                                        z2 = true;
                                    }
                                } else if (!((g7n) t7nVar3).g) {
                                    z2 = true;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                    }
                }
                if (arrayList3.isEmpty()) {
                    i = 0;
                } else {
                    int i3 = 0;
                    for (t7n t7nVar4 : arrayList3) {
                        if (((t7nVar4 instanceof h7n) && !((h7n) t7nVar4).f) || ((t7nVar4 instanceof g7n) && !((g7n) t7nVar4).g)) {
                            i3++;
                            if (i3 < 0) {
                                iz4.o();
                                throw null;
                            }
                        }
                    }
                    i = i3;
                }
                rcnVar.a.b(new x85(t7nVar != null, t7nVar2 != null, z3, z4, z2, i));
                rcnVar.b.c(rcn.e, new qcn(rcnVar, t7nVar, t7nVar2, z3, z4, z2, i, null));
                if (arrayList2.isEmpty() && z) {
                    rcnVar.c(kf0.NoContent);
                    return new s1p(new jdn());
                }
                Iterator it6 = ndnVar.b.iterator();
                do {
                    if (!it6.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it6.next();
                } while (((mdn) next3).b != ldn.NEXT);
                mdn mdnVar = (mdn) next3;
                if (mdnVar != null && (str = mdnVar.a) != null) {
                    u9nVar2 = new u9n(str, new yto(ytoVar.a + ndnVar.a.size()));
                }
                return new u1p(arrayList2, null, u9nVar2, Level.ALL_INT, Level.ALL_INT);
            }
            Object next4 = it.next();
            int i4 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            t7n t7nVar5 = (t7n) next4;
            ndnVar.a.size();
            int iA = ytoVar.a(i2);
            r7n r7nVarR = iym.r(t7nVar5);
            arrayList2.add(new qig(iA, t7nVar5, false, false, r7nVarR != null ? r7nVarR.h() : false));
            i2 = i4;
        }
    }

    public te(s0o s0oVar, vge vgeVar, rcn rcnVar) {
        s0oVar.getClass();
        rcnVar.getClass();
        this.d = s0oVar;
        this.c = vgeVar;
        this.e = rcnVar;
    }

    public te(jpi jpiVar, hm2 hm2Var, czi cziVar) {
        jpiVar.getClass();
        hm2Var.getClass();
        cziVar.getClass();
        this.d = jpiVar;
        this.c = hm2Var;
        this.e = cziVar;
    }
}
