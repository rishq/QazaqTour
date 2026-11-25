package defpackage;

import java.util.Comparator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fsw implements Comparator {
    public final /* synthetic */ fn3 b;
    public final /* synthetic */ long c;

    public fsw(fn3 fn3Var, long j) {
        this.b = fn3Var;
        this.c = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Pair pair = (Pair) obj2;
        int iIntValue = ((Number) pair.b).intValue();
        a8k a8kVar = (a8k) pair.c;
        this.b.getClass();
        long j = this.c;
        Pair pair2 = (Pair) obj;
        return Boolean.valueOf(fn3.c(a8kVar, j, iIntValue)).compareTo(Boolean.valueOf(fn3.c((a8k) pair2.c, j, ((Number) pair2.b).intValue())));
    }
}
