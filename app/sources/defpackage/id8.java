package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class id8 {
    public final bvt a;
    public final zb8 b = new zb8(26);
    public final zb8 c = new zb8(27);
    public final zb8 d = new zb8(28);
    public final zb8 e = new zb8(29);
    public final hd8 f = new hd8((byte) 0);

    public id8(bvt bvtVar) {
        this.a = bvtVar;
    }

    public final void a(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        int i = 1;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fd8(this, ofuVar, (byte) 1));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_rowId`,`sessionId`,`spanId`,`timestamp`,`message`,`metadata`,`logLevel`,`subsystem`,`category`,`sourceInfo_file`,`sourceInfo_function`,`sourceInfo_line` FROM `table_log_event` WHERE `sessionId` IN ("), ")", ofuVar);
        int i2 = qjjVar.i();
        int i3 = 0;
        int iB = 1;
        for (int i4 = 0; i4 < i2; i4++) {
            iB = yjx.b(qjjVar, i4, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "sessionId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    long j = ufuVarC.getLong(i3);
                    long j2 = ufuVarC.getLong(i);
                    String strQ0 = null;
                    String strQ1 = ufuVarC.isNull(2) ? null : ufuVarC.Q0(2);
                    long j3 = ufuVarC.getLong(3);
                    String strQ2 = ufuVarC.Q0(4);
                    if (!ufuVarC.isNull(5)) {
                        strQ0 = ufuVarC.Q0(5);
                    }
                    list.add(new zpa(j, j2, strQ1, j3, strQ2, qej.X(strQ0), (int) ufuVarC.getLong(6), ufuVarC.Q0(7), ufuVarC.Q0(8), new pe8(ufuVarC.Q0(9), ufuVarC.Q0(10), (int) ufuVarC.getLong(11))));
                    i = 1;
                    i3 = 0;
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void b(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        int i = 3;
        int i2 = 1;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fd8(this, ofuVar, (byte) 3));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_rowId`,`sessionId`,`timestamp`,`locationTimestamp`,`latitude`,`longitude`,`altitude`,`horizontalAccuracy`,`verticalAccuracy`,`speed`,`speedAccuracy`,`course`,`courseAccuracy`,`heading`,`headingAccuracy`,`classification`,`classificationId`,`segmentIndex`,`metadata`,`subsystem`,`category`,`logLevel`,`sourceInfo_file`,`sourceInfo_function`,`sourceInfo_line` FROM `table_log_location` WHERE `sessionId` IN ("), ")", ofuVar);
        int i3 = qjjVar.i();
        int i4 = 0;
        int iB = 1;
        for (int i5 = 0; i5 < i3; i5++) {
            iB = yjx.b(qjjVar, i5, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "sessionId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    long j = ufuVarC.getLong(i4);
                    long j2 = ufuVarC.getLong(i2);
                    long j3 = ufuVarC.getLong(2);
                    long j4 = ufuVarC.getLong(i);
                    double d = ufuVarC.getDouble(4);
                    double d2 = ufuVarC.getDouble(5);
                    double d3 = ufuVarC.getDouble(6);
                    String strQ0 = null;
                    Double dValueOf = ufuVarC.isNull(7) ? null : Double.valueOf(ufuVarC.getDouble(7));
                    Double dValueOf2 = ufuVarC.isNull(8) ? null : Double.valueOf(ufuVarC.getDouble(8));
                    Double dValueOf3 = ufuVarC.isNull(9) ? null : Double.valueOf(ufuVarC.getDouble(9));
                    Double dValueOf4 = ufuVarC.isNull(10) ? null : Double.valueOf(ufuVarC.getDouble(10));
                    Double dValueOf5 = ufuVarC.isNull(11) ? null : Double.valueOf(ufuVarC.getDouble(11));
                    Double dValueOf6 = ufuVarC.isNull(12) ? null : Double.valueOf(ufuVarC.getDouble(12));
                    Double dValueOf7 = ufuVarC.isNull(13) ? null : Double.valueOf(ufuVarC.getDouble(13));
                    Double dValueOf8 = ufuVarC.isNull(14) ? null : Double.valueOf(ufuVarC.getDouble(14));
                    String strQ1 = ufuVarC.Q0(15);
                    String strQ2 = ufuVarC.isNull(16) ? null : ufuVarC.Q0(16);
                    Integer numValueOf = ufuVarC.isNull(17) ? null : Integer.valueOf((int) ufuVarC.getLong(17));
                    if (!ufuVarC.isNull(18)) {
                        strQ0 = ufuVarC.Q0(18);
                    }
                    list.add(new aqa(j, j2, j3, j4, d, d2, d3, dValueOf, dValueOf2, dValueOf3, dValueOf4, dValueOf5, dValueOf6, dValueOf7, dValueOf8, strQ1, strQ2, numValueOf, qej.X(strQ0), ufuVarC.Q0(19), ufuVarC.Q0(20), (int) ufuVarC.getLong(21), new pe8(ufuVarC.Q0(22), ufuVarC.Q0(23), (int) ufuVarC.getLong(24))));
                    i2 = 1;
                    i = 3;
                    i4 = 0;
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final void c(ofu ofuVar, qjj qjjVar) {
        List list;
        if (qjjVar.e()) {
            return;
        }
        int i = 0;
        int i2 = 1;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fd8(this, ofuVar, (byte) 0));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_rowId`,`timestamp`,`key`,`value`,`subsystem`,`category`,`scope`,`sessionId`,`processId`,`threadId`,`sourceInfo_file`,`sourceInfo_function`,`sourceInfo_line` FROM `table_log_property` WHERE `sessionId` IN ("), ")", ofuVar);
        int i3 = qjjVar.i();
        int iB = 1;
        for (int i4 = 0; i4 < i3; i4++) {
            iB = yjx.b(qjjVar, i4, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "sessionId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                Long lValueOf = ufuVarC.isNull(iF) ? null : Long.valueOf(ufuVarC.getLong(iF));
                if (lValueOf != null && (list = (List) qjjVar.c(lValueOf.longValue())) != null) {
                    list.add(new bqa(ufuVarC.getLong(i), ufuVarC.getLong(i2), ufuVarC.Q0(2), ufuVarC.isNull(3) ? null : ufuVarC.Q0(3), ufuVarC.Q0(4), ufuVarC.Q0(5), new pe8(ufuVarC.Q0(10), ufuVarC.Q0(11), (int) ufuVarC.getLong(12)), ufuVarC.Q0(6), ufuVarC.isNull(7) ? null : Long.valueOf(ufuVarC.getLong(7)), ufuVarC.isNull(8) ? null : ufuVarC.Q0(8), ufuVarC.isNull(9) ? null : ufuVarC.Q0(9)));
                    i2 = 1;
                    i = 0;
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(ofu ofuVar, qjj qjjVar) {
        if (qjjVar.e()) {
            return;
        }
        int i = 2;
        int i2 = 1;
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new fd8(this, ofuVar, (byte) 2));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `sessionId`,`spanId`,`spanName`,`parentSpanId`,`startTimeMs`,`endTimeMs`,`metadata`,`logLevel`,`subsystem`,`category`,`cancelled`,`startSource_file`,`startSource_function`,`startSource_line`,`endSource_file`,`endSource_function`,`endSource_line` FROM `table_log_span` WHERE `sessionId` IN ("), ")", ofuVar);
        int i3 = qjjVar.i();
        int i4 = 0;
        int iB = 1;
        for (int i5 = 0; i5 < i3; i5++) {
            iB = yjx.b(qjjVar, i5, ufuVarC, iB, iB, 1);
        }
        qjjVar = qjjVar;
        try {
            int iF = syi.F(ufuVarC, "sessionId");
            if (iF == -1) {
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new dqa(ufuVarC.getLong(i4), ufuVarC.Q0(i2), ufuVarC.Q0(i), ufuVarC.isNull(3) ? null : ufuVarC.Q0(3), ufuVarC.getLong(4), ufuVarC.getLong(5), qej.X(ufuVarC.isNull(6) ? null : ufuVarC.Q0(6)), (int) ufuVarC.getLong(7), ufuVarC.Q0(8), ufuVarC.Q0(9), new pe8(ufuVarC.Q0(11), ufuVarC.Q0(12), (int) ufuVarC.getLong(13)), (ufuVarC.isNull(14) && ufuVarC.isNull(15) && ufuVarC.isNull(16)) ? null : new pe8(ufuVarC.Q0(14), ufuVarC.Q0(15), (int) ufuVarC.getLong(16)), ((int) ufuVarC.getLong(10)) != 0 ? 1 : i4));
                    iF = iF;
                    i2 = 1;
                    i = 2;
                    i4 = 0;
                }
            }
        } finally {
            ufuVarC.close();
        }
    }

    public final List e() {
        return (List) khg.x0(this.a, true, false, new xb8(HttpConstants.CR));
    }

    public final List f(ArrayList arrayList) {
        return (List) khg.x0(this.a, false, true, new yb8(this, arrayList, HttpConstants.CR));
    }

    public final List g(cqa... cqaVarArr) {
        return (List) khg.x0(this.a, false, true, new yb8((Object) this, (Object) cqaVarArr, (byte) 11));
    }
}
