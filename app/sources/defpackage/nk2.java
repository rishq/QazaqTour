package defpackage;

import android.location.Location;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nk2 extends lwx implements Function2 {
    public String h;
    public String i;
    public String j;
    public String k;
    public Double l;
    public Double m;
    public ko40 n;
    public mr4 o;
    public String p;
    public byte q;
    public final /* synthetic */ pk2 r;
    public final /* synthetic */ Location s;
    public final /* synthetic */ boolean t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk2(pk2 pk2Var, Location location, boolean z, Continuation continuation) {
        super(2, continuation);
        this.r = pk2Var;
        this.s = location;
        this.t = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new nk2(this.r, this.s, this.t, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((nk2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x011a, code lost:
    
        if (r9.p(r8, r16, r27) == r1) goto L27;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
