package com.amplitude.core.platform.plugins;

import com.amplitude.core.platform.Plugin;
import defpackage.bxa;
import defpackage.cxa;
import defpackage.d33;
import defpackage.exa;
import defpackage.njq;
import defpackage.owa;
import defpackage.sjk;
import defpackage.va0;
import defpackage.z930;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplitude/core/platform/plugins/IdentityEventSender;", "Lcom/amplitude/core/platform/Plugin;", "<init>", "()V", "analytics-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IdentityEventSender implements Plugin {
    public final njq b = njq.Before;
    public z930 c;

    @Override // com.amplitude.core.platform.Plugin
    public final void a(va0 va0Var) {
        cxa cxaVar;
        super.a(va0Var);
        Object obj = cxa.b;
        String str = va0Var.a.e;
        str.getClass();
        synchronized (cxa.b) {
            try {
                LinkedHashMap linkedHashMap = cxa.c;
                Object cxaVar2 = linkedHashMap.get(str);
                if (cxaVar2 == null) {
                    cxaVar2 = new cxa();
                    linkedHashMap.put(str, cxaVar2);
                }
                cxaVar = (cxa) cxaVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c = cxaVar.a;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final d33 c(d33 d33Var) {
        bxa bxaVar;
        if (d33Var.P == null) {
            return d33Var;
        }
        z930 z930Var = this.c;
        if (z930Var == null) {
            Intrinsics.l("eventBridge");
            throw null;
        }
        exa exaVar = exa.IDENTIFY;
        String strA = d33Var.a();
        LinkedHashMap linkedHashMap = d33Var.O;
        Map mapM = linkedHashMap != null ? sjk.m(linkedHashMap) : null;
        LinkedHashMap linkedHashMap2 = d33Var.P;
        Map mapM2 = linkedHashMap2 != null ? sjk.m(linkedHashMap2) : null;
        LinkedHashMap linkedHashMap3 = d33Var.Q;
        Map mapM3 = linkedHashMap3 != null ? sjk.m(linkedHashMap3) : null;
        LinkedHashMap linkedHashMap4 = d33Var.R;
        owa owaVar = new owa(strA, mapM, mapM2, mapM3, linkedHashMap4 != null ? sjk.m(linkedHashMap4) : null);
        exaVar.getClass();
        synchronized (z930Var.c) {
            try {
                LinkedHashMap linkedHashMap5 = (LinkedHashMap) z930Var.d;
                Object bxaVar2 = linkedHashMap5.get(exaVar);
                if (bxaVar2 == null) {
                    bxaVar2 = new bxa(exaVar);
                    linkedHashMap5.put(exaVar, bxaVar2);
                }
                bxaVar = (bxa) bxaVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (bxaVar.a) {
            bxaVar.b.offer(owaVar);
        }
        return d33Var;
    }

    @Override // com.amplitude.core.platform.Plugin
    /* JADX INFO: renamed from: getType, reason: from getter */
    public final njq getB() {
        return this.b;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void e(va0 va0Var) {
    }
}
