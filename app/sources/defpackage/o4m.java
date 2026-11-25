package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.speech.tts.UtteranceProgressListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o4m extends UtteranceProgressListener {
    public final /* synthetic */ p4m a;

    public o4m(p4m p4mVar) {
        this.a = p4mVar;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        p4m p4mVar = this.a;
        if (Intrinsics.f(str, p4mVar.d)) {
            p4mVar.d = null;
            AudioManager audioManager = (AudioManager) p4mVar.f.getValue();
            if (audioManager != null) {
                Object value = p4mVar.h.getValue();
                value.getClass();
                audioManager.abandonAudioFocusRequest((AudioFocusRequest) value);
            }
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str, int i) {
        p4m p4mVar = this.a;
        tfj.h(p4mVar.b, "NavigatorAudioAlertPlayer", "onError: utteranceId=" + str + ", errorCode=" + i, null, null, null, 28);
        if (Intrinsics.f(str, p4mVar.d)) {
            p4mVar.d = null;
            AudioManager audioManager = (AudioManager) p4mVar.f.getValue();
            if (audioManager != null) {
                Object value = p4mVar.h.getValue();
                value.getClass();
                audioManager.abandonAudioFocusRequest((AudioFocusRequest) value);
            }
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        p4m p4mVar = this.a;
        if (Intrinsics.f(str, p4mVar.d)) {
            p4mVar.d = null;
            AudioManager audioManager = (AudioManager) p4mVar.f.getValue();
            if (audioManager != null) {
                Object value = p4mVar.h.getValue();
                value.getClass();
                audioManager.abandonAudioFocusRequest((AudioFocusRequest) value);
            }
        }
    }
}
