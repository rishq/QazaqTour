package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ig1 implements hg1 {
    public final vmh a;
    public final Map b;
    public final ysw c;

    public ig1(vcw vcwVar, Map map, ysw yswVar) {
        if (vcwVar == null) {
            a(0);
            throw null;
        }
        if (map == null) {
            a(1);
            throw null;
        }
        this.a = vcwVar;
        this.b = map;
        this.c = yswVar;
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "valueArguments";
        } else if (i == 2) {
            objArr[0] = "source";
        } else if (i == 3 || i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i == 3) {
            objArr[1] = "getType";
        } else if (i == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 3 && i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.hg1
    public final ysw c() {
        return this.c;
    }

    @Override // defpackage.hg1
    public final Map d() {
        Map map = this.b;
        if (map != null) {
            return map;
        }
        a(4);
        throw null;
    }

    @Override // defpackage.hg1
    public final evd e() {
        x9l x9lVarD = y69.d(this);
        if (x9lVarD != null) {
            if (oua.f(x9lVarD)) {
                x9lVarD = null;
            }
            if (x9lVarD != null) {
                return y69.c(x9lVarD);
            }
        }
        return null;
    }

    @Override // defpackage.hg1
    public final vmh getType() {
        vmh vmhVar = this.a;
        if (vmhVar != null) {
            return vmhVar;
        }
        a(3);
        throw null;
    }

    public final String toString() {
        return p69.c.p(this, null);
    }
}
