package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ab5 implements xgt, ygt, zgt, wgt {
    public final bvt a;
    public final ya5 b;
    public final ya5 c = new ya5(1);
    public final za5 d;

    public ab5(bvt bvtVar) {
        this.a = bvtVar;
        byte b = 0;
        this.b = new ya5(b);
        this.d = new za5(b);
    }

    @Override // defpackage.ygt
    public final Object a(long j, a7j a7jVar) {
        return khg.z0(this.a, true, false, new n9(j, (byte) 6), a7jVar);
    }

    @Override // defpackage.xgt
    public final Object b(ArrayList arrayList, jmq jmqVar) {
        Object objZ0 = khg.z0(this.a, false, true, new nb4((Object) this, (Object) arrayList, (byte) 8), jmqVar);
        return objZ0 == vo6.COROUTINE_SUSPENDED ? objZ0 : Unit.a;
    }

    @Override // defpackage.ygt
    public final Object c(long j, yk6 yk6Var) {
        return khg.z0(this.a, true, true, new sa5(j, this, (byte) 3), yk6Var);
    }

    @Override // defpackage.ygt
    public final dgd d(long j) {
        return mwr.F(this.a, true, new String[]{"ReviewRatingReason", "ReviewParkingCondition", "table_review_obstacles", "table_review_replies", "table_review_sync_state", hra.TableName, "table_reviews"}, new sa5(j, this, (byte) 0));
    }

    @Override // defpackage.ygt
    public final Object e(long j, yk6 yk6Var) {
        return khg.z0(this.a, true, true, new sa5(j, this, (byte) 1), yk6Var);
    }

    @Override // defpackage.ygt
    public final Object f(long j, o6j o6jVar) {
        return khg.z0(this.a, true, true, new sa5(j, this, (byte) 2), o6jVar);
    }

    @Override // defpackage.wgt
    public final Object g(hht hhtVar, c7j c7jVar) {
        return khg.z0(this.a, false, true, new va5(this, hhtVar, (byte) 0), c7jVar);
    }

    @Override // defpackage.zgt
    public final Object h(long j, Integer num, String str, ftt fttVar) {
        Object objZ0 = khg.z0(this.a, false, true, new xa5(num, str, j, (byte) 0), fttVar);
        return objZ0 == vo6.COROUTINE_SUSPENDED ? objZ0 : Unit.a;
    }

    @Override // defpackage.xgt
    public final Object i(hht hhtVar, l7j l7jVar) {
        return khg.z0(this.a, false, true, new va5(this, hhtVar, (byte) 1), l7jVar);
    }

    @Override // defpackage.ygt
    public final Object j(ArrayList arrayList, yk6 yk6Var) {
        StringBuilder sbN = coi.n("SELECT * FROM table_reviews WHERE canonical_id IN (");
        p45.l(arrayList.size(), sbN);
        sbN.append(") ");
        return khg.z0(this.a, true, true, new lr((Object) sbN.toString(), (Object) arrayList, (Object) this, (byte) 19), yk6Var);
    }

    @Override // defpackage.ygt
    public final dgd k(long j, long j2) {
        return mwr.F(this.a, true, new String[]{"ReviewRatingReason", "ReviewParkingCondition", "table_review_obstacles", "table_review_replies", "table_review_sync_state", hra.TableName, "table_reviews"}, new ua5(j, j2, (Object) this, (byte) 0));
    }

    @Override // defpackage.ygt
    public final Object l(long j, int i, yk6 yk6Var) {
        return khg.z0(this.a, true, true, new ta5((byte) 0, i, j, this), yk6Var);
    }

    public final void m(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new wa5(this, ofuVar, (byte) 3));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `id`,`reviewLocalId`,`difficultyReasonUid` FROM `ReviewDifficultyReason` WHERE `reviewLocalId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "reviewLocalId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new hra(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.Q0(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void n(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new wa5(this, ofuVar, (byte) 5));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `id`,`reviewLocalId`,`parkingConditionUid` FROM `ReviewParkingCondition` WHERE `reviewLocalId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "reviewLocalId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new unt(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.Q0(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void o(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new wa5(this, ofuVar, (byte) 2));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `id`,`reviewLocalId`,`ratingReasonUid` FROM `ReviewRatingReason` WHERE `reviewLocalId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "reviewLocalId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new xnt(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.Q0(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void p(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new wa5(this, ofuVar, (byte) 1));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `review_local_id`,`obstacle_uid`,`name` FROM `table_review_obstacles` WHERE `review_local_id` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "review_local_id");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new snt(ufuVarC.getLong(0), ufuVarC.Q0(1), ufuVarC.Q0(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void q(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new wa5(this, ofuVar, (byte) 0));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `review_local_id`,`reply_canonical_id`,`comment`,`comment_original`,`comment_lang`,`created` FROM `table_review_replies` WHERE `review_local_id` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "review_local_id");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new fot(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.Q0(2), ufuVarC.Q0(3), ufuVarC.Q0(4), ufuVarC.Q0(5)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final void r(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new wa5(this, ofuVar, (byte) 4));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `review_local_id`,`review_canonical_id`,`is_marked_for_sync`,`is_marked_for_deletion` FROM `table_review_sync_state` WHERE `review_local_id` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "review_local_id");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                long j = ufuVarC.getLong(iF);
                if (qjjVar.b(j)) {
                    qjjVar.g(j, new hqt(ufuVarC.getLong(0), ufuVarC.isNull(1) ? null : Long.valueOf(ufuVarC.getLong(1)), ((int) ufuVarC.getLong(2)) != 0, ((int) ufuVarC.getLong(3)) != 0));
                }
            }
        } finally {
            ufuVarC.close();
        }
    }
}
