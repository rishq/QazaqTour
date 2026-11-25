package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapView;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t410 {
    public static final jua a = oua.c(mua.DONT_CARE, new String[0]);
    public static final jua b = oua.c(mua.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);
    public static final s410 c = new s410("NO_EXPECTED_TYPE");
    public static final s410 d = new s410("UNIT_EXPECTED_TYPE");

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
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
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case 48:
            case 53:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case 40:
            default:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                objArr[0] = "projections";
                break;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                objArr[0] = "a";
                break;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                objArr[0] = "b";
                break;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                objArr[0] = "specialType";
                break;
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i == 11 || i == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i != 53) {
            if (i != 6 && i != 7) {
                switch (i) {
                    case SyslogConstants.LOG_NEWS /* 56 */:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case 48:
            case 53:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[2] = "getAllSupertypes";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[2] = "isNullableType";
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[2] = "acceptsNullable";
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                objArr[2] = "equalTypes";
                break;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case MapView.DEFAULT_FPS /* 60 */:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 9 && i != 11 && i != 15 && i != 17 && i != 19 && i != 26 && i != 35 && i != 48 && i != 53 && i != 6 && i != 7) {
            switch (i) {
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(vmh vmhVar) {
        if (vmhVar == null) {
            a(28);
            throw null;
        }
        if (vmhVar.d0()) {
            return true;
        }
        return (vmhVar.g0() instanceof zad) && b(((zad) vmhVar.g0()).d);
    }

    public static boolean c(vmh vmhVar, Function1 function1, cnw cnwVar) {
        if (vmhVar == null) {
            return false;
        }
        od10 od10VarG0 = vmhVar.g0();
        if (m(vmhVar)) {
            return ((Boolean) function1.invoke(od10VarG0)).booleanValue();
        }
        if (cnwVar != null && cnwVar.contains(vmhVar)) {
            return false;
        }
        if (((Boolean) function1.invoke(od10VarG0)).booleanValue()) {
            return true;
        }
        if (cnwVar == null) {
            cnwVar = cnw.f();
        }
        cnwVar.add(vmhVar);
        zad zadVar = od10VarG0 instanceof zad ? (zad) od10VarG0 : null;
        if (zadVar != null && (c(zadVar.c, function1, cnwVar) || c(zadVar.d, function1, cnwVar))) {
            return true;
        }
        if ((od10VarG0 instanceof kt8) && c(((kt8) od10VarG0).c, function1, cnwVar)) {
            return true;
        }
        y210 y210VarC0 = vmhVar.c0();
        if (y210VarC0 instanceof iyg) {
            Iterator it = ((iyg) y210VarC0).c.iterator();
            while (it.hasNext()) {
                if (c((vmh) it.next(), function1, cnwVar)) {
                    return true;
                }
            }
            return false;
        }
        for (c410 c410Var : vmhVar.R()) {
            if (!c410Var.c() && c(c410Var.b(), function1, cnwVar)) {
                return true;
            }
        }
        return false;
    }

    public static List d(List list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new d410(((t310) it.next()).H()));
        }
        List listM0 = CollectionsKt.M0(arrayList);
        if (listM0 != null) {
            return listM0;
        }
        a(17);
        throw null;
    }

    public static boolean e(vmh vmhVar) {
        if (vmhVar == null) {
            a(27);
            throw null;
        }
        if (!vmhVar.d0() && (!(vmhVar.g0() instanceof zad) || !e(((zad) vmhVar.g0()).d))) {
            if (!(vmhVar.g0() instanceof kt8)) {
                if (f(vmhVar)) {
                    if (!(vmhVar.c0().C() instanceof x9l)) {
                        m410 m410VarD = m410.d(vmhVar);
                        Collection<vmh> collectionC = vmhVar.c0().c();
                        ArrayList arrayList = new ArrayList(collectionC.size());
                        for (vmh vmhVar2 : collectionC) {
                            if (vmhVar2 == null) {
                                a(21);
                                throw null;
                            }
                            vmh vmhVarH = m410VarD.h(vmhVar2, sc20.INVARIANT);
                            vmh vmhVarI = vmhVarH != null ? i(vmhVarH, vmhVar.d0()) : null;
                            if (vmhVarI != null) {
                                arrayList.add(vmhVarI);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (e((vmh) it.next())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                y210 y210VarC0 = vmhVar.c0();
                if (y210VarC0 instanceof iyg) {
                    Iterator it2 = ((iyg) y210VarC0).c.iterator();
                    while (it2.hasNext()) {
                        if (e((vmh) it2.next())) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean f(vmh vmhVar) {
        if (vmhVar == null) {
            a(60);
            throw null;
        }
        if ((vmhVar.c0().C() instanceof t310 ? (t310) vmhVar.c0().C() : null) != null) {
            return true;
        }
        vmhVar.c0();
        return false;
    }

    public static od10 g(vmh vmhVar) {
        if (vmhVar != null) {
            return h(vmhVar, true);
        }
        a(1);
        throw null;
    }

    public static od10 h(vmh vmhVar, boolean z) {
        if (vmhVar == null) {
            a(3);
            throw null;
        }
        od10 od10VarH0 = vmhVar.g0().h0(z);
        if (od10VarH0 != null) {
            return od10VarH0;
        }
        a(4);
        throw null;
    }

    public static vmh i(vmh vmhVar, boolean z) {
        if (vmhVar != null) {
            return z ? h(vmhVar, true) : vmhVar;
        }
        a(8);
        throw null;
    }

    public static vcw j(vcw vcwVar, boolean z) {
        if (vcwVar == null) {
            a(5);
            throw null;
        }
        if (!z) {
            return vcwVar;
        }
        vcw vcwVarK0 = vcwVar.h0(true);
        if (vcwVarK0 != null) {
            return vcwVarK0;
        }
        a(6);
        throw null;
    }

    public static r2x k(t310 t310Var) {
        if (t310Var != null) {
            return new r2x(t310Var);
        }
        a(45);
        throw null;
    }

    public static c410 l(t310 t310Var, z6h z6hVar) {
        if (t310Var != null) {
            return z6hVar.d() == q410.SUPERTYPE ? new d410(zti.S(t310Var)) : new r2x(t310Var);
        }
        a(46);
        throw null;
    }

    public static boolean m(vmh vmhVar) {
        if (vmhVar != null) {
            return vmhVar == c || vmhVar == d;
        }
        a(0);
        throw null;
    }
}
