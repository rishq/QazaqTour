package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class zm4 extends s4e implements n96 {
    public final boolean F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm4(x9l x9lVar, n96 n96Var, zg1 zg1Var, boolean z, ew3 ew3Var, ysw yswVar) {
        super(zg1Var, ew3Var, x9lVar, n96Var, vww.e, yswVar);
        if (x9lVar == null) {
            g0(0);
            throw null;
        }
        if (zg1Var == null) {
            g0(1);
            throw null;
        }
        if (ew3Var == null) {
            g0(2);
            throw null;
        }
        if (yswVar == null) {
            g0(3);
            throw null;
        }
        this.F = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 5:
            case 8:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 27) {
            switch (i) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.s4e
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public zm4 s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        if (eh8Var == null) {
            g0(23);
            throw null;
        }
        if (ew3Var == null) {
            g0(24);
            throw null;
        }
        if (zg1Var == null) {
            g0(25);
            throw null;
        }
        ew3 ew3Var2 = ew3.DECLARATION;
        if (ew3Var == ew3Var2 || ew3Var == ew3.SYNTHESIZED) {
            return new zm4((x9l) eh8Var, this, zg1Var, this.F, ew3Var2, yswVar);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + eh8Var + "\nkind: " + ew3Var);
    }

    public final x9l B0() {
        x9l x9lVarH = h();
        if (x9lVarH != null) {
            return x9lVarH;
        }
        g0(18);
        throw null;
    }

    @Override // defpackage.hh8, defpackage.eh8
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public final x9l h() {
        x9l x9lVar = (x9l) super.h();
        if (x9lVar != null) {
            return x9lVar;
        }
        g0(17);
        throw null;
    }

    @Override // defpackage.hh8
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public final zm4 q0() {
        zm4 zm4Var = (zm4) super.q0();
        if (zm4Var != null) {
            return zm4Var;
        }
        g0(19);
        throw null;
    }

    public final void E0(List list, zt8 zt8Var) {
        if (list == null) {
            g0(13);
            throw null;
        }
        if (zt8Var != null) {
            F0(list, zt8Var, h().K());
        } else {
            g0(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void F0(List list, zt8 zt8Var, List list2) {
        e3s e3sVarF0;
        List listD;
        if (list == null) {
            g0(10);
            throw null;
        }
        if (zt8Var == null) {
            g0(11);
            throw null;
        }
        if (list2 == null) {
            g0(12);
            throw null;
        }
        x9l x9lVarH = h();
        if (x9lVarH.g()) {
            eh8 eh8VarH = x9lVarH.h();
            if (eh8VarH instanceof x9l) {
                e3sVarF0 = ((x9l) eh8VarH).f0();
            } else {
                e3sVarF0 = null;
            }
        } else {
            e3sVarF0 = null;
        }
        x9l x9lVarH2 = h();
        if (x9lVarH2.D().isEmpty()) {
            listD = Collections.EMPTY_LIST;
            if (listD == null) {
                g0(16);
                throw null;
            }
        } else {
            listD = x9lVarH2.D();
            if (listD == null) {
                g0(15);
                throw null;
            }
        }
        v0(null, e3sVarF0, listD, list2, list, null, i6l.FINAL, zt8Var);
    }

    @Override // defpackage.s4e, defpackage.q4e, defpackage.tnx
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public final zm4 e(m410 m410Var) {
        if (m410Var != null) {
            return (zm4) super.e(m410Var);
        }
        g0(20);
        throw null;
    }

    @Override // defpackage.s4e, defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.z(this, obj);
    }

    @Override // defpackage.s4e, defpackage.fw3
    public final void Y(Collection collection) {
        if (collection != null) {
            return;
        }
        g0(22);
        throw null;
    }

    @Override // defpackage.s4e, defpackage.fw3, defpackage.cw3
    public final Collection i() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        g0(21);
        throw null;
    }

    @Override // defpackage.fw3
    public final fw3 n(eh8 eh8Var, i6l i6lVar, zt8 zt8Var, ew3 ew3Var) {
        return (zm4) r0(eh8Var, i6lVar, zt8Var, ew3Var);
    }
}
