package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ee2 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ee2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ge2) ((fe2) obj).c).i.f(-1, new r82((byte) 15));
                break;
            default:
                audioTrack.equals(((o070) ((fe2) obj).c).p);
                break;
        }
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ge2) ((fe2) obj).c).i.f(-1, new r82((byte) 16));
                break;
            default:
                if (audioTrack.equals(((o070) ((fe2) obj).c).p)) {
                    ((o070) ((fe2) obj).c).M = true;
                    break;
                }
                break;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ge2) ((fe2) obj).c).i.f(-1, new r82((byte) 15));
                break;
            default:
                audioTrack.equals(((o070) ((fe2) obj).c).p);
                break;
        }
    }
}
