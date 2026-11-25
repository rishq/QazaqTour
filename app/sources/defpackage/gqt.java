package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gqt {
    public final bvt a;
    public final hd8 b = new hd8((byte) 11);

    public gqt(bvt bvtVar) {
        this.a = bvtVar;
    }

    public final void a(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fqt(this, ofuVar, (byte) 1));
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

    public final void b(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fqt(this, ofuVar, (byte) 4));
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

    public final void c(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fqt(this, ofuVar, (byte) 0));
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

    public final void d(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fqt(this, ofuVar, (byte) 3));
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

    public final void e(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fqt(this, ofuVar, (byte) 5));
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

    public final void f(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, false, new fqt(this, ofuVar, (byte) 2));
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
