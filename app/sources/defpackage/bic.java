package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bic {
    public final j4d a;
    public final ab0 b;
    public final ofy c;

    public bic(j4d j4dVar, ab0 ab0Var, ofy ofyVar) {
        j4dVar.getClass();
        ab0Var.getClass();
        ofyVar.getClass();
        this.a = j4dVar;
        this.b = ab0Var;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: Exception -> 0x0099, TRY_ENTER, TryCatch #0 {Exception -> 0x0099, blocks: (B:36:0x0085, B:40:0x009b), top: B:44:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009b A[Catch: Exception -> 0x0099, TRY_LEAVE, TryCatch #0 {Exception -> 0x0099, blocks: (B:36:0x0085, B:40:0x009b), top: B:44:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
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
    public final Object a(isp ispVar, yk6 yk6Var) {
        vhc vhcVar;
        String str;
        JSONObject jSONObject;
        String string;
        if (yk6Var instanceof vhc) {
            vhcVar = (vhc) yk6Var;
            int i = vhcVar.l;
            if ((i & Level.ALL_INT) != 0) {
                vhcVar.l = i - Level.ALL_INT;
            } else {
                vhcVar = new vhc(this, yk6Var);
            }
        } else {
            vhcVar = new vhc(this, yk6Var);
        }
        Object objK0 = vhcVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vhcVar.l;
        ab0 ab0Var = this.b;
        byte b = 1;
        String str2 = 0;
        str2 = 0;
        str2 = 0;
        if (i2 == 0) {
            hzg.W(objK0);
            vhcVar.h = ispVar;
            vhcVar.l = 1;
            objK0 = ln1.K0(ab0Var.c, new oa0(ab0Var, ispVar, (Continuation) str2, b), vhcVar);
            if (objK0 != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            ispVar = vhcVar.h;
            hzg.W(objK0);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = vhcVar.i;
            ispVar = vhcVar.h;
            hzg.W(objK0);
        }
        jSONObject = (JSONObject) objK0;
        if (jSONObject != null && (string = jSONObject.toString()) != null && !StringsKt.T(string)) {
            str2 = string;
        }
        try {
            return str2 != 0 ? new jor(str, (fsp) u8h.d.b(ispVar.e(), str2)) : new ior(str);
        } catch (Exception e) {
            return new hor(str, e);
        }
        String str3 = (String) objK0;
        if (str3 == null) {
            return gor.a;
        }
        vhcVar.h = ispVar;
        vhcVar.i = str3;
        vhcVar.l = 2;
        Object objK1 = ln1.K0(ab0Var.c, new fl(ab0Var, ispVar, str2, (byte) 5), vhcVar);
        if (objK1 != vo6Var) {
            objK0 = objK1;
            str = str3;
            jSONObject = (JSONObject) objK0;
            if (jSONObject != null) {
                str2 = string;
            }
            if (str2 != 0) {
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:43:0x0116  */
    /* JADX WARN: Code duplicated, block: B:45:0x0147  */
    /* JADX WARN: Code duplicated, block: B:47:0x014d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0116, please report this as an issue */
    public final Object b(isp ispVar, yk6 yk6Var) {
        whc whcVar;
        kor korVar;
        String str;
        String str2;
        int iB;
        isp ispVar2 = ispVar;
        if (yk6Var instanceof whc) {
            whcVar = (whc) yk6Var;
            int i = whcVar.k;
            if ((i & Level.ALL_INT) != 0) {
                whcVar.k = i - Level.ALL_INT;
            } else {
                whcVar = new whc(this, yk6Var);
            }
        } else {
            whcVar = new whc(this, yk6Var);
        }
        Object objA = whcVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = whcVar.k;
        ptp ptpVarC = null;
        ofy ofyVar = this.c;
        if (i2 == 0) {
            hzg.W(objA);
            nn3.Companion.getClass();
            nn3 nn3VarA = mn3.a();
            x5b x5bVar = ispVar2.d;
            ptp ptpVar = (ptp) (x5bVar != null ? (cd20) ((LinkedHashMap) x5bVar.a()).get(nn3VarA) : null);
            if (ptpVar != null) {
                tfj.b(ofyVar.a(), "FeatureToggleRepository", u.j("XML override used for experiment: ", ispVar2.a, ", override variant: ", ptpVar.getKey()), null, 12);
                return new qtp(ptpVar, (byte) 1);
            }
            if (ispVar2.e instanceof n5b) {
                whcVar.h = ispVar2;
                whcVar.k = 1;
                objA = a(ispVar2, whcVar);
                if (objA == obj) {
                    return obj;
                }
            } else {
                korVar = gor.a;
            }
            str = ispVar2.b;
            str2 = ispVar2.a;
            iB = hza.B(korVar);
            if (iB != 0) {
                jor jorVar = (jor) korVar;
                tfj.i(ofyVar.a(), "FeatureToggleRepository", "Success fetch payload for experiment:\nexperimentKey: " + str2 + "\npayload: " + jorVar.a(), null, 12);
                ptpVarC = ispVar2.c(jorVar.b(), jorVar.a());
            } else if (iB != 1) {
                tfj.i(ofyVar.a(), "FeatureToggleRepository", "PayloadNotFound for experiment: ".concat(str2), null, 12);
                ptpVarC = ispVar2.f(((ior) korVar).a());
            } else if (iB != 2) {
                tfj.i(ofyVar.a(), "FeatureToggleRepository", "ExperimentNotFound for experiment: ".concat(str2), null, 12);
                if (str != null) {
                    ptpVarC = ispVar2.f(this.a.b(str));
                }
            } else {
                if (iB == 3) {
                    k530.a();
                    return null;
                }
                hor horVar = (hor) korVar;
                ofyVar.a().e("FeatureToggleRepository", "Failed to deserialize payload", horVar.a(), sjk.e(new Pair("provider_name", (String) ispVar2.e.c), new Pair("experiment_key", str2), new Pair("variant_key", horVar.b())), luv.b(pfj.a));
            }
            return ptpVarC != null ? new rtp(ptpVarC) : new qtp((ptp) ispVar2.c, (byte) 0);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ispVar2 = whcVar.h;
        hzg.W(objA);
        korVar = (kor) objA;
        str = ispVar2.b;
        str2 = ispVar2.a;
        iB = hza.B(korVar);
        if (iB != 0) {
            jor jorVar2 = (jor) korVar;
            tfj.i(ofyVar.a(), "FeatureToggleRepository", "Success fetch payload for experiment:\nexperimentKey: " + str2 + "\npayload: " + jorVar2.a(), null, 12);
            ptpVarC = ispVar2.c(jorVar2.b(), jorVar2.a());
        } else if (iB != 1) {
            tfj.i(ofyVar.a(), "FeatureToggleRepository", "PayloadNotFound for experiment: ".concat(str2), null, 12);
            ptpVarC = ispVar2.f(((ior) korVar).a());
        } else if (iB != 2) {
            tfj.i(ofyVar.a(), "FeatureToggleRepository", "ExperimentNotFound for experiment: ".concat(str2), null, 12);
            if (str != null) {
                ptpVarC = ispVar2.f(this.a.b(str));
            }
        } else {
            if (iB == 3) {
                k530.a();
                return null;
            }
            hor horVar2 = (hor) korVar;
            ofyVar.a().e("FeatureToggleRepository", "Failed to deserialize payload", horVar2.a(), sjk.e(new Pair("provider_name", (String) ispVar2.e.c), new Pair("experiment_key", str2), new Pair("variant_key", horVar2.b())), luv.b(pfj.a));
        }
        if (ptpVarC != null) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:32:0x0086->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [cd20] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final Object c(x3b x3bVar, yk6 yk6Var) {
        xhc xhcVar;
        ?? r8;
        String strB;
        String str;
        if (yk6Var instanceof xhc) {
            xhcVar = (xhc) yk6Var;
            int i = xhcVar.k;
            if ((i & Level.ALL_INT) != 0) {
                xhcVar.k = i - Level.ALL_INT;
            } else {
                xhcVar = new xhc(this, yk6Var);
            }
        } else {
            xhcVar = new xhc(this, yk6Var);
        }
        Object objK0 = xhcVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xhcVar.k;
        byte b = 1;
        ?? r4 = 0;
        Object obj = null;
        if (i2 == 0) {
            hzg.W(objK0);
            nn3.Companion.getClass();
            nn3 nn3VarA = mn3.a();
            x5b x5bVar = x3bVar.d;
            r8 = x5bVar != null ? (cd20) ((LinkedHashMap) x5bVar.a()).get(nn3VarA) : 0;
            if (r8 == 0) {
                if (x3bVar.e instanceof n5b) {
                    xhcVar.h = x3bVar;
                    xhcVar.k = 1;
                    ab0 ab0Var = this.b;
                    objK0 = ln1.K0(ab0Var.c, new oa0(ab0Var, x3bVar, (Continuation) r4, b), xhcVar);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    strB = null;
                }
                str = x3bVar.b;
                if (strB == null && str != null) {
                    strB = this.a.b(str);
                }
                if (strB != null) {
                    for (Object obj2 : x3bVar.b()) {
                        if (Intrinsics.f(((cd20) obj2).getKey(), strB)) {
                            obj = obj2;
                            break;
                        }
                    }
                    r4 = (cd20) obj;
                }
                r8 = r4;
            }
            if (r8 == 0) {
                return x3bVar.c;
            }
            return r8;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x3bVar = xhcVar.h;
        hzg.W(objK0);
        strB = (String) objK0;
        str = x3bVar.b;
        if (strB == null) {
            strB = this.a.b(str);
        }
        if (strB != null) {
            while (r6.hasNext()) {
                if (Intrinsics.f(((cd20) obj2).getKey(), strB)) {
                    obj = obj2;
                    break;
                }
            }
            r4 = (cd20) obj;
        }
        r8 = r4;
        if (r8 == 0) {
            return x3bVar.c;
        }
        return r8;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ggc ggcVar, yk6 yk6Var) {
        yhc yhcVar;
        Boolean bool;
        byte b;
        boolean clientDefaultValue;
        if (yk6Var instanceof yhc) {
            yhcVar = (yhc) yk6Var;
            int i = yhcVar.k;
            if ((i & Level.ALL_INT) != 0) {
                yhcVar.k = i - Level.ALL_INT;
            } else {
                yhcVar = new yhc(this, yk6Var);
            }
        } else {
            yhcVar = new yhc(this, yk6Var);
        }
        Object objK0 = yhcVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yhcVar.k;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                jgc overrideValuesForBuildType = ggcVar.getOverrideValuesForBuildType();
                byte b2 = 2;
                if (overrideValuesForBuildType != null) {
                    nn3.Companion.getClass();
                    igc igcVar = (igc) ((LinkedHashMap) overrideValuesForBuildType.a()).get(mn3.a());
                    if (igcVar != null) {
                        int i3 = uhc.a[igcVar.ordinal()];
                        if (i3 == 1) {
                            bool = Boolean.TRUE;
                        } else if (i3 != 2) {
                            if (i3 != 3) {
                                k530.a();
                                return null;
                            }
                            bool = null;
                        } else {
                            bool = Boolean.FALSE;
                        }
                    } else {
                        bool = null;
                    }
                } else {
                    bool = null;
                }
                if (bool != null) {
                    clientDefaultValue = bool.booleanValue();
                } else {
                    ngc provider = ggcVar.getProvider();
                    if (provider == null) {
                        b = -1;
                    } else if (provider instanceof mgc) {
                        b = 0;
                    } else {
                        b = provider instanceof kgc ? (byte) 1 : (byte) -2;
                    }
                    if (b == 0) {
                        ab0 ab0Var = this.b;
                        yhcVar.h = ggcVar;
                        yhcVar.k = 1;
                        objK0 = ln1.K0(ab0Var.c, new oa0(ab0Var, ggcVar, continuation, b2), yhcVar);
                        if (objK0 == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (b != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        clientDefaultValue = ggcVar.getClientDefaultValue();
                    }
                }
                return Boolean.valueOf(clientDefaultValue);
            }
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ggc ggcVar2 = yhcVar.h;
            hzg.W(objK0);
            clientDefaultValue = ((Boolean) objK0).booleanValue();
            return Boolean.valueOf(clientDefaultValue);
        } catch (Exception e) {
            tfj.k(this.c.a(), "FeatureToggleRepository", d6e.p("Error determining feature flag status, defaulting to ", ggcVar.getClientDefaultValue()), e, null, null, 24);
            return Boolean.valueOf(ggcVar.getClientDefaultValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(isp ispVar, yk6 yk6Var) {
        zhc zhcVar;
        if (yk6Var instanceof zhc) {
            zhcVar = (zhc) yk6Var;
            int i = zhcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                zhcVar.j = i - Level.ALL_INT;
            } else {
                zhcVar = new zhc(this, yk6Var);
            }
        } else {
            zhcVar = new zhc(this, yk6Var);
        }
        Object objB = zhcVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = zhcVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            zhcVar.j = 1;
            objB = b(ispVar, zhcVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        return ((stp) objB).a();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r8 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        if (r6 == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.x3b r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.aic
            if (r0 == 0) goto L13
            r0 = r8
            aic r0 = (defpackage.aic) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            aic r0 = new aic
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r8)
            goto L79
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            x3b r7 = r0.h
            defpackage.hzg.W(r8)
            goto L53
        L37:
            defpackage.hzg.W(r8)
            boolean r8 = r7 instanceof defpackage.isp
            if (r8 == 0) goto L42
            r8 = r7
            isp r8 = (defpackage.isp) r8
            goto L43
        L42:
            r8 = r5
        L43:
            if (r8 == 0) goto L5e
            r8 = r7
            isp r8 = (defpackage.isp) r8
            r0.h = r7
            r0.k = r4
            java.lang.Object r8 = r6.b(r8, r0)
            if (r8 != r1) goto L53
            goto L78
        L53:
            stp r8 = (defpackage.stp) r8
            boolean r8 = r8.b()
            if (r8 != 0) goto L5e
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L5e:
            r0.h = r5
            r0.k = r3
            ab0 r6 = r6.b
            io6 r8 = r6.c
            e0 r2 = new e0
            r3 = 21
            r2.<init>(r6, r7, r5, r3)
            java.lang.Object r6 = defpackage.ln1.K0(r8, r2, r0)
            if (r6 != r1) goto L74
            goto L76
        L74:
            kotlin.Unit r6 = kotlin.Unit.a
        L76:
            if (r6 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bic.f(x3b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
