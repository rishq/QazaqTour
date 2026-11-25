package defpackage;

import android.content.Context;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pfq {
    public final CoroutineContext a;
    public final Context b;
    public final jfv c;
    public final w7j d;
    public TextClassifier f;
    public final oil e = uq50.f();
    public final uhl g = b.d(null, vlf.t);
    public final Object h = new Object();

    public pfq(CoroutineContext coroutineContext, Context context, jfv jfvVar, w7j w7jVar) {
        this.a = coroutineContext;
        this.b = context;
        this.c = jfvVar;
        this.d = w7jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(CharSequence charSequence, long j, TextClassifier textClassifier, yk6 yk6Var) {
        nfq nfqVar;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        oil oilVar;
        TextClassification textClassificationClassifyText;
        long j3;
        CharSequence charSequence3;
        if (yk6Var instanceof nfq) {
            nfqVar = (nfq) yk6Var;
            int i = nfqVar.n;
            if ((i & Level.ALL_INT) != 0) {
                nfqVar.n = i - Level.ALL_INT;
            } else {
                nfqVar = new nfq(this, yk6Var);
            }
        } else {
            nfqVar = new nfq(this, yk6Var);
        }
        Object obj = nfqVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nfqVar.n;
        uhl uhlVar = this.g;
        oil oilVar2 = this.e;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                nfqVar.h = charSequence;
                nfqVar.i = textClassifier;
                nfqVar.j = oilVar2;
                j2 = j;
                nfqVar.k = j2;
                nfqVar.n = 1;
                if (oilVar2.a(nfqVar) != vo6Var) {
                    charSequence2 = charSequence;
                    textClassifier2 = textClassifier;
                    oilVar = oilVar2;
                }
                return vo6Var;
            }
            if (i2 == 1) {
                j2 = nfqVar.k;
                oilVar = nfqVar.j;
                textClassifier2 = (TextClassifier) nfqVar.i;
                charSequence2 = nfqVar.h;
                hzg.W(obj);
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = nfqVar.k;
                oilVar2 = nfqVar.j;
                textClassificationClassifyText = (TextClassification) nfqVar.i;
                charSequence3 = nfqVar.h;
                hzg.W(obj);
            }
            try {
                ((nqw) uhlVar).setValue(new iiy(charSequence3, j3, textClassificationClassifyText));
                Unit unit = Unit.a;
                return Unit.a;
            } finally {
                oilVar2.c(null);
            }
            iiy iiyVar = (iiy) ((nqw) uhlVar).getValue();
            if (iiyVar != null) {
                if (tny.b(j2, iiyVar.b) && Intrinsics.f(charSequence2, iiyVar.a)) {
                    Unit unit2 = Unit.a;
                    oilVar.c(null);
                    return unit2;
                }
            }
            Unit unit3 = Unit.a;
            oilVar.c(null);
            textClassificationClassifyText = textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, tny.f(j2), tny.e(j2)).setDefaultLocales(b()).build());
            nfqVar.h = charSequence2;
            nfqVar.i = textClassificationClassifyText;
            nfqVar.j = oilVar2;
            nfqVar.k = j2;
            nfqVar.n = 2;
            if (oilVar2.a(nfqVar) != vo6Var) {
                j3 = j2;
                charSequence3 = charSequence2;
                ((nqw) uhlVar).setValue(new iiy(charSequence3, j3, textClassificationClassifyText));
                Unit unit4 = Unit.a;
                return Unit.a;
            }
            return vo6Var;
        } catch (Throwable th) {
            oilVar.c(null);
            throw th;
        }
    }

    public final LocaleList b() {
        w7j w7jVar = this.d;
        if (w7jVar == null) {
            return new LocaleList(((u7j) gfq.a.l().b.get(0)).a);
        }
        ArrayList arrayList = new ArrayList(jz4.q(10, w7jVar));
        Iterator it = w7jVar.b.iterator();
        while (it.hasNext()) {
            arrayList.add(((u7j) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }

    public final Object c(CharSequence charSequence, long j, lwx lwxVar) {
        if (charSequence.length() == 0 || tny.c(j)) {
            return Unit.a;
        }
        return ln1.K0(this.a, new yz0(this, new b85((Object) this, (Object) charSequence, j, (Continuation) null, (byte) 3), null, (byte) 19), lwxVar);
    }
}
