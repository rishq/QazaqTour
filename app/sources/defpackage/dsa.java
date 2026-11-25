package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dsa extends dn4 {
    public final sn4 h;
    public final csa i;
    public final w6n j;
    public final zg1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsa(fcj fcjVar, x9l x9lVar, vcw vcwVar, ckl cklVar, w6n w6nVar, zg1 zg1Var, ysw yswVar) {
        super(fcjVar, x9lVar, cklVar, yswVar);
        if (fcjVar == null) {
            p0(6);
            throw null;
        }
        if (x9lVar == null) {
            p0(7);
            throw null;
        }
        if (vcwVar == null) {
            p0(8);
            throw null;
        }
        if (w6nVar == null) {
            p0(10);
            throw null;
        }
        this.k = zg1Var;
        this.h = new sn4(this, Collections.EMPTY_LIST, Collections.singleton(vcwVar), fcjVar);
        this.i = new csa(this, fcjVar);
        this.j = w6nVar;
    }

    public static /* synthetic */ void p0(int i) {
        String str;
        int i2;
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static dsa r0(fcj fcjVar, x9l x9lVar, ckl cklVar, bcj bcjVar, zg1 zg1Var, ysw yswVar) {
        if (fcjVar == null) {
            p0(0);
            throw null;
        }
        if (x9lVar == null) {
            p0(1);
            throw null;
        }
        if (bcjVar != null) {
            return new dsa(fcjVar, x9lVar, x9lVar.H(), cklVar, bcjVar, zg1Var, yswVar);
        }
        p0(3);
        throw null;
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.x9l, defpackage.eo4
    public final List K() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        p0(22);
        throw null;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return false;
    }

    @Override // defpackage.x9l
    public final kuk d0() {
        return juk.b;
    }

    @Override // defpackage.do4
    public final y210 f() {
        sn4 sn4Var = this.h;
        if (sn4Var != null) {
            return sn4Var;
        }
        p0(17);
        throw null;
    }

    @Override // defpackage.eo4
    public final boolean g() {
        return false;
    }

    @Override // defpackage.bf1
    public final zg1 getAnnotations() {
        zg1 zg1Var = this.k;
        if (zg1Var != null) {
            return zg1Var;
        }
        p0(21);
        throw null;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final zt8 getVisibility() {
        z69 z69Var = a79.e;
        if (z69Var != null) {
            return z69Var;
        }
        p0(20);
        throw null;
    }

    @Override // defpackage.x9l
    public final kuk i0(bnh bnhVar) {
        csa csaVar = this.i;
        if (csaVar != null) {
            return csaVar;
        }
        p0(14);
        throw null;
    }

    @Override // defpackage.x9l
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.x9l
    public final zb20 k0() {
        return null;
    }

    @Override // defpackage.x9l
    public final boolean l0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean m0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean o0() {
        return false;
    }

    public final String toString() {
        return "enum entry " + getName();
    }
}
