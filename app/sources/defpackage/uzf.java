package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uzf extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ y3v i;
    public final /* synthetic */ vzf j;
    public final /* synthetic */ String k;
    public final /* synthetic */ j7v l;
    public final /* synthetic */ int m;
    public final /* synthetic */ es0 n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ List p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uzf(y3v y3vVar, vzf vzfVar, String str, j7v j7vVar, int i, es0 es0Var, boolean z, List list, Continuation continuation) {
        super(2, continuation);
        this.i = y3vVar;
        this.j = vzfVar;
        this.k = str;
        this.l = j7vVar;
        this.m = i;
        this.n = es0Var;
        this.o = z;
        this.p = list;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new uzf(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((uzf) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x012d  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0101, code lost:
    
        if (r0 == r10) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0147, code lost:
    
        if (r39.j.B6(r39.k, r4, r3, r0, r39.m, r39.n, r39.o, r39.p, r39) == r10) goto L31;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r40) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uzf.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
