package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class suy {
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;

    static {
        cy3.p(0, 1, 2, 3, 4);
        va20.L(5);
        va20.L(6);
    }

    public suy() {
        so soVar = so.c;
    }

    public final long a(int i, int i2) {
        qo qoVarA = so.c.a(i);
        if (qoVarA.a != -1) {
            return qoVarA.e[i2];
        }
        return -9223372036854775807L;
    }

    public final int b(long j) {
        qo qoVarA;
        int i;
        so soVar = so.c;
        long j2 = this.d;
        int i2 = soVar.a;
        if (j != Long.MIN_VALUE && (j2 == -9223372036854775807L || j < j2)) {
            int i3 = 0;
            while (i3 < i2) {
                soVar.a(i3).getClass();
                soVar.a(i3).getClass();
                if (0 > j && ((i = (qoVarA = soVar.a(i3)).a) == -1 || qoVarA.a(-1) < i)) {
                    break;
                }
                i3++;
            }
            if (i3 < i2) {
                if (j2 != -9223372036854775807L) {
                    soVar.a(i3).getClass();
                    if (0 <= j2) {
                    }
                }
                return i3;
            }
        }
        return -1;
    }

    public final int c(long j) {
        so soVar = so.c;
        int i = soVar.a;
        int i2 = i - 1;
        if (i2 == i - 1) {
            soVar.a(i2).getClass();
        }
        while (i2 >= 0 && j != Long.MIN_VALUE) {
            soVar.a(i2).getClass();
            if (j >= 0) {
                break;
            }
            i2--;
        }
        if (i2 >= 0) {
            qo qoVarA = soVar.a(i2);
            int i3 = qoVarA.a;
            if (i3 != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = qoVarA.d[i4];
                    if (i5 != 0 && i5 != 1) {
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    public final long d(int i) {
        so.c.a(i).getClass();
        return 0L;
    }

    public final int e(int i) {
        return so.c.a(i).a(-1);
    }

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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !suy.class.equals(obj.getClass())) {
            return false;
        }
        suy suyVar = (suy) obj;
        if (!Objects.equals(this.a, suyVar.a) || !Objects.equals(this.b, suyVar.b) || this.c != suyVar.c || this.d != suyVar.d || this.e != suyVar.e || this.f != suyVar.f) {
            return false;
        }
        so soVar = so.c;
        return soVar.equals(soVar);
    }

    public final boolean f(int i) {
        so soVar = so.c;
        int i2 = soVar.a;
        if (i != i2 - 1 || i != i2 - 1) {
            return false;
        }
        soVar.a(i).getClass();
        return false;
    }

    public final boolean g(int i) {
        so.c.a(i).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i, long j, long j2, boolean z) {
        so soVar = so.c;
        this.a = obj;
        this.b = obj2;
        this.c = i;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j = this.d;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        return so.c.hashCode() + ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
