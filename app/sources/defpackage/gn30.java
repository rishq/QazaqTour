package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gn30 implements ly2 {
    public final /* synthetic */ o1f a;

    public gn30(o1f o1fVar) {
        this.a = o1fVar;
    }

    @Override // defpackage.ly2
    public final void a(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        ap30 ap30Var = this.a.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(1, boolValueOf));
    }
}
