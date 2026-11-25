package defpackage;

import com.facebook.AccessToken;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yrk extends lwx implements Function2 {
    public ry7 h;
    public String i;
    public String j;
    public Long k;
    public Double l;
    public Double m;
    public Boolean n;
    public Boolean o;
    public String p;
    public byte q;
    public final /* synthetic */ ry7 r;
    public final /* synthetic */ String s;
    public final /* synthetic */ AccessToken t;
    public final /* synthetic */ double u;
    public final /* synthetic */ double v;
    public final /* synthetic */ Boolean w;
    public final /* synthetic */ boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yrk(ry7 ry7Var, String str, AccessToken accessToken, double d, double d2, Boolean bool, boolean z, Continuation continuation) {
        super(2, continuation);
        this.r = ry7Var;
        this.s = str;
        this.t = accessToken;
        this.u = d;
        this.v = d2;
        this.w = bool;
        this.x = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new yrk(this.r, this.s, this.t, this.u, this.v, this.w, this.x, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((yrk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00d2, code lost:
    
        if (defpackage.al6.a0(new defpackage.snc(r5, r7, (kotlin.coroutines.Continuation) null, (byte) 27), r17) == r1) goto L16;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yrk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
