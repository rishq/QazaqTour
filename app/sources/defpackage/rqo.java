package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.common.logger.LogPriority;
import com.mapbox.maps.MapView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rqo {
    public static final List b = CollectionsKt.M0(ServiceLoader.load(x6c.class, x6c.class.getClassLoader()));
    public static final rqo c;
    public static final ug5 d;
    public final wmh a;

    static {
        ug5 ug5Var = new ug5();
        d = ug5Var;
        c = new rqo(ug5Var);
    }

    public rqo(wmh wmhVar) {
        if (wmhVar != null) {
            this.a = wmhVar;
        } else {
            a(5);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case SyslogConstants.LOG_FTP /* 88 */:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        case 32:
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 30:
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        case 32:
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case SyslogConstants.LOG_FTP /* 88 */:
                                        case 89:
                                        case 90:
                                            i2 = 2;
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 82:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 89:
            case 90:
            case 93:
            case SyslogConstants.LOG_NTP /* 96 */:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case MapView.DEFAULT_FPS /* 60 */:
            case 64:
            case 85:
            case SyslogConstants.LOG_AUDIT /* 104 */:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case SyslogConstants.LOG_NEWS /* 56 */:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case SyslogConstants.LOG_CRON /* 72 */:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case LogPriority.NONE /* 99 */:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i == 11 || i == 12) {
            objArr[1] = "filterOverrides";
        } else if (i == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i != 42 && i != 43) {
            switch (i) {
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i) {
                        case 30:
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        case 32:
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i) {
                                        case SyslogConstants.LOG_FTP /* 88 */:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 82:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 89:
            case 90:
            case 93:
            case SyslogConstants.LOG_NTP /* 96 */:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case SyslogConstants.LOG_NEWS /* 56 */:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case MapView.DEFAULT_FPS /* 60 */:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case LogPriority.NONE /* 99 */:
            case 100:
            case 102:
            case 103:
            case SyslogConstants.LOG_AUDIT /* 104 */:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    break;
                default:
                    switch (i) {
                        case 30:
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        case 32:
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i) {
                                        case SyslogConstants.LOG_FTP /* 88 */:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(vmh vmhVar, vmh vmhVar2, vz3 vz3Var) {
        if (vmhVar == null) {
            a(44);
            throw null;
        }
        if (vmhVar2 == null) {
            a(45);
            throw null;
        }
        if (hzg.D(vmhVar) && hzg.D(vmhVar2)) {
            return true;
        }
        return ss4.A(vz3Var, vmhVar.g0(), vmhVar2.g0());
    }

    public static void c(fw3 fw3Var, LinkedHashSet linkedHashSet) {
        if (fw3Var == null) {
            a(17);
            throw null;
        }
        if (fw3Var.b().isReal()) {
            linkedHashSet.add(fw3Var);
        } else {
            if (fw3Var.i().isEmpty()) {
                qfu.h(fw3Var, "No overridden descriptors found for (fake override) ");
                return;
            }
            Iterator it = fw3Var.i().iterator();
            while (it.hasNext()) {
                c((fw3) it.next(), linkedHashSet);
            }
        }
    }

    public static ArrayList d(cw3 cw3Var) {
        e3s e3sVarE = cw3Var.E();
        ArrayList arrayList = new ArrayList();
        if (e3sVarE != null) {
            arrayList.add(((awh) e3sVarE).getType());
        }
        Iterator it = cw3Var.x().iterator();
        while (it.hasNext()) {
            arrayList.add(((lc20) it.next()).getType());
        }
        return arrayList;
    }

    public static void e(Collection collection, x9l x9lVar, iyi iyiVar) {
        i6l i6lVarK;
        if (collection == null) {
            a(83);
            throw null;
        }
        if (x9lVar == null) {
            a(84);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            fw3 fw3Var = (fw3) obj;
            if (!a79.e(fw3Var.getVisibility()) && a79.f(fw3Var, x9lVar)) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        if (!zIsEmpty) {
            collection = arrayList;
        }
        Iterator it = collection.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (!it.hasNext()) {
                if (x9lVar.O() && x9lVar.k() != i6l.ABSTRACT && x9lVar.k() != i6l.SEALED) {
                    z = true;
                }
                if (z2 && !z3) {
                    i6lVarK = i6l.OPEN;
                    if (i6lVarK != null) {
                        break;
                    }
                    a(89);
                    throw null;
                }
                if (!z2 && z3) {
                    i6lVarK = z ? x9lVar.k() : i6l.ABSTRACT;
                    if (i6lVarK != null) {
                        break;
                    }
                    a(90);
                    throw null;
                }
                HashSet<fw3> hashSet = new HashSet();
                for (fw3 fw3Var2 : collection) {
                    if (fw3Var2 == null) {
                        a(15);
                        throw null;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    c(fw3Var2, linkedHashSet);
                    hashSet.addAll(linkedHashSet);
                }
                if (!hashSet.isEmpty()) {
                    z9l z9lVarI = y69.i((eh8) hashSet.iterator().next());
                    z9lVarI.getClass();
                    fbu.u(z9lVarI.q(isg.e));
                }
                d1 d1Var = new d1((byte) 9);
                if (hashSet.size() > 1) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    for (Object obj2 : hashSet) {
                        Iterator it2 = linkedHashSet2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                linkedHashSet2.add(obj2);
                                break;
                            }
                            Pair pair = (Pair) d1Var.invoke(obj2, it2.next());
                            cw3 cw3Var = (cw3) pair.b;
                            cw3 cw3Var2 = (cw3) pair.c;
                            if (!q(cw3Var, cw3Var2)) {
                                if (q(cw3Var2, cw3Var)) {
                                    break;
                                }
                            } else {
                                it2.remove();
                            }
                        }
                    }
                    hashSet = linkedHashSet2;
                }
                i6l i6lVarK2 = x9lVar.k();
                if (i6lVarK2 == null) {
                    a(92);
                    throw null;
                }
                i6l i6lVar = i6l.ABSTRACT;
                for (fw3 fw3Var3 : hashSet) {
                    i6l i6lVarK3 = (z && fw3Var3.k() == i6l.ABSTRACT) ? i6lVarK2 : fw3Var3.k();
                    if (i6lVarK3.compareTo(i6lVar) < 0) {
                        i6lVar = i6lVarK3;
                    }
                }
                if (i6lVar != null) {
                    i6lVarK = i6lVar;
                    break;
                } else {
                    a(93);
                    throw null;
                }
            }
            fw3 fw3Var4 = (fw3) it.next();
            int i = oqo.c[fw3Var4.k().ordinal()];
            if (i == 1) {
                i6lVarK = i6l.FINAL;
                if (i6lVarK != null) {
                    break;
                }
                a(88);
                throw null;
            }
            if (i == 2) {
                qfu.h(fw3Var4, "Member cannot have SEALED modality: ");
                return;
            } else if (i == 3) {
                z2 = true;
            } else if (i == 4) {
                z3 = true;
            }
        }
        fw3 fw3VarN = ((fw3) s(collection, new x79((byte) 2))).n(x9lVar, i6lVarK, zIsEmpty ? a79.h : a79.g, ew3.FAKE_OVERRIDE);
        iyiVar.I(fw3VarN, collection);
        iyiVar.m(fw3VarN);
    }

    public static ArrayList g(Object obj, LinkedList linkedList, Function1 function1, Function1 function2) {
        if (obj == null) {
            a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        cw3 cw3Var = (cw3) function1.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            cw3 cw3Var2 = (cw3) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                pqo pqoVarJ = j(cw3Var, cw3Var2);
                if (pqoVarJ == pqo.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (pqoVarJ == pqo.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static qqo i(cw3 cw3Var, cw3 cw3Var2) {
        boolean z;
        qqo qqoVarD;
        if (cw3Var == null) {
            a(38);
            throw null;
        }
        if (cw3Var2 == null) {
            a(39);
            throw null;
        }
        boolean z2 = cw3Var instanceof q4e;
        if ((z2 && !(cw3Var2 instanceof q4e)) || (((z = cw3Var instanceof ekr)) && !(cw3Var2 instanceof ekr))) {
            return qqo.d("Member kind mismatch");
        }
        if (!z2 && !z) {
            i1f.i(cw3Var, "This type of CallableDescriptor cannot be checked for overridability: ");
            return null;
        }
        if (!cw3Var.getName().equals(cw3Var2.getName())) {
            return qqo.d("Name mismatch");
        }
        if ((cw3Var.E() == null) != (cw3Var2.E() == null)) {
            qqoVarD = qqo.d("Receiver presence mismatch");
        } else {
            qqoVarD = cw3Var.x().size() != cw3Var2.x().size() ? qqo.d("Value parameter number mismatch") : null;
        }
        if (qqoVarD != null) {
            return qqoVarD;
        }
        return null;
    }

    public static pqo j(cw3 cw3Var, cw3 cw3Var2) {
        rqo rqoVar = c;
        pqo pqoVarC = rqoVar.l(cw3Var2, cw3Var, null).c();
        pqo pqoVarC2 = rqoVar.m(cw3Var, cw3Var2, null, false).c();
        pqo pqoVar = pqo.OVERRIDABLE;
        if (pqoVarC == pqoVar && pqoVarC2 == pqoVar) {
            return pqoVar;
        }
        pqo pqoVar2 = pqo.CONFLICT;
        return (pqoVarC == pqoVar2 || pqoVarC2 == pqoVar2) ? pqoVar2 : pqo.INCOMPATIBLE;
    }

    public static boolean k(cw3 cw3Var, cw3 cw3Var2) {
        if (cw3Var == null) {
            a(65);
            throw null;
        }
        if (cw3Var2 == null) {
            a(66);
            throw null;
        }
        vmh returnType = cw3Var.getReturnType();
        vmh returnType2 = cw3Var2.getReturnType();
        if (p(cw3Var, cw3Var2)) {
            vz3 vz3VarF = c.f(cw3Var.getTypeParameters(), cw3Var2.getTypeParameters());
            if (cw3Var instanceof q4e) {
                return o(cw3Var, returnType, cw3Var2, returnType2, vz3VarF);
            }
            if (!(cw3Var instanceof ekr)) {
                k530.i(cw3Var.getClass(), "Unexpected callable: ");
                return false;
            }
            ekr ekrVar = (ekr) cw3Var;
            ekr ekrVar2 = (ekr) cw3Var2;
            rkr setter = ekrVar.getSetter();
            rkr setter2 = ekrVar2.getSetter();
            if ((setter == null || setter2 == null) ? true : p(setter, setter2)) {
                if (ekrVar.C() && ekrVar2.C()) {
                    return ss4.A(vz3VarF, returnType.g0(), returnType2.g0());
                }
                if ((ekrVar.C() || !ekrVar2.C()) && o(cw3Var, returnType, cw3Var2, returnType2, vz3VarF)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean o(cw3 cw3Var, vmh vmhVar, cw3 cw3Var2, vmh vmhVar2, vz3 vz3Var) {
        if (cw3Var == null) {
            a(71);
            throw null;
        }
        if (vmhVar == null) {
            a(72);
            throw null;
        }
        if (cw3Var2 == null) {
            a(73);
            throw null;
        }
        if (vmhVar2 != null) {
            return ss4.d.I(vz3Var, vmhVar.g0(), vmhVar2.g0());
        }
        a(74);
        throw null;
    }

    public static boolean p(cw3 cw3Var, cw3 cw3Var2) {
        Integer numB = a79.b(cw3Var.getVisibility(), cw3Var2.getVisibility());
        return numB == null || numB.intValue() >= 0;
    }

    public static boolean q(cw3 cw3Var, cw3 cw3Var2) {
        gjk gjkVar = gjk.f;
        if (cw3Var == null) {
            a(13);
            throw null;
        }
        if (cw3Var2 == null) {
            a(14);
            throw null;
        }
        if (!cw3Var.equals(cw3Var2) && gjkVar.J0(cw3Var.q0(), cw3Var2.q0(), false)) {
            return true;
        }
        cw3 cw3VarQ0 = cw3Var2.q0();
        int i = w69.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        w69.b(cw3Var.q0(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (gjkVar.J0(cw3VarQ0, (cw3) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static void r(fw3 fw3Var, Function1 function1) {
        zt8 zt8Var;
        zt8 zt8VarG;
        zt8 zt8Var2;
        if (fw3Var == null) {
            a(105);
            throw null;
        }
        for (fw3 fw3Var2 : fw3Var.i()) {
            if (fw3Var2.getVisibility() == a79.g) {
                r(fw3Var2, function1);
            }
        }
        if (fw3Var.getVisibility() != a79.g) {
            return;
        }
        Collection<fw3> collectionI = fw3Var.i();
        if (collectionI == null) {
            a(107);
            throw null;
        }
        if (!collectionI.isEmpty()) {
            Iterator it = collectionI.iterator();
            loop3: while (true) {
                zt8Var = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    zt8 visibility = ((fw3) it.next()).getVisibility();
                    if (zt8Var != null) {
                        Integer numB = a79.b(visibility, zt8Var);
                        if (numB != null) {
                            if (numB.intValue() > 0) {
                            }
                        }
                    }
                    zt8Var = visibility;
                }
            }
            if (zt8Var == null) {
                zt8VarG = null;
                break;
            }
            Iterator it2 = collectionI.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    zt8VarG = zt8Var;
                    break;
                }
                Integer numB2 = a79.b(zt8Var, ((fw3) it2.next()).getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    zt8VarG = null;
                    break;
                }
            }
        } else {
            zt8VarG = a79.l;
        }
        if (zt8VarG == null) {
            zt8VarG = null;
            break;
        }
        if (fw3Var.b() == ew3.FAKE_OVERRIDE) {
            for (fw3 fw3Var3 : collectionI) {
                if (fw3Var3.k() != i6l.ABSTRACT && !fw3Var3.getVisibility().equals(zt8VarG)) {
                    zt8VarG = null;
                    break;
                }
            }
        } else {
            zt8VarG = a79.g(zt8VarG.a.c());
        }
        if (zt8VarG == null) {
            if (function1 != null) {
                function1.invoke(fw3Var);
            }
            zt8Var2 = a79.e;
        } else {
            zt8Var2 = zt8VarG;
        }
        if (fw3Var instanceof fkr) {
            fkr fkrVar = (fkr) fw3Var;
            if (zt8Var2 == null) {
                fkr.g0(20);
                throw null;
            }
            fkrVar.l = zt8Var2;
            Iterator it3 = ((ekr) fw3Var).m().iterator();
            while (it3.hasNext()) {
                r((akr) it3.next(), zt8VarG == null ? null : function1);
            }
            return;
        }
        if (fw3Var instanceof s4e) {
            s4e s4eVar = (s4e) fw3Var;
            if (zt8Var2 != null) {
                s4eVar.n = zt8Var2;
                return;
            } else {
                s4e.g0(10);
                throw null;
            }
        }
        akr akrVar = (akr) fw3Var;
        akrVar.v0(zt8Var2);
        if (zt8Var2 != akrVar.r0().getVisibility()) {
            akrVar.u0();
        }
    }

    public static Object s(Collection collection, Function1 function1) {
        Object next;
        vmh returnType;
        if (collection.size() == 1) {
            Object objT = CollectionsKt.T(collection);
            if (objT != null) {
                return objT;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(function1.invoke(it.next()));
        }
        Object objT2 = CollectionsKt.T(collection);
        cw3 cw3Var = (cw3) function1.invoke(objT2);
        for (Object obj : collection) {
            cw3 cw3Var2 = (cw3) function1.invoke(obj);
            if (cw3Var2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(obj);
                    break;
                }
            } while (k(cw3Var2, (cw3) it2.next()));
            if (k(cw3Var2, cw3Var) && !k(cw3Var, cw3Var2)) {
                objT2 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objT2 != null) {
                return objT2;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object objT3 = CollectionsKt.T(arrayList);
            if (objT3 != null) {
                return objT3;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            returnType = ((cw3) function1.invoke(next)).getReturnType();
            returnType.getClass();
        } while (returnType.g0() instanceof zad);
        if (next != null) {
            return next;
        }
        Object objT4 = CollectionsKt.T(arrayList);
        if (objT4 != null) {
            return objT4;
        }
        a(82);
        throw null;
    }

    public final vz3 f(List list, List list2) {
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        wmh wmhVar = this.a;
        if (zIsEmpty) {
            return new unm((HashMap) null, wmhVar).M0();
        }
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            map.put(((t310) list.get(i)).f(), ((t310) list2.get(i)).f());
        }
        return new unm(map, wmhVar).M0();
    }

    public final void h(ckl cklVar, Collection collection, Collection collection2, x9l x9lVar, iyi iyiVar) {
        if (cklVar == null) {
            a(50);
            throw null;
        }
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (x9lVar == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            fw3 fw3Var = (fw3) it.next();
            if (fw3Var == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            cnw cnwVarF = cnw.f();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                fw3 fw3Var2 = (fw3) it2.next();
                pqo pqoVarC = l(fw3Var2, fw3Var, x9lVar).c();
                boolean z = !a79.e(fw3Var2.getVisibility()) && a79.f(fw3Var2, fw3Var);
                int i = oqo.b[pqoVarC.ordinal()];
                if (i == 1) {
                    if (z) {
                        cnwVarF.add(fw3Var2);
                    }
                    arrayList.add(fw3Var2);
                } else if (i == 2) {
                    if (z) {
                        iyiVar.D(fw3Var2, fw3Var);
                    }
                    arrayList.add(fw3Var2);
                }
            }
            iyiVar.I(fw3Var, cnwVarF);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            c1 c1Var = new c1(((fw3) linkedHashSet.iterator().next()).h(), (byte) 25);
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (!((Boolean) c1Var.invoke(it3.next())).booleanValue()) {
                        LinkedList linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            fw3 fw3VarJ = wgj.J(linkedList);
                            e(g(fw3VarJ, linkedList, new x79((byte) 3), new z5(iyiVar, fw3VarJ, (byte) 22)), x9lVar, iyiVar);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((fw3) it4.next()), x9lVar, iyiVar);
        }
    }

    public final qqo l(cw3 cw3Var, cw3 cw3Var2, x9l x9lVar) {
        if (cw3Var == null) {
            a(19);
            throw null;
        }
        if (cw3Var2 != null) {
            return m(cw3Var, cw3Var2, x9lVar, false);
        }
        a(20);
        throw null;
    }

    public final qqo m(cw3 cw3Var, cw3 cw3Var2, x9l x9lVar, boolean z) {
        if (cw3Var == null) {
            a(22);
            throw null;
        }
        if (cw3Var2 == null) {
            a(23);
            throw null;
        }
        qqo qqoVarN = n(cw3Var, cw3Var2, z);
        boolean z2 = qqoVarN.c() == pqo.OVERRIDABLE;
        List<x6c> list = b;
        for (x6c x6cVar : list) {
            if (x6cVar.a() != v6c.CONFLICTS_ONLY && (!z2 || x6cVar.a() != v6c.SUCCESS_ONLY)) {
                int i = oqo.a[x6cVar.b(cw3Var, cw3Var2, x9lVar).ordinal()];
                if (i == 1) {
                    z2 = true;
                } else if (i == 2) {
                    return qqo.d("External condition");
                }
            }
        }
        if (!z2) {
            return qqoVarN;
        }
        for (x6c x6cVar2 : list) {
            if (x6cVar2.a() == v6c.CONFLICTS_ONLY) {
                int i2 = oqo.a[x6cVar2.b(cw3Var, cw3Var2, x9lVar).ordinal()];
                if (i2 == 1) {
                    b31.h("Contract violation in ", x6cVar2.getClass().getName(), " condition. It's not supposed to end with success");
                    return null;
                }
                if (i2 == 2) {
                    return qqo.d("External condition");
                }
            }
        }
        qqo qqoVarE = qqo.e();
        if (qqoVarE != null) {
            return qqoVarE;
        }
        a(27);
        throw null;
    }

    public final qqo n(cw3 cw3Var, cw3 cw3Var2, boolean z) {
        if (cw3Var == null) {
            a(28);
            throw null;
        }
        if (cw3Var2 == null) {
            a(29);
            throw null;
        }
        qqo qqoVarI = i(cw3Var, cw3Var2);
        if (qqoVarI != null) {
            return qqoVarI;
        }
        ArrayList arrayListD = d(cw3Var);
        ArrayList arrayListD2 = d(cw3Var2);
        List typeParameters = cw3Var.getTypeParameters();
        List typeParameters2 = cw3Var2.getTypeParameters();
        int i = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i < arrayListD.size()) {
                if (!xmh.a.a((vmh) arrayListD.get(i), (vmh) arrayListD2.get(i))) {
                    return qqo.d("Type parameter number mismatch");
                }
                i++;
            }
            return qqo.b("Type parameter number mismatch");
        }
        vz3 vz3VarF = f(typeParameters, typeParameters2);
        for (int i2 = 0; i2 < typeParameters.size(); i2++) {
            t310 t310Var = (t310) typeParameters.get(i2);
            t310 t310Var2 = (t310) typeParameters2.get(i2);
            if (t310Var == null) {
                a(47);
                throw null;
            }
            if (t310Var2 == null) {
                a(48);
                throw null;
            }
            List<vmh> upperBounds = t310Var.getUpperBounds();
            ArrayList arrayList = new ArrayList(t310Var2.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (vmh vmhVar : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!b(vmhVar, (vmh) listIterator.next(), vz3VarF));
                    listIterator.remove();
                }
            }
            return qqo.d("Type parameter bounds mismatch");
        }
        while (i < arrayListD.size()) {
            if (!b((vmh) arrayListD.get(i), (vmh) arrayListD2.get(i), vz3VarF)) {
                return qqo.d("Value parameter type mismatch");
            }
            i++;
        }
        if ((cw3Var instanceof q4e) && (cw3Var2 instanceof q4e) && ((q4e) cw3Var).isSuspend() != ((q4e) cw3Var2).isSuspend()) {
            return qqo.b("Incompatible suspendability");
        }
        if (z) {
            vmh returnType = cw3Var.getReturnType();
            vmh returnType2 = cw3Var2.getReturnType();
            if (returnType != null && returnType2 != null && ((!hzg.D(returnType2) || !hzg.D(returnType)) && !ss4.d.I(vz3VarF, returnType2.g0(), returnType.g0()))) {
                return qqo.b("Return type mismatch");
            }
        }
        qqo qqoVarE = qqo.e();
        if (qqoVarE != null) {
            return qqoVarE;
        }
        a(37);
        throw null;
    }
}
