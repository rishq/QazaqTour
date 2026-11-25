package defpackage;

import android.speech.tts.TextToSpeech;
import java.util.Locale;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nc2 implements TextToSpeech.OnInitListener {
    public final /* synthetic */ els a;
    public final /* synthetic */ Locale b;
    public final /* synthetic */ lng c;
    public final /* synthetic */ d74 d;

    public nc2(els elsVar, Locale locale, lng lngVar, d74 d74Var) {
        this.a = elsVar;
        this.b = locale;
        this.c = lngVar;
        this.d = d74Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i) {
        boolean z;
        TextToSpeech textToSpeech;
        Locale locale = this.b;
        els elsVar = this.a;
        if (i != 0 || (textToSpeech = (TextToSpeech) elsVar.b) == null) {
            z = false;
        } else {
            int iIsLanguageAvailable = textToSpeech.isLanguageAvailable(locale);
            z = true;
            if (iIsLanguageAvailable != 0 && iIsLanguageAvailable != 1 && iIsLanguageAvailable != 2) {
                z = false;
            }
        }
        lng lngVar = this.c;
        Object fctVar = null;
        tfj.i((tfj) lngVar.d, "NavigatorAudioAlertLanguageChecker", "TTS locale " + locale + " supported: " + z, null, 12);
        try {
            ect ectVar = gct.c;
            TextToSpeech textToSpeech2 = (TextToSpeech) elsVar.b;
            if (textToSpeech2 != null) {
                textToSpeech2.shutdown();
                fctVar = Unit.a;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h((tfj) lngVar.d, "NavigatorAudioAlertLanguageChecker", "isCurrentLanguageSupported: failed to shut down engine", thB, null, null, 24);
        }
        this.d.resumeWith(Boolean.valueOf(z));
    }
}
