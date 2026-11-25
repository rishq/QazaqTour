package defpackage;

import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u310 extends k6 {
    public final ArrayList m;
    public boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u310(int i, zg1 zg1Var, eh8 eh8Var, fcj fcjVar, ckl cklVar, sc20 sc20Var, boolean z) {
        super(i, zg1Var, eh8Var, fcjVar, cklVar, sc20Var, z);
        if (eh8Var == null) {
            g0(19);
            throw null;
        }
        if (zg1Var == null) {
            g0(20);
            throw null;
        }
        if (sc20Var == null) {
            g0(21);
            throw null;
        }
        if (cklVar == null) {
            g0(22);
            throw null;
        }
        if (fcjVar == null) {
            g0(25);
            throw null;
        }
        this.m = new ArrayList(1);
        this.n = false;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 5 || i == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 28) ? 2 : 3];
        switch (i) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[0] = "storageManager";
                break;
            case 5:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[0] = "bound";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
        }
        if (i == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i) {
            case 5:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[2] = "<init>";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[2] = "addUpperBound";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 5 && i != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static u310 t0(int i, zg1 zg1Var, eh8 eh8Var, fcj fcjVar, ckl cklVar, sc20 sc20Var, boolean z) {
        if (eh8Var == null) {
            g0(6);
            throw null;
        }
        if (zg1Var == null) {
            g0(7);
            throw null;
        }
        if (sc20Var == null) {
            g0(8);
            throw null;
        }
        if (cklVar == null) {
            g0(9);
            throw null;
        }
        if (fcjVar != null) {
            return new u310(i, zg1Var, eh8Var, fcjVar, cklVar, sc20Var, z);
        }
        g0(11);
        throw null;
    }

    public static u310 u0(l1 l1Var, sc20 sc20Var, ckl cklVar, int i, fcj fcjVar) {
        yg1 yg1Var = ofj.d;
        if (sc20Var == null) {
            g0(2);
            throw null;
        }
        if (fcjVar == null) {
            g0(4);
            throw null;
        }
        u310 u310VarT0 = t0(i, yg1Var, l1Var, fcjVar, cklVar, sc20Var, false);
        int i2 = y69.a;
        z9l z9lVarC = w69.c(l1Var);
        z9lVarC.getClass();
        vcw vcwVarN = z9lVarC.d().n();
        if (u310VarT0.n) {
            k530.f("Type parameter descriptor is already initialized: ".concat(u310VarT0.v0()));
            return null;
        }
        if (!hzg.D(vcwVarN)) {
            u310VarT0.m.add(vcwVarN);
        }
        if (u310VarT0.n) {
            k530.f("Type parameter descriptor is already initialized: ".concat(u310VarT0.v0()));
            return null;
        }
        u310VarT0.n = true;
        return u310VarT0;
    }

    @Override // defpackage.k6
    public final List s0() {
        if (!this.n) {
            k530.f("Type parameter descriptor is not initialized: ".concat(v0()));
            return null;
        }
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return arrayList;
        }
        g0(28);
        throw null;
    }

    public final String v0() {
        return getName() + " declared in " + w69.f(h());
    }
}
