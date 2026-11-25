package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m410 {
    public static final m410 b = new m410(i410.a);
    public final i410 a;

    public m410(i410 i410Var) {
        this.a = i410Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                case 30:
                                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    i2 = 2;
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            i2 = 2;
                            break;
                        default:
                            switch (i) {
                                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                case 30:
                                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                case 32:
                                    i2 = 2;
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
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
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = CoreConstants.CONTEXT_SCOPE_VALUE;
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = LinkHeader.Parameters.Type;
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[0] = "originalProjection";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                objArr[0] = "originalType";
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[0] = "substituted";
                break;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[0] = "annotations";
                break;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                objArr[0] = "typeParameterVariance";
                break;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[0] = "projectionKind";
                break;
        }
        if (i == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i == 8) {
            objArr[1] = "getSubstitution";
        } else if (i == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i != 37) {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i) {
                                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                case 30:
                                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 8 && i != 34 && i != 37) {
            switch (i) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            break;
                        default:
                            switch (i) {
                                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                case 30:
                                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                case 32:
                                    break;
                                default:
                                    switch (i) {
                                        case 40:
                                        case 41:
                                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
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

    public static sc20 b(sc20 sc20Var, sc20 sc20Var2) {
        if (sc20Var == null) {
            a(38);
            throw null;
        }
        if (sc20Var2 == null) {
            a(39);
            throw null;
        }
        sc20 sc20Var3 = sc20.INVARIANT;
        if (sc20Var == sc20Var3) {
            if (sc20Var2 != null) {
                return sc20Var2;
            }
            a(40);
            throw null;
        }
        if (sc20Var2 == sc20Var3) {
            if (sc20Var != null) {
                return sc20Var;
            }
            a(41);
            throw null;
        }
        if (sc20Var == sc20Var2) {
            if (sc20Var2 != null) {
                return sc20Var2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + sc20Var + "' and projection kind '" + sc20Var2 + "' cannot be combined");
    }

    public static l410 c(sc20 sc20Var, sc20 sc20Var2) {
        sc20 sc20Var3 = sc20.IN_VARIANCE;
        if (sc20Var == sc20Var3 && sc20Var2 == sc20.OUT_VARIANCE) {
            return l410.OUT_IN_IN_POSITION;
        }
        return (sc20Var == sc20.OUT_VARIANCE && sc20Var2 == sc20Var3) ? l410.IN_IN_OUT_POSITION : l410.NO_CONFLICT;
    }

    public static m410 d(vmh vmhVar) {
        if (vmhVar == null) {
            a(6);
            throw null;
        }
        return new m410(a310.b.b(vmhVar.c0(), vmhVar.R()));
    }

    public static m410 e(i410 i410Var, i410 i410Var2) {
        if (i410Var == null) {
            a(3);
            throw null;
        }
        if (i410Var2 != null) {
            return new m410(hh9.g(i410Var, i410Var2));
        }
        a(4);
        throw null;
    }

    public static String g(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (sao.Q(th)) {
                throw th;
            }
            return yjx.i("[Exception while computing toString(): ", "]", th);
        }
    }

    public final vmh f(vmh vmhVar, sc20 sc20Var) {
        if (vmhVar == null) {
            a(9);
            throw null;
        }
        if (sc20Var == null) {
            a(10);
            throw null;
        }
        if (this.a.e()) {
            return vmhVar;
        }
        try {
            vmh vmhVarB = i(new d410(vmhVar, sc20Var), null, 0).b();
            if (vmhVarB != null) {
                return vmhVarB;
            }
            a(12);
            throw null;
        } catch (k410 e) {
            return oua.c(mua.UNABLE_TO_SUBSTITUTE_TYPE, e.getMessage());
        }
    }

    public final vmh h(vmh vmhVar, sc20 sc20Var) {
        if (vmhVar == null) {
            a(14);
            throw null;
        }
        if (sc20Var == null) {
            a(15);
            throw null;
        }
        i410 i410Var = this.a;
        c410 d410Var = new d410(i410Var.f(vmhVar, sc20Var), sc20Var);
        if (!i410Var.e()) {
            try {
                d410Var = i(d410Var, null, 0);
            } catch (k410 unused) {
                d410Var = null;
            }
        }
        if (i410Var.a() || i410Var.b()) {
            d410Var = mwr.A(d410Var, i410Var.b());
        }
        if (d410Var == null) {
            return null;
        }
        return d410Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0228  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final c410 i(c410 c410Var, t310 t310Var, int i) throws k410 {
        m410 m410Var;
        vmh vmhVarH = null;
        if (c410Var == null) {
            a(18);
            throw null;
        }
        i410 i410Var = this.a;
        if (i > 100) {
            bwm.u("Recursion too deep. Most likely infinite loop while substituting ", g(c410Var), "; substitution: ", g(i410Var));
            return null;
        }
        if (!c410Var.c()) {
            vmh vmhVarB = c410Var.b();
            if (vmhVarB instanceof w410) {
                w410 w410Var = (w410) vmhVarB;
                od10 origin = w410Var.getOrigin();
                vmh vmhVarD = w410Var.D();
                c410 c410VarI = i(new d410(origin, c410Var.a()), t310Var, i + 1);
                return c410VarI.c() ? c410VarI : new d410(c8j.r0(c410VarI.b().g0(), h(vmhVarD, c410Var.a())), c410VarI.a());
            }
            mwr.K(vmhVarB);
            if (!(vmhVarB.g0() instanceof rzr)) {
                c410 c410VarD = i410Var.d(vmhVarB);
                if (c410VarD == null) {
                    c410VarD = null;
                } else if (vmhVarB.getAnnotations().u0(j2x.y)) {
                    y210 y210VarC0 = c410VarD.b().c0();
                    if (y210VarC0 instanceof s0n) {
                        c410 c410VarN = ((s0n) y210VarC0).n();
                        sc20 sc20VarA = c410VarN.a();
                        l410 l410VarC = c(c410Var.a(), sc20VarA);
                        l410 l410Var = l410.OUT_IN_IN_POSITION;
                        if (l410VarC == l410Var) {
                            c410VarD = new d410(c410VarN.b());
                        } else if (t310Var != null && c(t310Var.s(), sc20VarA) == l410Var) {
                            c410VarD = new d410(c410VarN.b());
                        }
                    }
                }
                sc20 sc20VarA2 = c410Var.a();
                if (c410VarD == null && (vmhVarB.g0() instanceof zad) && !r2j.K(vmhVarB)) {
                    zad zadVar = (zad) vmhVarB.g0();
                    vcw vcwVar = zadVar.d;
                    vcw vcwVar2 = zadVar.c;
                    int i2 = i + 1;
                    c410 c410VarI2 = i(new d410(vcwVar2, sc20VarA2), t310Var, i2);
                    c410 c410VarI3 = i(new d410(vcwVar, sc20VarA2), t310Var, i2);
                    sc20 sc20VarA3 = c410VarI2.a();
                    if (c410VarI2.b() != vcwVar2 || c410VarI3.b() != vcwVar) {
                        return new d410(isg.A(f6j.D(c410VarI2.b()), f6j.D(c410VarI3.b())), sc20VarA3);
                    }
                } else if (!zkh.F(vmhVarB) && !hzg.D(vmhVarB)) {
                    if (c410VarD != null) {
                        l410 l410VarC2 = c(sc20VarA2, c410VarD.a());
                        if (!(vmhVarB.c0() instanceof y84)) {
                            int i3 = j410.a[l410VarC2.ordinal()];
                            if (i3 == 1) {
                                throw new k410("Out-projection in in-position");
                            }
                            if (i3 == 2) {
                                return new d410(vmhVarB.c0().d().p(), sc20.OUT_VARIANCE);
                            }
                        }
                        jw7 jw7VarG = r2j.G(vmhVarB);
                        if (c410VarD.c()) {
                            return c410VarD;
                        }
                        vmh vmhVarL = jw7VarG != null ? jw7VarG.l(c410VarD.b()) : t410.i(c410VarD.b(), vmhVarB.d0());
                        if (!vmhVarB.getAnnotations().isEmpty()) {
                            zg1 zg1VarC = i410Var.c(vmhVarB.getAnnotations());
                            if (zg1VarC == null) {
                                a(33);
                                throw null;
                            }
                            if (zg1VarC.u0(j2x.y)) {
                                zg1VarC = new l1d(zg1VarC, new x79((byte) 5));
                            }
                            vmhVarL = z7j.T(vmhVarL, new bh1(new zg1[]{vmhVarL.getAnnotations(), zg1VarC}));
                        }
                        if (l410VarC2 == l410.NO_CONFLICT) {
                            sc20VarA2 = b(sc20VarA2, c410VarD.a());
                        }
                        return new d410(vmhVarL, sc20VarA2);
                    }
                    vmh vmhVarB2 = c410Var.b();
                    sc20 sc20VarA4 = c410Var.a();
                    if (!(vmhVarB2.c0().C() instanceof t310)) {
                        od10 od10VarG0 = vmhVarB2.g0();
                        p0 p0Var = od10VarG0 instanceof p0 ? (p0) od10VarG0 : null;
                        vcw vcwVarP0 = p0Var != null ? p0Var.p0() : null;
                        if (vcwVarP0 != null) {
                            if (i410Var instanceof rig) {
                                rig rigVar = (rig) i410Var;
                                if (rigVar.d) {
                                    m410Var = new m410(new rig(rigVar.b, rigVar.c, false));
                                } else {
                                    m410Var = this;
                                }
                            } else {
                                m410Var = this;
                            }
                            vmhVarH = m410Var.h(vcwVarP0, sc20.INVARIANT);
                        }
                        List parameters = vmhVarB2.c0().getParameters();
                        List listR = vmhVarB2.R();
                        ArrayList arrayList = new ArrayList(parameters.size());
                        boolean z = false;
                        for (int i4 = 0; i4 < parameters.size(); i4++) {
                            t310 t310Var2 = (t310) parameters.get(i4);
                            c410 c410Var2 = (c410) listR.get(i4);
                            c410 c410VarI4 = i(c410Var2, t310Var2, i + 1);
                            int i5 = j410.a[c(t310Var2.s(), c410VarI4.a()).ordinal()];
                            if (i5 == 1 || i5 == 2) {
                                c410VarI4 = t410.k(t310Var2);
                            } else if (i5 == 3) {
                                sc20 sc20VarS = t310Var2.s();
                                sc20 sc20Var = sc20.INVARIANT;
                                if (sc20VarS != sc20Var && !c410VarI4.c()) {
                                    c410VarI4 = new d410(c410VarI4.b(), sc20Var);
                                }
                            }
                            if (c410VarI4 != c410Var2) {
                                z = true;
                            }
                            arrayList.add(c410VarI4);
                        }
                        if (z) {
                            listR = arrayList;
                        }
                        vmh vmhVarU = f6j.U(vmhVarB2, listR, i410Var.c(vmhVarB2.getAnnotations()));
                        if ((vmhVarU instanceof vcw) && (vmhVarH instanceof vcw)) {
                            vmhVarU = isg.h0((vcw) vmhVarU, (vcw) vmhVarH);
                        }
                        return new d410(vmhVarU, sc20VarA4);
                    }
                }
            }
        }
        return c410Var;
    }
}
