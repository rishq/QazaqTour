package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1f implements gjf {
    protected final o1f zaa;
    private final Context zab;
    private final String zac;
    private final jc2 zad;
    private final fi1 zae;
    private final oh1 zaf;
    private final ti1 zag;
    private final Looper zah;
    private final int zai;
    private final n1f zaj;
    private final f9x zak;

    public k1f(Context context, Activity activity, fi1 fi1Var, oh1 oh1Var, j1f j1fVar) {
        String apiFallbackAttributionTag;
        cn1.y(context, "Null context is not permitted.");
        cn1.y(fi1Var, "Api must not be null.");
        cn1.y(j1fVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        cn1.y(applicationContext, "The provided context did not have an application context.");
        this.zab = applicationContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            apiFallbackAttributionTag = i >= 30 ? k.c(context) : null;
        } else {
            apiFallbackAttributionTag = getApiFallbackAttributionTag(context);
        }
        this.zac = apiFallbackAttributionTag;
        this.zad = i >= 31 ? new jc2(context.getAttributionSource()) : null;
        this.zae = fi1Var;
        this.zaf = oh1Var;
        this.zah = j1fVar.b;
        ti1 ti1Var = new ti1(fi1Var, oh1Var, apiFallbackAttributionTag);
        this.zag = ti1Var;
        this.zaj = new jn30(this);
        o1f o1fVarD = o1f.d(applicationContext);
        this.zaa = o1fVarD;
        this.zai = o1fVarD.i.getAndIncrement();
        this.zak = j1fVar.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            g8i g8iVarB = q7i.b(activity);
            zm30 zm30Var = (zm30) g8iVarB.p(zm30.class, "ConnectionlessLifecycleHelper");
            zm30Var = zm30Var == null ? new zm30(g8iVarB, o1fVarD, GoogleApiAvailability.getInstance()) : zm30Var;
            zm30Var.g.add(ti1Var);
            o1fVarD.e(zm30Var);
        }
        ap30 ap30Var = o1fVarD.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(7, this));
    }

    public final void a(int i, n33 n33Var) {
        boolean z = true;
        if (!n33Var.j && !((Boolean) BasePendingResult.k.get()).booleanValue()) {
            z = false;
        }
        n33Var.j = z;
        o1f o1fVar = this.zaa;
        o1fVar.getClass();
        sn30 sn30Var = new sn30(new go30(i, n33Var), o1fVar.j.get(), this);
        ap30 ap30Var = o1fVar.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(4, sn30Var));
    }

    public n1f asGoogleApiClient() {
        return this.zaj;
    }

    public final w470 b(int i, gey geyVar) {
        hey heyVar = new hey();
        f9x f9xVar = this.zak;
        o1f o1fVar = this.zaa;
        o1fVar.getClass();
        o1fVar.b(heyVar, geyVar.zab(), this);
        sn30 sn30Var = new sn30(new lo30(i, geyVar, heyVar, f9xVar), o1fVar.j.get(), this);
        ap30 ap30Var = o1fVar.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(4, sn30Var));
        return heyVar.a;
    }

    public iq4 createClientSettingsBuilder() {
        iq4 iq4Var = new iq4();
        Set set = Collections.EMPTY_SET;
        o52 o52Var = iq4Var.a;
        if (o52Var == null) {
            o52Var = new o52(0);
            iq4Var.a = o52Var;
        }
        o52Var.addAll(set);
        Context context = this.zab;
        iq4Var.c = context.getClass().getName();
        iq4Var.b = context.getPackageName();
        return iq4Var;
    }

    public Task<Boolean> disconnectService() {
        o1f o1fVar = this.zaa;
        o1fVar.getClass();
        an30 an30Var = new an30(getApiKey());
        ap30 ap30Var = o1fVar.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(14, an30Var));
        return an30Var.b.a;
    }

    public <TResult, A extends mh1> Task<TResult> doBestEffortWrite(gey geyVar) {
        return b(2, geyVar);
    }

    public <TResult, A extends mh1> Task<TResult> doRead(gey geyVar) {
        return b(0, geyVar);
    }

    @Deprecated
    public <A extends mh1, T extends jps, U extends vc10> Task<Void> doRegisterEventListener(T t, U u) {
        cn1.x(t);
        cn1.x(u);
        cn1.y(t.a.b, "Listener has already been released.");
        cn1.y(u.a, "Listener has already been released.");
        cn1.o("Listener registration and unregistration methods must be constructed with the same ListenerHolder.", al6.o0(t.a.b, u.a));
        return this.zaa.g(this, t, u, hl30.c);
    }

    public Task<Boolean> doUnregisterEventListener(rpi rpiVar, int i) {
        cn1.y(rpiVar, "Listener key cannot be null.");
        o1f o1fVar = this.zaa;
        o1fVar.getClass();
        hey heyVar = new hey();
        o1fVar.b(heyVar, i, this);
        sn30 sn30Var = new sn30(new jo30(rpiVar, heyVar), o1fVar.j.get(), this);
        ap30 ap30Var = o1fVar.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(13, sn30Var));
        return heyVar.a;
    }

    public <TResult, A extends mh1> Task<TResult> doWrite(gey geyVar) {
        return b(1, geyVar);
    }

    public String getApiFallbackAttributionTag(Context context) {
        return null;
    }

    @Override // defpackage.gjf
    public final ti1 getApiKey() {
        return this.zag;
    }

    public oh1 getApiOptions() {
        return this.zaf;
    }

    public Context getApplicationContext() {
        return this.zab;
    }

    public String getContextAttributionTag() {
        return this.zac;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    public Looper getLooper() {
        return this.zah;
    }

    public <L> tpi registerListener(L l, String str) {
        return o41.q(this.zah, l, str);
    }

    public final int zab() {
        return this.zai;
    }

    public final xn30 zac(Context context, Handler handler) {
        iq4 iq4VarCreateClientSettingsBuilder = createClientSettingsBuilder();
        return new xn30(context, handler, new jq4(iq4VarCreateClientSettingsBuilder.b, iq4VarCreateClientSettingsBuilder.c, iq4VarCreateClientSettingsBuilder.a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final qh1 zaf(Looper looper, hn30 hn30Var) {
        iq4 iq4VarCreateClientSettingsBuilder = createClientSettingsBuilder();
        jq4 jq4Var = new jq4(iq4VarCreateClientSettingsBuilder.b, iq4VarCreateClientSettingsBuilder.c, iq4VarCreateClientSettingsBuilder.a);
        qh1 qh1VarBuildClient = this.zae.a.buildClient(this.zab, looper, jq4Var, (Object) this.zaf, (l1f) hn30Var, (m1f) hn30Var);
        jc2 jc2Var = this.zad;
        if (jc2Var != null && (qh1VarBuildClient instanceof m33)) {
            ((m33) qh1VarBuildClient).setAttributionSourceWrapper(jc2Var);
            return qh1VarBuildClient;
        }
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (qh1VarBuildClient instanceof m33)) {
            ((m33) qh1VarBuildClient).setAttributionTag(contextAttributionTag);
        }
        return qh1VarBuildClient;
    }

    public <A extends mh1, T extends n33> T doBestEffortWrite(T t) {
        a(2, t);
        return t;
    }

    public <A extends mh1, T extends n33> T doRead(T t) {
        a(0, t);
        return t;
    }

    public <A extends mh1, T extends n33> T doWrite(T t) {
        a(1, t);
        return t;
    }

    public <A extends mh1> Task<Void> doRegisterEventListener(aqs aqsVar) {
        cn1.x(aqsVar);
        cn1.y(aqsVar.a.a.b, "Listener has already been released.");
        vn30 vn30Var = aqsVar.b;
        cn1.y(vn30Var.a, "Listener has already been released.");
        return this.zaa.g(this, aqsVar.a, vn30Var, hl30.d);
    }

    public Task<Boolean> doUnregisterEventListener(rpi rpiVar) {
        return doUnregisterEventListener(rpiVar, 0);
    }
}
