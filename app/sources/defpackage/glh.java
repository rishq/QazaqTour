package defpackage;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class glh extends nie {
    public glh(Metadata metadata) {
        String[] strArrD1 = metadata.d1();
        strArrD1 = strArrD1.length == 0 ? null : strArrD1;
        if (strArrD1 != null) {
            Pair pairG = odh.g(strArrD1, metadata.d2());
            qch qchVar = (qch) pairG.b;
            xlr xlrVar = (xlr) pairG.c;
            boolean z = new nch(metadata.mv()).compareTo(new nch(1, 4, 0)) < 0;
            xlrVar.getClass();
            qchVar.getClass();
            vmr vmrVar = xlrVar.r;
            vmrVar.getClass();
            uhj.L(xlrVar, new f04(qchVar, new p410(vmrVar), of20.b, z, (List) null, 48));
        }
        new nch(metadata.mv());
        metadata.xi();
    }
}
