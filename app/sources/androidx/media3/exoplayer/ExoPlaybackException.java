package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.a;
import defpackage.ark;
import defpackage.ln1;
import defpackage.va20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ExoPlaybackException extends PlaybackException {
    public final byte d;
    public final String e;
    public final int f;
    public final a g;
    public final int h;
    public final ark i;
    public final boolean j;

    /* JADX WARN: Illegal instructions before constructor call */
    public ExoPlaybackException(int i, Exception exc, int i2, String str, int i3, a aVar, int i4, ark arkVar, boolean z) {
        String str2;
        int i5;
        a aVar2;
        String string;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            aVar2 = aVar;
            string = "Source error";
        } else if (i != 1) {
            string = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            aVar2 = aVar;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            aVar2 = aVar;
            sb.append(aVar2);
            sb.append(", format_supported=");
            sb.append(va20.B(i4));
            string = sb.toString();
        }
        this(TextUtils.isEmpty(null) ? string : string.concat(": null"), exc, i2, i, str2, i5, aVar2, i4, arkVar, SystemClock.elapsedRealtime(), z);
    }

    public final ExoPlaybackException a(ark arkVar) {
        String message = getMessage();
        String str = va20.a;
        return new ExoPlaybackException(message, getCause(), this.b, this.d, this.e, this.f, this.g, this.h, arkVar, this.c, this.j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExoPlaybackException(String str, Throwable th, int i, int i2, String str2, int i3, a aVar, int i4, ark arkVar, long j, boolean z) {
        super(str, th, i, j);
        Bundle bundle = Bundle.EMPTY;
        ln1.w(!z || i2 == 1);
        ln1.w(th != null || i2 == 3);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.g = aVar;
        this.h = i4;
        this.i = arkVar;
        this.j = z;
    }

    public ExoPlaybackException(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
