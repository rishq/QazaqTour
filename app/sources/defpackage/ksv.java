package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ksv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qsv c;
    public final /* synthetic */ long d;

    public /* synthetic */ ksv(qsv qsvVar, long j, byte b) {
        this.b = b;
        this.c = qsvVar;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        f7i f7iVar;
        switch (this.b) {
            case 0:
                qsv qsvVar = this.c;
                long j = this.d;
                int i = 0;
                int i2 = 0;
                Class<qsv> cls = qsv.class;
                return qsvVar.b.L(lbr.FOREGROUND, j, qsvVar.r, new djv(i2, qsvVar, cls, "incrementPartIndex", "incrementPartIndex()I", i, HttpConstants.CR), new djv(i2, qsvVar, cls, "incrementSessionPartNumber", "incrementSessionPartNumber()I", i, (byte) 14));
            case 1:
                qsv qsvVar2 = this.c;
                long j2 = this.d;
                int i3 = 0;
                int i4 = 0;
                Class<qsv> cls2 = qsv.class;
                return qsvVar2.b.L(lbr.BACKGROUND, j2, false, new djv(i4, qsvVar2, cls2, "incrementPartIndex", "incrementPartIndex()I", i3, (byte) 11), new djv(i4, qsvVar2, cls2, "incrementSessionPartNumber", "incrementSessionPartNumber()I", i3, (byte) 12));
            case 2:
                qsv qsvVar3 = this.c;
                long j3 = this.d;
                int i5 = 0;
                int i6 = 0;
                Class<qsv> cls3 = qsv.class;
                return qsvVar3.b.L(qsvVar3.u, j3, true, new djv(i6, qsvVar3, cls3, "incrementPartIndex", "incrementPartIndex()I", i5, (byte) 7), new djv(i6, qsvVar3, cls3, "incrementSessionPartNumber", "incrementSessionPartNumber()I", i5, (byte) 8));
            case 3:
                qsv qsvVar4 = this.c;
                long j4 = this.d;
                if (!((zs5) qsvVar4.d).i.q()) {
                    return null;
                }
                int i7 = 0;
                int i8 = 0;
                Class<qsv> cls4 = qsv.class;
                return qsvVar4.b.L(lbr.BACKGROUND, j4, false, new djv(i8, qsvVar4, cls4, "incrementPartIndex", "incrementPartIndex()I", i7, (byte) 15), new djv(i8, qsvVar4, cls4, "incrementSessionPartNumber", "incrementSessionPartNumber()I", i7, (byte) 16));
            default:
                qsv qsvVar5 = this.c;
                long j5 = this.d;
                qsvVar5.w = Long.valueOf(j5);
                zdk zdkVar = qsvVar5.b;
                lbr lbrVar = qsvVar5.u;
                int i9 = 0;
                int i10 = 0;
                Class<qsv> cls5 = qsv.class;
                djv djvVar = new djv(i10, qsvVar5, cls5, "incrementPartIndex", "incrementPartIndex()I", i9, (byte) 9);
                djv djvVar2 = new djv(i10, qsvVar5, cls5, "incrementSessionPartNumber", "incrementSessionPartNumber()I", i9, (byte) 10);
                lbrVar.getClass();
                if (lbrVar == lbr.BACKGROUND && !zdkVar.v()) {
                    return null;
                }
                int i11 = ftp.a[lbrVar.ordinal()];
                if (i11 == 1) {
                    f7iVar = f7i.MANUAL;
                } else {
                    if (i11 != 2) {
                        k530.a();
                        return null;
                    }
                    f7iVar = f7i.BKGND_MANUAL;
                }
                return ((vge) zdkVar.b).c(new pv9(false, f7iVar, j5, lbrVar, ((Number) djvVar.invoke()).intValue(), ((Number) djvVar2.invoke()).intValue()));
        }
    }
}
