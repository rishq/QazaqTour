package defpackage;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ofq extends lwx implements Function2 {
    public oil h;
    public pfq i;
    public CharSequence j;
    public long k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ CharSequence n;
    public final /* synthetic */ long o;
    public final /* synthetic */ pfq p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofq(CharSequence charSequence, long j, pfq pfqVar, Continuation continuation) {
        super(2, continuation);
        this.n = charSequence;
        this.o = j;
        this.p = pfqVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ofq ofqVar = new ofq(this.n, this.o, this.p, continuation);
        ofqVar.m = obj;
        return ofqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ofq) create((TextClassifier) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long j;
        TextSelection textSelection;
        pfq pfqVar;
        CharSequence charSequence;
        oil oilVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.l;
        if (b == 0) {
            hzg.W(obj);
            TextClassifier textClassifier = (TextClassifier) this.m;
            long j2 = this.o;
            int iF = tny.f(j2);
            int iE = tny.e(j2);
            CharSequence charSequence2 = this.n;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence2, iF, iE);
            pfq pfqVar2 = this.p;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(pfqVar2.b());
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long jA = uny.a(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            if (i < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.k = jA;
                this.l = (byte) 2;
                if (pfqVar2.a(this.n, jA, textClassifier, this) != vo6Var) {
                    j = jA;
                }
            } else {
                oil oilVar2 = pfqVar2.e;
                this.m = textSelectionSuggestSelection;
                this.h = oilVar2;
                this.i = pfqVar2;
                this.j = charSequence2;
                this.k = jA;
                this.l = (byte) 1;
                if (oilVar2.a(this) != vo6Var) {
                    textSelection = textSelectionSuggestSelection;
                    pfqVar = pfqVar2;
                    charSequence = charSequence2;
                    oilVar = oilVar2;
                    j = jA;
                    TextClassification textClassification = textSelection.getTextClassification();
                    textClassification.getClass();
                    ((nqw) pfqVar.g).setValue(new iiy(charSequence, j, textClassification));
                    Unit unit = Unit.a;
                }
            }
            return vo6Var;
        }
        if (b == 1) {
            j = this.k;
            charSequence = this.j;
            pfqVar = this.i;
            oilVar = this.h;
            textSelection = (TextSelection) this.m;
            hzg.W(obj);
            try {
                TextClassification textClassification2 = textSelection.getTextClassification();
                textClassification2.getClass();
                ((nqw) pfqVar.g).setValue(new iiy(charSequence, j, textClassification2));
                Unit unit2 = Unit.a;
            } finally {
                oilVar.c(null);
            }
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.k;
            hzg.W(obj);
        }
        return new tny(j);
    }
}
