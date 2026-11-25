package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cx2 implements c7c {
    public final /* synthetic */ byte a;
    public final lop b;
    public final agw c;

    public cx2(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new lop(4);
                this.c = new agw(-1, -1, "image/webp");
                break;
            default:
                this.b = new lop(4);
                this.c = new agw(-1, -1, "image/avif");
                break;
        }
    }

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) {
        byte b = this.a;
        agw agwVar = this.c;
        switch (b) {
            case 0:
                break;
        }
        return agwVar.a(d7cVar, s5dVar);
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        byte b = this.a;
        lop lopVar = this.b;
        switch (b) {
            case 0:
                ym8 ym8Var = (ym8) d7cVar;
                ym8Var.a(4, false);
                lopVar.J(4);
                ym8Var.g(lopVar.a, 0, 4, false);
                if (lopVar.B() == 1718909296) {
                    lopVar.J(4);
                    ym8Var.g(lopVar.a, 0, 4, false);
                    if (lopVar.B() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                lopVar.J(4);
                ym8 ym8Var2 = (ym8) d7cVar;
                ym8Var2.g(lopVar.a, 0, 4, false);
                if (lopVar.B() == 1380533830) {
                    ym8Var2.a(4, false);
                    lopVar.J(4);
                    ym8Var2.g(lopVar.a, 0, 4, false);
                    if (lopVar.B() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        byte b = this.a;
        agw agwVar = this.c;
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
        agw agwVar = this.c;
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
