package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bnf implements c7c {
    public final /* synthetic */ byte a;
    public final agw b;
    public e7c c;
    public c7c d;
    public Pair e;
    public final c7c f;

    public bnf(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new agw(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new p8h() : null;
                break;
            default:
                this.b = new agw(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new anf();
                break;
        }
    }

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) {
        byte b = this.a;
        c7c c7cVar = this.b;
        c7c c7cVar2 = this.f;
        switch (b) {
            case 0:
                c7c c7cVar3 = this.d;
                if (c7cVar3 == null) {
                    anf anfVar = (anf) c7cVar2;
                    ln1.F(c7cVar3 == null);
                    anfVar.getClass();
                    if (keh.p0(d7cVar, true)) {
                        c7cVar = anfVar;
                    }
                    this.d = c7cVar;
                    d7cVar.l();
                    Pair pair = this.e;
                    if (pair != null) {
                        this.d.c(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    c7c c7cVar4 = this.d;
                    e7c e7cVar = this.c;
                    e7cVar.getClass();
                    c7cVar4.f(e7cVar);
                }
                break;
            default:
                c7c c7cVar5 = this.d;
                if (c7cVar5 == null) {
                    p8h p8hVar = (p8h) c7cVar2;
                    ln1.F(c7cVar5 == null);
                    p8hVar.getClass();
                    if (p8hVar.b(d7cVar)) {
                        c7cVar = p8hVar;
                    }
                    this.d = c7cVar;
                    d7cVar.l();
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        this.d.c(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    c7c c7cVar6 = this.d;
                    e7c e7cVar2 = this.c;
                    e7cVar2.getClass();
                    c7cVar6.f(e7cVar2);
                }
                break;
        }
        return this.d.a(d7cVar, s5dVar);
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        byte b = this.a;
        c7c c7cVar = this.f;
        switch (b) {
            case 0:
                if (((anf) c7cVar) != null && keh.p0(d7cVar, true)) {
                    return true;
                }
                ((ym8) d7cVar).g = 0;
                return keh.p0(d7cVar, false);
            default:
                p8h p8hVar = (p8h) c7cVar;
                if (p8hVar != null && p8hVar.b(d7cVar)) {
                    return true;
                }
                ((ym8) d7cVar).g = 0;
                return this.b.b(d7cVar);
        }
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        switch (this.a) {
            case 0:
                c7c c7cVar = this.d;
                if (c7cVar == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                } else {
                    c7cVar.c(j, j2);
                }
                break;
            default:
                c7c c7cVar2 = this.d;
                if (c7cVar2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                } else {
                    c7cVar2.c(j, j2);
                }
                break;
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        byte b = this.a;
        agw agwVar = this.b;
        c7c c7cVar = this.f;
        switch (b) {
            case 0:
                this.c = e7cVar;
                if (((anf) c7cVar) == null) {
                    this.d = agwVar;
                    agwVar.f(e7cVar);
                }
                break;
            default:
                this.c = e7cVar;
                if (((p8h) c7cVar) == null) {
                    this.d = agwVar;
                    agwVar.f(e7cVar);
                }
                break;
        }
    }

    @Override // defpackage.c7c
    public final void release() {
        byte b = this.a;
        c7c c7cVar = this.f;
        switch (b) {
            case 0:
                anf anfVar = (anf) c7cVar;
                if (anfVar != null) {
                    anfVar.release();
                }
                break;
            default:
                p8h p8hVar = (p8h) c7cVar;
                if (p8hVar != null) {
                    p8hVar.release();
                }
                break;
        }
    }
}
