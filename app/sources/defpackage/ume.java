package defpackage;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ume {
    public static final Set c;
    public final hgc a;
    public final kpe b;

    static {
        wra<y50> entries = y50.getEntries();
        ArrayList arrayList = new ArrayList();
        for (y50 y50Var : entries) {
            y50Var.getClass();
            ggc ggcVar = m43.a[y50Var.ordinal()] == 1 ? ggc.GreatBritainOsMaps : null;
            if (ggcVar != null) {
                arrayList.add(ggcVar);
            }
        }
        c = CollectionsKt.Q0(arrayList);
    }

    public ume(hgc hgcVar, kpe kpeVar) {
        hgcVar.getClass();
        kpeVar.getClass();
        this.a = hgcVar;
        this.b = kpeVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0116 -> B:50:0x0117). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(java.util.List r11, defpackage.yk6 r12) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ume.a(java.util.List, yk6):java.lang.Object");
    }
}
