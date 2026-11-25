package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class m7i {
    public final b92 a = new b92((byte) 0);

    public void a(k8i k8iVar) {
        if (!(k8iVar instanceof ho8)) {
            cjd.g(k8iVar, " must implement androidx.lifecycle.DefaultLifecycleObserver.");
            return;
        }
        ho8 ho8Var = (ho8) k8iVar;
        t0f t0fVar = u0f.c;
        ho8Var.h6(t0fVar);
        ho8Var.onStart(t0fVar);
        ho8Var.onResume(t0fVar);
    }

    public k7i b() {
        return k7i.RESUMED;
    }

    public void c(k8i k8iVar) {
    }
}
