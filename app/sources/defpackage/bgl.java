package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bgl extends dn4 {
    public final ln4 h;
    public i6l i;
    public zt8 j;
    public sn4 k;
    public ArrayList l;
    public final ArrayList m;
    public final fcj n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgl(baa baaVar, ln4 ln4Var, ckl cklVar, fcj fcjVar) {
        super(fcjVar, baaVar, cklVar, ysw.P0);
        if (ln4Var == null) {
            p0(1);
            throw null;
        }
        if (fcjVar == null) {
            p0(4);
            throw null;
        }
        this.m = new ArrayList();
        this.n = fcjVar;
        this.h = ln4Var;
    }

    public static /* synthetic */ void p0(int i) {
        String str;
        int i2;
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.x9l, defpackage.eo4
    public final List K() {
        ArrayList arrayList = this.l;
        if (arrayList != null) {
            return arrayList;
        }
        p0(15);
        throw null;
    }

    @Override // defpackage.x9l
    public final ln4 L() {
        ln4 ln4Var = this.h;
        if (ln4Var != null) {
            return ln4Var;
        }
        p0(8);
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
        sn4 sn4Var = this.k;
        if (sn4Var != null) {
            return sn4Var;
        }
        p0(11);
        throw null;
    }

    @Override // defpackage.eo4
    public final boolean g() {
        return false;
    }

    @Override // defpackage.bf1
    public final zg1 getAnnotations() {
        return ofj.d;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final zt8 getVisibility() {
        zt8 zt8Var = this.j;
        if (zt8Var != null) {
            return zt8Var;
        }
        p0(10);
        throw null;
    }

    @Override // defpackage.x9l
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.x9l
    public final zm4 j0() {
        return null;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final i6l k() {
        i6l i6lVar = this.i;
        if (i6lVar != null) {
            return i6lVar;
        }
        p0(7);
        throw null;
    }

    @Override // defpackage.x9l
    public final zb20 k0() {
        return null;
    }

    @Override // defpackage.x9l
    public final Collection l() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        p0(13);
        throw null;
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
        return fh8.p0(this);
    }
}
