package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.speech.tts.TextToSpeech;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p4m {
    public final Context a;
    public final tfj b;
    public final AtomicInteger c;
    public volatile String d;
    public volatile TextToSpeech e;
    public final v2y f;
    public final v2y g;
    public final v2y h;
    public final o4m i;

    public p4m(tfj tfjVar, Context context) {
        tfjVar.getClass();
        this.a = context;
        this.b = tfjVar;
        final byte b = 0;
        this.c = new AtomicInteger(0);
        this.f = myh.b(new Function0(this) { // from class: l4m
            public final /* synthetic */ p4m c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                p4m p4mVar = this.c;
                switch (b2) {
                    case 0:
                        return (AudioManager) p4mVar.a.getSystemService(AudioManager.class);
                    default:
                        AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(3);
                        Object value = p4mVar.g.getValue();
                        value.getClass();
                        return builder.setAudioAttributes((AudioAttributes) value).build();
                }
            }
        });
        this.g = myh.b(new m4m(b));
        final byte b2 = 1;
        this.h = myh.b(new Function0(this) { // from class: l4m
            public final /* synthetic */ p4m c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                p4m p4mVar = this.c;
                switch (b3) {
                    case 0:
                        return (AudioManager) p4mVar.a.getSystemService(AudioManager.class);
                    default:
                        AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(3);
                        Object value = p4mVar.g.getValue();
                        value.getClass();
                        return builder.setAudioAttributes((AudioAttributes) value).build();
                }
            }
        });
        this.i = new o4m(this);
    }

    public final void a() {
        Object fctVar;
        this.d = null;
        TextToSpeech textToSpeech = this.e;
        if (textToSpeech != null) {
            try {
                ect ectVar = gct.c;
                textToSpeech.stop();
                textToSpeech.shutdown();
                fctVar = Unit.a;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                tfj.h(this.b, "NavigatorAudioAlertPlayer", "release: failed to release engine", thB, null, null, 24);
            }
        }
        this.e = null;
        this.d = null;
        AudioManager audioManager = (AudioManager) this.f.getValue();
        if (audioManager != null) {
            Object value = this.h.getValue();
            value.getClass();
            audioManager.abandonAudioFocusRequest((AudioFocusRequest) value);
        }
    }
}
