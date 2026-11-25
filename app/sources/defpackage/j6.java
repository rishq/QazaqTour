package defpackage;

import io.ktor.http.LinkHeader;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j6 extends h6 {
    public final hct d;
    public final /* synthetic */ k6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(k6 k6Var, fcj fcjVar) {
        super(fcjVar);
        hct hctVar = hct.r;
        if (fcjVar == null) {
            i(0);
            throw null;
        }
        this.e = k6Var;
        this.d = hctVar;
    }

    public static /* synthetic */ void i(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case 6:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 7:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i == 2) {
            objArr[1] = "getParameters";
        } else if (i == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case 7:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.y210
    public final do4 C() {
        return this.e;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return true;
    }

    @Override // defpackage.h6
    public final Collection a() {
        List listS0 = this.e.s0();
        if (listS0 != null) {
            return listS0;
        }
        i(1);
        throw null;
    }

    @Override // defpackage.y210
    public final zkh d() {
        zkh zkhVarD = y69.i(this.e).d();
        if (zkhVarD != null) {
            return zkhVarD;
        }
        i(4);
        throw null;
    }

    @Override // defpackage.h6
    public final hct e() {
        hct hctVar = this.d;
        if (hctVar != null) {
            return hctVar;
        }
        i(5);
        throw null;
    }

    @Override // defpackage.h6
    public final boolean g(do4 do4Var) {
        if (!(do4Var instanceof t310)) {
            return false;
        }
        return gjk.f.K0(this.e, (t310) do4Var, true, d1.e);
    }

    @Override // defpackage.y210
    public final List getParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        i(2);
        throw null;
    }

    @Override // defpackage.h6
    public final List h(List list) {
        if (list == null) {
            i(7);
            throw null;
        }
        List listR0 = this.e.r0(list);
        if (listR0 != null) {
            return listR0;
        }
        i(8);
        throw null;
    }

    public final String toString() {
        return this.e.getName().b;
    }
}
