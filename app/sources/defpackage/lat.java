package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lat implements wgh {
    public static final yy3 j = new yy3(50, (byte) 2);
    public final lwh b;
    public final wgh c;
    public final wgh d;
    public final int e;
    public final int f;
    public final Class g;
    public final bbo h;
    public final po00 i;

    public lat(lwh lwhVar, wgh wghVar, wgh wghVar2, int i, int i2, po00 po00Var, Class cls, bbo bboVar) {
        this.b = lwhVar;
        this.c = wghVar;
        this.d = wghVar2;
        this.e = i;
        this.f = i2;
        this.i = po00Var;
        this.g = cls;
        this.h = bboVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        Object objG;
        lwh lwhVar = this.b;
        synchronized (lwhVar) {
            lnj lnjVar = (lnj) lwhVar.d;
            gvq gvqVarV1 = (gvq) ((ArrayDeque) lnjVar.c).poll();
            if (gvqVarV1 == null) {
                gvqVarV1 = lnjVar.V1();
            }
            knj knjVar = (knj) gvqVarV1;
            knjVar.b = 8;
            knjVar.c = byte[].class;
            objG = lwhVar.g(knjVar, byte[].class);
        }
        byte[] bArr = (byte[]) objG;
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        po00 po00Var = this.i;
        if (po00Var != null) {
            po00Var.b(messageDigest);
        }
        this.h.b(messageDigest);
        yy3 yy3Var = j;
        Class cls = this.g;
        byte[] bytes = (byte[]) yy3Var.c(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(wgh.a);
            yy3Var.i(cls, bytes);
        }
        messageDigest.update(bytes);
        this.b.i(bArr);
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (obj instanceof lat) {
            lat latVar = (lat) obj;
            if (this.f == latVar.f && this.e == latVar.e && ta20.y(this.i, latVar.i) && this.g.equals(latVar.g) && this.c.equals(latVar.c) && this.d.equals(latVar.d) && this.h.equals(latVar.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31) + this.f;
        po00 po00Var = this.i;
        if (po00Var != null) {
            iHashCode = (iHashCode * 31) + po00Var.hashCode();
        }
        int iHashCode2 = this.g.hashCode();
        return this.h.b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + CoreConstants.CURLY_RIGHT;
    }
}
