package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class fn4 extends dn4 {
    public final i6l h;
    public final ln4 i;
    public final sn4 j;
    public kuk k;
    public Set l;
    public zm4 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn4(eh8 eh8Var, ckl cklVar, i6l i6lVar, ln4 ln4Var, Collection collection, fcj fcjVar) {
        super(fcjVar, eh8Var, cklVar, ysw.P0);
        if (eh8Var == null) {
            p0(0);
            throw null;
        }
        if (cklVar == null) {
            p0(1);
            throw null;
        }
        if (i6lVar == null) {
            p0(2);
            throw null;
        }
        if (ln4Var == null) {
            p0(3);
            throw null;
        }
        if (collection == null) {
            p0(4);
            throw null;
        }
        if (fcjVar == null) {
            p0(6);
            throw null;
        }
        this.h = i6lVar;
        this.i = ln4Var;
        this.j = new sn4(this, Collections.EMPTY_LIST, collection, fcjVar);
    }

    public static /* synthetic */ void p0(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case 12:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.x9l
    public final ln4 L() {
        ln4 ln4Var = this.i;
        if (ln4Var != null) {
            return ln4Var;
        }
        p0(15);
        throw null;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return false;
    }

    @Override // defpackage.do4
    public final y210 f() {
        sn4 sn4Var = this.j;
        if (sn4Var != null) {
            return sn4Var;
        }
        p0(10);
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

    @Override // defpackage.x9l
    public final kuk i0(bnh bnhVar) {
        kuk kukVar = this.k;
        if (kukVar != null) {
            return kukVar;
        }
        p0(13);
        throw null;
    }

    @Override // defpackage.x9l
    public final zm4 j0() {
        return this.m;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final i6l k() {
        i6l i6lVar = this.h;
        if (i6lVar != null) {
            return i6lVar;
        }
        p0(16);
        throw null;
    }

    @Override // defpackage.x9l
    public final Collection l() {
        Set set = this.l;
        if (set != null) {
            return set;
        }
        p0(11);
        throw null;
    }

    public final void r0(kuk kukVar, Set set, zm4 zm4Var) {
        if (set == null) {
            p0(8);
            throw null;
        }
        this.k = kukVar;
        this.l = set;
        this.m = zm4Var;
    }

    public String toString() {
        return "class " + getName();
    }
}
