package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fse {
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public final hgc a;
    public final kpe b;

    static {
        Set<qlo> setA0 = w52.a0(new qlo[]{qlo.ActiveWildfireOverlay, qlo.FallFoliageOverlay});
        c = setA0;
        ArrayList arrayList = new ArrayList();
        for (qlo qloVar : setA0) {
            qloVar.getClass();
            int i2 = slo.a[qloVar.ordinal()];
            ggc ggcVar = i2 != 1 ? i2 != 2 ? null : ggc.FallFoliage : ggc.ActiveWildfire;
            if (ggcVar != null) {
                arrayList.add(ggcVar);
            }
        }
        d = CollectionsKt.Q0(arrayList);
        MapPageContext mapPageContext = MapPageContext.Explore;
        MapPageContext mapPageContext2 = MapPageContext.Navigator;
        MapPageContext mapPageContext3 = MapPageContext.CreateCustomMap;
        MapPageContext mapPageContext4 = MapPageContext.EditCustomMap;
        e = w52.a0(new MapPageContext[]{mapPageContext, mapPageContext2, mapPageContext3, mapPageContext4});
        f = w52.a0(new MapPageContext[]{mapPageContext, mapPageContext2, mapPageContext3, mapPageContext4});
        g = w52.a0(new MapPageContext[]{mapPageContext, mapPageContext3, mapPageContext4});
        h = w52.a0(new MapPageContext[]{mapPageContext, mapPageContext3, mapPageContext4, mapPageContext2});
        i = w52.a0(new MapPageContext[]{mapPageContext, mapPageContext3, mapPageContext4, mapPageContext2});
    }

    public fse(hgc hgcVar, kpe kpeVar) {
        hgcVar.getClass();
        kpeVar.getClass();
        this.a = hgcVar;
        this.b = kpeVar;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x020a  */
    /* JADX WARN: Code duplicated, block: B:77:0x023f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x023f -> B:78:0x0244). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(com.alltrails.alltrails.ui.map.MapPageContext r19, boolean r20, defpackage.yk6 r21) {
        /*
            Method dump skipped, instruction units count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fse.a(com.alltrails.alltrails.ui.map.MapPageContext, boolean, yk6):java.lang.Object");
    }
}
