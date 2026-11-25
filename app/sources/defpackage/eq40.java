package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.internal.ads.zzazw;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eq40 extends fq40 implements TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {
    public static final HashMap t;
    public final pt40 d;
    public final mr40 e;
    public final boolean f;
    public int g;
    public int h;
    public MediaPlayer i;
    public Uri j;
    public int k;
    public int l;
    public int m;
    public kr40 n;
    public final boolean o;
    public int p;
    public iq40 q;
    public boolean r;
    public Integer s;

    static {
        HashMap map = new HashMap();
        t = map;
        map.put(-1004, "MEDIA_ERROR_IO");
        map.put(-1007, "MEDIA_ERROR_MALFORMED");
        map.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
        map.put(-110, "MEDIA_ERROR_TIMED_OUT");
        map.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        map.put(100, "MEDIA_ERROR_SERVER_DIED");
        map.put(1, "MEDIA_ERROR_UNKNOWN");
        map.put(1, "MEDIA_INFO_UNKNOWN");
        map.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        map.put(701, "MEDIA_INFO_BUFFERING_START");
        map.put(702, "MEDIA_INFO_BUFFERING_END");
        map.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        map.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        map.put(802, "MEDIA_INFO_METADATA_UPDATE");
        map.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
        map.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
    }

    public eq40(Context context, pt40 pt40Var, boolean z, boolean z2, mr40 mr40Var) {
        super(context);
        this.g = 0;
        this.h = 0;
        this.r = false;
        this.s = null;
        setSurfaceTextureListener(this);
        this.d = pt40Var;
        this.e = mr40Var;
        this.o = z;
        this.f = z2;
        mr40Var.a(this);
    }

    public final void D() {
        SurfaceTexture surfaceTexture;
        zvz.N("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture2 = getSurfaceTexture();
        if (this.j == null || surfaceTexture2 == null) {
            return;
        }
        E(false);
        try {
            ypu ypuVar = g470.A.s;
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.i = mediaPlayer;
            mediaPlayer.setOnBufferingUpdateListener(this);
            this.i.setOnCompletionListener(this);
            this.i.setOnErrorListener(this);
            this.i.setOnInfoListener(this);
            this.i.setOnPreparedListener(this);
            this.i.setOnVideoSizeChangedListener(this);
            this.m = 0;
            if (this.o) {
                kr40 kr40Var = new kr40(getContext());
                this.n = kr40Var;
                int width = getWidth();
                int height = getHeight();
                kr40Var.n = width;
                kr40Var.m = height;
                kr40Var.p = surfaceTexture2;
                this.n.start();
                kr40 kr40Var2 = this.n;
                if (kr40Var2.p == null) {
                    surfaceTexture = null;
                } else {
                    try {
                        kr40Var2.u.await();
                    } catch (InterruptedException unused) {
                    }
                    surfaceTexture = kr40Var2.o;
                }
                if (surfaceTexture != null) {
                    surfaceTexture2 = surfaceTexture;
                } else {
                    this.n.b();
                    this.n = null;
                }
            }
            this.i.setDataSource(getContext(), this.j);
            this.i.setSurface(new Surface(surfaceTexture2));
            this.i.setAudioStreamType(3);
            this.i.setScreenOnWhilePlaying(true);
            this.i.prepareAsync();
            F(1);
        } catch (IOException e) {
            e = e;
            zvz.X("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.j)), e);
            onError(this.i, 1, 0);
        } catch (IllegalArgumentException e2) {
            e = e2;
            zvz.X("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.j)), e);
            onError(this.i, 1, 0);
        } catch (IllegalStateException e3) {
            e = e3;
            zvz.X("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.j)), e);
            onError(this.i, 1, 0);
        }
    }

    public final void E(boolean z) {
        zvz.N("AdMediaPlayerView release");
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.b();
            this.n = null;
        }
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.i.release();
            this.i = null;
            F(0);
            if (z) {
                this.h = 0;
            }
        }
    }

    public final void F(int i) {
        nr40 nr40Var = this.c;
        mr40 mr40Var = this.e;
        if (i == 3) {
            mr40Var.b();
            nr40Var.d = true;
            nr40Var.a();
        } else if (this.g == 3) {
            mr40Var.m = false;
            nr40Var.d = false;
            nr40Var.a();
        }
        this.g = i;
    }

    public final boolean G() {
        int i;
        return (this.i == null || (i = this.g) == -1 || i == 0 || i == 1) ? false : true;
    }

    @Override // defpackage.fq40
    public final int i() {
        if (G()) {
            return this.i.getCurrentPosition();
        }
        return 0;
    }

    @Override // defpackage.fq40
    public final int j() {
        if (G()) {
            return this.i.getMetrics().getInt("android.media.mediaplayer.dropped");
        }
        return -1;
    }

    @Override // defpackage.fq40
    public final int k() {
        if (G()) {
            return this.i.getDuration();
        }
        return -1;
    }

    @Override // defpackage.fq40
    public final int l() {
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // defpackage.fq40
    public final int m() {
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // defpackage.fq40
    public final long o() {
        if (this.s != null) {
            return (p() * ((long) this.m)) / 100;
        }
        return -1L;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.m = i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        zvz.N("AdMediaPlayerView completion");
        F(5);
        this.h = 5;
        m170.l.post(new cq40(this, (byte) 0));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = t;
        String str = (String) map.get(numValueOf);
        String str2 = (String) map.get(Integer.valueOf(i2));
        zvz.W("AdMediaPlayerView MediaPlayer error: " + str + ServerSentEventKt.COLON + str2);
        F(-1);
        this.h = -1;
        m170.l.post(new c86(this, str, str2, false, (byte) 15));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = t;
        zvz.N("AdMediaPlayerView MediaPlayer info: " + ((String) map.get(numValueOf)) + ServerSentEventKt.COLON + ((String) map.get(Integer.valueOf(i2))));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int defaultSize = View.getDefaultSize(this.k, i);
        int defaultSize2 = View.getDefaultSize(this.l, i2);
        if (this.k > 0 && this.l > 0 && this.n == null) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                if (mode == 1073741824) {
                    i6 = (this.l * size) / this.k;
                    if (mode2 == Integer.MIN_VALUE || i6 <= size2) {
                        defaultSize2 = i6;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                } else {
                    i3 = this.k;
                    if (mode2 == 1073741824) {
                        i5 = (i3 * size2) / this.l;
                        if (mode != Integer.MIN_VALUE && i5 > size) {
                            defaultSize = size;
                        }
                        defaultSize2 = size2;
                    } else {
                        i4 = this.l;
                        if (mode2 == Integer.MIN_VALUE || i4 <= size2) {
                            size2 = i4;
                            i5 = i3;
                        } else {
                            i5 = (size2 * i3) / i4;
                        }
                        if (mode == Integer.MIN_VALUE && i5 > size) {
                            defaultSize2 = (i4 * size) / i3;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i5;
                    defaultSize2 = size2;
                }
            } else if (mode2 == 1073741824) {
                int i7 = this.k;
                int i8 = i7 * size2;
                int i9 = this.l;
                int i10 = size * i9;
                if (i8 < i10) {
                    defaultSize = i8 / i9;
                } else {
                    if (i8 > i10) {
                        defaultSize2 = i10 / i7;
                        defaultSize = size;
                    }
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else {
                mode = 1073741824;
                if (mode == 1073741824) {
                    i6 = (this.l * size) / this.k;
                    if (mode2 == Integer.MIN_VALUE) {
                    }
                    defaultSize2 = i6;
                    defaultSize = size;
                } else {
                    i3 = this.k;
                    if (mode2 == 1073741824) {
                        i5 = (i3 * size2) / this.l;
                        if (mode != Integer.MIN_VALUE) {
                        }
                    } else {
                        i4 = this.l;
                        if (mode2 == Integer.MIN_VALUE) {
                            size2 = i4;
                            i5 = i3;
                        } else {
                            size2 = i4;
                            i5 = i3;
                        }
                        if (mode == Integer.MIN_VALUE) {
                            defaultSize2 = (i4 * size) / i3;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i5;
                    defaultSize2 = size2;
                }
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.a(defaultSize, defaultSize2);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        zvz.N("AdMediaPlayerView prepared");
        F(2);
        mr40 mr40Var = this.e;
        if (mr40Var.i && !mr40Var.j) {
            shj.b0(mr40Var.e, mr40Var.d, "vfr2");
            mr40Var.j = true;
        }
        m170.l.post(new a6e(this, mediaPlayer, false, (byte) 24));
        this.k = mediaPlayer.getVideoWidth();
        this.l = mediaPlayer.getVideoHeight();
        int i = this.p;
        if (i != 0) {
            u(i);
        }
        if (this.f && G() && this.i.getCurrentPosition() > 0 && this.h != 3) {
            zvz.N("AdMediaPlayerView nudging MediaPlayer");
            MediaPlayer mediaPlayer2 = this.i;
            if (mediaPlayer2 != null) {
                try {
                    mediaPlayer2.setVolume(0.0f, 0.0f);
                } catch (IllegalStateException unused) {
                }
            } else {
                zvz.W("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
            }
            this.i.start();
            int currentPosition = this.i.getCurrentPosition();
            g470.A.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (G() && this.i.getCurrentPosition() == currentPosition) {
                g470.A.getClass();
                if (System.currentTimeMillis() - jCurrentTimeMillis > 250) {
                    break;
                }
            }
            this.i.pause();
            r();
        }
        zvz.V("AdMediaPlayerView stream dimensions: " + this.k + " x " + this.l);
        if (this.h == 3) {
            t();
        }
        r();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        zvz.N("AdMediaPlayerView surface created");
        D();
        m170.l.post(new cq40(this, (byte) 1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zvz.N("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null && this.p == 0) {
            this.p = mediaPlayer.getCurrentPosition();
        }
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.b();
        }
        m170.l.post(new cq40(this, (byte) 2));
        E(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        zvz.N("AdMediaPlayerView surface changed");
        int i3 = this.h;
        byte b = 0;
        boolean z = this.k == i && this.l == i2;
        if (this.i != null && i3 == 3 && z) {
            int i4 = this.p;
            if (i4 != 0) {
                u(i4);
            }
            t();
        }
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.a(i, i2);
        }
        m170.l.post(new dq40(this, i, i2, b));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.e.d(this);
        this.b.b(surfaceTexture, this.q);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        zvz.N("AdMediaPlayerView size changed: " + i + " x " + i2);
        this.k = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.l = videoHeight;
        if (this.k == 0 || videoHeight == 0) {
            return;
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        zvz.N("AdMediaPlayerView window visibility changed to " + i);
        m170.l.post(new xw3((Object) this, i, (byte) 7));
        super.onWindowVisibilityChanged(i);
    }

    @Override // defpackage.fq40
    public final long p() {
        if (this.s != null) {
            return ((long) k()) * ((long) this.s.intValue());
        }
        return -1L;
    }

    @Override // defpackage.fq40
    public final String q() {
        return "MediaPlayer".concat(true != this.o ? "" : " spherical");
    }

    @Override // defpackage.fq40
    public final void r() {
        nr40 nr40Var = this.c;
        float f = nr40Var.c ? nr40Var.e ? 0.0f : nr40Var.f : 0.0f;
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer == null) {
            zvz.W("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        } else {
            try {
                mediaPlayer.setVolume(f, f);
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // defpackage.fq40
    public final void s() {
        zvz.N("AdMediaPlayerView pause");
        if (G() && this.i.isPlaying()) {
            this.i.pause();
            F(4);
            m170.l.post(new cq40(this, (byte) 4));
        }
        this.h = 4;
    }

    @Override // defpackage.fq40
    public final void t() {
        zvz.N("AdMediaPlayerView play");
        if (G()) {
            this.i.start();
            F(3);
            this.b.c = true;
            m170.l.post(new cq40(this, (byte) 3));
        }
        this.h = 3;
    }

    @Override // android.view.View
    public final String toString() {
        return d6e.B(eq40.class.getName(), "@", Integer.toHexString(hashCode()));
    }

    @Override // defpackage.fq40
    public final void u(int i) {
        zvz.N("AdMediaPlayerView seek " + i);
        if (!G()) {
            this.p = i;
        } else {
            this.i.seekTo(i);
            this.p = 0;
        }
    }

    @Override // defpackage.fq40
    public final void v(iq40 iq40Var) {
        this.q = iq40Var;
    }

    @Override // defpackage.fq40
    public final void w(String str) {
        Uri uri = Uri.parse(str);
        zzazw zzazwVarZ = zzazw.Z(uri);
        if (zzazwVarZ == null || zzazwVarZ.b != null) {
            if (zzazwVarZ != null) {
                uri = Uri.parse(zzazwVarZ.b);
            }
            this.j = uri;
            this.p = 0;
            D();
            requestLayout();
            invalidate();
        }
    }

    @Override // defpackage.fq40
    public final void x() {
        zvz.N("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.i.release();
            this.i = null;
            F(0);
            this.h = 0;
        }
        this.e.c();
    }

    @Override // defpackage.fq40
    public final void y(float f, float f2) {
        kr40 kr40Var = this.n;
        if (kr40Var != null) {
            kr40Var.c(f, f2);
        }
    }
}
