package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j9z extends bl20 {
    public final qbe c;
    public final x8z d;
    public final a8z e;
    public final m8z f;
    public final ofy g;
    public final yif h;
    public final lce i;
    public final kpe j;
    public final g1s k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [m4w] */
    /* JADX WARN: Type inference failed for: r8v3, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public j9z(qbe qbeVar, x8z x8zVar, a8z a8zVar, m8z m8zVar, ofy ofyVar, yif yifVar, lce lceVar, spu spuVar, kpe kpeVar) {
        qbeVar.getClass();
        x8zVar.getClass();
        a8zVar.getClass();
        ?? r6 = a8zVar.h;
        m8zVar.getClass();
        ofyVar.getClass();
        yifVar.getClass();
        lceVar.getClass();
        kpeVar.getClass();
        this.c = qbeVar;
        this.d = x8zVar;
        this.e = a8zVar;
        this.f = m8zVar;
        this.g = ofyVar;
        this.h = yifVar;
        this.i = lceVar;
        this.j = kpeVar;
        this.k = oo3.U(new nrv(new ycd[]{a8zVar.m, x8zVar.c, new jnu(qbeVar.c, (byte) 5), j740.v(((zif) yifVar).a(hfe.b)), oo3.U(new vpn(lceVar.b, (byte) 12), a930.G(this), new t4x(0L, Long.MAX_VALUE), Boolean.FALSE)}, this, (byte) 12), a930.G(this), new t4x(5000L, Long.MAX_VALUE), p9z.a);
        ln1.f0(a930.G(this), null, null, new b9z(this, 0, (byte) 0), 3);
        zt9 zt9Var = spuVar.b;
        k9z k9zVar = (k9z) zt9Var.h("RouteTour.tourType");
        int i = c9z.a[(k9zVar == null ? k9z.Trail : k9zVar).ordinal()];
        if (i == 1) {
            Float f = (Float) zt9Var.h("RouteTour.routeLengthArg");
            ?? n3lVar = f != null ? new n3l(f.floatValue()) : 0;
            if (n3lVar != 0) {
                Object[] objArr = (Object[]) zt9Var.h("RouteTour.routePolylinesArg");
                List listX = w52.X((String[]) (objArr == null ? new String[0] : objArr));
                listX.getClass();
                a8zVar.i.a(listX);
                r6.a(n3lVar);
                return;
            }
            return;
        }
        if (i != 2) {
            k530.a();
            throw null;
        }
        String str = (String) zt9Var.h("TrailTour.trailNameArg");
        String str2 = (String) zt9Var.h("TrailTour.trailSlugArg");
        ga00 ga00Var = (str == null || str2 == null) ? null : new ga00(str, str2, String.valueOf((Long) zt9Var.h("TrailTour.trailRemoteIdArg")));
        Long l = (Long) zt9Var.h("TrailTour.trailRemoteIdArg");
        Float f2 = (Float) zt9Var.h("TrailTour.trailLengthArg");
        n3l n3lVar2 = f2 != null ? new n3l(f2.floatValue()) : null;
        if (l == null || n3lVar2 == null) {
            return;
        }
        long jLongValue = l.longValue();
        a8zVar.j = ga00Var;
        a8zVar.g.a(Long.valueOf(jLongValue));
        r6.a(n3lVar2);
    }
}
