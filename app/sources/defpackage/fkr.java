package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class fkr extends rc20 implements ekr {
    public fvc A;
    public fvc B;
    public final boolean h;
    public acj i;
    public Function0 j;
    public final i6l k;
    public zt8 l;
    public Collection m;
    public final ekr n;
    public final ew3 o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public List u;
    public e3s v;
    public e3s w;
    public ArrayList x;
    public hkr y;
    public rkr z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fkr(eh8 eh8Var, ekr ekrVar, zg1 zg1Var, i6l i6lVar, zt8 zt8Var, boolean z, ckl cklVar, ew3 ew3Var, ysw yswVar, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super(eh8Var, zg1Var, cklVar, null, yswVar);
        if (eh8Var == null) {
            g0(0);
            throw null;
        }
        if (zg1Var == null) {
            g0(1);
            throw null;
        }
        if (i6lVar == null) {
            g0(2);
            throw null;
        }
        if (zt8Var == null) {
            g0(3);
            throw null;
        }
        if (cklVar == null) {
            g0(4);
            throw null;
        }
        if (ew3Var == null) {
            g0(5);
            throw null;
        }
        if (yswVar == null) {
            g0(6);
            throw null;
        }
        this.h = z;
        this.m = null;
        this.u = Collections.EMPTY_LIST;
        this.k = i6lVar;
        this.l = zt8Var;
        this.n = ekrVar == null ? this : ekrVar;
        this.o = ew3Var;
        this.p = z2;
        this.q = z3;
        this.r = z4;
        this.s = z5;
        this.t = z6;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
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
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[0] = "originalSubstitutor";
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[0] = "newModality";
                break;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                objArr[0] = "newVisibility";
                break;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i == 38) {
            objArr[1] = "getOriginal";
        } else if (i == 39) {
            objArr[1] = "getKind";
        } else if (i == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 42) {
            switch (i) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    objArr[1] = "getVisibility";
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[2] = "substitute";
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static fkr s0(eh8 eh8Var, i6l i6lVar, zt8 zt8Var, boolean z, ckl cklVar, ew3 ew3Var, ysw yswVar) {
        yg1 yg1Var = ofj.d;
        if (eh8Var == null) {
            g0(7);
            throw null;
        }
        if (i6lVar == null) {
            g0(9);
            throw null;
        }
        if (zt8Var == null) {
            g0(10);
            throw null;
        }
        if (cklVar == null) {
            g0(11);
            throw null;
        }
        if (ew3Var == null) {
            g0(12);
            throw null;
        }
        if (yswVar != null) {
            return new fkr(eh8Var, null, yg1Var, i6lVar, zt8Var, z, cklVar, ew3Var, yswVar, false, false, false, false, false);
        }
        g0(13);
        throw null;
    }

    public static q4e u0(m410 m410Var, akr akrVar) {
        if (akrVar == null) {
            g0(31);
            throw null;
        }
        if (akrVar.S() != null) {
            return akrVar.S().e(m410Var);
        }
        return null;
    }

    @Override // defpackage.cw3
    public final e3s A() {
        return this.v;
    }

    @Override // defpackage.qc20
    public final boolean C() {
        return this.h;
    }

    @Override // defpackage.rc20, defpackage.cw3
    public final e3s E() {
        return this.w;
    }

    @Override // defpackage.ekr
    public final fvc F() {
        return this.B;
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return this.r;
    }

    @Override // defpackage.qc20
    public final z66 P() {
        acj acjVar = this.i;
        if (acjVar != null) {
            return (z66) acjVar.invoke();
        }
        return null;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.y(this, obj);
    }

    @Override // defpackage.ekr
    public final fvc T() {
        return this.A;
    }

    @Override // defpackage.rc20, defpackage.cw3
    public final List U() {
        List list = this.u;
        if (list != null) {
            return list;
        }
        g0(22);
        throw null;
    }

    @Override // defpackage.qc20
    public final boolean V() {
        return this.p;
    }

    @Override // defpackage.fw3
    public final void Y(Collection collection) {
        if (collection != null) {
            this.m = collection;
        } else {
            g0(40);
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [ekr] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // defpackage.hh8
    /* JADX INFO: renamed from: a */
    public final ekr q0() {
        ekr ekrVar = this.n;
        ?? Q0 = this;
        if (ekrVar != this) {
            Q0 = ekrVar.q0();
        }
        if (Q0 != 0) {
            return Q0;
        }
        g0(38);
        throw null;
    }

    @Override // defpackage.fw3
    public final ew3 b() {
        ew3 ew3Var = this.o;
        if (ew3Var != null) {
            return ew3Var;
        }
        g0(39);
        throw null;
    }

    @Override // defpackage.tnx
    public final ekr e(m410 m410Var) {
        if (m410Var == null) {
            g0(27);
            throw null;
        }
        i410 i410Var = m410Var.a;
        if (i410Var.e()) {
            return this;
        }
        ps00 ps00Var = new ps00(this);
        ps00Var.t(i410Var);
        ps00Var.r(q0());
        return ps00Var.b();
    }

    @Override // defpackage.ekr
    public final hkr getGetter() {
        return this.y;
    }

    @Override // defpackage.rc20, defpackage.cw3
    public final vmh getReturnType() {
        vmh type = getType();
        if (type != null) {
            return type;
        }
        g0(23);
        throw null;
    }

    @Override // defpackage.ekr
    public final rkr getSetter() {
        return this.z;
    }

    @Override // defpackage.rc20, defpackage.cw3
    public final List getTypeParameters() {
        ArrayList arrayList = this.x;
        if (arrayList != null) {
            return arrayList;
        }
        qfu.h(this, "typeParameters == null for ");
        return null;
    }

    @Override // defpackage.jh8, defpackage.xtk
    public final zt8 getVisibility() {
        zt8 zt8Var = this.l;
        if (zt8Var != null) {
            return zt8Var;
        }
        g0(25);
        throw null;
    }

    @Override // defpackage.cw3
    public final Collection i() {
        Collection collection = this.m;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        g0(41);
        throw null;
    }

    @Override // defpackage.qc20
    public boolean isConst() {
        return this.q;
    }

    @Override // defpackage.xtk
    public boolean isExternal() {
        return this.s;
    }

    @Override // defpackage.xtk
    public final i6l k() {
        i6l i6lVar = this.k;
        if (i6lVar != null) {
            return i6lVar;
        }
        g0(24);
        throw null;
    }

    @Override // defpackage.ekr
    public final ArrayList m() {
        ArrayList arrayList = new ArrayList(2);
        hkr hkrVar = this.y;
        if (hkrVar != null) {
            arrayList.add(hkrVar);
        }
        rkr rkrVar = this.z;
        if (rkrVar != null) {
            arrayList.add(rkrVar);
        }
        return arrayList;
    }

    @Override // defpackage.cw3
    public Object o(q79 q79Var) {
        throw null;
    }

    @Override // defpackage.fw3
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final fkr n(eh8 eh8Var, i6l i6lVar, zt8 zt8Var, ew3 ew3Var) {
        ps00 ps00Var = new ps00(this);
        ps00Var.s(eh8Var);
        ps00Var.r(null);
        ps00Var.p(i6lVar);
        ps00Var.u(zt8Var);
        ps00Var.o(ew3Var);
        ps00Var.n();
        fkr fkrVarB = ps00Var.b();
        if (fkrVarB != null) {
            return fkrVarB;
        }
        g0(42);
        throw null;
    }

    @Override // defpackage.ekr
    public final boolean t() {
        return this.t;
    }

    public fkr t0(eh8 eh8Var, i6l i6lVar, zt8 zt8Var, ekr ekrVar, ew3 ew3Var, ckl cklVar) {
        if (eh8Var == null) {
            g0(32);
            throw null;
        }
        if (i6lVar == null) {
            g0(33);
            throw null;
        }
        if (zt8Var == null) {
            g0(34);
            throw null;
        }
        if (ew3Var == null) {
            g0(35);
            throw null;
        }
        if (cklVar == null) {
            g0(36);
            throw null;
        }
        return new fkr(eh8Var, ekrVar, getAnnotations(), i6lVar, zt8Var, this.h, cklVar, ew3Var, ysw.P0, this.p, isConst(), this.r, isExternal(), this.t);
    }

    public final void v0(hkr hkrVar, rkr rkrVar, fvc fvcVar, fvc fvcVar2) {
        this.y = hkrVar;
        this.z = rkrVar;
        this.A = fvcVar;
        this.B = fvcVar2;
    }

    public final void w0(acj acjVar, Function0 function0) {
        if (function0 == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.j = function0;
        if (acjVar == null) {
            acjVar = (acj) function0.invoke();
        }
        this.i = acjVar;
    }

    public final void y0(vmh vmhVar, List list, e3s e3sVar, awh awhVar, List list2) {
        if (vmhVar == null) {
            g0(17);
            throw null;
        }
        if (list == null) {
            g0(18);
            throw null;
        }
        if (list2 == null) {
            g0(19);
            throw null;
        }
        this.g = vmhVar;
        this.x = new ArrayList(list);
        this.w = awhVar;
        this.v = e3sVar;
        this.u = list2;
    }

    public void x0(vmh vmhVar) {
    }
}
