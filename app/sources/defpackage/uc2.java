package defpackage;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uc2 extends AudioDeviceCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ps00) obj).z();
                break;
            default:
                vl40 vl40Var = (vl40) obj;
                vl40Var.m(yx60.b((Context) vl40Var.d, (if50) vl40Var.j, (vo30) vl40Var.i));
                break;
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ps00 ps00Var = (ps00) obj;
                if (va20.m((AudioDeviceInfo) ps00Var.j, audioDeviceInfoArr)) {
                    ps00Var.j = null;
                }
                ps00Var.z();
                break;
            default:
                vl40 vl40Var = (vl40) obj;
                vo30 vo30Var = (vo30) vl40Var.i;
                int i = vi50.a;
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    if (Objects.equals(audioDeviceInfo, vo30Var)) {
                        vl40Var.i = null;
                        vl40Var.m(yx60.b((Context) vl40Var.d, (if50) vl40Var.j, (vo30) vl40Var.i));
                    }
                    break;
                }
                vl40Var.m(yx60.b((Context) vl40Var.d, (if50) vl40Var.j, (vo30) vl40Var.i));
                break;
        }
    }
}
