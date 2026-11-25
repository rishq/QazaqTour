package defpackage;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zc2 {
    public final zrx a;
    public final Handler b;
    public v2b c;
    public pc2 d;
    public int f;
    public bd2 h;
    public float g = 1.0f;
    public byte e = 0;

    public zc2(Context context, Looper looper, v2b v2bVar) {
        this.a = u2j.J(new yc2(context, (byte) 0));
        this.c = v2bVar;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.a.get();
        AudioFocusRequest audioFocusRequest = this.h.f;
        audioFocusRequest.getClass();
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        v2b v2bVar = this.c;
        if (v2bVar != null) {
            v2bVar.h.h(34);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [xc2] */
    public final int c(int i, boolean z) {
        int i2;
        ad2 ad2Var;
        byte b = 0;
        if (i == 1 || (i2 = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b2 = this.e;
        if (z) {
            if (b2 != 2) {
                bd2 bd2Var = this.h;
                if (bd2Var == null) {
                    if (bd2Var == null) {
                        ad2Var = new ad2(b);
                        pc2 pc2Var = pc2.c;
                        ad2Var.c = i2;
                    } else {
                        ad2 ad2Var2 = new ad2(b);
                        ad2Var2.c = bd2Var.a;
                        ad2Var = ad2Var2;
                    }
                    pc2 pc2Var2 = this.d;
                    boolean z2 = pc2Var2 != null && pc2Var2.a == 1;
                    pc2Var2.getClass();
                    this.h = new bd2(ad2Var.c, new AudioManager.OnAudioFocusChangeListener() { // from class: xc2
                        @Override // android.media.AudioManager.OnAudioFocusChangeListener
                        public final void onAudioFocusChange(int i3) {
                            pc2 pc2Var3;
                            zc2 zc2Var = this.a;
                            zc2Var.getClass();
                            if (i3 == -3 || i3 == -2) {
                                if (i3 != -2 && ((pc2Var3 = zc2Var.d) == null || pc2Var3.a != 1)) {
                                    zc2Var.b(4);
                                    return;
                                }
                                v2b v2bVar = zc2Var.c;
                                if (v2bVar != null) {
                                    v2bVar.h.b(33, 0, 0).b();
                                }
                                zc2Var.b(3);
                                return;
                            }
                            if (i3 == -1) {
                                v2b v2bVar2 = zc2Var.c;
                                if (v2bVar2 != null) {
                                    v2bVar2.h.b(33, -1, 0).b();
                                }
                                zc2Var.a();
                                zc2Var.b(1);
                                return;
                            }
                            if (i3 != 1) {
                                cy3.q(i3, "Unknown focus change type: ", "AudioFocusManager");
                                return;
                            }
                            zc2Var.b(2);
                            v2b v2bVar3 = zc2Var.c;
                            if (v2bVar3 != null) {
                                v2bVar3.h.b(33, 1, 0).b();
                            }
                        }
                    }, this.b, pc2Var2, z2, true);
                }
                AudioManager audioManager = (AudioManager) this.a.get();
                AudioFocusRequest audioFocusRequest = this.h.f;
                audioFocusRequest.getClass();
                int iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
                if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
                    b(2);
                    return 1;
                }
                b(1);
                return -1;
            }
        } else {
            if (b2 == 1) {
                return -1;
            }
            if (b2 == 3) {
                return 0;
            }
        }
        return 1;
    }
}
