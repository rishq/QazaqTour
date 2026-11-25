package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class geh extends bfh {
    public static final /* synthetic */ dgh[] u = {new lkr(geh.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0), new lkr(geh.class, "annotations", "getAnnotations()Ljava/util/List;", 0), new lkr(geh.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0), new lkr(geh.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0), new lkr(geh.class, "constructors", "getConstructors()Ljava/util/Collection;", 0), new lkr(geh.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0), new lkr(geh.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0), new lkr(geh.class, "typeParameterTable", "getTypeParameterTable$kotlin_reflection()Lkotlin/reflect/jvm/internal/TypeParameterTable;", 0), new lkr(geh.class, "supertypes", "getSupertypes()Ljava/util/List;", 0), new lkr(geh.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0), new lkr(geh.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0), new lkr(geh.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0), new lkr(geh.class, "fakeOverrideMembers", "getFakeOverrideMembers()Ljava/util/Map;", 0)};
    public final xvh c;
    public final mos d;
    public final mos e;
    public final mos f;
    public final mos g;
    public final mos h;
    public final mos i;
    public final xvh j;
    public final mos k;
    public final mos l;
    public final mos m;
    public final mos n;
    public final xvh o;
    public final xvh p;
    public final mos q;
    public final mos r;
    public final mos s;
    public final /* synthetic */ ieh t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public geh(ieh iehVar) {
        super(iehVar);
        this.t = iehVar;
        f2i f2iVar = f2i.PUBLICATION;
        this.c = myh.a(f2iVar, new eeh(iehVar, this, (byte) 0));
        byte b = 2;
        this.d = oo3.N(null, new deh(iehVar, b));
        byte b2 = 3;
        this.e = oo3.N(null, new deh(iehVar, this, b2));
        byte b3 = 4;
        this.f = oo3.N(null, new deh(iehVar, this, b3));
        byte b4 = 5;
        this.g = oo3.N(null, new deh(iehVar, b4));
        this.h = oo3.N(null, new eeh(iehVar, this, b4));
        this.i = oo3.N(null, new eeh(this, iehVar, (byte) 6));
        this.j = myh.a(f2iVar, new eeh(this, iehVar, (byte) 7));
        this.k = oo3.N(null, new eeh(this, iehVar, (byte) 8));
        this.l = oo3.N(null, new eeh(this, iehVar, (byte) 9));
        byte b5 = 1;
        this.m = oo3.N(null, new eeh(iehVar, this, b5));
        this.n = oo3.N(null, new eeh(iehVar, this, b));
        this.o = myh.a(f2iVar, new eeh(this, iehVar, b2));
        this.p = myh.a(f2iVar, new deh(iehVar, b5));
        int i = 1;
        int i2 = 0;
        Class<keh> cls = keh.class;
        this.q = oo3.N(null, new feh(i2, iehVar, cls, "computeDeclaredMembers", "computeDeclaredMembers(Lkotlin/reflect/jvm/internal/KClassImpl;)Ljava/util/Collection;", i, (byte) 1));
        this.r = oo3.N(null, new feh(i2, iehVar, cls, "computeAllMembers", "computeAllMembers(Lkotlin/reflect/jvm/internal/KClassImpl;)Ljava/util/Collection;", i, (byte) 0));
        this.s = oo3.N(null, new eeh(iehVar, this, b3));
    }

    public final Collection a() {
        dgh dghVar = u[10];
        Object objInvoke = this.q.invoke();
        objInvoke.getClass();
        return (Collection) objInvoke;
    }

    public final x9l b() {
        dgh dghVar = u[0];
        Object objInvoke = this.d.invoke();
        objInvoke.getClass();
        return (x9l) objInvoke;
    }

    public final xjh c() {
        return (xjh) this.c.getValue();
    }

    public final a410 d() {
        dgh dghVar = u[7];
        Object objInvoke = this.l.invoke();
        objInvoke.getClass();
        return (a410) objInvoke;
    }
}
