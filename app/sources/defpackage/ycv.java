package defpackage;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import io.embrace.android.embracesdk.internal.arch.datasource.StateInstrumentationProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ycv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ycv(byte b, Object obj, Function1 function1) {
        this.b = b;
        this.d = obj;
        this.c = function1;
    }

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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PendingIntent.CanceledException {
        Object value;
        kjv kjvVar;
        Object value2;
        mjv mjvVar;
        Integer num;
        g6s g6sVar;
        long j;
        fny fnyVarH;
        x5i x5iVar;
        vf1 vf1Var;
        long jB = 9205357640488583168L;
        boolean z = false;
        z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.b) {
            case 0:
                ((Function1) this.c).invoke(new q0u(((ecv) this.d).a));
                return Unit.a;
            case 1:
                ((Function1) this.c).invoke((gm10) this.d);
                return Unit.a;
            case 2:
                rgv rgvVar = (rgv) this.c;
                long j2 = ((uug) ((uhl) this.d).getValue()).a;
                lfv lfvVarH = rgvVar.h();
                if (lfvVarH != null) {
                    ehf ehfVarG = rgvVar.g();
                    int i = ehfVarG == null ? -1 : sgv.a[ehfVarG.ordinal()];
                    if (i != -1) {
                        if (i == 1) {
                            jB = o41.B(rgvVar, j2, lfvVarH.a);
                        } else {
                            if (i != 2) {
                                if (i != 3) {
                                    k530.a();
                                    return null;
                                }
                                k530.f("SelectionContainer does not support cursor");
                                return null;
                            }
                            jB = o41.B(rgvVar, j2, lfvVarH.b);
                        }
                    }
                }
                return new z1o(jB);
            case 3:
                ijv ijvVar = (ijv) this.c;
                vjv vjvVar = (vjv) this.d;
                if (ijvVar.b instanceof dkv) {
                    e6x e6xVar = vjvVar.l;
                    do {
                        value2 = e6xVar.getValue();
                        mjvVar = mjv.b;
                        ((wjv) value2).getClass();
                    } while (!e6xVar.k(value2, new wjv(mjvVar)));
                } else {
                    vjvVar.getClass();
                    e6x e6xVar2 = vjvVar.l;
                    do {
                        value = e6xVar2.getValue();
                        kjvVar = kjv.b;
                        ((wjv) value).getClass();
                    } while (!e6xVar2.k(value, new wjv(kjvVar)));
                    vjvVar.f.H(new mth(2, vjvVar, vjv.class, "onUrlAvailable", "onUrlAvailable-PhcsySA(Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 26));
                }
                return Unit.a;
            case 4:
                Function0 function0 = (Function0) this.c;
                zhl zhlVar = (zhl) this.d;
                function0.invoke();
                zhlVar.q0(Boolean.FALSE);
                return Unit.a;
            case 5:
                ((z4w) this.c).c.unregisterOnSharedPreferenceChangeListener((y4w) this.d);
                return Unit.a;
            case 6:
                e21.k((e21) this.c, j62.j(new u03((w5x) this.d, (byte) 20)));
                return Unit.a;
            case 7:
                s6w s6wVar = (s6w) this.c;
                Map map = (Map) this.d;
                List listJ = iz4.j(f7w.Collapsed, f7w.MidExpanded, f7w.Expanded);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listJ) {
                    if (map.containsKey((f7w) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    s6wVar.a((f7w) arrayList.get((arrayList.indexOf(s6wVar.f()) + 1) % arrayList.size()));
                }
                return Unit.a;
            case 8:
                Boolean bool = (Boolean) ((Function1) this.c).invoke((u6w) this.d);
                bool.getClass();
                return bool;
            case 9:
                ks ksVar = (ks) this.c;
                Set set = (Set) this.d;
                wra entries = f7w.getEntries();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : entries) {
                    f7w f7wVar = (f7w) obj2;
                    if (f7wVar != f7w.Hidden && set.contains(f7wVar) && ((num = (Integer) ksVar.h().get(f7wVar)) == null || num.intValue() != 0)) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    ksVar.b((f7w) arrayList2.get((arrayList2.indexOf(ksVar.g()) + 1) % arrayList2.size()));
                }
                return Unit.a;
            case 10:
                ((ks) this.c).b((f7w) this.d);
                return Boolean.TRUE;
            case 11:
                ((Function1) this.c).invoke(Float.valueOf(((fqw) this.d).g()));
                return Unit.a;
            case 12:
                ((Function1) this.c).invoke(new clw(((umw) this.d).a.size()));
                return Unit.a;
            case 13:
                how howVar = (how) this.c;
                n9c n9cVar = (n9c) this.d;
                if (!Intrinsics.f(howVar, n9cVar.a)) {
                    oz4.A(n9cVar.b, new kiu(howVar, (byte) 28));
                    f6s f6sVar = n9cVar.c;
                    if (f6sVar != null && (g6sVar = f6sVar.a) != null) {
                        g6sVar.b(f6sVar, null);
                    }
                }
                return Unit.a;
            case 14:
                ((Function1) this.c).invoke(new s30(((k0x) this.d).a));
                return Unit.a;
            case 15:
                x4x x4xVar = (x4x) this.c;
                String str = (String) this.d;
                ip1 ip1Var = x4xVar.b;
                str.getClass();
                long jD = ip1Var.b.d();
                ip1Var.r = str;
                ip1Var.x = Long.valueOf(jD);
                if (ip1Var.n == gp1.RENDERED) {
                    ip1Var.d(jD, true);
                }
                return Unit.a;
            case 16:
                x4x x4xVar2 = (x4x) this.c;
                Application application = (Application) this.d;
                application.getClass();
                if (!x4xVar2.e.getAndSet(true)) {
                    application.unregisterActivityLifecycleCallbacks(x4xVar2);
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = x4xVar2.c;
                    if (activityLifecycleCallbacks != null) {
                        application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                    }
                }
                return Unit.a;
            case 17:
                return Boolean.valueOf(!Intrinsics.f(this.c, this.d));
            case 18:
                StateInstrumentationProvider stateInstrumentationProvider = (StateInstrumentationProvider) this.c;
                qtg qtgVar = (qtg) this.d;
                if (((Boolean) stateInstrumentationProvider.a.invoke(qtgVar)).booleanValue()) {
                    bp2 bp2Var = ((zs5) qtgVar.a).j;
                    xp30 xp30Var = bp2Var.a;
                    mys mysVar = bp2Var.b;
                    Boolean boolB = xp30Var.B(mysVar != null ? mysVar.u : null);
                    if (boolB != null ? boolB.booleanValue() : true) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 19:
                w1z w1zVar = (w1z) this.c;
                String str2 = ((lex) this.d).q;
                w1zVar.getClass();
                w1zVar.a.invoke("mapbox style composition", str2);
                return Unit.a;
            case 20:
                return new ci9((di9) this.d, (Function1) this.c);
            case 21:
                Function2 function2 = (Function2) this.c;
                w9v w9vVar = (w9v) this.d;
                function2.invoke(w9vVar.b().i, w9vVar.b().j);
                return Unit.a;
            case 22:
                Function0 function1 = (Function0) this.c;
                lg4 lg4Var = (lg4) this.d;
                function1.invoke();
                ((pcz) lg4Var.e).b();
                ln1.f0(a930.G(lg4Var), null, null, new gw(lg4Var, objArr == true ? 1 : 0, (byte) 14), 3);
                return Unit.a;
            case 23:
                ((Function1) this.c).invoke(new g2y(((n2y) this.d).a));
                return Unit.a;
            case 24:
                return new fp9(((j39) this.c).p0(((hqw) this.d).g()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Function1) this.c).invoke(((sby) this.d).a);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ajy ajyVar = (ajy) this.c;
                a6z a6zVar = (a6z) this.d;
                swf swfVar = ajyVar.c;
                b6z b6zVar = a6zVar.b;
                b6zVar.getClass();
                ((y5z) swfVar.c).invoke(b6zVar);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Context context = (Context) this.c;
                TextClassification textClassification = (TextClassification) this.d;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                if (Build.VERSION.SDK_INT >= 34) {
                    n7.s(activity);
                } else {
                    activity.send();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ln1.f0((to6) this.d, null, yo6.UNDISPATCHED, new neb((byte) 6, objArr2 == true ? 1 : 0, (Function1) this.c), 1);
                return Unit.a;
            default:
                lly llyVar = (lly) this.c;
                long j3 = ((uug) ((uhl) this.d).getValue()).a;
                z1o z1oVarG = llyVar.g();
                if (z1oVarG != null) {
                    long j4 = z1oVarG.a;
                    vf1 vf1VarK = llyVar.k();
                    if (vf1VarK != null && vf1VarK.c.length() != 0) {
                        ehf ehfVar = (ehf) ((nqw) llyVar.r).getValue();
                        int i2 = ehfVar == null ? -1 : nly.a[ehfVar.ordinal()];
                        if (i2 != -1) {
                            if (i2 == 1 || i2 == 2) {
                                long j5 = llyVar.l().b;
                                int i3 = tny.c;
                                j = j5 >> 32;
                            } else {
                                if (i2 != 3) {
                                    k530.a();
                                    return null;
                                }
                                long j6 = llyVar.l().b;
                                int i4 = tny.c;
                                j = j6 & 4294967295L;
                            }
                            int i5 = (int) j;
                            x5i x5iVar2 = llyVar.d;
                            if (x5iVar2 != null && (fnyVarH = x5iVar2.h()) != null && (x5iVar = llyVar.d) != null && (vf1Var = x5iVar.a.a) != null) {
                                int iD = ixr.d(llyVar.b.e(i5), 0, vf1Var.c.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (fnyVarH.d(j4) >> 32));
                                eny enyVar = fnyVarH.a;
                                tel telVar = enyVar.b;
                                int iD2 = telVar.d(iD);
                                float f = enyVar.f(iD2);
                                float fG = enyVar.g(iD2);
                                float fC = ixr.c(fIntBitsToFloat, Math.min(f, fG), Math.max(f, fG));
                                if (uug.a(j3, 0L) || Math.abs(fIntBitsToFloat - fC) <= ((int) (j3 >> 32)) / 2) {
                                    float f2 = telVar.f(iD2);
                                    jB = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(((telVar.b(iD2) - f2) / 2.0f) + f2)) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                return new z1o(jB);
        }
    }

    public /* synthetic */ ycv(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
