package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.mapbox.common.logger.LogPriority;
import com.mapbox.maps.MapView;
import io.ktor.http.LinkHeader;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class zkh {
    public static final ckl e = ckl.g("<built-ins module>");
    public aal a;
    public final bcj b;
    public final ybj c;
    public final fcj d;

    public zkh(fcj fcjVar) {
        this.d = fcjVar;
        this.b = new bcj(fcjVar, new d6b(this, (byte) 1));
        this.c = fcjVar.b(new j1(this, (byte) 5));
    }

    public static boolean A(eh8 eh8Var) {
        if (eh8Var != null) {
            return w69.i(eh8Var, yo3.class, false) != null;
        }
        a(9);
        throw null;
    }

    public static boolean B(vmh vmhVar, fvd fvdVar) {
        if (vmhVar == null) {
            a(97);
            throw null;
        }
        if (fvdVar != null) {
            return J(vmhVar.c0(), fvdVar);
        }
        a(98);
        throw null;
    }

    public static boolean C(vmh vmhVar, fvd fvdVar) {
        if (fvdVar != null) {
            return B(vmhVar, fvdVar) && !vmhVar.d0();
        }
        a(135);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean D(hh8 hh8Var) {
        if (hh8Var.q0().getAnnotations().u0(j2x.m)) {
            return true;
        }
        if (!(hh8Var instanceof ekr)) {
            return false;
        }
        ekr ekrVar = (ekr) hh8Var;
        boolean zC = ekrVar.C();
        hkr getter = ekrVar.getGetter();
        rkr setter = ekrVar.getSetter();
        if (getter == null || !D(getter)) {
            return false;
        }
        if (zC) {
            return setter != null && D(setter);
        }
        return true;
    }

    public static boolean E(vmh vmhVar, fvd fvdVar) {
        if (vmhVar == null) {
            a(105);
            throw null;
        }
        if (fvdVar != null) {
            return !vmhVar.d0() && B(vmhVar, fvdVar);
        }
        a(106);
        throw null;
    }

    public static boolean F(vmh vmhVar) {
        if (vmhVar != null) {
            return B(vmhVar, j2x.b) && !t410.e(vmhVar);
        }
        a(SyslogConstants.LOG_LOCAL1);
        throw null;
    }

    public static boolean G(vmh vmhVar) {
        do4 do4VarC = vmhVar.c0().C();
        return (do4VarC == null || s(do4VarC) == null) ? false : true;
    }

    public static boolean H(vmh vmhVar) {
        if (vmhVar == null) {
            a(94);
            throw null;
        }
        if (vmhVar.d0()) {
            return false;
        }
        do4 do4VarC = vmhVar.c0().C();
        return (do4VarC instanceof x9l) && u((x9l) do4VarC) != null;
    }

    public static boolean I(vmh vmhVar) {
        return E(vmhVar, j2x.f);
    }

    public static boolean J(y210 y210Var, fvd fvdVar) {
        if (y210Var == null) {
            a(101);
            throw null;
        }
        if (fvdVar != null) {
            do4 do4VarC = y210Var.C();
            return (do4VarC instanceof x9l) && b((x9l) do4VarC, fvdVar);
        }
        a(102);
        throw null;
    }

    public static boolean K(eh8 eh8Var) {
        while (eh8Var != null) {
            if (eh8Var instanceof nro) {
                evd evdVar = ((oro) ((nro) eh8Var)).g;
                ckl cklVar = k2x.j;
                evdVar.getClass();
                cklVar.getClass();
                return evdVar.a.h(cklVar);
            }
            eh8Var = eh8Var.h();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 55:
                                        case SyslogConstants.LOG_NEWS /* 56 */:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case MapView.DEFAULT_FPS /* 60 */:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        case 30:
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        case 32:
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        case 40:
                        case 41:
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        case ct10.UUID_FIELD_NUMBER /* 43 */:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        case 30:
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        case 32:
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        case 40:
                        case 41:
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        case ct10.UUID_FIELD_NUMBER /* 43 */:
                        case 44:
                        case 45:
                        case 46:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                        case SyslogConstants.LOG_NEWS /* 56 */:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case MapView.DEFAULT_FPS /* 60 */:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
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
            case SyslogConstants.LOG_CRON /* 72 */:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case MapView.DEFAULT_FPS /* 60 */:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case SyslogConstants.LOG_NTP /* 96 */:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case SyslogConstants.LOG_AUDIT /* 104 */:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case LogPriority.NONE /* 99 */:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case SyslogConstants.LOG_CLOCK /* 120 */:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case ModuleDescriptor.MODULE_VERSION /* 127 */:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case SyslogConstants.LOG_LOCAL1 /* 136 */:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case SyslogConstants.LOG_LOCAL2 /* 144 */:
            case 145:
            case 148:
            case 150:
            case 151:
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
            case 153:
            case 154:
            case 155:
            case 156:
            case 161:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case SyslogConstants.LOG_ALERT /* 112 */:
                objArr[0] = "classDescriptor";
                break;
            case SyslogConstants.LOG_LOCAL4 /* 160 */:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i == 81 || i == 84) {
            objArr[1] = "getArrayType";
        } else if (i == 86) {
            objArr[1] = "getEnumType";
        } else if (i != 87) {
            switch (i) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case 4:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case 5:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case 6:
                    objArr[1] = "getStorageManager";
                    break;
                case 7:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case 23:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            objArr[1] = "getKProperty0";
                            break;
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            objArr[1] = "getKProperty1";
                            break;
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            objArr[1] = "getKProperty2";
                            break;
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                            objArr[1] = "getMutableIterable";
                            break;
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            objArr[1] = "getMutableIterator";
                            break;
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                            objArr[1] = "getCollection";
                            break;
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                            objArr[1] = "getMutableCollection";
                            break;
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            objArr[1] = "getList";
                            break;
                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                            objArr[1] = "getMutableList";
                            break;
                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                            objArr[1] = "getSet";
                            break;
                        case 40:
                            objArr[1] = "getMutableSet";
                            break;
                        case 41:
                            objArr[1] = "getMap";
                            break;
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                            objArr[1] = "getMutableMap";
                            break;
                        case ct10.UUID_FIELD_NUMBER /* 43 */:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case 50:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case SyslogConstants.LOG_NEWS /* 56 */:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case MapView.DEFAULT_FPS /* 60 */:
                                            objArr[1] = "getLongType";
                                            break;
                                        case 61:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case 63:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case MapView.DEFAULT_FPS /* 60 */:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case SyslogConstants.LOG_CRON /* 72 */:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case SyslogConstants.LOG_FTP /* 88 */:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case SyslogConstants.LOG_NTP /* 96 */:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case LogPriority.NONE /* 99 */:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case SyslogConstants.LOG_AUDIT /* 104 */:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case SyslogConstants.LOG_ALERT /* 112 */:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case SyslogConstants.LOG_CLOCK /* 120 */:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case ModuleDescriptor.MODULE_VERSION /* 127 */:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case SyslogConstants.LOG_LOCAL1 /* 136 */:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case SyslogConstants.LOG_LOCAL2 /* 144 */:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case SyslogConstants.LOG_LOCAL4 /* 160 */:
                objArr[2] = "isDeprecated";
                break;
            case 161:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        case 30:
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        case 32:
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        case 40:
                        case 41:
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        case ct10.UUID_FIELD_NUMBER /* 43 */:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i) {
                                        case 55:
                                        case SyslogConstants.LOG_NEWS /* 56 */:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case MapView.DEFAULT_FPS /* 60 */:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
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

    public static boolean b(x9l x9lVar, fvd fvdVar) {
        if (x9lVar == null) {
            a(103);
            throw null;
        }
        if (fvdVar != null) {
            return x9lVar.getName().equals(fvdVar.g()) && fvdVar.equals(w69.f(x9lVar));
        }
        a(SyslogConstants.LOG_AUDIT);
        throw null;
    }

    public static l5r s(do4 do4Var) {
        if (j2x.e0.contains(do4Var.getName())) {
            return (l5r) j2x.g0.get(w69.f(do4Var));
        }
        return null;
    }

    public static l5r u(x9l x9lVar) {
        if (j2x.d0.contains(x9lVar.getName())) {
            return (l5r) j2x.f0.get(w69.f(x9lVar));
        }
        return null;
    }

    public static boolean y(vmh vmhVar) {
        if (vmhVar != null) {
            return B(vmhVar, j2x.a);
        }
        a(139);
        throw null;
    }

    public static boolean z(vmh vmhVar) {
        if (vmhVar != null) {
            return B(vmhVar, j2x.g);
        }
        a(88);
        throw null;
    }

    public final void c(boolean z) {
        ckl cklVar = e;
        cklVar.getClass();
        fcj fcjVar = this.d;
        aal aalVar = new aal(cklVar, fcjVar, this, 48);
        this.a = aalVar;
        wo3.a.getClass();
        aalVar.j = ((xo3) vo3.a()).a(fcjVar, this.a, m(), q(), d());
        aal aalVar2 = this.a;
        aalVar2.getClass();
        List listX = w52.X(new aal[]{aalVar2});
        listX.getClass();
        jaa jaaVar = jaa.b;
        jaaVar.getClass();
        aalVar2.i = new c9j(listX, jaaVar, y9a.b, jaaVar);
    }

    public su d() {
        return w2l.d;
    }

    public final vcw e() {
        vcw vcwVarH = k("Any").H();
        if (vcwVarH != null) {
            return vcwVarH;
        }
        a(51);
        throw null;
    }

    public final vmh f(vmh vmhVar) {
        if (vmhVar == null) {
            a(68);
            throw null;
        }
        vmh vmhVarG = g(vmhVar);
        if (vmhVarG != null) {
            return vmhVarG;
        }
        qfu.h(vmhVar, "not array: ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final vmh g(vmh vmhVar) {
        jn4 jn4VarF;
        jn4 jn4VarA;
        x9l x9lVarT;
        vcw vcwVarH;
        if (vmhVar == null) {
            a(70);
            throw null;
        }
        if (!z(vmhVar)) {
            od10 od10VarH = t410.h(vmhVar, false);
            vmh vmhVar2 = (vmh) ((ykh) this.b.invoke()).b.get(od10VarH);
            if (vmhVar2 != null) {
                return vmhVar2;
            }
            int i = w69.a;
            do4 do4VarC = od10VarH.c0().C();
            z9l z9lVarD = do4VarC == null ? null : w69.d(do4VarC);
            if (z9lVarD != null) {
                do4 do4VarC2 = od10VarH.c0().C();
                if (do4VarC2 == null) {
                    vcwVarH = null;
                } else {
                    Set set = kd10.a;
                    if (!kd10.b(do4VarC2.getName()) || (jn4VarF = y69.f(do4VarC2)) == null || (jn4VarA = kd10.a(jn4VarF)) == null || (x9lVarT = vbh.t(z9lVarD, jn4VarA)) == null) {
                        vcwVarH = null;
                    } else {
                        vcwVarH = x9lVarT.H();
                    }
                }
                if (vcwVarH != null) {
                    return vcwVarH;
                }
            }
        } else if (vmhVar.R().size() == 1) {
            return ((c410) vmhVar.R().get(0)).b();
        }
        return null;
    }

    public final vcw h(vmh vmhVar, sc20 sc20Var) {
        if (sc20Var == null) {
            a(82);
            throw null;
        }
        if (vmhVar != null) {
            return i(sc20Var, vmhVar, ofj.d);
        }
        a(83);
        throw null;
    }

    public final vcw i(sc20 sc20Var, vmh vmhVar, zg1 zg1Var) {
        if (sc20Var == null) {
            a(78);
            throw null;
        }
        if (vmhVar != null) {
            return isg.Y(q2j.Y(zg1Var), k("Array"), Collections.singletonList(new d410(vmhVar, sc20Var)));
        }
        a(79);
        throw null;
    }

    public final x9l j(evd evdVar) {
        if (evdVar == null) {
            a(12);
            throw null;
        }
        x9l x9lVarI = coj.I(l(), evdVar, y3n.FROM_BUILTINS);
        if (x9lVarI != null) {
            return x9lVarI;
        }
        a(13);
        throw null;
    }

    public final x9l k(String str) {
        if (str != null) {
            return (x9l) this.c.invoke(ckl.e(str));
        }
        a(14);
        throw null;
    }

    public final aal l() {
        this.a.getClass();
        aal aalVar = this.a;
        if (aalVar != null) {
            return aalVar;
        }
        a(7);
        throw null;
    }

    public Iterable m() {
        List listSingletonList = Collections.singletonList(new ro3(this.d, l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    public final vcw n() {
        vcw vcwVarP = p();
        if (vcwVarP != null) {
            return vcwVarP;
        }
        a(53);
        throw null;
    }

    public final vcw o() {
        vcw vcwVarH = k("Nothing").H();
        if (vcwVarH != null) {
            return vcwVarH;
        }
        a(49);
        throw null;
    }

    public final vcw p() {
        vcw vcwVarK0 = e().h0(true);
        if (vcwVarK0 != null) {
            return vcwVarK0;
        }
        a(52);
        throw null;
    }

    public bfq q() {
        return chg.q;
    }

    public final vcw r(l5r l5rVar) {
        if (l5rVar == null) {
            a(73);
            throw null;
        }
        vcw vcwVar = (vcw) ((ykh) this.b.invoke()).a.get(l5rVar);
        if (vcwVar != null) {
            return vcwVar;
        }
        a(74);
        throw null;
    }

    public final vcw t(l5r l5rVar) {
        if (l5rVar == null) {
            a(54);
            throw null;
        }
        vcw vcwVarH = k(l5rVar.getTypeName().b()).H();
        if (vcwVarH != null) {
            return vcwVarH;
        }
        a(55);
        throw null;
    }

    public final vcw v() {
        vcw vcwVarH = k("String").H();
        if (vcwVarH != null) {
            return vcwVarH;
        }
        a(66);
        throw null;
    }

    public final x9l w(int i) {
        x9l x9lVarJ = j(k2x.f.a(ckl.e(z4e.d.b + i)));
        if (x9lVarJ != null) {
            return x9lVarJ;
        }
        a(18);
        throw null;
    }

    public final vcw x() {
        vcw vcwVarH = k("Unit").H();
        if (vcwVarH != null) {
            return vcwVarH;
        }
        a(65);
        throw null;
    }
}
