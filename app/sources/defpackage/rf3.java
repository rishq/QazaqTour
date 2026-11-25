package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rf3 implements c7c {
    public final /* synthetic */ byte a;
    public final agw b;

    public rf3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new agw(35152, 2, "image/png");
                break;
            default:
                this.b = new agw(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) {
        byte b = this.a;
        agw agwVar = this.b;
        switch (b) {
            case 0:
                break;
        }
        return agwVar.a(d7cVar, s5dVar);
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        byte b = this.a;
        agw agwVar = this.b;
        switch (b) {
            case 0:
                break;
        }
        return agwVar.b(d7cVar);
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        byte b = this.a;
        agw agwVar = this.b;
        switch (b) {
            case 0:
                agwVar.c(j, j2);
                break;
            default:
                agwVar.c(j, j2);
                break;
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        byte b = this.a;
        agw agwVar = this.b;
        switch (b) {
            case 0:
                agwVar.f(e7cVar);
                break;
            default:
                agwVar.f(e7cVar);
                break;
        }
    }

    @Override // defpackage.c7c
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
