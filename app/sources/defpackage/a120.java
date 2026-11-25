package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a120 implements u020 {
    public final bvt a;
    public final y020 b = new y020();
    public final r58 c = new r58((byte) 5);
    public final z020 d = new z020();

    public a120(bvt bvtVar) {
        this.a = bvtVar;
    }

    public final void a(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            egj.Y(qjjVar, new zd00(this, ofuVar, (byte) 28));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `itemRemoteId`,`itemLocalId`,`type`,`markedForDeletion`,`listLocalId` FROM `UserListItem2` WHERE `listLocalId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iS = iyi.s(ufuVarC);
            if (iS == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iS));
                if (list != null) {
                    Long lValueOf = null;
                    Long lValueOf2 = ufuVarC.isNull(0) ? null : Long.valueOf(ufuVarC.getLong(0));
                    if (!ufuVarC.isNull(1)) {
                        lValueOf = Long.valueOf(ufuVarC.getLong(1));
                    }
                    list.add(new p4l(lValueOf2, lValueOf, c120.Companion.toListItemType(ufuVarC.Q0(2)), ((int) ufuVarC.getLong(3)) != 0));
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final r020 b(long j) {
        return (r020) khg.x0(this.a, true, false, new ny10(j, (byte) 9));
    }

    public final List c(long j) {
        return (List) khg.x0(this.a, true, false, new ul3(j, (byte) 4));
    }
}
