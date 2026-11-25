package defpackage;

import android.system.ErrnoException;
import android.system.OsConstants;
import com.alltrails.alltrails.worker.map.MapDownloadException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ho4 {
    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    /* JADX WARN: Code duplicated, block: B:26:0x003e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0045  */
    /* JADX WARN: Code duplicated, block: B:31:0x0049  */
    /* JADX WARN: Code duplicated, block: B:32:0x004c  */
    /* JADX WARN: Code duplicated, block: B:40:0x005d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0061  */
    /* JADX WARN: Code duplicated, block: B:43:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0068  */
    /* JADX WARN: Code duplicated, block: B:46:0x006b  */
    /* JADX WARN: Code duplicated, block: B:48:0x006f  */
    public static go4 a(String str, Throwable th) {
        gl0 gl0Var;
        MapDownloadException mapDownloadException;
        String message;
        if (th != null && (message = th.getMessage()) != null) {
            str = message;
        }
        if (th == null) {
            gl0Var = gl0.Unknown;
        } else {
            if (th instanceof CancellationException) {
                gl0Var = gl0.DownloadCancelledByUser;
            } else if (th instanceof IOException) {
                Throwable cause = th.getCause();
                if ((cause instanceof ErrnoException) && ((ErrnoException) cause).errno == OsConstants.ENOSPC) {
                    gl0Var = gl0.DiskFull;
                } else if (th instanceof MapDownloadException) {
                    mapDownloadException = (MapDownloadException) th;
                    if (mapDownloadException instanceof MapDownloadException.MapboxDownloadCancelled) {
                        gl0Var = gl0.DownloadCancelledByUser;
                    } else if (mapDownloadException instanceof MapDownloadException.MapboxTileCountLimitExceeded) {
                        gl0Var = gl0.TileLimitExceeded;
                    } else if (mapDownloadException instanceof MapDownloadException.MapboxDiskFull) {
                        gl0Var = gl0.DiskFull;
                    } else if (mapDownloadException instanceof MapDownloadException.MapboxResourcesMissing) {
                        gl0Var = gl0.ResourcesMissing;
                    } else {
                        if (!(mapDownloadException instanceof MapDownloadException.MapboxResponseError) && !(mapDownloadException instanceof MapDownloadException.MapboxGetOfflineRegions)) {
                            k530.a();
                            return null;
                        }
                        gl0Var = gl0.MapboxError;
                    }
                } else if (th instanceof UnknownHostException) {
                    gl0Var = gl0.NetworkUnavailable;
                } else if (th instanceof SocketTimeoutException) {
                    gl0Var = gl0.NetworkTimeout;
                } else {
                    gl0Var = gl0.Unknown;
                }
            } else if (th instanceof MapDownloadException) {
                mapDownloadException = (MapDownloadException) th;
                if (mapDownloadException instanceof MapDownloadException.MapboxDownloadCancelled) {
                    gl0Var = gl0.DownloadCancelledByUser;
                } else if (mapDownloadException instanceof MapDownloadException.MapboxTileCountLimitExceeded) {
                    gl0Var = gl0.TileLimitExceeded;
                } else if (mapDownloadException instanceof MapDownloadException.MapboxDiskFull) {
                    gl0Var = gl0.DiskFull;
                } else if (mapDownloadException instanceof MapDownloadException.MapboxResourcesMissing) {
                    gl0Var = gl0.ResourcesMissing;
                } else {
                    if (!(mapDownloadException instanceof MapDownloadException.MapboxResponseError)) {
                        k530.a();
                        return null;
                    }
                    gl0Var = gl0.MapboxError;
                }
            } else if (th instanceof UnknownHostException) {
                gl0Var = gl0.NetworkUnavailable;
            } else if (th instanceof SocketTimeoutException) {
                gl0Var = gl0.NetworkTimeout;
            } else {
                gl0Var = gl0.Unknown;
            }
            if (gl0Var == null) {
                gl0Var = gl0.Unknown;
            }
        }
        return new go4(gl0Var, str);
    }
}
