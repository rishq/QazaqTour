package defpackage;

import com.alltrails.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class om9 {
    public final jb6 a;
    public final mlw b;

    public om9(jb6 jb6Var) {
        this.a = jb6Var;
        this.b = null;
    }

    public final nf a(long j, long j2) {
        return b(new MapIdentifier(Long.valueOf(j2), null, Long.valueOf(j), null, 8, null));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final nf b(MapIdentifier mapIdentifier) {
        ycd gv6Var;
        nw3 nw3VarI = cn1.i(this.a.c(mapIdentifier));
        Long trailRemoteId = mapIdentifier.getTrailRemoteId();
        if (trailRemoteId != null) {
            long jLongValue = trailRemoteId.longValue();
            mlw mlwVar = this.b;
            gv6Var = mlwVar != null ? ((cmw) mlwVar).f(jLongValue) : null;
            if (gv6Var == null) {
                gv6Var = new gv6(Boolean.FALSE, (byte) 2);
            }
        } else {
            gv6Var = new gv6(Boolean.FALSE, (byte) 2);
        }
        return new nf(swi.D(ued.a(new nfd(nw3VarI, gv6Var, new v61()), new nm9((byte) 0)), un9.a), (byte) 2);
    }

    public om9(jb6 jb6Var, mlw mlwVar) {
        this.a = jb6Var;
        this.b = mlwVar;
    }
}
