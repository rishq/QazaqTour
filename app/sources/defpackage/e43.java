package defpackage;

import com.alltrails.alltrails.R;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e43 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e43(boolean z, String str, how howVar) {
        this.b = (byte) 9;
        this.c = z;
        this.e = str;
        this.d = howVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        nnx nnxVar;
        long j;
        beq beqVar;
        ZonedDateTime zonedDateTime;
        qkx qkxVar;
        ybc ybcVar;
        cpy cpyVarI;
        omx omxVar;
        ae9 ae9Var;
        int i;
        ae9 ae9Var2;
        hkx hkxVar;
        Long l;
        ae9 ae9Var3;
        int i2;
        ZonedDateTime zonedDateTime2;
        jeq jeqVar;
        voy voyVar;
        qkx qkxVar2;
        sfy sfyVarT;
        String language;
        boolean z;
        su20 su20Var;
        final byte b = 3;
        final byte b2 = 2;
        switch (this.b) {
            case 0:
                boolean z2 = this.c;
                i60 i60Var = (i60) this.d;
                String str = (String) this.e;
                String str2 = (String) obj;
                str2.getClass();
                return z2 ? new dfw(((tuc) i60Var.f).K(), new pe(new f43(str, i60Var), (byte) 17)) : qgn.u(str2);
            case 1:
                boolean z3 = this.c;
                Function0 function0 = (Function0) this.d;
                Function1 function1 = (Function1) this.e;
                int iIntValue = ((Integer) obj).intValue();
                if (!z3 || iIntValue <= 0) {
                    function1.invoke(new rjz(iIntValue));
                } else {
                    function0.invoke();
                }
                return Unit.a;
            case 2:
                q3c q3cVar = (q3c) this.d;
                boolean z4 = this.c;
                g1d g1dVar = (g1d) this.e;
                ((r3c) obj).getClass();
                ug5 ug5Var = q3cVar.l;
                r3c r3cVarU4 = q3cVar.U4();
                ug5Var.getClass();
                r3cVarU4.getClass();
                g1dVar.getClass();
                return r3c.m(r3cVarU4, null, null, null, null, false, null, new s0d(z4, g1dVar), false, false, null, null, null, null, false, false, null, false, false, false, null, null, null, null, 33554367);
            case 3:
                Function2 function2 = (Function2) this.d;
                uhs uhsVar = (uhs) this.e;
                boolean z5 = this.c;
                ((Boolean) obj).booleanValue();
                function2.invoke(uhsVar, Boolean.valueOf(z5));
                return Unit.a;
            case 4:
                boolean z6 = this.c;
                final h0p h0pVar = (h0p) this.d;
                final to6 to6Var = (to6) this.e;
                miv mivVar = (miv) obj;
                if (z6) {
                    final byte b3 = 0;
                    Function0 function3 = new Function0() { // from class: nzo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b3;
                            to6 to6Var2 = to6Var;
                            h0p h0pVar2 = h0pVar;
                            boolean z7 = false;
                            switch (b4) {
                                case 0:
                                    if (h0pVar2.c()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 0), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                case 1:
                                    if (h0pVar2.d()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 1), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                case 2:
                                    if (h0pVar2.c()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 0), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                default:
                                    if (h0pVar2.d()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 1), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                            }
                        }
                    };
                    dgh[] dghVarArr = jiv.a;
                    mivVar.d(vhv.y, new j7(null, function3));
                    final byte b4 = 1;
                    mivVar.d(vhv.A, new j7(null, new Function0() { // from class: nzo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = b4;
                            to6 to6Var2 = to6Var;
                            h0p h0pVar2 = h0pVar;
                            boolean z7 = false;
                            switch (b5) {
                                case 0:
                                    if (h0pVar2.c()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 0), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                case 1:
                                    if (h0pVar2.d()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 1), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                case 2:
                                    if (h0pVar2.c()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 0), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                default:
                                    if (h0pVar2.d()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 1), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                            }
                        }
                    }));
                } else {
                    Function0 function4 = new Function0() { // from class: nzo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = b2;
                            to6 to6Var2 = to6Var;
                            h0p h0pVar2 = h0pVar;
                            boolean z7 = false;
                            switch (b5) {
                                case 0:
                                    if (h0pVar2.c()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 0), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                case 1:
                                    if (h0pVar2.d()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 1), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                case 2:
                                    if (h0pVar2.c()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 0), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                default:
                                    if (h0pVar2.d()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 1), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                            }
                        }
                    };
                    dgh[] dghVarArr2 = jiv.a;
                    mivVar.d(vhv.z, new j7(null, function4));
                    mivVar.d(vhv.B, new j7(null, new Function0() { // from class: nzo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = b;
                            to6 to6Var2 = to6Var;
                            h0p h0pVar2 = h0pVar;
                            boolean z7 = false;
                            switch (b5) {
                                case 0:
                                    if (h0pVar2.c()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 0), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                case 1:
                                    if (h0pVar2.d()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 1), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                case 2:
                                    if (h0pVar2.c()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 0), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                                default:
                                    if (h0pVar2.d()) {
                                        ln1.f0(to6Var2, null, null, new pzo(h0pVar2, null, (byte) 1), 3);
                                        z7 = true;
                                    }
                                    return Boolean.valueOf(z7);
                            }
                        }
                    }));
                }
                return Unit.a;
            case 5:
                tfg tfgVar = (tfg) this.d;
                Function2 function5 = (Function2) this.e;
                boolean z7 = this.c;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0iVar.f(tfgVar.b.size(), null, new dlp(tfgVar, (byte) 0), new gh5(true, 2039820996, new ssf(tfgVar, function5, z7, b2)));
                return Unit.a;
            case 6:
                tfg tfgVar2 = (tfg) this.d;
                Function1 function6 = (Function1) this.e;
                boolean z8 = this.c;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0iVar2.f(tfgVar2.b.size(), null, new dlp(tfgVar2, (byte) 8), new gh5(true, 802480018, new ssf(tfgVar2, function6, z8, (byte) 1)));
                return Unit.a;
            case 7:
                boolean z9 = this.c;
                Function1 function7 = (Function1) this.d;
                Function1 function8 = (Function1) this.e;
                vyv vyvVar = (vyv) obj;
                vyvVar.getClass();
                if (z9) {
                    if (Intrinsics.f(vyvVar, oyv.e)) {
                        function7.invoke(i2w.a);
                    } else {
                        function8.invoke(vyvVar);
                    }
                }
                return Unit.a;
            case 8:
                uhl uhlVar = (uhl) this.d;
                zks zksVar = (zks) this.e;
                boolean z10 = this.c;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (a930.N((ssq) obj, false) >> 32));
                Function2 function9 = (Function2) uhlVar.getValue();
                Boolean boolValueOf = Boolean.valueOf(zksVar.b);
                if (z10) {
                    fIntBitsToFloat = -fIntBitsToFloat;
                }
                function9.invoke(boolValueOf, Float.valueOf(fIntBitsToFloat));
                return Unit.a;
            case 9:
                boolean z11 = this.c;
                String str3 = (String) this.e;
                how howVar = (how) this.d;
                miv mivVar2 = (miv) obj;
                if (z11) {
                    jiv.i(mivVar2);
                }
                dgh[] dghVarArr3 = jiv.a;
                liv livVar = hiv.d;
                dgh dghVar = jiv.a[2];
                mivVar2.d(livVar, str3);
                jiv.a(mivVar2, new low(howVar, (byte) 0));
                return Unit.a;
            case 10:
                s0k s0kVar = (s0k) this.d;
                unm unmVar = (unm) this.e;
                boolean z12 = this.c;
                List list = (List) obj;
                list.getClass();
                y.e("CheckXorSaveMapLayerDownloadBundle", "retrieved layer bundles " + list + " for " + s0kVar.a);
                long j2 = s0kVar.b;
                long j3 = s0kVar.a;
                String str4 = s0kVar.c;
                njk njkVar = njk.OVERVIEW;
                ogk ogkVar = new ogk(j2, j3, str4, njkVar);
                ogk ogkVarA = ogk.a(ogkVar, 0L, njk.DETAIL, 7);
                y.e("CheckXorSaveMapLayerDownloadBundle", "search layer bundles for key: " + ogkVar);
                return new bfw(unmVar.I0(list, ogkVar, z12, s0kVar, njkVar), new s3x(new m0c(unmVar, list, ogkVarA, z12, s0kVar, (byte) 5), (byte) 3), (byte) 0);
            case 11:
                nmx nmxVar = (nmx) this.d;
                j920 j920Var = (j920) this.e;
                boolean z13 = this.c;
                ((omx) obj).getClass();
                qmx qmxVar = nmxVar.h;
                omx omxVarU4 = nmxVar.U4();
                z820 z820Var = (z820) j920Var;
                omxVarU4.getClass();
                xqr xqrVar = omxVarU4.e;
                z820Var.getClass();
                rkx rkxVar = z820Var.a;
                smx smxVar = rkxVar.h;
                ZonedDateTime zonedDateTime3 = rkxVar.a;
                nnx nnxVar2 = rkxVar.b;
                qkx qkxVar3 = rkxVar.c;
                rkx rkxVar2 = z820Var.b;
                if (rkxVar2 != null) {
                    if (rkxVar2.k) {
                        qkxVar2 = qkxVar3;
                        beqVar = new beq(qmx.c(rkxVar, null), null, !(qkxVar3 instanceof kkx), rkxVar.e, smxVar, qmx.a(rkxVar, rkxVar2), 2);
                        zonedDateTime2 = zonedDateTime3;
                        nnxVar = nnxVar2;
                        j = 0;
                    } else {
                        zonedDateTime2 = zonedDateTime3;
                        qkxVar3.getClass();
                        if (qkxVar3.equals(pkx.INSTANCE)) {
                            jeqVar = ieq.a;
                        } else if (qkxVar3.equals(okx.INSTANCE)) {
                            jeqVar = heq.a;
                        } else if (qkxVar3 instanceof kkx) {
                            jeqVar = eeq.a;
                        } else if (qkxVar3.equals(nkx.INSTANCE)) {
                            jeqVar = geq.a;
                        } else {
                            if (!qkxVar3.equals(mkx.INSTANCE)) {
                                k530.a();
                                return null;
                            }
                            jeqVar = feq.a;
                        }
                        jeq jeqVar2 = jeqVar;
                        hkx hkxVar2 = rkxVar.d;
                        double d = hkxVar2.a;
                        String str5 = hkxVar2.b;
                        a20 a20Var = hkxVar2.d;
                        str5.getClass();
                        a20Var.getClass();
                        if (a20Var instanceof t10) {
                            voyVar = new voy(R.string.mod_upsell_monthly_pricing_standard_offer, new apy(mri.I(d, str5)));
                            j = 0;
                        } else {
                            j = 0;
                            voyVar = new voy(R.string.mod_upsell_default_pricing_standard_offer, new apy(mri.I(d, str5)), new apy(mri.G(d, str5)));
                        }
                        voy voyVar2 = voyVar;
                        i1r i1rVarZ = chj.Z(nnxVar2);
                        zonedDateTime2.getClass();
                        String str6 = zonedDateTime2.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                        str6.getClass();
                        nnxVar = nnxVar2;
                        qkxVar2 = qkxVar3;
                        beqVar = new beq(new wdq(nnxVar2, jeqVar2, i1rVarZ, new oa3(R.string.manage_subscription_ends_date, str6, false), (cpy) voyVar2, true, (ydq) null, qmx.h(rkxVar.h), 192), qmx.c(rkxVar2, null), !(qkxVar3 instanceof kkx), rkxVar.e, smxVar, qmx.a(rkxVar, null));
                    }
                    zonedDateTime = zonedDateTime2;
                    qkxVar = qkxVar2;
                } else {
                    nnxVar = nnxVar2;
                    j = 0;
                    wdq wdqVarC = qmx.c(rkxVar, null);
                    String str7 = rkxVar.e;
                    x0 x0VarA = qmx.a(rkxVar, null);
                    zonedDateTime = zonedDateTime3;
                    qkxVar = qkxVar3;
                    beqVar = new beq(wdqVarC, null, !(qkxVar3 instanceof kkx), str7, smxVar, x0VarA, 2);
                }
                beq beqVar2 = beqVar;
                lnx lnxVar = lnx.INSTANCE;
                if (Intrinsics.f(nnxVar, lnxVar)) {
                    ybcVar = null;
                } else if (qkxVar instanceof kkx) {
                    long hours = Duration.between(ZonedDateTime.now(), zonedDateTime).toHours();
                    int iA = gmk.a(hours / 24.0d);
                    if (hours > 720) {
                        cpyVarI = null;
                    } else if (hours > 12) {
                        cpyVarI = dpy.i(R.plurals.feature_benefits_entry_banner_days, iA, dpy.f(String.valueOf(iA)));
                    } else {
                        cpyVarI = hours > j ? dpy.i(R.plurals.feature_benefits_entry_banner_hours, (int) hours, dpy.f(String.valueOf(hours))) : new bpy(R.string.feature_benefits_entry_banner_less_than_hour);
                    }
                    ybcVar = new ybc(new bpy(R.string.feature_benefits_entry_banner_keep_exploring), cpyVarI, Long.valueOf(hours), 20);
                } else {
                    ybcVar = new ybc(new bpy(R.string.feature_benefits_entry_banner_get_the_most), null, null, 28);
                }
                ybc ybcVar2 = z13 ? ybcVar : null;
                if (xqrVar != null) {
                    jk4 jk4Var = xqrVar.b;
                    if (jk4Var.equals(gjx.b)) {
                        ae9 ae9Var4 = zd9.a;
                        zonedDateTime.getClass();
                        String str8 = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                        str8.getClass();
                        ae9Var3 = new ae9(new bpy(R.string.manage_subscription_switched_dialog_title), new bpy(R.string.manage_subscription_success_dialog_cta), new uoy(R.string.manage_subscription_switched_dialog_description, (cpy[]) Arrays.copyOf(new cpy[]{new apy(str8)}, 1)));
                    } else {
                        if ((jk4Var instanceof ijx) || jk4Var.equals(jjx.b)) {
                            nnx nnxVar3 = xqrVar.a;
                            if (nnxVar3 != null) {
                                ae9 ae9Var5 = zd9.a;
                                zonedDateTime.getClass();
                                String str9 = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                                str9.getClass();
                                bpy bpyVar = new bpy(R.string.manage_subscription_resubscribed_dialog_title);
                                if (nnxVar3.equals(lnxVar)) {
                                    i = R.string.manage_subscription_resubscribed_peak_dialog_description;
                                } else {
                                    if (!nnxVar3.equals(mnx.INSTANCE)) {
                                        k530.a();
                                        return null;
                                    }
                                    i = R.string.manage_subscription_resubscribed_plus_dialog_description;
                                }
                                ae9Var = new ae9(bpyVar, new bpy(R.string.manage_subscription_success_dialog_cta), new uoy(i, (cpy[]) Arrays.copyOf(new cpy[]{new apy(str9)}, 1)));
                                ae9Var2 = ae9Var;
                            } else {
                                ae9Var2 = null;
                            }
                        } else if (!jk4Var.equals(ejx.b)) {
                            if (jk4Var.equals(fjx.b)) {
                                if (rkxVar2 != null && (hkxVar = rkxVar2.d) != null && (l = hkxVar.e) != null) {
                                    long jLongValue = l.longValue();
                                    ae9 ae9Var6 = zd9.a;
                                    ZonedDateTime zonedDateTime4 = rkxVar2.a;
                                    zonedDateTime4.getClass();
                                    String str10 = zonedDateTime4.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                                    str10.getClass();
                                    ae9Var3 = new ae9(new bpy(R.string.manage_subscription_retention_claimed_dialog_title), new bpy(R.string.manage_subscription_success_dialog_cta), new uoy(R.string.manage_subscription_retention_claimed_dialog_description, (cpy[]) Arrays.copyOf(new cpy[]{dpy.f(String.valueOf(jLongValue)), new apy(str10)}, 2)));
                                }
                            } else if (!jk4Var.equals(ljx.b) && !jk4Var.equals(hjx.b) && !jk4Var.equals(kjx.b)) {
                                k530.a();
                                return null;
                            }
                            ae9Var2 = null;
                        } else if (qkxVar instanceof kkx) {
                            ae9 ae9Var7 = zd9.a;
                            zonedDateTime.getClass();
                            String str11 = zonedDateTime.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                            str11.getClass();
                            nnxVar.getClass();
                            if (nnxVar.equals(lnxVar)) {
                                i2 = R.string.manage_subscription_canceled_peak_dialog_title;
                            } else {
                                if (!nnxVar.equals(mnx.INSTANCE)) {
                                    k530.a();
                                    return null;
                                }
                                i2 = R.string.manage_subscription_canceled_plus_dialog_title;
                            }
                            ae9Var = new ae9(new bpy(i2), new bpy(R.string.manage_subscription_success_dialog_cta), new uoy(R.string.manage_subscription_canceled_dialog_description, (cpy[]) Arrays.copyOf(new cpy[]{new apy(str11)}, 1)));
                            ae9Var2 = ae9Var;
                        } else {
                            ae9Var3 = zd9.a;
                        }
                        omxVar = omx.c(omx.c(omxVarU4, null, ae9Var2, false, null, false, false, null, false, null, 485), beqVar2, null, false, null, false, false, ybcVar2, false, null, 446);
                    }
                    ae9Var2 = ae9Var3;
                    omxVar = omx.c(omx.c(omxVarU4, null, ae9Var2, false, null, false, false, null, false, null, 485), beqVar2, null, false, null, false, false, ybcVar2, false, null, 446);
                } else {
                    omxVar = new omx(beqVar2, ybcVar2, omxVarU4.j, 190);
                }
                return omx.c(omxVar, null, null, false, null, false, false, null, false, null, 479);
            case 12:
                boolean z14 = this.c;
                q3j q3jVar = (q3j) this.d;
                uhl uhlVar2 = (uhl) this.e;
                r8i r8iVar = (r8i) obj;
                r8iVar.getClass();
                if (z14 || !((Boolean) uhlVar2.getValue()).booleanValue()) {
                    q3jVar.b(true);
                }
                return new psd(r8iVar, q3jVar, b);
            case 13:
                fk20 fk20Var = (fk20) this.d;
                String str12 = (String) this.e;
                boolean z15 = this.c;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                synchronized (fk20Var.j) {
                    try {
                        sfy sfyVar = (sfy) p310.c(fk20Var.j).remove(str12);
                        if (sfyVar != null) {
                            baj.e0(sfyVar, null, 3);
                        }
                        sfyVarT = zti.T(ufyVar, new owu(str12, z15), fk20Var.d.d(), null, null, null, 124);
                        fk20Var.j.put(str12, sfyVarT);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return sfyVarT;
            default:
                gt20 gt20Var = (gt20) this.d;
                List list2 = (List) this.e;
                boolean z16 = this.c;
                ht20 ht20VarU4 = gt20Var.U4();
                ht20VarU4.getClass();
                list2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i3 = 0;
                for (Object obj2 : CollectionsKt.B0(list2, new lsw((byte) 24))) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    zq20 zq20Var = (zq20) obj2;
                    vs20 vs20Var = (vs20) ht20VarU4.b.get(Long.valueOf(zq20Var.getRemoteId()));
                    if (vs20Var != null) {
                        su20 su20Var2 = vs20Var.d;
                        String nameOriginal = zq20Var.getNameOriginal();
                        su20Var = su20.a(su20Var2, nameOriginal == null ? "" : nameOriginal, null, zq20Var.getDescriptionOriginal(), null, null, false, 122);
                    } else {
                        if (z16) {
                            z = false;
                        } else {
                            String nameLocale = zq20Var.getNameLocale();
                            if (nameLocale == null || (language = Locale.forLanguageTag(nameLocale).getLanguage()) == null) {
                                Locale locale = Locale.getDefault();
                                locale.getClass();
                                language = locale.getLanguage();
                                language.getClass();
                            }
                            Locale locale2 = Locale.getDefault();
                            locale2.getClass();
                            boolean zEquals = language.equals(locale2.getLanguage());
                            if (!q6c.r(zq20Var.getName()) || zEquals) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        String nameOriginal2 = zq20Var.getNameOriginal();
                        su20Var = new su20(nameOriginal2 == null ? "" : nameOriginal2, null, zq20Var.getDescriptionOriginal(), null, z, b610.DisplayOriginalText, false);
                    }
                    String strValueOf = String.valueOf(i4);
                    strValueOf.getClass();
                    long remoteId = zq20Var.getRemoteId();
                    yr20 yr20Var = new yr20(remoteId, zq20Var.getLocalId(), zq20Var.getMapLocalId());
                    k8j location = zq20Var.getLocation();
                    linkedHashMap.put(Long.valueOf(remoteId), new vs20(yr20Var, strValueOf, location != null ? location.getLat() + ", " + location.getLng() : "", su20Var));
                    z16 = z16;
                    i3 = i4;
                    ht20VarU4 = ht20VarU4;
                }
                return new ht20(linkedHashMap, list2);
        }
    }

    public /* synthetic */ e43(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ e43(boolean z, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
    }

    public /* synthetic */ e43(q3c q3cVar, boolean z, g1d g1dVar) {
        this.b = (byte) 2;
        this.d = q3cVar;
        this.c = z;
        this.e = g1dVar;
    }
}
