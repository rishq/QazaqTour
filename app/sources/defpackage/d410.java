package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d410 extends c410 {
    public final sc20 a;
    public final vmh b;

    public d410(vmh vmhVar, sc20 sc20Var) {
        if (sc20Var == null) {
            e(0);
            throw null;
        }
        if (vmhVar == null) {
            e(1);
            throw null;
        }
        this.a = sc20Var;
        this.b = vmhVar;
    }

    public static /* synthetic */ void e(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i == 3) {
            objArr[2] = "replaceType";
        } else if (i != 4 && i != 5) {
            if (i != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.c410
    public final sc20 a() {
        sc20 sc20Var = this.a;
        if (sc20Var != null) {
            return sc20Var;
        }
        e(4);
        throw null;
    }

    @Override // defpackage.c410
    public final vmh b() {
        vmh vmhVar = this.b;
        if (vmhVar != null) {
            return vmhVar;
        }
        e(5);
        throw null;
    }

    @Override // defpackage.c410
    public final boolean c() {
        return false;
    }

    @Override // defpackage.c410
    public final c410 d(bnh bnhVar) {
        vmh vmhVar = this.b;
        vmhVar.getClass();
        return new d410(vmhVar, this.a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d410(vmh vmhVar) {
        this(vmhVar, sc20.INVARIANT);
        if (vmhVar != null) {
        } else {
            e(2);
            throw null;
        }
    }
}
