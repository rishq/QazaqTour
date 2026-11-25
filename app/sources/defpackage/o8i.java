package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o8i {
    public k7i a;
    public f8i b;

    public final void a(l8i l8iVar, j7i j7iVar) {
        k7i targetState = j7iVar.getTargetState();
        k7i k7iVar = this.a;
        k7iVar.getClass();
        if (targetState != null && targetState.compareTo(k7iVar) < 0) {
            k7iVar = targetState;
        }
        this.a = k7iVar;
        this.b.z4(l8iVar, j7iVar);
        this.a = targetState;
    }
}
