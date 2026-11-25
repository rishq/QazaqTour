package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapView;
import io.ktor.http.LinkHeader;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w69 {
    public static final /* synthetic */ int a = 0;

    static {
        new evd("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 93:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 93:
            case 95:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case 57:
            case 58:
            case MapView.DEFAULT_FPS /* 60 */:
            case 63:
            case 81:
            case 94:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 93:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[0] = "declarationDescriptor";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[0] = "subClass";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 66:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                objArr[0] = "other";
                break;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                objArr[0] = "classKind";
                break;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            case 41:
            case 44:
            case 48:
            case 54:
            case 67:
            case 68:
            case 69:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case SyslogConstants.LOG_NEWS /* 56 */:
                objArr[0] = "location";
                break;
            case 65:
                objArr[0] = "variable";
                break;
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                objArr[0] = "f";
                break;
            case SyslogConstants.LOG_CRON /* 72 */:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = "result";
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case 91:
                objArr[0] = Action.SCOPE_ATTRIBUTE;
                break;
            case 87:
            case 90:
            case 92:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 59:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 61:
            case 62:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case 83:
                objArr[1] = "getContainingSourceFile";
                break;
            case 85:
                objArr[1] = "getAllDescriptors";
                break;
            case SyslogConstants.LOG_FTP /* 88 */:
                objArr[1] = "getFunctionByName";
                break;
            case 93:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 93:
            case 95:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[2] = "isAncestor";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[2] = "isDirectSubclass";
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[2] = "isSubtypeOfClass";
                break;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                objArr[2] = "isAnonymousObject";
                break;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                objArr[2] = "isAnonymousFunction";
                break;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                objArr[2] = "isEnumEntry";
                break;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                objArr[2] = "isKindOf";
                break;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                objArr[2] = "hasAbstractMembers";
                break;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case SyslogConstants.LOG_NEWS /* 56 */:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case MapView.DEFAULT_FPS /* 60 */:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 63:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 65:
            case 66:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 67:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 69:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case 90:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 91:
            case 92:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 93:
            case 95:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(cw3 cw3Var, LinkedHashSet linkedHashSet) {
        if (cw3Var == null) {
            a(72);
            throw null;
        }
        if (linkedHashSet.contains(cw3Var)) {
            return;
        }
        Iterator it = cw3Var.q0().i().iterator();
        while (it.hasNext()) {
            cw3 cw3VarA = ((cw3) it.next()).q0();
            b(cw3VarA, linkedHashSet);
            linkedHashSet.add(cw3VarA);
        }
    }

    public static z9l c(eh8 eh8Var) {
        if (eh8Var == null) {
            a(21);
            throw null;
        }
        z9l z9lVarD = d(eh8Var);
        if (z9lVarD != null) {
            return z9lVarD;
        }
        a(22);
        throw null;
    }

    public static z9l d(eh8 eh8Var) {
        if (eh8Var == null) {
            a(23);
            throw null;
        }
        while (eh8Var != null) {
            if (eh8Var instanceof z9l) {
                return (z9l) eh8Var;
            }
            if (eh8Var instanceof l1i) {
                return ((l1i) eh8Var).e;
            }
            eh8Var = eh8Var.h();
        }
        return null;
    }

    public static e3o e(eh8 eh8Var) {
        e3o e3oVar = e3o.s;
        if (eh8Var instanceof rkr) {
            eh8Var = ((rkr) eh8Var).r0();
        }
        if (eh8Var instanceof gh8) {
            ((gh8) eh8Var).c().getClass();
        }
        return e3oVar;
    }

    public static fvd f(eh8 eh8Var) {
        if (eh8Var != null) {
            evd evdVarG = g(eh8Var);
            return evdVarG != null ? evdVarG.a : h(eh8Var);
        }
        a(2);
        throw null;
    }

    public static evd g(eh8 eh8Var) {
        if (eh8Var == null) {
            a(5);
            throw null;
        }
        if ((eh8Var instanceof z9l) || oua.f(eh8Var)) {
            return evd.c;
        }
        if (eh8Var instanceof l1i) {
            return ((l1i) eh8Var).f;
        }
        if (eh8Var instanceof nro) {
            return ((oro) ((nro) eh8Var)).g;
        }
        return null;
    }

    public static fvd h(eh8 eh8Var) {
        if (eh8Var != null) {
            return f(eh8Var.h()).a(eh8Var.getName());
        }
        a(6);
        throw null;
    }

    public static eh8 i(eh8 eh8Var, Class cls, boolean z) {
        if (eh8Var == null) {
            return null;
        }
        if (z) {
            eh8Var = eh8Var.h();
        }
        while (eh8Var != null) {
            if (cls.isInstance(eh8Var)) {
                return eh8Var;
            }
            eh8Var = eh8Var.h();
        }
        return null;
    }

    public static x9l j(x9l x9lVar) {
        if (x9lVar == null) {
            a(44);
            throw null;
        }
        for (vmh vmhVar : x9lVar.f().c()) {
            if (vmhVar == null) {
                a(45);
                throw null;
            }
            y210 y210VarC0 = vmhVar.c0();
            if (y210VarC0 == null) {
                a(46);
                throw null;
            }
            x9l x9lVar2 = (x9l) y210VarC0.C();
            if (x9lVar2 == null) {
                a(47);
                throw null;
            }
            if (x9lVar2.L() != ln4.INTERFACE) {
                return x9lVar2;
            }
        }
        return null;
    }

    public static boolean k(eh8 eh8Var) {
        return m(eh8Var, ln4.CLASS) && eh8Var.getName().equals(vww.a);
    }

    public static boolean l(eh8 eh8Var) {
        return m(eh8Var, ln4.OBJECT) && ((x9l) eh8Var).l0();
    }

    public static boolean m(eh8 eh8Var, ln4 ln4Var) {
        if (ln4Var != null) {
            return (eh8Var instanceof x9l) && ((x9l) eh8Var).L() == ln4Var;
        }
        a(37);
        throw null;
    }

    public static boolean n(eh8 eh8Var) {
        if (eh8Var == null) {
            a(1);
            throw null;
        }
        while (eh8Var != null) {
            if (k(eh8Var) || ((eh8Var instanceof jh8) && ((jh8) eh8Var).getVisibility() == a79.f)) {
                return true;
            }
            eh8Var = eh8Var.h();
        }
        return false;
    }

    public static boolean o(eh8 eh8Var) {
        return (m(eh8Var, ln4.CLASS) || m(eh8Var, ln4.INTERFACE)) && ((x9l) eh8Var).k() == i6l.SEALED;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static boolean p(vmh vmhVar, eh8 eh8Var) {
        boolean z;
        if (vmhVar == null) {
            a(32);
            throw null;
        }
        if (eh8Var == null) {
            a(33);
            throw null;
        }
        if (vmhVar == null) {
            a(30);
            throw null;
        }
        if (eh8Var == null) {
            a(31);
            throw null;
        }
        do4 do4VarC = vmhVar.c0().C();
        if (do4VarC != null) {
            eh8 eh8VarA = do4VarC.q0();
            if ((eh8VarA instanceof do4) && (eh8Var instanceof do4) && ((do4) eh8Var).f().equals(((do4) eh8VarA).f())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            Iterator it = vmhVar.c0().c().iterator();
            while (it.hasNext()) {
                if (p((vmh) it.next(), eh8Var)) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean q(eh8 eh8Var) {
        return eh8Var != null && (eh8Var.h() instanceof nro);
    }

    public static fw3 r(fw3 fw3Var) {
        if (fw3Var == null) {
            a(58);
            throw null;
        }
        while (fw3Var.b() == ew3.FAKE_OVERRIDE) {
            Collection collectionI = fw3Var.i();
            if (collectionI.isEmpty()) {
                qfu.h(fw3Var, "Fake override should have at least one overridden descriptor: ");
                return null;
            }
            fw3Var = (fw3) collectionI.iterator().next();
        }
        return fw3Var;
    }
}
