package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class st40 extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, gt40 {
    public static final /* synthetic */ int z1 = 0;
    public final String A;
    public ut40 B;
    public boolean C;
    public boolean D;
    public zc40 E;
    public d850 F;
    public zn50 G;
    public int H;
    public int I;
    public za40 J;
    public final za40 K;
    public za40 L;
    public final f000 M;
    public int N;
    public eu30 O;
    public boolean P;
    public final sk1 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public HashMap V;
    public final WindowManager W;
    public final bu40 b;
    public final x340 c;
    public final eq50 d;
    public final lb40 e;
    public final VersionInfoParcel f;
    public tv60 g;
    public final g620 h;
    public final DisplayMetrics i;
    public final i840 i1;
    public final float j;
    public fp50 k;
    public hp50 l;
    public boolean m;
    public boolean n;
    public wt40 o;
    public eu30 p;
    public lg50 q;
    public hg50 r;
    public cu40 s;
    public final String t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public Boolean y;
    public boolean y1;
    public boolean z;

    public st40(bu40 bu40Var, cu40 cu40Var, String str, boolean z, x340 x340Var, lb40 lb40Var, VersionInfoParcel versionInfoParcel, tv60 tv60Var, g620 g620Var, i840 i840Var, fp50 fp50Var, hp50 hp50Var, eq50 eq50Var) {
        hp50 hp50Var2;
        String str2;
        super(bu40Var);
        this.m = false;
        this.n = false;
        byte b = 1;
        this.z = true;
        this.A = "";
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.b = bu40Var;
        this.s = cu40Var;
        this.t = str;
        this.w = z;
        this.c = x340Var;
        this.d = eq50Var;
        this.e = lb40Var;
        this.f = versionInfoParcel;
        this.g = tv60Var;
        this.h = g620Var;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.W = windowManager;
        m170 m170Var = g470.A.c;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.i = displayMetrics;
        this.j = displayMetrics.density;
        this.i1 = i840Var;
        this.k = fp50Var;
        this.l = hp50Var;
        this.Q = new sk1(bu40Var.a, this, this);
        this.y1 = false;
        setBackgroundColor(0);
        if (((Boolean) qb40.d.c.a(xa40.jb)).booleanValue()) {
            setSoundEffectsEnabled(false);
        }
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e) {
            zvz.U("Unable to enable Javascript.", e);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        qa40 qa40Var = xa40.ib;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        if (((Boolean) qb40Var.c.a(xa40.Kc)).booleanValue()) {
            settings.setGeolocationEnabled(false);
        }
        g470 g470Var = g470.A;
        settings.setUserAgentString(g470Var.c.x(bu40Var, versionInfoParcel.b));
        Context context = getContext();
        zs40.b(context, new y240(settings, context, (byte) 16));
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setDownloadListener(this);
        g0();
        addJavascriptInterface(new vt40(this, new vp40(this, b)), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        f000 f000Var = this.M;
        if (f000Var != null) {
            cb40 cb40Var = (cb40) f000Var.d;
            dl dlVarC = g470Var.g.c();
            if (dlVarC != null) {
                ((ArrayBlockingQueue) dlVarC.c).offer(cb40Var);
            }
        }
        cb40 cb40Var2 = new cb40(this.t);
        f000 f000Var2 = new f000(cb40Var2);
        this.M = f000Var2;
        synchronized (cb40Var2.c) {
        }
        if (((Boolean) qb40Var.c.a(xa40.P1)).booleanValue() && (hp50Var2 = this.l) != null && (str2 = hp50Var2.b) != null) {
            cb40Var2.b("gqi", str2);
        }
        za40 za40VarD = cb40.d();
        this.K = za40VarD;
        ((HashMap) f000Var2.c).put("native:view_create", za40VarD);
        Context contextCreatePackageContext = null;
        this.L = null;
        this.J = null;
        i960 i960Var = i960.j;
        if (i960Var == null) {
            i960Var = new i960();
            i960.j = i960Var;
        }
        zvz.N("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(bu40Var);
        if (!defaultUserAgent.equals(i960Var.c)) {
            AtomicBoolean atomicBoolean = p1f.a;
            try {
                contextCreatePackageContext = bu40Var.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (contextCreatePackageContext == null) {
                bu40Var.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(bu40Var)).apply();
            }
            i960Var.c = defaultUserAgent;
        }
        zvz.N("User agent is updated.");
        g470Var.g.j.incrementAndGet();
    }

    @Override // defpackage.gt40
    public final void A(boolean z) {
        this.o.E = z;
    }

    @Override // defpackage.gt40
    public final synchronized void A0(eu30 eu30Var) {
        this.p = eu30Var;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 ??, still in use, count: 1, list:
          (r4v0 ?? I:??[OBJECT, ARRAY]) from 0x005f: INVOKE (r14v1 ?? I:wt40), (r4v0 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: wt40.q0(com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel):void A[MD:(com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel):void (m)] (LINE:96)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // defpackage.gt40
    public final void B(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 ??, still in use, count: 1, list:
          (r4v0 ?? I:??[OBJECT, ARRAY]) from 0x005f: INVOKE (r14v1 ?? I:wt40), (r4v0 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: wt40.q0(com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel):void A[MD:(com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel):void (m)] (LINE:96)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    @Override // defpackage.gt40
    public final synchronized boolean B0() {
        return this.z;
    }

    @Override // defpackage.o450
    public final void C() {
        wt40 wt40Var = this.o;
        if (wt40Var != null) {
            wt40Var.C();
        }
    }

    public final synchronized String C0() {
        return this.A;
    }

    @Override // defpackage.gt40
    public final synchronized void D() {
        d850 d850Var = this.F;
        if (d850Var != null) {
            m170.l.post(new o340(d850Var, (byte) 27));
        }
    }

    @Override // defpackage.gt40
    public final synchronized String E() {
        hp50 hp50Var = this.l;
        if (hp50Var == null) {
            return null;
        }
        return hp50Var.b;
    }

    @Override // defpackage.gt40
    public final synchronized eu30 F() {
        return this.O;
    }

    @Override // defpackage.gt40
    public final synchronized void F0(boolean z) {
        this.z = z;
    }

    @Override // defpackage.gt40
    public final synchronized void G0(zn50 zn50Var) {
        this.G = zn50Var;
    }

    @Override // defpackage.s540
    public final void H(r540 r540Var) {
        boolean z;
        synchronized (this) {
            z = r540Var.j;
            this.C = z;
        }
        q0(z);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 ??, still in use, count: 1, list:
          (r4v0 ?? I:??[OBJECT, ARRAY]) from 0x0060: INVOKE (r14v1 ?? I:wt40), (r4v0 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: wt40.q0(com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel):void A[MD:(com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel):void (m)] (LINE:97)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // defpackage.gt40
    public final void H0(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 ??, still in use, count: 1, list:
          (r4v0 ?? I:??[OBJECT, ARRAY]) from 0x0060: INVOKE (r14v1 ?? I:wt40), (r4v0 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: wt40.q0(com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel):void A[MD:(com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel):void (m)] (LINE:97)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    @Override // defpackage.gt40
    public final void I(String str, jf40 jf40Var) {
        wt40 wt40Var = this.o;
        if (wt40Var != null) {
            synchronized (wt40Var.e) {
                try {
                    List list = (List) wt40Var.d.get(str);
                    if (list == null) {
                        return;
                    }
                    list.remove(jf40Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.gt40
    public final void I0(Context context) {
        bu40 bu40Var = this.b;
        bu40Var.setBaseContext(context);
        this.Q.a = bu40Var.a;
    }

    @Override // defpackage.gt40
    public final synchronized boolean J() {
        return this.w;
    }

    @Override // defpackage.gt40
    public final synchronized void K0(eu30 eu30Var) {
        this.O = eu30Var;
    }

    @Override // defpackage.gt40
    public final void L0(int i) {
        za40 za40Var = this.K;
        f000 f000Var = this.M;
        if (i == 0) {
            shj.b0((cb40) f000Var.d, za40Var, "aebb2");
        }
        shj.b0((cb40) f000Var.d, za40Var, "aeh2");
        ((cb40) f000Var.d).b("close_type", String.valueOf(i));
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i));
        map.put("version", this.f.b);
        c("onhide", map);
    }

    @Override // defpackage.gt40
    public final void M() {
        zvz.N("Cannot add text view to inner AdWebView");
    }

    @Override // defpackage.gt40
    public final synchronized void N(String str, ds40 ds40Var) {
        try {
            HashMap map = this.V;
            if (map == null) {
                map = new HashMap();
                this.V = map;
            }
            map.put(str, ds40Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.gt40
    public final void N0(fp50 fp50Var, hp50 hp50Var) {
        this.k = fp50Var;
        this.l = hp50Var;
    }

    @Override // defpackage.gt40
    public final synchronized boolean O() {
        return this.H > 0;
    }

    @Override // defpackage.gt40
    public final void O0(String str, String str2) {
        wt40 wt40Var = this.o;
        cg50 cg50Var = wt40Var.G;
        pt40 pt40Var = wt40Var.b;
        wt40Var.q0(new AdOverlayInfoParcel(pt40Var, pt40Var.b.f, str, str2, cg50Var));
    }

    @Override // defpackage.gt40
    public final Context P() {
        return this.b.c;
    }

    @Override // defpackage.gt40
    public final void P0() {
        eu30 eu30VarA0 = a0();
        if (eu30VarA0 != null) {
            eu30VarA0.m.c = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x003a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0041 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #3 {, blocks: (B:33:0x003b, B:35:0x0041, B:40:0x0048), top: B:72:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0048 A[Catch: all -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:33:0x003b, B:35:0x0041, B:40:0x0048), top: B:72:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0051  */
    /* JADX WARN: Code duplicated, block: B:49:0x005e A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #2 {, blocks: (B:47:0x0058, B:49:0x005e, B:54:0x0065), top: B:69:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0065 A[Catch: all -> 0x0063, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:47:0x0058, B:49:0x005e, B:54:0x0065), top: B:69:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void Q(String str) {
        Boolean bool;
        Boolean bool2;
        String strConcat;
        Boolean bool3;
        synchronized (this) {
            bool = this.y;
        }
        if (bool == null) {
            synchronized (this) {
                lp40 lp40Var = g470.A.g;
                synchronized (lp40Var.a) {
                    bool3 = lp40Var.i;
                }
                this.y = bool3;
                if (bool3 == null) {
                    try {
                        evaluateJavascript("(function(){})()", null);
                        T(Boolean.TRUE);
                    } catch (IllegalStateException unused) {
                        T(Boolean.FALSE);
                    }
                }
            }
            if (bool2.booleanValue()) {
                synchronized (this) {
                    if (z()) {
                        zvz.W("#004 The webview is destroyed. Ignoring action.");
                    } else {
                        evaluateJavascript(str, null);
                    }
                }
                return;
            }
            strConcat = "javascript:".concat(str);
            synchronized (this) {
                if (z()) {
                    zvz.W("#004 The webview is destroyed. Ignoring action.");
                } else {
                    loadUrl(strConcat);
                }
            }
        }
        synchronized (this) {
            bool2 = this.y;
            if (bool2.booleanValue()) {
                synchronized (this) {
                    if (z()) {
                        evaluateJavascript(str, null);
                    } else {
                        zvz.W("#004 The webview is destroyed. Ignoring action.");
                    }
                    return;
                }
            }
            strConcat = "javascript:".concat(str);
            synchronized (this) {
                if (z()) {
                    loadUrl(strConcat);
                } else {
                    zvz.W("#004 The webview is destroyed. Ignoring action.");
                }
            }
        }
    }

    @Override // defpackage.gt40
    public final eq50 Q0() {
        return this.d;
    }

    @Override // defpackage.gt40
    public final synchronized zc40 R() {
        return this.E;
    }

    @Override // defpackage.gt40
    public final synchronized boolean R0() {
        return this.u;
    }

    @Override // defpackage.gt40
    public final void S() {
        this.y1 = true;
    }

    @Override // defpackage.gt40
    public final synchronized void S0(boolean z) {
        try {
            boolean z2 = this.w;
            this.w = z;
            g0();
            if (z != z2) {
                if (((Boolean) qb40.d.c.a(xa40.T)).booleanValue()) {
                    if (!this.s.b()) {
                    }
                }
                try {
                    b("onStateChanged", new JSONObject().put("state", true != z ? "default" : "expanded"));
                } catch (JSONException e) {
                    zvz.U("Error occurred while dispatching state change.", e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void T(Boolean bool) {
        synchronized (this) {
            this.y = bool;
        }
        lp40 lp40Var = g470.A.g;
        synchronized (lp40Var.a) {
            lp40Var.i = bool;
        }
    }

    @Override // defpackage.gt40
    public final x340 U() {
        return this.c;
    }

    @Override // defpackage.gt40
    public final synchronized void U0(zc40 zc40Var) {
        this.E = zc40Var;
    }

    @Override // defpackage.gt40
    public final fp50 V() {
        return this.k;
    }

    @Override // defpackage.gt40
    public final /* synthetic */ wt40 W() {
        return this.o;
    }

    @Override // defpackage.gt40
    public final void W0(zzc zzcVar, boolean z, boolean z2, String str) {
        this.o.l0(zzcVar, z, z2, str);
    }

    @Override // defpackage.gt40
    public final synchronized String X() {
        return this.t;
    }

    @Override // defpackage.gt40
    public final synchronized void X0(d850 d850Var) {
        this.F = d850Var;
    }

    @Override // defpackage.gt40
    public final synchronized cu40 Y() {
        return this.s;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043  */
    @Override // defpackage.gt40
    public final void Y0() {
        boolean z;
        float f;
        HashMap map = new HashMap(3);
        g470 g470Var = g470.A;
        kr30 kr30Var = g470Var.h;
        synchronized (kr30Var) {
            z = kr30Var.a;
        }
        map.put("app_muted", String.valueOf(z));
        map.put("app_volume", String.valueOf(g470Var.h.a()));
        AudioManager audioManager = (AudioManager) getContext().getSystemService(ContentType.Audio.TYPE);
        if (audioManager == null) {
            f = 0.0f;
        } else {
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            if (streamMaxVolume != 0) {
                f = streamVolume / streamMaxVolume;
            } else {
                f = 0.0f;
            }
        }
        map.put("device_volume", String.valueOf(f));
        c("volume", map);
    }

    @Override // defpackage.gt40
    public final synchronized void Z(int i) {
        this.N = i;
    }

    @Override // defpackage.gt40
    public final synchronized void Z0(lg50 lg50Var) {
        this.q = lg50Var;
    }

    @Override // defpackage.ih40
    public final void a(String str, String str2) {
        Q(str + "(" + str2 + ");");
    }

    @Override // defpackage.gt40
    public final synchronized eu30 a0() {
        return this.p;
    }

    @Override // defpackage.gt40
    public final synchronized void a1(boolean z) {
        boolean z2;
        eu30 eu30Var = this.p;
        if (eu30Var == null) {
            this.u = z;
            return;
        }
        wt40 wt40Var = this.o;
        synchronized (wt40Var.e) {
            z2 = wt40Var.r;
        }
        eu30Var.i4(z2, z);
    }

    @Override // defpackage.ch40
    public final void b(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        StringBuilder sbW = rr4.w("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        zvz.R("Dispatching AFMA event: ".concat(sbW.toString()));
        Q(sbW.toString());
    }

    @Override // defpackage.gt40
    public final ArrayList b0() {
        return new ArrayList();
    }

    @Override // defpackage.ch40
    public final void c(String str, Map map) {
        try {
            b(str, ua40.f.a.i(map));
        } catch (JSONException unused) {
            zvz.W("Could not convert parameters to JSON.");
        }
    }

    @Override // defpackage.gt40
    public final synchronized void c0(String str, String str2) throws Throwable {
        Throwable th;
        String str3;
        try {
            try {
                if (z()) {
                    zvz.W("#004 The webview is destroyed. Ignoring action.");
                    return;
                }
                try {
                    String str4 = (String) qb40.d.c.a(xa40.S);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        try {
                            jSONObject.put("version", str4);
                            jSONObject.put("sdk", "Google Mobile Ads");
                            jSONObject.put("sdkVersion", "12.4.51-000");
                            str3 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (JSONException e) {
                        zvz.X("Unable to build MRAID_ENV", e);
                        str3 = null;
                    }
                    super.loadDataWithBaseURL(str, yt40.b(str2, str3), "text/html", "UTF-8", null);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th = th;
        }
        throw th;
    }

    @Override // defpackage.gt40
    public final void c1(String str, jf40 jf40Var) {
        wt40 wt40Var = this.o;
        if (wt40Var != null) {
            wt40Var.b(str, jf40Var);
        }
    }

    @Override // defpackage.gt40
    public final synchronized int d() {
        return this.N;
    }

    @Override // defpackage.gt40
    public final synchronized void d0(ut40 ut40Var) {
        if (this.B != null) {
            zvz.T("Attempt to create multiple AdWebViewVideoControllers.");
        } else {
            this.B = ut40Var;
        }
    }

    @Override // android.webkit.WebView, defpackage.gt40
    public final synchronized void destroy() {
        View decorView;
        try {
            f000 f000Var = this.M;
            if (f000Var != null) {
                cb40 cb40Var = (cb40) f000Var.d;
                dl dlVarC = g470.A.g.c();
                if (dlVarC != null) {
                    ((ArrayBlockingQueue) dlVarC.c).offer(cb40Var);
                }
            }
            sk1 sk1Var = this.Q;
            sk1Var.e = false;
            Activity activity = (Activity) sk1Var.a;
            if (activity != null && sk1Var.c) {
                st40 st40Var = (st40) sk1Var.b;
                Window window = activity.getWindow();
                ViewTreeObserver viewTreeObserver = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(st40Var);
                }
                sk1Var.c = false;
            }
            eu30 eu30Var = this.p;
            if (eu30Var != null) {
                eu30Var.n();
                this.p.e0();
                this.p = null;
            }
            this.q = null;
            this.r = null;
            this.o.Q();
            this.G = null;
            this.g = null;
            setOnClickListener(null);
            setOnTouchListener(null);
            if (this.v) {
                return;
            }
            g470.A.y.d(this);
            z0();
            this.v = true;
            if (!((Boolean) qb40.d.c.a(xa40.ta)).booleanValue()) {
                zvz.N("Destroying the WebView immediately...");
                s();
                return;
            }
            Activity activity2 = this.b.a;
            if (activity2 != null && activity2.isDestroyed()) {
                zvz.N("Destroying the WebView immediately...");
                s();
            } else {
                zvz.N("Initiating WebView self destruct sequence in 3...");
                zvz.N("Loading blank page in WebView, 2...");
                y0();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.gt40
    public final Activity e() {
        return this.b.a;
    }

    public final boolean e0() {
        boolean z;
        int iRound;
        int iRound2;
        DisplayMetrics displayMetrics = this.i;
        wt40 wt40Var = this.o;
        synchronized (wt40Var.e) {
            z = wt40Var.r;
        }
        if (z || this.o.k()) {
            sp50 sp50Var = ua40.f.a;
            int iRound3 = Math.round(displayMetrics.widthPixels / displayMetrics.density);
            int iRound4 = Math.round(displayMetrics.heightPixels / displayMetrics.density);
            Activity activity = this.b.a;
            if (activity == null || activity.getWindow() == null) {
                iRound = iRound3;
                iRound2 = iRound4;
            } else {
                m170 m170Var = g470.A.c;
                int[] iArrM = m170.m(activity);
                iRound = Math.round(iArrM[0] / displayMetrics.density);
                iRound2 = Math.round(iArrM[1] / displayMetrics.density);
            }
            int i = this.S;
            if (i != iRound3 || this.R != iRound4 || this.T != iRound || this.U != iRound2) {
                boolean z2 = (i == iRound3 && this.R == iRound4) ? false : true;
                this.S = iRound3;
                this.R = iRound4;
                this.T = iRound;
                this.U = iRound2;
                new f000((Object) this, (Object) "", (byte) 12).R(iRound3, iRound4, iRound, iRound2, displayMetrics.density, this.W.getDefaultDisplay().getRotation());
                return z2;
            }
        }
        return false;
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (z()) {
            zvz.Y("#004 The webview is destroyed. Ignoring action.", null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        if (!((Boolean) qb40.d.c.a(xa40.ua)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.evaluateJavascript(str, valueCallback);
        } else {
            qp40.f.a(new c86((Object) this, (Object) str, (Object) valueCallback, (byte) 16));
        }
    }

    @Override // defpackage.gt40
    public final int f() {
        return getMeasuredHeight();
    }

    @Override // defpackage.pq30
    public final void f0() {
        wt40 wt40Var = this.o;
        if (wt40Var != null) {
            wt40Var.f0();
        }
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                try {
                    if (!this.v) {
                        this.o.Q();
                        g470.A.y.d(this);
                        z0();
                        l0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            super.finalize();
        } catch (Throwable th2) {
            super.finalize();
            throw th2;
        }
    }

    @Override // defpackage.tv60
    public final synchronized void g() {
        tv60 tv60Var = this.g;
        if (tv60Var != null) {
            tv60Var.g();
        }
    }

    public final synchronized void g0() {
        try {
            fp50 fp50Var = this.k;
            if (fp50Var != null && fp50Var.m0) {
                zvz.R("Disabling hardware acceleration on an overlay.");
                synchronized (this) {
                    try {
                        if (!this.x) {
                            setLayerType(1, null);
                        }
                        this.x = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            if (this.w || this.s.b()) {
                zvz.R("Enabling hardware acceleration on an overlay.");
                synchronized (this) {
                    try {
                        if (this.x) {
                            setLayerType(0, null);
                        }
                        this.x = false;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            zvz.R("Enabling hardware acceleration on an AdView.");
            synchronized (this) {
                try {
                    if (this.x) {
                        setLayerType(0, null);
                    }
                    this.x = false;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return;
        } catch (Throwable th4) {
            throw th4;
        }
        throw th4;
    }

    @Override // defpackage.gt40
    public final int h() {
        return getMeasuredWidth();
    }

    @Override // defpackage.gt40
    public final lpi h0() {
        lb40 lb40Var = this.e;
        return lb40Var == null ? f660.c : (a660) ha50.i(a660.r(f660.c), ((Long) bc40.c.e()).longValue(), TimeUnit.MILLISECONDS, lb40Var.c);
    }

    @Override // defpackage.gt40
    public final synchronized hg50 i0() {
        return this.r;
    }

    @Override // defpackage.gt40
    public final g620 j() {
        return this.h;
    }

    @Override // defpackage.gt40
    public final synchronized void j0(boolean z) {
        if (z) {
            try {
                setBackgroundColor(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        eu30 eu30Var = this.p;
        if (eu30Var != null) {
            qj60 qj60Var = eu30Var.m;
            if (z) {
                qj60Var.setBackgroundColor(0);
            } else {
                qj60Var.setBackgroundColor(-16777216);
            }
        }
    }

    @Override // defpackage.gt40
    public final void k0() {
        if (this.J == null) {
            f000 f000Var = this.M;
            shj.b0((cb40) f000Var.d, this.K, "aes2");
            za40 za40VarD = cb40.d();
            this.J = za40VarD;
            ((HashMap) f000Var.c).put("native:view_show", za40VarD);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.f.b);
        c("onshow", map);
    }

    @Override // defpackage.ih40
    public final void l(String str) {
        Q(str);
    }

    public final synchronized void l0() {
        if (this.P) {
            return;
        }
        this.P = true;
        g470.A.g.j.decrementAndGet();
    }

    @Override // android.webkit.WebView, defpackage.gt40
    public final synchronized void loadData(String str, String str2, String str3) {
        if (z()) {
            zvz.W("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadData(str, str2, str3);
        }
    }

    @Override // android.webkit.WebView, defpackage.gt40
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (z()) {
            zvz.W("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    @Override // android.webkit.WebView, defpackage.gt40
    public final synchronized void loadUrl(String str) {
        if (z()) {
            zvz.W("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            m170.l.post(new d660(this, str, (byte) 27));
        } catch (Throwable th) {
            g470.A.g.h("AdWebViewImpl.loadUrl", th);
            zvz.X("Could not call loadUrl. ", th);
        }
    }

    @Override // defpackage.gt40
    public final f000 m() {
        return this.M;
    }

    @Override // defpackage.gt40
    public final synchronized lg50 m0() {
        return this.q;
    }

    @Override // defpackage.ih40
    public final void n(String str, JSONObject jSONObject) {
        a(str, jSONObject.toString());
    }

    @Override // defpackage.gt40
    public final hp50 n0() {
        return this.l;
    }

    @Override // defpackage.gt40
    public final VersionInfoParcel o() {
        return this.f;
    }

    @Override // defpackage.gt40
    public final synchronized zn50 o0() {
        return this.G;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            boolean z = true;
            if (!z()) {
                sk1 sk1Var = this.Q;
                sk1Var.d = true;
                if (sk1Var.e) {
                    sk1Var.d();
                }
            }
            if (this.y1) {
                onResume();
                this.y1 = false;
            }
            boolean z2 = this.C;
            wt40 wt40Var = this.o;
            if (wt40Var == null || !wt40Var.k()) {
                z = z2;
            } else {
                if (!this.D) {
                    synchronized (this.o.e) {
                    }
                    synchronized (this.o.e) {
                    }
                    this.D = true;
                }
                e0();
            }
            q0(z);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        wt40 wt40Var;
        View decorView;
        synchronized (this) {
            try {
                if (!z()) {
                    sk1 sk1Var = this.Q;
                    sk1Var.d = false;
                    Activity activity = (Activity) sk1Var.a;
                    if (activity != null && sk1Var.c) {
                        st40 st40Var = (st40) sk1Var.b;
                        Window window = activity.getWindow();
                        ViewTreeObserver viewTreeObserver = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            viewTreeObserver.removeOnGlobalLayoutListener(st40Var);
                        }
                        sk1Var.c = false;
                    }
                }
                super.onDetachedFromWindow();
                if (this.D && (wt40Var = this.o) != null && wt40Var.k() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    synchronized (this.o.e) {
                    }
                    synchronized (this.o.e) {
                    }
                    this.D = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        q0(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) qb40.d.c.a(xa40.Ia)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            m170 m170Var = g470.A.c;
            m170.p(getContext(), intent);
        } catch (ActivityNotFoundException e) {
            zvz.R("Couldn't find an Activity to view url/mimetype: " + str + " / " + str4);
            g470.A.g.h("AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)), e);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (z()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > 0.0f && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < 0.0f && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > 0.0f && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zE0 = e0();
        eu30 eu30VarA0 = a0();
        if (eu30VarA0 != null && zE0 && eu30VarA0.n) {
            eu30VarA0.n = false;
            eu30VarA0.e.k0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0079 A[Catch: all -> 0x000f, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000a, B:11:0x0012, B:13:0x0018, B:15:0x001c, B:20:0x0027, B:25:0x002f, B:27:0x0041, B:30:0x0046, B:32:0x004d, B:36:0x0057, B:39:0x005c, B:42:0x006d, B:50:0x0085, B:44:0x0074, B:47:0x0079, B:55:0x0095, B:57:0x00a7, B:60:0x00ac, B:62:0x00c9, B:64:0x00d1, B:63:0x00cd, B:67:0x00d6, B:69:0x00dc, B:72:0x00e7, B:81:0x010b, B:83:0x0112, B:87:0x0119, B:89:0x012b, B:91:0x0139, B:95:0x0146, B:98:0x014b, B:100:0x0191, B:101:0x0194, B:103:0x019b, B:108:0x01a8, B:110:0x01ae, B:111:0x01b1, B:113:0x01b5, B:114:0x01be, B:117:0x01c9), top: B:122:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        cu40 cu40Var;
        byte b;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (z()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.w && (b = (cu40Var = this.s).a) != 0) {
            if (b == 5) {
                super.onMeasure(i, i2);
                return;
            }
            if (b == 4) {
                if (((Boolean) qb40.d.c.a(xa40.N3)).booleanValue()) {
                    super.onMeasure(i, i2);
                    return;
                }
                ut40 ut40VarQ = q();
                float fC = ut40VarQ != null ? ut40VarQ.c() : 0.0f;
                if (fC == 0.0f) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                float f = size2 * fC;
                int i7 = (int) (size / fC);
                if (size2 != 0) {
                    i3 = (int) f;
                    if (size == 0) {
                        i6 = size;
                    } else if (i3 != 0) {
                        i7 = (int) (i3 / fC);
                        i4 = size2;
                        i5 = i3;
                        i6 = i5;
                    }
                    i4 = size2;
                    i5 = i3;
                } else if (i7 != 0) {
                    i5 = (int) (i7 * fC);
                    i6 = size;
                    i4 = i7;
                } else {
                    size2 = 0;
                    i3 = (int) f;
                    if (size == 0) {
                        i6 = size;
                    } else if (i3 != 0) {
                        i7 = (int) (i3 / fC);
                        i4 = size2;
                        i5 = i3;
                        i6 = i5;
                    }
                    i4 = size2;
                    i5 = i3;
                }
                setMeasuredDimension(Math.min(i5, i6), Math.min(i7, i4));
                return;
            }
            if (b == 2) {
                if (((Boolean) qb40.d.c.a(xa40.S3)).booleanValue()) {
                    super.onMeasure(i, i2);
                    return;
                }
                c1("/contentHeight", new we40(this, (byte) 6));
                Q("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                float f2 = this.i.density;
                int size3 = View.MeasureSpec.getSize(i);
                int i8 = this.I;
                setMeasuredDimension(size3, i8 != -1 ? (int) (i8 * f2) : View.MeasureSpec.getSize(i2));
                return;
            }
            if (cu40Var.b()) {
                DisplayMetrics displayMetrics = this.i;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i);
            int size4 = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size5 = View.MeasureSpec.getSize(i2);
            int i9 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : Integer.MAX_VALUE;
            int i10 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
            cu40 cu40Var2 = this.s;
            boolean z = cu40Var2.c > i9 || cu40Var2.b > i10;
            if (((Boolean) qb40.d.c.a(xa40.h5)).booleanValue()) {
                cu40 cu40Var3 = this.s;
                float f3 = cu40Var3.c;
                float f4 = this.j;
                z &= f3 / f4 <= ((float) i9) / f4 && ((float) cu40Var3.b) / f4 <= ((float) i10) / f4;
            }
            if (!z) {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                if (!this.n) {
                    this.i1.b(fta.EMPTY_PERMISSION_LIST);
                    this.n = true;
                }
                cu40 cu40Var4 = this.s;
                setMeasuredDimension(cu40Var4.c, cu40Var4.b);
                return;
            }
            cu40 cu40Var5 = this.s;
            float f5 = cu40Var5.c;
            float f6 = this.j;
            zvz.W("Not enough space to show ad. Needs " + ((int) (f5 / f6)) + "x" + ((int) (cu40Var5.b / f6)) + " dp, but only has " + ((int) (size4 / f6)) + "x" + ((int) (size5 / f6)) + " dp.");
            if (getVisibility() != 8) {
                setVisibility(4);
            }
            setMeasuredDimension(0, 0);
            if (this.m) {
                return;
            }
            this.i1.b(fta.NOT_ALLOWED);
            this.m = true;
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.webkit.WebView, defpackage.gt40
    public final void onPause() {
        if (z()) {
            return;
        }
        try {
            super.onPause();
            if (((Boolean) qb40.d.c.a(xa40.hc)).booleanValue() && k130.b("MUTE_AUDIO")) {
                zvz.R("Muting webview");
                boolean z = h130.a;
                if (!k130.g.b()) {
                    throw k130.a();
                }
                h130.a(this).a.setAudioMuted(true);
            }
        } catch (Exception e) {
            zvz.U("Could not pause webview.", e);
            if (((Boolean) qb40.d.c.a(xa40.kc)).booleanValue()) {
                g470.A.g.h("AdWebViewImpl.onPause", e);
            }
        }
    }

    @Override // android.webkit.WebView, defpackage.gt40
    public final void onResume() {
        if (z()) {
            return;
        }
        try {
            super.onResume();
            if (((Boolean) qb40.d.c.a(xa40.hc)).booleanValue() && k130.b("MUTE_AUDIO")) {
                zvz.R("Unmuting webview");
                boolean z = h130.a;
                if (!k130.g.b()) {
                    throw k130.a();
                }
                h130.a(this).a.setAudioMuted(false);
            }
        } catch (Exception e) {
            zvz.U("Could not resume webview.", e);
            if (((Boolean) qb40.d.c.a(xa40.kc)).booleanValue()) {
                g470.A.g.h("AdWebViewImpl.onResume", e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:26:0x003d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0042 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:27:0x003e, B:29:0x0042, B:32:0x0048), top: B:59:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x004c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0050  */
    /* JADX WARN: Code duplicated, block: B:41:0x0059  */
    /* JADX WARN: Code duplicated, block: B:47:0x0075  */
    /* JADX WARN: Code duplicated, block: B:49:0x007b  */
    /* JADX WARN: Code duplicated, block: B:59:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        x340 x340Var;
        lb40 lb40Var;
        zc40 zc40Var;
        boolean z2;
        boolean z3;
        if (((Boolean) qb40.d.c.a(xa40.v3)).booleanValue()) {
            wt40 wt40Var = this.o;
            synchronized (wt40Var.e) {
                z3 = wt40Var.t;
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (this.o.k()) {
            wt40 wt40Var2 = this.o;
            synchronized (wt40Var2.e) {
                z2 = wt40Var2.u;
            }
            if (!z2) {
                synchronized (this) {
                    zc40Var = this.E;
                    if (zc40Var != null) {
                        zc40Var.m(motionEvent);
                    }
                }
            } else if (z) {
                synchronized (this) {
                    try {
                        zc40Var = this.E;
                        if (zc40Var != null) {
                            zc40Var.m(motionEvent);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                x340Var = this.c;
                if (x340Var != null) {
                    x340Var.b.e(motionEvent);
                }
                lb40Var = this.e;
                if (lb40Var != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getEventTime() > lb40Var.a.getEventTime()) {
                        lb40Var.a = MotionEvent.obtain(motionEvent);
                    } else if (motionEvent.getAction() == 0 && motionEvent.getEventTime() > lb40Var.b.getEventTime()) {
                        lb40Var.b = MotionEvent.obtain(motionEvent);
                    }
                }
            }
        } else if (z) {
            synchronized (this) {
                zc40Var = this.E;
                if (zc40Var != null) {
                    zc40Var.m(motionEvent);
                }
            }
        } else {
            x340Var = this.c;
            if (x340Var != null) {
                x340Var.b.e(motionEvent);
            }
            lb40Var = this.e;
            if (lb40Var != null) {
                if (motionEvent.getAction() != 1) {
                    if (motionEvent.getAction() == 0) {
                        lb40Var.b = MotionEvent.obtain(motionEvent);
                    }
                } else if (motionEvent.getAction() == 0) {
                    lb40Var.b = MotionEvent.obtain(motionEvent);
                }
            }
        }
        if (z()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // defpackage.tv60
    public final synchronized void p() {
        tv60 tv60Var = this.g;
        if (tv60Var != null) {
            tv60Var.p();
        }
    }

    @Override // defpackage.o450
    public final void p0() {
        wt40 wt40Var = this.o;
        if (wt40Var != null) {
            wt40Var.p0();
        }
    }

    @Override // defpackage.gt40
    public final synchronized ut40 q() {
        return this.B;
    }

    public final void q0(boolean z) {
        HashMap map = new HashMap();
        map.put("isVisible", true != z ? "0" : "1");
        c("onAdVisibilityChanged", map);
    }

    @Override // defpackage.gt40
    public final gi40 r() {
        return null;
    }

    @Override // defpackage.gt40
    public final void r0(String str, hpk hpkVar) {
        wt40 wt40Var = this.o;
        if (wt40Var != null) {
            synchronized (wt40Var.e) {
                try {
                    List<jf40> list = (List) wt40Var.d.get(str);
                    if (list == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (jf40 jf40Var : list) {
                        if (jf40Var instanceof gh40) {
                            if (((gh40) jf40Var).b.equals((jf40) hpkVar.c)) {
                                arrayList.add(jf40Var);
                            }
                        }
                    }
                    list.removeAll(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized void s() {
        zvz.N("Destroying WebView!");
        l0();
        m170.l.post(new qt40(this, (byte) 1));
    }

    @Override // defpackage.gt40
    public final void s0() {
        setBackgroundColor(0);
    }

    @Override // android.webkit.WebView, defpackage.gt40
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof wt40) {
            this.o = (wt40) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (z()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e) {
            zvz.U("Could not stop loading webview.", e);
        }
    }

    @Override // defpackage.gt40
    public final void t0(long j, boolean z) {
        HashMap map = new HashMap(2);
        map.put("success", true != z ? "0" : "1");
        map.put("duration", Long.toString(j));
        c("onCacheAccessComplete", map);
    }

    @Override // defpackage.gt40
    public final synchronized void u0(cu40 cu40Var) {
        this.s = cu40Var;
        requestLayout();
    }

    @Override // defpackage.gt40
    public final boolean v0() {
        return false;
    }

    @Override // defpackage.gt40
    public final void w(int i, boolean z, boolean z2) {
        wt40 wt40Var = this.o;
        pt40 pt40Var = wt40Var.b;
        st40 st40Var = pt40Var.b;
        boolean zG = wt40.G(st40Var.J(), pt40Var);
        boolean z3 = true;
        if (!zG && z2) {
            z3 = false;
        }
        wt40Var.q0(new AdOverlayInfoParcel(zG ? null : wt40Var.f, wt40Var.g, wt40Var.v, pt40Var, z, i, st40Var.f, z3 ? null : wt40Var.l, wt40.y(pt40Var) ? wt40Var.G : null));
    }

    @Override // defpackage.gt40
    public final synchronized void w0(hg50 hg50Var) {
        this.r = hg50Var;
    }

    @Override // defpackage.gt40
    public final synchronized void x(int i) {
        eu30 eu30Var = this.p;
        if (eu30Var != null) {
            eu30Var.b4(i);
        }
    }

    @Override // defpackage.gt40
    public final synchronized void x0(boolean z) {
        eu30 eu30Var;
        int i = this.H + (true != z ? -1 : 1);
        this.H = i;
        if (i > 0 || (eu30Var = this.p) == null) {
            return;
        }
        synchronized (eu30Var.o) {
            try {
                eu30Var.r = true;
                o340 o340Var = eu30Var.q;
                if (o340Var != null) {
                    rp50 rp50Var = m170.l;
                    rp50Var.removeCallbacks(o340Var);
                    rp50Var.post(eu30Var.q);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void y0() {
        try {
            m170.l.post(new qt40(this, (byte) 0));
        } catch (Throwable th) {
            g470.A.g.h("AdWebViewImpl.loadUrlUnsafe", th);
            zvz.X("Could not call loadUrl in destroy(). ", th);
        }
    }

    @Override // defpackage.gt40
    public final synchronized boolean z() {
        return this.v;
    }

    public final synchronized void z0() {
        try {
            HashMap map = this.V;
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((ds40) it.next()).release();
                }
            }
            this.V = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.gt40
    public final View K() {
        return this;
    }

    @Override // defpackage.gt40
    public final WebView u() {
        return this;
    }

    @Override // defpackage.gt40
    public final void v(int i) {
    }
}
