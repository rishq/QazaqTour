package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qfq {
    public static final bx9 a = new bx9(new ryp((byte) 9), (byte) 1);
    public static final ji5 b = new ji5((byte) 28);

    public static final void a(bjy bjyVar, Context context, boolean z, CharSequence charSequence, tny tnyVar, pfq pfqVar, Function1 function1) {
        if (charSequence == null || tnyVar == null || pfqVar == null) {
            function1.invoke(bjyVar);
            if (charSequence == null || tnyVar == null) {
                return;
            }
            syi.A(bjyVar, context, z, charSequence, tnyVar.a);
            return;
        }
        long j = tnyVar.a;
        Object obj = pfqVar.h;
        oil oilVar = pfqVar.e;
        TextClassification textClassification = null;
        if (oilVar.tryLock()) {
            iiy iiyVar = (iiy) ((nqw) pfqVar.g).getValue();
            TextClassification textClassification2 = (iiyVar != null && tny.b(j, iiyVar.b) && Intrinsics.f(charSequence, iiyVar.a)) ? iiyVar.c : null;
            oilVar.c(null);
            textClassification = textClassification2;
        }
        if (textClassification == null) {
            function1.invoke(bjyVar);
        } else {
            if (!textClassification.getActions().isEmpty()) {
                bjyVar.a.a(new rjy(obj, textClassification, 0));
            } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                bjyVar.a.a(new rjy(obj, textClassification, -1));
            }
            function1.invoke(bjyVar);
            List<RemoteAction> actions = textClassification.getActions();
            int size = actions.size();
            for (int i = 0; i < size; i++) {
                actions.get(i);
                if (i > 0) {
                    bjyVar.a.a(new rjy(obj, textClassification, i));
                }
            }
        }
        syi.A(bjyVar, context, z, charSequence, tnyVar.a);
    }

    public static final pfq b(jfv jfvVar, w7j w7jVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(430530635);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        CoroutineContext coroutineContext = (CoroutineContext) wceVar.n(a);
        boolean zH = ((((i & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.h(w7jVar)) || (i & 48) == 32) | wceVar.h(coroutineContext) | wceVar.h(context);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            b.getClass();
            objO0 = new pfq(coroutineContext, context, jfvVar, w7jVar);
            wceVar.R0(objO0);
        }
        pfq pfqVar = (pfq) objO0;
        wceVar.w(false);
        return pfqVar;
    }
}
