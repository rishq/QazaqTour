package defpackage;

import io.ktor.http.LinkHeader;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class py10 {
    public final bvt a;
    public final s7x c = new s7x();
    public final we3 b = new we3(this, (byte) 6);
    public final we3 d = new we3(this, (byte) 7);

    public py10(bvt bvtVar) {
        this.a = bvtVar;
    }

    public final m020 a(final long j, final long j2) {
        return (m020) khg.x0(this.a, true, false, new Function1(j, j2, this) { // from class: oy10
            public final /* synthetic */ long b;
            public final /* synthetic */ long c;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                long j3 = this.b;
                long j4 = this.c;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM userlists WHERE remote_id = ? AND user_id = ? LIMIT 1");
                try {
                    ufuVarI1.p(1, j3);
                    ufuVarI1.p(2, j4);
                    int iT = iyi.t(ufuVarI1, "_id");
                    int iT2 = iyi.t(ufuVarI1, "remote_id");
                    int iT3 = iyi.t(ufuVarI1, "created_at");
                    int iT4 = iyi.t(ufuVarI1, "updated_at");
                    int iT5 = iyi.t(ufuVarI1, "user_id");
                    int iT6 = iyi.t(ufuVarI1, "name");
                    int iT7 = iyi.t(ufuVarI1, "description");
                    int iT8 = iyi.t(ufuVarI1, LinkHeader.Parameters.Type);
                    int iT9 = iyi.t(ufuVarI1, "needs_reorder");
                    int iT10 = iyi.t(ufuVarI1, "sort_order");
                    int iT11 = iyi.t(ufuVarI1, "privacy_level");
                    int iT12 = iyi.t(ufuVarI1, "isCollaborative");
                    int iT13 = iyi.t(ufuVarI1, "isMarkedForSync");
                    int iT14 = iyi.t(ufuVarI1, "isMarkedForDeletion");
                    int iT15 = iyi.t(ufuVarI1, "ownerId");
                    Object m020Var = null;
                    if (ufuVarI1.g1()) {
                        m020Var = new m020(ufuVarI1.getLong(iT), ufuVarI1.getLong(iT2), ufuVarI1.isNull(iT3) ? null : ufuVarI1.Q0(iT3), ufuVarI1.isNull(iT4) ? null : ufuVarI1.Q0(iT4), ufuVarI1.getLong(iT5), ufuVarI1.Q0(iT6), ufuVarI1.isNull(iT7) ? null : ufuVarI1.Q0(iT7), s7x.f(ufuVarI1.Q0(iT8)), ((int) ufuVarI1.getLong(iT9)) != 0, ufuVarI1.isNull(iT10) ? null : Integer.valueOf((int) ufuVarI1.getLong(iT10)), l7r.b(ufuVarI1.Q0(iT11)), ((int) ufuVarI1.getLong(iT12)) != 0, ((int) ufuVarI1.getLong(iT13)) != 0, ((int) ufuVarI1.getLong(iT14)) != 0, ufuVarI1.getLong(iT15));
                    }
                    return m020Var;
                } finally {
                    ufuVarI1.close();
                }
            }
        });
    }

    public final m020 b(long j) {
        return (m020) khg.x0(this.a, true, false, new ny10(j, this, (byte) 0));
    }
}
