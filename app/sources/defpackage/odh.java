package defpackage;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class odh {
    public static final z5c a = sao.m(x4h.g);

    public static kch a(jlr jlrVar, dkl dklVar, p410 p410Var) {
        String strB0;
        dklVar.getClass();
        p410Var.getClass();
        uhe uheVar = ndh.a;
        uheVar.getClass();
        fdh fdhVar = (fdh) z7j.K(jlrVar, uheVar);
        String string = (fdhVar == null || (fdhVar.c & 1) != 1) ? "<init>" : dklVar.getString(fdhVar.d);
        if (fdhVar == null || (fdhVar.c & 2) != 2) {
            List list = jlrVar.f;
            list.getClass();
            List<xmr> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (xmr xmrVar : list2) {
                xmrVar.getClass();
                String strE = e(c8j.n0(xmrVar, p410Var), dklVar);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strB0 = CollectionsKt.b0(arrayList, "", "(", ")V", null, 56);
        } else {
            strB0 = dklVar.getString(fdhVar.e);
        }
        return new kch(string, strB0);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 java.lang.String, still in use, count: 2, list:
          (r4v2 java.lang.String) from 0x004a: IF  (r4v2 java.lang.String) == (null java.lang.String)  -> B:23:0x004c A[HIDDEN] (LINE:75)
          (r4v2 java.lang.String) from 0x004d: PHI (r4 I:??) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:22:0x004a, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static defpackage.jch b(defpackage.emr r4, defpackage.dkl r5, defpackage.p410 r6, boolean r7) {
        /*
            r4.getClass()
            r5.getClass()
            r6.getClass()
            uhe r0 = defpackage.ndh.d
            r0.getClass()
            java.lang.Object r0 = defpackage.z7j.K(r4, r0)
            hdh r0 = (defpackage.hdh) r0
            r1 = 0
            if (r0 != 0) goto L18
            goto L4c
        L18:
            int r2 = r0.c
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L21
            ddh r0 = r0.d
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 != 0) goto L27
            if (r7 == 0) goto L27
            goto L4c
        L27:
            if (r0 == 0) goto L31
            int r7 = r0.c
            r7 = r7 & r3
            if (r7 != r3) goto L31
            int r7 = r0.d
            goto L33
        L31:
            int r7 = r4.g
        L33:
            if (r0 == 0) goto L42
            int r2 = r0.c
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L42
            int r4 = r0.e
            java.lang.String r4 = r5.getString(r4)
            goto L4d
        L42:
            pmr r4 = defpackage.c8j.e0(r4, r6)
            java.lang.String r4 = e(r4, r5)
            if (r4 != 0) goto L4d
        L4c:
            return r1
        L4d:
            jch r6 = new jch
            java.lang.String r5 = r5.getString(r7)
            r6.<init>(r5, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.odh.b(emr, dkl, p410, boolean):jch");
    }

    public static kch c(xlr xlrVar, dkl dklVar, p410 p410Var) {
        String strConcat;
        xlrVar.getClass();
        dklVar.getClass();
        p410Var.getClass();
        uhe uheVar = ndh.b;
        uheVar.getClass();
        fdh fdhVar = (fdh) z7j.K(xlrVar, uheVar);
        int i = (fdhVar == null || (fdhVar.c & 1) != 1) ? xlrVar.g : fdhVar.d;
        if (fdhVar == null || (fdhVar.c & 2) != 2) {
            List listK = iz4.k(c8j.a0(xlrVar, p410Var));
            List list = xlrVar.q;
            list.getClass();
            List<xmr> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (xmr xmrVar : list2) {
                xmrVar.getClass();
                arrayList.add(c8j.n0(xmrVar, p410Var));
            }
            ArrayList arrayListS0 = CollectionsKt.s0(listK, arrayList);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayListS0));
            Iterator it = arrayListS0.iterator();
            while (it.hasNext()) {
                String strE = e((pmr) it.next(), dklVar);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(c8j.d0(xlrVar, p410Var), dklVar);
            if (strE2 == null) {
                return null;
            }
            strConcat = CollectionsKt.b0(arrayList2, "", "(", ")", null, 56).concat(strE2);
        } else {
            strConcat = dklVar.getString(fdhVar.e);
        }
        return new kch(dklVar.getString(i), strConcat);
    }

    public static final boolean d(emr emrVar) {
        emrVar.getClass();
        j6d j6dVarA = cch.a();
        Object objK = emrVar.k(ndh.e);
        objK.getClass();
        return j6dVarA.d(((Number) objK).intValue()).booleanValue();
    }

    public static String e(pmr pmrVar, dkl dklVar) {
        if (pmrVar.p()) {
            return nn4.b(dklVar.b(pmrVar.j));
        }
        return null;
    }

    public static final Pair f(String[] strArr, String[] strArr2) throws InvalidProtocolBufferException {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bc3.a(strArr));
        qch qchVarH = h(byteArrayInputStream, strArr2);
        bdh bdhVar = flr.I;
        bdhVar.getClass();
        hs4 hs4Var = new hs4(byteArrayInputStream);
        s4 s4Var = (s4) bdhVar.b(hs4Var, a);
        try {
            hs4Var.a(0);
            if (s4Var.a()) {
                return new Pair(qchVarH, (flr) s4Var);
            }
            InvalidProtocolBufferException invalidProtocolBufferExceptionA = new UninitializedMessageException().a();
            invalidProtocolBufferExceptionA.b = s4Var;
            throw invalidProtocolBufferExceptionA;
        } catch (InvalidProtocolBufferException e) {
            e.b = s4Var;
            throw e;
        }
    }

    public static final Pair g(String[] strArr, String[] strArr2) {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bc3.a(strArr));
        qch qchVarH = h(byteArrayInputStream, strArr2);
        bdh bdhVar = xlr.A;
        bdhVar.getClass();
        hs4 hs4Var = new hs4(byteArrayInputStream);
        s4 s4Var = (s4) bdhVar.b(hs4Var, a);
        try {
            hs4Var.a(0);
            if (s4Var.a()) {
                return new Pair(qchVarH, (xlr) s4Var);
            }
            InvalidProtocolBufferException invalidProtocolBufferExceptionA = new UninitializedMessageException().a();
            invalidProtocolBufferExceptionA.b = s4Var;
            throw invalidProtocolBufferExceptionA;
        } catch (InvalidProtocolBufferException e) {
            e.b = s4Var;
            throw e;
        }
    }

    public static qch h(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        mdh mdhVar = (mdh) mdh.i.a(byteArrayInputStream, a);
        mdhVar.getClass();
        return new qch(mdhVar, strArr);
    }

    public static final Pair i(String[] strArr, String[] strArr2) throws InvalidProtocolBufferException {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bc3.a(strArr));
        qch qchVarH = h(byteArrayInputStream, strArr2);
        bdh bdhVar = bmr.m;
        bdhVar.getClass();
        hs4 hs4Var = new hs4(byteArrayInputStream);
        s4 s4Var = (s4) bdhVar.b(hs4Var, a);
        try {
            hs4Var.a(0);
            if (s4Var.a()) {
                return new Pair(qchVarH, (bmr) s4Var);
            }
            InvalidProtocolBufferException invalidProtocolBufferExceptionA = new UninitializedMessageException().a();
            invalidProtocolBufferExceptionA.b = s4Var;
            throw invalidProtocolBufferExceptionA;
        } catch (InvalidProtocolBufferException e) {
            e.b = s4Var;
            throw e;
        }
    }
}
