package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.KeyEvent;
import android.view.autofill.AutofillManager;
import android.webkit.WebSettings;
import androidx.fragment.app.q;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i81 extends unh implements Function0 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ String i;
    public final /* synthetic */ KeyEvent.Callback j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(bwq bwqVar, Function0 function0, fwq fwqVar, String str, huh huhVar) {
        super(0);
        this.j = bwqVar;
        this.k = function0;
        this.l = fwqVar;
        this.i = str;
        this.m = huhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        Object obj = this.m;
        Object obj2 = this.l;
        String str = this.i;
        Object obj3 = this.k;
        KeyEvent.Callback callback = this.j;
        switch (b) {
            case 0:
                ((bwq) callback).n((Function0) obj3, (fwq) obj2, str, (huh) obj);
                return Unit.a;
            default:
                si30 si30Var = si30.a;
                si30.c(d6e.B("Creating ", tos.a.b(nl30.class).A(), " for WebSDK access."), null, 0, 6);
                zk30 zk30Var = zk30.b;
                Activity activity = (Activity) callback;
                Context applicationContext = activity.getApplicationContext();
                applicationContext.getClass();
                zk30.j = applicationContext;
                pi30 pi30Var = pi30.b;
                Activity activityM = pi30.m();
                if (activityM == null) {
                    q qVar = (q) obj3;
                    if (qVar == null) {
                        qVar = null;
                    }
                    if (qVar != null) {
                        activity = qVar;
                    }
                } else {
                    activity = activityM;
                }
                si30.c("Using activity for web view: " + activity, null, 1, 2);
                Context context = zk30.j;
                if (context == null) {
                    Intrinsics.l("appContext");
                    throw null;
                }
                zk30.i = new MutableContextWrapper(context);
                zk30.k = new WeakReference(activity);
                zk30.V = System.currentTimeMillis();
                zk30 zk30Var2 = zk30.b;
                MutableContextWrapper mutableContextWrapper = zk30.i;
                if (mutableContextWrapper == null) {
                    Intrinsics.l("webViewContextWrapper");
                    throw null;
                }
                nl30 nl30Var = new nl30(mutableContextWrapper, str, (Map) obj2, (zk30) obj);
                nl30Var.setImportantForAutofill(8);
                MutableContextWrapper mutableContextWrapper2 = zk30.i;
                if (mutableContextWrapper2 == null) {
                    Intrinsics.l("webViewContextWrapper");
                    throw null;
                }
                AutofillManager autofillManager = (AutofillManager) mutableContextWrapper2.getSystemService(AutofillManager.class);
                MutableContextWrapper mutableContextWrapper3 = zk30.i;
                if (mutableContextWrapper3 == null) {
                    Intrinsics.l("webViewContextWrapper");
                    throw null;
                }
                si30.c("AutofillManager (" + autofillManager + ") context used: " + mutableContextWrapper3.getBaseContext(), ezw.DEBUG, 0, 4);
                zk30Var2.getClass();
                zk30.h = nl30Var;
                MutableContextWrapper mutableContextWrapper4 = zk30.i;
                if (mutableContextWrapper4 == null) {
                    Intrinsics.l("webViewContextWrapper");
                    throw null;
                }
                mutableContextWrapper4.setBaseContext(activity);
                zk30.k = new WeakReference(activity);
                nl30 nl30VarU = zk30.u();
                try {
                    if (k130.b("ALGORITHMIC_DARKENING")) {
                        WebSettings settings = nl30VarU.getSettings();
                        if (!k130.b.b()) {
                            throw k130.a();
                        }
                        x030.a(settings).l();
                    }
                } catch (Throwable th) {
                    si30 si30Var2 = si30.a;
                    si30.c(rr4.l("Algorithmic darkening not supported: ", th.getMessage()), ezw.WARNING, 0, 4);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(Activity activity, q qVar, String str, Map map, zk30 zk30Var) {
        super(0);
        this.j = activity;
        this.k = qVar;
        this.i = str;
        this.l = map;
        this.m = zk30Var;
    }
}
