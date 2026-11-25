package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.File;
import java.util.Comparator;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aza implements Comparator {
    public final /* synthetic */ dza b;

    public aza(dza dzaVar) {
        this.b = dzaVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String strX;
        String strX2;
        String strJ = byc.j((File) obj);
        StringBuilder sb = new StringBuilder();
        String str = this.b.b;
        String strQ = c.q(strJ, u.o(sb, str, CoreConstants.DASH_CHAR), "", false);
        int iQ = StringsKt.Q(strQ, CoreConstants.DASH_CHAR, 0, 6);
        if (iQ >= 0) {
            strX = StringsKt.X(strQ.substring(0, iQ), 10, '0') + strQ.substring(iQ);
        } else {
            strX = StringsKt.X(strQ, 10, '0');
        }
        String strQ2 = c.q(byc.j((File) obj2), str + CoreConstants.DASH_CHAR, "", false);
        int iQ2 = StringsKt.Q(strQ2, CoreConstants.DASH_CHAR, 0, 6);
        if (iQ2 >= 0) {
            strX2 = StringsKt.X(strQ2.substring(0, iQ2), 10, '0') + strQ2.substring(iQ2);
        } else {
            strX2 = StringsKt.X(strQ2, 10, '0');
        }
        return ed5.b(strX, strX2);
    }
}
