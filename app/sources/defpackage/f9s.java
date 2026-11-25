package defpackage;

import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f9s implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ f9s(long j, byte b) {
        this.b = b;
        this.c = j;
    }

    private final Object a(Object obj) throws Exception {
        Boolean boolValueOf;
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT * FROM trail_photos WHERE user_local_id = ?");
        try {
            ufuVarI1.p(1, j);
            int iG = syi.G(ufuVarI1, "id");
            int iG2 = syi.G(ufuVarI1, "remote_id");
            int iG3 = syi.G(ufuVarI1, "created_at");
            int iG4 = syi.G(ufuVarI1, "updated_at");
            int iG5 = syi.G(ufuVarI1, LinkHeader.Parameters.Title);
            int iG6 = syi.G(ufuVarI1, "description");
            int iG7 = syi.G(ufuVarI1, "location_id");
            int iG8 = syi.G(ufuVarI1, "user_local_id");
            int iG9 = syi.G(ufuVarI1, "local_path");
            int iG10 = syi.G(ufuVarI1, "like_count");
            int iG11 = syi.G(ufuVarI1, "upload_attempt_count");
            int iG12 = syi.G(ufuVarI1, "is_marked_for_sync");
            int iG13 = syi.G(ufuVarI1, "is_marked_for_deletion");
            ArrayList arrayList = new ArrayList();
            while (ufuVarI1.g1()) {
                long j2 = ufuVarI1.getLong(iG);
                long j3 = ufuVarI1.getLong(iG2);
                Boolean boolValueOf2 = null;
                String strQ0 = ufuVarI1.isNull(iG3) ? null : ufuVarI1.Q0(iG3);
                String strQ1 = ufuVarI1.isNull(iG4) ? null : ufuVarI1.Q0(iG4);
                String strQ2 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                String strQ3 = ufuVarI1.isNull(iG6) ? null : ufuVarI1.Q0(iG6);
                Long lValueOf = ufuVarI1.isNull(iG7) ? null : Long.valueOf(ufuVarI1.getLong(iG7));
                Long lValueOf2 = ufuVarI1.isNull(iG8) ? null : Long.valueOf(ufuVarI1.getLong(iG8));
                String strQ4 = ufuVarI1.isNull(iG9) ? null : ufuVarI1.Q0(iG9);
                Integer numValueOf = ufuVarI1.isNull(iG10) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG10));
                Integer numValueOf2 = ufuVarI1.isNull(iG11) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG11));
                Integer numValueOf3 = ufuVarI1.isNull(iG12) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG12));
                if (numValueOf3 != null) {
                    boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                } else {
                    boolValueOf = null;
                }
                Integer numValueOf4 = ufuVarI1.isNull(iG13) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG13));
                if (numValueOf4 != null) {
                    boolValueOf2 = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                arrayList.add(new xd00(j2, j3, strQ0, strQ1, strQ2, strQ3, lValueOf, lValueOf2, strQ4, numValueOf, numValueOf2, boolValueOf, boolValueOf2));
                iG3 = iG3;
                iG4 = iG4;
            }
            return arrayList;
        } finally {
            ufuVarI1.close();
        }
    }

    private final Object b(Object obj) throws Exception {
        Boolean boolValueOf;
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT trail_photos.* FROM trail_photo_lookup_table INNER JOIN trail_photos ON trail_photo_lookup_table.photo_local_id = trail_photos.id WHERE trail_photo_lookup_table.trail_local_id = ? ");
        try {
            ufuVarI1.p(1, j);
            int iG = syi.G(ufuVarI1, "id");
            int iG2 = syi.G(ufuVarI1, "remote_id");
            int iG3 = syi.G(ufuVarI1, "created_at");
            int iG4 = syi.G(ufuVarI1, "updated_at");
            int iG5 = syi.G(ufuVarI1, LinkHeader.Parameters.Title);
            int iG6 = syi.G(ufuVarI1, "description");
            int iG7 = syi.G(ufuVarI1, "location_id");
            int iG8 = syi.G(ufuVarI1, "user_local_id");
            int iG9 = syi.G(ufuVarI1, "local_path");
            int iG10 = syi.G(ufuVarI1, "like_count");
            int iG11 = syi.G(ufuVarI1, "upload_attempt_count");
            int iG12 = syi.G(ufuVarI1, "is_marked_for_sync");
            int iG13 = syi.G(ufuVarI1, "is_marked_for_deletion");
            ArrayList arrayList = new ArrayList();
            while (ufuVarI1.g1()) {
                long j2 = ufuVarI1.getLong(iG);
                long j3 = ufuVarI1.getLong(iG2);
                Boolean boolValueOf2 = null;
                String strQ0 = ufuVarI1.isNull(iG3) ? null : ufuVarI1.Q0(iG3);
                String strQ1 = ufuVarI1.isNull(iG4) ? null : ufuVarI1.Q0(iG4);
                String strQ2 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                String strQ3 = ufuVarI1.isNull(iG6) ? null : ufuVarI1.Q0(iG6);
                Long lValueOf = ufuVarI1.isNull(iG7) ? null : Long.valueOf(ufuVarI1.getLong(iG7));
                Long lValueOf2 = ufuVarI1.isNull(iG8) ? null : Long.valueOf(ufuVarI1.getLong(iG8));
                String strQ4 = ufuVarI1.isNull(iG9) ? null : ufuVarI1.Q0(iG9);
                Integer numValueOf = ufuVarI1.isNull(iG10) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG10));
                Integer numValueOf2 = ufuVarI1.isNull(iG11) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG11));
                Integer numValueOf3 = ufuVarI1.isNull(iG12) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG12));
                if (numValueOf3 != null) {
                    boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                } else {
                    boolValueOf = null;
                }
                Integer numValueOf4 = ufuVarI1.isNull(iG13) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG13));
                if (numValueOf4 != null) {
                    boolValueOf2 = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                arrayList.add(new xd00(j2, j3, strQ0, strQ1, strQ2, strQ3, lValueOf, lValueOf2, strQ4, numValueOf, numValueOf2, boolValueOf, boolValueOf2));
                iG3 = iG3;
                iG4 = iG4;
            }
            return arrayList;
        } finally {
            ufuVarI1.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:389:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:390:0x07eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v7 java.lang.Object, still in use, count: 2, list:
          (r1v7 java.lang.Object) from 0x07e4: PHI (r1 I:??) = (r1v4 java.lang.Object), (r1v7 java.lang.Object) binds: [B:386:0x07e2, B:446:0x07e4] A[DONT_GENERATE, DONT_INLINE]
          (r1v7 java.lang.Object) from 0x07d7: CHECK_CAST (a8k) (r1v7 java.lang.Object)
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
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r38) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2094
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f9s.invoke(java.lang.Object):java.lang.Object");
    }
}
