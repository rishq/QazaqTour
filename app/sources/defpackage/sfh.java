package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sfh extends bfh {
    public static final /* synthetic */ dgh[] h = {new lkr(sfh.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0), new lkr(sfh.class, Action.SCOPE_ATTRIBUTE, "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0), new lkr(sfh.class, "members", "getMembers()Ljava/util/Collection;", 0)};
    public final xvh c;
    public final mos d;
    public final mos e;
    public final xvh f;
    public final mos g;

    public sfh(tfh tfhVar) {
        super(tfhVar);
        f2i f2iVar = f2i.PUBLICATION;
        this.c = myh.a(f2iVar, new rfh(tfhVar, this));
        byte b = 1;
        this.d = oo3.N(null, new qfh(tfhVar, b));
        this.e = oo3.N(null, new a6h(this, (byte) 7));
        this.f = myh.a(f2iVar, new rfh(this, tfhVar, b));
        this.g = oo3.N(null, new rfh(this, tfhVar, (byte) 2));
    }

    public final List a() {
        return (List) this.c.getValue();
    }

    public final jos b() {
        dgh dghVar = h[0];
        return (jos) this.d.invoke();
    }

    public final Class c() {
        return (Class) this.f.getValue();
    }

    public final kuk d() {
        dgh dghVar = h[1];
        Object objInvoke = this.e.invoke();
        objInvoke.getClass();
        return (kuk) objInvoke;
    }
}
