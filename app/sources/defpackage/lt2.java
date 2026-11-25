package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lt2 implements wgu {
    public static final lt2 c;
    public static final lt2 d;
    public final ugu a;
    public final pb2 b;

    static {
        ugu uguVar = ugu.RECORD_AND_SAMPLE;
        o42 o42Var = o42.e;
        c = new lt2(uguVar, o42Var);
        d = new lt2(ugu.DROP, o42Var);
        new lt2(ugu.RECORD_ONLY, o42Var);
    }

    public lt2(ugu uguVar, pb2 pb2Var) {
        if (uguVar == null) {
            k530.j("Null decision");
            throw null;
        }
        this.a = uguVar;
        if (pb2Var != null) {
            this.b = pb2Var;
        } else {
            k530.j("Null attributes");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lt2)) {
            return false;
        }
        lt2 lt2Var = (lt2) obj;
        return this.a.equals(lt2Var.a) && this.b.equals(lt2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ImmutableSamplingResult{decision=" + this.a + ", attributes=" + this.b + "}";
    }
}
