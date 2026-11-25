package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cv40 {
    public final /* synthetic */ byte a;
    public final av40 b;
    public no50 c;
    public co50 d;
    public b350 e;
    public m050 f;

    public /* synthetic */ cv40(av40 av40Var, byte b) {
        this.a = b;
        this.b = av40Var;
    }

    public dv40 a() {
        av50.c(b350.class, this.e);
        av50.c(m050.class, this.f);
        return new dv40(this.b, new kdw((byte) 23), this.e, this.f, new gfz((byte) 22), this.c, this.d);
    }

    public mv40 b() {
        av50.c(b350.class, this.e);
        av50.c(m050.class, this.f);
        return new mv40(this.b, new kdw((byte) 23), this.e, this.f, new gfz((byte) 22), this.c, this.d);
    }

    public final /* bridge */ Object c() {
        switch (this.a) {
            case 0:
                return a();
            default:
                return b();
        }
    }
}
