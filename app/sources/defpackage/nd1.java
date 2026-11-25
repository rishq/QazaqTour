package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nd1 extends unh implements y3e {
    public final /* synthetic */ od1 h;
    public final /* synthetic */ ipa i;
    public final /* synthetic */ w1b j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd1(od1 od1Var, ipa ipaVar, w1b w1bVar) {
        super(3);
        this.h = od1Var;
        this.i = ipaVar;
        this.j = w1bVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        wce wceVar = (wce) ((rk5) obj2);
        wceVar.F0(1840112047);
        o7l o7lVarD = ((o7l) obj).d(bpa.a(this.h.a(), this.i, this.j, "animateEnterExit", wceVar, 0, 12));
        wceVar.w(false);
        return o7lVarD;
    }
}
