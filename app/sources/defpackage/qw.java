package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.PowerManager;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import io.embrace.android.embracesdk.internal.instrumentation.crash.ndk.jni.JniDelegateImpl;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class qw implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qtg c;

    public /* synthetic */ qw(qtg qtgVar, byte b) {
        this.b = b;
        this.c = qtgVar;
    }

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
    public final Object invoke() {
        Object fctVar;
        v88 v88Var;
        i910 i910Var;
        Integer num;
        boolean z = true;
        int iIntValue = 100;
        f = null;
        Float f = null;
        switch (this.b) {
            case 0:
                qtg qtgVar = this.c;
                return new pw(qtgVar, qtgVar.n.a(da30.f), new qw(qtgVar, (byte) 2), (aih) qtgVar.s.getValue(), qtgVar.i);
            case 1:
                ko40 ko40Var = ((zs5) this.c.a).t;
                xp30 xp30Var = (xp30) ko40Var.c;
                ho1 ho1Var = (ho1) ko40Var.e;
                Boolean boolB = xp30Var.B(ho1Var != null ? ho1Var.b : null);
                return Boolean.valueOf(boolB != null ? boolB.booleanValue() : ((EnabledFeatureConfig) ko40Var.d).isAeiCaptureEnabled());
            case 2:
                return (ActivityManager) this.c.a(ggz.ACTIVITY);
            case 3:
                return new u5g(this.c);
            case 4:
                Context context = this.c.e;
                try {
                    ect ectVar = gct.c;
                    fctVar = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    break;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                return (PackageInfo) (fctVar instanceof fct ? null : fctVar);
            case 5:
                return new zbh(this.c);
            case 6:
                return new nwl(this.c);
            case 7:
                qtg qtgVar2 = this.c;
                JniDelegateImpl jniDelegateImpl = new JniDelegateImpl();
                xxg xxgVar = qtgVar2.c;
                fe2 fe2Var = new fe2(xxgVar);
                v2y v2yVarX = l3j.x(hax.NATIVE, xxgVar, new qw(qtgVar2, (byte) 8), new qw(qtgVar2, (byte) 9));
                Map map = (Map) ((zs5) qtgVar2.a).A.getValue();
                ea30 ea30Var = ea30.b;
                ka30 ka30Var = qtgVar2.n;
                ConcurrentHashMap concurrentHashMap = ka30Var.c;
                Object obj = concurrentHashMap.get(ea30Var);
                Object obj2 = obj;
                if (obj == null) {
                    w5r w5rVar = new w5r(ka30Var.b(ea30Var));
                    concurrentHashMap.put(ea30Var, w5rVar);
                    obj2 = w5rVar;
                }
                ov9 ov9Var = new ov9();
                ov9Var.b = fe2Var;
                ov9Var.c = jniDelegateImpl;
                ov9Var.d = map;
                ov9Var.f = v2yVarX;
                xxg xxgVar2 = qtgVar2.c;
                ov9Var.g = xxgVar2;
                ov9Var.h = qtgVar2.g;
                ov9Var.e = new uy2(v2yVarX, (w5r) obj2, xxgVar2, qtgVar2.d, 0, 48);
                tll tllVar = new tll(qtgVar2, fe2Var, jniDelegateImpl, new ox50((byte) 5), v2yVarX);
                tllVar.j.a.submit(new rll(tllVar, z ? 1 : 0)).getClass();
                return new qll(ov9Var, qtgVar2);
            case 8:
                File filesDir = this.c.e.getFilesDir();
                filesDir.getClass();
                return filesDir;
            case 9:
                File cacheDir = this.c.e.getCacheDir();
                cacheDir.getClass();
                return cacheDir;
            case 10:
                uwm.a = new twm(this.c);
                return uwm.a;
            case 11:
                iym.a = new hym(this.c);
                return iym.a;
            case 12:
                return new wym(this.c, vym.b, uwu.UNKNOWN, 100);
            case 13:
                return new azm(this.c);
            case 14:
                return Boolean.valueOf(((zs5) this.c.a).j.c.isNetworkConnectivityCaptureEnabled());
            case 15:
                qtg qtgVar3 = this.c;
                int i = c3o.b;
                int i2 = d3o.b;
                a3o a3oVar = new a3o(qtgVar3);
                syi.a = a3oVar;
                return a3oVar;
            case 16:
                qtg qtgVar4 = this.c;
                return new inj(qtgVar4, qtgVar4.n.a(da30.f), new qw(qtgVar4, (byte) 18));
            case 17:
                return Boolean.valueOf(((zs5) this.c.a).j.c.isPowerSaveModeCaptureEnabled());
            case 18:
                return (PowerManager) this.c.a("power");
            case 19:
                return new dxq(this.c);
            case 20:
                qtg qtgVar5 = this.c;
                xsr xsrVar = new xsr(qtgVar5, new t040(new xyp(0, ((zs5) qtgVar5.a).k, al3.class, "getCustomBreadcrumbLimit", "getCustomBreadcrumbLimit()I", 0, (byte) 20)), "push_notification_data_source");
                iaj.a = xsrVar;
                return xsrVar;
            case 21:
                qtg qtgVar6 = this.c;
                xsr xsrVar2 = new xsr(qtgVar6, new t040(new jxw(0, ((zs5) qtgVar6.a).k, al3.class, "getTapBreadcrumbLimit", "getTapBreadcrumbLimit()I", 0, (byte) 11)), "tap_data_source");
                qri.a = xsrVar2;
                return xsrVar2;
            case 22:
                return (PowerManager) this.c.a("power");
            case 23:
                return new zpy(this.c);
            case 24:
                bp2 bp2Var = ((zs5) this.c.a).j;
                xp30 xp30Var2 = bp2Var.a;
                mys mysVar = bp2Var.b;
                if (mysVar != null && (v88Var = mysVar.j) != null) {
                    f = v88Var.a;
                }
                Boolean boolB2 = xp30Var2.B(f);
                return Boolean.valueOf(boolB2 != null ? boolB2.booleanValue() : true);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return this.c.n.a(da30.h);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                mys mysVar2 = ((zs5) this.c.a).k.a;
                if (mysVar2 != null && (i910Var = mysVar2.e) != null && (num = i910Var.d) != null) {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new fk20(this.c);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Boolean.valueOf(((zs5) this.c.a).k.b.isActivityBreadcrumbCaptureEnabled());
            default:
                return new rp20(this.c);
        }
    }
}
