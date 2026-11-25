package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aaz implements eaz {
    public final String b;
    public final wu9 c;
    public final int d = ((AtomicInteger) daz.b.c).incrementAndGet();
    public final LinkedHashSet e;

    public aaz(String str, wu9 wu9Var, Function1 function1) {
        this.b = str;
        this.c = wu9Var;
        this.e = ((mfy) function1.invoke(new mfy())).a;
    }

    @Override // defpackage.eaz
    /* JADX INFO: renamed from: getExpectedDuration-FghU774, reason: not valid java name */
    public final wu9 mo13getExpectedDurationFghU774() {
        return this.c;
    }

    @Override // defpackage.eaz
    public final String getId() {
        return this.b;
    }

    @Override // defpackage.eaz
    public final int getInstance() {
        return this.d;
    }

    @Override // defpackage.eaz
    public final Set getTargets() {
        return this.e;
    }
}
